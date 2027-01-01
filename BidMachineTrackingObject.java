package io.bidmachine;

import androidx.annotation.NonNull;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Value;
import defpackage.ac3;
import defpackage.eb0;
import defpackage.j4c;
import defpackage.jd;
import defpackage.jr0;
import defpackage.rf9;
import io.bidmachine.protobuf.AdExtension;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006Ji\u0010\u0016\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0014\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00112\u0014\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 JU\u0010\u0016\u001a\u00020\u00152\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0004\u0018\u00010!H\u0007¢\u0006\u0004\b\u0016\u0010\"R\u0014\u0010$\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010&¨\u0006'"}, d2 = {"Lio/bidmachine/BidMachineTrackingObject;", "Lrf9;", "<init>", "()V", "", "trackingKey", "(Ljava/lang/Object;)V", "Lio/bidmachine/TrackEventType;", "trackEventType", "", "isBillable", "Lio/bidmachine/AdsType;", "adsType", "Lio/bidmachine/AdResponse;", "adResponse", "Leb0;", "bmError", "", "", "customParams", "extraParams", "", "eventFinish", "(Lio/bidmachine/TrackEventType;ZLio/bidmachine/AdsType;Lio/bidmachine/AdResponse;Leb0;Ljava/util/Map;Ljava/util/Map;)V", "setAdResponse", "(Lio/bidmachine/AdResponse;)V", "eventType", "", "getTrackingUrls", "(Lio/bidmachine/TrackEventType;)Ljava/util/List;", "Lio/bidmachine/protobuf/AdExtension$EventConfiguration;", "getEventConfiguration", "()Lio/bidmachine/protobuf/AdExtension$EventConfiguration;", "", "(Lio/bidmachine/TrackEventType;ZLio/bidmachine/AdsType;Lio/bidmachine/AdResponse;Leb0;Ljava/util/Map;)V", "Lio/bidmachine/AdResponseCacheParamsCollector;", "cacheParamsCollector", "Lio/bidmachine/AdResponseCacheParamsCollector;", "Lio/bidmachine/AdResponse;", "bidmachine-android-sdk_ba_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class BidMachineTrackingObject extends rf9 {

    @Nullable
    private AdResponse adResponse;

    @NotNull
    private final AdResponseCacheParamsCollector cacheParamsCollector;

    public BidMachineTrackingObject() {
        super(UUID.randomUUID(), t.c().e);
        this.cacheParamsCollector = new AdResponseCacheParamsCollector(null, null, null, null, null, null, 63, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void eventFinish(TrackEventType trackEventType, boolean isBillable, AdsType adsType, AdResponse adResponse, eb0 bmError, Map<String, ? extends Object> customParams, Map<String, ? extends Object> extraParams) {
        Map customParams2;
        ac3 ac3Var = new ac3();
        ac3Var.a = isBillable;
        if (adResponse != null) {
            ac3Var.b = ((j4c) adResponse.getAuctionResult()).g;
            ac3Var.c = Double.valueOf(adResponse.getPrice());
            jd adObject = adResponse.getAdObject();
            if (adObject != null && (customParams2 = adObject.getCustomParams()) != null && !customParams2.isEmpty()) {
                ac3Var.a(customParams2);
            }
            String str = ((j4c) adResponse.getAuctionResult()).d;
            if (str != null && !StringsKt.V(str)) {
                Struct.Builder builderNewBuilder = ac3Var.d;
                if (builderNewBuilder == null) {
                    builderNewBuilder = Struct.newBuilder();
                    ac3Var.d = builderNewBuilder;
                    builderNewBuilder.getClass();
                }
                Value valueC0 = jr0.c0(str);
                if (valueC0 != null) {
                    builderNewBuilder.putFields("deal_id", valueC0);
                }
            }
        }
        if (customParams != null && !customParams.isEmpty()) {
            ac3Var.a(customParams);
        }
        if (extraParams != null && !extraParams.isEmpty()) {
            ac3Var.a(extraParams);
        }
        eventFinish(trackEventType, adsType, ac3Var, bmError);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void eventFinish$default(BidMachineTrackingObject bidMachineTrackingObject, TrackEventType trackEventType, boolean z, AdsType adsType, AdResponse adResponse, eb0 eb0Var, Map map, int i2, Object obj) {
        if ((i2 & 32) != 0) {
            map = null;
        }
        bidMachineTrackingObject.eventFinish(trackEventType, z, adsType, adResponse, eb0Var, map);
    }

    @Override // defpackage.uha
    public void eventStart(@NonNull TrackEventType trackEventType) {
        eventStart(trackEventType, null);
    }

    @Override // defpackage.uha
    @Nullable
    public AdExtension.EventConfiguration getEventConfiguration() {
        AdResponse adResponse = this.adResponse;
        if (adResponse == null) {
            return null;
        }
        return adResponse.getEventConfiguration();
    }

    @Override // defpackage.uha
    @Nullable
    public List<String> getTrackingUrls(@NotNull TrackEventType eventType) {
        eventType.getClass();
        AdResponse adResponse = this.adResponse;
        if (adResponse == null) {
            return null;
        }
        return adResponse.getTrackUrlListByEvent(eventType);
    }

    public final void setAdResponse(@Nullable AdResponse adResponse) {
        this.adResponse = adResponse;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BidMachineTrackingObject(@NotNull Object obj) {
        super(obj, t.c().e);
        obj.getClass();
        this.cacheParamsCollector = new AdResponseCacheParamsCollector(null, null, null, null, null, null, 63, null);
    }

    public final void eventFinish(@NotNull final TrackEventType trackEventType, final boolean isBillable, @Nullable final AdsType adsType, @Nullable final AdResponse adResponse, @Nullable final eb0 bmError, @Nullable final Map<String, Object> customParams) {
        trackEventType.getClass();
        this.cacheParamsCollector.collect(trackEventType, adResponse, new AdResponseCacheParamsCollector.Callback() { // from class: io.bidmachine.BidMachineTrackingObject.eventFinish.1
            @Override // io.bidmachine.AdResponseCacheParamsCollector.Callback
            public void onCollected(@NotNull Map<String, ? extends Object> cacheParams) {
                cacheParams.getClass();
                BidMachineTrackingObject.this.eventFinish(trackEventType, isBillable, adsType, adResponse, bmError, customParams, cacheParams);
            }
        });
    }

    public final void eventFinish(@NotNull TrackEventType trackEventType, boolean z, @Nullable AdsType adsType, @Nullable AdResponse adResponse, @Nullable eb0 eb0Var) {
        trackEventType.getClass();
        eventFinish$default(this, trackEventType, z, adsType, adResponse, eb0Var, null, 32, null);
    }
}
