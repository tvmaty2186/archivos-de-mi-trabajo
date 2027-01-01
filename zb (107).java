package com.bytedance.sdk.openadsdk.core.dj;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.single.IABLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.single.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.single.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.jc.htf;
import com.bytedance.sdk.openadsdk.core.jc.thx;
import com.bytedance.sdk.openadsdk.core.jc.uh;
import com.bytedance.sdk.openadsdk.core.model.dy;
import com.bytedance.sdk.openadsdk.core.model.pmi;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.ry;
import com.bytedance.sdk.openadsdk.core.widget.wie;
import com.bytedance.sdk.openadsdk.core.widget.xkz;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.ea;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb extends com.bytedance.sdk.openadsdk.core.jc.ycx {
    public static uh[] ycx = {new uh(1, 6.4f, Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 50), new uh(4, 1.2f, 300, 250)};
    private ycx ok;
    private thx ry;
    private PAGBannerAdWrapperListener syc;
    private String xkz;

    public zb(@NonNull Context context) {
        super(context);
        this.zb = context;
    }

    private void dj() {
        ycx ycxVarLt = lt();
        this.ok = ycxVarLt;
        View view = ycxVarLt.lt;
        if (view != null) {
            view.setOnClickListener(jc());
        }
        xkz xkzVar = this.ok.ycx;
        if (xkzVar != null) {
            List<pmi> listCu = this.sya.cu();
            if (listCu != null && !listCu.isEmpty()) {
                com.bytedance.sdk.openadsdk.htf.zb.zb().ycx(listCu.get(0), xkzVar, this.sya);
            }
            ycx((View) xkzVar, true);
            xkzVar.setTag(520093762, Boolean.TRUE);
        }
    }

    private ycx fby() {
        int iZb = dc.zb(this.zb, 8.0f);
        int iZb2 = dc.zb(this.zb, 21.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.zb);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        relativeLayout.setPadding(iZb, iZb, iZb, iZb2);
        relativeLayout.setLayoutParams(layoutParams);
        addView(relativeLayout);
        LinearLayout linearLayout = new LinearLayout(this.zb);
        linearLayout.setId(520093737);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(layoutParams2);
        relativeLayout.addView(linearLayout);
        com.bytedance.sdk.openadsdk.core.widget.pmi pmiVar = new com.bytedance.sdk.openadsdk.core.widget.pmi(this.zb);
        pmiVar.setId(520093738);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(dc.zb(this.zb, 52.0f), dc.zb(this.zb, 52.0f));
        pmiVar.setScaleType(ImageView.ScaleType.FIT_XY);
        pmiVar.setLayoutParams(layoutParams3);
        linearLayout.addView(pmiVar);
        LinearLayout linearLayout2 = new LinearLayout(this.zb);
        linearLayout2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 1.0f;
        layoutParams4.leftMargin = iZb;
        layoutParams4.rightMargin = iZb;
        layoutParams4.setMarginStart(iZb);
        layoutParams4.setMarginEnd(iZb);
        linearLayout.addView(linearLayout2, layoutParams4);
        TextView textView = new TextView(this.zb);
        textView.setId(520093730);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor("#FF3E3E3E"));
        textView.setTextSize(16.0f);
        textView.setLayoutParams(layoutParams5);
        linearLayout2.addView(textView);
        wie wieVar = new wie(this.zb);
        wieVar.setId(520093735);
        linearLayout2.addView(wieVar, new LinearLayout.LayoutParams(-2, -2));
        TextView textView2 = new TextView(this.zb);
        textView2.setId(520093703);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(dc.zb(this.zb, 76.0f), dc.zb(this.zb, 36.0f));
        textView2.setBackground(ea.ycx(this.zb, 18));
        textView2.setEllipsize(truncateAt);
        textView2.setMaxLines(1);
        textView2.setGravity(17);
        textView2.setText(wwx.ycx(this.zb, "tt_video_download_apk"));
        textView2.setTextColor(-1);
        textView2.setTextSize(14.0f);
        textView2.setLayoutParams(layoutParams6);
        linearLayout.addView(textView2);
        FrameLayout frameLayout = new FrameLayout(this.zb);
        frameLayout.setLayoutDirection(3);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams7.addRule(2, linearLayout.getId());
        layoutParams7.bottomMargin = iZb2;
        frameLayout.setLayoutParams(layoutParams7);
        relativeLayout.addView(frameLayout);
        xkz xkzVar = new xkz(this.zb);
        xkzVar.setId(520093736);
        xkzVar.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams8 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams8.gravity = 17;
        frameLayout.addView(xkzVar, layoutParams8);
        View viewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(this.zb, this.sya);
        viewCreatePAGLogoViewByMaterial.setId(520093739);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams9.addRule(10);
        layoutParams9.addRule(9);
        layoutParams9.setMargins(iZb, iZb, 0, 0);
        viewCreatePAGLogoViewByMaterial.setLayoutParams(layoutParams9);
        relativeLayout.addView(viewCreatePAGLogoViewByMaterial);
        return new ycx(pmiVar, viewCreatePAGLogoViewByMaterial, textView2, textView, xkzVar, wieVar, frameLayout);
    }

    private View.OnClickListener jc() {
        return new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.dj.zb.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (com.bytedance.sdk.openadsdk.utils.zb.lud() && com.bytedance.sdk.openadsdk.core.pmi.dj().av()) {
                    IABLandingPageActivity.ycx(((com.bytedance.sdk.openadsdk.core.jc.ycx) zb.this).zb, ((com.bytedance.sdk.openadsdk.core.jc.ycx) zb.this).sya, ((com.bytedance.sdk.openadsdk.core.jc.ycx) zb.this).lt);
                } else {
                    TTWebsiteActivity.ycx(((com.bytedance.sdk.openadsdk.core.jc.ycx) zb.this).zb, ((com.bytedance.sdk.openadsdk.core.jc.ycx) zb.this).sya, ((com.bytedance.sdk.openadsdk.core.jc.ycx) zb.this).lt);
                }
            }
        };
    }

    private ycx jw() {
        int iZb = dc.zb(this.zb, 8.0f);
        int iZb2 = dc.zb(this.zb, 21.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.zb);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        relativeLayout.setPadding(iZb, iZb, iZb, iZb2);
        relativeLayout.setLayoutParams(layoutParams);
        addView(relativeLayout);
        LinearLayout linearLayout = new LinearLayout(this.zb);
        linearLayout.setId(520093737);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(12);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(layoutParams2);
        relativeLayout.addView(linearLayout);
        com.bytedance.sdk.openadsdk.core.widget.pmi pmiVar = new com.bytedance.sdk.openadsdk.core.widget.pmi(this.zb);
        pmiVar.setId(520093738);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(dc.zb(this.zb, 52.0f), dc.zb(this.zb, 52.0f));
        pmiVar.setScaleType(ImageView.ScaleType.FIT_XY);
        pmiVar.setLayoutParams(layoutParams3);
        linearLayout.addView(pmiVar);
        LinearLayout linearLayout2 = new LinearLayout(this.zb);
        linearLayout2.setOrientation(1);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(0, -2);
        layoutParams4.weight = 1.0f;
        layoutParams4.leftMargin = iZb;
        layoutParams4.rightMargin = iZb;
        layoutParams4.setMarginStart(iZb);
        layoutParams4.setMarginEnd(iZb);
        linearLayout.addView(linearLayout2, layoutParams4);
        TextView textView = new TextView(this.zb);
        textView.setId(520093730);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor("#FF3E3E3E"));
        textView.setTextSize(16.0f);
        textView.setLayoutParams(layoutParams5);
        linearLayout2.addView(textView);
        wie wieVar = new wie(this.zb);
        wieVar.setId(520093735);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams6.topMargin = dc.zb(this.zb, 4.0f);
        linearLayout2.addView(wieVar, layoutParams6);
        TextView textView2 = new TextView(this.zb);
        textView2.setId(520093703);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(dc.zb(this.zb, 76.0f), dc.zb(this.zb, 36.0f));
        textView2.setBackground(ea.ycx(this.zb, 18));
        textView2.setEllipsize(truncateAt);
        textView2.setMaxLines(1);
        textView2.setGravity(17);
        textView2.setText(wwx.ycx(this.zb, "tt_video_download_apk"));
        textView2.setTextColor(-1);
        textView2.setTextSize(14.0f);
        textView2.setLayoutParams(layoutParams7);
        linearLayout.addView(textView2);
        FrameLayout frameLayout = new FrameLayout(this.zb);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams8.addRule(2, linearLayout.getId());
        layoutParams8.bottomMargin = iZb2;
        frameLayout.setLayoutParams(layoutParams8);
        relativeLayout.addView(frameLayout);
        ry ryVar = new ry(this.zb);
        ryVar.setId(520093736);
        FrameLayout.LayoutParams layoutParams9 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams9.gravity = 17;
        ryVar.setLayoutParams(layoutParams9);
        frameLayout.addView(ryVar);
        View viewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(this.zb, this.sya);
        viewCreatePAGLogoViewByMaterial.setId(520093739);
        RelativeLayout.LayoutParams layoutParams10 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams10.addRule(10);
        layoutParams10.addRule(9);
        layoutParams10.setMargins(iZb, iZb, 0, 0);
        viewCreatePAGLogoViewByMaterial.setLayoutParams(layoutParams10);
        relativeLayout.addView(viewCreatePAGLogoViewByMaterial);
        return new ycx(pmiVar, viewCreatePAGLogoViewByMaterial, textView2, textView, ryVar, wieVar, frameLayout);
    }

    private ycx lt() {
        int iZb = dc.zb(this.zb, 8.0f);
        xkz xkzVar = new xkz(this.zb);
        xkzVar.setId(520093736);
        xkzVar.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(xkzVar, layoutParams);
        View viewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(this.zb, this.sya);
        viewCreatePAGLogoViewByMaterial.setId(520093739);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(iZb, iZb, 0, 0);
        layoutParams2.gravity = 8388659;
        viewCreatePAGLogoViewByMaterial.setLayoutParams(layoutParams2);
        addView(viewCreatePAGLogoViewByMaterial);
        return new ycx(viewCreatePAGLogoViewByMaterial, xkzVar);
    }

    private void lud() {
        TextView textView;
        tn tnVar = this.sya;
        if (tnVar != null) {
            int iPk = tnVar.pk();
            if (this.sya.ci() == null) {
                ycx ycxVarFby = fby();
                this.ok = ycxVarFby;
                xkz xkzVar = ycxVarFby.ycx;
                ImageView imageView = ycxVarFby.sya;
                TextView textView2 = ycxVarFby.zb;
                TextView textView3 = ycxVarFby.ul;
                View view = ycxVarFby.lt;
                if (view != null) {
                    view.setOnClickListener(jc());
                }
                ViewGroup.LayoutParams layoutParams = xkzVar.getLayoutParams();
                if (this.ul - (dc.zb(this.zb, 8.0f) * 2) >= ((this.fby - dc.zb(this.zb, 8.0f)) - (dc.zb(this.zb, 21.0f) * 2)) - dc.zb(this.zb, 52.0f)) {
                    layoutParams.width = -2;
                    layoutParams.height = -1;
                } else {
                    layoutParams.width = -1;
                    layoutParams.height = -2;
                }
                xkzVar.setLayoutParams(layoutParams);
                if (iPk == 33) {
                    xkzVar.setRatio(1.0f);
                } else {
                    xkzVar.setRatio(1.91f);
                }
                List<pmi> listCu = this.sya.cu();
                if (listCu != null && !listCu.isEmpty()) {
                    com.bytedance.sdk.openadsdk.htf.zb.zb().ycx(listCu.get(0), xkzVar, this.sya);
                    com.bytedance.sdk.openadsdk.htf.zb.zb().ycx(listCu.get(0).ycx(), this.ok.lud);
                }
                if (this.sya.yyc() == null || TextUtils.isEmpty(this.sya.yyc().ycx())) {
                    textView = textView2;
                } else {
                    textView = textView2;
                    com.bytedance.sdk.openadsdk.htf.zb.zb().ycx(this.sya.yyc().ycx(), this.sya.yyc().zb(), this.sya.yyc().sya(), imageView, this.sya);
                }
                textView.setText(this.sya.spv());
                if (TextUtils.isEmpty(this.sya.bah())) {
                    textView3.setVisibility(8);
                } else {
                    textView3.setText(this.sya.bah());
                }
                dc.ycx((TextView) null, this.ok.dj, this.sya);
                ycx((View) xkzVar, true);
                xkzVar.setTag(520093762, Boolean.TRUE);
                ycx((View) this, true);
                ycx((View) textView3, true);
                return;
            }
            ycx ycxVarJw = jw();
            this.ok = ycxVarJw;
            TextView textView4 = ycxVarJw.zb;
            TextView textView5 = ycxVarJw.ul;
            ry ryVar = ycxVarJw.fby;
            com.bytedance.sdk.openadsdk.htf.zb.zb().ycx(this.sya.ci().jc(), this.ok.lud);
            View view2 = this.ok.lt;
            if (view2 != null) {
                view2.setOnClickListener(jc());
            }
            ViewGroup.LayoutParams layoutParams2 = ryVar.getLayoutParams();
            if (iPk == 15) {
                layoutParams2.width = -2;
                layoutParams2.height = -1;
                ryVar.setLayoutParams(layoutParams2);
                ryVar.setRatio(0.5625f);
            } else if (iPk == 5) {
                layoutParams2.width = -1;
                layoutParams2.height = -2;
                ryVar.setLayoutParams(layoutParams2);
                ryVar.setRatio(1.7777778f);
            } else {
                if (this.ul - (dc.zb(this.zb, 8.0f) * 2) >= ((this.fby - dc.zb(this.zb, 8.0f)) - (dc.zb(this.zb, 21.0f) * 2)) - dc.zb(this.zb, 52.0f)) {
                    layoutParams2.width = -2;
                    layoutParams2.height = -1;
                } else {
                    layoutParams2.width = -1;
                    layoutParams2.height = -2;
                }
                ryVar.setLayoutParams(layoutParams2);
                ryVar.setRatio(1.0f);
            }
            ryVar.removeAllViews();
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
            com.bytedance.sdk.openadsdk.core.syc.zb.lt videoView = getVideoView();
            if (videoView != null) {
                thx thxVar = this.ry;
                if (thxVar instanceof htf) {
                    videoView.setNeedSelfManagerVideo(!((htf) thxVar).xkz());
                    ((htf) this.ry).setBackupVideoView(videoView);
                    videoView.setVideoAdInteractionListener((htf) this.ry);
                }
                ryVar.addView(videoView, layoutParams3);
                videoView.setAdCreativeClickListener(new com.bytedance.sdk.openadsdk.core.syc.zb.lt.ycx() { // from class: com.bytedance.sdk.openadsdk.core.dj.zb.1
                    @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lt.ycx
                    public void ycx(View view3, int i2) {
                        if (zb.this.syc != null) {
                            zb.this.syc.onAdClicked();
                        }
                    }
                });
                com.bytedance.sdk.openadsdk.core.jc.jw clickCreativeListener = this.ry.getClickCreativeListener();
                if (clickCreativeListener != null) {
                    clickCreativeListener.ycx(videoView.getNativeVideoController());
                }
            }
            if (this.sya.yyc() != null && !TextUtils.isEmpty(this.sya.yyc().ycx())) {
                com.bytedance.sdk.openadsdk.htf.zb.zb().ycx(this.sya.yyc().ycx(), this.sya.yyc().zb(), this.sya.yyc().sya(), this.ok.sya, this.sya);
            }
            textView4.setText(this.sya.spv());
            dc.ycx((TextView) null, this.ok.dj, this.sya);
            if (TextUtils.isEmpty(this.sya.bah())) {
                textView5.setVisibility(8);
            } else {
                textView5.setText(this.sya.bah());
            }
            ycx((View) videoView, true);
            if (videoView != null) {
                videoView.setTag(520093762, Boolean.TRUE);
            }
            ycx((View) this, true);
            ycx((View) textView5, true);
            ycx(ryVar);
        }
    }

    private void sya() {
        dc.zb(this.zb, 50.0f);
        ycx ycxVarUl = ul();
        this.ok = ycxVarUl;
        ImageView imageView = ycxVarUl.sya;
        TextView textView = ycxVarUl.zb;
        wie wieVar = ycxVarUl.dj;
        TextView textView2 = ycxVarUl.ul;
        View view = ycxVarUl.lt;
        if (view != null) {
            view.setOnClickListener(jc());
        }
        if (this.sya.yyc() != null && !TextUtils.isEmpty(this.sya.yyc().ycx())) {
            com.bytedance.sdk.openadsdk.htf.zb.zb().ycx(this.sya.yyc().ycx(), this.sya.yyc().zb(), this.sya.yyc().sya(), imageView, this.sya);
        }
        textView.setText(this.sya.spv());
        if (TextUtils.isEmpty(this.sya.bah())) {
            textView2.setVisibility(8);
        } else {
            textView2.setText(this.sya.bah());
        }
        dc.ycx((TextView) null, wieVar, this.sya);
        ycx((View) imageView, true);
        imageView.setTag(520093762, Boolean.TRUE);
        ycx((View) this, true);
        ycx((View) textView2, true);
    }

    private ycx ul() {
        int iZb = dc.zb(this.zb, 38.0f);
        int iZb2 = (int) (((double) dc.zb(this.zb, 25.0f)) / 5.0d);
        int iZb3 = dc.zb(this.zb, 10.0f);
        int iZb4 = dc.zb(this.zb, 2.0f);
        int iZb5 = dc.zb(this.zb, 6.0f);
        int iZb6 = dc.zb(this.zb, 8.0f);
        RelativeLayout relativeLayout = new RelativeLayout(this.zb);
        addView(relativeLayout, -1, -1);
        com.bytedance.sdk.openadsdk.core.widget.pmi pmiVar = new com.bytedance.sdk.openadsdk.core.widget.pmi(this.zb);
        pmiVar.setId(520093738);
        TextView textView = new TextView(this.zb);
        textView.setId(520093730);
        wie wieVar = new wie(this.zb);
        wieVar.setId(520093735);
        View viewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(this.zb, this.sya);
        viewCreatePAGLogoViewByMaterial.setId(520093739);
        TextView textView2 = new TextView(this.zb);
        textView2.setId(520093703);
        ycx ycxVar = new ycx(pmiVar, textView, wieVar, viewCreatePAGLogoViewByMaterial, textView2);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iZb, iZb);
        layoutParams.addRule(15);
        layoutParams.addRule(9);
        layoutParams.addRule(20);
        layoutParams.setMarginStart(iZb5);
        layoutParams.setMargins(iZb5, 0, 0, 0);
        pmiVar.setLayoutParams(layoutParams);
        pmiVar.setBackgroundColor(-1);
        pmiVar.setScaleType(ImageView.ScaleType.FIT_XY);
        relativeLayout.addView(pmiVar);
        LinearLayout linearLayout = new LinearLayout(this.zb);
        linearLayout.setOrientation(1);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams2.addRule(15);
        layoutParams2.addRule(16, textView2.getId());
        layoutParams2.addRule(17, pmiVar.getId());
        layoutParams2.setMarginStart(iZb6);
        layoutParams2.setMarginEnd(iZb6);
        layoutParams2.addRule(0, textView2.getId());
        layoutParams2.addRule(1, pmiVar.getId());
        layoutParams2.setMargins(iZb6, 0, iZb6, 0);
        relativeLayout.addView(linearLayout, layoutParams2);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        textView.setTextDirection(5);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView.setGravity(80);
        textView.setMaxLines(1);
        textView.setTextColor(Color.parseColor("#FF333333"));
        textView.setTextSize(12.0f);
        textView.setLayoutParams(layoutParams3);
        linearLayout.addView(textView);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.topMargin = iZb4;
        wieVar.setLayoutParams(layoutParams4);
        linearLayout.addView(wieVar);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.addRule(20);
        layoutParams5.addRule(9);
        layoutParams5.addRule(12);
        viewCreatePAGLogoViewByMaterial.setLayoutParams(layoutParams5);
        relativeLayout.addView(viewCreatePAGLogoViewByMaterial);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(11);
        layoutParams6.addRule(15);
        layoutParams6.setMarginEnd(iZb5);
        layoutParams6.addRule(21);
        layoutParams6.rightMargin = iZb5;
        textView2.setBackground(ea.ycx(this.zb, 12));
        textView2.setEllipsize(truncateAt);
        textView2.setGravity(17);
        textView2.setMaxLines(1);
        textView2.setPadding(iZb3, iZb2, iZb3, iZb2);
        textView2.setText(wwx.ycx(this.zb, "tt_video_download_apk"));
        textView2.setTextColor(Color.parseColor("#f0f0f0"));
        textView2.setTextSize(10.0f);
        textView2.setLayoutParams(layoutParams6);
        relativeLayout.addView(textView2);
        return ycxVar;
    }

    public static uh ycx(int i2, int i3) {
        try {
            return ((double) i3) >= Math.floor((((double) i2) * 450.0d) / 600.0d) ? ycx[1] : ycx[0];
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V7CybDbl7wphaxVifAg==", "ee8jmwauTN+QWNJOnzOhK1D7PaMKuX4=", "S+8/hgauRMiETw==", TTAdConstant.LANDING_PAGE_TYPE_CODE);
            return ycx[0];
        }
    }

    private void zb() {
        uh uhVarYcx = ycx(this.ry.getExpectExpressWidth(), this.ry.getExpectExpressHeight());
        if (this.ry.getExpectExpressWidth() <= 0 || this.ry.getExpectExpressHeight() <= 0) {
            int iDj = dc.dj(this.zb);
            this.ul = iDj;
            this.fby = Float.valueOf(iDj / uhVarYcx.zb).intValue();
        } else {
            this.ul = dc.zb(this.zb, this.ry.getExpectExpressWidth());
            this.fby = dc.zb(this.zb, this.ry.getExpectExpressHeight());
        }
        int i2 = this.ul;
        if (i2 > 0 && i2 > dc.dj(this.zb)) {
            float fDj = dc.dj(this.zb) / this.ul;
            this.ul = dc.dj(this.zb);
            this.fby = Float.valueOf(this.fby * fDj).intValue();
        }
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
        tn tnVar = this.sya;
        if (tnVar != null) {
            int iPk = tnVar.pk();
            if (iPk == 1010 || iPk == 1011 || iPk == 1012) {
                dj();
            } else {
                ycx(uhVarYcx);
            }
        }
    }

    public void setAdInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.syc = pAGBannerAdWrapperListener;
    }

    public void setClosedListenerKey(String str) {
        this.xkz = str;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        wie dj;
        private ry fby;
        View lt;
        FrameLayout lud;
        ImageView sya;
        TextView ul;
        public xkz ycx;
        public TextView zb;

        public ycx(ImageView imageView, View view, TextView textView, TextView textView2, xkz xkzVar, wie wieVar, FrameLayout frameLayout) {
            this.sya = imageView;
            this.lt = view;
            this.ul = textView;
            this.zb = textView2;
            this.ycx = xkzVar;
            this.dj = wieVar;
            this.lud = frameLayout;
        }

        public ycx(ImageView imageView, TextView textView, wie wieVar, View view, TextView textView2) {
            this.sya = imageView;
            this.zb = textView;
            this.dj = wieVar;
            this.lt = view;
            this.ul = textView2;
        }

        public ycx(ImageView imageView, View view, TextView textView, TextView textView2, ry ryVar, wie wieVar, FrameLayout frameLayout) {
            this.sya = imageView;
            this.lt = view;
            this.ul = textView;
            this.zb = textView2;
            this.fby = ryVar;
            this.dj = wieVar;
            this.lud = frameLayout;
        }

        public ycx(View view, xkz xkzVar) {
            this.lt = view;
            this.ycx = xkzVar;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.ycx
    public void ycx(View view, int i2, dy dyVar) {
        thx thxVar = this.ry;
        if (thxVar != null) {
            thxVar.ycx(view, i2, dyVar);
        }
    }

    public void ycx(tn tnVar, thx thxVar, com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya syaVar) {
        setBackgroundColor(-1);
        this.sya = tnVar;
        this.ry = thxVar;
        this.lt = "banner_ad";
        thxVar.addView(this, new ViewGroup.LayoutParams(-2, -2));
        zb();
    }

    private void ycx(uh uhVar) {
        if (uhVar.ycx == 1) {
            sya();
        } else {
            lud();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.ycx
    public void ycx() {
        TTDislikeDialogAbstract tTDislikeDialogAbstract = this.lud;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.show();
            return;
        }
        com.bytedance.sdk.openadsdk.sya.sya syaVar = this.dj;
        if (syaVar != null) {
            syaVar.ycx();
        } else {
            TTDelegateActivity.ycx(this.sya, this.xkz);
        }
    }
}
