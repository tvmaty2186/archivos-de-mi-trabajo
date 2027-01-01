package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaug {

    @Nullable
    public final Object zza;

    @Nullable
    public final zzatj zzb;

    @Nullable
    public final zzauj zzc;
    public boolean zzd;

    private zzaug(zzauj zzaujVar) {
        this.zzd = false;
        this.zza = null;
        this.zzb = null;
        this.zzc = zzaujVar;
    }

    public static zzaug zza(@Nullable Object obj, @Nullable zzatj zzatjVar) {
        return new zzaug(obj, zzatjVar);
    }

    public static zzaug zzb(zzauj zzaujVar) {
        return new zzaug(zzaujVar);
    }

    public final boolean zzc() {
        return this.zzc == null;
    }

    private zzaug(@Nullable Object obj, @Nullable zzatj zzatjVar) {
        this.zzd = false;
        this.zza = obj;
        this.zzb = zzatjVar;
        this.zzc = null;
    }
}
