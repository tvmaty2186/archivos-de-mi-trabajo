package com.google.android.gms.internal.ads;

import defpackage.j2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzrh {
    private boolean zza;
    private boolean zzb;
    private boolean zzc;
    private int zzd = 0;

    public final zzrh zza(boolean z) {
        this.zza = z;
        return this;
    }

    public final zzrh zzb(boolean z) {
        this.zzb = z;
        return this;
    }

    public final zzrh zzc(boolean z) {
        this.zzc = z;
        return this;
    }

    public final zzrh zzd(int i2) {
        this.zzd = i2;
        return this;
    }

    public final zzri zze() {
        if (this.zza || !(this.zzb || this.zzc)) {
            return new zzri(this, null);
        }
        j2b.h("Secondary offload attribute fields are true but primary isFormatSupportedForOffload is false");
        return null;
    }

    public final /* synthetic */ boolean zzf() {
        return this.zza;
    }

    public final /* synthetic */ boolean zzg() {
        return this.zzb;
    }

    public final /* synthetic */ boolean zzh() {
        return this.zzc;
    }

    public final /* synthetic */ int zzi() {
        return this.zzd;
    }
}
