package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzji extends zzfu implements zzhc {
    private static final zzji zzb;

    static {
        zzji zzjiVar = new zzji();
        zzb = zzjiVar;
        zzfu.zzB(zzji.class, zzjiVar);
    }

    private zzji() {
    }

    public static zzji zzb() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfu
    public final Object zzd(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        zzjh zzjhVar = null;
        if (i3 == 2) {
            return zzfu.zzy(zzb, "\u0004\u0000", null);
        }
        if (i3 == 3) {
            return new zzji();
        }
        if (i3 == 4) {
            return new zzjg(zzjhVar);
        }
        if (i3 == 5) {
            return zzb;
        }
        throw null;
    }
}
