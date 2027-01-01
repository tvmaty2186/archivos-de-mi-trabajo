package defpackage;

import android.os.Handler;
import android.text.TextUtils;
import com.explorestack.protobuf.Message;
import com.explorestack.protobuf.StringValue;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.adcom.Ad;
import io.bidmachine.AdContentType;
import io.bidmachine.AdFormat;
import io.bidmachine.AdPlacementConfig;
import io.bidmachine.AdsType;
import io.bidmachine.BidMachineTrackingObject;
import io.bidmachine.ContextProvider;
import io.bidmachine.CustomParams;
import io.bidmachine.HeaderBiddingAdapter;
import io.bidmachine.NetworkAdUnit;
import io.bidmachine.NetworkAdapter;
import io.bidmachine.NetworkConfig;
import io.bidmachine.NetworkRegistry;
import io.bidmachine.TrackEventType;
import io.bidmachine.protobuf.headerbidding.HeaderBiddingAd;
import io.bidmachine.protobuf.headerbidding.HeaderBiddingPlacement;
import io.bidmachine.protobuf.sdk.Placement;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class br7 {
    public final AdContentType a;
    public final t0c b = new t0c();

    public br7(AdContentType adContentType) {
        this.a = adContentType;
    }

    public static Placement e(AdPlacementConfig adPlacementConfig, HeaderBiddingPlacement.Builder builder) {
        Placement.Builder builderNewBuilder = Placement.newBuilder();
        AdFormat adFormat = adPlacementConfig.getAdFormat();
        builderNewBuilder.setAdFormat(lb0.n(adFormat));
        builderNewBuilder.setAdType(adFormat.getAdsType().getName());
        String placementId = adPlacementConfig.getPlacementId();
        if (!TextUtils.isEmpty(placementId)) {
            builderNewBuilder.setPlacementId(StringValue.of(placementId));
        }
        CustomParams customParams = adPlacementConfig.getCustomParams();
        if (customParams != null) {
            Struct.Builder builderNewBuilder2 = Struct.newBuilder();
            customParams.fillStructBuilder(builderNewBuilder2);
            if (builderNewBuilder2.getFieldsCount() > 0) {
                builderNewBuilder.setCustomData(builderNewBuilder2);
            }
        }
        if (builder != null) {
            builderNewBuilder.setHbPlacement(builder);
        }
        return builderNewBuilder.build();
    }

    public abstract md a(Ad ad);

    public final nyb b(Ad ad) {
        HeaderBiddingAd headerBiddingAdB = t0c.b(ad);
        if (headerBiddingAdB == null) {
            return null;
        }
        nyb nybVar = new nyb(ad);
        ((ConcurrentHashMap) nybVar.a()).putAll(headerBiddingAdB.getClientParamsMap());
        ((ConcurrentHashMap) nybVar.a()).putAll(headerBiddingAdB.getServerParamsMap());
        return nybVar;
    }

    public final HeaderBiddingPlacement.Builder c(ContextProvider contextProvider, pra praVar, AdsType adsType, Collection collection, List list, int i2) {
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            NetworkConfig networkConfig = (NetworkConfig) it.next();
            NetworkAdapter adapter = NetworkRegistry.getAdapter(networkConfig.getNetworkKey());
            if ((adapter instanceof HeaderBiddingAdapter) && adapter.isInitialized(contextProvider)) {
                AdContentType adContentType = this.a;
                for (NetworkAdUnit networkAdUnit : networkConfig.createNetworkAdUnitList(adsType, praVar, adContentType, adapter)) {
                    list.add(networkAdUnit);
                    arrayList.add(new i0c(contextProvider, (HeaderBiddingAdapter) adapter, adsType, adContentType, praVar, networkAdUnit));
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        BidMachineTrackingObject bidMachineTrackingObject = new BidMachineTrackingObject();
        bidMachineTrackingObject.eventStart(TrackEventType.HeaderBiddingNetworksPrepare);
        try {
            CountDownLatch countDownLatch = new CountDownLatch(arrayList.size());
            int size = arrayList.size();
            int i3 = 0;
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                ((i0c) obj).a(countDownLatch);
            }
            try {
                countDownLatch.await(i2 > 0 ? i2 : 10L, TimeUnit.SECONDS);
            } catch (InterruptedException e) {
                az5.i(e);
            }
            int size2 = arrayList.size();
            ArrayList arrayList2 = null;
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = arrayList.get(i5);
                i5++;
                i0c i0cVar = (i0c) obj2;
                HeaderBiddingPlacement.AdUnit adUnit = i0cVar.f2981i;
                if (adUnit != null) {
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(adUnit);
                } else {
                    boolean z = i0cVar.j;
                    if (!z && !z) {
                        az5.b(i0cVar.b.getKey(), new h0c(i0cVar, i3));
                        i0cVar.j = true;
                        i0cVar.f2980h.countDown();
                    }
                }
            }
            Handler handler = rya.a;
            if (((arrayList2 == null || arrayList2.isEmpty()) ? 1 : 0) != 0) {
                bidMachineTrackingObject.eventFinish(TrackEventType.HeaderBiddingNetworksPrepare, adsType, null, null);
                return null;
            }
            HeaderBiddingPlacement.Builder builderNewBuilder = HeaderBiddingPlacement.newBuilder();
            builderNewBuilder.addAllAdUnits(arrayList2);
            bidMachineTrackingObject.eventFinish(TrackEventType.HeaderBiddingNetworksPrepare, adsType, null, null);
            return builderNewBuilder;
        } catch (Throwable th) {
            bidMachineTrackingObject.eventFinish(TrackEventType.HeaderBiddingNetworksPrepare, adsType, null, null);
            throw th;
        }
    }

    public abstract Message.Builder d(ContextProvider contextProvider, pra praVar, AdsType adsType, Collection collection, List list, AdPlacementConfig adPlacementConfig, int i2);
}
