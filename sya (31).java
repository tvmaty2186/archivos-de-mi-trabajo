package com.bytedance.sdk.openadsdk.component.reward.view;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.zb.xkz;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity;
import com.bytedance.sdk.openadsdk.api.reward.PAGRewardFullExpressAdListenerProxy;
import com.bytedance.sdk.openadsdk.core.jc.dy;
import com.bytedance.sdk.openadsdk.core.jc.pmi;
import com.bytedance.sdk.openadsdk.core.jc.thx;
import com.bytedance.sdk.openadsdk.core.jc.tru;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.dj.uh;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.yzp;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya extends thx {
    public static float ycx = 100.0f;
    public int dj;
    private float lt;
    private final com.bytedance.sdk.openadsdk.component.reward.ycx.zb lud;
    pmi sya;
    private com.bytedance.sdk.openadsdk.wwx.ycx.ycx ul;
    dy zb;

    public sya(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar, AdSlot adSlot, String str) {
        super(zbVar.yzp, zbVar.zb, adSlot, str, zbVar.yi, !zbVar.sg);
        this.dj = 1;
        this.lt = -1.0f;
        this.lud = zbVar;
        setVideoBusiness(zbVar.dwi);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dj(xkz xkzVar) {
        if (xkzVar == null) {
            return;
        }
        double dLt = xkzVar.lt();
        double dUl = xkzVar.ul();
        double dFby = xkzVar.fby();
        double dJw = xkzVar.jw();
        int iZb = dc.zb(this.jw, (float) dLt);
        int iZb2 = dc.zb(this.jw, (float) dUl);
        int iZb3 = dc.zb(this.jw, (float) dFby);
        int iZb4 = dc.zb(this.jw, (float) dJw);
        if ((dJw != 0.0d && dFby != 0.0d) || this.av.sya() == 7 || this.av.sya() == 10 || (this.av instanceof com.bytedance.sdk.openadsdk.core.ry.lt.dj)) {
            if ((this.av instanceof com.bytedance.sdk.openadsdk.core.ry.lt.dj) && (xkzVar instanceof com.bytedance.sdk.openadsdk.core.ry.lt.zb)) {
                FrameLayout frameLayoutWie = ((com.bytedance.sdk.openadsdk.core.ry.lt.zb) xkzVar).wie();
                if (frameLayoutWie != null) {
                    if (this.ry.getParent() != null) {
                        ((ViewGroup) this.ry.getParent()).removeView(this.ry);
                    }
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams.gravity = 17;
                    frameLayoutWie.addView(this.ry, layoutParams);
                    return;
                }
                return;
            }
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.ry.getLayoutParams();
            if (layoutParams2 == null) {
                layoutParams2 = new FrameLayout.LayoutParams(iZb3, iZb4);
            }
            layoutParams2.width = iZb3;
            layoutParams2.height = iZb4;
            layoutParams2.topMargin = iZb2;
            layoutParams2.leftMargin = iZb;
            layoutParams2.setMarginStart(iZb);
            layoutParams2.setMarginEnd(layoutParams2.rightMargin);
            this.ry.setLayoutParams(layoutParams2);
        }
    }

    private void sya(xkz xkzVar) {
        FrameLayout frameLayoutPmi;
        boolean z;
        try {
            if (!(xkzVar instanceof com.bytedance.sdk.openadsdk.core.ry.lt.zb) || (frameLayoutPmi = ((com.bytedance.sdk.openadsdk.core.ry.lt.zb) xkzVar).pmi()) == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.activity.single.fby fbyVar = this.lud.uu;
            boolean z2 = true;
            if (fbyVar == null || fbyVar.nji() == null) {
                z = false;
            } else {
                com.bytedance.sdk.openadsdk.activity.single.fby fbyVarJc = this.lud.uu.nji().jc();
                com.bytedance.sdk.openadsdk.activity.single.fby fbyVar2 = this.lud.uu;
                z = fbyVarJc == fbyVar2;
                if (!fbyVar2.nji().wwx() && z) {
                    z2 = false;
                }
            }
            boolean z3 = z2;
            com.bytedance.sdk.openadsdk.wwx.ycx.ycx ycxVar = new com.bytedance.sdk.openadsdk.wwx.ycx.ycx(this.jw, this.ok, this.lud.bba, z3, frameLayoutPmi);
            this.ul = ycxVar;
            ycxVar.ycx(this.lud.dwi);
            this.ul.ycx(false, (com.bytedance.sdk.openadsdk.ry.ul) null);
            this.ul.ycx();
            htf.ycx("TTAD.FRExpressView", "initPlayable success mute = " + this.lud.yi + ",isCurrentScene->" + z + ",isMute = " + z3);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCB6ktTA==", "ffshmTG5fsaSTvJFnAOlO0jYJJAU", "UuAkgTOwaN6BSNtY", 204);
        }
    }

    private void xkz() {
        setBackupListener(new com.bytedance.sdk.component.adexpress.zb.sya() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.sya.2
            @Override // com.bytedance.sdk.component.adexpress.zb.sya
            public boolean ycx(ViewGroup viewGroup, int i2) {
                try {
                    ((thx) viewGroup).wwx();
                    sya.this.sya = new pmi(viewGroup.getContext());
                    sya syaVar = sya.this;
                    syaVar.sya.ycx(((thx) syaVar).ok, (thx) viewGroup, sya.this.lud.ifb);
                    return true;
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCB6ktTA==", "ffshmTG5fsaSTvJFnAOlO0jYJJAU+Ds=", "Uv0YhgaeaMSLX8c=", 105);
                    return false;
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        com.bytedance.sdk.openadsdk.core.model.htf htfVar;
        ea eaVar = this.lud.kgy;
        if (eaVar != null && (htfVar = eaVar.dy) != null && htfVar.jc()) {
            int action = motionEvent.getAction();
            if (action == 0) {
                this.lt = motionEvent.getY();
            } else if (action == 1) {
            }
            if (dc.ycx(this.lt, motionEvent.getY(), this.jw)) {
                htfVar.zb(5);
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx
    public void ea() {
        super.ea();
        if (this.ul != null) {
            com.bytedance.sdk.openadsdk.activity.single.fby fbyVar = this.lud.uu;
            if (fbyVar != null && fbyVar.nji() != null) {
                this.ul.ycx(this.lud.uu.nji().wwx());
            }
            this.ul.zb();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx
    public void fby() {
        Context context = this.jw;
        if ((context instanceof TTBaseVideoActivity) && ((TTBaseVideoActivity) context).yzp()) {
            this.wie = new uh(19, this.jc, this.ok);
        } else {
            super.fby();
        }
    }

    public View getBackupContainerBackgroundView() {
        if (tn()) {
            return this.sya.getBackupContainerBackgroundView();
        }
        return null;
    }

    public FrameLayout getVideoFrameLayout() {
        return tn() ? this.sya.getVideoContainer() : this.ry;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx
    public boolean jc() {
        com.bytedance.sdk.openadsdk.activity.single.fby fbyVar = this.lud.uu;
        return fbyVar == null || !fbyVar.nji().oty();
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx
    public boolean jw() {
        com.bytedance.sdk.openadsdk.activity.single.fby fbyVar = this.lud.uu;
        if (fbyVar == null || !fbyVar.nji().oty()) {
            return true;
        }
        return this.lud.xym;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public void lt() {
        dy dyVar = this.zb;
        if (dyVar != null) {
            dyVar.lt();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public int lud() {
        dy dyVar = this.zb;
        if (dyVar == null) {
            return 0;
        }
        int iLud = dyVar.lud();
        ul(iLud);
        return iLud;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx
    public void ok() {
        super.ok();
        if (this.ul != null) {
            com.bytedance.sdk.openadsdk.activity.single.fby fbyVar = this.lud.uu;
            if (fbyVar != null && fbyVar.nji() != null) {
                this.ul.ycx(true);
            }
            this.ul.sya();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx
    public void ry() {
        try {
            com.bytedance.sdk.openadsdk.wwx.ycx.ycx ycxVar = this.ul;
            if (ycxVar != null) {
                ycxVar.dj();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCB6ktTA==", "ffshmTG5fsaSTvJFnAOlO0jYJJAU", "X+s+gRGzcA==", 216);
        }
        if (!oty() && (getExpressInteractionListener() instanceof PAGRewardFullExpressAdListenerProxy)) {
            ((PAGRewardFullExpressAdListenerProxy) getExpressInteractionListener()).triggerUnfinishedFail(this);
        }
        super.ry();
    }

    public void setExpressVideoListenerProxy(dy dyVar) {
        this.zb = dyVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.component.adexpress.dynamic.dj
    public void setSoundMute(boolean z) {
        super.setSoundMute(z);
        com.bytedance.sdk.openadsdk.wwx.ycx.ycx ycxVar = this.ul;
        if (ycxVar != null) {
            ycxVar.ycx(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx
    public void ul() {
        this.syc = true;
        this.ry = new FrameLayout(this.jw);
        if (!com.bytedance.sdk.openadsdk.core.ry.lt.ycx(this.ok) && !com.bytedance.sdk.openadsdk.core.ry.lt.zb(this.ok)) {
            addView(this.ry, new FrameLayout.LayoutParams(-1, -1));
        }
        super.ul();
        com.bytedance.sdk.component.jw.fby webView = getWebView();
        if (webView != null) {
            webView.setBackgroundColor(0);
        }
        xkz();
        setVideoFrameChangeListener(new com.bytedance.sdk.openadsdk.ry.fby() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.sya.1
            @Override // com.bytedance.sdk.openadsdk.ry.fby
            public void ycx(xkz xkzVar) {
                sya.this.ycx(xkzVar);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.component.adexpress.zb.syc
    public void ycx(com.bytedance.sdk.component.adexpress.zb.dj<? extends View> djVar, xkz xkzVar) {
        this.av = djVar;
        tn tnVar = this.ok;
        if (tnVar != null && tnVar.uhs()) {
            super.ycx(djVar, xkzVar);
            return;
        }
        if (djVar instanceof tru) {
            tru truVar = (tru) djVar;
            if (truVar.oty() != null) {
                truVar.oty().ycx((dy) this);
            }
        }
        if (xkzVar != null && xkzVar.sya()) {
            ycx(xkzVar);
            this.dj = djVar.sya();
            if ((this.av instanceof com.bytedance.sdk.openadsdk.core.ry.lt.dj) && av.sya(this.ok)) {
                sya(xkzVar);
            }
            if (djVar instanceof com.bytedance.sdk.openadsdk.core.ry.lt.ycx.lt) {
                this.lud.thx.lud(true);
            }
        }
        super.ycx(djVar, xkzVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public void zb() {
        dy dyVar = this.zb;
        if (dyVar != null) {
            dyVar.zb();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public boolean zb(JSONObject jSONObject) {
        return com.bytedance.sdk.openadsdk.component.reward.zb.ycx(this.lud);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public void zb(int i2) {
        dy dyVar = this.zb;
        if (dyVar != null) {
            dyVar.zb(i2);
        }
    }

    public void ycx(final xkz xkzVar) {
        if (xkzVar == null) {
            return;
        }
        yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.view.sya.3
            @Override // java.lang.Runnable
            public void run() {
                sya.this.dj(xkzVar);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public void ycx(String str, JSONObject jSONObject) {
        super.ycx(str, jSONObject);
        dy dyVar = this.zb;
        if (dyVar != null) {
            dyVar.ycx(str, jSONObject);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public void ycx(boolean z, String str) {
        dy dyVar = this.zb;
        if (dyVar != null) {
            dyVar.ycx(z, str);
        }
        setSoundMute(z);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public boolean ycx(JSONObject jSONObject) {
        Objects.toString(jSONObject);
        dy dyVar = this.zb;
        if (dyVar != null) {
            return dyVar.ycx(jSONObject);
        }
        return super.ycx(jSONObject);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public void ycx() {
        dy dyVar = this.zb;
        if (dyVar != null) {
            dyVar.ycx();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public void ycx(int i2) {
        dy dyVar = this.zb;
        if (dyVar != null) {
            dyVar.ycx(i2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public void ycx(int i2, xkz xkzVar) {
        dy dyVar = this.zb;
        if (dyVar != null) {
            dyVar.ycx(i2, xkzVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.component.adexpress.zb.fby
    public void ycx(View view, int i2, com.bytedance.sdk.component.adexpress.sya syaVar) {
        if (i2 != -1 && syaVar != null && i2 == 3) {
            lt();
        } else {
            super.ycx(view, i2, syaVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public void ycx(int i2, String str) {
        dy dyVar = this.zb;
        if (dyVar != null) {
            dyVar.ycx(i2, str);
        }
    }

    public void ycx(long j, long j2) {
        com.bytedance.sdk.component.adexpress.zb.dj<? extends View> djVar = this.av;
        if (djVar instanceof com.bytedance.sdk.openadsdk.core.ry.lt.dj) {
            ((com.bytedance.sdk.openadsdk.core.ry.lt.dj) djVar).ycx(j, j2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public long sya() {
        dy dyVar = this.zb;
        if (dyVar != null) {
            return dyVar.sya();
        }
        return 0L;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx
    public com.bytedance.sdk.openadsdk.oty.zb.lud.ycx sya(int i2) {
        com.bytedance.sdk.openadsdk.activity.single.fby fbyVar;
        com.bytedance.sdk.openadsdk.oty.zb.lud.ycx ycxVarSya = super.sya(i2);
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.lud;
        if (zbVar.sg && (fbyVar = zbVar.uu) != null) {
            ycxVarSya.zb = fbyVar.ea;
        }
        return ycxVarSya;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jc.thx, com.bytedance.sdk.openadsdk.core.jc.dy
    public long dj() {
        dy dyVar = this.zb;
        if (dyVar != null) {
            return dyVar.dj();
        }
        return 0L;
    }
}
