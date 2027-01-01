package com.unity3d.ads.core.data.repository;

import defpackage.os1;
import defpackage.ps1;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/unity3d/ads/core/data/repository/OrientationRepository$special$$inlined$CoroutineExceptionHandler$1", "Lkotlin/coroutines/a;", "Lps1;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OrientationRepository$special$$inlined$CoroutineExceptionHandler$1 extends a implements ps1 {
    final /* synthetic */ OrientationRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OrientationRepository$special$$inlined$CoroutineExceptionHandler$1(os1 os1Var, OrientationRepository orientationRepository) {
        super(os1Var);
        this.this$0 = orientationRepository;
    }

    @Override // defpackage.ps1
    public void handleException(CoroutineContext context, Throwable exception) {
        this.this$0.logger.error("Unity Ads failed to track the resumed activity orientation", exception);
    }
}
