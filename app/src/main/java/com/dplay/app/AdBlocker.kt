package com.dplay.app
import android.net.Uri; import android.webkit.WebResourceResponse; import java.io.ByteArrayInputStream
object AdBlocker {
    var blockedCount = 0
    private val badHosts = listOf("doubleclick","googlesyndication","googleadservices","adnxs","popads","popcash","propellerads","exoclick","juicyads","trafficjunky","taboola","outbrain","criteo","pubmatic","rubiconproject","openx","adsterra","onclickads","monetag","hilltopads","admaven","mgid","revcontent","zedo","adsrvr","scorecardresearch","hotjar","yandex","mc.yandex","adcolony","unityads","applovin","vungle","chartboost","inmobi","smaato","tapjoy","ironsource","https://facebook.com","connect.facebook","analytics.google","googletagmanager","pagead","adsystem","adserver","banner","popup","popunder","tracking","tracker","telemetry","metrics","clickadu","tsyndicate","realsrv","bidgear","adtelligent","smartadserver","bidswitch","casalemedia","contextweb","indexww","lijit","media.net","sharethrough","sonobi","sovrn","spotxchange","teads","triplelift","undertone","yieldmo")
    fun isAd(url: String): Boolean {
        val u = url.lowercase(); val host = try { Uri.parse(u).host ?: "" } catch (_: Exception) { "" }
        if (badHosts.any { host.contains(it) || u.contains("/ads/") || u.contains("popunder") || u.contains("adserver") }) { blockedCount++; return true }
        return false
    }
    fun emptyResponse() = WebResourceResponse("text/plain", "utf-8", ByteArrayInputStream(ByteArray(0)))
}