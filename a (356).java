package com.google.android.gms.measurement.internal;

import java.util.EnumMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class a {
    public final EnumMap a;

    public a(EnumMap enumMap) {
        EnumMap enumMap2 = new EnumMap(zzjj$zza.class);
        this.a = enumMap2;
        enumMap2.putAll(enumMap);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001b  */
    public final void a(zzjj$zza zzjj_zza, int i2) {
        zzam zzamVar = zzam.UNSET;
        if (i2 == -30) {
            zzamVar = zzam.TCF;
        } else if (i2 == -20) {
            zzamVar = zzam.API;
        } else if (i2 == -10) {
            zzamVar = zzam.MANIFEST;
        } else if (i2 == 0) {
            zzamVar = zzam.API;
        } else if (i2 == 30) {
            zzamVar = zzam.INITIALIZATION;
        }
        this.a.put(zzjj_zza, zzamVar);
    }

    public final void b(zzjj$zza zzjj_zza, zzam zzamVar) {
        this.a.put(zzjj_zza, zzamVar);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("1");
        for (zzjj$zza zzjj_zza : zzjj$zza.values()) {
            zzam zzamVar = (zzam) this.a.get(zzjj_zza);
            if (zzamVar == null) {
                zzamVar = zzam.UNSET;
            }
            sb.append(zzamVar.zzl);
        }
        return sb.toString();
    }

    public a() {
        this.a = new EnumMap(zzjj$zza.class);
    }
}
