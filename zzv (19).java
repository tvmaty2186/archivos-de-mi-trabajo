package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzv extends zzacs implements zzady {
    private static final zzv zze;
    private int zzb;
    private int zzd = 2;

    static {
        zzv zzvVar = new zzv();
        zze = zzvVar;
        zzacs.zzaD(zzv.class, zzvVar);
    }

    private zzv() {
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzacs
    public final Object zzm(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzacs.zzaE(zze, "\u0004\u0001\u0000\u0001\u001b\u001b\u0001\u0000\u0000\u0000\u001b᠌\u0000", new Object[]{"zzb", "zzd", zzw.zza});
        }
        if (i3 == 3) {
            return new zzv();
        }
        byte[] bArr = null;
        if (i3 == 4) {
            return new zzu(bArr);
        }
        if (i3 == 5) {
            return zze;
        }
        throw null;
    }
}
