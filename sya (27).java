package com.bytedance.sdk.openadsdk.component.reward.sya.zb;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.activity.single.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.component.reward.ycx.syc;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya implements com.bytedance.sdk.openadsdk.component.reward.sya.ycx.sya {
    private ViewGroup dj;
    private com.bytedance.sdk.openadsdk.component.reward.sya.ycx.ycx fby;
    private PAGLogoView jw;
    private ViewGroup lud;
    private tn sya;
    private syc ul;
    private Activity ycx;
    private com.bytedance.sdk.openadsdk.component.reward.sya.ycx.zb zb;
    private AtomicBoolean lt = new AtomicBoolean(false);
    private AtomicBoolean jc = new AtomicBoolean(false);

    public sya(Activity activity, tn tnVar, ViewGroup viewGroup, ViewGroup viewGroup2, syc sycVar) {
        this.ycx = activity;
        this.sya = tnVar;
        this.lud = viewGroup2;
        this.dj = viewGroup;
        this.zb = new com.bytedance.sdk.openadsdk.component.reward.sya.ycx.zb(this.ycx, this.sya);
        this.ul = sycVar;
    }

    private void zb(final String str) {
        this.jw = PAGLogoView.createPAGLogoViewByMaterial(this.ycx, this.sya);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388691;
        layoutParams.leftMargin = dc.zb(this.ycx, 16.0f);
        layoutParams.bottomMargin = dc.zb(this.ycx, 21.0f);
        if (this.jw.getParent() != null) {
            ((ViewGroup) this.jw.getParent()).removeView(this.jw);
        }
        this.lud.addView(this.jw, layoutParams);
        this.jw.bringToFront();
        this.jw.setVisibility(8);
        this.jw.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.sya.zb.sya.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    TTWebsiteActivity.ycx(sya.this.ycx, sya.this.sya, str);
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCBK4hXfdjmAKyaMCFWA==", "buAkkxqQaMmEQ9lavBCnLXbvI5QEuXuD0Q==", "VOAOmQq/Yg==", Sdk.SDKError.Reason.TPAT_ERROR_VALUE);
                    htf.sya("UnifyLandingPage", th.getMessage());
                }
            }
        });
    }

    public void sya() {
        com.bytedance.sdk.openadsdk.component.reward.sya.ycx.zb zbVar = this.zb;
        if (zbVar != null) {
            zbVar.jw();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.sya.ycx.sya
    public void ycx(com.bytedance.sdk.openadsdk.component.reward.sya.ycx.dj djVar) {
        tn tnVar;
        if (djVar == null || this.zb == null || this.sya == null) {
            return;
        }
        int iYcx = djVar.ycx();
        com.bytedance.sdk.openadsdk.core.model.ycx ycxVarDj = this.sya.dj();
        if (iYcx > 0 && ycxVarDj != null && ycxVarDj.lud() != null && iYcx < ycxVarDj.lud().size() && (tnVar = ycxVarDj.lud().get(iYcx)) != null) {
            this.zb.ycx(tnVar);
            this.sya = tnVar;
        }
        System.currentTimeMillis();
        this.lt.set(true);
        this.zb.ycx(djVar);
        if (djVar.sya() == 1) {
            zb(djVar);
            return;
        }
        if (djVar.sya() == 2) {
            this.jc.set(true);
            if (this.zb.dj()) {
                this.zb.lud();
                if (this.zb.lt()) {
                    ycx();
                }
            } else {
                zb(djVar);
                this.zb.lud();
            }
            if (this.zb.getParent() != null) {
                ((ViewGroup) this.zb.getParent()).removeView(this.zb);
            }
            this.dj.addView(this.zb, new ViewGroup.LayoutParams(-1, -1));
        }
    }

    private void zb(com.bytedance.sdk.openadsdk.component.reward.sya.ycx.dj djVar) {
        zb(djVar.jc());
        this.zb.sya();
        com.bytedance.sdk.openadsdk.component.reward.sya.ycx.ycx ycxVar = new com.bytedance.sdk.openadsdk.component.reward.sya.ycx.ycx(djVar);
        this.fby = ycxVar;
        this.ul.ycx(ycxVar);
    }

    public void zb() {
        com.bytedance.sdk.openadsdk.component.reward.sya.ycx.zb zbVar = this.zb;
        if (zbVar != null) {
            zbVar.fby();
        }
    }

    public void ycx() {
        if (this.jw == null || !this.jc.get()) {
            return;
        }
        this.jw.setVisibility(0);
    }

    public void ycx(com.bytedance.sdk.openadsdk.component.reward.sya.ycx.lud ludVar) {
        com.bytedance.sdk.openadsdk.component.reward.sya.ycx.zb zbVar = this.zb;
        if (zbVar != null) {
            zbVar.setLoadStatusListener(ludVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.sya.ycx.sya
    public void ycx(String str) {
        com.bytedance.sdk.openadsdk.component.reward.sya.ycx.zb zbVar = this.zb;
        if (zbVar != null) {
            zbVar.ul();
            this.lt.set(false);
        }
        com.bytedance.sdk.openadsdk.component.reward.sya.ycx.ycx ycxVar = this.fby;
        if (ycxVar != null) {
            ycxVar.ycx(false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.sya.ycx.sya
    public void ycx(String str, boolean z) {
        com.bytedance.sdk.openadsdk.component.reward.sya.ycx.ycx ycxVar = this.fby;
        if (ycxVar != null) {
            ycxVar.ycx(z);
        }
    }
}
