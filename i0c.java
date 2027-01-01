package defpackage;

import io.bidmachine.AdContentType;
import io.bidmachine.AdsType;
import io.bidmachine.BidMachineTrackingObject;
import io.bidmachine.ContextProvider;
import io.bidmachine.HeaderBiddingAdRequestParams;
import io.bidmachine.HeaderBiddingAdapter;
import io.bidmachine.HeaderBiddingCollectParamsCallback;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.ProtoExtConstants;
import io.bidmachine.TrackEventType;
import io.bidmachine.protobuf.headerbidding.HeaderBiddingPlacement;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class i0c implements Runnable, HeaderBiddingAdRequestParams, HeaderBiddingCollectParamsCallback {
    public static final ExecutorService k = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors() * 2);
    public final ContextProvider a;
    public final HeaderBiddingAdapter b;
    public final AdsType c;
    public final AdContentType d;
    public final pra e;
    public final NetworkAdUnit f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CountDownLatch f2980h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public HeaderBiddingPlacement.AdUnit f2981i;
    public boolean j = false;
    public final BidMachineTrackingObject g = new BidMachineTrackingObject();

    public i0c(ContextProvider contextProvider, HeaderBiddingAdapter headerBiddingAdapter, AdsType adsType, AdContentType adContentType, pra praVar, NetworkAdUnit networkAdUnit) {
        this.a = contextProvider;
        this.b = headerBiddingAdapter;
        this.c = adsType;
        this.d = adContentType;
        this.e = praVar;
        this.f = networkAdUnit;
    }

    public final void a(CountDownLatch countDownLatch) {
        TrackEventType trackEventType = TrackEventType.HeaderBiddingNetworkPrepare;
        sga sgaVar = new sga();
        sgaVar.a(this.b.getKey(), "HB_NETWORK");
        sgaVar.a(this.c.getName(), "BM_AD_TYPE");
        this.g.eventStart(trackEventType, sgaVar);
        this.f2980h = countDownLatch;
        k.execute(this);
    }

    @Override // io.bidmachine.HeaderBiddingAdRequestParams
    public final AdContentType getAdContentType() {
        return this.d;
    }

    @Override // io.bidmachine.HeaderBiddingAdRequestParams
    public final AdsType getAdsType() {
        return this.c;
    }

    @Override // io.bidmachine.HeaderBiddingCollectParamsCallback
    public final void onCollectFail(eb0 eb0Var) {
        if (this.j) {
            return;
        }
        HeaderBiddingAdapter headerBiddingAdapter = this.b;
        az5.b(headerBiddingAdapter.getKey(), new hf6(19, this, eb0Var));
        this.j = true;
        this.f2980h.countDown();
        TrackEventType trackEventType = TrackEventType.HeaderBiddingNetworkPrepare;
        ac3 ac3Var = new ac3();
        ac3Var.b = headerBiddingAdapter.getKey();
        this.g.eventFinish(trackEventType, this.c, ac3Var, eb0Var);
    }

    @Override // io.bidmachine.HeaderBiddingCollectParamsCallback
    public final void onCollectFinished(Map map) {
        if (this.j) {
            return;
        }
        HeaderBiddingPlacement.AdUnit.Builder builderNewBuilder = HeaderBiddingPlacement.AdUnit.newBuilder();
        HeaderBiddingAdapter headerBiddingAdapter = this.b;
        HeaderBiddingPlacement.AdUnit.Builder bidderSdkver = builderNewBuilder.setBidder(headerBiddingAdapter.getKey()).setBidderSdkver(headerBiddingAdapter.obtainNetworkSdkVersion());
        NetworkAdUnit networkAdUnit = this.f;
        this.f2981i = bidderSdkver.putClientParams(ProtoExtConstants.AD_UNIT_ID, networkAdUnit.getId()).putAllClientParams(networkAdUnit.getMediationConfig()).putAllClientParams(map).build();
        az5.b(headerBiddingAdapter.getKey(), new h0c(this, 1));
        this.j = true;
        this.f2980h.countDown();
        TrackEventType trackEventType = TrackEventType.HeaderBiddingNetworkPrepare;
        ac3 ac3Var = new ac3();
        ac3Var.b = headerBiddingAdapter.getKey();
        this.g.eventFinish(trackEventType, this.c, ac3Var, null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        i0c i0cVar;
        try {
            i0cVar = this;
            try {
                this.b.collectHeaderBiddingParams(this.a, this.e, this.f, i0cVar, this);
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                az5.i(th2);
                i0cVar.onCollectFail(eb0.e("Exception collecting header bidding parameters", th2));
            }
        } catch (Throwable th3) {
            th = th3;
            i0cVar = this;
        }
    }
}
