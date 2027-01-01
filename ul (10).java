package com.bytedance.sdk.openadsdk.activity.single;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.dy;
import com.bytedance.sdk.openadsdk.component.reward.view.ea;
import com.bytedance.sdk.openadsdk.core.bhi;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.htf;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.dj.lud.zb.syc;
import com.facebook.AccessToken;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ul extends ycx {
    private static String dv;
    private static String htf;
    private static String thx;
    private static String tn;
    private static String wwx;
    private int oty;

    public ul(zb zbVar, tn tnVar, int i2, int i3, boolean z) {
        super(zbVar, tnVar, i2, i3, z);
        this.oty = -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x008a  */
    public void ur() {
        com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx;
        this.jw.thx.xz();
        syc.ycx ycxVar = new syc.ycx();
        ycxVar.zb(this.jw.thx.ry());
        ycxVar.dj(this.jw.thx.hf());
        ycxVar.sya(this.jw.thx.wie());
        ycxVar.sya(3);
        ycxVar.dj(this.jw.thx.oty());
        ycxVar.ycx(this.jw.thx.zb());
        com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.ycx(this.jw.thx.fby(), ycxVar, this.jw.thx.lud());
        bhi.sya(this.jw.lt);
        this.jw.thx.ycx("skip", false);
        if (this.jw.sya) {
            ycx(true, 4);
            if (htf.ycx(this.jw.zb) && !this.jw.ry.get()) {
                sz();
            }
        } else {
            sz();
        }
        com.bytedance.sdk.openadsdk.core.model.dj djVarQye = this.jw.zb.qye();
        if (djVarQye != null && (djVarYcx = djVarQye.ycx()) != null) {
            long jRy = this.jw.thx.ry();
            djVarYcx.lt(jRy);
            djVarYcx.lud(jRy);
        }
        com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(this.jw.zb, 5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ycx(final boolean z, boolean z2, final Runnable runnable) {
        if (!z2 && this.ul.ok() && runnable != null) {
            return false;
        }
        if (!pmi.dj().fby(String.valueOf(this.jw.lt))) {
            if (runnable == null) {
                if (z) {
                    sz();
                    return false;
                }
                ur();
            }
            return false;
        }
        if (this.ul.dy()) {
            if (runnable == null) {
                if (z) {
                    sz();
                    return false;
                }
                ur();
            }
            return false;
        }
        this.jw.wie.set(true);
        this.jw.thx.wwx();
        if (z) {
            this.jw.tn.lt();
        }
        final com.bytedance.sdk.openadsdk.core.widget.zb zbVar = new com.bytedance.sdk.openadsdk.core.widget.zb(dc());
        ((ycx) this).zb.ok = zbVar;
        if (z) {
            zbVar.ycx(htf).sya(thx).dj(wwx);
        } else {
            zbVar.ycx(tn).sya(dv).dj(wwx);
        }
        com.bytedance.sdk.openadsdk.component.reward.view.jw jwVar = this.jw.dv;
        if (jwVar != null && jwVar.ycx() != null) {
            com.bytedance.sdk.openadsdk.core.widget.lud.ycx(zbVar, this.jw.dv.ycx(), "reward_popup");
        }
        ((ycx) this).zb.ok.ycx(new com.bytedance.sdk.openadsdk.core.widget.zb.InterfaceC0123zb() { // from class: com.bytedance.sdk.openadsdk.activity.single.ul.3
            @Override // com.bytedance.sdk.openadsdk.core.widget.zb.InterfaceC0123zb
            public void ycx() {
                ul.this.jw.thx.thx();
                if (z) {
                    ul.this.jw.tn.ycx(1000);
                }
                zbVar.dismiss();
                ul.this.jw.wie.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.zb.InterfaceC0123zb
            public void zb() {
                zbVar.dismiss();
                ul.this.ul.zb(true);
                ul.this.jw.wie.set(false);
                ul.this.jw.tn.zb(Integer.MAX_VALUE);
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                boolean z3 = z;
                ul ulVar = ul.this;
                if (!z3) {
                    ulVar.ur();
                } else {
                    ulVar.jw.hf.lt();
                    ul.this.sz();
                }
            }
        }).show();
        return true;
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
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.ul.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (ul.this.jw.rmf.htf() && ul.this.jw.jw.get()) {
                        boolean zRy = ul.this.jw.aeu.ry();
                        ul.this.jw.rmf.lt(zRy);
                        ul.this.jw.kgy.ul(8);
                        ul.this.jw.nji.sendEmptyMessageDelayed(600, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                        if (!tn.sya(ul.this.jw.zb)) {
                            return;
                        }
                        if (tn.sya(ul.this.jw.zb) && zRy) {
                            return;
                        }
                    }
                    ul.this.jw.rmf.thx();
                    ul.this.jw.aeu.ea();
                    ul.this.jw.hf.lt();
                    boolean zDj = av.dj(ul.this.jw.zb);
                    ul ulVar = ul.this;
                    if (zDj) {
                        ulVar.ycx(true, true, (Runnable) null);
                    } else {
                        ulVar.sz();
                    }
                }
            };
            viewJc.setOnClickListener(onClickListener);
            viewJc.setTag(viewJc.getId(), onClickListener);
        }
        this.jw.xz.ycx(new com.bytedance.sdk.openadsdk.component.reward.top.zb() { // from class: com.bytedance.sdk.openadsdk.activity.single.ul.2
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.zb
            public void dj(View view) {
                ul ulVar = ul.this;
                ulVar.zb(ulVar.jw);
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
                ul ulVar = ul.this;
                ulVar.ycx(av.sya(ulVar.jw.zb), false, (Runnable) null);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.zb
            public void zb(View view) {
                ul.this.f_();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.zb
            public void ycx(View view, String str) {
                ul.this.ycx(str);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public boolean d_() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public String e_() {
        return "rewarded_video";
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

    @Override // com.bytedance.sdk.openadsdk.activity.single.ycx, com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void wie() {
        bba();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.ycx
    public void zb() {
        this.jw.xz.ycx(null, TTAdDislikeToast.getSkipText());
        this.jw.xz.lud(true);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby, com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void zb(int i2) {
        if (i2 == 10000) {
            bba();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.ycx, com.bytedance.sdk.openadsdk.activity.single.fby
    public void ycx(Activity activity, zb.lud ludVar) {
        zb zbVar;
        super.ycx(activity, ludVar);
        if (com.bytedance.sdk.component.utils.zb.ycx(activity)) {
            return;
        }
        Intent intent = activity.getIntent();
        this.syc = intent.getStringExtra("media_extra");
        this.xkz = intent.getStringExtra(AccessToken.USER_ID_KEY);
        try {
            if (tn == null) {
                tn = wwx.ycx(this.jw.oby, "tt_reward_msg");
                htf = wwx.ycx(this.jw.oby, "tt_msgPlayable");
                wwx = wwx.ycx(this.jw.oby, "tt_negtiveBtnBtnText");
                dv = wwx.ycx(this.jw.oby, "tt_postiveBtnText");
                thx = wwx.ycx(this.jw.oby, "tt_postiveBtnTextPlayable");
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "aes6lBG4SMOzSdJTiQ==", "VOAMgRe9as8=", 81);
            com.bytedance.sdk.component.utils.htf.sya("TTAD.RewardAdScene", th.getMessage());
        }
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = this.jw;
        if (zbVar2 == null || (zbVar = this.ul) == null) {
            return;
        }
        zbVar2.xf = zbVar.ycx;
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
        StringBuilder sb = new StringBuilder("will set is Mute ");
        sb.append(this.jw.yi);
        sb.append(" mLastVolume=");
        sb.append(this.jw.av.ycx());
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

    @Override // com.bytedance.sdk.openadsdk.activity.single.ycx, com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void ycx(final String str, final JSONObject jSONObject) {
        if ("skipToNextAd".equals(str) && this.jw.uu != null && this.ul.dv() == null) {
            zb zbVar = this.ul;
            if (zbVar != null && zbVar.zb()) {
                dy dyVar = this.uh;
                if (dyVar != null && dyVar.ycx(av.sya(this.jw.zb), false, new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.single.ul.4
                    @Override // java.lang.Runnable
                    public void run() {
                        ul.super.ycx(str, jSONObject);
                    }
                })) {
                    return;
                }
            } else if (ycx(av.sya(this.jw.zb), false, new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.single.ul.5
                @Override // java.lang.Runnable
                public void run() {
                    ul.super.ycx(str, jSONObject);
                }
            })) {
                return;
            }
        }
        super.ycx(str, jSONObject);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public void ycx(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        if (zbVar.sya) {
            ycx(true, 4);
            if (htf.ycx(zbVar.zb) && !zbVar.ry.get()) {
                sz();
            }
        } else {
            sz();
        }
        com.bytedance.sdk.openadsdk.common.ycx.zb(zbVar);
    }
}
