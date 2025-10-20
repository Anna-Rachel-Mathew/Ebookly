async function apiGet(path){ const r= await fetch(path,{credentials:'same-origin'}); if(!r.ok) throw new Error('HTTP '+r.status); return await r.json(); }
async function apiPost(path, body){ const r= await fetch(path,{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify(body),credentials:'same-origin'}); if(!r.ok) throw new Error('HTTP '+r.status); return await r.json(); }
async function apiDelete(path){ const r= await fetch(path,{method:'DELETE',credentials:'same-origin'}); if(!r.ok && r.status!==204) throw new Error('HTTP '+r.status); return true; }
