package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zziw extends zzfu implements zzhc {
    private static final zziw zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private zzjf zzh;
    private int zzi;

    static {
        zziw zziwVar = new zziw();
        zzb = zziwVar;
        zzfu.zzB(zziw.class, zziwVar);
    }

    private zziw() {
    }

    public static /* synthetic */ void zzG(zziw zziwVar, zzke zzkeVar) {
        zzkeVar.getClass();
        zziwVar.zzf = zzkeVar;
        zziwVar.zze = 7;
    }

    public static /* synthetic */ void zzH(zziw zziwVar, zzku zzkuVar) {
        zzkuVar.getClass();
        zziwVar.zzf = zzkuVar;
        zziwVar.zze = 6;
    }

    public static /* synthetic */ void zzI(zziw zziwVar, int i2) {
        zziwVar.zzg = i2 - 1;
        zziwVar.zzd |= 1;
    }

    public static zziu zza() {
        return (zziu) zzb.zzp();
    }

    public static zziw zzc(byte[] bArr) throws zzgc {
        return (zziw) zzfu.zzt(zzb, bArr);
    }

    public static /* synthetic */ void zzf(zziw zziwVar, zzjk zzjkVar) {
        zziwVar.zzi = zzjkVar.zza();
        zziwVar.zzd |= 4;
    }

    public static /* synthetic */ void zzg(zziw zziwVar, zzjf zzjfVar) {
        zzjfVar.getClass();
        zziwVar.zzh = zzjfVar;
        zziwVar.zzd |= 2;
    }

    public static /* synthetic */ void zzh(zziw zziwVar, zzjy zzjyVar) {
        zzjyVar.getClass();
        zziwVar.zzf = zzjyVar;
        zziwVar.zze = 4;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfu
    public final Object zzd(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzfu.zzy(zzb, "\u0004\u0006\u0001\u0001\u0001\u0007\u0006\u0000\u0000\u0000\u0001᠌\u0000\u0002ဉ\u0001\u0004<\u0000\u0005᠌\u0002\u0006<\u0000\u0007<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", zzix.zza, "zzh", zzjy.class, "zzi", zzjj.zza, zzku.class, zzke.class});
        }
        if (i3 == 3) {
            return new zziw();
        }
        zziv zzivVar = null;
        if (i3 == 4) {
            return new zziu(zzivVar);
        }
        if (i3 == 5) {
            return zzb;
        }
        throw null;
    }

    public final zzke zze() {
        return this.zze == 7 ? (zzke) this.zzf : zzke.zzb();
    }
}
