const CACHE="ventas-polos-v3";
const FILES=["./","index.html","manifest.json","xlsx.bundle.js","jspdf.umd.min.js","jspdf.plugin.autotable.min.js","icon-180.png","icon-192.png","icon-512.png"];
self.addEventListener("install",e=>{e.waitUntil(caches.open(CACHE).then(c=>c.addAll(FILES)));self.skipWaiting()});
self.addEventListener("activate",e=>{e.waitUntil(caches.keys().then(ks=>Promise.all(ks.filter(k=>k!==CACHE).map(k=>caches.delete(k)))));self.clients.claim()});
// red primero (para recibir actualizaciones); si no hay internet, usa lo guardado
self.addEventListener("fetch",e=>{if(e.request.method!=="GET") return;
  e.respondWith(fetch(e.request).then(r=>{const c=r.clone(); caches.open(CACHE).then(x=>x.put(e.request,c)); return r}).catch(()=>caches.match(e.request,{ignoreSearch:true}).then(r=>r||caches.match("index.html"))))});
