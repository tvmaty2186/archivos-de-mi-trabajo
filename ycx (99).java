package com.bytedance.sdk.openadsdk.core.ry.zb.ul;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx extends com.bytedance.adsdk.ugeno.jc.zb.ycx {
    private final com.bytedance.adsdk.ugeno.jc.zb.ycx ycx;
    private final com.bytedance.adsdk.ugeno.jc.zb.ycx zb;

    public ycx(Context context) {
        super(context);
        com.bytedance.adsdk.ugeno.jc.zb.ycx ycxVar = new com.bytedance.adsdk.ugeno.jc.zb.ycx(context);
        this.ycx = ycxVar;
        addView(ycxVar, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.adsdk.ugeno.jc.zb.ycx ycxVar2 = new com.bytedance.adsdk.ugeno.jc.zb.ycx(context);
        this.zb = ycxVar2;
        ycxVar2.setBackgroundColor(0);
        addView(ycxVar2, new FrameLayout.LayoutParams(-1, -1));
    }

    public com.bytedance.adsdk.ugeno.jc.zb.ycx getMarkView() {
        return this.zb;
    }

    public com.bytedance.adsdk.ugeno.jc.zb.ycx getVideoView() {
        return this.ycx;
    }

    @Override // android.view.View
    public void setOnClickListener(@Nullable View.OnClickListener onClickListener) {
        this.zb.setOnClickListener(onClickListener);
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.zb.setOnTouchListener(onTouchListener);
    }
}
