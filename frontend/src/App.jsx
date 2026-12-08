import React,{useEffect,useState}from'react';
import api from'./api';
import{Wallet,Download,LogOut,UserRound,CalendarDays,IndianRupee,LockKeyhole,ShieldCheck}from'lucide-react';
const money=n=>new Intl.NumberFormat('en-IN',{style:'currency',currency:'INR',maximumFractionDigits:0}).format(Number(n||0));
const monthName=n=>new Date(2026,n-1,1).toLocaleString('en-IN',{month:'long'});
export default function App(){
 const[token,setToken]=useState(localStorage.getItem('token'));
 const[role,setRole]=useState(localStorage.getItem('role')||'USER');
 const[login,setLogin]=useState({email:'employee@erp.com',password:'Password@123'});
 const[employee,setEmployee]=useState(null),[salary,setSalary]=useState(null),[history,setHistory]=useState([]);
 const[adminStats,setAdminStats]=useState(null),[error,setError]=useState('');
 useEffect(()=>{
  const params=new URLSearchParams(window.location.search);
  if(params.get('oauthError')) setError('This Google account is not registered in Academic ERP. Ask the administrator to register it first.');
  if(window.location.pathname==='/oauth-success' && params.get('token')){
   const t=params.get('token'),r=params.get('role')||'USER';
   localStorage.setItem('token',t);localStorage.setItem('role',r);setToken(t);setRole(r);
   window.history.replaceState({},'', '/');
  }
 },[]);
 async function load(){
  try{
   if(role==='ADMIN'){const r=await api.get('/admin/overview');setAdminStats(r.data);return;}
   const[e,s,h]=await Promise.all([api.get('/employees/me'),api.get('/salary/my-salary'),api.get('/salary/history')]);
   setEmployee(e.data);setSalary(s.data);setHistory(h.data);
  }catch{logout();setError('Your session expired or you do not have permission. Please sign in again.');}
 }
 useEffect(()=>{if(token)load();},[token,role]);
 function logout(){localStorage.removeItem('token');localStorage.removeItem('role');setToken(null);setRole('USER');setEmployee(null);setSalary(null);setHistory([]);setAdminStats(null);}
 async function signIn(ev){
  ev.preventDefault();setError('');
  try{const r=await api.post('/auth/login',login);localStorage.setItem('token',r.data.token);localStorage.setItem('role',r.data.role);setRole(r.data.role);setToken(r.data.token);}
  catch(e){setError(e.response?.data?.message||'Login failed. Check your email and password.');}
 }
 async function download(id){
  try{const r=await api.get(`/salary/${id}/slip`,{responseType:'blob'});const url=URL.createObjectURL(r.data);const a=document.createElement('a');a.href=url;a.download=`salary-slip-${id}.pdf`;document.body.appendChild(a);a.click();a.remove();setTimeout(()=>URL.revokeObjectURL(url),1000);}
  catch{setError('Could not download salary slip.');}
 }
 if(!token)return <main className="login-wrap"><form className="login-card" onSubmit={signIn}><div className="brand-icon"><Wallet/></div><p className="eyebrow">ACADEMIC ERP</p><h1>Secure Portal</h1><p className="muted">Sign in to access your role-based dashboard.</p><label>Email address</label><input type="email" value={login.email} onChange={e=>setLogin({...login,email:e.target.value})} required/><label>Password</label><input type="password" value={login.password} onChange={e=>setLogin({...login,password:e.target.value})} required/>{error&&<p className="error">{error}</p>}<button className="primary full">Sign in with email</button><div className="oauth-divider">OR</div><button type="button" className="google-button" onClick={()=>window.location.href='http://localhost:8080/oauth2/authorization/google'}>Continue with Google</button><p className="hint"><LockKeyhole size={14}/> Employee: employee@erp.com / Password@123</p><p className="hint"><ShieldCheck size={14}/> Admin: admin@erp.com / Admin@123</p></form></main>;
 return <div className="app"><aside className="sidebar"><div className="brand"><div className="brand-icon small"><Wallet/></div><b>Academic ERP</b></div><div className="nav-active"><UserRound size={18}/> {role==='ADMIN'?'Admin dashboard':'Employee dashboard'}</div><div className="side-bottom">Role-based access<br/><span>{role==='ADMIN'?'Administrator':'Employee self-service'}</span></div></aside><main className="content"><header><div><p className="eyebrow">{role==='ADMIN'?'ADMINISTRATION':'EMPLOYEE SELF-SERVICE'}</p><h1>{role==='ADMIN'?'Administration overview':'Salary overview'}</h1></div><button className="logout" onClick={logout}><LogOut size={17}/> Sign out</button></header>
 {role==='ADMIN'?<><section className="welcome"><div className="avatar">A</div><div><h2>Administrator access</h2><p>Admin-only overview. Employee salary records remain protected by role and ownership checks.</p></div></section><section className="stats"><div className="stat-card"><div className="stat-top"><span>Employee accounts</span><UserRound/></div><strong>{adminStats?.employeeAccounts??'—'}</strong><small>Registered ERP accounts</small></div><div className="stat-card"><div className="stat-top"><span>Salary payment records</span><Wallet/></div><strong>{adminStats?.salaryPaymentRecords??'—'}</strong><small>Stored disbursement records</small></div></section></>:<>{employee&&<section className="welcome"><div className="avatar">{employee.name?.[0]}</div><div><h2>Welcome, {employee.name}</h2><p>{employee.employeeId} · {employee.department} · {employee.designation}</p></div></section>}<section className="stats"><div className="stat-card"><div className="stat-top"><span>Latest monthly net salary</span><IndianRupee/></div><strong>{money(salary?.monthlySalary)}</strong><small>Based on latest recorded payment</small></div><div className="stat-card"><div className="stat-top"><span>Latest payment</span><CalendarDays/></div><strong>{salary?.latestMonth?`${monthName(salary.latestMonth)} ${salary.latestYear}`:'—'}</strong><small>{money(salary?.latestPayment)} recorded</small></div><div className="stat-card"><div className="stat-top"><span>Payment records</span><Wallet/></div><strong>{history.length}</strong><small>Available salary slips</small></div></section><section className="panel"><div className="panel-heading"><div><h2>Salary disbursement history</h2><p>Review your previous monthly payments and download slips.</p></div><span className="count">{history.length} records</span></div><div className="table-wrap"><table><thead><tr><th>Pay period</th><th>Basic</th><th>Allowances</th><th>Deductions</th><th>Net salary</th><th>Status</th><th>Slip</th></tr></thead><tbody>{history.map(p=><tr key={p.paymentId}><td><b>{monthName(p.month)} {p.year}</b><small>Paid {p.paymentDate}</small></td><td>{money(p.basicSalary)}</td><td>{money(p.allowances)}</td><td>{money(p.deductions)}</td><td><b>{money(p.netSalary)}</b></td><td><span className="paid">{p.paymentStatus}</span></td><td><button className="download" onClick={()=>download(p.paymentId)}><Download size={15}/> PDF</button></td></tr>)}</tbody></table>{history.length===0&&<p className="empty">No salary records are available yet.</p>}</div></section></>}<p className="footer-note">Confidential employee information · Access is controlled by your assigned role.</p>{error&&<div className="toast">{error}</div>}</main></div>;
}
