package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.do3;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class xz extends lt implements com.bytedance.sdk.component.adexpress.dynamic.lud {
    boolean htf;
    TextView ycx;
    FrameLayout zb;

    public xz(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVar) {
        super(context, dynamicRootView, fbyVar);
        this.htf = false;
        View view = new View(context);
        this.syc = view;
        view.setTag(Integer.valueOf(getClickArea()));
        this.ycx = new TextView(context);
        this.zb = new FrameLayout(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(context, 40.0f), (int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(context, 15.0f));
        layoutParams.gravity = 8388693;
        layoutParams.rightMargin = 20;
        layoutParams.bottomMargin = 20;
        this.ycx.setLayoutParams(layoutParams);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(25.0f);
        gradientDrawable.setColor(Color.parseColor("#57000000"));
        this.ycx.setBackground(gradientDrawable);
        this.ycx.setTextSize(10.0f);
        this.ycx.setGravity(17);
        this.ycx.setTextColor(-1);
        this.ycx.setVisibility(8);
        if (com.bytedance.sdk.component.adexpress.dj.zb()) {
            addView(this.zb, new FrameLayout.LayoutParams(-1, -1));
        }
        addView(this.ycx);
        addView(this.syc, getWidgetLayoutParams());
        if (!com.bytedance.sdk.component.adexpress.dj.zb()) {
            addView(this.zb, getWidgetLayoutParams());
        }
        dynamicRootView.videoView = this.zb;
        dynamicRootView.setVideoListener(this);
    }

    private void sya(View view) {
        if (view == this.ycx || view == ((lt) this).uh) {
            return;
        }
        try {
            if (((Integer) view.getTag(com.bytedance.sdk.component.adexpress.dynamic.ycx.lt)).intValue() == 1) {
                return;
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX6QxVe8gnACqYMKX", "f/cjlA61avGJTtJSuhilPw==", "X+EbnBC1a8uF", 141);
        }
        int i2 = 0;
        view.setVisibility(0);
        if (!(view instanceof ViewGroup)) {
            return;
        }
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i2 >= viewGroup.getChildCount()) {
                return;
            }
            sya(viewGroup.getChildAt(i2));
            i2++;
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.lt, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rmy
    public boolean jw() {
        super.jw();
        double dLud = 0.0d;
        double dDj = 0.0d;
        for (com.bytedance.sdk.component.adexpress.dynamic.dj.fby fbyVarOk = this.ry; fbyVarOk != null; fbyVarOk = fbyVarOk.ok()) {
            double dLt = dDj + ((double) fbyVarOk.lt());
            double dUl = dLud + ((double) fbyVarOk.ul());
            dDj = dLt - ((double) fbyVarOk.dj());
            dLud = dUl - ((double) fbyVarOk.lud());
        }
        try {
            float f = (float) dDj;
            int iYcx = (int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(getContext(), f);
            int iYcx2 = (int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(getContext(), f + this.lud);
            if (com.bytedance.sdk.component.adexpress.dj.zb.ycx(getContext())) {
                int dynamicWidth = ((pmi) this.xkz.getChildAt(0)).getDynamicWidth();
                int i2 = dynamicWidth - iYcx2;
                iYcx2 = dynamicWidth - iYcx;
                iYcx = i2;
            }
            boolean zEquals = "open_ad".equals(this.xkz.getRenderRequest().dj());
            DynamicRootView dynamicRootView = this.xkz;
            if (zEquals) {
                dynamicRootView.videoView = this.zb;
            } else {
                zb zbVar = ((pmi) dynamicRootView.getChildAt(0)).ycx;
                float f2 = (float) dLud;
                zbVar.ycx(iYcx, (int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(getContext(), f2), iYcx2, (int) com.bytedance.sdk.component.adexpress.dj.ul.ycx(getContext(), f2 + this.lt));
            }
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX6QxVe8gnACqYMKX", "f/cjlA61avGJTtJSuhilPw==", "Wv49mRqSaNOJXNJumAisLQ==", 93);
        }
        this.xkz.updateRenderInfoForVideo(dDj, dLud, this.lud, this.lt, this.ok.syc());
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.lud
    public boolean lud() {
        return true;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lud
    public void setTimeUpdate(int i2) {
        if (!this.ry.jc().lud().yw() || i2 <= 0 || this.htf) {
            this.htf = true;
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                sya(getChildAt(i3));
            }
            this.ycx.setVisibility(8);
            return;
        }
        String strConcat = (i2 >= 60 ? MBridgeConstans.ENDCARD_URL_TYPE_PL + (i2 / 60) : "00").concat(":");
        int i4 = i2 % 60;
        this.ycx.setText(i4 > 9 ? strConcat + i4 : do3.e(i4, strConcat, MBridgeConstans.ENDCARD_URL_TYPE_PL));
        this.ycx.setVisibility(0);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.lud
    public void ycx() {
        this.ycx.setVisibility(8);
    }
}
