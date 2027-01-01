package com.google.android.gms.internal.ads;

import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final /* synthetic */ class zzawt implements Supplier {
    private final /* synthetic */ int zzc;
    public static final /* synthetic */ zzawt zzb = new zzawt(1);
    static final /* synthetic */ zzawt zza = new zzawt(0);

    private /* synthetic */ zzawt(int i2) {
        this.zzc = i2;
    }

    @Override // java.util.function.Supplier
    public final /* synthetic */ Object get() {
        return this.zzc != 0 ? zzaxj.zza(null) : new zzaww();
    }
}
