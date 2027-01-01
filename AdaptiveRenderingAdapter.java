package io.bidmachine.ads.networks.adaptiverendering;

import android.content.Context;
import defpackage.ds8;
import defpackage.gp6;
import defpackage.mq5;
import defpackage.n39;
import defpackage.of;
import defpackage.oz;
import defpackage.pf;
import defpackage.pra;
import defpackage.qra;
import defpackage.sra;
import defpackage.t6c;
import io.bidmachine.AdsType;
import io.bidmachine.ContextProvider;
import io.bidmachine.HeaderBiddingAdRequestParams;
import io.bidmachine.HeaderBiddingAdapter;
import io.bidmachine.HeaderBiddingCollectParamsCallback;
import io.bidmachine.InitializationParams;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.NetworkConfigParams;
import io.bidmachine.NetworkInitializationCallback;
import io.bidmachine.iab.mraid.e;
import io.bidmachine.internal.g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/bidmachine/ads/networks/adaptiverendering/AdaptiveRenderingAdapter;", "Lio/bidmachine/HeaderBiddingAdapter;", "<init>", "()V", "bidmachine-android-sdk_ba_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AdaptiveRenderingAdapter extends HeaderBiddingAdapter {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class a extends Lambda implements Function0 {
        final /* synthetic */ Context a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Context context) {
            super(0);
            this.a = context;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.util.cache.a invoke() {
            return g.a(this.a);
        }
    }

    public AdaptiveRenderingAdapter() {
        super("adaptive_rendering", "3.8.0", "3.8.0.1", 1, new AdsType[]{AdsType.Banner, AdsType.Interstitial, AdsType.Rewarded});
    }

    @Override // io.bidmachine.NetworkAdapter
    public final qra createBanner() {
        return new of();
    }

    @Override // io.bidmachine.NetworkAdapter
    public final sra createInterstitial() {
        return new pf();
    }

    @Override // io.bidmachine.NetworkAdapter
    public final sra createRewarded() {
        return new pf();
    }

    @Override // io.bidmachine.NetworkAdapter
    public final boolean isNetworkInitializationStatusCheckSupported() {
        return false;
    }

    @Override // io.bidmachine.NetworkAdapter
    public final boolean isNetworkInitialized(ContextProvider contextProvider) {
        contextProvider.getClass();
        return false;
    }

    @Override // io.bidmachine.HeaderBiddingAdapter
    public final void onCollectHeaderBiddingParams(ContextProvider contextProvider, pra praVar, NetworkAdUnit networkAdUnit, HeaderBiddingAdRequestParams headerBiddingAdRequestParams, HeaderBiddingCollectParamsCallback headerBiddingCollectParamsCallback) {
        contextProvider.getClass();
        praVar.getClass();
        networkAdUnit.getClass();
        headerBiddingAdRequestParams.getClass();
        headerBiddingCollectParamsCallback.getClass();
        HashMap map = new HashMap();
        Context applicationContext = contextProvider.getApplicationContext();
        List listAsList = Arrays.asList(n39.b);
        Context applicationContext2 = applicationContext.getApplicationContext();
        boolean z = gp6.a("sms", listAsList) && applicationContext2.getPackageManager().hasSystemFeature("android.hardware.telephony");
        boolean z2 = gp6.a("tel", listAsList) && applicationContext2.getPackageManager().hasSystemFeature("android.hardware.telephony");
        boolean zA = gp6.a("inlineVideo", listAsList);
        boolean zA2 = gp6.a("calendar", listAsList);
        boolean zA3 = gp6.a("storePicture", listAsList);
        ArrayList arrayList = new ArrayList();
        if (z2) {
            arrayList.add("tel");
        }
        if (z) {
            arrayList.add("sms");
        }
        if (zA) {
            arrayList.add("inlineVideo");
        }
        if (zA2) {
            arrayList.add("calendar");
        }
        if (zA3) {
            arrayList.add("storePicture");
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        strArr.getClass();
        map.put("features", oz.F(strArr, ",", null, 62));
        headerBiddingCollectParamsCallback.onCollectFinished(map);
    }

    @Override // io.bidmachine.NetworkAdapter
    public final void onNetworkInitialize(ContextProvider contextProvider, InitializationParams initializationParams, NetworkConfigParams networkConfigParams, NetworkInitializationCallback networkInitializationCallback) {
        contextProvider.getClass();
        initializationParams.getClass();
        networkConfigParams.getClass();
        networkInitializationCallback.getClass();
        Context applicationContext = contextProvider.getApplicationContext();
        applicationContext.getClass();
        t6c.a(applicationContext);
        AtomicBoolean atomicBoolean = io.bidmachine.rendering.a.a;
        ds8 ds8Var = new ds8(4);
        a aVar = new a(applicationContext);
        applicationContext.getClass();
        if (io.bidmachine.rendering.a.a.compareAndSet(false, true)) {
            io.bidmachine.rendering.a.c = ds8Var;
            io.bidmachine.rendering.a.d = aVar;
        }
        networkInitializationCallback.onSuccess();
    }

    @Override // io.bidmachine.NetworkAdapter
    public final void setLogging(boolean z) {
        AtomicBoolean atomicBoolean = io.bidmachine.rendering.a.a;
        mq5.o = z;
        e.b = z ? 3 : Integer.MAX_VALUE;
    }
}
