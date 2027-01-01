package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzp extends zzacs implements zzady {
    private static final zzp zzf;
    private int zzb;
    private String zzd = "";
    private String zze = "";

    static {
        zzp zzpVar = new zzp();
        zzf = zzpVar;
        zzacs.zzaD(zzp.class, zzpVar);
    }

    private zzp() {
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzacs
    public final Object zzm(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzacs.zzaE(zzf, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001", new Object[]{"zzb", "zzd", "zze"});
        }
        if (i3 == 3) {
            return new zzp();
        }
        byte[] bArr = null;
        if (i3 == 4) {
            return new zzo(bArr);
        }
        if (i3 == 5) {
            return zzf;
        }
        throw null;
    }
}
