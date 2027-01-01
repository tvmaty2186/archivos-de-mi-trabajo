package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzkc extends zzfu implements zzhc {
    private static final zzkc zzb;
    private int zzd;
    private int zze;
    private String zzf = "";

    static {
        zzkc zzkcVar = new zzkc();
        zzb = zzkcVar;
        zzfu.zzB(zzkc.class, zzkcVar);
    }

    private zzkc() {
    }

    @Override // com.google.android.gms.internal.play_billing.zzfu
    public final Object zzd(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzfu.zzy(zzb, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zzd", "zze", zzkb.zza, "zzf"});
        }
        if (i3 == 3) {
            return new zzkc();
        }
        zzkd zzkdVar = null;
        if (i3 == 4) {
            return new zzka(zzkdVar);
        }
        if (i3 == 5) {
            return zzb;
        }
        throw null;
    }
}
