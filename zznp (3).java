package com.google.android.gms.internal.measurement;

import com.google.common.base.e;
import defpackage.k2a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zznp implements k2a {
    private static zznp zza = new zznp();
    private final k2a zzb = e.h(new zznr());

    public static boolean zza() {
        return ((zzns) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzns) zza.get()).zzb();
    }

    @Override // defpackage.k2a
    public final /* synthetic */ Object get() {
        return (zzns) this.zzb.get();
    }
}
