package com.bytedance.sdk.openadsdk.ycx.zb;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.activity.single.IABLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.single.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView;
import com.bytedance.sdk.openadsdk.core.jc.htf;
import com.bytedance.sdk.openadsdk.core.jc.jc;
import com.bytedance.sdk.openadsdk.core.jc.jw;
import com.bytedance.sdk.openadsdk.core.jc.thx;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.settings.ea;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    private boolean dj;
    private com.bytedance.sdk.openadsdk.core.sya.ycx ea;
    private PAGMediaView fby;
    private PAGMediaView jc;
    private thx jw;
    private zb lt;
    private WeakReference<com.bytedance.sdk.openadsdk.core.syc.zb.lt> lud;
    private com.bytedance.sdk.openadsdk.core.sya.zb ok;
    private boolean ry = false;
    private final String sya;
    private com.bytedance.sdk.openadsdk.ycx.zb.ycx.sya ul;
    private WeakReference<com.bytedance.sdk.openadsdk.core.xkz.lt> xkz;
    protected final tn ycx;
    private final Context zb;

    public ycx(Context context, tn tnVar, String str) {
        this.zb = context;
        this.ycx = tnVar;
        this.sya = str;
    }

    private PAGMediaView xkz() {
        boolean zLud = tn.lud(this.ycx);
        com.bytedance.sdk.openadsdk.ycx.zb.ycx.sya syaVar = this.ul;
        if (!zLud) {
            if (syaVar == null) {
                return null;
            }
            thx thxVarDj = syaVar.dj();
            thxVarDj.setTag(520093762, Boolean.TRUE);
            if (!this.ry) {
                this.ul.lud();
            }
            this.ry = true;
            return ycx(thxVarDj);
        }
        if (syaVar == null || !(syaVar instanceof com.bytedance.sdk.openadsdk.ycx.zb.ycx.zb)) {
            return null;
        }
        htf htfVar = (htf) syaVar.dj();
        htfVar.setTag(520093762, Boolean.TRUE);
        if (!this.ry) {
            this.ul.lud();
        }
        this.ry = true;
        return ycx(htfVar);
    }

    private PAGMediaView ycx(final View view) {
        int i2;
        if (view == null) {
            return null;
        }
        if (view.getParent() instanceof ViewGroup) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        thx thxVar = this.jw;
        if (thxVar != null) {
            thxVar.setClickListener(null);
            this.jw.setClickCreativeListener(null);
        }
        com.bytedance.sdk.openadsdk.core.sya.zb zbVar = this.ok;
        if (zbVar != null && (zbVar instanceof jc) && (view instanceof thx)) {
            ((thx) view).setClickListener((jc) zbVar);
        }
        com.bytedance.sdk.openadsdk.core.sya.ycx ycxVar = this.ea;
        if (ycxVar != null && (ycxVar instanceof jw) && (view instanceof thx)) {
            ((thx) view).setClickCreativeListener((jw) ycxVar);
        }
        PAGMediaView pAGMediaView = new PAGMediaView(this.zb) { // from class: com.bytedance.sdk.openadsdk.ycx.zb.ycx.3
            private void ycx(boolean z) {
                Integer num = this.ycx;
                if (num != null) {
                    com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(num), z ? 4 : 8);
                }
                tn tnVar = ycx.this.ycx;
                if (tnVar != null) {
                    com.bytedance.sdk.openadsdk.oty.ycx.sya.ycx(tnVar, z);
                }
            }

            @Override // android.view.ViewGroup, android.view.View
            public void onAttachedToWindow() {
                super.onAttachedToWindow();
                com.bytedance.sdk.openadsdk.utils.dj.ycx(this, ycx.this.ycx);
            }

            @Override // android.view.View
            public void onWindowFocusChanged(boolean z) {
                super.onWindowFocusChanged(z);
                if (view instanceof thx) {
                    return;
                }
                ycx(z);
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView
            public void setVideoAdListener(PAGVideoAdListener pAGVideoAdListener) {
                super.setVideoAdListener(pAGVideoAdListener);
                ycx.this.ycx(pAGVideoAdListener);
            }
        };
        int i3 = -1;
        pAGMediaView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            i3 = layoutParams.width;
            i2 = layoutParams.height;
        } else {
            i2 = -1;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i3, i2);
        layoutParams2.gravity = 17;
        pAGMediaView.addView(view, layoutParams2);
        if (view instanceof thx) {
            this.jw = (thx) view;
        }
        return pAGMediaView;
    }

    private String zb(tn tnVar) {
        if (TextUtils.isEmpty(tnVar.spv())) {
            return !TextUtils.isEmpty(tnVar.xh()) ? tnVar.xh() : "";
        }
        return tnVar.spv();
    }

    public String dj() {
        tn tnVar = this.ycx;
        if (tnVar != null) {
            return ycx(tnVar);
        }
        return null;
    }

    public View ea() {
        tn tnVar;
        if (pmi.ycx() == null || (tnVar = this.ycx) == null || !tnVar.wnd() || !this.ycx.dv()) {
            return null;
        }
        ImageView imageView = new ImageView(pmi.ycx());
        com.bytedance.sdk.openadsdk.htf.zb.zb().ycx((int) dc.ycx(pmi.ycx(), 14.0f, true), imageView, this.ycx);
        return imageView;
    }

    public PAGMediaView fby() {
        return this.jc;
    }

    public View jc() {
        if (pmi.ycx() == null) {
            return null;
        }
        PAGLogoView pAGLogoView = new PAGLogoView(pmi.ycx()) { // from class: com.bytedance.sdk.openadsdk.ycx.zb.ycx.4
            int ycx = 0;
            int zb = 0;

            @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
            public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
                super.onLayout(z, i2, i3, i4, i5);
                try {
                    Object parent = getParent();
                    if (parent == null || this.ycx == 0 || this.zb == 0) {
                        return;
                    }
                    int width = ((View) parent).getWidth();
                    int height = ((View) parent).getHeight();
                    int i6 = this.ycx;
                    if (width < i6 || height < this.zb) {
                        float fMin = Math.min(height / this.zb, width / i6);
                        int i7 = (width - this.ycx) / 2;
                        if (fMin != 1.0f) {
                            setScaleX(fMin);
                            setScaleY(fMin);
                            setTranslationX(i7);
                        }
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40BqQFW/iHbBblsww==", "a88KsBuoe8amX9lejQWpJ1XGKJkTuXuD1A==", "VOABlBqzfNM=", 434);
                    th.getMessage();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.PAGLogoView, android.widget.LinearLayout, android.view.View
            public void onMeasure(int i2, int i3) {
                if (this.ycx == 0) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE), i3);
                    this.ycx = getMeasuredWidth();
                    this.zb = this.containerHeight;
                }
                setMeasuredDimension(this.ycx, this.zb);
            }
        };
        pAGLogoView.initData(this.ycx);
        pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.ycx.zb.ycx.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ycx.this.ok();
            }
        });
        return pAGLogoView;
    }

    public PAGMediaView jw() {
        View viewLud;
        if (tn.lud(this.ycx)) {
            zb zbVar = this.lt;
            if (zbVar != null && (viewLud = zbVar.lud()) != null) {
                if (viewLud.getParent() instanceof ViewGroup) {
                    ((ViewGroup) viewLud.getParent()).removeView(viewLud);
                }
                PAGMediaView pAGMediaView = this.fby;
                if (pAGMediaView != null) {
                    pAGMediaView.setOnClickListener(null);
                    this.fby.setOnTouchListener(null);
                }
                PAGVideoMediaView pAGVideoMediaView = new PAGVideoMediaView(this.zb, viewLud, this);
                pAGVideoMediaView.setTag(520093762, Boolean.TRUE);
                if (this.ea == null || !ea.zb().dj(String.valueOf(this.ycx.ksy()))) {
                    com.bytedance.sdk.openadsdk.core.sya.sya syaVar = new com.bytedance.sdk.openadsdk.core.sya.sya() { // from class: com.bytedance.sdk.openadsdk.ycx.zb.ycx.2
                        @Override // com.bytedance.sdk.openadsdk.core.sya.sya
                        public void ycx(View view, float f, float f2, float f3, float f4, SparseArray<com.bytedance.sdk.openadsdk.core.sya.sya.ycx> sparseArray, boolean z) {
                            try {
                                ((PAGVideoMediaView) view).handleInterruptVideo();
                            } catch (Exception e) {
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40BqQFW/iHbBblsww==", "a88KsBuoe8amX9lejQWpJ1XGKJkTuXuD0g==", "VOAOmQq/Yg==", 273);
                            }
                        }
                    };
                    pAGVideoMediaView.setOnClickListener(syaVar);
                    pAGVideoMediaView.setOnTouchListener(syaVar);
                } else {
                    pAGVideoMediaView.setOnClickListener(this.ea);
                    pAGVideoMediaView.setOnTouchListener(this.ea);
                }
                this.fby = pAGVideoMediaView;
                pAGVideoMediaView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                return pAGVideoMediaView;
            }
        } else {
            List<com.bytedance.sdk.openadsdk.core.model.pmi> listCu = this.ycx.cu();
            if (listCu != null && !listCu.isEmpty()) {
                ImageView imageView = new ImageView(this.zb);
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                com.bytedance.sdk.openadsdk.core.model.pmi pmiVar = listCu.get(0);
                if (pmiVar != null) {
                    com.bytedance.sdk.openadsdk.jc.dj.ycx(pmiVar).sya(1).ycx(com.bytedance.sdk.openadsdk.jc.sya.ycx(this.ycx, pmiVar.ycx(), imageView));
                }
                PAGMediaView pAGMediaViewYcx = ycx(imageView);
                if (this.ea == null || !ea.zb().dj(String.valueOf(this.ycx.ksy()))) {
                    pAGMediaViewYcx.setOnClickListener(null);
                    pAGMediaViewYcx.setOnTouchListener(null);
                } else {
                    pAGMediaViewYcx.setOnClickListener(this.ea);
                    pAGMediaViewYcx.setOnTouchListener(this.ea);
                }
                pAGMediaViewYcx.setTag(520093762, Boolean.TRUE);
                PAGMediaView pAGMediaView2 = this.fby;
                if (pAGMediaView2 != null) {
                    pAGMediaView2.setOnClickListener(null);
                    this.fby.setOnTouchListener(null);
                }
                this.fby = pAGMediaViewYcx;
                return pAGMediaViewYcx;
            }
        }
        return null;
    }

    public String lt() {
        tn tnVar = this.ycx;
        if (tnVar != null) {
            return tnVar.bah();
        }
        return null;
    }

    public String lud() {
        tn tnVar = this.ycx;
        if (tnVar != null) {
            return zb(tnVar);
        }
        return null;
    }

    public void ok() {
        if (this.zb != null) {
            if (com.bytedance.sdk.openadsdk.utils.zb.lud() && pmi.dj().av()) {
                IABLandingPageActivity.ycx(this.zb, this.ycx, this.sya);
            } else {
                TTWebsiteActivity.ycx(this.zb, this.ycx, this.sya);
            }
        }
    }

    public void ry() {
        com.bytedance.sdk.openadsdk.core.xkz.lt ltVar;
        WeakReference<com.bytedance.sdk.openadsdk.core.xkz.lt> weakReference = this.xkz;
        if (weakReference == null || (ltVar = weakReference.get()) == null) {
            return;
        }
        ltVar.ycx(13);
    }

    public PAGImageItem sya() {
        tn tnVar = this.ycx;
        if (tnVar == null || tnVar.yyc() == null) {
            return null;
        }
        return new PAGImageItem(this.ycx.yyc().sya(), this.ycx.yyc().zb(), this.ycx.yyc().ycx(), (float) this.ycx.yyc().dj());
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public PAGMediaView ul() {
        PAGMediaView pAGMediaViewJw;
        com.bytedance.sdk.openadsdk.utils.zb.ycx(this.ycx);
        if (this.ycx.aq() == 2) {
            pAGMediaViewJw = xkz();
            ycx(pAGMediaViewJw);
        } else {
            pAGMediaViewJw = jw();
        }
        if (pAGMediaViewJw != null) {
            pAGMediaViewJw.setMrcTrackerKey(com.bytedance.sdk.openadsdk.oty.zb.lud.zb(this.ycx));
        } else {
            pAGMediaViewJw = new PAGMediaView(this.zb) { // from class: com.bytedance.sdk.openadsdk.ycx.zb.ycx.1
                @Override // android.view.ViewGroup, android.view.View
                public void onAttachedToWindow() {
                    super.onAttachedToWindow();
                    com.bytedance.sdk.openadsdk.utils.dj.ycx(this, ycx.this.ycx);
                }
            };
        }
        if (pAGMediaViewJw instanceof PAGVideoMediaView) {
            ((PAGVideoMediaView) pAGMediaViewJw).setMaterialMeta(this.ycx);
        }
        this.jc = pAGMediaViewJw;
        return pAGMediaViewJw;
    }

    public thx zb() {
        return this.jw;
    }

    private sya zb(final PAGVideoAdListener pAGVideoAdListener) {
        return new sya() { // from class: com.bytedance.sdk.openadsdk.ycx.zb.ycx.6
            @Override // com.bytedance.sdk.openadsdk.ycx.zb.sya
            public void sya(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdComplete();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ycx.zb.sya
            public void ycx(int i2, int i3) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoError();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ycx.zb.sya
            public void zb(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPaused();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.ycx.zb.sya
            public void ycx(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPlay();
                }
            }
        };
    }

    public void ycx(com.bytedance.sdk.openadsdk.ycx.zb.ycx.sya syaVar) {
        this.ul = syaVar;
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.syc.zb.lt ltVar) {
        this.lud = new WeakReference<>(ltVar);
    }

    public void ycx(boolean z) {
        this.dj = z;
    }

    public PAGMediaView ycx() {
        return this.fby;
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.sya.ycx ycxVar) {
        this.ea = ycxVar;
    }

    private String ycx(tn tnVar) {
        if (tnVar.znc() != null && !TextUtils.isEmpty(tnVar.znc().zb())) {
            return tnVar.znc().zb();
        }
        if (!TextUtils.isEmpty(tnVar.sp())) {
            return tnVar.sp();
        }
        if (!TextUtils.isEmpty(tnVar.spv())) {
            return tnVar.spv();
        }
        return "";
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.sya.zb zbVar) {
        this.ok = zbVar;
    }

    private void ycx(PAGMediaView pAGMediaView) {
        if (pAGMediaView == null) {
            return;
        }
        try {
            pAGMediaView.setBackgroundColor(-16777216);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40BqQFW/iHbBblsww==", "a88KsBuoe8amX9lejQWpJ1XGKJkTuXs=", "V+EskSG9asynWNhIghU=", Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE);
        }
    }

    public void ycx(zb zbVar) {
        this.lt = zbVar;
    }

    public void ycx(PAGVideoAdListener pAGVideoAdListener) {
        com.bytedance.sdk.openadsdk.ycx.zb.ycx.sya syaVar;
        if (this.ycx.aq() == 2 && tn.lud(this.ycx) && (syaVar = this.ul) != null && (syaVar instanceof com.bytedance.sdk.openadsdk.ycx.zb.ycx.zb)) {
            htf htfVar = (htf) syaVar.dj();
            if (htfVar != null) {
                htfVar.setVideoAdListener(zb(pAGVideoAdListener));
                return;
            }
            return;
        }
        zb zbVar = this.lt;
        if (zbVar != null) {
            zbVar.ycx(zb(pAGVideoAdListener));
        }
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.xkz.lt ltVar) {
        this.xkz = new WeakReference<>(ltVar);
    }
}
