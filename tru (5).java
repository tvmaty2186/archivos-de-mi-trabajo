package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class tru extends lt implements com.bytedance.sdk.component.adexpress.dynamic.sya {
    private int htf;
    private int thx;
    private boolean wwx;
    int ycx;
    boolean zb;

    public tru(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar) {
        super(context, dynamicRootView, fbyVar);
        this.thx = 0;
        setTag(Integer.valueOf(getClickArea()));
        ycx();
        dynamicRootView.setTimeOutListener(this);
        if (dynamicRootView.getRenderRequest() == null || dynamicRootView.getRenderRequest().hf()) {
            return;
        }
        View view = this.syc;
        if (view != null) {
            view.setVisibility(8);
        }
        setVisibility(8);
    }

    private void ycx() {
        List<com.bytedance.sdk.component.adexpress.dynamic.dj.fby> listEa = this.ry.ea();
        if (listEa == null || listEa.size() <= 0) {
            return;
        }
        for (com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar : listEa) {
            if (TextUtils.equals("skip-with-time-skip-btn", fbyVar.jc().zb())) {
                int iYcx = (int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(this.ea, fbyVar.fby() + (com.bytedance.sdk.component.adexpress.dj.zb() ? fbyVar.ry() : 0));
                this.htf = iYcx;
                this.ycx = this.ul - iYcx;
                break;
            }
        }
        this.thx = this.ul - this.ycx;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.lt
    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.lt, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rmy
    public boolean jw() {
        if (com.bytedance.sdk.component.adexpress.dj.lt.zb(this.xkz.getRenderRequest().dj())) {
            return true;
        }
        super.jw();
        setPadding((int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(com.bytedance.sdk.component.adexpress.dj.ycx(), this.ok.sya()), (int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(com.bytedance.sdk.component.adexpress.dj.ycx(), this.ok.zb()), (int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(com.bytedance.sdk.component.adexpress.dj.ycx(), this.ok.dj()), (int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(com.bytedance.sdk.component.adexpress.dj.ycx(), this.ok.ycx()));
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.lud
    public void lt() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        boolean z = this.zb;
        int i2 = this.jw;
        if (z) {
            layoutParams.leftMargin = i2;
        } else {
            layoutParams.leftMargin = i2 + this.thx;
        }
        if (this.wwx && this.ok != null) {
            layoutParams.leftMargin = ((this.jw + this.thx) - ((int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(com.bytedance.sdk.component.adexpress.dj.ycx(), this.ok.sya()))) - ((int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(com.bytedance.sdk.component.adexpress.dj.ycx(), this.ok.dj()));
        }
        boolean zZb = com.bytedance.sdk.component.adexpress.dj.zb();
        int i3 = this.jc;
        if (zZb) {
            layoutParams.topMargin = i3 - ((int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(com.bytedance.sdk.component.adexpress.dj.ycx(), this.ok.zb()));
        } else {
            layoutParams.topMargin = i3;
        }
        layoutParams.setMarginStart(layoutParams.leftMargin);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
        if (this.wwx && this.ok != null) {
            setMeasuredDimension(this.htf + ((int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(com.bytedance.sdk.component.adexpress.dj.ycx(), this.ok.sya())) + ((int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(com.bytedance.sdk.component.adexpress.dj.ycx(), this.ok.dj())), this.fby);
        } else if (this.zb) {
            setMeasuredDimension(this.ul, this.fby);
        } else {
            setMeasuredDimension(this.ycx, this.fby);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.sya
    public void ycx(CharSequence charSequence, boolean z, int i2, boolean z2) {
        if (z2 && this.wwx != z2) {
            this.wwx = z2;
            lt();
            return;
        }
        if (z && this.zb != z) {
            this.zb = z;
            lt();
        }
        this.zb = z;
    }
}
