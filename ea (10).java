package com.bytedance.sdk.openadsdk.component.reward.view;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.adexpress.zb.xkz;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.activity.single.IABLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.single.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.component.reward.ycx.dy;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.htf;
import com.bytedance.sdk.openadsdk.core.model.syc;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.wie;
import com.mbridge.msdk.out.MBSupportMuteAdType;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ea {
    final tn dj;

    @Nullable
    private com.bytedance.sdk.openadsdk.core.widget.ok dv;
    public htf dy;
    ImageView ea;
    View fby;
    private final String htf;
    PAGLogoView jc;
    View jw;
    ImageView lt;
    ImageView lud;
    RelativeLayout ok;
    dy ry;
    protected final com.bytedance.sdk.openadsdk.component.reward.ycx.zb sya;
    private int thx;
    private dj tn;
    private final boolean uh;
    FrameLayout ul;
    com.bytedance.sdk.openadsdk.core.lt.lt wie;
    private boolean wwx;
    final Activity zb;
    int ycx = 3;
    protected int xkz = 0;
    protected final AtomicBoolean syc = new AtomicBoolean(false);
    Runnable pmi = new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.ea.2
        @Override // java.lang.Runnable
        public void run() {
            ImageView imageView;
            try {
                tn tnVar = ea.this.dj;
                if ((tnVar == null || !tnVar.uhs()) && (imageView = ea.this.lud) != null) {
                    int[] iArr = new int[2];
                    imageView.getLocationOnScreen(iArr);
                    ea.this.sya.xz.ycx(iArr[0]);
                }
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCB6ktTA==", "aes6lBG4T9KMRuFUiBSvBFr3IoAX+Ds=", "Sfsj", 458);
            }
        }
    };

    public ea(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        this.sya = zbVar;
        this.zb = zbVar.yzp;
        this.dj = zbVar.zb;
        this.htf = zbVar.lud;
        this.uh = zbVar.dj;
    }

    private void htf() {
        RelativeLayout relativeLayout;
        dj djVar = (dj) this.sya.ifb.findViewById(wie.xkz);
        this.tn = djVar;
        djVar.ycx(this.sya);
        com.bytedance.sdk.openadsdk.core.widget.ok okVar = (com.bytedance.sdk.openadsdk.core.widget.ok) this.sya.ifb.findViewById(wie.nc);
        this.dv = okVar;
        if (okVar != null) {
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.sya;
            okVar.ycx(zbVar.zb, zbVar.lud, null);
        }
        this.jc = (PAGLogoView) this.sya.ifb.findViewById(520093757);
        this.ea = (ImageView) this.sya.ifb.findViewById(wie.gxx);
        this.lud = (ImageView) this.sya.ifb.findViewById(520093708);
        this.lt = (ImageView) this.sya.ifb.findViewById(wie.ixr);
        this.ul = (FrameLayout) this.sya.ifb.findViewById(wie.ry);
        this.fby = this.sya.ifb.findViewById(wie.pmi);
        this.jw = this.sya.ifb.findViewById(wie.vbt);
        this.ok = (RelativeLayout) this.sya.ifb.findViewById(wie.qu);
        dy dyVar = this.ry;
        if (dyVar == null || dyVar.lt() == null || (relativeLayout = this.ok) == null) {
            return;
        }
        relativeLayout.addView(this.ry.lt(), new LinearLayout.LayoutParams(-1, -1));
        this.ry.sya();
    }

    public void dj() {
        if (this.sya.zb.sim() && av.sya(this.sya.zb)) {
            return;
        }
        dc.ycx((View) this.ul, 8);
        dc.ycx((View) this.dv, 8);
        dc.ycx(this.fby, 8);
        dc.ycx(this.jw, 8);
        sya(8);
        dc.ycx((View) this.lud, 8);
        dc.ycx((View) this.lt, 8);
        dc.ycx((View) this.jc, 8);
        dc.ycx((View) this.ok, 8);
        dc.ycx((View) this.ea, 8);
    }

    public void dy() {
        htf htfVar = this.dy;
        if (htfVar != null) {
            htfVar.ul();
        }
    }

    public View ea() {
        return this.lt;
    }

    public void fby() {
        dj djVar = this.tn;
        if (djVar == null) {
            return;
        }
        djVar.ycx();
    }

    public View jc() {
        return this.lud;
    }

    public boolean jw() {
        ImageView imageView = this.lud;
        return imageView != null && imageView.getVisibility() == 0;
    }

    public void lt(int i2) {
        int i3 = this.ycx;
        if (i3 == -1 || i2 != i3 || this.syc.get()) {
            return;
        }
        sya(0);
        this.syc.set(true);
        fby();
    }

    public void lud() {
        int iPy = this.dj.py();
        this.ycx = iPy;
        if (iPy == -200) {
            this.ycx = pmi.dj().dy(String.valueOf(this.dj.ksy()));
        }
        if (this.ycx != -1 || ycx()) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar = this.sya.ur;
        if ((zbVar instanceof com.bytedance.sdk.openadsdk.component.reward.zb.dj) || (zbVar instanceof com.bytedance.sdk.openadsdk.component.reward.zb.sya)) {
            return;
        }
        sya(0);
    }

    public View ok() {
        return this.tn;
    }

    public void pmi() {
        htf htfVar = this.dy;
        if (htfVar != null) {
            htfVar.jw();
        }
    }

    public void ry() {
        try {
            dy dyVar = this.ry;
            if (dyVar != null) {
                dyVar.dj();
            }
            RelativeLayout relativeLayout = this.ok;
            if (relativeLayout != null) {
                relativeLayout.removeAllViews();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCB6ktTA==", "aes6lBG4T9KMRuFUiBSvBFr3IoAX", "SesgmhW5RciBTt5TiyGhL14=", 528);
            RelativeLayout relativeLayout2 = this.ok;
            if (relativeLayout2 != null) {
                relativeLayout2.setAlpha(0.0f);
            }
        }
    }

    public void sya(int i2) {
        tn tnVar = this.dj;
        if (tnVar != null && tnVar.wnd() && syc.ycx(this.dj)) {
            dc.ycx((View) this.tn, 8);
        } else {
            dc.ycx((View) this.tn, i2);
        }
    }

    public void syc() {
        htf htfVar = this.dy;
        if (htfVar != null) {
            htfVar.lt();
        }
        ImageView imageView = this.lud;
        if (imageView != null) {
            imageView.removeCallbacks(this.pmi);
        }
    }

    public void uh() {
        com.bytedance.sdk.openadsdk.core.sya.lud ludVarLud = this.sya.hf.lud();
        View view = this.tn;
        if (view == null) {
            view = this.sya.ifb;
        }
        ludVarLud.onClick(view);
    }

    public void ul() {
        if (this.ea.getVisibility() == 0) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.ea.getLayoutParams();
            marginLayoutParams.setMargins(0, 0, 11, 16);
            marginLayoutParams.setMarginStart(0);
            marginLayoutParams.setMarginEnd(11);
            this.ea.setLayoutParams(marginLayoutParams);
        }
    }

    public void wie() {
        htf htfVar = this.dy;
        if (htfVar != null) {
            htfVar.fby();
        }
    }

    public void xkz() {
        try {
            Activity activity = this.sya.yzp;
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(activity, wwx.jw(activity, "tt_fade_out"));
            if (animationLoadAnimation == null) {
                this.sya.kgy.ry();
            } else {
                animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.ea.3
                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationEnd(Animation animation) {
                        ea.this.sya.kgy.ry();
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationRepeat(Animation animation) {
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public void onAnimationStart(Animation animation) {
                    }
                });
                this.sya.kgy.ycx(animationLoadAnimation);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCB6ktTA==", "aes6lBG4T9KMRuFUiBSvBFr3IoAX", "XuApowq4bMisRdZZhR+nGFrpKA==", 568);
            this.sya.kgy.ry();
        }
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.sya.sya syaVar, View.OnTouchListener onTouchListener, View.OnClickListener onClickListener) {
        View view;
        View view2;
        tn tnVar;
        if (this.ul != null && (tnVar = this.dj) != null && tnVar.ujb() != null) {
            if (!this.dj.ujb().lt || htf.zb(this.dj)) {
                ycx(onClickListener);
            } else {
                ycx((View.OnClickListener) syaVar);
                ycx(syaVar);
            }
        }
        tn tnVar2 = this.dj;
        if (tnVar2 != null && tnVar2.zk() == 1) {
            if (this.dj.ujb() != null && (view2 = this.fby) != null) {
                dc.ycx(view2, 0);
                RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.fby.getLayoutParams();
                layoutParams.height = this.xkz;
                this.fby.setLayoutParams(layoutParams);
                boolean z = this.dj.ujb().zb;
                View view3 = this.fby;
                if (z) {
                    view3.setOnClickListener(syaVar);
                    this.fby.setOnTouchListener(onTouchListener);
                } else {
                    view3.setOnClickListener(onClickListener);
                }
            }
            if (this.dj.ujb() != null && (view = this.jw) != null) {
                dc.ycx(view, 0);
                RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.jw.getLayoutParams();
                layoutParams2.height = this.xkz;
                this.jw.setLayoutParams(layoutParams2);
                boolean z2 = this.dj.ujb().dj;
                View view4 = this.jw;
                if (z2) {
                    view4.setOnClickListener(syaVar);
                    this.jw.setOnTouchListener(onTouchListener);
                } else {
                    view4.setOnClickListener(onClickListener);
                }
            }
        }
        PAGLogoView pAGLogoView = this.jc;
        if (pAGLogoView != null) {
            pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.ea.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view5) {
                    try {
                        if (com.bytedance.sdk.openadsdk.utils.zb.lud() && pmi.dj().av()) {
                            ea eaVar = ea.this;
                            IABLandingPageActivity.ycx(eaVar.zb, eaVar.dj, eaVar.htf);
                        } else {
                            ea eaVar2 = ea.this;
                            TTWebsiteActivity.ycx(eaVar2.zb, eaVar2.dj, eaVar2.htf);
                        }
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCB6ktTA==", "aes6lBG4T9KMRuFUiBSvBFr3IoAX+Dg=", "VOAOmQq/Yg==", MBSupportMuteAdType.INTERSTITIAL_VIDEO);
                        com.bytedance.sdk.component.utils.htf.sya("TTAD.RFullVideoLayout", th.getMessage());
                    }
                }
            });
        }
        ImageView imageView = this.ea;
        if (imageView != null) {
            imageView.setClickable(true);
            com.bytedance.sdk.openadsdk.htf.zb.zb().ycx((int) dc.ycx(pmi.ycx(), 14.0f, true), this.ea, this.sya.zb);
        }
    }

    public void zb(boolean z) {
        int iYcx;
        int iYcx2;
        if (this.thx != 1 && z) {
            ImageView imageView = this.lud;
            ViewGroup.LayoutParams layoutParams = imageView != null ? imageView.getLayoutParams() : null;
            ImageView imageView2 = this.lt;
            ViewGroup.LayoutParams layoutParams2 = imageView2 != null ? imageView2.getLayoutParams() : null;
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (iYcx2 = ycx("navigation_bar_height")) > 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (iYcx2 > marginLayoutParams.rightMargin) {
                    marginLayoutParams.rightMargin = iYcx2;
                }
            }
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (iYcx = ycx("navigation_bar_height")) > 0) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                if (iYcx > marginLayoutParams2.rightMargin) {
                    marginLayoutParams2.rightMargin = iYcx;
                }
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar = this.sya.ur;
        if ((zbVar instanceof com.bytedance.sdk.openadsdk.component.reward.zb.dj) || (zbVar instanceof com.bytedance.sdk.openadsdk.component.reward.zb.sya)) {
            return;
        }
        sya(0);
    }

    public FrameLayout lt() {
        return this.ul;
    }

    public void sya() {
        this.ul.removeAllViews();
    }

    public void ul(int i2) {
        dc.ycx((View) this.lud, i2);
    }

    public void lud(int i2) {
        dc.ycx((View) this.jc, i2);
    }

    public void dj(int i2) {
        tn tnVar = this.dj;
        if (tnVar != null && tnVar.sim() && av.sya(this.dj)) {
            dc.ycx((View) this.dv, i2);
        }
    }

    public void zb(int i2) {
        if (this.wie == null) {
            this.wie = new com.bytedance.sdk.openadsdk.core.lt.lt(this.sya.yzp);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(120, 120);
            layoutParams.gravity = 17;
            this.wie.setLayoutParams(layoutParams);
            this.wie.setIndeterminateDrawable(com.bytedance.sdk.openadsdk.utils.ea.ycx(this.sya.yzp, "tt_video_loading_progress_bar"));
            this.sya.kgy.lt().addView(this.wie);
        }
        this.wie.setVisibility(i2);
    }

    public void zb() {
        if (this.wwx) {
            return;
        }
        this.wwx = true;
        this.thx = this.sya.bba;
        if (ycx()) {
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.sya;
            if (!zbVar.hpv) {
                dy dyVar = new dy(zbVar);
                this.ry = dyVar;
                dyVar.ycx();
            }
        }
        htf();
        Activity activity = this.zb;
        tn tnVar = this.dj;
        String str = this.htf;
        FrameLayout frameLayout = this.ul;
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = this.sya;
        htf htfVar = new htf(activity, tnVar, str, frameLayout, zbVar2.dwi, zbVar2.ifb);
        this.dy = htfVar;
        htfVar.ycx();
    }

    public void ycx(int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.jc.getLayoutParams();
        marginLayoutParams.setMargins(16, 0, 0, i2);
        this.jc.setLayoutParams(marginLayoutParams);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.ea.getLayoutParams();
        marginLayoutParams2.setMargins(0, 0, 7, i2);
        marginLayoutParams2.setMarginStart(0);
        marginLayoutParams2.setMarginEnd(7);
        this.ea.setLayoutParams(marginLayoutParams2);
    }

    public void ycx(boolean z) {
        dc.ycx((View) this.jc, av.sya(this.dj) ? 8 : 0);
        dc.ycx((View) this.ea, (this.dj.wnd() && this.dj.dv()) ? 0 : 8);
        zb(z);
        if (this.uh) {
            lud();
        }
    }

    public void ycx(int i2, int i3) {
        FrameLayout frameLayout;
        if (this.dj.zk() == 1 && (frameLayout = this.ul) != null && (frameLayout.getLayoutParams() instanceof RelativeLayout.LayoutParams)) {
            int iDj = dc.dj((Context) this.zb);
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.ul.getLayoutParams();
            layoutParams.width = iDj;
            int i4 = (iDj * 9) / 16;
            layoutParams.height = i4;
            this.ul.setLayoutParams(layoutParams);
            this.xkz = (dc.lt(this.zb) - i4) / 2;
        }
    }

    public boolean ycx() {
        return true;
    }

    private int ycx(String str) {
        Resources resources = this.zb.getResources();
        if (resources != null) {
            return resources.getDimensionPixelSize(resources.getIdentifier(str, "dimen", "android"));
        }
        return 0;
    }

    public void ycx(View.OnClickListener onClickListener) {
        dc.ycx(this.ul, onClickListener, "TTBaseVideoActivity#mVideoNativeFrame");
    }

    private void ycx(com.bytedance.sdk.openadsdk.core.sya.sya syaVar) {
        dc.ycx((View) this.ul, (View.OnTouchListener) syaVar, "TTBaseVideoActivity#mVideoNativeFrame");
    }

    public void ycx(float f) {
        dc.ycx(this.lud, f);
    }

    public void ycx(Animation animation) {
        RelativeLayout relativeLayout = this.ok;
        if (relativeLayout != null) {
            relativeLayout.startAnimation(animation);
        }
    }

    public void ycx(int i2, xkz xkzVar) {
        htf htfVar = this.dy;
        if (htfVar != null) {
            htfVar.ycx(i2, xkzVar);
        }
    }
}
