package com.bytedance.sdk.openadsdk.activity.single;

import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.component.reward.view.ea;
import com.bytedance.sdk.openadsdk.core.bhi;
import com.bytedance.sdk.openadsdk.core.model.htf;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.dj.lud.zb.syc;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lt extends ycx {
    private boolean htf;

    public lt(zb zbVar, tn tnVar, int i2, int i3, boolean z) {
        super(zbVar, tnVar, i2, i3, z);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public void b_() {
        zb zbVar = this.ul;
        if (zbVar != null && zbVar.zb()) {
            super.b_();
            return;
        }
        final View viewJc = this.jw.kgy.jc();
        if (viewJc != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.lt.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (lt.this.jw.rmf.htf() && lt.this.jw.jw.get()) {
                        boolean zRy = lt.this.jw.aeu.ry();
                        lt.this.jw.rmf.lt(zRy);
                        lt.this.jw.kgy.ul(8);
                        lt.this.jw.nji.sendEmptyMessageDelayed(600, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                        if (!tn.sya(lt.this.jw.zb)) {
                            return;
                        }
                        if (tn.sya(lt.this.jw.zb) && zRy) {
                            return;
                        }
                    }
                    lt.this.jw.rmf.thx();
                    lt.this.jw.aeu.ea();
                    lt.this.jw.hf.lt();
                    lt.this.sz();
                }
            };
            viewJc.setOnClickListener(onClickListener);
            viewJc.setTag(viewJc.getId(), onClickListener);
        }
        this.jw.xz.ycx(new com.bytedance.sdk.openadsdk.component.reward.top.zb() { // from class: com.bytedance.sdk.openadsdk.activity.single.lt.2
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.zb
            public void dj(View view) {
                lt ltVar = lt.this;
                ltVar.zb(ltVar.jw);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.zb
            public void sya(View view) {
                View view2 = viewJc;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.zb
            public void ycx(View view) {
                com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx;
                if (htf.ycx(lt.this.jw.zb) && !lt.this.jw.ry.get()) {
                    lt.this.sz();
                    return;
                }
                lt.this.jw.thx.xz();
                syc.ycx ycxVar = new syc.ycx();
                ycxVar.zb(lt.this.jw.thx.ry());
                ycxVar.dj(lt.this.jw.thx.hf());
                ycxVar.sya(lt.this.jw.thx.wie());
                ycxVar.sya(3);
                ycxVar.dj(lt.this.jw.thx.oty());
                ycxVar.ycx(lt.this.jw.thx.zb());
                com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.ycx(lt.this.jw.thx.fby(), ycxVar, lt.this.jw.thx.lud());
                bhi.sya(lt.this.jw.lt);
                lt.this.jw.thx.ycx("skip", false);
                lt.this.jw.xz.dj(false);
                lt ltVar = lt.this;
                if (ltVar.jw.sya) {
                    ltVar.ycx(true, 4);
                } else {
                    ltVar.sz();
                }
                tn tnVar = lt.this.jw.zb;
                if (tnVar != null && tnVar.qye() != null) {
                    com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = lt.this.jw;
                    if (zbVar2.thx != null && (djVarYcx = zbVar2.zb.qye().ycx()) != null) {
                        djVarYcx.lt(lt.this.jw.thx.ry());
                        djVarYcx.lud(lt.this.jw.thx.ry());
                    }
                }
                com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(lt.this.jw.zb, 5);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.zb
            public void zb(View view) {
                lt.this.f_();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.zb
            public void ycx(View view, String str) {
                lt.this.ycx(str);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public boolean c_() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public boolean d_() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.ycx, com.bytedance.sdk.openadsdk.activity.single.fby
    public void dj() {
        super.dj();
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.jw;
        if (zbVar == null || !zb(zbVar.zb) || ycx(this.jw.zb)) {
            return;
        }
        if (this.htf) {
            this.htf = false;
            sz();
        } else if (this.jw.rmf.hf()) {
            sz();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public String e_() {
        return "fullscreen_interstitial_ad";
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public void f_() {
        this.jw.bhi.ycx(((ycx) this).zb);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public boolean g_() {
        return this.jw.yi;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public void ifb() {
        super.ifb();
        this.lud = false;
        this.jw.dv.zb(false);
        this.jw.thx.yi();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby, com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void rmy() {
        if (this.jw.zb.oq() != 100.0f) {
            this.htf = true;
        }
        super.rmy();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.ycx
    public FrameLayout ul() {
        ea eaVar;
        com.bytedance.sdk.openadsdk.component.reward.view.jw jwVar;
        boolean zLt = this.lt.lt();
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.jw;
        if (zLt) {
            if (zbVar == null || (jwVar = zbVar.dv) == null) {
                return null;
            }
            return jwVar.zb();
        }
        if (zbVar == null || (eaVar = zbVar.kgy) == null) {
            return null;
        }
        return eaVar.lt();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public void ycx(String str) {
        com.bytedance.sdk.openadsdk.core.model.dj djVarQye;
        com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx;
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.jw;
        zbVar.yi = !zbVar.yi;
        com.bytedance.sdk.openadsdk.component.reward.view.jw jwVar = zbVar.dv;
        if (jwVar != null && jwVar.ycx() != null) {
            this.jw.dv.ycx().setSoundMute(this.jw.yi);
        }
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = this.jw;
        zbVar2.thx.ycx(zbVar2.yi, str);
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar3 = this.jw;
        zbVar3.rmf.lud(zbVar3.yi);
        tn tnVar = this.jw.zb;
        if (tnVar == null || (djVarQye = tnVar.qye()) == null || (djVarYcx = djVarQye.ycx()) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar4 = this.jw;
        if (zbVar4.yi) {
            djVarYcx.fby(zbVar4.thx.ry());
        } else {
            djVarYcx.jw(zbVar4.thx.ry());
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.bytedance.sdk.openadsdk.activity.single.ycx
    public void zb() {
        if (tn.lud(this.jw.zb)) {
            this.jw.xz.ycx(null, TTAdDislikeToast.getSkipText());
        } else {
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.jw;
            if (zbVar.sya) {
                this.jw.xz.ycx(null, TTAdDislikeToast.getSkipText());
            } else {
                zbVar.xz.ycx(null, "X");
            }
        }
        this.jw.xz.lud(true);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby, com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void kgy() {
    }

    private boolean zb(tn tnVar) {
        if (tnVar == null) {
            return false;
        }
        return pmi.dj().thx(String.valueOf(this.jw.lt));
    }

    private boolean ycx(tn tnVar) {
        return tnVar == null || tnVar.oq() == 100.0f;
    }
}
