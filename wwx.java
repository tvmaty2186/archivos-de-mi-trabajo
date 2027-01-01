package com.bytedance.sdk.openadsdk.common;

import android.R;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.activity.single.IABLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.single.TTHistoryActivity;
import com.bytedance.sdk.openadsdk.core.av;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.oby;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class wwx {
    private com.bytedance.sdk.openadsdk.core.lt.lud dv;
    private final com.bytedance.sdk.component.jw.fby dy;
    private ImageView ea;
    private final Context fby;
    private View htf;
    private com.bytedance.sdk.openadsdk.core.lt.lt jc;
    private ImageView jw;
    private final RelativeLayout lt;
    thx lud;
    private ImageView ok;
    private htf oty;
    private final String pmi;
    private ImageView ry;
    private boolean syc;
    private TextView tn;
    private boolean tru;
    private boolean uh;
    private final tn ul;
    private com.bytedance.sdk.openadsdk.core.widget.ycx.lt.ycx wie;
    private TextView wwx;
    wie ycx;
    TTAdDislikeToast zb;
    final AtomicBoolean sya = new AtomicBoolean(false);
    final AtomicBoolean dj = new AtomicBoolean(false);
    private boolean thx = false;
    private String hf = "TTTitleNewStyleManager";
    private final String bhi = "is_new_style";
    private final int xkz = dc.zb(com.bytedance.sdk.openadsdk.core.pmi.ycx(), 44.0f);

    public wwx(Context context, RelativeLayout relativeLayout, tn tnVar, com.bytedance.sdk.component.jw.fby fbyVar, String str, boolean z) {
        this.fby = context;
        this.lt = relativeLayout;
        this.ul = tnVar;
        this.dy = fbyVar;
        this.pmi = str;
        this.uh = z;
        this.lud = new thx(context, this.uh);
        this.tru = str.equals("iab_private_browser") || str.equals("iab_landing_page") || str.equals("iab_history_landing_page");
        ea();
        ok();
    }

    @SuppressLint({"SetTextI18n"})
    private void ea() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.lt.getLayoutParams();
        layoutParams.height = this.xkz;
        this.lt.setLayoutParams(layoutParams);
        int iZb = dc.zb(this.fby, 8.0f);
        this.lt.setPadding(iZb, 0, iZb, 0);
        this.jw = (ImageView) this.lt.findViewById(com.bytedance.sdk.openadsdk.utils.wie.wk);
        this.ea = (ImageView) this.lt.findViewById(com.bytedance.sdk.openadsdk.utils.wie.dfk);
        this.ok = (ImageView) this.lt.findViewById(com.bytedance.sdk.openadsdk.utils.wie.vyl);
        this.ry = (ImageView) this.lt.findViewById(520093740);
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar = (com.bytedance.sdk.openadsdk.core.lt.lud) this.lt.findViewById(com.bytedance.sdk.openadsdk.utils.wie.zk);
        this.dv = ludVar;
        this.wwx = (TextView) ludVar.findViewById(com.bytedance.sdk.openadsdk.utils.wie.ycx);
        this.tn = (TextView) this.dv.findViewById(com.bytedance.sdk.openadsdk.utils.wie.zb);
        if (syc()) {
            this.wwx.setTextDirection(4);
            this.tn.setTextDirection(4);
            this.wwx.setGravity(8388629);
            this.tn.setGravity(8388629);
            this.ea.setImageResource(com.bytedance.sdk.component.utils.wwx.dj(this.fby, "tt_titlebar_forward"));
            this.ok.setImageResource(com.bytedance.sdk.component.utils.wwx.dj(this.fby, "tt_titlebar_backward"));
        }
        boolean z = this.tru;
        RelativeLayout relativeLayout = this.lt;
        if (z) {
            this.jc = (com.bytedance.sdk.openadsdk.core.lt.lt) relativeLayout.findViewById(com.bytedance.sdk.openadsdk.utils.wie.qn);
        } else {
            this.jc = (com.bytedance.sdk.openadsdk.core.lt.lt) relativeLayout.findViewById(com.bytedance.sdk.openadsdk.utils.wie.ufy);
        }
        this.ok.setVisibility(0);
        this.ea.setVisibility(0);
        this.jw.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.wwx.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (wwx.this.fby instanceof Activity) {
                    ((Activity) wwx.this.fby).finish();
                }
            }
        });
        this.ea.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.wwx.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (wwx.this.dy == null || !wwx.this.dy.jw()) {
                    return;
                }
                if (wwx.this.wie != null) {
                    wwx.this.wie.ycx();
                }
                wwx.this.dy.jc();
            }
        });
        this.ok.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.wwx.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (wwx.this.dy == null || !wwx.this.dy.ea()) {
                    return;
                }
                wwx.this.dy.ok();
            }
        });
        this.ry.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.wwx.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                wwx wwxVar = wwx.this;
                wwxVar.ycx(wwxVar.lud, view);
            }
        });
        ycx(true);
        this.ea.setClickable(false);
        this.ok.setClickable(false);
        ImageView imageView = this.ea;
        int color = Color.parseColor("#A8FFFFFF");
        PorterDuff.Mode mode = PorterDuff.Mode.ADD;
        imageView.setColorFilter(color, mode);
        this.ok.setColorFilter(Color.parseColor("#A8FFFFFF"), mode);
        this.htf = this.lt;
        boolean z2 = this.uh;
        ImageView imageView2 = this.jw;
        if (z2) {
            imageView2.setContentDescription(com.bytedance.sdk.component.utils.wwx.ycx(this.fby, "privacy_default_close"));
            this.ea.setContentDescription(com.bytedance.sdk.component.utils.wwx.ycx(this.fby, "privacy_default_return"));
        } else {
            imageView2.setContentDescription(com.bytedance.sdk.component.utils.wwx.ycx(this.fby, "landingpage_default_close"));
            this.ea.setContentDescription(com.bytedance.sdk.component.utils.wwx.ycx(this.fby, "landingpage_default_return"));
        }
    }

    private void ok() {
        View view = this.htf;
        if (view == null) {
            return;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.wwx.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (wwx.this.thx) {
                    wwx.this.zb();
                    wwx.this.thx = false;
                }
            }
        });
    }

    private void ry() {
        try {
            if (this.ycx == null) {
                wie wieVar = new wie(this.fby, this.ul);
                this.ycx = wieVar;
                wieVar.setDislikeSource("landing_page");
                this.ycx.setCallback(new wie.ycx() { // from class: com.bytedance.sdk.openadsdk.common.wwx.3
                    @Override // com.bytedance.sdk.openadsdk.common.wie.ycx
                    public void ycx(FilterWord filterWord) {
                        if (wwx.this.dj.get() || filterWord == null || filterWord.hasSecondOptions()) {
                            return;
                        }
                        wwx.this.dj.set(true);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.wie.ycx
                    public void zb(View view) {
                        wwx.this.sya.set(false);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.wie.ycx
                    public void ycx(View view) {
                        wwx.this.sya.set(true);
                    }
                });
            }
            FrameLayout frameLayout = (FrameLayout) this.lt.getRootView().findViewById(R.id.content);
            frameLayout.addView(this.ycx);
            if (this.zb == null) {
                TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(this.fby);
                this.zb = tTAdDislikeToast;
                frameLayout.addView(tTAdDislikeToast);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erSVU4A==", "b9oZnBewbOmFXeRJlR2lBVrgLJIGrg==", "UuAkgSe1esuJQdI=", 595);
            ApmHelper.reportCustomError("initDislike error", "TTTitleNewStyleManager", th);
        }
    }

    private boolean syc() {
        return this.fby.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    private void xkz() {
        this.zb.show(TTAdDislikeToast.getDislikeTip());
    }

    public void dj(final String str) {
        com.bytedance.sdk.openadsdk.dy.dj.ycx("iab_more_options", false, new com.bytedance.sdk.openadsdk.dy.zb() { // from class: com.bytedance.sdk.openadsdk.common.wwx.4
            @Override // com.bytedance.sdk.openadsdk.dy.zb
            @Nullable
            public com.bytedance.sdk.openadsdk.dy.ycx.sya ycx() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("scene", str);
                return com.bytedance.sdk.openadsdk.dy.ycx.dj.zb().ycx("iab_more_options").zb(jSONObject.toString());
            }
        });
    }

    public String fby() {
        return this.tn.getText().toString();
    }

    public void jc() {
        if (this.dj.get()) {
            xkz();
            return;
        }
        if (this.ycx == null) {
            ry();
        }
        wie wieVar = this.ycx;
        if (wieVar != null) {
            wieVar.ycx();
        }
    }

    public void sya() {
        try {
            final RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.lt.getLayoutParams();
            final com.bytedance.sdk.component.jw.fby fbyVar = this.dy;
            if (this.syc) {
                return;
            }
            int i2 = layoutParams.height;
            int i3 = this.xkz;
            if (i2 == i3) {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i3, i3 / 2);
                valueAnimatorOfInt.setDuration(300L);
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.common.wwx.12
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        View view;
                        try {
                            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                            layoutParams.height = iIntValue;
                            wwx.this.lt.setLayoutParams(layoutParams);
                            if (wwx.this.tru && (view = fbyVar) != null) {
                                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                                marginLayoutParams.topMargin = iIntValue;
                                fbyVar.setLayoutParams(marginLayoutParams);
                            }
                            wwx.this.lt.requestLayout();
                        } catch (Throwable th) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erSVU4A==", "b9oZnBewbOmFXeRJlR2lBVrgLJIGri2e", "VOAMmwqxaNOJRdlonBWhPF4=", 449);
                            String unused = wwx.this.hf;
                        }
                    }
                });
                valueAnimatorOfInt.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.openadsdk.common.wwx.2
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        wwx.this.syc = false;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                        wwx.this.syc = true;
                        wwx.this.ycx(8);
                        wwx.this.ycx(false);
                        wwx.this.thx = true;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                    }
                });
                valueAnimatorOfInt.start();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erSVU4A==", "b9oZnBewbOmFXeRJlR2lBVrgLJIGrg==", "U+cpkQayXc6URtJ/jQM=", 479);
        }
    }

    public String ul() {
        return this.wwx.getText().toString();
    }

    @SuppressLint({"SetTextI18n"})
    public void ycx(boolean z) {
        if (this.wwx == null || this.tn == null) {
            return;
        }
        String string = lt().getText().toString();
        String strReplaceAll = TextUtils.isEmpty(string) ? " " : string.replaceAll("[\n\r]+", " ");
        String string2 = jw().getText().toString();
        this.wwx.setText(strReplaceAll);
        this.tn.setText(string2);
        TextView textView = this.wwx;
        if (z) {
            textView.setVisibility(0);
            com.bytedance.sdk.openadsdk.core.lt.lud ludVar = this.dv;
            if (ludVar != null) {
                ViewGroup.LayoutParams layoutParams = ludVar.getLayoutParams();
                layoutParams.width = -2;
                this.dv.setLayoutParams(layoutParams);
            }
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.lt.getLayoutParams();
            layoutParams2.height = this.xkz;
            this.lt.setLayoutParams(layoutParams2);
            return;
        }
        textView.setVisibility(8);
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar2 = this.dv;
        if (ludVar2 != null) {
            ViewGroup.LayoutParams layoutParams3 = ludVar2.getLayoutParams();
            layoutParams3.width = -1;
            this.dv.setLayoutParams(layoutParams3);
        }
        RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) this.lt.getLayoutParams();
        layoutParams4.height = this.xkz / 2;
        this.lt.setLayoutParams(layoutParams4);
    }

    public void zb() {
        try {
            final RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.lt.getLayoutParams();
            final com.bytedance.sdk.component.jw.fby fbyVar = this.dy;
            if (this.syc) {
                return;
            }
            int i2 = layoutParams.height;
            int i3 = this.xkz;
            if (i2 == i3 / 2) {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(i3 / 2, i3);
                valueAnimatorOfInt.setDuration(300L);
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.bytedance.sdk.openadsdk.common.wwx.10
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(@NonNull ValueAnimator valueAnimator) {
                        View view;
                        try {
                            int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                            layoutParams.height = iIntValue;
                            wwx.this.lt.setLayoutParams(layoutParams);
                            if (wwx.this.tru && (view = fbyVar) != null) {
                                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                                marginLayoutParams.topMargin = iIntValue;
                                fbyVar.setLayoutParams(marginLayoutParams);
                            }
                            wwx.this.lt.requestLayout();
                        } catch (Throwable th) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erSVU4A==", "b9oZnBewbOmFXeRJlR2lBVrgLJIGri2Q", "VOAMmwqxaNOJRdlonBWhPF4=", 394);
                            String unused = wwx.this.hf;
                        }
                    }
                });
                valueAnimatorOfInt.addListener(new Animator.AnimatorListener() { // from class: com.bytedance.sdk.openadsdk.common.wwx.11
                    @Override // android.animation.Animator.AnimatorListener
                    @SuppressLint({"SetTextI18n"})
                    public void onAnimationEnd(@NonNull Animator animator) {
                        wwx.this.syc = false;
                        wwx.this.ycx(0);
                        wwx.this.ycx(true);
                        wwx.this.thx = false;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(@NonNull Animator animator) {
                        wwx.this.syc = true;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(@NonNull Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(@NonNull Animator animator) {
                    }
                });
                valueAnimatorOfInt.start();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erSVU4A==", "b9oZnBewbOmFXeRJlR2lBVrgLJIGrg==", "SOYigje1fcuFaNZP", 424);
        }
    }

    public TextView jw() {
        return this.tn;
    }

    public TextView lt() {
        return this.wwx;
    }

    public ImageView lud() {
        return this.jw;
    }

    public com.bytedance.sdk.openadsdk.core.lt.lt dj() {
        return this.jc;
    }

    public String sya(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            String host = Uri.parse(str).getHost();
            if (!TextUtils.isEmpty(host)) {
                return host.startsWith("www.") ? host.substring(4) : host;
            }
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erSVU4A==", "b9oZnBewbOmFXeRJlR2lBVrgLJIGrg==", "XOs5sQyxaM6O", EventTypeExtended.EVENT_TYPE_EXTENDED_MRAID_OPEN_VALUE);
        }
        return "";
    }

    public void zb(String str) {
        String strSya = sya(str);
        TextView textView = this.tn;
        if (!TextUtils.isEmpty(strSya)) {
            str = strSya;
        }
        textView.setText(str);
    }

    public Bundle ycx() {
        if (this.dy == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        WebView webView = this.dy.getWebView();
        if (webView == null) {
            return null;
        }
        bundle.putString("mainTitle", ul());
        bundle.putString("subTitle", fby());
        RelativeLayout relativeLayout = this.lt;
        bundle.putBoolean("titleBarVisible", relativeLayout != null && relativeLayout.getVisibility() == 0);
        bundle.putString("url", webView.getUrl());
        webView.saveState(bundle);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(final thx thxVar, View view) {
        thxVar.setOnMenuItemClickListener(new thx.ycx() { // from class: com.bytedance.sdk.openadsdk.common.wwx.9
            @Override // com.bytedance.sdk.openadsdk.common.thx.ycx
            public void dj() {
                com.bytedance.sdk.component.jw.fby fbyVar;
                if (!wwx.this.tru || (fbyVar = wwx.this.dy) == null) {
                    return;
                }
                Intent intent = new Intent("android.intent.action.VIEW");
                String url = fbyVar.getUrl();
                if (!TextUtils.isEmpty(url)) {
                    intent.setData(Uri.parse(url));
                    com.bytedance.sdk.component.utils.zb.ycx(wwx.this.fby, intent, null);
                }
                wwx.this.dj("onSelectOpenInBrowser");
                thxVar.ycx();
            }

            @Override // com.bytedance.sdk.openadsdk.common.thx.ycx
            public void lt() {
                if (wwx.this.uh || !com.bytedance.sdk.openadsdk.utils.zb.lud()) {
                    return;
                }
                IABLandingPageActivity.ycx(wwx.this.fby, wwx.this.ul, oby.ycx(wwx.this.ul));
                wwx.this.dj("onSelectPrivacy");
                thxVar.ycx();
            }

            @Override // com.bytedance.sdk.openadsdk.common.thx.ycx
            public void lud() {
                boolean z = wwx.this.uh;
                wwx wwxVar = wwx.this;
                if (!z) {
                    wwxVar.jc();
                } else if (wwxVar.tru) {
                    if (wwx.this.oty == null) {
                        wwx.this.oty = new htf(wwx.this.fby);
                        wwx.this.oty.ycx(wwx.this.ul);
                        wwx.this.oty.setCanceledOnTouchOutside(false);
                    }
                    wwx.this.oty.show();
                }
                wwx.this.dj("onSelectReport");
                thxVar.ycx();
            }

            @Override // com.bytedance.sdk.openadsdk.common.thx.ycx
            public void sya() {
                ClipboardManager clipboardManager;
                if (wwx.this.tru) {
                    String url = wwx.this.dy.getUrl();
                    if (!TextUtils.isEmpty(url) && (clipboardManager = (ClipboardManager) wwx.this.fby.getSystemService("clipboard")) != null) {
                        clipboardManager.setPrimaryClip(ClipData.newPlainText("URL", url));
                    }
                    wwx.this.dj("onSelectCopyLink");
                    thxVar.ycx();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.common.thx.ycx
            public void ycx() {
                if (wwx.this.tru) {
                    if (wwx.this.ul != null) {
                        com.bytedance.sdk.openadsdk.xkz.ycx.ycx.sya.ycx().ycx(wwx.this.ul);
                    }
                    if (wwx.this.fby instanceof Activity) {
                        Intent intent = new Intent(wwx.this.fby, (Class<?>) TTHistoryActivity.class);
                        intent.putExtra("meta_index", av.ycx().ycx(wwx.this.ul));
                        intent.putExtra("is_new_style", wwx.this.tru);
                        com.bytedance.sdk.component.utils.zb.ycx(wwx.this.fby, intent, null);
                    }
                    wwx.this.dj("onSelectHistory");
                    thxVar.ycx();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.common.thx.ycx
            public void zb() {
                com.bytedance.sdk.component.jw.fby fbyVar;
                if (!wwx.this.tru || (fbyVar = wwx.this.dy) == null || fbyVar.getUrl() == null) {
                    return;
                }
                if (wwx.this.jc != null) {
                    wwx.this.jc.setVisibility(0);
                    wwx.this.jc.setProgress(0);
                }
                fbyVar.fby();
                String url = fbyVar.getUrl();
                if (!TextUtils.isEmpty(url)) {
                    fbyVar.a_(url);
                }
                wwx.this.dj("onSelectRetry");
                thxVar.ycx();
            }
        });
        thxVar.ycx(view);
    }

    public void ycx(String str) {
        this.wwx.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(int i2) {
        ImageView imageView = this.jw;
        if (imageView != null) {
            imageView.setVisibility(i2);
        }
        ImageView imageView2 = this.ea;
        if (imageView2 != null) {
            imageView2.setVisibility(i2);
        }
        ImageView imageView3 = this.ok;
        if (imageView3 != null) {
            imageView3.setVisibility(i2);
        }
        ImageView imageView4 = this.ry;
        if (imageView4 != null) {
            imageView4.setVisibility(i2);
        }
    }

    public void ycx(WebView webView, com.bytedance.sdk.openadsdk.core.widget.ycx.lt.ycx ycxVar) {
        this.wie = ycxVar;
        try {
            if (this.ea != null) {
                boolean zCanGoBack = webView.canGoBack();
                ImageView imageView = this.ea;
                if (zCanGoBack) {
                    imageView.setClickable(true);
                    this.ea.clearColorFilter();
                } else {
                    imageView.setClickable(false);
                    this.ea.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);
                }
            }
            if (this.ok != null) {
                boolean zCanGoForward = webView.canGoForward();
                ImageView imageView2 = this.ok;
                if (zCanGoForward) {
                    imageView2.setClickable(true);
                    this.ok.clearColorFilter();
                } else {
                    imageView2.setClickable(false);
                    this.ok.setColorFilter(Color.parseColor("#A8FFFFFF"), PorterDuff.Mode.ADD);
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erSVU4A==", "b9oZnBewbOmFXeRJlR2lBVrgLJIGrg==", "WOYolgibZuWBSdx8ghWGJ0n5LIcH", 536);
        }
    }
}
