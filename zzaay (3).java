package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzaay {
    public static final boolean zza;
    public static final zzvq zzb;
    public static final zzvq zzc;
    public static final zzvq zzd;

    static {
        boolean z;
        zzvq zzvqVar;
        try {
            Class.forName("java.sql.Date");
            z = true;
        } catch (ClassNotFoundException unused) {
            z = false;
        }
        zza = z;
        if (z) {
            int i2 = zzaaw.zzb;
            int i3 = zzaax.zzb;
            zzb = zzaar.zza;
            zzc = zzaat.zza;
            zzvqVar = zzaav.zza;
        } else {
            zzvqVar = null;
            zzb = null;
            zzc = null;
        }
        zzd = zzvqVar;
    }
}
