package com.google.android.gms.internal.ads;

import defpackage.k5c;
import defpackage.zu5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdus {
    private final Executor zza;
    private final zzdun zzb;
    private final zzear zzc;

    public zzdus(Executor executor, zzdun zzdunVar, zzear zzearVar) {
        this.zza = executor;
        this.zzb = zzdunVar;
        this.zzc = zzearVar;
    }

    public final zu5 zza(JSONObject jSONObject, String str) {
        zu5 zu5VarZza;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("custom_assets");
        if (jSONArrayOptJSONArray == null) {
            return zzheh.zza(Collections.EMPTY_LIST);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdc)).booleanValue()) {
            k5c.s(zzeaf.NATIVE_ASSETS_LOADING_CUSTOM_START.zza(), this.zzc);
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArrayOptJSONArray.length();
        for (int i2 = 0; i2 < length; i2++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i2);
            if (jSONObjectOptJSONObject == null) {
                zu5VarZza = zzheh.zza(null);
            } else {
                final String strOptString = jSONObjectOptJSONObject.optString("name");
                if (strOptString == null) {
                    zu5VarZza = zzheh.zza(null);
                } else {
                    String strOptString2 = jSONObjectOptJSONObject.optString("type");
                    zu5VarZza = "string".equals(strOptString2) ? zzheh.zza(new zzdup(strOptString, jSONObjectOptJSONObject.optString("string_value"))) : "image".equals(strOptString2) ? zzheh.zzk(this.zzb.zza(jSONObjectOptJSONObject, "image_value", null), new zzgvq() { // from class: com.google.android.gms.internal.ads.zzduq
                        @Override // com.google.android.gms.internal.ads.zzgvq
                        public final /* synthetic */ Object apply(Object obj) {
                            return new zzdup(strOptString, (zzbmr) obj);
                        }
                    }, this.zza) : zzheh.zza(null);
                }
            }
            arrayList.add(zu5VarZza);
        }
        return zzheh.zzk(zzheh.zzm(arrayList), zzdur.zza, this.zza);
    }
}
