package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzbe extends zzacs implements zzady {
    private static final zzbe zzh;
    private int zzb;
    private zzabt zzd;
    private zzabt zze;
    private zzabt zzf;
    private zzabt zzg;

    static {
        zzbe zzbeVar = new zzbe();
        zzh = zzbeVar;
        zzacs.zzaD(zzbe.class, zzbeVar);
    }

    private zzbe() {
        zzabt zzabtVar = zzabt.zzb;
        this.zzd = zzabtVar;
        this.zze = zzabtVar;
        this.zzf = zzabtVar;
        this.zzg = zzabtVar;
    }

    public static zzbe zze(byte[] bArr, zzace zzaceVar) throws zzadd {
        return (zzbe) zzacs.zzaL(zzh, bArr, zzaceVar);
    }

    public static zzbd zzf() {
        return (zzbd) zzh.zzax();
    }

    public final zzabt zza() {
        return this.zzd;
    }

    public final zzabt zzb() {
        return this.zze;
    }

    public final zzabt zzc() {
        return this.zzf;
    }

    public final zzabt zzd() {
        return this.zzg;
    }

    public final /* synthetic */ void zzg(zzabt zzabtVar) {
        this.zzb |= 1;
        this.zzd = zzabtVar;
    }

    public final /* synthetic */ void zzh(zzabt zzabtVar) {
        this.zzb |= 2;
        this.zze = zzabtVar;
    }

    public final /* synthetic */ void zzi(zzabt zzabtVar) {
        this.zzb |= 4;
        this.zzf = zzabtVar;
    }

    public final /* synthetic */ void zzj(zzabt zzabtVar) {
        this.zzb |= 8;
        this.zzg = zzabtVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzacs
    public final Object zzm(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzacs.zzaE(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001ည\u0000\u0002ည\u0001\u0003ည\u0002\u0004ည\u0003", new Object[]{"zzb", "zzd", "zze", "zzf", "zzg"});
        }
        if (i3 == 3) {
            return new zzbe();
        }
        byte[] bArr = null;
        if (i3 == 4) {
            return new zzbd(bArr);
        }
        if (i3 == 5) {
            return zzh;
        }
        throw null;
    }
}
