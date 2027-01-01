package com.bytedance.sdk.openadsdk.core.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.activity.single.IABLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.single.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ok extends FrameLayout {
    private wie dj;
    private String fby;
    private com.bytedance.sdk.openadsdk.core.sya.ycx jw;
    private com.bytedance.sdk.openadsdk.core.lt.fby lt;
    private PAGLogoView lud;
    private TextView sya;
    private tn ul;
    private boolean ycx;
    private pmi zb;

    public ok(@NonNull Context context) {
        super(context);
        setVisibility(8);
        setId(com.bytedance.sdk.openadsdk.utils.wie.nc);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void ycx() {
        if (this.ycx) {
            return;
        }
        this.ycx = true;
        zb();
        if (this.zb != null && this.ul.yyc() != null && !TextUtils.isEmpty(this.ul.yyc().ycx())) {
            com.bytedance.sdk.openadsdk.htf.zb.zb().ycx(this.ul.yyc(), this.zb, this.ul);
        }
        wie wieVar = this.dj;
        if (wieVar != null) {
            dc.ycx((TextView) null, wieVar, this.ul);
            if (this.ul.znc() != null) {
                this.dj.setVisibility(0);
            }
        }
        if (this.sya != null) {
            if (this.ul.znc() == null || TextUtils.isEmpty(this.ul.znc().zb())) {
                boolean zIsEmpty = TextUtils.isEmpty(this.ul.sp());
                TextView textView = this.sya;
                if (zIsEmpty) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(this.ul.sp());
                }
            } else {
                this.sya.setText(this.ul.znc().zb());
            }
        }
        if (this.lt != null) {
            String strSpv = this.ul.spv();
            boolean zIsEmpty2 = TextUtils.isEmpty(strSpv);
            com.bytedance.sdk.openadsdk.core.lt.fby fbyVar = this.lt;
            if (zIsEmpty2) {
                fbyVar.setVisibility(8);
            } else {
                fbyVar.setText(strSpv);
            }
        }
        this.lud.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.ok.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    if (com.bytedance.sdk.openadsdk.utils.zb.lud() && com.bytedance.sdk.openadsdk.core.pmi.dj().av()) {
                        IABLandingPageActivity.ycx(ok.this.getContext(), ok.this.ul, ok.this.fby);
                    } else {
                        TTWebsiteActivity.ycx(ok.this.getContext(), ok.this.ul, ok.this.fby);
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+SSRBLl9", "acgdmQKlaMWMT/Vcjxq1OHfvNJoWqC2W", "VOAOmQq/Yg==", Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE);
                }
            }
        });
    }

    private void zb() {
        Context context = getContext();
        boolean z = this.ul.pvm() == 1;
        setBackgroundColor(-16777216);
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar = new com.bytedance.sdk.openadsdk.core.lt.lud(context);
        ludVar.setGravity(1);
        ludVar.setOrientation(1);
        FrameLayout.LayoutParams layoutParams = z ? new FrameLayout.LayoutParams(-1, -2) : new FrameLayout.LayoutParams(dc.zb(context, 327.0f), -2);
        layoutParams.gravity = 17;
        int iZb = dc.zb(context, 24.0f);
        layoutParams.rightMargin = iZb;
        layoutParams.leftMargin = iZb;
        addView(ludVar, layoutParams);
        pmi pmiVar = new pmi(context);
        this.zb = pmiVar;
        pmiVar.setBackgroundColor(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(dc.zb(context, 80.0f), dc.zb(context, 80.0f));
        layoutParams2.bottomMargin = dc.zb(context, 12.0f);
        ludVar.addView(this.zb, layoutParams2);
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar = new com.bytedance.sdk.openadsdk.core.lt.fby(context);
        this.sya = fbyVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        fbyVar.setEllipsize(truncateAt);
        this.sya.setGravity(17);
        this.sya.setMaxLines(2);
        this.sya.setMaxWidth(dc.zb(context, 180.0f));
        this.sya.setTextColor(-1);
        this.sya.setTextSize(2, 24.0f);
        ludVar.addView(this.sya, new LinearLayout.LayoutParams(-1, -2));
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar2 = new com.bytedance.sdk.openadsdk.core.lt.fby(context);
        this.lt = fbyVar2;
        fbyVar2.setEllipsize(truncateAt);
        this.lt.setGravity(17);
        this.lt.setMaxLines(2);
        this.lt.setTextColor(Color.parseColor("#BFFFFFFF"));
        this.lt.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = dc.zb(context, 8.0f);
        ludVar.addView(this.lt, layoutParams3);
        this.dj = new wie(context, true);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, dc.zb(context, 16.0f));
        layoutParams4.topMargin = dc.zb(context, 12.0f);
        this.dj.setVisibility(8);
        ludVar.addView(this.dj, layoutParams4);
        this.lud = PAGLogoView.createPAGLogoViewByMaterial(context, this.ul);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, dc.zb(context, 14.0f));
        layoutParams5.gravity = 8388691;
        layoutParams5.leftMargin = dc.zb(context, 18.0f);
        if (z) {
            layoutParams5.bottomMargin = dc.zb(context, 61.0f);
        } else {
            layoutParams5.bottomMargin = dc.zb(context, 24.0f);
        }
        addView(this.lud, layoutParams5);
    }

    public void setClickListener(com.bytedance.sdk.openadsdk.core.sya.ycx ycxVar) {
        this.jw = ycxVar;
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        if (i2 == 0) {
            ycx();
        }
    }

    public void ycx(tn tnVar, String str, com.bytedance.sdk.openadsdk.core.sya.ycx ycxVar) {
        this.ul = tnVar;
        this.fby = str;
        this.jw = ycxVar;
    }
}
