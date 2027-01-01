package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzbr extends zzacs implements zzady {
    private static final zzbr zzh;
    private int zzb;
    private zzada zzd = zzacs.zzaH();
    private zzabt zze = zzabt.zzb;
    private int zzf = 1;
    private int zzg = 1;

    static {
        zzbr zzbrVar = new zzbr();
        zzh = zzbrVar;
        zzacs.zzaD(zzbr.class, zzbrVar);
    }

    private zzbr() {
    }

    public static zzbq zza() {
        return (zzbq) zzh.zzax();
    }

    public final /* synthetic */ void zzb(zzabt zzabtVar) {
        zzada zzadaVar = this.zzd;
        if (!zzadaVar.zza()) {
            this.zzd = zzacs.zzaI(zzadaVar);
        }
        this.zzd.add(zzabtVar);
    }

    public final /* synthetic */ void zzc(zzabt zzabtVar) {
        this.zzb |= 1;
        this.zze = zzabtVar;
    }

    public final /* synthetic */ void zze(int i2) {
        this.zzf = 4;
        this.zzb |= 2;
    }

    public final /* synthetic */ void zzf(int i2) {
        this.zzg = i2 - 1;
        this.zzb |= 4;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzacs
    public final Object zzm(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzacs.zzaE(zzh, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u001c\u0002ည\u0000\u0003᠌\u0001\u0004᠌\u0002", new Object[]{"zzb", "zzd", "zze", "zzf", zzbl.zza, "zzg", zzbh.zza});
        }
        if (i3 == 3) {
            return new zzbr();
        }
        byte[] bArr = null;
        if (i3 == 4) {
            return new zzbq(bArr);
        }
        if (i3 == 5) {
            return zzh;
        }
        throw null;
    }
}
