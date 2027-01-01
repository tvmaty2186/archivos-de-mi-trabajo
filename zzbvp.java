package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbvp implements zzbrk {
    final /* synthetic */ zzbvq zza;
    private final zzbus zzb;
    private final zzcha zzc;

    public zzbvp(zzbvq zzbvqVar, zzbus zzbusVar, zzcha zzchaVar) {
        Objects.requireNonNull(zzbvqVar);
        this.zza = zzbvqVar;
        this.zzb = zzbusVar;
        this.zzc = zzchaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final void zza(JSONObject jSONObject) {
        try {
            try {
                this.zzc.zzc(this.zza.zzd().zza(jSONObject));
            } catch (IllegalStateException unused) {
            } catch (JSONException e) {
                this.zzc.zzd(e);
            }
        } finally {
            this.zzb.zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final void zzb(@Nullable String str) {
        zzcha zzchaVar = this.zzc;
        try {
            if (str == null) {
                zzchaVar.zzd(new zzbvb());
            } else {
                zzchaVar.zzd(new zzbvb(str));
            }
        } catch (IllegalStateException unused) {
        } finally {
            this.zzb.zza();
        }
    }
}
