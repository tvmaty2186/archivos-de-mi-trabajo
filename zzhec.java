package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class zzhec extends zzhea implements zu5 {
    @Override // defpackage.zu5
    public final void addListener(Runnable runnable, Executor executor) {
        zzc().addListener(runnable, executor);
    }

    @Override // com.google.android.gms.internal.ads.zzhea
    public /* bridge */ /* synthetic */ Future zza() {
        throw null;
    }

    public abstract zu5 zzc();
}
