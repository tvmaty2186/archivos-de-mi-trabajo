package com.google.android.gms.internal.ads;

import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbpo implements zzbqs {
    @Override // com.google.android.gms.internal.ads.zzbqs
    public final /* bridge */ /* synthetic */ void zza(Object obj, Map map) {
        JSONObject jSONObjectZzd;
        zzcly zzclyVar = (zzcly) obj;
        zzbmt zzbmtVarZzar = zzclyVar.zzar();
        if (zzbmtVarZzar == null || (jSONObjectZzd = zzbmtVarZzar.zzd()) == null) {
            zzclyVar.zzd("nativeClickMetaReady", new JSONObject());
        } else {
            zzclyVar.zzd("nativeClickMetaReady", jSONObjectZzd);
        }
    }
}
