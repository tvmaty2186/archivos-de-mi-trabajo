package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzaz extends zzacs implements zzady {
    private static final zzaz zzl;
    private int zzb;
    private long zzd = -1;
    private long zze = -1;
    private long zzf = -1;
    private long zzg = -1;
    private long zzh = -1;
    private long zzi = -1;
    private long zzj = -1;
    private long zzk = -1;

    static {
        zzaz zzazVar = new zzaz();
        zzl = zzazVar;
        zzacs.zzaD(zzaz.class, zzazVar);
    }

    private zzaz() {
    }

    public static zzay zza() {
        return (zzay) zzl.zzax();
    }

    public final /* synthetic */ void zzb(long j) {
        this.zzb |= 1;
        this.zzd = j;
    }

    public final /* synthetic */ void zzc(long j) {
        this.zzb |= 4;
        this.zzf = j;
    }

    public final /* synthetic */ void zzd(long j) {
        this.zzb |= 8;
        this.zzg = j;
    }

    public final /* synthetic */ void zze(long j) {
        this.zzb |= 16;
        this.zzh = j;
    }

    public final /* synthetic */ void zzf(long j) {
        this.zzb |= 32;
        this.zzi = j;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzacs
    public final Object zzm(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzacs.zzaE(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဂ\u0007", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i3 == 3) {
            return new zzaz();
        }
        byte[] bArr = null;
        if (i3 == 4) {
            return new zzay(bArr);
        }
        if (i3 == 5) {
            return zzl;
        }
        throw null;
    }
}
