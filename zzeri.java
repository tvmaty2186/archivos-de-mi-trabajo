package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeri implements zzenf {
    private final Map zza = new HashMap();
    private final zzdyn zzb;

    public zzeri(zzdyn zzdynVar) {
        this.zzb = zzdynVar;
    }

    @Override // com.google.android.gms.internal.ads.zzenf
    @Nullable
    public final zzeng zza(String str, JSONObject jSONObject) throws zzfmq {
        zzeng zzengVar;
        synchronized (this) {
            try {
                Map map = this.zza;
                zzengVar = (zzeng) map.get(str);
                if (zzengVar == null) {
                    zzengVar = new zzeng(this.zzb.zza(str, jSONObject), new zzeot(), str);
                    map.put(str, zzengVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzengVar;
    }
}
