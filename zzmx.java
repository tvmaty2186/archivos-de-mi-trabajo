package com.google.android.gms.internal.consent_sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzmx extends zzqm implements zzrr {
    private static final zzmx zzb;
    private int zzd;
    private int zze = 0;
    private Object zzf;
    private int zzg;
    private int zzh;
    private int zzi;

    static {
        zzmx zzmxVar = new zzmx();
        zzb = zzmxVar;
        zzqm.zzz(zzmx.class, zzmxVar);
    }

    private zzmx() {
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzqm
    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzqm.zzw(zzb, "\u0004\b\u0001\u0001\u0001\b\b\u0000\u0000\u0000\u0001င\u0000\u0002᠌\u0001\u0003᠌\u0002\u0004<\u0000\u0005<\u0000\u0006<\u0000\u0007<\u0000\b<\u0000", new Object[]{"zzf", "zze", "zzd", "zzg", "zzh", zzoq.zza(), "zzi", zzmp.zza, zzmi.class, zzml.class, zzmv.class, zzmo.class, zzms.class});
        }
        if (i3 == 3) {
            return new zzmx();
        }
        zzmw zzmwVar = null;
        if (i3 == 4) {
            return new zzmf(zzmwVar);
        }
        if (i3 == 5) {
            return zzb;
        }
        throw null;
    }
}
