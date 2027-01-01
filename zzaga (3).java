package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzaga extends zzacs implements zzady {
    private static final zzaga zzf;
    private int zzb;
    private int zzd;
    private int zze;

    static {
        zzaga zzagaVar = new zzaga();
        zzf = zzagaVar;
        zzacs.zzaD(zzaga.class, zzagaVar);
    }

    private zzaga() {
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzacs
    public final Object zzm(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzacs.zzaE(zzf, "\u0004\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u0004\u0002\u0004\u0003\u0004", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i3 == 3) {
            return new zzaga();
        }
        byte[] bArr = null;
        if (i3 == 4) {
            return new zzafz(bArr);
        }
        if (i3 == 5) {
            return zzf;
        }
        throw null;
    }
}
