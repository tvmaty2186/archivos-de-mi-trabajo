package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzar extends zzacs implements zzady {
    private static final zzar zzf;
    private int zzb;
    private int zzd;
    private long zze = -1;

    static {
        zzar zzarVar = new zzar();
        zzf = zzarVar;
        zzacs.zzaD(zzar.class, zzarVar);
    }

    private zzar() {
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzacs
    public final Object zzm(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzacs.zzaE(zzf, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001", new Object[]{"zzb", "zzd", zzah.zza, "zze"});
        }
        if (i3 == 3) {
            return new zzar();
        }
        byte[] bArr = null;
        if (i3 == 4) {
            return new zzaq(bArr);
        }
        if (i3 == 5) {
            return zzf;
        }
        throw null;
    }
}
