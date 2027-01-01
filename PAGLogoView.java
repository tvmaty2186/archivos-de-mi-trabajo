package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.dc;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class PAGLogoView extends LinearLayout {
    protected int containerHeight;
    private com.bytedance.sdk.openadsdk.core.lt.dj mAdLogo;
    private com.bytedance.sdk.openadsdk.core.lt.fby mAdText;

    public PAGLogoView(Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        initView(context);
    }

    public static PAGLogoView createPAGLogoViewByMaterial(Context context, tn tnVar) {
        PAGLogoView pAGLogoView = new PAGLogoView(context);
        pAGLogoView.initData(tnVar);
        return pAGLogoView;
    }

    private void initView(Context context) {
        int iZb = dc.zb(context, 2.0f);
        this.containerHeight = dc.zb(getContext(), 12.0f);
        this.mAdLogo = new com.bytedance.sdk.openadsdk.core.lt.dj(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(dc.zb(context, 14.0f), dc.zb(context, 6.0f));
        layoutParams.leftMargin = iZb;
        this.mAdLogo.setLayoutParams(layoutParams);
        this.mAdLogo.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.mAdText = new com.bytedance.sdk.openadsdk.core.lt.fby(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, this.containerHeight);
        layoutParams2.leftMargin = iZb;
        layoutParams2.rightMargin = iZb;
        this.mAdText.setLayoutParams(layoutParams2);
        this.mAdText.setTextSize(1, 8.0f);
        this.mAdText.setGravity(17);
        this.mAdText.setTextColor(Color.parseColor("#BFFFFFFF"));
        addView(this.mAdLogo);
        addView(this.mAdText);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColor(Color.parseColor("#26000000"));
        gradientDrawable.setCornerRadius(iZb);
        setBackground(gradientDrawable);
        setGravity(16);
    }

    public void initData(com.bytedance.sdk.openadsdk.core.model.zb zbVar) {
        if (zbVar == null) {
            return;
        }
        if (zbVar.lt()) {
            this.mAdLogo.setImageDrawable(wwx.sya(com.bytedance.sdk.openadsdk.core.pmi.ycx(), "tt_ad_logo"));
        } else {
            String strYcx = zbVar.ycx();
            if (TextUtils.isEmpty(strYcx)) {
                this.mAdLogo.setVisibility(8);
            } else {
                if (strYcx.contains("logo")) {
                    this.mAdLogo.setImageDrawable(wwx.sya(com.bytedance.sdk.openadsdk.core.pmi.ycx(), "tt_ad_logo"));
                } else {
                    com.bytedance.sdk.openadsdk.jc.dj.ycx(strYcx).sya(1).ycx(this.mAdLogo);
                }
                this.mAdLogo.setVisibility(0);
            }
        }
        String strZb = zbVar.zb();
        if (zbVar.lt()) {
            this.mAdText.setText(wwx.ycx(com.bytedance.sdk.openadsdk.core.pmi.ycx(), "tt_logo_en"));
            return;
        }
        boolean zIsEmpty = TextUtils.isEmpty(strZb);
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar = this.mAdText;
        if (zIsEmpty) {
            fbyVar.setVisibility(8);
        } else {
            fbyVar.setText(strZb);
            this.mAdText.setVisibility(0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i2, int i3) {
        super.onMeasure(i2, i3);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        layoutParams.width = -2;
        layoutParams.height = this.containerHeight;
        super.setLayoutParams(com.bytedance.sdk.openadsdk.core.lt.jw.ycx(this, layoutParams));
    }

    public PAGLogoView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public PAGLogoView(Context context) {
        this(context, null);
    }

    public PAGLogoView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        initView(context);
    }

    public void initData(tn tnVar) {
        if (tnVar == null) {
            return;
        }
        initData(tnVar.mnf());
    }
}
