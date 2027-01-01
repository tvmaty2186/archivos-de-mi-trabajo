package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.utils.dc;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ul extends com.bytedance.sdk.openadsdk.core.lt.dj {
    private float ycx;
    private int zb;

    public ul(Context context) {
        super(context);
        this.ycx = 2.25f;
        this.zb = 12;
        ycx();
    }

    public static com.bytedance.sdk.openadsdk.core.lt.dj ycx(Context context, ViewGroup viewGroup) {
        if (context == null || viewGroup == null) {
            return null;
        }
        ul ulVar = new ul(context, 33, 0.0f);
        ulVar.setImageResource(wwx.dj(context, "tt_ad_close_backup"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388661;
        layoutParams.topMargin = dc.zb(context, 20.0f);
        layoutParams.rightMargin = dc.zb(context, 16.0f);
        ulVar.setLayoutParams(layoutParams);
        ulVar.setVisibility(8);
        viewGroup.addView(ulVar);
        return ulVar;
    }

    public static com.bytedance.sdk.openadsdk.core.lt.dj zb(Context context) {
        return new ul(context, 28, 5.0f);
    }

    @Override // com.bytedance.sdk.openadsdk.core.lt.dj, android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams != null) {
            int iZb = dc.zb(getContext(), this.zb);
            layoutParams.width = iZb;
            layoutParams.height = iZb;
        }
        super.setLayoutParams(layoutParams);
    }

    public ul(Context context, int i2, float f) {
        super(context);
        this.ycx = f;
        this.zb = i2;
        ycx();
    }

    public static com.bytedance.sdk.openadsdk.core.lt.dj ycx(Context context) {
        return new ul(context);
    }

    private void ycx() {
        setBackground(dj.ycx());
        setImageResource(wwx.dj(getContext(), "tt_close_btn"));
        int iZb = dc.zb(getContext(), this.ycx);
        setPadding(iZb, iZb, iZb, iZb);
        setScaleType(ImageView.ScaleType.FIT_XY);
    }
}
