package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzat extends zzacs implements zzady {
    private static final zzat zzg;
    private int zzb;
    private long zzd = -1;
    private long zze = -1;
    private long zzf = -1;

    static {
        zzat zzatVar = new zzat();
        zzg = zzatVar;
        zzacs.zzaD(zzat.class, zzatVar);
    }

    private zzat() {
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzacs
    public final Object zzm(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzacs.zzaE(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002", new Object[]{"zzb", "zzd", "zze", "zzf"});
        }
        if (i3 == 3) {
            return new zzat();
        }
        byte[] bArr = null;
        if (i3 == 4) {
            return new zzas(bArr);
        }
        if (i3 == 5) {
            return zzg;
        }
        throw null;
    }
}
