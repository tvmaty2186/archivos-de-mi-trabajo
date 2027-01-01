package com.bytedance.sdk.openadsdk.component.reward.ycx;

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.kgy;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.tru;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class jc {
    protected boolean dy;
    protected final String ea;
    protected volatile boolean fby;

    @NonNull
    protected final tn jc;
    protected final Activity jw;
    protected final zb ok;
    protected com.bytedance.sdk.openadsdk.wwx.ycx.ycx pmi;
    protected boolean ry;
    private boolean sya;
    protected boolean syc;
    protected AtomicBoolean uh = new AtomicBoolean(false);
    protected FrameLayout wie;
    protected boolean xkz;
    private com.bytedance.sdk.openadsdk.core.widget.uh ycx;
    private com.bytedance.sdk.openadsdk.activity.single.dj.lt zb;

    public jc(zb zbVar) {
        this.ok = zbVar;
        this.jw = zbVar.yzp;
        this.ea = zbVar.lud;
        tn tnVar = zbVar.zb;
        this.jc = tnVar;
        this.xkz = av.lud(tnVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dj(boolean z) {
        com.bytedance.sdk.openadsdk.activity.single.zb zbVarNji;
        zb zbVar = this.ok;
        if (!zbVar.sg) {
            if (this instanceof fby) {
                ycx(0L);
            } else {
                com.bytedance.sdk.openadsdk.activity.single.dj.lt ltVar = this.zb;
                if (ltVar != null) {
                    ltVar.sya();
                }
            }
            this.sya = false;
            return;
        }
        com.bytedance.sdk.openadsdk.activity.single.fby fbyVar = zbVar.uu;
        if (fbyVar == null || (zbVarNji = fbyVar.nji()) == null) {
            return;
        }
        if (z) {
            zbVarNji.av();
        }
        zbVarNji.ycx(1);
    }

    private void dy() {
        if (this.ok.zb.qlw()) {
            com.bytedance.sdk.openadsdk.core.widget.uh uhVar = new com.bytedance.sdk.openadsdk.core.widget.uh(this.ok, new com.bytedance.sdk.openadsdk.core.widget.uh.ycx() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.jc.1
                @Override // com.bytedance.sdk.openadsdk.core.widget.uh.ycx
                public int dj() {
                    jc jcVar = jc.this;
                    return jcVar.ok.sg ? jcVar.ok() : jcVar.fby();
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.uh.ycx
                public void lt() {
                    jc.this.dj(false);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.uh.ycx
                public void lud() {
                    jc.this.wie();
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.uh.ycx
                public void sya() {
                    com.bytedance.sdk.openadsdk.activity.single.fby fbyVar;
                    com.bytedance.sdk.openadsdk.activity.single.zb zbVarNji;
                    kgy kgyVarUl = jc.this.pmi.ul();
                    if (kgyVarUl != null) {
                        kgyVarUl.ycx("popupDidShow", (JSONObject) null);
                    }
                    zb zbVar = jc.this.ok;
                    if (!zbVar.sg || (fbyVar = zbVar.uu) == null || (zbVarNji = fbyVar.nji()) == null) {
                        return;
                    }
                    zbVarNji.rmf();
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.uh.ycx
                public void ycx() {
                    jc.this.ok.dwi.ycx("skipToNextAd", (JSONObject) null);
                }

                @Override // com.bytedance.sdk.openadsdk.core.widget.uh.ycx
                public void zb() {
                    kgy kgyVarUl = jc.this.pmi.ul();
                    if (kgyVarUl != null) {
                        kgyVarUl.ycx("popupDidDismiss", (JSONObject) null);
                    }
                    jc.this.dj(true);
                }
            });
            this.ycx = uhVar;
            uhVar.ycx(this.ok.ifb);
            kgy kgyVarUl = this.pmi.ul();
            if (kgyVarUl != null) {
                kgyVarUl.ycx(new tru() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.jc.2
                    @Override // com.bytedance.sdk.openadsdk.core.tru
                    public void o_() {
                        if (jc.this.ycx != null) {
                            jc.this.ycx.ycx(jc.this.ok.yzp);
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.tru
                    public void p_() {
                        if (jc.this.ycx != null) {
                            jc.this.ycx.p_();
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.tru
                    public int q_() {
                        jc jcVar = jc.this;
                        return jcVar.ok.sg ? jcVar.ok() : jcVar.fby();
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.tru
                    public void r_() {
                        jc.this.wie();
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.tru
                    public void s_() {
                        jc.this.dj(false);
                    }

                    @Override // com.bytedance.sdk.openadsdk.core.tru
                    public void t_() {
                    }
                });
            }
        }
    }

    private void pmi() {
        int iGxx = this.jc.gxx();
        if (iGxx == -1) {
            if (!av.ul(this.jc)) {
                this.ok.dy.set(true);
                this.ok.ur.ry();
                return;
            }
            com.bytedance.sdk.openadsdk.wwx.ycx.ycx ycxVar = this.pmi;
            if (ycxVar == null || !ycxVar.lud()) {
                this.ok.ur.thx();
                return;
            } else {
                this.ok.dy.set(true);
                this.ok.ur.ry();
                return;
            }
        }
        if (iGxx >= 0) {
            this.ok.xz.dj(false);
            if (!av.ul(this.jc)) {
                com.bytedance.sdk.openadsdk.activity.single.dj.lt ltVar = new com.bytedance.sdk.openadsdk.activity.single.dj.lt(iGxx) { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.jc.6
                    @Override // com.bytedance.sdk.openadsdk.activity.single.dj.lt
                    public void ycx() {
                        jc.this.ok.nji.sendEmptyMessage(600);
                    }
                };
                this.zb = ltVar;
                ltVar.lud();
                return;
            }
            com.bytedance.sdk.openadsdk.wwx.ycx.ycx ycxVar2 = this.pmi;
            if (ycxVar2 == null || !ycxVar2.lud()) {
                com.bytedance.sdk.openadsdk.activity.single.dj.lt ltVar2 = new com.bytedance.sdk.openadsdk.activity.single.dj.lt(iGxx) { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.jc.5
                    @Override // com.bytedance.sdk.openadsdk.activity.single.dj.lt
                    public void ycx() {
                        jc.this.ok.nji.sendEmptyMessage(1);
                    }
                };
                this.zb = ltVar2;
                ltVar2.lud();
            } else {
                com.bytedance.sdk.openadsdk.activity.single.dj.lt ltVar3 = new com.bytedance.sdk.openadsdk.activity.single.dj.lt(iGxx) { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.jc.4
                    @Override // com.bytedance.sdk.openadsdk.activity.single.dj.lt
                    public void ycx() {
                        jc.this.ok.nji.sendEmptyMessage(600);
                    }
                };
                this.zb = ltVar3;
                ltVar3.lud();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wie() {
        com.bytedance.sdk.openadsdk.activity.single.zb zbVarNji;
        zb zbVar = this.ok;
        if (zbVar.sg) {
            com.bytedance.sdk.openadsdk.activity.single.fby fbyVar = zbVar.uu;
            if (fbyVar == null || (zbVarNji = fbyVar.nji()) == null) {
                return;
            }
            zbVarNji.ycx(2);
            return;
        }
        if (this instanceof fby) {
            jw();
        } else {
            com.bytedance.sdk.openadsdk.activity.single.dj.lt ltVar = this.zb;
            if (ltVar != null) {
                ltVar.zb();
            }
        }
        this.sya = true;
    }

    public boolean ea() {
        return !this.sya;
    }

    public int fby() {
        com.bytedance.sdk.openadsdk.activity.single.dj.lt ltVar = this.zb;
        if (ltVar != null) {
            return (int) (ltVar.lt() / 1000);
        }
        return 0;
    }

    public boolean jc() {
        return false;
    }

    public void jw() {
        com.bytedance.sdk.openadsdk.activity.single.dj.lt ltVar = this.zb;
        if (ltVar != null) {
            ltVar.zb();
        }
    }

    public void lt() {
        if (this.xkz && !this.dy) {
            this.dy = true;
            com.bytedance.sdk.openadsdk.wwx.ycx.ycx ycxVar = this.pmi;
            if (ycxVar != null) {
                ycxVar.dj();
            }
            FrameLayout frameLayout = this.wie;
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
            com.bytedance.sdk.openadsdk.core.widget.uh uhVar = this.ycx;
            if (uhVar != null) {
                uhVar.fby();
                this.ycx = null;
            }
            com.bytedance.sdk.openadsdk.activity.single.dj.lt ltVar = this.zb;
            if (ltVar != null) {
                ltVar.dj();
                this.zb = null;
            }
        }
    }

    public void lud() {
        if (!this.xkz || this.uh.get()) {
            return;
        }
        com.bytedance.sdk.openadsdk.wwx.ycx.ycx ycxVar = this.pmi;
        if (ycxVar != null) {
            ycxVar.sya();
        }
        com.bytedance.sdk.openadsdk.activity.single.dj.lt ltVar = this.zb;
        if (ltVar != null) {
            ltVar.zb();
        }
    }

    public int ok() {
        com.bytedance.sdk.openadsdk.activity.single.zb zbVarNji;
        com.bytedance.sdk.openadsdk.activity.single.fby fbyVar = this.ok.uu;
        if (fbyVar == null || (zbVarNji = fbyVar.nji()) == null) {
            return 0;
        }
        return zbVarNji.aeu();
    }

    public boolean ry() {
        return this.fby;
    }

    public void sya() {
        if (this.xkz) {
            this.fby = true;
            sya(this.ok.yi);
            this.pmi.ycx();
            pmi();
            if (av.fby(this.jc)) {
                this.ok.rmf.lt();
            }
        }
    }

    public boolean syc() {
        com.bytedance.sdk.openadsdk.core.widget.uh uhVar = this.ycx;
        if (uhVar != null) {
            return uhVar.jw();
        }
        return false;
    }

    public int ul() {
        return 0;
    }

    public void xkz() {
        if (!this.uh.compareAndSet(false, true)) {
            this.ok.rmf.ul();
            return;
        }
        com.bytedance.sdk.openadsdk.wwx.ycx.ycx ycxVar = this.pmi;
        if (ycxVar != null) {
            ycxVar.ycx(true);
        }
        this.ok.rmf.ul(true);
        zb zbVar = this.ok;
        zbVar.rmy.ycx(true, zbVar.ur);
        boolean zLud = this.ok.rmy.lud();
        zb zbVar2 = this.ok;
        if (zLud) {
            com.bytedance.sdk.openadsdk.utils.xkz xkzVar = zbVar2.giw;
            if (xkzVar != null) {
                xkzVar.ycx(zbVar2, zbVar2.ul);
                return;
            }
            return;
        }
        zbVar2.rmf.ycx(zbVar2.yi, true);
        this.ok.rmf.sya(true);
        this.ok.rmf.zb(true);
        this.ok.nji.removeMessages(600);
    }

    public void ycx(boolean z) {
        FrameLayout frameLayout = this.wie;
        if (frameLayout != null) {
            zb zbVar = this.ok;
            Context context = zbVar.oby;
            tn tnVar = this.jc;
            int i2 = zbVar.bba;
            com.bytedance.sdk.openadsdk.activity.single.fby fbyVar = zbVar.uu;
            com.bytedance.sdk.openadsdk.wwx.ycx.ycx ycxVar = new com.bytedance.sdk.openadsdk.wwx.ycx.ycx(context, tnVar, i2, z, frameLayout, false, fbyVar != null ? fbyVar.oby() : 0);
            this.pmi = ycxVar;
            ycxVar.ycx(this.ok.dwi);
            this.pmi.ycx(true, zb());
        }
    }

    public void zb(boolean z) {
        if (this.xkz) {
            zb zbVar = this.ok;
            if (zbVar.dc) {
                this.wie = (FrameLayout) zbVar.ifb.findViewById(com.bytedance.sdk.openadsdk.utils.wie.rdj);
                ycx(z);
                dy();
            }
        }
    }

    public com.bytedance.sdk.openadsdk.ry.ul zb() {
        return new com.bytedance.sdk.openadsdk.ry.ul() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.jc.3
            @Override // com.bytedance.sdk.openadsdk.ry.ul
            public void ycx() {
                jc.this.ok.dwi.zb(false);
            }
        };
    }

    public void sya(boolean z) {
        if (this.xkz && this.pmi != null && this.fby) {
            this.pmi.ycx(z);
        }
    }

    public void dj() {
        if (!this.xkz || this.uh.get()) {
            return;
        }
        com.bytedance.sdk.openadsdk.wwx.ycx.ycx ycxVar = this.pmi;
        if (ycxVar != null) {
            ycxVar.zb();
        }
        if (this.zb == null || !ea()) {
            return;
        }
        this.zb.sya();
    }

    public void ycx() {
        if (this.xkz && !this.ry) {
            this.ry = true;
        }
    }

    public void ycx(int i2) {
    }

    public void ycx(long j) {
        com.bytedance.sdk.openadsdk.activity.single.dj.lt ltVar = this.zb;
        if (ltVar != null) {
            ltVar.sya();
        }
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.sya.lud ludVar) {
        com.bytedance.sdk.openadsdk.wwx.ycx.ycx ycxVar;
        if (this.xkz && (ycxVar = this.pmi) != null) {
            ycxVar.ycx(ludVar);
        }
    }
}
