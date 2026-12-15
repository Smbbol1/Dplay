package com.dplay.app
object HomePage {
    val html = """<!DOCTYPE html><html><head><meta name="viewport" content="width=device-width,initial-scale=1"><style>
    body{background:#000;color:#fff;font-family:sans-serif;margin:0;padding:22px 16px;text-align:center}
    .logo{font-size:32px;font-weight:900;background:linear-gradient(90deg,#00E5FF,#7C4DFF);-webkit-background-clip:text;-webkit-text-fill-color:transparent;margin-bottom:4px}
    .sub{color:#8A94A6;font-size:13px;margin-bottom:24px}
    .grid{display:grid;grid-template-columns:repeat(2,1fr);gap:12px;max-width:460px;margin:0 auto}
    .card{background:#12151C;border:1px solid #1F2430;border-radius:16px;padding:18px 12px;text-decoration:none;color:#fff;display:flex;flex-direction:column;align-items:center;gap:8px}
    .card:active{border-color:#00E5FF;transform:scale(0.98)}
    .ico{font-size:26px}.ttl{font-weight:700;font-size:14px}.tag{font-size:11px;color:#00E5FF}
    </style></head><body><div class="logo">Dplay</div><div class="sub">Streaming & Navegaci&oacute;n Sin Anuncios</div>
    <div class="grid">
    <a class="card" href="https://youtube.com"><div class="ico">&#9654;&#65039;</div><div class="ttl">YouTube</div><div class="tag">Sin anuncios</div></a>
    <a class="card" href="https://google.com"><div class="ico">&#128269;</div><div class="ttl">Google</div><div class="tag">Buscador web</div></a>
    <a class="card" href="https://cuevana.biz"><div class="ico">&#127916;</div><div class="ttl">Cuevana</div><div class="tag">Pel&iacute;culas y Series</div></a>
    <a class="card" href="https://animeflv.net"><div class="ico">&#127884;</div><div class="ttl">AnimeFLV</div><div class="tag">Anime HD</div></a>
    <a class="card" href="https://pluto.tv"><div class="ico">&#128250;</div><div class="ttl">Pluto TV</div><div class="tag">TV en Vivo</div></a>
    <a class="card" href="https://twitch.tv"><div class="ico">&#127918;</div><div class="ttl">Twitch</div><div class="tag">Directos</div></a>
    </div></body></html>"""
}