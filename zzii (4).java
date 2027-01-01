package com.google.android.gms.internal.measurement;

import com.google.common.collect.ImmutableMultimap;
import defpackage.xz8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzii {
    private final boolean zza;

    public zzii(zzil zzilVar) {
        xz8.o(zzilVar, "BuildInfo must be non-null");
        this.zza = !zzilVar.zza();
    }

    public final boolean zza(String str) {
        xz8.o(str, "flagName must not be null");
        if (this.zza) {
            return ((ImmutableMultimap) zzik.zza.get()).containsValue(str);
        }
        return true;
    }
}
