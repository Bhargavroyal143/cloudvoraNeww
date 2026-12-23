/* CloudVora EdTech front-end. Talks to the Java API; in preview mode (window.CV_EMBED) it uses built-in data. */
(() => {
  const $ = (s, el = document) => el.querySelector(s);
  const app = $('#app');
  const esc = s => String(s ?? '').replace(/[&<>"']/g, c => ({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;'}[c]));
  const icon = (k, col, size = 28, stroke = 2) =>
    `<svg viewBox="0 0 24 24" width="${size}" height="${size}" fill="none" stroke="${col}" stroke-width="${stroke}" stroke-linecap="round" stroke-linejoin="round" aria-hidden="true">${(window.CV_ICONS || {})[k] || ''}</svg>`;
  const LINKS = {
    instagram: 'https://www.instagram.com/cloudvora1/',
    whatsapp: 'https://whatsapp.com/channel/0029Vb968XZFi8xZoBjiZA0m',
    topmate: 'https://topmate.io/cloudvora'
  };

  /* ---------- data layer ---------- */
  const call = async (action, params = {}, method = 'GET') => {
    const qs = new URLSearchParams({action, ...params});
    const r = await fetch('api.jsp?' + qs.toString(), {method, credentials: 'same-origin'});
    if (!r.ok) throw new Error(r.status);
    return r.json();
  };
  const server = {
    stats() { return call('stats'); },
    topics(q = '', s = '') { return call('topics', {q, status: s}); },
    topic(id) { return call('topic', {id}); },
    quiz(id, a) { return call('quiz', {id, answers: a.join(',')}, 'POST'); },
    progress() { return call('progress'); },
    toggle(id) { return call('toggle', {id}, 'POST'); }
  };
  const local = (() => {
    const D = window.CV_EMBED;
    const mem = {done: [], best: {}};
    const load = () => { try { return JSON.parse(localStorage.getItem('cv_progress')) || mem; } catch { return mem; } };
    const save = s => { Object.assign(mem, s); try { localStorage.setItem('cv_progress', JSON.stringify(s)); } catch {} };
    const sum = t => ({order: t.order, id: t.id, name: t.name, tagline: t.tagline, color: t.color, icon: t.icon, status: t.status, keywords: t.keywords});
    const prog = () => { const s = load(); return {completed: [...s.done].sort(), count: s.done.length, percent: Math.round(s.done.length * 100 / D.topics.length)}; };
    return {
      async stats() { return {days: 90, currentDay: 36, topics: D.topics.length, learned: D.topics.filter(t => t.status === 'LEARNED').length, coming: D.topics.filter(t => t.status === 'COMING').length}; },
      async topics(q = '', s = '') {
        const n = q.trim().toLowerCase();
        return D.topics.filter(t => !s || t.status === s).filter(t => !n || t.name.toLowerCase().includes(n) || t.tagline.toLowerCase().includes(n) || t.keywords.some(k => k.toLowerCase().includes(n))).map(sum);
      },
      async topic(id) {
        const t = D.topics.find(x => x.id === id); if (!t) throw new Error(404);
        const s = load();
        return {...sum(t), eli10: t.eli10, realLife: t.realLife, cloudvora: t.cloudvora, commands: t.commands,
          quiz: t.quiz.map(q => ({text: q.text, options: q.options})), completed: s.done.includes(id), bestScore: s.best[id] ?? -1};
      },
      async quiz(id, a) {
        const t = D.topics.find(x => x.id === id); let score = 0;
        const results = t.quiz.map((q, i) => { const ok = a[i] === q.answer; if (ok) score++; return {chosen: a[i] ?? -1, correct: q.answer, ok, explain: q.explain}; });
        const s = load(); s.best[id] = Math.max(s.best[id] ?? -1, score); save(s);
        return {score, total: t.quiz.length, results};
      },
      async progress() { return prog(); },
      async toggle(id) { const s = load(); s.done = s.done.includes(id) ? s.done.filter(x => x !== id) : [...s.done, id]; save(s); return prog(); }
    };
  })();
  const api = window.CV_EMBED ? local : server;

  /* ---------- helpers ---------- */
  const toast = msg => { const t = $('#toast'); t.textContent = msg; t.classList.add('show'); clearTimeout(toast.h); toast.h = setTimeout(() => t.classList.remove('show'), 2200); };
  async function refreshPill() {
    try { const p = await api.progress(); $('#myProgress').textContent = `✅ ${p.count}/16 · ${p.percent}%`; return p; } catch { return {completed: [], count: 0, percent: 0}; }
  }
  const card = (t, done) => `
    <a class="card tcard" style="--c:${t.color}" href="#topic-${t.id}">
      ${done ? '<span class="tick" title="Completed">✓</span>' : ''}
      <div class="ico">${icon(t.icon, t.color)}</div>
      <h3>${esc(t.name)}</h3>
      <p>${esc(t.tagline)}</p>
      <div><span class="tag ${t.status}">${t.status === 'LEARNED' ? '✅ LEARNED' : '🔒 COMING SOON'}</span></div>
      <span class="num">${String(t.order).padStart(2, '0')}</span>
    </a>`;

  /* ---------- pages ---------- */
  async function home() {
    const [s, topics, p] = await Promise.all([api.stats(), api.topics(), refreshPill()]);
    const next = topics.find(t => t.status === 'LEARNED' && !p.completed.includes(t.id)) || topics[0];
    const orbit = topics.slice(0, 8).map((t, i) => {
      const a = (i / 8) * Math.PI * 2 - Math.PI / 2;
      return `<span class="chip" style="left:calc(50% + ${Math.cos(a) * 44}% - 26px);top:calc(50% + ${Math.sin(a) * 44}% - 26px)">${icon(t.icon, t.color, 26)}</span>`;
    }).join('');
    app.innerHTML = `
      <section class="hero">
        <div>
          <span class="tag LEARNED">📍 Day ${s.currentDay} of ${s.days} · LIVE SERIES</span>
          <h1 style="margin-top:14px">Learn <span class="grad">AWS, DevOps & AI</span> in 90 days 🚀</h1>
          <p class="sub">Telugu-English lo, ELI10 style: simple words, real-life examples, and our own CloudVora app as the example for every tool.</p>
          <div class="ctas">
            <a class="btn main" href="#topic-${next.id}">▶ Continue: ${esc(next.name)}</a>
            <a class="btn ghost" href="#courses">📚 All courses</a>
          </div>
        </div>
        <div class="orb"><div class="orbit"></div>${orbit}<div class="core">DevOps<small>+ AI ✦</small></div></div>
      </section>
      <section class="stats">
        <div class="stat"><b>${s.days}</b><span>Days plan</span></div>
        <div class="stat"><b>${s.topics}</b><span>Topics</span></div>
        <div class="stat"><b>${s.learned}</b><span>✅ Already covered</span></div>
        <div class="stat"><b>${p.percent}%</b><span>Your progress</span></div>
      </section>
      <h2>Start learning 📚</h2>
      <div class="grid">${topics.slice(0, 8).map(t => card(t, p.completed.includes(t.id))).join('')}</div>
      <div style="text-align:center;margin:22px 0 44px"><a class="btn ghost" href="#courses">See all ${s.topics} topics →</a></div>
      <h2>Join the CloudVora family ❤️</h2>
      <div class="social">
        <a class="card" href="${LINKS.instagram}" target="_blank" rel="noopener"><b>📸 Instagram</b><span>@cloudvora1 · daily reels</span></a>
        <a class="card" href="${LINKS.whatsapp}" target="_blank" rel="noopener"><b>💬 WhatsApp Channel</b><span>Daily updates & notes</span></a>
        <a class="card" href="${LINKS.topmate}" target="_blank" rel="noopener"><b>🎯 Topmate</b><span>Roadmap, resume, projects</span></a>
      </div>`;
  }

  let filter = {q: '', s: ''};
  async function courses() {
    const p = await refreshPill();
    app.innerHTML = `
      <h1>All <span class="grad">Courses</span></h1>
      <p class="sub">Click any topic: simple explanation, real-life example, commands and a quick quiz.</p>
      <div class="toolbar" style="margin-top:22px">
        <input class="search" id="q" placeholder="🔍 Search: docker, pom.xml, cron..." value="${esc(filter.q)}" aria-label="Search topics">
        <div class="tabs" role="tablist">
          ${[['', 'All'], ['LEARNED', '✅ Learned'], ['COMING', '🔒 Coming']].map(([v, l]) => `<button data-s="${v}" class="${filter.s === v ? 'on' : ''}">${l}</button>`).join('')}
        </div>
      </div>
      <div class="grid" id="list"></div>`;
    const draw = async () => {
      const list = await api.topics(filter.q, filter.s);
      $('#list').innerHTML = list.length ? list.map(t => card(t, p.completed.includes(t.id))).join('') : '<div class="empty">Emi dorakaledu 😅 Vere word try cheyyandi.</div>';
    };
    $('#q').addEventListener('input', e => { filter.q = e.target.value; draw(); });
    app.querySelectorAll('.tabs button').forEach(b => b.addEventListener('click', () => {
      filter.s = b.dataset.s; app.querySelectorAll('.tabs button').forEach(x => x.classList.toggle('on', x === b)); draw();
    }));
    draw();
  }

  async function topic(id) {
    const [t, all] = await Promise.all([api.topic(id), api.topics()]);
    await refreshPill();
    const i = all.findIndex(x => x.id === id), prev = all[i - 1], next = all[i + 1];
    app.innerHTML = `
      <div style="--c:${t.color}">
        <a href="#courses" style="color:var(--muted);font-weight:700">← All courses</a>
        <div class="lhead" style="margin-top:14px">
          <div class="big">${icon(t.icon, '#fff', 52, 1.8)}</div>
          <div><span class="tag ${t.status}">${t.status === 'LEARNED' ? '✅ LEARNED' : '🔒 COMING SOON'}</span> <span class="tag" style="background:#f1f5f9">Topic ${t.order}/16</span>
            <h1>${esc(t.name)}</h1><div class="tl">= ${esc(t.tagline)}</div></div>
        </div>
        <div class="lesson">
          <div>
            <div class="card sec eli"><div class="lb" style="color:color-mix(in srgb,var(--c) 80%,#000)">🧒 SIMPLE GA CHEPPALI ANTE</div><p>${esc(t.eli10)}</p></div>
            <div class="card sec"><div class="lb" style="color:#b45309">🏠 REAL LIFE EXAMPLE</div><p>${esc(t.realLife)}</p></div>
            <div class="card sec cv"><div class="lb" style="color:#7c3aed">☁️ MANA CLOUDVORA APP LO</div><p>${esc(t.cloudvora)}</p></div>
            <div class="sec"><div class="lb" style="color:var(--muted)">🔑 KEY WORDS</div><div class="chips">${t.keywords.map(k => `<span>${esc(k)}</span>`).join('')}</div></div>
            ${t.commands ? `<div class="sec"><div class="lb" style="color:var(--muted)">💻 TRY THESE</div><div class="code"><button id="copy">Copy</button>${esc(t.commands)}</div></div>` : ''}
            <div class="card sec" id="quiz">
              <div class="lb" style="color:#7c3aed">🧠 QUICK QUIZ ${t.bestScore >= 0 ? `· best ${t.bestScore}/${t.quiz.length}` : ''}</div>
              ${t.quiz.map((q, qi) => `<div class="q"><b>${qi + 1}. ${esc(q.text)}</b>${q.options.map((o, oi) =>
                `<label class="opt" data-q="${qi}" data-o="${oi}"><input type="radio" name="q${qi}" value="${oi}"> ${esc(o)}</label>`).join('')}<div class="exp" id="e${qi}"></div></div>`).join('')}
              <button class="btn main" id="check">Check answers</button>
              <div class="score" id="score"></div>
            </div>
            <div class="pager">
              ${prev ? `<a class="btn ghost" href="#topic-${prev.id}">← ${esc(prev.name)}</a>` : '<span></span>'}
              ${next ? `<a class="btn ghost" href="#topic-${next.id}">${esc(next.name)} →</a>` : '<span></span>'}
            </div>
          </div>
          <aside class="side">
            <div class="card" style="text-align:center">
              <div class="lb" style="font-weight:900;margin-bottom:10px">Your topic status</div>
              <button class="btn ${t.completed ? 'done' : 'main'}" id="mark" style="width:100%;justify-content:center">${t.completed ? '✓ Completed' : 'Mark as complete'}</button>
            </div>
            <div class="card">
              <div style="font-weight:900;margin-bottom:8px">90 Days journey</div>
              <div class="bar"><i style="width:40%"></i></div>
              <p style="color:var(--muted);font-weight:600;margin-top:8px">Day 36 / 90 · ${t.status === 'LEARNED' ? 'idi already cover chesam ✅' : 'idi tvaralo vasthundi 🔒'}</p>
            </div>
          </aside>
        </div>
      </div>`;
    $('#copy')?.addEventListener('click', async () => {
      try { await navigator.clipboard.writeText(t.commands); toast('Copied ✅'); } catch { toast('Select chesi copy cheyyandi'); }
    });
    $('#mark').addEventListener('click', async () => {
      const p = await api.toggle(id); const done = p.completed.includes(id);
      const b = $('#mark'); b.className = 'btn ' + (done ? 'done' : 'main'); b.textContent = done ? '✓ Completed' : 'Mark as complete';
      $('#myProgress').textContent = `✅ ${p.count}/16 · ${p.percent}%`;
      toast(done ? `Super! ${t.name} complete 🎉` : 'Unmarked');
    });
    $('#check').addEventListener('click', async () => {
      const ans = t.quiz.map((_, qi) => { const c = app.querySelector(`input[name=q${qi}]:checked`); return c ? +c.value : -1; });
      if (ans.includes(-1)) { toast('Anni questions ki answer select cheyyandi'); return; }
      const r = await api.quiz(id, ans);
      r.results.forEach((x, qi) => {
        app.querySelectorAll(`.opt[data-q="${qi}"]`).forEach(l => {
          const o = +l.dataset.o; l.classList.toggle('right', o === x.correct); l.classList.toggle('wrong', o === x.chosen && !x.ok);
        });
        $('#e' + qi).textContent = (x.ok ? '✅ ' : '❌ ') + x.explain;
      });
      $('#score').textContent = `Score: ${r.score}/${r.total} ${r.score === r.total ? '🎉 Excellent!' : '💪 Malli try cheyyandi'}`;
    });
  }

  async function roadmap() {
    const [all, p] = await Promise.all([api.topics(), refreshPill()]);
    const row = t => `<a class="trow" href="#topic-${t.id}"><span class="d" style="background:color-mix(in srgb,${t.color} 14%,#fff)">${icon(t.icon, t.color, 20)}</span>
      <strong>${esc(t.name)}</strong><small>${esc(t.tagline)}</small><span>${p.completed.includes(t.id) ? '✅' : t.status === 'LEARNED' ? '▶' : '🔒'}</span></a>`;
    app.innerHTML = `
      <h1>90 Days <span class="grad">Roadmap</span> 🗺️</h1>
      <p class="sub">Cloud nundi AI project varaku, okka flow lo.</p>
      <div class="card" style="margin:24px 0;display:flex;gap:28px;align-items:center;flex-wrap:wrap">
        <div class="ring" style="--p:${p.percent}"><b>${p.percent}%</b></div>
        <div style="flex:1;min-width:240px">
          <div style="font-weight:900;font-size:20px">Your progress: ${p.count}/16 topics</div>
          <div class="bar" style="margin:10px 0"><i style="width:${p.percent}%"></i></div>
          <div style="color:var(--muted);font-weight:600">Series: Day 36 / 90. Prathi topic open chesi "Mark as complete" nokkandi.</div>
        </div>
      </div>
      <div class="timeline">
        <div class="card"><h2 style="color:#15803d">✅ Day 1–36</h2>${all.filter(t => t.status === 'LEARNED').map(row).join('')}</div>
        <div class="card"><h2>🔒 Day 37–90</h2>${all.filter(t => t.status === 'COMING').map(row).join('')}</div>
      </div>`;
  }

  async function about() {
    await refreshPill();
    app.innerHTML = `
      <h1>About <span class="grad">CloudVora</span></h1>
      <p class="sub">CloudVora is a Telugu-English learning channel: 90 Days of AWS, DevOps & AI, explained like you're 10, with real-time examples from how companies actually work.</p>
      <div class="grid" style="margin-top:26px">
        <div class="card"><b style="font-size:20px">🧒 ELI10 style</b><p style="color:var(--muted);margin-top:6px">Tiffin box, biryani parcel, alarm clock: every tool with an everyday example.</p></div>
        <div class="card"><b style="font-size:20px">☁️ One real app</b><p style="color:var(--muted);margin-top:6px">Every topic is shown on our own CloudVora app, from code push to monitoring.</p></div>
        <div class="card"><b style="font-size:20px">💼 Job-ready by Day 90</b><p style="color:var(--muted);margin-top:6px">Finish with an end-to-end DevOps + AI project for your resume.</p></div>
      </div>
      <div class="warn">⚠️ Remember: no real company asks you for money to give you a job. Never pay for a job offer.</div>
      <h2 style="margin-top:34px">Follow & connect</h2>
      <div class="social">
        <a class="card" href="${LINKS.instagram}" target="_blank" rel="noopener"><b>📸 Instagram</b><span>@cloudvora1</span></a>
        <a class="card" href="${LINKS.whatsapp}" target="_blank" rel="noopener"><b>💬 WhatsApp Channel</b><span>Join for daily updates</span></a>
        <a class="card" href="${LINKS.topmate}" target="_blank" rel="noopener"><b>🎯 Topmate</b><span>topmate.io/cloudvora</span></a>
      </div>`;
  }

  /* ---------- router ---------- */
  async function route() {
    const h = location.hash.replace(/^#\/?/, '');
    const page = h.startsWith('topic-') ? 'topic' : h.split('/')[0];
    const arg = page === 'topic' ? h.slice(6) : '';
    document.querySelectorAll('nav a').forEach(a => a.classList.toggle('on', a.dataset.nav === (page === 'topic' ? 'courses' : page || 'home')));
    try {
      if (page === 'courses') await courses();
      else if (page === 'topic' && arg) await topic(decodeURIComponent(arg));
      else if (page === 'roadmap') await roadmap();
      else if (page === 'about') await about();
      else await home();
    } catch (e) {
      app.innerHTML = `<div class="empty">Page load avvaledu 😅 <a class="btn ghost" href="#home">Home ki vellandi</a></div>`;
    }
    window.scrollTo(0, 0);
  }
  addEventListener('hashchange', route);
  route();
})();
