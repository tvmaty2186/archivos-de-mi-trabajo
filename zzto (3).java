package com.google.ads.interactivemedia.v3.internal;

import defpackage.zu5;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class zzto extends zztm implements zu5 {
    @Override // defpackage.zu5
    public final void addListener(Runnable runnable, Executor executor) {
        zzc().addListener(runnable, executor);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zztm
    public /* bridge */ /* synthetic */ Future zzb() {
        throw null;
    }

    public abstract zu5 zzc();
}
