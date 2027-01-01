package com.google.android.gms.internal.pal;

import defpackage.yz0;
import defpackage.zg0;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzpa {
    private final Class zza;
    private final Map zzb;
    private final Class zzc;

    @SafeVarargs
    public zzpa(Class cls, zzpq... zzpqVarArr) {
        this.zza = cls;
        HashMap map = new HashMap();
        for (int i2 = 0; i2 <= 0; i2++) {
            zzpq zzpqVar = zzpqVarArr[i2];
            if (map.containsKey(zzpqVar.zzb())) {
                zg0.p("KeyTypeManager constructed with duplicate factories for primitive ".concat(String.valueOf(zzpqVar.zzb().getCanonicalName())));
                throw null;
            }
            map.put(zzpqVar.zzb(), zzpqVar);
        }
        this.zzc = zzpqVarArr[0].zzb();
        this.zzb = Collections.unmodifiableMap(map);
    }

    public zzoz zza() {
        throw new UnsupportedOperationException("Creating keys is not supported.");
    }

    public abstract zzvn zzb();

    public abstract zzaef zzc(zzaby zzabyVar) throws zzadi;

    public abstract String zzd();

    public abstract void zze(zzaef zzaefVar) throws GeneralSecurityException;

    public int zzf() {
        return 1;
    }

    public final Class zzi() {
        return this.zzc;
    }

    public final Class zzj() {
        return this.zza;
    }

    public final Object zzk(zzaef zzaefVar, Class cls) throws GeneralSecurityException {
        zzpq zzpqVar = (zzpq) this.zzb.get(cls);
        if (zzpqVar != null) {
            return zzpqVar.zza(zzaefVar);
        }
        zg0.p(yz0.h("Requested primitive class ", cls.getCanonicalName(), " not supported."));
        return null;
    }

    public final Set zzl() {
        return this.zzb.keySet();
    }
}
