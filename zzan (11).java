package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzan extends zzacs implements zzady {
    private static final zzan zze;
    private int zzb;
    private long zzd = -1;

    static {
        zzan zzanVar = new zzan();
        zze = zzanVar;
        zzacs.zzaD(zzan.class, zzanVar);
    }

    private zzan() {
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzacs
    public final Object zzm(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzacs.zzaE(zze, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001ဂ\u0000", new Object[]{"zzb", "zzd"});
        }
        if (i3 == 3) {
            return new zzan();
        }
        byte[] bArr = null;
        if (i3 == 4) {
            return new zzam(bArr);
        }
        if (i3 == 5) {
            return zze;
        }
        throw null;
    }
}
