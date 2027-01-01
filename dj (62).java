package com.bytedance.sdk.openadsdk.core.dj;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.jc;
import com.bytedance.sdk.openadsdk.core.jc.thx;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.dc;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dj extends com.bytedance.sdk.openadsdk.core.lt.sya {
    protected AdSlot dj;
    private int fby;
    private boolean jw;
    protected String lt;
    protected PAGBannerAdWrapperListener lud;
    protected tn sya;
    protected boolean ul;
    protected final Context ycx;
    protected thx zb;

    public dj(@NonNull Context context, tn tnVar, AdSlot adSlot, boolean z) {
        super(context);
        this.lt = "banner_ad";
        this.ul = false;
        this.fby = -1;
        this.jw = false;
        if (tnVar != null && tnVar.aq() != 2) {
            tnVar.thx(1);
        }
        this.ul = z;
        this.ycx = context;
        this.sya = tnVar;
        this.dj = adSlot;
        sya();
        AdSlot adSlot2 = this.dj;
        if (adSlot2 != null) {
            ycx(adSlot2.getExpressViewAcceptedWidth(), this.dj.getExpressViewAcceptedHeight());
        }
    }

    public void dj() {
        if (this.zb != null) {
            jc.zb().lt(this.zb.getClosedListenerKey());
            removeView(this.zb);
            this.zb.ry();
            this.zb = null;
        }
        jc.zb().thx();
    }

    public thx getCurView() {
        return this.zb;
    }

    public void lud() {
        thx thxVar = this.zb;
        if (thxVar != null) {
            thxVar.thx();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.zb == null) {
            sya();
        }
        com.bytedance.sdk.openadsdk.utils.dj.ycx(this, this.sya);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setCurrentIndex(int i2) {
        this.fby = i2;
    }

    public void setExpressInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.lud = pAGBannerAdWrapperListener;
        thx thxVar = this.zb;
        if (thxVar != null) {
            thxVar.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.lt() { // from class: com.bytedance.sdk.openadsdk.core.dj.dj.2
                @Override // com.bytedance.sdk.openadsdk.core.widget.lt
                public void ycx() {
                    dj.this.lud.onAdClicked();
                }
            });
            this.zb.setExpressInteractionListener(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.core.dj.dj.3
                @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
                public void onAdClicked() {
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener2;
                    tn tnVar = dj.this.sya;
                    if (tnVar == null || !tnVar.mu() || (pAGBannerAdWrapperListener2 = dj.this.lud) == null) {
                        return;
                    }
                    pAGBannerAdWrapperListener2.onAdClicked();
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderFail(View view, String str, int i2) {
                    dj djVar = dj.this;
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener2 = djVar.lud;
                    if (pAGBannerAdWrapperListener2 != null) {
                        pAGBannerAdWrapperListener2.onRenderFail(djVar, str, i2);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderSuccess(View view, float f, float f2) {
                    thx thxVar2 = dj.this.zb;
                    if (thxVar2 != null) {
                        thxVar2.setSoundMute(true);
                        boolean zYcx = com.bytedance.sdk.openadsdk.core.ry.lt.ycx(dj.this.zb.getDynamicShowType());
                        dj djVar = dj.this;
                        if (zYcx) {
                            AdSlot adSlot = djVar.dj;
                            if (adSlot != null) {
                                djVar.ycx(adSlot.getExpressViewAcceptedWidth(), dj.this.dj.getExpressViewAcceptedHeight());
                            }
                        } else {
                            djVar.ycx(f, f2);
                        }
                    }
                    if (dj.this.jw) {
                        dj.this.zb.uh();
                    }
                    dj djVar2 = dj.this;
                    PAGBannerAdWrapperListener pAGBannerAdWrapperListener2 = djVar2.lud;
                    if (pAGBannerAdWrapperListener2 != null) {
                        pAGBannerAdWrapperListener2.onRenderSuccess(djVar2, f, f2);
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onAdDismissed() {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onAdShow(View view, int i2) {
                }
            });
        }
    }

    public void setIsShow(boolean z) {
        this.jw = z;
    }

    public void sya() {
        thx thxVar = new thx(this.ycx, this.sya, this.dj, this.lt) { // from class: com.bytedance.sdk.openadsdk.core.dj.dj.1
            @Override // com.bytedance.sdk.openadsdk.core.jc.thx
            public com.bytedance.sdk.openadsdk.oty.zb.lud.ycx sya(int i2) {
                return dj.this.ycx(super.sya(i2));
            }
        };
        this.zb = thxVar;
        addView(thxVar, new ViewGroup.LayoutParams(-1, -1));
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.lud;
        if (pAGBannerAdWrapperListener != null) {
            setExpressInteractionListener(pAGBannerAdWrapperListener);
        }
    }

    public void ycx(float f, float f2) {
        int iZb = dc.zb(this.ycx, f);
        int iZb2 = dc.zb(this.ycx, f2);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(iZb, iZb2);
        }
        layoutParams.width = iZb;
        layoutParams.height = iZb2;
        setLayoutParams(layoutParams);
    }

    public com.bytedance.sdk.openadsdk.oty.zb.lud.ycx ycx(com.bytedance.sdk.openadsdk.oty.zb.lud.ycx ycxVar) {
        int i2;
        if (this.ul && (i2 = this.fby) >= 0) {
            ycxVar.zb = i2;
        }
        return ycxVar;
    }
}
