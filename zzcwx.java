package com.google.android.gms.internal.ads;

import android.view.View;
import androidx.annotation.Nullable;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class zzcwx {
    private final zzcyw zza;
    private final View zzb;
    private final zzflr zzc;

    @Nullable
    private final zzcly zzd;

    public zzcwx(View view, @Nullable zzcly zzclyVar, zzcyw zzcywVar, zzflr zzflrVar) {
        this.zzb = view;
        this.zzd = zzclyVar;
        this.zza = zzcywVar;
        this.zzc = zzflrVar;
    }

    @Nullable
    public final zzcly zza() {
        return this.zzd;
    }

    public final View zzb() {
        return this.zzb;
    }

    public final zzcyw zzc() {
        return this.zza;
    }

    public final zzflr zzd() {
        return this.zzc;
    }

    public zzdfo zze(Set set) {
        return new zzdfo(set);
    }
}
