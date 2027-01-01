package com.google.android.gms.internal.measurement;

import android.net.Uri;
import defpackage.j2b;
import defpackage.q44;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzif {
    final String zza;
    final Uri zzb;
    final String zzc;
    final String zzd;
    final boolean zze;
    final boolean zzf;
    final boolean zzg;
    final q44 zzh;
    private final boolean zzi;

    private zzif(String str, Uri uri, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, q44 q44Var) {
        this.zza = str;
        this.zzb = uri;
        this.zzc = str2;
        this.zzd = str3;
        this.zze = z;
        this.zzf = z2;
        this.zzi = z3;
        this.zzg = z4;
        this.zzh = q44Var;
    }

    public final zzif zza() {
        return new zzif(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, true, this.zzg, this.zzh);
    }

    public final zzif zzb() {
        if (!this.zzc.isEmpty()) {
            j2b.h("Cannot set GServices prefix and skip GServices");
            return null;
        }
        q44 q44Var = this.zzh;
        if (q44Var == null) {
            return new zzif(this.zza, this.zzb, this.zzc, this.zzd, true, this.zzf, this.zzi, this.zzg, q44Var);
        }
        j2b.h("Cannot skip gservices both always and conditionally");
        return null;
    }

    public zzif(Uri uri) {
        this(null, uri, "", "", false, false, false, false, null);
    }

    public final zzhx<Double> zza(String str, double d) {
        return zzhx.zza(this, str, Double.valueOf(-3.0d), true);
    }

    public final zzhx<Long> zza(String str, long j) {
        return zzhx.zza(this, str, Long.valueOf(j), true);
    }

    public final zzhx<String> zza(String str, String str2) {
        return zzhx.zza(this, str, str2, true);
    }

    public final zzhx<Boolean> zza(String str, boolean z) {
        return zzhx.zza(this, str, Boolean.valueOf(z), true);
    }
}
