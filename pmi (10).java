package com.bytedance.sdk.openadsdk.core.jc;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.utils.dc;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class pmi extends ycx {
    private thx ok;
    private FrameLayout ry;
    private FrameLayout ycx;

    public pmi(@NonNull Context context) {
        super(context);
        this.zb = context;
    }

    private void sya() {
        com.bytedance.sdk.openadsdk.core.lt.sya syaVar = new com.bytedance.sdk.openadsdk.core.lt.sya(this.zb);
        this.ycx = syaVar;
        addView(syaVar, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.lt.sya syaVar2 = new com.bytedance.sdk.openadsdk.core.lt.sya(this.zb);
        this.ry = syaVar2;
        this.ycx.addView(syaVar2, new FrameLayout.LayoutParams(-1, -1));
        this.ry.removeAllViews();
    }

    private void zb() {
        this.ul = dc.zb(this.zb, this.ok.getExpectExpressWidth());
        this.fby = dc.zb(this.zb, this.ok.getExpectExpressWidth());
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.ul, this.fby);
        }
        layoutParams.width = this.ul;
        layoutParams.height = this.fby;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        this.sya.zk();
        sya();
    }

    public View getBackupContainerBackgroundView() {
        return this.ycx;
    }

    public FrameLayout getVideoContainer() {
        return this.ry;
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar, thx thxVar, ViewGroup viewGroup) {
        if (tnVar == null) {
            return;
        }
        setBackgroundColor(-1);
        this.sya = tnVar;
        this.ok = thxVar;
        if (tnVar.an() == 7) {
            this.lt = "rewarded_video";
        } else {
            this.lt = "fullscreen_interstitial_ad";
        }
        zb();
        if (com.bytedance.sdk.openadsdk.core.model.htf.sya(tnVar)) {
            this.ok.addView(this, new ViewGroup.LayoutParams(-1, -1));
        } else {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 17;
            this.ok.addView(this, layoutParams);
        }
        int i2 = com.bytedance.sdk.openadsdk.utils.wie.hh;
        View viewFindViewById = viewGroup.findViewById(i2);
        if (viewFindViewById != null) {
            Object tag = viewFindViewById.getTag(i2);
            if (tag instanceof String) {
                String str = (String) tag;
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.htf.zb.zb().ycx(str, viewFindViewById);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.ycx
    public void ycx(View view, int i2, com.bytedance.sdk.openadsdk.core.model.dy dyVar) {
        thx thxVar = this.ok;
        if (thxVar != null) {
            thxVar.ycx(view, i2, dyVar);
        }
    }
}
