package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzja extends zzfu implements zzhc {
    private static final zzja zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;

    static {
        zzja zzjaVar = new zzja();
        zzb = zzjaVar;
        zzfu.zzB(zzja.class, zzjaVar);
    }

    private zzja() {
    }

    public static /* synthetic */ void zzG(zzja zzjaVar, int i2) {
        zzjaVar.zzg = i2 - 1;
        zzjaVar.zzd |= 1;
    }

    public static zziy zza() {
        return (zziy) zzb.zzp();
    }

    public static /* synthetic */ void zze(zzja zzjaVar, zzjk zzjkVar) {
        zzjaVar.zzh = zzjkVar.zza();
        zzjaVar.zzd |= 2;
    }

    public static /* synthetic */ void zzf(zzja zzjaVar, zzjy zzjyVar) {
        zzjyVar.getClass();
        zzjaVar.zzf = zzjyVar;
        zzjaVar.zze = 2;
    }

    public static /* synthetic */ void zzg(zzja zzjaVar, zzke zzkeVar) {
        zzkeVar.getClass();
        zzjaVar.zzf = zzkeVar;
        zzjaVar.zze = 4;
    }

    public static /* synthetic */ void zzh(zzja zzjaVar, zzku zzkuVar) {
        zzkuVar.getClass();
        zzjaVar.zzf = zzkuVar;
        zzjaVar.zze = 3;
    }

    public final zzke zzc() {
        return this.zze == 4 ? (zzke) this.zzf : zzke.zzb();
    }

    @Override // com.google.android.gms.internal.play_billing.zzfu
    public final Object zzd(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzfu.zzy(zzb, "\u0004\u0005\u0001\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001᠌\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005᠌\u0001", new Object[]{"zzf", "zze", "zzd", "zzg", zzix.zza, zzjy.class, zzku.class, zzke.class, "zzh", zzjj.zza});
        }
        if (i3 == 3) {
            return new zzja();
        }
        zziz zzizVar = null;
        if (i3 == 4) {
            return new zziy(zzizVar);
        }
        if (i3 == 5) {
            return zzb;
        }
        throw null;
    }
}
