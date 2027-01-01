package com.bytedance.sdk.openadsdk.component.reward;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.activity.TTFullWebActivity;
import com.bytedance.sdk.openadsdk.activity.single.TTAdActivity;
import com.bytedance.sdk.openadsdk.activity.single.TTFullScreenExpressVideoActivity;
import com.bytedance.sdk.openadsdk.activity.single.TTFullScreenVideoActivity;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.av;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.tru;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
class fby extends PAGInterstitialAd {
    private final ry dj;
    private final String sya = tru.ycx();
    private final com.bytedance.sdk.openadsdk.core.model.ycx ycx;
    private com.bytedance.sdk.openadsdk.ycx.sya.zb zb;

    public fby(Context context, com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
        this.ycx = ycxVar;
        this.dj = new ry(context, ycxVar, "fullscreen_interstitial_ad", new ry.ycx() { // from class: com.bytedance.sdk.openadsdk.component.reward.fby.1
            @Override // com.bytedance.sdk.openadsdk.component.reward.ry.ycx
            public void ycx(boolean z) {
                if (fby.this.zb == null) {
                    return;
                }
                if (z) {
                    av.ycx().ycx(fby.this.sya, fby.this.zb);
                } else {
                    av.ycx().ycx(fby.this.zb);
                }
                fby.this.zb = null;
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.ry.ycx
            public void ycx(Intent intent, @Nullable Activity activity, tn tnVar, boolean z) {
                com.bytedance.sdk.openadsdk.component.reward.ycx.sya.ycx(intent, activity, fby.this.dj.sya(), fby.this.ycx, fby.this.sya);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.ry.ycx
            public Intent ycx(Context context2, tn tnVar, @Nullable Activity activity) {
                if (com.bytedance.sdk.openadsdk.component.reward.sya.fby.ycx(tnVar)) {
                    return new Intent(context2, (Class<?>) TTFullWebActivity.class);
                }
                if (tnVar.xym()) {
                    return new Intent(context2, (Class<?>) TTAdActivity.class);
                }
                if (tnVar.lt()) {
                    return new Intent(context2, (Class<?>) TTFullScreenExpressVideoActivity.class);
                }
                return new Intent(context2, (Class<?>) TTFullScreenVideoActivity.class);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.ry.ycx
            public void ycx(tn tnVar) {
                zb.ycx(tnVar, fby.this.dj.sya(), false);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        return this.dj.ycx(str);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        return this.dj.zb();
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d, String str, String str2) {
        this.dj.ycx(d, str, str2);
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void setAdInteractionCallback(PAGInterstitialAdInteractionCallback pAGInterstitialAdInteractionCallback) {
        this.zb = new com.bytedance.sdk.openadsdk.component.sya.ycx(pAGInterstitialAdInteractionCallback, this.ycx);
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void setAdInteractionListener(PAGInterstitialAdInteractionListener pAGInterstitialAdInteractionListener) {
        this.zb = new com.bytedance.sdk.openadsdk.component.sya.ycx(pAGInterstitialAdInteractionListener, this.ycx);
    }

    @Override // com.bytedance.sdk.openadsdk.api.interstitial.PAGInterstitialAd
    public void show(Activity activity) {
        this.dj.ycx(activity);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
        this.dj.ycx(d);
    }

    public void ycx() {
        this.dj.ycx();
    }
}
