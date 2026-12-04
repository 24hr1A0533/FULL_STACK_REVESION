// ===== Backend endpoints (taken from the Postman screenshots) =====
const BASE_URL = "http://localhost:8080/api";
const API = {
  create: `${BASE_URL}/orders`,            // POST   (JSON body)
  getAll: `${BASE_URL}/allOrders`,         // GET
  getById: (id) => `${BASE_URL}/id/${id}`, // GET
  update: (id) => `${BASE_URL}/update/${id}`, // PUT (JSON body)
  remove: (id) => `${BASE_URL}/delete/${id}`, // DELETE
  getByName: (name) => `${BASE_URL}/name?name=${encodeURIComponent(name)}` // GET
};

// JSON fields sent to the backend (exact names from the POST/PUT body)
const FIELDS = ["customer_name", "phone_number", "room_number", "room_type",
                "check_in_date", "check_out_date", "number_of_guests", "booking_status"];

let orders = [];          // records currently shown (always from the backend)
let editingId = null;     // null = adding, otherwise the id being updated
let deleteId = null;

const $ = (id) => document.getElementById(id);

// ===== Helpers =====
function showToast(message, isError = false) {
  const toast = $("toast");
  toast.textContent = message;
  toast.className = "toast" + (isError ? " error" : "");
  clearTimeout(showToast.timer);
  showToast.timer = setTimeout(() => toast.classList.add("hidden"), 3500);
}

function setLoading(on) { $("loader").classList.toggle("hidden", !on); }

// Safe read of a field; also accepts camelCase in case Spring returns it that way
function read(order, field) {
  const camel = field.replace(/_([a-z])/g, (_, c) => c.toUpperCase());
  const value = order[field] ?? order[camel];
  return value === null || value === undefined ? "" : value;
}
function getId(order) { return order.id ?? order.orderId ?? order.order_id; }

