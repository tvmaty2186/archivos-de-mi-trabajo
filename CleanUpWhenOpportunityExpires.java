package com.unity3d.ads.core.domain;

import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy;
import com.unity3d.ads.core.log.Logger;
import defpackage.abc;
import defpackage.ki1;
import defpackage.m81;
import defpackage.ns1;
import defpackage.os1;
import defpackage.ps1;
import defpackage.rv;
import defpackage.ws1;
import defpackage.xh5;
import defpackage.yt9;
import defpackage.zg0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.f;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0086\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/unity3d/ads/core/domain/CleanUpWhenOpportunityExpires;", "", "Lns1;", "defaultDispatcher", "Lcom/unity3d/ads/core/log/Logger;", "logger", "Lcom/unity3d/ads/core/domain/adload/PreShowWebViewStrategy;", "preShowStrategy", "<init>", "(Lns1;Lcom/unity3d/ads/core/log/Logger;Lcom/unity3d/ads/core/domain/adload/PreShowWebViewStrategy;)V", "Lcom/unity3d/ads/core/data/model/AdObject;", "adObject", "", "invoke", "(Lcom/unity3d/ads/core/data/model/AdObject;)V", "Lcom/unity3d/ads/core/log/Logger;", "Lcom/unity3d/ads/core/domain/adload/PreShowWebViewStrategy;", "Lps1;", "coroutineExceptionHandler", "Lps1;", "Lws1;", "coroutineScope", "Lws1;", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CleanUpWhenOpportunityExpires {

    @NotNull
    private final ps1 coroutineExceptionHandler;

    @NotNull
    private final ws1 coroutineScope;

    @NotNull
    private final Logger logger;

    @NotNull
    private final PreShowWebViewStrategy preShowStrategy;

    public CleanUpWhenOpportunityExpires(@NotNull ns1 ns1Var, @NotNull Logger logger, @NotNull PreShowWebViewStrategy preShowWebViewStrategy) {
        ns1Var.getClass();
        logger.getClass();
        preShowWebViewStrategy.getClass();
        this.logger = logger;
        this.preShowStrategy = preShowWebViewStrategy;
        CleanUpWhenOpportunityExpires$special$$inlined$CoroutineExceptionHandler$1 cleanUpWhenOpportunityExpires$special$$inlined$CoroutineExceptionHandler$1 = new CleanUpWhenOpportunityExpires$special$$inlined$CoroutineExceptionHandler$1(os1.a, this);
        this.coroutineExceptionHandler = cleanUpWhenOpportunityExpires$special$$inlined$CoroutineExceptionHandler$1;
        this.coroutineScope = abc.b(f.plus(rv.b(), ns1Var).plus(cleanUpWhenOpportunityExpires$special$$inlined$CoroutineExceptionHandler$1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2(xh5 xh5Var, Throwable th) {
        xh5Var.h(null);
        return Unit.a;
    }

    public final void invoke(@NotNull AdObject adObject) {
        ws1 adScope;
        adObject.getClass();
        if (adObject.getAdScope() == null) {
            zg0.p("AdObject does not have an adScope.");
            return;
        }
        yt9 yt9VarC = ki1.C(this.coroutineScope, null, null, new CleanUpWhenOpportunityExpires$invoke$job$1(adObject, this, null), 3);
        AdPlayer adPlayer = adObject.getAdPlayer();
        if (adPlayer == null || (adScope = adPlayer.getScope()) == null) {
            adScope = adObject.getAdScope();
        }
        kotlinx.coroutines.c.f(adScope.getB()).r(new m81(yt9VarC, 0));
    }
}
