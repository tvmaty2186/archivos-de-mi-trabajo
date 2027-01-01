package com.bytedance.sdk.openadsdk.component.reward.ycx;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.utils.dc;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ry {
    private final zb dj;
    private boolean lt;
    private boolean lud = false;
    private final Activity sya;
    com.bytedance.sdk.openadsdk.component.reward.top.sya ycx;
    com.bytedance.sdk.component.adexpress.dynamic.dj zb;

    public ry(zb zbVar) {
        this.sya = zbVar.yzp;
        this.dj = zbVar;
    }

    public void dj(boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.top.sya syaVar;
        if (this.lt || (syaVar = this.ycx) == null) {
            return;
        }
        syaVar.setShowSkip(z);
    }

    public void lud(boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.top.sya syaVar;
        if (this.lt || (syaVar = this.ycx) == null) {
            return;
        }
        syaVar.setSkipEnable(z);
    }

    public void sya(boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.top.sya syaVar;
        if (this.lt || (syaVar = this.ycx) == null) {
            return;
        }
        syaVar.setShowSound(z);
    }

    public void ycx(int i2) {
        View viewFindViewById;
        com.bytedance.sdk.openadsdk.component.reward.top.sya syaVar = this.ycx;
        if (syaVar == null || syaVar.getITopLayout() == null || i2 == 0 || (viewFindViewById = this.ycx.getITopLayout().findViewById(520093713)) == null || !(viewFindViewById.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) || viewFindViewById.getWidth() <= 0 || viewFindViewById.getVisibility() != 0) {
            return;
        }
        int[] iArr = new int[2];
        viewFindViewById.getLocationOnScreen(iArr);
        int width = i2 - (viewFindViewById.getWidth() + iArr[0]);
        if (width < dc.zb(this.sya, 16.0f)) {
            ((ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams()).rightMargin = (dc.zb(this.sya, 16.0f) - width) + ((ViewGroup.MarginLayoutParams) viewFindViewById.getLayoutParams()).rightMargin;
            viewFindViewById.requestLayout();
        }
    }

    public void zb(boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.top.sya syaVar = this.ycx;
        if (syaVar != null) {
            syaVar.setSoundMute(z);
        }
        com.bytedance.sdk.component.adexpress.dynamic.dj djVar = this.zb;
        if (djVar != null) {
            djVar.setSoundMute(z);
        }
    }

    public void dj() {
        com.bytedance.sdk.openadsdk.component.reward.top.sya syaVar = this.ycx;
        if (syaVar != null) {
            syaVar.clickSkip();
        }
    }

    public void lud() {
        com.bytedance.sdk.openadsdk.component.reward.top.sya syaVar;
        if (this.lt || (syaVar = this.ycx) == null) {
            return;
        }
        syaVar.setSkipInvisiable();
    }

    public void sya() {
        com.bytedance.sdk.openadsdk.component.reward.top.sya syaVar;
        if (this.lt || (syaVar = this.ycx) == null) {
            return;
        }
        syaVar.showSkipButton();
    }

    public void zb() {
        com.bytedance.sdk.openadsdk.component.reward.top.sya syaVar;
        if (this.lt || (syaVar = this.ycx) == null) {
            return;
        }
        syaVar.showCountDownText();
    }

    public void ycx(boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.top.sya syaVar;
        if (this.lt || (syaVar = this.ycx) == null) {
            return;
        }
        syaVar.setShowDislike(z);
    }

    public void ycx(String str, CharSequence charSequence) {
        com.bytedance.sdk.openadsdk.component.reward.top.sya syaVar;
        if (this.lt || (syaVar = this.ycx) == null) {
            return;
        }
        syaVar.setTime(String.valueOf(str), charSequence);
    }

    public void ycx(CharSequence charSequence) {
        com.bytedance.sdk.openadsdk.component.reward.top.sya syaVar;
        if (this.lt || (syaVar = this.ycx) == null) {
            return;
        }
        syaVar.setSkipText(charSequence);
    }

    public void ycx(String str) {
        com.bytedance.sdk.openadsdk.component.reward.top.sya syaVar = this.ycx;
        if (syaVar != null) {
            syaVar.clickSound(str);
        }
    }

    public void ycx(com.bytedance.sdk.openadsdk.component.reward.top.zb zbVar) {
        com.bytedance.sdk.openadsdk.component.reward.top.sya syaVar = this.ycx;
        if (syaVar != null) {
            syaVar.setListener(zbVar);
        }
    }

    public void ycx(com.bytedance.sdk.component.adexpress.dynamic.dj djVar) {
        this.zb = djVar;
    }

    public void ycx() {
        if (this.lud) {
            return;
        }
        this.lud = true;
        zb zbVar = this.dj;
        com.bytedance.sdk.openadsdk.component.reward.top.sya syaVar = zbVar.bjp;
        if (syaVar != null) {
            this.ycx = syaVar;
            this.lt = true;
        } else {
            this.ycx = (com.bytedance.sdk.openadsdk.component.reward.top.sya) zbVar.ifb.findViewById(com.bytedance.sdk.openadsdk.utils.wie.wnd);
        }
        com.bytedance.sdk.openadsdk.component.reward.top.sya syaVar2 = this.ycx;
        if (syaVar2 != null) {
            syaVar2.ycx(this.dj.zb);
            if (this.dj.zb.wnd()) {
                ycx(false);
            } else {
                ycx(this.dj.zb.kfb());
            }
        }
    }
}
