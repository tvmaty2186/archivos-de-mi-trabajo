package com.unity3d.ads.adplayer;

import defpackage.abc;
import defpackage.ns1;
import defpackage.ps1;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u000e"}, d2 = {"Lcom/unity3d/ads/adplayer/AdPlayerScope;", "Lws1;", "Lns1;", "defaultDispatcher", "Lps1;", "sdkErrorHandler", "<init>", "(Lns1;Lps1;)V", "Lns1;", "Lps1;", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AdPlayerScope implements ws1 {
    private final /* synthetic */ ws1 $$delegate_0;

    @NotNull
    private final ns1 defaultDispatcher;

    @NotNull
    private final ps1 sdkErrorHandler;

    public AdPlayerScope(@NotNull ns1 ns1Var, @NotNull ps1 ps1Var) {
        ns1Var.getClass();
        ps1Var.getClass();
        this.$$delegate_0 = abc.b(ns1Var.plus(ps1Var));
        this.defaultDispatcher = ns1Var;
        this.sdkErrorHandler = ps1Var;
    }

    @Override // defpackage.ws1
    @NotNull
    /* JADX INFO: renamed from: getCoroutineContext */
    public CoroutineContext getB() {
        return this.$$delegate_0.getB();
    }
}
