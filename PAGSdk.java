package com.bytedance.sdk.openadsdk.api.init;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.fby.dj;
import com.bytedance.sdk.component.fby.zb.sya;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.api.bidding.PAGBiddingRequest;
import com.bytedance.sdk.openadsdk.common.lt;
import com.bytedance.sdk.openadsdk.core.jw;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.syc;
import com.bytedance.sdk.openadsdk.core.xz;
import com.bytedance.sdk.openadsdk.fby.ycx;
import com.bytedance.sdk.openadsdk.utils.yzp;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class PAGSdk {
    public static final int INIT_LOCAL_FAIL_CODE = 4000;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface PAGInitCallback {
        void fail(int i2, String str);

        void success();
    }

    static {
        ycx.ycx();
    }

    public static void addPAGInitCallback(PAGInitCallback pAGInitCallback) {
        if (pAGInitCallback != null && syc.dj() == 0) {
            ycx.ycx.add(pAGInitCallback);
        }
    }

    public static void closeMultiWebViewFileLock() {
        com.bytedance.sdk.openadsdk.uh.ycx.ycx();
    }

    public static void getBiddingToken(final Context context, final PAGBiddingRequest pAGBiddingRequest, final PAGBidCallback pAGBidCallback) {
        if (pAGBidCallback == null) {
            return;
        }
        if (lt.ycx()) {
            pAGBidCallback.onBiddingTokenFailed(new PAGBidError(10009, jw.ycx(10009)));
        } else {
            yzp.dj(new sya("getBiddingToken") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.3
                @Override // java.lang.Runnable
                public void run() {
                    pmi.zb(context);
                    ycx.ycx(pAGBiddingRequest, pAGBidCallback);
                    com.bytedance.sdk.openadsdk.thx.ycx.zb.ycx.ycx().ycx(false);
                }
            });
        }
    }

    public static String getSDKVersion() {
        return xz.ycx() != null ? xz.ycx().sya() : "";
    }

    public static void init(final Context context, final PAGConfig pAGConfig, final PAGInitCallback pAGInitCallback) {
        syc.zb().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.1
            @Override // java.lang.Runnable
            public void run() {
                ycx.ycx(context, pAGConfig, pAGInitCallback);
            }
        });
        syc.ul();
    }

    public static boolean isInitSuccess() {
        return syc.dj() == 1;
    }

    public static void setAabPackageName(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        wwx.ycx(str);
        dj.ycx(str);
    }

    public static void setAdRevenue(JSONObject jSONObject) {
        if (jSONObject != null && pmi.dj().wie() && isInitSuccess()) {
            com.bytedance.sdk.openadsdk.dy.dj.ycx().ycx(jSONObject);
        }
    }

    private static void setSdkDisable(boolean z) {
        lt.ycx(z);
    }

    public static void getBiddingToken(final Context context, final PAGBiddingRequest pAGBiddingRequest, final BiddingTokenCallback biddingTokenCallback) {
        if (biddingTokenCallback == null) {
            return;
        }
        if (lt.ycx()) {
            biddingTokenCallback.onBiddingTokenCollected("");
        } else {
            yzp.dj(new sya("getBiddingToken") { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.2
                @Override // java.lang.Runnable
                public void run() {
                    pmi.zb(context);
                    ycx.ycx(pAGBiddingRequest, new PAGBidCallback() { // from class: com.bytedance.sdk.openadsdk.api.init.PAGSdk.2.1
                        @Override // com.bytedance.sdk.openadsdk.api.init.PAGBidCallback
                        public void onBiddingTokenCollected(String str) {
                            biddingTokenCallback.onBiddingTokenCollected(str);
                        }

                        @Override // com.bytedance.sdk.openadsdk.api.init.PAGBidCallback
                        public void onBiddingTokenFailed(PAGBidError pAGBidError) {
                            biddingTokenCallback.onBiddingTokenCollected("");
                        }
                    });
                    com.bytedance.sdk.openadsdk.thx.ycx.zb.ycx.ycx().ycx(false);
                }
            });
        }
    }
}
