package com.vungle.ads.internal;

import android.content.Context;
import com.vungle.ads.BidTokenCallback;
import com.vungle.ads.SdkVersionTooLow;
import com.vungle.ads.VungleAds;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.q7c;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class y2 {
    public static void a(Context context, BidTokenCallback bidTokenCallback) {
        context.getClass();
        bidTokenCallback.getClass();
        if (com.vungle.ads.internal.util.z.a()) {
            new SdkVersionTooLow("RTB: SDK is supported only for API versions 25 and above.").logErrorNoReturnValue$vungle_ads_release();
            bidTokenCallback.onBidTokenError("RTB: SDK is supported only for API versions 25 and above.");
            return;
        }
        if (!VungleAds.INSTANCE.isInitialized()) {
            PrivacyManager privacyManager = PrivacyManager.INSTANCE;
            Context applicationContext = context.getApplicationContext();
            applicationContext.getClass();
            privacyManager.a(applicationContext);
        }
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        ((com.vungle.ads.internal.executor.d) kotlin.a.a(lazyThreadSafetyMode, new x2(context)).getValue()).a().execute(new q7c(8, bidTokenCallback, kotlin.a.a(lazyThreadSafetyMode, new w2(context))));
    }

    public static final void a(BidTokenCallback bidTokenCallback, Lazy lazy) {
        bidTokenCallback.getClass();
        lazy.getClass();
        l2 l2Var = new l2(Sdk.SDKMetric.SDKMetricType.BID_TOKEN_REQUEST_TO_RESPONSE_DURATION_MS);
        l2Var.e();
        com.vungle.ads.internal.bidding.b bVarB = ((com.vungle.ads.internal.bidding.e) lazy.getValue()).b();
        l2Var.d();
        if (bVarB.a().length() > 0) {
            bidTokenCallback.onBidTokenCollected(bVarB.a());
        } else {
            l2Var.a(Sdk.SDKMetric.SDKMetricType.BID_TOKEN_REQUEST_TO_FAIL_DURATION_MS);
            l2Var.a(bVarB.b());
            bidTokenCallback.onBidTokenError(bVarB.b());
        }
        AnalyticsClient.a(AnalyticsClient.INSTANCE, l2Var, (com.vungle.ads.internal.util.s) null, 6);
    }
}
