package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzejp implements zzbvf {
    @Override // com.google.android.gms.internal.ads.zzbvf
    public final /* bridge */ /* synthetic */ JSONObject zzb(Object obj) throws JSONException {
        zzejq zzejqVar = (zzejq) obj;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkV)).booleanValue()) {
            zzccj zzccjVar = zzejqVar.zzc;
            jSONObject2.put("ad_request_url", zzccjVar.zze());
            jSONObject2.put("ad_request_post_body", zzccjVar.zzd());
        }
        zzccj zzccjVar2 = zzejqVar.zzc;
        jSONObject2.put("base_url", zzccjVar2.zzc());
        jSONObject2.put("signals", zzejqVar.zzb);
        zzejw zzejwVar = zzejqVar.zza;
        jSONObject3.put(TtmlNode.TAG_BODY, zzejwVar.zzc);
        jSONObject3.put("headers", com.google.android.gms.ads.internal.client.zzay.zza().zzm(zzejwVar.zzb));
        jSONObject3.put("response_code", zzejwVar.zza);
        jSONObject3.put("latency", zzejwVar.zzd);
        jSONObject.put("request", jSONObject2);
        jSONObject.put("response", jSONObject3);
        jSONObject.put("flags", zzccjVar2.zzh());
        return jSONObject;
    }
}
