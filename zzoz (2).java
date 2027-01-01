package com.google.android.gms.internal.pal;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzoz {
    private final Class zza;

    public zzoz(Class cls) {
        this.zza = cls;
    }

    public abstract zzaef zza(zzaef zzaefVar) throws GeneralSecurityException;

    public abstract zzaef zzb(zzaby zzabyVar) throws zzadi;

    public Map zzc() throws GeneralSecurityException {
        return Collections.EMPTY_MAP;
    }

    public abstract void zzd(zzaef zzaefVar) throws GeneralSecurityException;

    public final Class zzg() {
        return this.zza;
    }
}
