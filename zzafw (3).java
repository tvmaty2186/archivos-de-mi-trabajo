package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzafw extends zzacs implements zzady {
    private static final zzafw zze;
    private long zzb;
    private long zzd;

    static {
        zzafw zzafwVar = new zzafw();
        zze = zzafwVar;
        zzacs.zzaD(zzafw.class, zzafwVar);
    }

    private zzafw() {
    }

    public static zzafv zza() {
        return (zzafv) zze.zzax();
    }

    public static zzafw zzb() {
        return zze;
    }

    public final /* synthetic */ void zzc(long j) {
        this.zzb = j;
    }

    public final /* synthetic */ void zzd(long j) {
        this.zzd = j;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzacs
    public final Object zzm(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzacs.zzaE(zze, "\u0004\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0002", new Object[]{"zzb", "zzd"});
        }
        if (i3 == 3) {
            return new zzafw();
        }
        byte[] bArr = null;
        if (i3 == 4) {
            return new zzafv(bArr);
        }
        if (i3 == 5) {
            return zze;
        }
        throw null;
    }
}
