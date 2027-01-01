package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfxr {
    private static final zzfxr zza = new zzfxr();
    private final ArrayList zzb = new ArrayList();
    private final ArrayList zzc = new ArrayList();

    private zzfxr() {
    }

    public static zzfxr zza() {
        return zza;
    }

    public final void zzb(zzfwk zzfwkVar) {
        this.zzb.add(zzfwkVar);
    }

    public final void zzc(zzfwk zzfwkVar) {
        ArrayList arrayList = this.zzc;
        boolean zZzg = zzg();
        arrayList.add(zzfwkVar);
        if (zZzg) {
            return;
        }
        zzfxz.zza().zzc();
    }

    public final void zzd(zzfwk zzfwkVar) {
        ArrayList arrayList = this.zzb;
        boolean zZzg = zzg();
        arrayList.remove(zzfwkVar);
        this.zzc.remove(zzfwkVar);
        if (!zZzg || zzg()) {
            return;
        }
        zzfxz.zza().zze();
    }

    public final Collection zze() {
        return Collections.unmodifiableCollection(this.zzb);
    }

    public final Collection zzf() {
        return Collections.unmodifiableCollection(this.zzc);
    }

    public final boolean zzg() {
        return this.zzc.size() > 0;
    }
}
