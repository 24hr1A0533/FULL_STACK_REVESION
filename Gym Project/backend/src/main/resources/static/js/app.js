const API = '';
const content = document.getElementById('content');
const title = document.getElementById('page-title');
const dialog = document.getElementById('form-dialog');
const form = document.getElementById('crud-form');
let currentPage = 'dashboard';

async function api(path, options={}) {
  const response = await fetch(API + path, { ...options, headers:{'Content-Type':'application/json',...(options.headers||{})}});
  if (!response.ok) { const data=await response.json().catch(()=>({error:'Request failed'})); throw new Error(data.error||'Request failed'); }
  return response.status === 204 ? null : response.json();
}

function escapeHtml(value) { return String(value ?? '').replace(/[&<>"']/g, c => ({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#039;'}[c])); }
function status(value) { return `<span class="status ${String(value||'ACTIVE').toLowerCase()}">${escapeHtml(value||'ACTIVE')}</span>`; }
function table(headers, rows) { return `<div class="table-wrap"><table><thead><tr>${headers.map(h=>`<th>${h}</th>`).join('')}</tr></thead><tbody>${rows.join('')}</tbody></table></div>`; }
function dialogForm(titleText, fields, submit) {
  form.innerHTML=`<h3>${titleText}</h3><div class="fields">${fields}</div><div class="form-actions"><button type="button" class="action" id="cancel-dialog">Cancel</button><button class="primary">Save</button></div>`;
  document.getElementById('cancel-dialog').onclick=()=>dialog.close();
  form.onsubmit=async e=>{e.preventDefault(); const data=Object.fromEntries(new FormData(form).entries()); try { await submit(data); dialog.close(); render(currentPage); } catch(error) { alert(error.message); } };
  dialog.showModal();
}

async function render(page) {
  currentPage=page; title.textContent=page[0].toUpperCase()+page.slice(1);
  document.querySelectorAll('.nav').forEach(b=>b.classList.toggle('active',b.dataset.page===page));
  if(page==='dashboard') return renderDashboard();
  if(page==='members') return renderMembers();
  if(page==='trainers') return renderTrainers();
  if(page==='memberships') return renderMemberships();
  if(page==='attendance') return renderAttendance();
  if(page==='payments') return renderPayments();
  if(page==='workouts') return renderWorkouts();
}

async function renderDashboard() {
  const d=await api('/api/dashboard');
  content.innerHTML=`<div class="metrics">
    ${metric(d.totalMembers,'Total Members','M','blue')}${metric(d.activeMembers,'Active Members','A','teal')}
    ${metric(d.expiredMembers,'Expired Members','E','orange')}${metric(d.totalTrainers,'Total Trainers','T','navy')}
    ${metric(d.todayAttendance,"Today's Attendance",'✓','teal')}${metric(d.monthlyRevenue,'Monthly Revenue','₹','blue')}
    ${metric(d.pendingPayments,'Pending Payments','P','orange')}${metric(d.activeMembers,'Present Rate','%','navy')}
  </div>`;
}
function metric(value,label,icon,color){return `<div class="card metric"><div><div class="metric-value">${escapeHtml(value)}</div><div class="metric-label">${label}</div></div><div class="badge ${color}">${icon}</div></div>`;}

async function renderMembers(){
  const members=await api('/api/members');
  content.innerHTML=`<div class="toolbar"><strong>${members.length} Members</strong><button class="primary" id="add">+ Add Member</button></div>`+table(['ID','Name','Email','Phone','Status','Actions'],members.map(m=>`<tr><td>#${m.id}</td><td>${escapeHtml(m.name)}</td><td>${escapeHtml(m.email)}</td><td>${escapeHtml(m.phone)}</td><td>${status(m.status)}</td><td><button class="action" data-edit="${m.id}">Edit</button><button class="action" data-delete="${m.id}">Deactivate</button></td></tr>`));
  document.getElementById('add').onclick=()=>memberDialog();
  document.querySelectorAll('[data-edit]').forEach(b=>b.onclick=()=>memberDialog(members.find(m=>m.id==b.dataset.edit)));
  document.querySelectorAll('[data-delete]').forEach(b=>b.onclick=async()=>{await api('/api/members/'+b.dataset.delete,{method:'DELETE'});render('members')});
}
function memberDialog(member={}){
  dialogForm(member.id?'Edit Member':'Add Member',`
    <label>Name<input name="name" value="${escapeHtml(member.name||'')}" required></label>
    <label>Email<input name="email" type="email" value="${escapeHtml(member.email||'')}" required></label>
    <label>Phone<input name="phone" value="${escapeHtml(member.phone||'')}" required></label>
    <label>Gender<select name="gender"><option>Male</option><option>Female</option><option>Other</option></select></label>
    <label>Date of Birth<input name="dateOfBirth" type="date" value="${member.dateOfBirth||''}"></label>
    <label>Joining Date<input name="joiningDate" type="date" value="${member.joiningDate||''}"></label>
    <label>Height<input name="height" type="number" step="0.1" value="${member.height||''}"></label>
    <label>Weight<input name="weight" type="number" step="0.1" value="${member.weight||''}"></label>
  `,async data=>{data.height=data.height?Number(data.height):null;data.weight=data.weight?Number(data.weight):null;if(!data.joiningDate)delete data.joiningDate;if(!data.dateOfBirth)delete data.dateOfBirth;await api('/api/members'+(member.id?'/'+member.id:''),{method:member.id?'PUT':'POST',body:JSON.stringify({...member,...data})})});
}

async function renderTrainers(){
  const trainers=await api('/api/trainers');
  content.innerHTML=`<div class="toolbar"><strong>${trainers.length} Trainers</strong><button class="primary" id="add">+ Add Trainer</button></div>`+table(['ID','Name','Specialization','Experience','Phone','Status'],trainers.map(t=>`<tr><td>#${t.id}</td><td>${escapeHtml(t.name)}</td><td>${escapeHtml(t.specialization)}</td><td>${escapeHtml(t.experience)} years</td><td>${escapeHtml(t.phone)}</td><td>${status(t.status)}</td></tr>`));
  document.getElementById('add').onclick=()=>dialogForm('Add Trainer',`<label>Name<input name="name" required></label><label>Email<input name="email" type="email" required></label><label>Phone<input name="phone" required></label><label>Specialization<input name="specialization"></label><label>Experience<input name="experience" type="number"></label><label>Salary<input name="salary" type="number"></label><label>Status<select name="status"><option>ACTIVE</option><option>INACTIVE</option></select></label>`,async d=>{d.experience=d.experience?Number(d.experience):null;d.salary=d.salary?Number(d.salary):null;await api('/api/trainers',{method:'POST',body:JSON.stringify(d)})});
}

async function renderMemberships(){
  const [plans,memberships]=await Promise.all([api('/api/membership-plans'),api('/api/memberships')]);
  content.innerHTML=`<div class="toolbar"><strong>Membership Plans & Subscriptions</strong><button class="primary" id="add">+ Create Membership</button></div>`+table(['Member ID','Plan','Start','Expiry','Status'],memberships.map(m=>`<tr><td>#${m.member.id}</td><td>${escapeHtml(m.plan.name)}</td><td>${m.startDate||''}</td><td>${m.expiryDate||''}</td><td>${status(m.status)}</td></tr>`))+`<h3 style="margin-top:24px">Available Plans</h3>`+table(['Plan','Duration','Price'],plans.map(p=>`<tr><td>${escapeHtml(p.name)}</td><td>${p.durationDays} days</td><td>₹${p.price}</td></tr>`));
  document.getElementById('add').onclick=async()=>{
    const members=await api('/api/members');
    dialogForm('Create Membership',`<label>Member<select name="memberId">${members.map(m=>`<option value="${m.id}">${escapeHtml(m.name)}</option>`).join('')}</select></label><label>Plan<select name="planId">${plans.map(p=>`<option value="${p.id}">${escapeHtml(p.name)}</option>`).join('')}</select></label><label>Start Date<input name="startDate" type="date" value="${new Date().toISOString().slice(0,10)}"></label>`,async d=>api('/api/memberships',{method:'POST',body:JSON.stringify({member:{id:Number(d.memberId)},plan:{id:Number(d.planId)},startDate:d.startDate})}));
  };
}

async function renderAttendance(){
  const [rows,members]=await Promise.all([api('/api/attendance'),api('/api/members')]);
  content.innerHTML=`<div class="toolbar"><strong>Daily Attendance</strong><button class="primary" id="checkin">Check In Member</button></div>`+table(['ID','Member','Date','Check In','Check Out','Action'],rows.map(r=>`<tr><td>#${r.id}</td><td>${escapeHtml(r.member.name)}</td><td>${r.date||''}</td><td>${r.checkIn||''}</td><td>${r.checkOut||'-'}</td><td>${r.checkOut?'':`<button class="action" data-out="${r.id}">Check Out</button>`}</td></tr>`));
  document.getElementById('checkin').onclick=()=>dialogForm('Member Check In',`<label>Member<select name="memberId">${members.map(m=>`<option value="${m.id}">${escapeHtml(m.name)}</option>`).join('')}</select></label>`,async d=>api('/api/attendance/check-in',{method:'POST',body:JSON.stringify({memberId:Number(d.memberId)})}));
  document.querySelectorAll('[data-out]').forEach(b=>b.onclick=async()=>{await api('/api/attendance/'+b.dataset.out+'/check-out',{method:'PUT'});render('attendance')});
}

async function renderPayments(){
  const [rows,members,plans]=await Promise.all([api('/api/payments'),api('/api/members'),api('/api/membership-plans')]);
  content.innerHTML=`<div class="toolbar"><strong>Payment Records</strong><button class="primary" id="add">+ Record Payment</button></div>`+table(['ID','Member','Amount','Method','Date','Status'],rows.map(p=>`<tr><td>#${p.id}</td><td>${escapeHtml(p.member.name)}</td><td>₹${p.amount}</td><td>${escapeHtml(p.paymentMethod)}</td><td>${p.paymentDate||''}</td><td>${status(p.paymentStatus)}</td></tr>`));
  document.getElementById('add').onclick=()=>dialogForm('Record Payment',`<label>Member<select name="memberId">${members.map(m=>`<option value="${m.id}">${escapeHtml(m.name)}</option>`).join('')}</select></label><label>Amount<input name="amount" type="number" required></label><label>Method<select name="paymentMethod"><option>Cash</option><option>UPI</option><option>Debit Card</option><option>Credit Card</option><option>Bank Transfer</option></select></label><label>Transaction Ref<input name="transactionReference"></label><label>Remaining Balance<input name="remainingBalance" type="number" value="0"></label>`,async d=>api('/api/payments',{method:'POST',body:JSON.stringify({member:{id:Number(d.memberId)},amount:Number(d.amount),paymentMethod:d.paymentMethod,transactionReference:d.transactionReference,remainingBalance:Number(d.remainingBalance),paymentStatus:'SUCCESS'})}));
}

async function renderWorkouts(){
  const [rows,members,trainers]=await Promise.all([api('/api/workouts'),api('/api/members'),api('/api/trainers')]);
  content.innerHTML=`<div class="toolbar"><strong>Workout Plans</strong><button class="primary" id="add">+ Create Workout</button></div>`+table(['ID','Member','Trainer','Workout','Date'],rows.map(w=>`<tr><td>#${w.id}</td><td>${escapeHtml(w.member.name)}</td><td>${escapeHtml(w.trainer.name)}</td><td>${escapeHtml(w.name)}</td><td>${w.workoutDate||''}</td></tr>`));
  document.getElementById('add').onclick=()=>dialogForm('Create Workout',`<label>Member<select name="memberId">${members.map(m=>`<option value="${m.id}">${escapeHtml(m.name)}</option>`).join('')}</select></label><label>Trainer<select name="trainerId">${trainers.map(t=>`<option value="${t.id}">${escapeHtml(t.name)}</option>`).join('')}</select></label><label>Workout Name<input name="name" required></label><label>Date<input name="workoutDate" type="date" value="${new Date().toISOString().slice(0,10)}"></label><label style="grid-column:1/-1">Exercises<textarea name="exercises" placeholder="Bench Press, Squats, Push-ups"></textarea></label><label style="grid-column:1/-1">Instructions<textarea name="instructions"></textarea></label>`,async d=>api('/api/workouts',{method:'POST',body:JSON.stringify({member:{id:Number(d.memberId)},trainer:{id:Number(d.trainerId)},name:d.name,workoutDate:d.workoutDate,instructions:d.instructions,exercises:d.exercises.split(',').map(x=>x.trim()).filter(Boolean)})}));
}

document.querySelectorAll('.nav').forEach(b=>b.onclick=()=>render(b.dataset.page));
render('dashboard');
