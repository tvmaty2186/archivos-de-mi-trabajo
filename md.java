package defpackage;

import com.explorestack.protobuf.Any;
import com.explorestack.protobuf.Value;
import com.explorestack.protobuf.adcom.Ad;
import com.explorestack.protobuf.adcom.CreativeAttribute;
import io.bidmachine.TrackEventType;
import io.bidmachine.protobuf.AdExtension;
import io.bidmachine.protobuf.CreativeLoadingMethod;
import io.bidmachine.protobuf.rendering.Rendering;
import io.bidmachine.protobuf.sdk.ViewabilityConfiguration;
import io.bidmachine.rendering.model.engagedclick.CreativeProfile;
import io.bidmachine.rendering.model.engagedclick.ProfileSource;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class md {
    public final fq a;
    public final EnumMap b;
    public final ld c;

    public md(Ad ad) {
        AdExtension adExtension;
        ew1 ew1VarA;
        ad.getClass();
        this.b = new EnumMap(TrackEventType.class);
        int i2 = 0;
        this.c = new ld(8, false);
        int extProtoCount = ad.getExtProtoCount();
        while (true) {
            if (i2 >= extProtoCount) {
                adExtension = null;
                break;
            }
            try {
                Any extProto = ad.getExtProto(i2);
                extProto.getClass();
                if (extProto.is(AdExtension.class)) {
                    adExtension = (AdExtension) extProto.unpack(AdExtension.class);
                    break;
                }
                continue;
            } catch (Throwable th) {
                az5.i(th);
            }
            i2++;
        }
        if (adExtension != null) {
            lb0.R(this.b, adExtension.getEventList());
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) a();
            concurrentHashMap.put("useNativeClose", Boolean.valueOf(adExtension.getUseNativeClose()));
            CreativeLoadingMethod creativeLoadingMethod = adExtension.getCreativeLoadingMethod();
            creativeLoadingMethod.getClass();
            concurrentHashMap.put("cacheControl", creativeLoadingMethod);
            concurrentHashMap.put("placeholderTimeoutSec", Float.valueOf(adExtension.getPlaceholderTimeout()));
            concurrentHashMap.put("skipOffset", Integer.valueOf(adExtension.getSkipoffset()));
            concurrentHashMap.put("companionSkipOffset", Integer.valueOf(adExtension.getCompanionSkipoffset()));
            concurrentHashMap.put("r1", Boolean.valueOf(adExtension.getR1()));
            concurrentHashMap.put("r2", Boolean.valueOf(adExtension.getR2()));
            String storeUrl = adExtension.getStoreUrl();
            storeUrl.getClass();
            concurrentHashMap.put("store_url", storeUrl);
            concurrentHashMap.put("progress_duration", Integer.valueOf(adExtension.getProgressDuration()));
            AdExtension.ControlAsset closeButton = adExtension.getCloseButton();
            if (closeButton != null && closeButton != AdExtension.ControlAsset.getDefaultInstance()) {
                concurrentHashMap.put("close_button_control_asset", closeButton);
            }
            AdExtension.ControlAsset countdown = adExtension.getCountdown();
            if (countdown != null && countdown != AdExtension.ControlAsset.getDefaultInstance()) {
                concurrentHashMap.put("countdown_control_asset", countdown);
            }
            AdExtension.ControlAsset progress = adExtension.getProgress();
            if (progress != null && progress != AdExtension.ControlAsset.getDefaultInstance()) {
                concurrentHashMap.put("progress_control_asset", progress);
            }
            Rendering renderingConfiguration = adExtension.getRenderingConfiguration();
            if (renderingConfiguration != null && renderingConfiguration != Rendering.getDefaultInstance()) {
                concurrentHashMap.put("rendering_configuration", renderingConfiguration);
            }
            ViewabilityConfiguration viewabilityConfiguration = adExtension.getViewabilityConfiguration();
            viewabilityConfiguration.getClass();
            this.a = jr0.d0(viewabilityConfiguration);
        } else {
            this.a = null;
        }
        Map<String, Value> fieldsMap = ad.getExt().getFieldsMap();
        fieldsMap.getClass();
        Map mapA = a();
        Value value = fieldsMap.get("omsdk_enabled");
        if (value != null) {
            ((ConcurrentHashMap) mapA).put("omsdk_enabled", Boolean.valueOf(value.getBoolValue()));
        }
        Value value2 = fieldsMap.get("engaged_click_interaction_window_ms");
        if (value2 != null) {
            ((ConcurrentHashMap) mapA).put("engaged_click_interaction_window_ms", Double.valueOf(value2.getNumberValue()));
        }
        Map mapA2 = a();
        String id = ad.getId();
        id.getClass();
        ((ConcurrentHashMap) mapA2).put("creativeId", id);
        Map mapA3 = a();
        if (ad.getAttrList().contains(CreativeAttribute.CREATIVE_ATTRIBUTE_USER_INTERACTIVE)) {
            ew1VarA = new ew1(CreativeProfile.PLAYABLE, ProfileSource.BID_ATTR_13);
        } else if (!ad.hasDisplay() || ad.getDisplay().hasNative()) {
            ew1VarA = ew1.c;
        } else {
            ArrayList arrayList = dw1.a;
            String adm = ad.getDisplay().getAdm();
            adm.getClass();
            ew1VarA = dw1.a(adm);
        }
        ((ConcurrentHashMap) mapA3).put("creativeProfileInfo", ew1VarA);
    }

    public final Map a() {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.c.a;
        concurrentHashMap.getClass();
        return concurrentHashMap;
    }

    public abstract boolean b();
}
