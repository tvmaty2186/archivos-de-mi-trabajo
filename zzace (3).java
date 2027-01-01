package com.google.ads.interactivemedia.v3.internal;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzace {
    static final zzace zza = new zzace(true);
    public static final /* synthetic */ int zzb = 0;
    private static volatile boolean zzc = false;
    private static volatile zzace zzd;
    private final Map zze;

    public zzace() {
        this.zze = new HashMap();
    }

    public static zzace zza() {
        int i2 = zzabi.zza;
        return zza;
    }

    public static zzace zzb() {
        zzace zzaceVar = zzd;
        if (zzaceVar != null) {
            return zzaceVar;
        }
        synchronized (zzace.class) {
            try {
                zzace zzaceVar2 = zzd;
                if (zzaceVar2 != null) {
                    return zzaceVar2;
                }
                int i2 = zzabi.zza;
                zzace zzaceVarZzb = zzacm.zzb(zzace.class);
                zzd = zzaceVarZzb;
                return zzaceVarZzb;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final zzacr zzc(zzadx zzadxVar, int i2) {
        return (zzacr) this.zze.get(new zzacd(zzadxVar, i2));
    }

    public zzace(boolean z) {
        this.zze = Collections.EMPTY_MAP;
    }
}
