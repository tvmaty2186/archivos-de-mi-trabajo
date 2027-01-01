package com.google.android.gms.internal.pal;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public final class zzwx extends zzacz implements zzaeg {
    private static final zzwx zzb;
    private String zze = "";
    private zzadf zzf = zzacz.zzaz();

    static {
        zzwx zzwxVar = new zzwx();
        zzb = zzwxVar;
        zzacz.zzaF(zzwx.class, zzwxVar);
    }

    private zzwx() {
    }

    public static zzwx zzc() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.pal.zzacz
    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzacz.zzaE(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001Ȉ\u0002\u001b", new Object[]{"zze", "zzf", zzvw.class});
        }
        if (i3 == 3) {
            return new zzwx();
        }
        zzwv zzwvVar = null;
        if (i3 == 4) {
            return new zzww(zzwvVar);
        }
        if (i3 != 5) {
            return null;
        }
        return zzb;
    }

    public final List zzd() {
        return this.zzf;
    }
}
