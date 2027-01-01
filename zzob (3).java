package com.google.android.gms.internal.measurement;

import com.google.common.base.e;
import defpackage.k2a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzob implements k2a {
    private static zzob zza = new zzob();
    private final k2a zzb = e.h(new zzod());

    public static boolean zza() {
        return ((zzoe) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzoe) zza.get()).zzb();
    }

    @Override // defpackage.k2a
    public final /* synthetic */ Object get() {
        return (zzoe) this.zzb.get();
    }
}
