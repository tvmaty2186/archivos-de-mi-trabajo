package com.cms.ad.sdk.interceptor.unit;

import com.cms.ad.sdk.request.AdLinkInfo;
import com.cms.ad.sdk.request.AdUnitState;
import com.cms.ad.sdk.strategy.CoroutineResult;
import defpackage.u44;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements u44 {
    @Override // defpackage.u44
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        return UnitRequestInterceptor.AnonymousClass1.invokeSuspend$lambda$0((CoroutineResult) obj, (AdLinkInfo) obj2, (AdUnitState) obj3);
    }
}
