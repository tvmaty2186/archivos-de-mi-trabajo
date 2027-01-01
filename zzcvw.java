package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcvw implements zzipf {
    private final zzipo zza;

    private zzcvw(zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzcvw zza(zzipo zzipoVar) {
        return new zzcvw(zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    @Nullable
    public final /* bridge */ /* synthetic */ Object zzb() {
        try {
            return new JSONObject(((zzczp) this.zza).zza().zzz);
        } catch (JSONException unused) {
            return null;
        }
    }
}
