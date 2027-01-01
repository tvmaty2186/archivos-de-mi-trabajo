package com.bytedance.sdk.openadsdk.component.reward;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.activity.TTRewardWebActivity;
import com.bytedance.sdk.openadsdk.activity.single.TTAdActivity;
import com.bytedance.sdk.openadsdk.activity.single.TTRewardExpressVideoActivity;
import com.bytedance.sdk.openadsdk.activity.single.TTRewardVideoActivity;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.av;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.tru;
import com.facebook.AccessToken;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
class jc extends PAGRewardedAd {
    private final String dj = tru.ycx();
    private final ry lud;
    private com.bytedance.sdk.openadsdk.ycx.lud.ycx sya;
    private final com.bytedance.sdk.openadsdk.core.model.ycx ycx;
    private final AdSlot zb;

    public jc(Context context, com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, AdSlot adSlot) {
        this.ycx = ycxVar;
        this.zb = adSlot;
        this.lud = new ry(context, ycxVar, "rewarded_video", new ry.ycx() { // from class: com.bytedance.sdk.openadsdk.component.reward.jc.1
            @Override // com.bytedance.sdk.openadsdk.component.reward.ry.ycx
            public void ycx(Intent intent, @Nullable Activity activity, tn tnVar, boolean z) {
                com.bytedance.sdk.openadsdk.component.reward.ycx.sya.ycx(intent, activity, jc.this.lud.sya(), jc.this.ycx, jc.this.dj);
                intent.putExtra("media_extra", jc.this.zb.getMediaExtra());
                intent.putExtra(AccessToken.USER_ID_KEY, jc.this.zb.getUserID());
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.ry.ycx
            public Intent ycx(Context context2, tn tnVar, @Nullable Activity activity) {
                if (com.bytedance.sdk.openadsdk.component.reward.sya.fby.ycx(tnVar)) {
                    return new Intent(context2, (Class<?>) TTRewardWebActivity.class);
                }
                if (tnVar.xym()) {
                    return new Intent(context2, (Class<?>) TTAdActivity.class);
                }
                return tnVar.lt() ? new Intent(context2, (Class<?>) TTRewardExpressVideoActivity.class) : new Intent(context2, (Class<?>) TTRewardVideoActivity.class);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.ry.ycx
            public void ycx(boolean z) {
                if (jc.this.sya == null) {
                    return;
                }
                if (z) {
                    av.ycx().ycx(jc.this.dj, jc.this.sya);
                } else {
                    av.ycx().ycx(jc.this.sya);
                }
                jc.this.sya = null;
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.ry.ycx
            public void ycx(tn tnVar) {
                zb.ycx(tnVar, jc.this.lud.sya(), true);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        return this.lud.ycx(str);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        return this.lud.zb();
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d, String str, String str2) {
        this.lud.ycx(d, str, str2);
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void setAdInteractionCallback(PAGRewardedAdInteractionCallback pAGRewardedAdInteractionCallback) {
        this.sya = new ea(pAGRewardedAdInteractionCallback, this.ycx);
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void setAdInteractionListener(PAGRewardedAdInteractionListener pAGRewardedAdInteractionListener) {
        this.sya = new ea(pAGRewardedAdInteractionListener, this.ycx);
    }

    @Override // com.bytedance.sdk.openadsdk.api.reward.PAGRewardedAd
    public void show(@Nullable Activity activity) {
        this.lud.ycx(activity);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d) {
        this.lud.ycx(d);
    }

    public void ycx() {
        this.lud.ycx();
    }
}
