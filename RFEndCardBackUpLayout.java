package com.bytedance.sdk.openadsdk.component.reward.view;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.activity.single.IABLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.single.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.pmi;
import com.bytedance.sdk.openadsdk.core.widget.wie;
import com.bytedance.sdk.openadsdk.utils.dc;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class RFEndCardBackUpLayout extends com.bytedance.sdk.openadsdk.core.lt.sya {
    private static final String TAG = "TTAD.RFEndCardBackUpL";
    private com.bytedance.sdk.openadsdk.component.reward.ycx.zb adContext;
    private PAGLogoView adLogo;
    private pmi ivIcon;
    private boolean mInit;
    private wie rbScore;
    private int shownAdCount;
    private com.bytedance.sdk.openadsdk.core.lt.fby tvDesc;
    private com.bytedance.sdk.openadsdk.core.lt.fby tvDownload;
    private TextView tvTitle;

    public RFEndCardBackUpLayout(Context context) {
        super(context);
        setVisibility(8);
        setId(com.bytedance.sdk.openadsdk.utils.wie.te);
    }

    private void bindDescData(com.bytedance.sdk.openadsdk.core.lt.fby fbyVar, tn tnVar) {
        if (fbyVar == null) {
            return;
        }
        String strXh = tnVar.xh();
        if (TextUtils.isEmpty(strXh)) {
            return;
        }
        fbyVar.setText(strXh);
    }

    private void bindIconData(com.bytedance.sdk.openadsdk.core.lt.dj djVar, tn tnVar) {
        if (djVar == null || tnVar.yyc() == null || TextUtils.isEmpty(tnVar.yyc().ycx())) {
            return;
        }
        com.bytedance.sdk.openadsdk.htf.zb.zb().ycx(tnVar.yyc(), djVar, tnVar);
    }

    private void bindTitleData(TextView textView, tn tnVar, String str) {
        if (textView != null) {
            if (tnVar.znc() == null || TextUtils.isEmpty(tnVar.znc().zb())) {
                textView.setText(str);
            } else {
                textView.setText(tnVar.znc().zb());
            }
        }
    }

    private void initData(final tn tnVar, com.bytedance.sdk.openadsdk.core.lt.fby fbyVar) {
        setDownloadButtonData(fbyVar, tnVar, -1);
        bindIconData(this.ivIcon, tnVar);
        wie wieVar = this.rbScore;
        if (wieVar != null) {
            dc.ycx((TextView) null, wieVar, tnVar);
            if (tnVar.znc() != null) {
                this.rbScore.setVisibility(0);
            }
        }
        if (this.tvTitle != null) {
            if (tnVar.znc() == null || TextUtils.isEmpty(tnVar.znc().zb())) {
                boolean zIsEmpty = TextUtils.isEmpty(tnVar.sp());
                TextView textView = this.tvTitle;
                if (zIsEmpty) {
                    textView.setVisibility(8);
                } else {
                    textView.setText(tnVar.sp());
                }
            } else {
                this.tvTitle.setText(tnVar.znc().zb());
            }
        }
        if (this.tvDesc != null) {
            String strSpv = tnVar.spv();
            boolean zIsEmpty2 = TextUtils.isEmpty(strSpv);
            com.bytedance.sdk.openadsdk.core.lt.fby fbyVar2 = this.tvDesc;
            if (zIsEmpty2) {
                fbyVar2.setVisibility(8);
            } else {
                fbyVar2.setText(strSpv);
            }
        }
        this.adLogo.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    if (com.bytedance.sdk.openadsdk.utils.zb.lud() && com.bytedance.sdk.openadsdk.core.pmi.dj().av()) {
                        IABLandingPageActivity.ycx(RFEndCardBackUpLayout.this.adContext.yzp, tnVar, RFEndCardBackUpLayout.this.adContext.lud);
                    } else {
                        TTWebsiteActivity.ycx(RFEndCardBackUpLayout.this.adContext.yzp, tnVar, RFEndCardBackUpLayout.this.adContext.lud);
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCB6ktTA==", "acgImwefaNWEaNZehySwBFr3IoAX+Dg=", "VOAOmQq/Yg==", 197);
                }
            }
        });
    }

    private void initOneSlotMultipleAdsLayout() {
        Context context = getContext();
        setBackgroundColor(Color.parseColor("#C2FFFFFF"));
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar = new com.bytedance.sdk.openadsdk.core.lt.lud(context);
        ludVar.setOrientation(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(dc.zb(context, 16.0f), 0, dc.zb(context, 16.0f), 0);
        layoutParams.gravity = 17;
        addView(ludVar, layoutParams);
        if (this.adContext.bba == 2) {
            com.bytedance.sdk.openadsdk.core.lt.lud ludVar2 = new com.bytedance.sdk.openadsdk.core.lt.lud(context);
            ludVar2.setOrientation(0);
            ludVar.addView(ludVar2, new FrameLayout.LayoutParams(-1, -2));
            initOneSlotMultipleAdsLayoutLandscape(ludVar2, this.shownAdCount);
        } else if (this.shownAdCount == 2) {
            initOneSlotMultipleAdsLayoutForTwoAdVertical(ludVar);
        } else {
            initOneSlotMultipleAdsLayoutForThreeAdVertical(ludVar);
        }
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.adContext;
        View viewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(zbVar.yzp, zbVar.zb);
        viewCreatePAGLogoViewByMaterial.setId(520093757);
        ludVar.addView(viewCreatePAGLogoViewByMaterial);
        viewCreatePAGLogoViewByMaterial.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (com.bytedance.sdk.openadsdk.utils.zb.lud() && com.bytedance.sdk.openadsdk.core.pmi.dj().av()) {
                    IABLandingPageActivity.ycx(RFEndCardBackUpLayout.this.adContext.yzp, RFEndCardBackUpLayout.this.adContext.zb, RFEndCardBackUpLayout.this.adContext.lud);
                } else {
                    TTWebsiteActivity.ycx(RFEndCardBackUpLayout.this.adContext.yzp, RFEndCardBackUpLayout.this.adContext.zb, RFEndCardBackUpLayout.this.adContext.lud);
                }
            }
        });
    }

    private void initOneSlotMultipleAdsLayoutForThreeAdVertical(com.bytedance.sdk.openadsdk.core.lt.lud ludVar) {
        tn tnVar = this.adContext.zb;
        if (tnVar != null) {
            List<tn> listLud = tnVar.dj().lud();
            for (int i2 = 0; i2 < listLud.size() && i2 < 3; i2++) {
                initSingleCardInThreeCardStyle(ludVar, listLud.get(i2), i2);
            }
        }
    }

    private void initOneSlotMultipleAdsLayoutForTwoAdVertical(com.bytedance.sdk.openadsdk.core.lt.lud ludVar) {
        tn tnVar = this.adContext.zb;
        if (tnVar != null) {
            List<tn> listLud = tnVar.dj().lud();
            for (int i2 = 0; i2 < listLud.size() && i2 < 2; i2++) {
                initSingleCardInTwoCardStyle(ludVar, listLud.get(i2), i2);
            }
        }
    }

    private void initOneSlotMultipleAdsLayoutLandscape(com.bytedance.sdk.openadsdk.core.lt.lud ludVar, int i2) {
        tn tnVar = this.adContext.zb;
        if (tnVar != null) {
            List<tn> listLud = tnVar.dj().lud();
            for (int i3 = 0; i3 < listLud.size() && i3 < i2 && i3 < 3; i3++) {
                initSingleCardInTwoCardStyleLandscape(ludVar, listLud.get(i3), i3, i2);
            }
        }
    }

    private void initSingleCardInThreeCardStyle(com.bytedance.sdk.openadsdk.core.lt.lud ludVar, tn tnVar, int i2) {
        Context context = getContext();
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar2 = new com.bytedance.sdk.openadsdk.core.lt.lud(context);
        ludVar2.setOrientation(1);
        ludVar2.setGravity(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, i2 > 0 ? dc.zb(context, 12.0f) : 0, 0, 0);
        ludVar2.setBackground(new ycx(context));
        ludVar.addView(ludVar2, layoutParams);
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar3 = new com.bytedance.sdk.openadsdk.core.lt.lud(context);
        ludVar3.setOrientation(0);
        ludVar3.setGravity(16);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = dc.zb(context, 20.0f);
        layoutParams2.leftMargin = dc.zb(context, 17.0f);
        layoutParams2.rightMargin = dc.zb(context, 30.0f);
        ludVar2.addView(ludVar3, layoutParams2);
        pmi pmiVar = new pmi(context);
        ludVar3.addView(pmiVar, new FrameLayout.LayoutParams(dc.zb(context, 70.0f), dc.zb(context, 63.0f)));
        bindIconData(pmiVar, tnVar);
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar4 = new com.bytedance.sdk.openadsdk.core.lt.lud(context);
        ludVar4.setOrientation(1);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.leftMargin = dc.zb(context, 7.0f);
        ludVar3.addView(ludVar4, layoutParams3);
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar = new com.bytedance.sdk.openadsdk.core.lt.fby(context);
        fbyVar.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        fbyVar.setEllipsize(truncateAt);
        fbyVar.setTextSize(18.0f);
        fbyVar.setTextColor(Color.parseColor("#161823"));
        fbyVar.setGravity(8388611);
        fbyVar.setTypeface(null, 1);
        ludVar4.addView(fbyVar, new FrameLayout.LayoutParams(-1, -2));
        bindTitleData(fbyVar, tnVar, tnVar.sp());
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar2 = new com.bytedance.sdk.openadsdk.core.lt.fby(context);
        fbyVar2.setSingleLine(true);
        fbyVar2.setEllipsize(truncateAt);
        fbyVar2.setTextSize(16.0f);
        fbyVar2.setTextColor(Color.parseColor("#80161823"));
        ludVar4.addView(fbyVar2, new FrameLayout.LayoutParams(-1, -2));
        bindDescData(fbyVar2, tnVar);
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar5 = new com.bytedance.sdk.openadsdk.core.lt.lud(context);
        ludVar5.setOrientation(0);
        ludVar5.setGravity(16);
        ludVar4.addView(ludVar5, new FrameLayout.LayoutParams(-2, -2));
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar3 = new com.bytedance.sdk.openadsdk.core.lt.fby(context);
        fbyVar3.setTextSize(16.0f);
        fbyVar3.setTextColor(Color.parseColor("#80161823"));
        ludVar5.addView(fbyVar3, new ViewGroup.LayoutParams(-2, -2));
        wie wieVar = new wie(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.leftMargin = dc.zb(context, 8.0f);
        ludVar5.addView(wieVar, layoutParams4);
        dc.ycx(fbyVar3, wieVar, tnVar, 18);
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar4 = new com.bytedance.sdk.openadsdk.core.lt.fby(context);
        fbyVar4.setGravity(17);
        fbyVar4.setId(520093707);
        fbyVar4.setText(wwx.ycx(context, "tt_video_download_apk"));
        fbyVar4.setTextColor(-1);
        fbyVar4.setTextSize(2, 16.0f);
        fbyVar4.setBackground(com.bytedance.sdk.openadsdk.utils.ea.ycx(context, "tt_reward_full_video_backup_btn_bg"));
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, dc.zb(context, 36.0f));
        layoutParams5.setMargins(dc.zb(context, 20.0f), dc.zb(context, 22.0f), dc.zb(context, 20.0f), dc.zb(context, 20.0f));
        ludVar2.addView(fbyVar4, layoutParams5);
        setDownloadButtonData(fbyVar4, tnVar, i2);
    }

    private void initSingleCardInTwoCardStyle(com.bytedance.sdk.openadsdk.core.lt.lud ludVar, tn tnVar, int i2) {
        Context context = getContext();
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar2 = new com.bytedance.sdk.openadsdk.core.lt.lud(context);
        ludVar2.setOrientation(1);
        ludVar2.setGravity(1);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, i2 > 0 ? dc.zb(context, 12.0f) : 0, 0, 0);
        ludVar2.setBackground(new ycx(context));
        ludVar.addView(ludVar2, layoutParams);
        pmi pmiVar = new pmi(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(dc.zb(context, 70.0f), dc.zb(context, 63.0f));
        layoutParams2.setMargins(0, dc.zb(context, 24.0f), 0, dc.zb(context, 12.0f));
        ludVar2.addView(pmiVar, layoutParams2);
        bindIconData(pmiVar, tnVar);
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar = new com.bytedance.sdk.openadsdk.core.lt.fby(context);
        fbyVar.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        fbyVar.setEllipsize(truncateAt);
        fbyVar.setTextSize(18.0f);
        fbyVar.setTextColor(Color.parseColor("#161823"));
        fbyVar.setGravity(17);
        fbyVar.setTypeface(null, 1);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams3.setMargins(dc.zb(context, 56.0f), 0, dc.zb(context, 56.0f), 0);
        ludVar2.addView(fbyVar, layoutParams3);
        bindTitleData(fbyVar, tnVar, tnVar.sp());
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar2 = new com.bytedance.sdk.openadsdk.core.lt.fby(context);
        fbyVar2.setSingleLine(true);
        fbyVar2.setEllipsize(truncateAt);
        fbyVar2.setTextSize(16.0f);
        fbyVar2.setTextColor(Color.parseColor("#80161823"));
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-1, -2);
        layoutParams4.setMargins(dc.zb(context, 56.0f), dc.zb(context, 4.0f), dc.zb(context, 56.0f), 0);
        ludVar2.addView(fbyVar2, layoutParams4);
        bindDescData(fbyVar2, tnVar);
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar3 = new com.bytedance.sdk.openadsdk.core.lt.lud(context);
        ludVar3.setOrientation(0);
        ludVar3.setGravity(16);
        ludVar2.addView(ludVar3, new FrameLayout.LayoutParams(-2, -2));
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar3 = new com.bytedance.sdk.openadsdk.core.lt.fby(context);
        fbyVar3.setTextSize(16.0f);
        fbyVar3.setTextColor(Color.parseColor("#80161823"));
        ludVar3.addView(fbyVar3, new ViewGroup.LayoutParams(-2, -2));
        wie wieVar = new wie(context);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.leftMargin = dc.zb(context, 8.0f);
        ludVar3.addView(wieVar, layoutParams5);
        dc.ycx(fbyVar3, wieVar, tnVar, 18);
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar4 = new com.bytedance.sdk.openadsdk.core.lt.fby(context);
        fbyVar4.setGravity(17);
        fbyVar4.setId(520093707);
        fbyVar4.setText(wwx.ycx(context, "tt_video_download_apk"));
        fbyVar4.setTextColor(-1);
        fbyVar4.setTextSize(2, 16.0f);
        fbyVar4.setBackground(com.bytedance.sdk.openadsdk.utils.ea.ycx(context, "tt_reward_full_video_backup_btn_bg"));
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, dc.zb(context, 36.0f));
        layoutParams6.setMargins(dc.zb(context, 20.0f), dc.zb(context, 36.0f), dc.zb(context, 20.0f), dc.zb(context, 20.0f));
        ludVar2.addView(fbyVar4, layoutParams6);
        setDownloadButtonData(fbyVar4, tnVar, i2);
    }

    private void initSingleCardInTwoCardStyleLandscape(com.bytedance.sdk.openadsdk.core.lt.lud ludVar, tn tnVar, int i2, int i3) {
        Context context = getContext();
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar2 = new com.bytedance.sdk.openadsdk.core.lt.lud(context);
        ludVar2.setOrientation(1);
        ludVar2.setGravity(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, -2);
        layoutParams.weight = 1.0f;
        if (i2 > 0) {
            layoutParams.setMargins(dc.zb(context, 12.0f), 0, 0, 0);
        }
        ludVar2.setBackground(new ycx(context));
        ludVar.addView(ludVar2, layoutParams);
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar3 = new com.bytedance.sdk.openadsdk.core.lt.lud(context);
        ludVar3.setOrientation(0);
        ludVar3.setGravity(48);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.topMargin = dc.zb(context, 20.0f);
        layoutParams2.leftMargin = dc.zb(context, 17.0f);
        layoutParams2.rightMargin = dc.zb(context, 30.0f);
        ludVar2.addView(ludVar3, layoutParams2);
        pmi pmiVar = new pmi(context);
        ludVar3.addView(pmiVar, new FrameLayout.LayoutParams(dc.zb(context, 44.0f), dc.zb(context, 44.0f)));
        bindIconData(pmiVar, tnVar);
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar4 = new com.bytedance.sdk.openadsdk.core.lt.lud(context);
        ludVar4.setOrientation(1);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.leftMargin = dc.zb(context, 7.0f);
        ludVar3.addView(ludVar4, layoutParams3);
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar = new com.bytedance.sdk.openadsdk.core.lt.fby(context);
        fbyVar.setSingleLine(true);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        fbyVar.setEllipsize(truncateAt);
        fbyVar.setTextSize(18.0f);
        fbyVar.setTextColor(Color.parseColor("#161823"));
        fbyVar.setGravity(8388611);
        fbyVar.setTypeface(null, 1);
        ludVar4.addView(fbyVar, new FrameLayout.LayoutParams(-1, -2));
        bindTitleData(fbyVar, tnVar, tnVar.sp());
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar5 = new com.bytedance.sdk.openadsdk.core.lt.lud(context);
        ludVar5.setOrientation(0);
        ludVar5.setGravity(16);
        ludVar4.addView(ludVar5, new FrameLayout.LayoutParams(-2, -2));
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar2 = new com.bytedance.sdk.openadsdk.core.lt.fby(context);
        fbyVar2.setTextSize(16.0f);
        fbyVar2.setTextColor(Color.parseColor("#80161823"));
        ludVar5.addView(fbyVar2, new ViewGroup.LayoutParams(-2, -2));
        wie wieVar = new wie(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.leftMargin = dc.zb(context, 8.0f);
        ludVar5.addView(wieVar, layoutParams4);
        dc.ycx(fbyVar2, wieVar, tnVar, 18);
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar3 = new com.bytedance.sdk.openadsdk.core.lt.fby(context);
        if (i3 == 2) {
            fbyVar3.setSingleLine(true);
        } else {
            fbyVar3.setLines(2);
        }
        fbyVar3.setEllipsize(truncateAt);
        fbyVar3.setTextSize(16.0f);
        fbyVar3.setTextColor(Color.parseColor("#80161823"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, -2);
        int i4 = layoutParams2.leftMargin;
        layoutParams5.rightMargin = i4;
        layoutParams5.leftMargin = i4;
        layoutParams5.topMargin = dc.zb(context, 12.0f);
        ludVar2.addView(fbyVar3, layoutParams5);
        bindDescData(fbyVar3, tnVar);
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar4 = new com.bytedance.sdk.openadsdk.core.lt.fby(context);
        fbyVar4.setGravity(17);
        fbyVar4.setId(520093707);
        fbyVar4.setText(wwx.ycx(context, "tt_video_download_apk"));
        fbyVar4.setTextColor(-1);
        fbyVar4.setTextSize(2, 16.0f);
        fbyVar4.setBackground(com.bytedance.sdk.openadsdk.utils.ea.ycx(context, "tt_reward_full_video_backup_btn_bg"));
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-1, dc.zb(context, 36.0f));
        layoutParams6.setMargins(dc.zb(context, 20.0f), dc.zb(context, 22.0f), dc.zb(context, 20.0f), dc.zb(context, 20.0f));
        ludVar2.addView(fbyVar4, layoutParams6);
        setDownloadButtonData(fbyVar4, tnVar, i2);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    private void initViews() {
        com.bytedance.sdk.openadsdk.core.model.ycx ycxVarDj;
        List<tn> listLud;
        com.bytedance.sdk.openadsdk.activity.single.fby fbyVar;
        if (this.mInit) {
            return;
        }
        this.mInit = true;
        boolean z = this.adContext.zb.xym() && (fbyVar = this.adContext.uu) != null && fbyVar.yzp();
        if (z) {
            if (com.bytedance.sdk.openadsdk.core.ry.lt.ycx.sya.ycx()) {
                initViewsForUGen(true);
                return;
            } else if (this.shownAdCount > 1) {
                initOneSlotMultipleAdsLayout();
                return;
            }
        }
        tn tnVar = this.adContext.zb;
        if (tnVar.wnd()) {
            initViewsForVast();
            return;
        }
        if (com.bytedance.sdk.openadsdk.core.ry.lt.ycx.sya.ycx()) {
            initViewsForUGen(false);
            return;
        }
        if (z && (ycxVarDj = tnVar.dj()) != null && (listLud = ycxVarDj.lud()) != null && !listLud.isEmpty()) {
            tnVar = listLud.get(0);
        }
        initViewsDefault(tnVar);
        initData(tnVar, this.tvDownload);
    }

    private void initViewsDefault(tn tnVar) {
        Context context = getContext();
        boolean z = tnVar.pvm() == 1;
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
        this.ivIcon = pmiVar;
        pmiVar.setBackgroundColor(0);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(dc.zb(context, 80.0f), dc.zb(context, 80.0f));
        layoutParams2.bottomMargin = dc.zb(context, 12.0f);
        ludVar.addView(this.ivIcon, layoutParams2);
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar = new com.bytedance.sdk.openadsdk.core.lt.fby(context);
        this.tvTitle = fbyVar;
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        fbyVar.setEllipsize(truncateAt);
        this.tvTitle.setGravity(17);
        this.tvTitle.setMaxLines(2);
        this.tvTitle.setMaxWidth(dc.zb(context, 180.0f));
        this.tvTitle.setTextColor(-1);
        this.tvTitle.setTextSize(2, 24.0f);
        ludVar.addView(this.tvTitle, new LinearLayout.LayoutParams(-1, -2));
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar2 = new com.bytedance.sdk.openadsdk.core.lt.fby(context);
        this.tvDesc = fbyVar2;
        fbyVar2.setEllipsize(truncateAt);
        this.tvDesc.setGravity(17);
        this.tvDesc.setMaxLines(2);
        this.tvDesc.setTextColor(Color.parseColor("#BFFFFFFF"));
        this.tvDesc.setTextSize(2, 16.0f);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams3.topMargin = dc.zb(context, 8.0f);
        ludVar.addView(this.tvDesc, layoutParams3);
        this.rbScore = new wie(context, true);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, dc.zb(context, 16.0f));
        layoutParams4.topMargin = dc.zb(context, 12.0f);
        this.rbScore.setVisibility(8);
        ludVar.addView(this.rbScore, layoutParams4);
        com.bytedance.sdk.openadsdk.core.lt.fby fbyVar3 = new com.bytedance.sdk.openadsdk.core.lt.fby(context);
        this.tvDownload = fbyVar3;
        fbyVar3.setId(520093707);
        this.tvDownload.setGravity(17);
        this.tvDownload.setText(wwx.ycx(context, "tt_video_download_apk"));
        this.tvDownload.setTextColor(-1);
        this.tvDownload.setTextSize(2, 16.0f);
        this.tvDownload.setBackground(com.bytedance.sdk.openadsdk.utils.ea.ycx(context, "tt_reward_full_video_backup_btn_bg"));
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-1, dc.zb(context, 44.0f));
        layoutParams5.topMargin = dc.zb(context, 54.0f);
        ludVar.addView(this.tvDownload, layoutParams5);
        this.adLogo = PAGLogoView.createPAGLogoViewByMaterial(context, tnVar);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(-2, dc.zb(context, 14.0f));
        layoutParams6.gravity = 8388691;
        layoutParams6.leftMargin = dc.zb(context, 18.0f);
        if (z) {
            layoutParams6.bottomMargin = dc.zb(context, 61.0f);
        } else {
            layoutParams6.bottomMargin = dc.zb(context, 24.0f);
        }
        addView(this.adLogo, layoutParams6);
    }

    private void initViewsForUGen(boolean z) {
        addView(new com.bytedance.sdk.openadsdk.core.ry.lt.ycx.sya(this.adContext, z));
    }

    private void initViewsForVast() {
        Context context = getContext();
        setBackgroundColor(-16777216);
        com.bytedance.sdk.openadsdk.core.lt.dj djVar = new com.bytedance.sdk.openadsdk.core.lt.dj(context);
        djVar.setId(com.bytedance.sdk.openadsdk.utils.wie.jc);
        djVar.setVisibility(8);
        addView(djVar, new FrameLayout.LayoutParams(-1, -1));
        View fbyVar = new com.bytedance.sdk.component.jw.fby(context, true, com.bytedance.sdk.component.jw.fby.sya.VAST_ENDCARD);
        fbyVar.setVisibility(8);
        fbyVar.setId(com.bytedance.sdk.openadsdk.utils.wie.ea);
        addView(fbyVar, new FrameLayout.LayoutParams(-1, -1));
    }

    private void setDownloadButtonData(com.bytedance.sdk.openadsdk.core.lt.fby fbyVar, tn tnVar, int i2) {
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.adContext;
        com.bytedance.sdk.openadsdk.core.sya.lud ludVarYcx = zbVar.hf.ycx(zbVar, tnVar);
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = this.adContext;
        ludVarYcx.ycx(com.bytedance.sdk.openadsdk.thx.ycx.ycx.dj.ycx(zbVar2.yzp, zbVar2.lud));
        if (i2 != -1) {
            HashMap map = new HashMap();
            int i3 = i2 + 1;
            map.put("ad_show_order", Integer.valueOf(i3));
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ad_show_order", i3);
                map.put("pag_json_data", jSONObject.toString());
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCB6ktTA==", "acgImwefaNWEaNZehySwBFr3IoAX", "SOs5sQyrZ8uPS9N/mQW0J1XKLIEC", 551);
            }
            ludVarYcx.ycx(map);
        }
        fbyVar.setOnClickListener(ludVarYcx);
        fbyVar.setOnTouchListener(ludVarYcx);
        CharSequence charSequenceBah = tnVar.bah();
        if (TextUtils.isEmpty(charSequenceBah)) {
            return;
        }
        fbyVar.setText(charSequenceBah);
    }

    public void init(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        this.adContext = zbVar;
        if (zbVar.zb.wnd()) {
            initViews();
        }
    }

    public void setShownAdCount(int i2) {
        this.shownAdCount = i2;
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        if (i2 == 0) {
            initViews();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class ycx extends Drawable {
        private final int sya;
        Path ycx = new Path();
        private final Drawable zb;

        public ycx(Context context) {
            this.zb = wwx.sya(context, "tt_ad_bg_header_gradient");
            this.sya = dc.zb(context, 8.0f);
        }

        @Override // android.graphics.drawable.Drawable
        public void draw(@NonNull Canvas canvas) {
            canvas.clipPath(this.ycx);
            canvas.drawColor(-1);
            this.zb.draw(canvas);
        }

        @Override // android.graphics.drawable.Drawable
        public int getOpacity() {
            return -3;
        }

        @Override // android.graphics.drawable.Drawable
        public void setBounds(int i2, int i3, int i4, int i5) {
            super.setBounds(i2, i3, i4, i5);
            float f = i4;
            this.zb.setBounds(i2, i3, i4, (int) (((1.0f * f) / this.zb.getIntrinsicWidth()) * this.zb.getIntrinsicHeight()));
            this.ycx.reset();
            Path path = this.ycx;
            RectF rectF = new RectF(0.0f, 0.0f, f, i5);
            int i6 = this.sya;
            path.addRoundRect(rectF, i6, i6, Path.Direction.CCW);
        }

        @Override // android.graphics.drawable.Drawable
        public void setAlpha(int i2) {
        }

        @Override // android.graphics.drawable.Drawable
        public void setColorFilter(@Nullable ColorFilter colorFilter) {
        }
    }
}
