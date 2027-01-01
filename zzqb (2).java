package com.google.android.gms.internal.pal;

import defpackage.yz0;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzqb {
    private final Map zza;
    private final Map zzb;
    private final Map zzc;
    private final Map zzd;

    public /* synthetic */ zzqb(zzpv zzpvVar, zzqa zzqaVar) {
        this.zza = new HashMap(zzpvVar.zza);
        this.zzb = new HashMap(zzpvVar.zzb);
        this.zzc = new HashMap(zzpvVar.zzc);
        this.zzd = new HashMap(zzpvVar.zzd);
    }

    public final zzka zza(zzpu zzpuVar, zzlg zzlgVar) throws GeneralSecurityException {
        zzpx zzpxVar = new zzpx(zzpuVar.getClass(), zzpuVar.zzb(), null);
        if (this.zzb.containsKey(zzpxVar)) {
            return ((zzou) this.zzb.get(zzpxVar)).zza(zzpuVar, zzlgVar);
        }
        throw new GeneralSecurityException(yz0.h("No Key Parser for requested key type ", zzpxVar.toString(), " available"));
    }
}
