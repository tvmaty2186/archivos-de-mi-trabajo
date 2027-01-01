package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.utils.dc;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ea {
    private com.bytedance.sdk.openadsdk.core.widget.pmi dj;
    private com.bytedance.sdk.openadsdk.core.lt.fby lud;
    private com.bytedance.sdk.openadsdk.core.widget.jw sya;
    protected View ycx = lud();
    protected Context zb;

    public ea(Context context) {
        this.zb = context;
    }

    private View lud() {
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar = new com.bytedance.sdk.openadsdk.core.lt.lud(this.zb);
        ludVar.setGravity(1);
        ludVar.setOrientation(1);
        com.bytedance.sdk.openadsdk.core.widget.pmi pmiVar = new com.bytedance.sdk.openadsdk.core.widget.pmi(this.zb);
        this.dj = pmiVar;
        pmiVar.setId(520093745);
        int iZb = dc.zb(this.zb, 64.0f);
        ludVar.addView(this.dj, new LinearLayout.LayoutParams(iZb, iZb));
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar = new com.bytedance.sdk.openadsdk.core.lt.fby(this.zb);
        this.lud = fbyVar;
        fbyVar.setId(520093746);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dc.zb(this.zb, 219.0f), -2);
        layoutParams.topMargin = dc.zb(this.zb, 16.0f);
        this.lud.setLayoutParams(layoutParams);
        this.lud.setEllipsize(TextUtils.TruncateAt.END);
        this.lud.setGravity(17);
        this.lud.setMaxWidth(dc.zb(this.zb, 150.0f));
        this.lud.setMaxLines(2);
        this.lud.setTextColor(-1);
        this.lud.setTextSize(1, 16.0f);
        ludVar.addView(this.lud);
        this.sya = new com.bytedance.sdk.openadsdk.core.widget.jw(this.zb);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(dc.zb(this.zb, 219.0f), dc.zb(this.zb, 6.0f));
        layoutParams2.topMargin = dc.zb(this.zb, 32.0f);
        ludVar.addView(this.sya, layoutParams2);
        return ludVar;
    }

    public void dj() {
        this.ycx = null;
        this.zb = null;
    }

    public com.bytedance.sdk.openadsdk.core.lt.fby sya() {
        return this.lud;
    }

    public void ycx(int i2) {
        this.sya.setProgress(i2);
    }

    public com.bytedance.sdk.openadsdk.core.widget.pmi zb() {
        return this.dj;
    }

    public View ycx() {
        return this.ycx;
    }
}
