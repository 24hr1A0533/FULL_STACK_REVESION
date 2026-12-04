// Change this if your Spring Boot app runs on a different host/port
const API = "http://localhost:8080/api";

const $ = id => document.getElementById(id);
const form = $("orderForm");
const tbody = $("tbody");

// ---------- helpers ----------
function toast(msg) {
  const t = $("toast");
  t.textContent = msg;
  t.classList.add("show");
  setTimeout(() => t.classList.remove("show"), 2500);
}

async function request(path, options = {}) {
  const res = await fetch(API + path, options);
  if (!res.ok) throw new Error(`Request failed (${res.status})`);
  const text = await res.text();
  try { return JSON.parse(text); } catch { return text; }
}

// Your API returns "customerName" in some responses and "customer_name" in others
const nameOf = o => o.customer_name ?? o.customerName ?? "";
const dateOf = o => (o.order_date || "").slice(0, 10);

function esc(s) {
  return String(s ?? "").replace(/[&<>"']/g, c => ({"&":"&amp;","<":"&lt;",">":"&gt;",'"':"&quot;","'":"&#39;"}[c]));
}

// ---------- render ----------
function render(orders) {
  tbody.innerHTML = "";
  $("count").textContent = orders.length ? `(${orders.length})` : "";
  $("empty").hidden = orders.length > 0;

  orders.forEach(o => {
    const status = o.order_status || "";
    const tr = document.createElement("tr");
    tr.innerHTML = `
      <td>${o.id}</td>
      <td>${esc(nameOf(o))}</td>
      <td>${esc(o.phone_number)}</td>
      <td>${esc(o.food_name)}</td>
      <td>${o.quantity}</td>
      <td>${o.price}</td>
      <td>${o.total_amount}</td>
      <td><span class="badge ${status.toLowerCase()}">${esc(status)}</span></td>
      <td>${dateOf(o)}</td>
      <td class="btns">
        <button class="small ghost" data-edit="${o.id}">Edit</button>
        <button class="small danger" data-del="${o.id}">Delete</button>
      </td>`;
    tbody.appendChild(tr);
  });
}

// ---------- API calls ----------
async function loadAll() {
  try { render(await request("/allOrder")); }
  catch (e) { toast("Could not load orders. Is the server running?"); console.error(e); }
}

async function searchByName() {
  const name = $("searchName").value.trim();
  if (!name) return loadAll();
  try { render(await request("/name?name=" + encodeURIComponent(name))); }
  catch (e) { toast("Search failed"); console.error(e); }
}

async function startEdit(id) {
  try {
    const o = await request("/order/" + id);
    $("orderId").value = o.id;
    $("customer_name").value = nameOf(o);
    $("phone_number").value = o.phone_number;
    $("food_name").value = o.food_name;
    $("quantity").value = o.quantity;
    $("price").value = o.price;
    $("total_amount").value = o.total_amount;
    $("order_status").value = o.order_status;
    $("order_date").value = dateOf(o);
    $("formTitle").textContent = "Edit order #" + o.id;
    $("btnSave").textContent = "Save changes";
    $("btnCancel").hidden = false;
    window.scrollTo({ top: 0, behavior: "smooth" });
  } catch (e) { toast("Could not load order " + id); }
}

async function deleteOrder(id) {
  if (!confirm("Delete order #" + id + "?")) return;
  try {
    await request("/delete/" + id, { method: "DELETE" });
    toast("Order deleted");
    loadAll();
  } catch (e) { toast("Delete failed"); }
}

function resetForm() {
  form.reset();
  $("orderId").value = "";
  $("order_date").value = new Date().toISOString().slice(0, 10);
  $("formTitle").textContent = "New order";
  $("btnSave").textContent = "Add order";
  $("btnCancel").hidden = true;
}

// ---------- events ----------
function updateTotal() {
  const q = parseFloat($("quantity").value) || 0;
  const p = parseFloat($("price").value) || 0;
  $("total_amount").value = (q * p).toFixed(1);
}
$("quantity").addEventListener("input", updateTotal);
$("price").addEventListener("input", updateTotal);

form.addEventListener("submit", async e => {
  e.preventDefault();
  const id = $("orderId").value;
  const body = {
    customerName: $("customer_name").value.trim(),
    phone_number: $("phone_number").value.trim(),
    food_name: $("food_name").value.trim(),
    quantity: parseInt($("quantity").value),
    price: parseFloat($("price").value),
    total_amount: parseFloat($("total_amount").value),
    order_status: $("order_status").value,
    order_date: $("order_date").value
  };
  try {
    await request(id ? "/update/" + id : "/add", {
      method: id ? "PUT" : "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify(body)
    });
    toast(id ? "Order updated" : "Order added");
    resetForm();
    loadAll();
  } catch (err) { toast("Save failed. Check the server."); console.error(err); }
});

tbody.addEventListener("click", e => {
  const edit = e.target.dataset.edit, del = e.target.dataset.del;
  if (edit) startEdit(edit);
  if (del) deleteOrder(del);
});

$("btnSearch").addEventListener("click", searchByName);
$("searchName").addEventListener("keydown", e => { if (e.key === "Enter") searchByName(); });
$("btnAll").addEventListener("click", () => { $("searchName").value = ""; loadAll(); });
$("btnCancel").addEventListener("click", resetForm);

resetForm();
loadAll();