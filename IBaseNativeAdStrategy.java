package com.mbridge.msdk.out.strategy;

import android.view.View;
import com.mbridge.msdk.mbnative.listener.a;
import com.mbridge.msdk.out.Campaign;
import com.mbridge.msdk.out.NativeListener;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public interface IBaseNativeAdStrategy {
    void clearVideoCache();

    String getCreativeIdWithUnitId();

    String getRequestId();

    boolean isReady(String str, int i2);

    boolean load(String str);

    boolean loadFrame();

    void registerView(View view, Campaign campaign);

    void registerView(View view, List<View> list, Campaign campaign);

    void release();

    void setAdListener(a aVar);

    void setExtraInfo(JSONObject jSONObject);

    void setTrackingListener(NativeListener.NativeTrackingListener nativeTrackingListener);

    void unregisterView(View view, Campaign campaign);

    void unregisterView(View view, List<View> list, Campaign campaign);
}
