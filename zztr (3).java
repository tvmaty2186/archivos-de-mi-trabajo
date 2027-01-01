package com.google.ads.interactivemedia.v3.internal;

import defpackage.zu5;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zztr {
    private final zzqu zza;

    public /* synthetic */ zztr(boolean z, zzqu zzquVar, byte[] bArr) {
        this.zza = zzquVar;
    }

    public final zu5 zza(Callable callable, Executor executor) {
        return new zzth(this.zza, false, executor, callable);
    }
}
