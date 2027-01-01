package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzafm extends zzacs implements zzady {
    private static final zzafm zzd;
    private zzacy zzb = zzacs.zzaG();

    static {
        zzafm zzafmVar = new zzafm();
        zzd = zzafmVar;
        zzacs.zzaD(zzafm.class, zzafmVar);
    }

    private zzafm() {
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzacs
    public final Object zzm(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzacs.zzaE(zzd, "\u0004\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001ࠬ", new Object[]{"zzb", zzafn.zza});
        }
        if (i3 == 3) {
            return new zzafm();
        }
        byte[] bArr = null;
        if (i3 == 4) {
            return new zzafl(bArr);
        }
        if (i3 == 5) {
            return zzd;
        }
        throw null;
    }
}
