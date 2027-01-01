package com.bytedance.sdk.openadsdk.core.dj;

import android.content.Context;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.core.jc.htf;
import com.bytedance.sdk.openadsdk.core.jc.thx;
import com.bytedance.sdk.openadsdk.core.model.tn;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya extends dj {
    private com.bytedance.sdk.openadsdk.ycx.ycx.zb fby;
    private int jc;
    private int jw;

    public sya(@NonNull Context context, tn tnVar, AdSlot adSlot, boolean z) {
        super(context, tnVar, adSlot, z);
        this.jw = 1;
        this.jc = -1;
    }

    @Override // com.bytedance.sdk.openadsdk.core.dj.dj
    public void dj() {
        com.bytedance.sdk.openadsdk.core.syc.zb.sya videoController;
        thx thxVar = this.zb;
        if ((thxVar instanceof htf) && (videoController = ((htf) thxVar).getVideoController()) != null) {
            this.jw = videoController.dwi();
        }
        super.dj();
    }

    public com.bytedance.sdk.openadsdk.uh.sya.ycx getVideoModel() {
        thx thxVar = this.zb;
        if (thxVar != null) {
            return ((htf) thxVar).getVideoModel();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.dj.dj
    public void sya() {
        htf htfVar = new htf(this.ycx, this.sya, this.dj, this.lt, this.ul) { // from class: com.bytedance.sdk.openadsdk.core.dj.sya.1
            @Override // com.bytedance.sdk.openadsdk.core.jc.thx
            public com.bytedance.sdk.openadsdk.oty.zb.lud.ycx sya(int i2) {
                return sya.this.ycx(super.sya(i2));
            }
        };
        this.zb = htfVar;
        com.bytedance.sdk.openadsdk.core.syc.zb.sya videoController = htfVar.getVideoController();
        if (videoController != null) {
            videoController.dj(this.jw);
        }
        addView(this.zb, new ViewGroup.LayoutParams(-1, -1));
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.lud;
        if (pAGBannerAdWrapperListener != null) {
            setExpressInteractionListener(pAGBannerAdWrapperListener);
        }
        thx thxVar = this.zb;
        if (thxVar != null) {
            ((htf) thxVar).setVideoAdListener(new com.bytedance.sdk.openadsdk.ycx.zb.sya() { // from class: com.bytedance.sdk.openadsdk.core.dj.sya.2
                @Override // com.bytedance.sdk.openadsdk.ycx.zb.sya
                public void sya(PAGNativeAd pAGNativeAd) {
                    if (sya.this.fby != null) {
                        sya.this.fby.ycx();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.ycx.zb.sya
                public void ycx(PAGNativeAd pAGNativeAd) {
                    int i2 = sya.this.jc;
                    sya syaVar = sya.this;
                    if (i2 == 3) {
                        syaVar.ycx(syaVar.fby);
                    } else if (syaVar.jc == 2) {
                        sya.this.ycx();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.ycx.zb.sya
                public void zb(PAGNativeAd pAGNativeAd) {
                }

                @Override // com.bytedance.sdk.openadsdk.ycx.zb.sya
                public void ycx(int i2, int i3) {
                }
            });
        }
    }

    public void ycx(com.bytedance.sdk.openadsdk.ycx.ycx.zb zbVar) {
        thx thxVar = this.zb;
        if (thxVar != null) {
            ((htf) thxVar).wie();
            this.fby = zbVar;
            this.jc = 3;
        }
    }

    public void zb() {
        thx thxVar = this.zb;
        if (thxVar != null) {
            ((htf) thxVar).pmi();
        }
    }

    public void ycx() {
        thx thxVar = this.zb;
        if (thxVar != null) {
            ((htf) thxVar).dy();
            this.jc = 2;
        }
    }
}
