package com.bytedance.sdk.openadsdk.core.dj;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.activity.single.IABLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.single.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.jc.htf;
import com.bytedance.sdk.openadsdk.core.jc.jc;
import com.bytedance.sdk.openadsdk.core.jc.thx;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.oem.IPBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.sz;
import com.bytedance.sdk.openadsdk.utils.tru;
import com.bytedance.sdk.openadsdk.utils.yzp;
import com.facebook.imageutils.TiffUtil;
import com.tapjoy.TJAdUnitConstants;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx {
    private tn dj;
    private thx ea;
    private final boolean fby;
    private com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya jc;
    private boolean jw;
    private final Context lt;
    private PAGBannerAdWrapperListener lud;
    private ul ok;
    private long uh;
    private boolean xkz;
    protected dj ycx;
    protected AdSlot zb;
    private String sya = "banner_ad";
    private long ul = 0;
    private final AtomicBoolean ry = new AtomicBoolean(false);
    private final int syc = 1;
    private final int dy = 0;
    private int wie = -1;
    private final View.OnAttachStateChangeListener pmi = new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.dj.ycx.1
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            if (ycx.this.wie == 0 || ycx.this.jw) {
                return;
            }
            ycx ycxVar = ycx.this;
            ycxVar.ycx(ycxVar.ycx.getCurView(), ycx.this.dj);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            boolean z = ycx.this.xkz;
            ycx ycxVar = ycx.this;
            if (z) {
                ycxVar.wie = 0;
            } else {
                ycxVar.lt();
            }
        }
    };

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.dj.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class C0092ycx extends com.bytedance.sdk.component.fby.zb.sya {
        WeakReference<ycx> sya;
        boolean ycx;
        tn zb;

        public C0092ycx(boolean z, tn tnVar, ycx ycxVar) {
            super("ReportWindowFocusChangedAdShow");
            this.ycx = z;
            this.zb = tnVar;
            this.sya = new WeakReference<>(ycxVar);
        }

        @Override // java.lang.Runnable
        public void run() {
            WeakReference<ycx> weakReference = this.sya;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.sya.get().zb(this.ycx, this.zb);
        }
    }

    public ycx(Context context, tn tnVar, AdSlot adSlot, ul ulVar, boolean z) {
        this.xkz = false;
        this.lt = context;
        this.dj = tnVar;
        this.zb = adSlot;
        this.ok = ulVar;
        this.xkz = z;
        ycx(context, tnVar, adSlot);
        this.fby = false;
        this.jw = false;
    }

    private ul.ycx ea() {
        return new ul.ycx() { // from class: com.bytedance.sdk.openadsdk.core.dj.ycx.7
            private View ycx(boolean z) {
                com.bytedance.sdk.openadsdk.core.lt.sya syaVar = new com.bytedance.sdk.openadsdk.core.lt.sya(ycx.this.lt);
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                syaVar.setBackgroundColor(-1);
                syaVar.setLayoutParams(layoutParams);
                View view = new View(ycx.this.lt);
                ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                view.setAlpha(0.3f);
                view.setBackgroundColor(Color.parseColor("#F3F7F8"));
                syaVar.addView(view, layoutParams2);
                com.bytedance.sdk.openadsdk.core.lt.sya syaVar2 = new com.bytedance.sdk.openadsdk.core.lt.sya(ycx.this.lt);
                ViewGroup.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
                ycx ycxVar = ycx.this;
                if (z) {
                    syaVar2.setBackground(wwx.sya(ycxVar.lt, "tt_ad_closed_background_300_250"));
                } else {
                    syaVar2.setBackground(wwx.sya(ycxVar.lt, "tt_ad_closed_background_320_50"));
                }
                syaVar.addView(syaVar2, layoutParams3);
                PAGLogoView pAGLogoViewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(ycx.this.lt, ycx.this.dj);
                pAGLogoViewCreatePAGLogoViewByMaterial.setId(520093739);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
                ycx ycxVar2 = ycx.this;
                if (z) {
                    int iZb = dc.zb(ycxVar2.lt, 16.0f);
                    layoutParams4.width = dc.zb(ycx.this.lt, 77.0f);
                    layoutParams4.height = dc.zb(ycx.this.lt, 14.0f);
                    layoutParams4.leftMargin = iZb;
                    layoutParams4.topMargin = iZb;
                } else {
                    int iZb2 = dc.zb(ycxVar2.lt, 8.0f);
                    layoutParams4.width = dc.zb(ycx.this.lt, 45.0f);
                    layoutParams4.height = dc.zb(ycx.this.lt, 8.18f);
                    layoutParams4.leftMargin = iZb2;
                    layoutParams4.topMargin = iZb2;
                }
                syaVar2.addView(pAGLogoViewCreatePAGLogoViewByMaterial, layoutParams4);
                com.bytedance.sdk.openadsdk.core.lt.fby fbyVar = new com.bytedance.sdk.openadsdk.core.lt.fby(ycx.this.lt);
                FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams5.gravity = 17;
                fbyVar.setAlpha(0.5f);
                fbyVar.setLines(1);
                fbyVar.setText(wwx.ycx(ycx.this.lt, "tt_ad_is_closed"));
                if (z) {
                    fbyVar.setTextSize(18.0f);
                } else {
                    fbyVar.setTextSize(12.0f);
                }
                syaVar2.addView(fbyVar, layoutParams5);
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.dj.ycx.7.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        if (com.bytedance.sdk.openadsdk.utils.zb.lud() && pmi.dj().av()) {
                            IABLandingPageActivity.ycx(ycx.this.lt, ycx.this.dj, ycx.this.sya);
                        } else {
                            TTWebsiteActivity.ycx(ycx.this.lt, ycx.this.dj, ycx.this.sya);
                        }
                    }
                };
                pAGLogoViewCreatePAGLogoViewByMaterial.setOnClickListener(onClickListener);
                fbyVar.setOnClickListener(onClickListener);
                return syaVar;
            }

            @Override // com.bytedance.sdk.openadsdk.core.dj.ul.ycx
            public void ycx() {
                int width = ycx.this.ea.getWidth();
                int height = ycx.this.ea.getHeight();
                View viewYcx = ycx(((double) height) >= Math.floor((((double) width) * 450.0d) / 600.0d));
                ycx.this.ea.dv();
                ycx.this.ea.removeAllViews();
                ycx.this.ea.addView(viewYcx, new ViewGroup.LayoutParams(width, height));
                ycx.this.ea.setClickCreativeListener(null);
                ycx.this.ea.setClickListener(null);
                if (ycx.this.lud != null) {
                    ycx.this.lud.onAdDismissed();
                }
                ycx.this.jw = true;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jc() {
        ok();
    }

    private void ok() {
        this.dj.ycx(SystemClock.elapsedRealtime());
        this.ycx.lud();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"ClickableViewAccessibility"})
    public void ycx(@NonNull final thx thxVar, @NonNull final tn tnVar) {
        ycx ycxVar;
        final thx thxVar2;
        com.bytedance.sdk.openadsdk.core.fby fbyVarYcx;
        if (thxVar == null || tnVar == null) {
            return;
        }
        this.dj = tnVar;
        this.jc = ycx(tnVar);
        this.ea = thxVar;
        final String strYcx = tru.ycx();
        final ul.ycx ycxVarEa = ea();
        thxVar.setClosedListenerKey(strYcx);
        thxVar.setBannerClickClosedListener(ycxVarEa);
        thxVar.setBackupListener(new com.bytedance.sdk.component.adexpress.zb.sya() { // from class: com.bytedance.sdk.openadsdk.core.dj.ycx.2
            @Override // com.bytedance.sdk.component.adexpress.zb.sya
            public boolean ycx(ViewGroup viewGroup, int i2) {
                try {
                    thxVar.wwx();
                    if (!ycx.this.dj.wnd()) {
                        zb zbVar = new zb(thxVar.getContext());
                        zbVar.setClosedListenerKey(strYcx);
                        zbVar.ycx(ycx.this.dj, thxVar, ycx.this.jc);
                        zbVar.setAdInteractionListener(ycx.this.lud);
                        return true;
                    }
                    jw jwVar = new jw(thxVar.getContext());
                    jwVar.setClosedListenerKey(strYcx);
                    jwVar.ycx(ycx.this.dj, thxVar, ycx.this.jc);
                    jwVar.setAdInteractionListener(ycx.this.lud);
                    thxVar.setVastVideoHelper(jwVar);
                    return true;
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V7CybDbl7wphaxVifAg==", "ee8jmwauSNOPR/ZZyEM=", "Uv0YhgaeaMSLX8c=", TiffUtil.TIFF_TAG_ORIENTATION);
                    return false;
                }
            }
        });
        if (this.fby) {
            boolean zYcx = this.ok.ycx();
            sz.zb zbVar = new sz.zb() { // from class: com.bytedance.sdk.openadsdk.core.dj.ycx.4
                @Override // com.bytedance.sdk.openadsdk.utils.sz.zb
                public void ycx(View view, boolean z) {
                    ycx ycxVar2 = ycx.this;
                    if (!z) {
                        com.bytedance.sdk.openadsdk.oty.ycx.sya.ycx(ycxVar2.dj, 8);
                        return;
                    }
                    com.bytedance.sdk.openadsdk.oty.ycx.sya.ycx(ycxVar2.dj, 4);
                    if (ycx.this.ry.compareAndSet(false, true)) {
                        ycx.this.ycx(view, thxVar, tnVar, strYcx, ycxVarEa);
                    }
                    dj djVar = ycx.this.ycx;
                    if (djVar == null || djVar.getCurView() == null) {
                        return;
                    }
                    ycx.this.ycx.getCurView().ea();
                    ycx.this.ycx.getCurView().uh();
                    ycx.this.ycx.setIsShow(true);
                }

                @Override // com.bytedance.sdk.openadsdk.utils.sz.zb
                public void zb() {
                    ycx ycxVar2 = ycx.this;
                    ycxVar2.zb(ycxVar2.dj);
                }

                @Override // com.bytedance.sdk.openadsdk.utils.sz.zb
                public void ycx() {
                    if (ycx.this.wie != 0) {
                        ycx.this.jc();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.utils.sz.zb
                public void ycx(boolean z) {
                    ycx.this.ycx(z, tnVar);
                }
            };
            ycxVar = this;
            sz.ycx(thxVar, true, 1, zYcx, zbVar, null);
            thxVar2 = thxVar;
            fbyVarYcx = null;
        } else {
            fbyVarYcx = ycx(thxVar);
            if (fbyVarYcx == null) {
                fbyVarYcx = new com.bytedance.sdk.openadsdk.core.fby(this.lt, thxVar, this.ok.ycx());
                thxVar.addView(fbyVarYcx);
            }
            fbyVarYcx.setAdType(1);
            thxVar2 = thxVar;
            fbyVarYcx.setCallback(new com.bytedance.sdk.openadsdk.core.fby.ycx() { // from class: com.bytedance.sdk.openadsdk.core.dj.ycx.3
                @Override // com.bytedance.sdk.openadsdk.core.fby.ycx
                public void ycx(View view) {
                    if (ycx.this.ry.compareAndSet(false, true)) {
                        ycx.this.ycx(view, thxVar2, tnVar, strYcx, ycxVarEa);
                    }
                    dj djVar = ycx.this.ycx;
                    if (djVar == null || djVar.getCurView() == null) {
                        return;
                    }
                    ycx.this.ycx.getCurView().ea();
                    ycx.this.ycx.getCurView().uh();
                    ycx.this.ycx.setIsShow(true);
                }

                @Override // com.bytedance.sdk.openadsdk.core.fby.ycx
                public void zb() {
                    ycx ycxVar2 = ycx.this;
                    ycxVar2.zb(ycxVar2.dj);
                }

                @Override // com.bytedance.sdk.openadsdk.core.fby.ycx
                public void ycx() {
                    if (ycx.this.wie != 0) {
                        ycx.this.jc();
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.core.fby.ycx
                public void ycx(boolean z) {
                    ycx.this.ycx(z, tnVar);
                }
            });
            ycxVar = this;
        }
        Context contextYcx = com.bytedance.sdk.component.utils.zb.ycx(thxVar2);
        if (contextYcx == null) {
            contextYcx = ycxVar.lt;
        }
        jc jcVar = new jc(contextYcx, tnVar, ycxVar.sya, 2);
        jcVar.zb(thxVar2);
        jcVar.ycx(ycxVar);
        jcVar.ycx(ycxVar.jc);
        jcVar.ycx(new com.bytedance.sdk.openadsdk.core.sya.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.core.dj.ycx.5
            @Override // com.bytedance.sdk.openadsdk.core.sya.zb.ycx
            public void ycx(View view, int i2) {
                if (ycx.this.lud != null) {
                    ycx.this.lud.onAdClicked();
                }
            }
        });
        thxVar2.setClickListener(jcVar);
        com.bytedance.sdk.openadsdk.core.jc.jw jwVar = new com.bytedance.sdk.openadsdk.core.jc.jw(ycxVar.lt, tnVar, ycxVar.sya, 2);
        jwVar.zb(thxVar2);
        jwVar.ycx(ycxVar);
        jwVar.ycx(new com.bytedance.sdk.openadsdk.core.sya.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.core.dj.ycx.6
            @Override // com.bytedance.sdk.openadsdk.core.sya.zb.ycx
            public void ycx(View view, int i2) {
                if (ycx.this.lud != null) {
                    ycx.this.lud.onAdClicked();
                }
            }
        });
        thx thxVar3 = ycxVar.ea;
        if (thxVar3 instanceof htf) {
            jwVar.ycx(((htf) thxVar3).getVideoController());
        }
        jwVar.ycx(ycxVar.jc);
        thxVar2.setClickCreativeListener(jwVar);
        if (ycxVar.fby) {
            return;
        }
        fbyVarYcx.setNeedCheckingShow(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zb(boolean z, tn tnVar) {
        try {
            if (z) {
                this.ul = System.currentTimeMillis();
            } else {
                if (this.ul <= 0 || this.ea == null) {
                    return;
                }
                String strValueOf = String.valueOf(System.currentTimeMillis() - this.ul);
                this.ul = 0L;
                com.bytedance.sdk.openadsdk.dj.sya.ycx(strValueOf, tnVar, this.sya, this.ea.getAdShowTime());
            }
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V7CybDbl7wphaxVifAg==", "ee8jmwauSNOPR/ZZ", "Ses9mhGoXs6OTthKqh6jPUjNJZQNu2zDoU7kVYMG", 537);
            com.bytedance.sdk.component.utils.htf.sya("PAGBannerAdImpl", e.getMessage());
        }
    }

    public void dj() {
        zb(this.dj);
        this.ul = 0L;
    }

    public void fby() {
        dj djVar = this.ycx;
        if (djVar instanceof sya) {
            ((sya) djVar).zb();
        }
    }

    public void jw() {
        dj djVar = this.ycx;
        if (djVar instanceof sya) {
            ((sya) djVar).ycx();
        }
    }

    public void lt() {
        this.wie = 1;
        this.ycx.dj();
    }

    public void lud() {
        this.ul = System.currentTimeMillis();
    }

    public com.bytedance.sdk.openadsdk.uh.sya.ycx sya() {
        dj djVar = this.ycx;
        if (djVar instanceof sya) {
            return ((sya) djVar).getVideoModel();
        }
        return null;
    }

    public void ul() {
        if (this.ycx != null) {
            try {
                lt();
                this.ycx.removeOnAttachStateChangeListener(this.pmi);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V7CybDbl7wphaxVifAg==", "ee8jmwauSNOPR/ZZ", "X+s+gRGzcA==", 586);
            }
        }
    }

    public boolean zb() {
        return this.ycx instanceof sya;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zb(tn tnVar) {
        if (this.ul <= 0 || tnVar == null) {
            return;
        }
        try {
            if (this.ea != null) {
                String strValueOf = String.valueOf(System.currentTimeMillis() - this.ul);
                this.ul = 0L;
                com.bytedance.sdk.openadsdk.dj.sya.ycx(strValueOf, tnVar, this.sya, this.ea.getAdShowTime());
            }
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V7CybDbl7wphaxVifAg==", "ee8jmwauSNOPR/ZZ", "Ses9mhGoSMOzQthKuBitLQ==", 552);
            com.bytedance.sdk.component.utils.htf.sya("PAGBannerAdImpl", e.getMessage());
        }
    }

    public void ycx(int i2) {
        dj djVar = this.ycx;
        if (djVar != null) {
            djVar.setCurrentIndex(i2);
        }
    }

    public void ycx(PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback) {
        fby fbyVar = new fby(pAGBannerAdInteractionCallback);
        this.lud = fbyVar;
        this.ycx.setExpressInteractionListener(fbyVar);
    }

    public void ycx(PAGBannerAdInteractionListener pAGBannerAdInteractionListener) {
        fby fbyVar = new fby(pAGBannerAdInteractionListener);
        this.lud = fbyVar;
        this.ycx.setExpressInteractionListener(fbyVar);
    }

    public View ycx() {
        com.bytedance.sdk.openadsdk.utils.zb.ycx(this.dj);
        IPBroadcastReceiver.zb(this.lt, this.dj);
        return this.ycx;
    }

    private void ycx(Context context, tn tnVar, AdSlot adSlot) {
        if (tnVar.ci() != null) {
            sya syaVar = new sya(context, tnVar, adSlot, this.xkz);
            this.ycx = syaVar;
            syaVar.addOnAttachStateChangeListener(this.pmi);
        } else {
            dj djVar = new dj(context, tnVar, adSlot, this.xkz);
            this.ycx = djVar;
            djVar.addOnAttachStateChangeListener(this.pmi);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(boolean z, tn tnVar) {
        if (z && this.dj.mqm() && !this.dj.bhi()) {
            this.dj.ul(true);
            tn tnVar2 = this.dj;
            com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar2, this.sya, tnVar2.wqq());
        }
        yzp.zb(new C0092ycx(z, tnVar, this), 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(View view, thx thxVar, tn tnVar, String str, ul.ycx ycxVar) {
        com.bytedance.sdk.openadsdk.core.jc.zb().ycx(str, ycxVar);
        this.ul = System.currentTimeMillis();
        try {
            JSONObject jSONObject = new JSONObject();
            if (thxVar != null) {
                jSONObject.put("dynamic_show_type", thxVar.getDynamicShowType());
                thxVar.ycx(jSONObject, tnVar);
            }
            if (view != null) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put(TJAdUnitConstants.String.WIDTH, view.getWidth());
                    jSONObject2.put(TJAdUnitConstants.String.HEIGHT, view.getHeight());
                    jSONObject2.put("alpha", view.getAlpha());
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V7CybDbl7wphaxVifAg==", "ee8jmwauSNOPR/ZZ", "VOAenQyrT9KO", 188);
                }
                jSONObject.put("root_view", jSONObject2.toString());
            }
            com.bytedance.sdk.openadsdk.dj.sya.ycx(tnVar, this.sya, jSONObject, (JSONObject) null);
            com.bytedance.sdk.openadsdk.oty.ycx.sya.ycx(tnVar);
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V7CybDbl7wphaxVifAg==", "ee8jmwauSNOPR/ZZ", "VOAenQyrT9KO", 194);
            com.bytedance.sdk.component.utils.htf.sya("PAGBannerAdImpl", "onShowFun json error");
        }
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.lud;
        if (pAGBannerAdWrapperListener != null) {
            pAGBannerAdWrapperListener.onAdShow(view, tnVar.liq());
        }
        if (tnVar.rt()) {
            oby.ycx(tnVar, view);
        }
    }

    private com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya ycx(tn tnVar) {
        if (tnVar.liq() == 4) {
            return com.bytedance.sdk.openadsdk.thx.ycx.ycx.dj.ycx(this.lt, this.sya);
        }
        return null;
    }

    private com.bytedance.sdk.openadsdk.core.fby ycx(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return null;
        }
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            try {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt instanceof com.bytedance.sdk.openadsdk.core.fby) {
                    return (com.bytedance.sdk.openadsdk.core.fby) childAt;
                }
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V7CybDbl7wphaxVifAg==", "ee8jmwauSNOPR/ZZ", "XecjkSaxedOZfN5Ymw==", 568);
            }
        }
        return null;
    }

    public void ycx(final com.bytedance.sdk.openadsdk.ycx.ycx.zb zbVar) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.uh > 500) {
            this.uh = jCurrentTimeMillis;
            dj djVar = this.ycx;
            if (djVar instanceof sya) {
                djVar.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dj.ycx.8
                    @Override // java.lang.Runnable
                    public void run() {
                        ((sya) ycx.this.ycx).ycx(zbVar);
                    }
                }, 500L);
            }
        }
    }
}
