package com.google.android.gms.internal.ads;

import defpackage.j2b;
import defpackage.jl5;
import defpackage.js1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzasd {
    private final String zza;
    private final int zzb;
    private final int zzc;
    private int zzd;
    private String zze;

    public zzasd(int i2, int i3, int i4) {
        this.zza = i2 != Integer.MIN_VALUE ? js1.k(new StringBuilder(String.valueOf(i2).length() + 1), "/", i2) : "";
        this.zzb = i3;
        this.zzc = i4;
        this.zzd = Integer.MIN_VALUE;
        this.zze = "";
    }

    private final void zzd() {
        if (this.zzd != Integer.MIN_VALUE) {
            return;
        }
        j2b.h("generateNewId() must be called before retrieving ids.");
    }

    public final void zza() {
        int i2 = this.zzd;
        int i3 = i2 == Integer.MIN_VALUE ? this.zzb : i2 + this.zzc;
        this.zzd = i3;
        String str = this.zza;
        this.zze = jl5.j(new StringBuilder(str.length() + String.valueOf(i3).length()), str, i3);
    }

    public final int zzb() {
        zzd();
        return this.zzd;
    }

    public final String zzc() {
        zzd();
        return this.zze;
    }
}
