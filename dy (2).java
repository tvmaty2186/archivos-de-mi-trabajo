package com.bytedance.sdk.openadsdk.common;

import com.bytedance.sdk.openadsdk.core.model.av;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class dy {
    protected String dj;
    protected String lt;
    protected String lud;
    protected String sya;
    protected final com.bytedance.sdk.openadsdk.component.reward.ycx.zb ul;
    protected String zb;

    public dy(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        this.ul = zbVar;
        lud();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean fby() {
        if (!av.fby(this.ul.zb)) {
            return false;
        }
        this.ul.tn.jw();
        return true;
    }

    private boolean jw() {
        return !this.ul.zb.xym() && av.fby(this.ul.zb) && this.ul.rmf.fby().getVisibility() == 0;
    }

    private boolean lt() {
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.ul;
        return !zbVar.sg && zbVar.jw.get();
    }

    private void lud() {
        if (this.zb != null) {
            return;
        }
        try {
            this.zb = com.bytedance.sdk.component.utils.wwx.ycx(this.ul.oby, "tt_reward_msg");
            this.sya = com.bytedance.sdk.component.utils.wwx.ycx(this.ul.oby, "tt_msgPlayable");
            this.lt = com.bytedance.sdk.component.utils.wwx.ycx(this.ul.oby, "tt_negtiveBtnBtnText");
            this.dj = com.bytedance.sdk.component.utils.wwx.ycx(this.ul.oby, "tt_postiveBtnText");
            this.lud = com.bytedance.sdk.component.utils.wwx.ycx(this.ul.oby, "tt_postiveBtnTextPlayable");
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erSVU4A==", "aes6lBG4Xc6Qbt5cgB6nAF7iPZAR", "UuAkgTG5esiVWNRYuBS4PA==", 50);
            com.bytedance.sdk.component.utils.htf.sya("RewardTipDialogHelper", "init res text failed：" + th.getMessage());
        }
    }

    private void sya(final boolean z, final Runnable runnable) {
        zb(z);
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.ul;
        if (zbVar == null || zbVar.yzp.isFinishing() || this.ul.yzp.isDestroyed()) {
            com.bytedance.sdk.component.utils.htf.sya("RewardTipDialogHelper", "adContext or activity is null");
            return;
        }
        final com.bytedance.sdk.openadsdk.core.widget.zb zbVar2 = new com.bytedance.sdk.openadsdk.core.widget.zb(this.ul.yzp);
        com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar3 = this.ul.ur;
        if (zbVar3 == null) {
            com.bytedance.sdk.component.utils.htf.sya("RewardTipDialogHelper", "adContext or  adType == null");
            return;
        }
        zbVar3.ok = zbVar2;
        if (z) {
            zbVar2.ycx(this.sya).sya(this.lud).dj(this.lt);
        } else {
            zbVar2.ycx(this.zb).sya(this.dj).dj(this.lt);
        }
        com.bytedance.sdk.openadsdk.component.reward.view.jw jwVar = this.ul.dv;
        if (jwVar != null && jwVar.ycx() != null) {
            com.bytedance.sdk.openadsdk.core.widget.lud.ycx(zbVar2, this.ul.dv.ycx(), "reward_popup");
        }
        zbVar2.ycx(new com.bytedance.sdk.openadsdk.core.widget.zb.InterfaceC0123zb() { // from class: com.bytedance.sdk.openadsdk.common.dy.1
            @Override // com.bytedance.sdk.openadsdk.core.widget.zb.InterfaceC0123zb
            public void ycx() {
                dy.this.sya(z);
                zbVar2.dismiss();
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.zb.InterfaceC0123zb
            public void zb() {
                zbVar2.dismiss();
                dy.this.ycx(true);
                dy.this.ul.wie.set(false);
                dy.this.ul.tn.zb(Integer.MAX_VALUE);
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                boolean z2 = z;
                dy dyVar = dy.this;
                if (!z2) {
                    dyVar.dj();
                } else if (dyVar.ul.sg || !dyVar.fby()) {
                    dy.this.ul.hf.lt();
                    dy.this.sya();
                }
            }
        }).show();
    }

    private boolean ul() {
        return com.bytedance.sdk.openadsdk.core.pmi.dj().fby(String.valueOf(this.ul.lt));
    }

    private boolean zb(boolean z, boolean z2, Runnable runnable) {
        if ((z || !lt() || !fby()) && runnable == null) {
            if (z2) {
                sya();
                return true;
            }
            dj();
        }
        return false;
    }

    public void dj() {
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.ul;
        if (zbVar == null) {
            com.bytedance.sdk.component.utils.htf.sya("execSkipTaskBaseImpl adContext is null", new Object[0]);
            return;
        }
        com.bytedance.sdk.openadsdk.activity.single.fby fbyVar = zbVar.uu;
        if (fbyVar == null || !(fbyVar instanceof com.bytedance.sdk.openadsdk.activity.single.lud)) {
            zbVar.thx.xz();
            ycx.ycx(this.ul);
            ycx(this.ul);
        } else {
            if (((com.bytedance.sdk.openadsdk.activity.single.lud) fbyVar).fby()) {
                return;
            }
            sya();
        }
    }

    public abstract void sya();

    public abstract void ycx(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar);

    public abstract void ycx(boolean z);

    public abstract boolean ycx();

    public final boolean ycx(boolean z, boolean z2, Runnable runnable) {
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.ul;
        if (zbVar.uu instanceof com.bytedance.sdk.openadsdk.activity.single.lud) {
            if (!zbVar.dj || zb() || (this.ul.uu.nji() != null && this.ul.uu.nji().dy())) {
                return false;
            }
            if (!z2 && ycx()) {
                return false;
            }
            if (!ul()) {
                if (!z2) {
                    return false;
                }
                if (runnable == null && z) {
                    sya();
                    return true;
                }
            }
        } else {
            if (ycx(z2, runnable)) {
                return false;
            }
            if (!ul()) {
                return zb(z2, z, runnable);
            }
            if (zb()) {
                zb(z, runnable);
                return false;
            }
            if (jw()) {
                this.ul.tn.jw();
                return false;
            }
        }
        sya(z, runnable);
        return true;
    }

    public abstract boolean zb();

    private void zb(boolean z, Runnable runnable) {
        if (!(lt() && fby()) && runnable == null) {
            if (z) {
                sya();
            } else {
                dj();
            }
        }
    }

    private void zb(boolean z) {
        this.ul.thx.wwx();
        if (z) {
            this.ul.tn.lt();
        }
        this.ul.wie.set(true);
    }

    private boolean ycx(boolean z, Runnable runnable) {
        if (z || !ycx()) {
            return false;
        }
        if (!this.ul.sg) {
            if (lt()) {
                return fby();
            }
            return false;
        }
        if (runnable != null) {
            return true;
        }
        dj();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sya(boolean z) {
        this.ul.thx.thx();
        if (z) {
            this.ul.tn.ycx(1000);
        }
        this.ul.wie.set(false);
    }
}
