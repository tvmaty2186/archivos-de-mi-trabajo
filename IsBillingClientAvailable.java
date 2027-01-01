package com.unity3d.ads.core.domain.billing;

import com.android.billingclient.api.BillingClient;
import defpackage.px8;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0086\u0002¨\u0006\u0006"}, d2 = {"Lcom/unity3d/ads/core/domain/billing/IsBillingClientAvailable;", "", "<init>", "()V", "invoke", "", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IsBillingClientAvailable {
    public final boolean invoke() {
        Object objH;
        try {
            objH = Result.m806constructorimpl(BillingClient.class);
        } catch (Throwable th) {
            px8 px8Var = Result.Companion;
            objH = y02.h(th);
        }
        return Result.m813isSuccessimpl(objH);
    }
}
