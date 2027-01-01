package com.bytedance.sdk.openadsdk.core.jc;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.sdk.openadsdk.AdSlot;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dv extends thx {
    private boolean dj;
    private String sya;
    public int ycx;
    private lud zb;

    public dv(Activity activity, Context context, com.bytedance.sdk.openadsdk.core.model.tn tnVar, AdSlot adSlot, String str) {
        super(activity, context, tnVar, adSlot, str);
        this.ycx = 1;
        this.dj = true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx
    public void fby() {
        this.wie = new com.bytedance.sdk.openadsdk.dj.uh(11, this.jc, this.ok);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx
    public boolean htf() {
        return this.dj;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public void lt() {
        lud ludVar = this.zb;
        if (ludVar != null) {
            ludVar.ycx(this.sya);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (getJsObject() != null) {
            getJsObject().dj(z);
        }
    }

    public void setAdInteractionListener(com.bytedance.sdk.openadsdk.component.reward.sya.ycx ycxVar) {
        if (getJsObject() != null) {
            getJsObject().ycx(ycxVar);
        }
    }

    public void setDislikeClickListener(lud ludVar) {
        this.zb = ludVar;
    }

    public void setHeartBeatListener(com.bytedance.sdk.openadsdk.component.reward.sya.dj djVar) {
        if (getJsObject() != null) {
            getJsObject().ycx(djVar);
        }
    }

    public void setLandingPageListener(com.bytedance.sdk.openadsdk.component.reward.sya.ycx.sya syaVar) {
        if (getJsObject() != null) {
            getJsObject().ycx(syaVar);
        }
    }

    public void setRewardControlListener(com.bytedance.sdk.openadsdk.component.reward.sya.lt ltVar) {
        if (getJsObject() != null) {
            getJsObject().ycx(ltVar);
        }
    }

    public void setShouldNotifyAdVisibility(boolean z) {
        this.dj = z;
    }

    public void setVideoTrackListener(com.bytedance.sdk.openadsdk.component.reward.sya.jw jwVar) {
        if (getJsObject() != null) {
            getJsObject().ycx(jwVar);
        }
    }

    public void setWebTouchProxy(com.bytedance.sdk.component.jw.lud ludVar) {
        if (getWebView() != null) {
            getWebView().setWebTouchProxy(ludVar);
        }
    }

    public boolean syc() {
        com.bytedance.sdk.component.adexpress.zb.dj<? extends View> djVar = this.av;
        if (djVar instanceof oty) {
            return ((oty) djVar).dy();
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx
    public void ul() {
        this.syc = true;
        super.ul();
        com.bytedance.sdk.component.jw.fby webView = getWebView();
        if (webView != null) {
            webView.setBackgroundColor(0);
        }
    }

    public void xkz() {
        if (getJsObject() != null) {
            getJsObject().wwx();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.component.adexpress.zb.fby
    public void ycx(View view, int i2, com.bytedance.sdk.component.adexpress.sya syaVar) {
        if (i2 == -1 || syaVar == null || i2 != 3) {
            super.ycx(view, i2, syaVar);
            return;
        }
        if (syaVar instanceof com.bytedance.sdk.openadsdk.core.model.dy) {
            this.sya = ((com.bytedance.sdk.openadsdk.core.model.dy) syaVar).dy;
        }
        lt();
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.component.adexpress.zb.syc
    public void ycx(com.bytedance.sdk.component.adexpress.zb.dj<? extends View> djVar, com.bytedance.sdk.component.adexpress.zb.xkz xkzVar) {
        this.av = djVar;
        super.ycx(djVar, xkzVar);
    }

    public void ycx(String str, int i2, int i3) {
        if (getJsObject() != null) {
            getJsObject().ycx(str, i2, i3);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx
    public void ycx(com.bytedance.sdk.component.adexpress.zb.ry.ycx ycxVar) {
        super.ycx(ycxVar);
        ycxVar.lt(com.bytedance.sdk.openadsdk.core.model.htf.lud(this.ok));
    }
}
