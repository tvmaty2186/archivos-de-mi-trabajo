package com.bytedance.sdk.openadsdk.ycx.zb.ycx;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.core.jc.htf;
import com.bytedance.sdk.openadsdk.core.jc.thx;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.ry.lt;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.ycx.zb.fby;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya extends fby {
    protected String ea;
    protected final Context fby;
    protected thx jc;
    protected AdSlot jw;
    private boolean ok;

    public sya(@NonNull Context context, tn tnVar, AdSlot adSlot) {
        super(context, tnVar, 5, true);
        this.ea = "embeded_ad";
        this.ok = false;
        this.zb.thx(1);
        this.dj.ycx(this);
        this.fby = context;
        this.jw = adSlot;
        ycx();
        zb();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(float f, float f2) {
        thx thxVar = this.jc;
        if (thxVar != null && lt.ycx(thxVar.getDynamicShowType())) {
            ViewGroup.LayoutParams layoutParams = this.jc.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-1, -1);
            } else {
                layoutParams.width = -1;
                layoutParams.height = -1;
            }
            this.jc.setLayoutParams(layoutParams);
            return;
        }
        int iZb = dc.zb(this.fby, f);
        int iZb2 = dc.zb(this.fby, f2);
        ViewGroup.LayoutParams layoutParams2 = this.jc.getLayoutParams();
        if (layoutParams2 == null) {
            layoutParams2 = new ViewGroup.LayoutParams(iZb, iZb2);
        } else {
            layoutParams2.width = iZb;
            layoutParams2.height = iZb2;
        }
        this.jc.setLayoutParams(layoutParams2);
    }

    private void zb() {
        thx thxVar = this.jc;
        if (thxVar != null) {
            thxVar.setBackupListener(new com.bytedance.sdk.component.adexpress.zb.sya() { // from class: com.bytedance.sdk.openadsdk.ycx.zb.ycx.sya.1
                @Override // com.bytedance.sdk.component.adexpress.zb.sya
                public boolean ycx(ViewGroup viewGroup, int i2) {
                    ycx ycxVar = new ycx(sya.this.jc.getContext());
                    ycxVar.setExtraFuncationHelper(((fby) sya.this).dj);
                    ycxVar.ycx(sya.this.jc);
                    return true;
                }
            });
        }
    }

    public void lud() {
        thx thxVar = this.jc;
        if (thxVar != null) {
            thxVar.thx();
        }
    }

    public void sya() {
        thx thxVar = this.jc;
        if (thxVar != null) {
            thxVar.setExpressInteractionListener(new PAGExpressAdWrapperListener() { // from class: com.bytedance.sdk.openadsdk.ycx.zb.ycx.sya.2
                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderSuccess(View view, float f, float f2) {
                    boolean zTn = sya.this.jc.tn();
                    sya syaVar = sya.this;
                    if (!zTn) {
                        syaVar.ycx(f, f2);
                        if (sya.this.ok) {
                            sya.this.jc.uh();
                            return;
                        }
                        return;
                    }
                    Context context = syaVar.fby;
                    tn tnVar = ((fby) syaVar).zb;
                    sya syaVar2 = sya.this;
                    com.bytedance.sdk.openadsdk.ycx.zb.zb zbVar = new com.bytedance.sdk.openadsdk.ycx.zb.zb(context, tnVar, 5, syaVar2.jw, ((fby) syaVar2).dj, ((fby) sya.this).ycx);
                    sya syaVar3 = sya.this;
                    if (syaVar3 instanceof zb) {
                        zbVar.ycx(((htf) syaVar3.dj()).getVideoAdListener());
                    }
                    ((fby) sya.this).dj.ycx((com.bytedance.sdk.openadsdk.core.sya.ycx) sya.this.jc.getClickCreativeListener());
                    PAGMediaView pAGMediaViewJw = ((fby) sya.this).dj.jw();
                    if (pAGMediaViewJw == null) {
                        pAGMediaViewJw = new PAGMediaView(sya.this.fby);
                    }
                    sya.this.jc.addView(pAGMediaViewJw);
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGAdWrapperListener
                public void onAdClicked() {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onAdDismissed() {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onAdShow(View view, int i2) {
                }

                @Override // com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener
                public void onRenderFail(View view, String str, int i2) {
                }
            });
        }
    }

    public thx dj() {
        return this.jc;
    }

    public void ycx() {
        this.jc = new thx(this.fby, this.zb, this.jw, this.ea);
        sya();
    }

    public void ycx(boolean z) {
        this.ok = z;
    }
}
