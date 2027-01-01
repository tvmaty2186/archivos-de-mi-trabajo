package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbvw implements zzbrk {
    private final zzcha zza;

    public zzbvw(zzbvy zzbvyVar, zzcha zzchaVar) {
        Objects.requireNonNull(zzbvyVar);
        this.zza = zzchaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final void zza(JSONObject jSONObject) {
        try {
            this.zza.zzc(jSONObject);
        } catch (IllegalStateException unused) {
        } catch (JSONException e) {
            this.zza.zzd(e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final void zzb(@Nullable String str) {
        zzcha zzchaVar = this.zza;
        try {
            if (str == null) {
                zzchaVar.zzd(new zzbvb());
            } else {
                zzchaVar.zzd(new zzbvb(str));
            }
        } catch (IllegalStateException unused) {
        }
    }
}
