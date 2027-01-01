package com.bytedance.sdk.openadsdk.component.reward.view;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class fby extends com.bytedance.sdk.openadsdk.core.lt.sya {
    private final com.bytedance.sdk.openadsdk.component.reward.ycx.zb ycx;

    public fby(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        super(zbVar.oby);
        this.ycx = zbVar;
        if (zbVar.uu != null || Build.VERSION.SDK_INT < 35) {
            return;
        }
        setFitsSystemWindows(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx() {
        FrameLayout.LayoutParams layoutParams;
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.ycx;
        if (zbVar != null && com.bytedance.sdk.openadsdk.core.jc.zb.ycx.zb(zbVar.yzp)) {
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = this.ycx;
            if (zbVar2.sg) {
                return;
            }
            float[] fArrYcx = com.bytedance.sdk.openadsdk.component.reward.ycx.ok.ycx(zbVar2.yzp, zbVar2.bba, false);
            int i2 = (int) fArrYcx[0];
            int i3 = (int) fArrYcx[1];
            ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
            if (layoutParams2 instanceof FrameLayout.LayoutParams) {
                layoutParams = (FrameLayout.LayoutParams) layoutParams2;
            } else {
                layoutParams = layoutParams2 != null ? new FrameLayout.LayoutParams(layoutParams2) : new FrameLayout.LayoutParams(i2, i3);
            }
            boolean z = (layoutParams.width == i2 && layoutParams.height == i3) ? false : true;
            layoutParams.width = i2;
            layoutParams.height = i3;
            layoutParams.gravity = 17;
            if (z) {
                setLayoutParams(layoutParams);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.fby.1
            @Override // java.lang.Runnable
            public void run() {
                fby.this.ycx();
            }
        });
    }

    public void ycx(com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar) {
        RFEndCardBackUpLayout rFEndCardBackUpLayoutUl;
        zbVar.ycx(this);
        if (this.ycx.ycx != 1 && (rFEndCardBackUpLayoutUl = zbVar.ul()) != null) {
            addView(rFEndCardBackUpLayoutUl, new FrameLayout.LayoutParams(-1, -1));
        }
        ycx(zbVar.fby(), this);
        ycx(zbVar.jw(), this);
    }

    private void ycx(View view, ViewGroup viewGroup) {
        if (view != null) {
            viewGroup.addView(view, new FrameLayout.LayoutParams(-1, -1));
        }
    }
}
