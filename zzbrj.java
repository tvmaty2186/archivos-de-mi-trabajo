package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbrj implements zzbrk {
    final /* synthetic */ zzcha zza;

    public zzbrj(zzbrl zzbrlVar, zzcha zzchaVar) {
        this.zza = zzchaVar;
        Objects.requireNonNull(zzbrlVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final void zza(JSONObject jSONObject) {
        this.zza.zzc(jSONObject);
    }

    @Override // com.google.android.gms.internal.ads.zzbrk
    public final void zzb(@Nullable String str) {
        this.zza.zzd(new zzbvb(str));
    }
}