function escapeHtml(text) {
  return String(text).replace(/[&<>"']/g, (c) => ({ "&": "&amp;", "<": "&lt;", ">": "&gt;", '"': "&quot;", "'": "&#39;" }[c]));
}

// One function for every request: handles JSON, HTTP errors and network errors
async function request(url, options = {}) {
  let response;
  try {
    response = await fetch(url, options);
  } catch (err) {
    throw new Error("Cannot reach the server. Check that Spring Boot is running on port 8080 and CORS is enabled.");
  }
  const text = await response.text();
  let data = null;
  if (text) { try { data = JSON.parse(text); } catch { data = text; } }
  if (!response.ok) {
    const detail = data && typeof data === "object" ? (data.message || data.error) : data;
    throw new Error(`Request failed (${response.status})${detail ? ": " + detail : ""}`);
  }
  return data;
}

// Turn any response (array, single object, empty) into an array
function toArray(data) {
  if (Array.isArray(data)) return data;
  if (data && typeof data === "object") return [data];
  return [];
}

// ===== Load data (GET) =====
async function loadOrders(url = API.getAll) {
  setLoading(true);
  try {
    orders = toArray(await request(url));
  } catch (err) {
    orders = [];
    showToast(err.message, true);
  }
  setLoading(false);
  renderOrders();
}

// ===== Render table =====
function renderOrders() {
  const body = $("ordersBody");
  body.innerHTML = orders.map((order) => {
    const status = String(read(order, "booking_status"));
    return `<tr>
      <td>${escapeHtml(getId(order) ?? "")}</td>
      <td>${escapeHtml(read(order, "customer_name"))}</td>
      <td>${escapeHtml(read(order, "phone_number"))}</td>
      <td>${escapeHtml(read(order, "room_number"))}</td>
      <td>${escapeHtml(read(order, "room_type"))}</td>
      <td>${escapeHtml(read(order, "check_in_date"))}</td>
      <td>${escapeHtml(read(order, "check_out_date"))}</td>
      <td>${escapeHtml(read(order, "number_of_guests"))}</td>
      <td><span class="badge ${escapeHtml(status.toLowerCase())}">${escapeHtml(status || "N/A")}</span></td>
      <td class="actions-cell">
        <button class="btn btn-sm" data-action="edit" data-id="${escapeHtml(getId(order))}">Edit</button>
        <button class="btn btn-sm btn-danger" data-action="delete" data-id="${escapeHtml(getId(order))}">Delete</button>
      </td></tr>`;
  }).join("");

  $("emptyState").classList.toggle("hidden", orders.length > 0);
  $("statTotal").textContent = orders.length;
  $("statConfirmed").textContent = orders.filter((o) => String(read(o, "booking_status")).toUpperCase() === "CONFIRMED").length;
  $("statGuests").textContent = orders.reduce((sum, o) => sum + (Number(read(o, "number_of_guests")) || 0), 0);
}

// ===== Add / edit form =====
function openForm(order = null) {
  editingId = order ? getId(order) : null;
  $("modalTitle").textContent = order ? `Edit booking #${editingId}` : "Add booking";
  FIELDS.forEach((f) => { $(f).value = order ? read(order, f) : ""; $(f).classList.remove("invalid"); });
  if (!order) $("booking_status").value = "CONFIRMED";
  $("formError").textContent = "";
  $("modal").classList.remove("hidden");
  $("customer_name").focus();
}
function closeForm() { $("modal").classList.add("hidden"); }

// Validate inputs and build the exact JSON body the backend expects
function buildPayload() {
  let error = "";
  FIELDS.forEach((f) => $(f).classList.remove("invalid"));
  for (const f of FIELDS) {
    if (!$(f).value.trim()) { $(f).classList.add("invalid"); error = error || "Please fill in all fields."; }
  }
  const phone = $("phone_number").value.trim();
  if (!error && !/^\d{10}$/.test(phone)) { $("phone_number").classList.add("invalid"); error = "Phone number must be 10 digits."; }
  const guests = Number($("number_of_guests").value);
  if (!error && (!Number.isInteger(guests) || guests < 1)) { $("number_of_guests").classList.add("invalid"); error = "Guests must be a whole number of 1 or more."; }
  if (!error && $("check_out_date").value <= $("check_in_date").value) { $("check_out_date").classList.add("invalid"); error = "Check-out must be after check-in."; }
  if (error) return { error };

  return { payload: {
    customer_name: $("customer_name").value.trim(),
    phone_number: phone,
    room_number: $("room_number").value.trim(),
    room_type: $("room_type").value.trim(),
    check_in_date: $("check_in_date").value,     // yyyy-MM-dd
    check_out_date: $("check_out_date").value,
    number_of_guests: guests,                    // number, not string
    booking_status: $("booking_status").value.trim().toUpperCase()
  } };
}

// POST (add) or PUT (update)
async function saveOrder(event) {
  event.preventDefault();
  const { payload, error } = buildPayload();
  $("formError").textContent = error || "";
  if (error) return;

  const isEdit = editingId !== null;
  $("saveBtn").disabled = true;
  try {
    await request(isEdit ? API.update(editingId) : API.create, {
      method: isEdit ? "PUT" : "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(payload)
    });
    closeForm();
    showToast(isEdit ? "Booking updated." : "Booking saved.");
    await loadOrders();   // refresh from backend
  } catch (err) {
    $("formError").textContent = err.message;
  }
  $("saveBtn").disabled = false;
}

// ===== Delete (with confirmation) =====
function askDelete(id) {
  deleteId = id;
  const order = orders.find((o) => String(getId(o)) === String(id));
  $("confirmText").textContent = `Booking #${id}${order ? " for " + read(order, "customer_name") : ""} will be removed permanently.`;
  $("confirmBox").classList.remove("hidden");
}
async function confirmDelete() {
  $("confirmYes").disabled = true;
  try {
    await request(API.remove(deleteId), { method: "DELETE" });
    showToast("Booking deleted.");
    await loadOrders();
  } catch (err) {
    showToast(err.message, true);
  }
  $("confirmYes").disabled = false;
  $("confirmBox").classList.add("hidden");
}

// ===== Search =====
function searchByName(event) {
  event.preventDefault();
  const name = $("searchName").value.trim();
  if (!name) return showToast("Enter a customer name to search.", true);
  loadOrders(API.getByName(name));
}
function searchById(event) {
  event.preventDefault();
  const id = $("searchId").value.trim();
  if (!/^\d+$/.test(id)) return showToast("Enter a valid numeric booking ID.", true);
  loadOrders(API.getById(id));
}

// ===== Wire up events =====
$("addBtn").addEventListener("click", () => openForm());
$("cancelBtn").addEventListener("click", closeForm);
$("orderForm").addEventListener("submit", saveOrder);
$("nameForm").addEventListener("submit", searchByName);
$("idForm").addEventListener("submit", searchById);
$("showAllBtn").addEventListener("click", () => { $("searchName").value = ""; $("searchId").value = ""; loadOrders(); });
$("confirmNo").addEventListener("click", () => $("confirmBox").classList.add("hidden"));
$("confirmYes").addEventListener("click", confirmDelete);
$("ordersBody").addEventListener("click", (e) => {
  const btn = e.target.closest("button[data-action]");
  if (!btn) return;
  const id = btn.dataset.id;
  if (btn.dataset.action === "delete") return askDelete(id);
  const order = orders.find((o) => String(getId(o)) === String(id));
  if (order) openForm(order);
});
document.addEventListener("keydown", (e) => { if (e.key === "Escape") { closeForm(); $("confirmBox").classList.add("hidden"); } });

loadOrders();   // initial load: GET /api/allOrders