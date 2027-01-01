package com.google.android.gms.internal.pal;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzacm {
    static final zzacm zza = new zzacm(true);
    private static volatile boolean zzb = false;
    private static volatile zzacm zzc;
    private final Map zzd;

    public zzacm() {
        this.zzd = new HashMap();
    }

    public static zzacm zza() {
        zzacm zzacmVar;
        zzacm zzacmVar2 = zzc;
        if (zzacmVar2 != null) {
            return zzacmVar2;
        }
        synchronized (zzacm.class) {
            try {
                zzacmVar = zzc;
                if (zzacmVar == null) {
                    zzacmVar = zza;
                    zzc = zzacmVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzacmVar;
    }

    public final zzacx zzb(zzaef zzaefVar, int i2) {
        return (zzacx) this.zzd.get(new zzacl(zzaefVar, i2));
    }

    public zzacm(boolean z) {
        this.zzd = Collections.EMPTY_MAP;
    }
}
