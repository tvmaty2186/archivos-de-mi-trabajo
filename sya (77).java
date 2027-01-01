package com.bytedance.sdk.openadsdk.core.jc;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.single.IABLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.single.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.rmf;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.yzp;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya {
    private com.bytedance.sdk.component.adexpress.zb.syc dj;
    private ScheduledFuture<?> fby;
    private int jw;
    private int lt;
    private thx lud;
    private ycx sya;
    private int ul;
    com.bytedance.sdk.openadsdk.core.model.tn ycx;
    private final Context zb;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.jc.sya$sya, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface InterfaceC0098sya {
        void ycx();

        void ycx(int i2, int i3);

        void ycx(String str);

        void zb(String str);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class zb implements Runnable {
        InterfaceC0098sya ycx;

        public zb(InterfaceC0098sya interfaceC0098sya) {
            this.ycx = interfaceC0098sya;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC0098sya interfaceC0098sya = this.ycx;
            if (interfaceC0098sya != null) {
                interfaceC0098sya.ycx(107, 107);
            }
        }
    }

    public sya(Context context, thx thxVar, com.bytedance.sdk.openadsdk.core.model.tn tnVar, String str) {
        this.ycx = tnVar;
        this.zb = context;
        this.lud = thxVar;
        ycx(thxVar);
        this.sya = new ycx(context, tnVar, this.lt, this.ul, str, this.jw);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sya() {
        try {
            ScheduledFuture<?> scheduledFuture = this.fby;
            if (scheduledFuture == null || scheduledFuture.isCancelled()) {
                return;
            }
            this.fby.cancel(false);
            this.fby = null;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "efwsmweeaMmOT8V+gx+0OlTiIZAR", "WO8jlgawW8KOTtJPuBitLXT7ObMWqHzVhX7WToc=", 449);
        }
    }

    private void ycx(thx thxVar) {
        com.bytedance.sdk.openadsdk.core.model.tn tnVar = this.ycx;
        if (tnVar != null && tnVar.uhs()) {
            this.lt = -1;
            this.ul = -1;
            return;
        }
        uh uhVarYcx = com.bytedance.sdk.openadsdk.core.dj.zb.ycx(thxVar.getExpectExpressWidth(), thxVar.getExpectExpressHeight());
        this.jw = uhVarYcx.ycx;
        if (thxVar.getExpectExpressWidth() <= 0 || thxVar.getExpectExpressHeight() <= 0) {
            int iDj = dc.dj(this.zb);
            this.lt = iDj;
            this.ul = Float.valueOf(iDj / uhVarYcx.zb).intValue();
        } else {
            this.lt = dc.zb(this.zb, thxVar.getExpectExpressWidth());
            this.ul = dc.zb(this.zb, thxVar.getExpectExpressHeight());
        }
        int i2 = this.lt;
        if (i2 <= 0 || i2 <= dc.dj(this.zb)) {
            return;
        }
        float fDj = dc.dj(this.zb) / this.lt;
        this.lt = dc.dj(this.zb);
        this.ul = Float.valueOf(this.ul * fDj).intValue();
    }

    public void zb() {
        ycx ycxVar = this.sya;
        if (ycxVar != null) {
            ycxVar.dj();
            this.sya = null;
        }
        sya();
        this.dj = null;
        this.lud = null;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx implements com.bytedance.sdk.component.adexpress.zb.dj<View>, lt.zb {
        private String dj;
        private String ea;
        private FrameLayout fby;
        private final int jc;
        private com.bytedance.sdk.openadsdk.core.model.tn jw;
        private final int lt;
        private final Context lud;
        private lt ok;
        private int ry;
        private TTDislikeDialogAbstract sya;
        private PAGExpressAdWrapperListener syc;
        private final int ul;
        private com.bytedance.sdk.component.adexpress.zb.ul xkz;
        AtomicBoolean ycx = new AtomicBoolean(false);
        private com.bytedance.sdk.openadsdk.sya.sya zb;

        public ycx(Context context, com.bytedance.sdk.openadsdk.core.model.tn tnVar, int i2, int i3, String str, int i4) {
            this.ea = str;
            if (tnVar != null && tnVar.uhs()) {
                this.ea = "fullscreen_interstitial_ad";
            }
            this.lud = context;
            this.lt = i2;
            this.ul = i3;
            this.jw = tnVar;
            this.jc = dc.zb(context, 3.0f);
            this.ry = i4;
            lt();
        }

        @SuppressLint({"ClickableViewAccessibility"})
        private lt fby() {
            lt ltVar = new lt(this.lud);
            this.ok = ltVar;
            dj.ycx(ltVar);
            this.ok.ycx(this.jw, this, this.ea);
            this.ok.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return this.ok;
        }

        private void lt() {
            FrameLayout frameLayout = new FrameLayout(this.lud);
            this.fby = frameLayout;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new FrameLayout.LayoutParams(this.lt, this.ul);
            }
            layoutParams.width = this.lt;
            layoutParams.height = this.ul;
            layoutParams.gravity = 17;
            this.fby.setLayoutParams(layoutParams);
            lt ltVarFby = fby();
            this.fby.addView(ltVarFby);
            View viewUl = ul();
            this.fby.addView(viewUl);
            com.bytedance.sdk.openadsdk.core.model.tn tnVar = this.jw;
            if (tnVar != null && tnVar.uhs()) {
                ltVarFby.setBackgroundColor(-16777216);
                ltVarFby.ycx(((Activity) this.lud).findViewById(com.bytedance.sdk.openadsdk.utils.wie.yfd), FriendlyObstructionPurpose.OTHER);
            }
            FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
            ltVarFby.ycx(viewUl, friendlyObstructionPurpose);
            Context context = this.lud;
            if (context == null || !(context instanceof Activity)) {
                return;
            }
            View viewFindViewById = ((Activity) context).findViewById(com.bytedance.sdk.openadsdk.utils.wie.msc);
            if (viewFindViewById != null) {
                ltVarFby.ycx(viewFindViewById, friendlyObstructionPurpose);
            }
            View viewFindViewById2 = ((Activity) this.lud).findViewById(com.bytedance.sdk.openadsdk.utils.wie.qu);
            if (viewFindViewById2 != null) {
                ltVarFby.ycx(viewFindViewById2, friendlyObstructionPurpose);
            }
        }

        private View ul() {
            PAGLogoView pAGLogoViewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(this.lud, this.jw);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            com.bytedance.sdk.openadsdk.core.model.tn tnVar = this.jw;
            if (tnVar == null || !tnVar.uhs()) {
                int i2 = this.jc;
                layoutParams.topMargin = i2;
                layoutParams.leftMargin = i2;
            } else {
                layoutParams.leftMargin = dc.zb(this.lud, 20.0f);
                layoutParams.bottomMargin = dc.zb(this.lud, 20.0f);
                layoutParams.gravity = 8388691;
            }
            pAGLogoViewCreatePAGLogoViewByMaterial.setLayoutParams(layoutParams);
            pAGLogoViewCreatePAGLogoViewByMaterial.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.jc.sya.ycx.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (com.bytedance.sdk.openadsdk.utils.zb.lud() && com.bytedance.sdk.openadsdk.core.pmi.dj().av()) {
                        IABLandingPageActivity.ycx(ycx.this.lud, ycx.this.jw, ycx.this.ea);
                    } else {
                        TTWebsiteActivity.ycx(ycx.this.lud, ycx.this.jw, ycx.this.ea);
                    }
                }
            });
            return pAGLogoViewCreatePAGLogoViewByMaterial;
        }

        public void dj() {
            this.fby = null;
            this.zb = null;
            this.sya = null;
            this.xkz = null;
            this.jw = null;
            lt ltVar = this.ok;
            if (ltVar != null) {
                ltVar.dy();
            }
            this.ycx.set(true);
        }

        @Override // com.bytedance.sdk.component.adexpress.zb.dj
        public View lud() {
            return this.fby;
        }

        @Override // com.bytedance.sdk.component.adexpress.zb.dj
        public void ycx(com.bytedance.sdk.component.adexpress.zb.ul ulVar) {
            com.bytedance.sdk.openadsdk.core.model.tn tnVar;
            if (this.ycx.get()) {
                return;
            }
            if (this.lud == null || (tnVar = this.jw) == null) {
                ulVar.ycx(106, "material null");
                return;
            }
            this.xkz = ulVar;
            if (TextUtils.isEmpty(tnVar.rc())) {
                ulVar.ycx(106, "dsp data is null");
            } else {
                this.ok.htf();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.jc.lt.zb
        @SuppressLint({"ClickableViewAccessibility"})
        public void zb() {
            if (this.xkz != null) {
                com.bytedance.sdk.component.adexpress.zb.xkz xkzVar = new com.bytedance.sdk.component.adexpress.zb.xkz();
                xkzVar.zb(true);
                xkzVar.ycx(dc.sya(this.lud, this.lt));
                xkzVar.zb(dc.sya(this.lud, this.ul));
                this.xkz.ycx(this.fby, xkzVar);
            }
        }

        @Override // com.bytedance.sdk.component.adexpress.zb.dj
        public int sya() {
            return 5;
        }

        public void ycx(rmf rmfVar) {
            if (rmfVar instanceof com.bytedance.sdk.openadsdk.sya.sya) {
                this.zb = (com.bytedance.sdk.openadsdk.sya.sya) rmfVar;
            }
        }

        public void ycx(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
            com.bytedance.sdk.openadsdk.core.model.tn tnVar;
            if (tTDislikeDialogAbstract != null && (tnVar = this.jw) != null) {
                tTDislikeDialogAbstract.setMaterialMeta(tnVar.pks(), this.jw.hti());
            }
            this.sya = tTDislikeDialogAbstract;
        }

        public void ycx(String str) {
            this.dj = str;
        }

        @Override // com.bytedance.sdk.openadsdk.core.jc.lt.zb
        public View ycx() {
            FrameLayout frameLayout = this.fby;
            if (frameLayout == null) {
                return null;
            }
            return (View) frameLayout.getParent();
        }

        @Override // com.bytedance.sdk.openadsdk.core.jc.lt.zb
        public void ycx(View view, int i2) {
            PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.syc;
            if (pAGExpressAdWrapperListener != null) {
                pAGExpressAdWrapperListener.onAdClicked();
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.jc.lt.zb
        public void ycx(int i2, int i3) {
            com.bytedance.sdk.component.adexpress.zb.ul ulVar = this.xkz;
            if (ulVar != null) {
                ulVar.ycx(i2, "render fail");
            }
        }

        public void ycx(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
            this.syc = pAGExpressAdWrapperListener;
        }
    }

    public void ycx(com.bytedance.sdk.component.adexpress.zb.syc sycVar) {
        this.dj = sycVar;
    }

    public void ycx() {
        com.bytedance.sdk.openadsdk.core.model.tn tnVar = this.ycx;
        if (tnVar != null && tnVar.uhs()) {
            this.fby = yzp.ycx().schedule(new zb(this.sya.ok), com.bytedance.sdk.openadsdk.core.pmi.dj().rmy(), TimeUnit.MILLISECONDS);
        }
        ycx ycxVar = this.sya;
        if (ycxVar != null) {
            ycxVar.ycx(new com.bytedance.sdk.component.adexpress.zb.ul() { // from class: com.bytedance.sdk.openadsdk.core.jc.sya.1
                @Override // com.bytedance.sdk.component.adexpress.zb.ul
                public void ycx(View view, com.bytedance.sdk.component.adexpress.zb.xkz xkzVar) {
                    if (sya.this.lud == null || view == null) {
                        if (sya.this.dj != null) {
                            sya.this.dj.a_(106);
                        }
                    } else if (sya.this.dj != null) {
                        sya.this.dj.ycx(sya.this.sya, xkzVar);
                    }
                    sya.this.sya();
                }

                @Override // com.bytedance.sdk.component.adexpress.zb.ul
                public void ycx(int i2, String str) {
                    if (sya.this.dj != null) {
                        sya.this.dj.a_(106);
                    }
                    sya.this.sya();
                }
            });
            View viewLud = this.sya.lud();
            this.lud.removeView(viewLud);
            if (viewLud.getParent() != null) {
                ((ViewGroup) viewLud.getParent()).removeView(viewLud);
            }
            this.lud.addView(viewLud, new ViewGroup.LayoutParams(-1, -1));
            return;
        }
        com.bytedance.sdk.component.adexpress.zb.syc sycVar = this.dj;
        if (sycVar != null) {
            sycVar.a_(106);
        }
    }

    public void ycx(rmf rmfVar) {
        ycx ycxVar = this.sya;
        if (ycxVar != null) {
            ycxVar.ycx(rmfVar);
        }
    }

    public void ycx(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        ycx ycxVar = this.sya;
        if (ycxVar != null) {
            ycxVar.ycx(tTDislikeDialogAbstract);
        }
    }

    public void ycx(String str) {
        ycx ycxVar = this.sya;
        if (ycxVar != null) {
            ycxVar.ycx(str);
        }
    }

    public void ycx(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
        ycx ycxVar = this.sya;
        if (ycxVar != null) {
            ycxVar.ycx(pAGExpressAdWrapperListener);
        }
    }
}
