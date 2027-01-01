package com.bytedance.sdk.openadsdk.activity.single;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.dy;
import com.bytedance.sdk.openadsdk.core.bhi;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.htf;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.dj.jc;
import com.bytedance.sdk.openadsdk.dj.lud.zb.syc;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class TTFullScreenVideoActivity extends TTBaseVideoActivity {
    private static com.bytedance.sdk.openadsdk.ycx.sya.zb syc;
    private boolean dy;
    private com.bytedance.sdk.openadsdk.ycx.sya.zb xkz;

    /* JADX INFO: Access modifiers changed from: private */
    public void oby() {
        toString();
        com.bytedance.sdk.openadsdk.ycx.sya.zb zbVar = this.xkz;
        if (zbVar != null) {
            zbVar.onAdClicked();
        }
    }

    private void sya(int i2) {
        ((TTBaseVideoActivity) this).zb.xz.ycx(null, String.format(wwx.ycx(pmi.ycx(), "tt_skip_ad_time_text"), Integer.valueOf(i2)));
    }

    private boolean zb(tn tnVar) {
        if (tnVar == null) {
            return false;
        }
        return pmi.dj().thx(String.valueOf(((TTBaseVideoActivity) this).zb.lt));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public void dv() {
        final View viewJc = ((TTBaseVideoActivity) this).zb.kgy.jc();
        if (viewJc != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTFullScreenVideoActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.rmf.htf() && ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.jw.get()) {
                        boolean zRy = ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.aeu.ry();
                        ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.rmf.lt(zRy);
                        ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.kgy.ul(8);
                        View view2 = viewJc;
                        if (view2 instanceof com.bytedance.sdk.openadsdk.core.lt.dj) {
                            ((com.bytedance.sdk.openadsdk.core.lt.dj) view2).setImageResource(wwx.dj(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.oby, "tt_close_btn"));
                        }
                        ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.nji.sendEmptyMessageDelayed(600, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                        if (!tn.sya(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.zb)) {
                            return;
                        }
                        if (tn.sya(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.zb) && zRy) {
                            return;
                        }
                    }
                    ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.rmf.thx();
                    ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.aeu.ea();
                    ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.hf.lt();
                    TTFullScreenVideoActivity.this.finish();
                }
            };
            viewJc.setOnClickListener(onClickListener);
            viewJc.setTag(viewJc.getId(), onClickListener);
        }
        ((TTBaseVideoActivity) this).zb.xz.ycx(new com.bytedance.sdk.openadsdk.component.reward.top.zb() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTFullScreenVideoActivity.3
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.zb
            public void sya(View view) {
                View view2 = viewJc;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            /* JADX WARN: Code duplicated, block: B:25:0x00f1  */
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.zb
            public void ycx(View view) {
                com.bytedance.sdk.openadsdk.core.model.dj djVarQye;
                com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx;
                if (av.lt(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.zb) || (av.lud(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.zb) && ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.tn.dj(com.bytedance.sdk.openadsdk.component.reward.ycx.jw.zb))) {
                    if (av.fby(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.zb)) {
                        ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.tn.jw();
                        return;
                    }
                    View view2 = viewJc;
                    if (view2 != null) {
                        view2.performClick();
                        return;
                    } else {
                        TTFullScreenVideoActivity.this.finish();
                        return;
                    }
                }
                if (htf.ycx(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.zb) && !((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.ry.get()) {
                    TTFullScreenVideoActivity.this.finish();
                    return;
                }
                syc.ycx ycxVar = new syc.ycx();
                ycxVar.zb(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.thx.ry());
                ycxVar.dj(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.thx.hf());
                ycxVar.sya(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.thx.wie());
                ycxVar.sya(3);
                ycxVar.dj(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.thx.oty());
                ycxVar.ycx(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.thx.zb());
                com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.ycx(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.thx.fby(), ycxVar, ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.thx.lud());
                bhi.sya(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.lt);
                ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.thx.ycx("skip", false);
                ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.xz.dj(false);
                com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb;
                if (zbVar.sya) {
                    boolean zSya = htf.sya(zbVar.zb);
                    TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                    if (zSya) {
                        com.bytedance.sdk.openadsdk.component.reward.view.sya syaVarYcx = ((TTBaseVideoActivity) tTFullScreenVideoActivity).zb.dv.ycx();
                        if (syaVarYcx == null || syaVarYcx.dj != 0) {
                            TTFullScreenVideoActivity.this.ycx(true, 4);
                        } else {
                            TTFullScreenVideoActivity.this.finish();
                        }
                    } else {
                        tTFullScreenVideoActivity.ycx(true, 4);
                    }
                } else {
                    TTFullScreenVideoActivity.this.finish();
                }
                tn tnVar = ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.zb;
                if (tnVar != null && (djVarQye = tnVar.qye()) != null && (djVarYcx = djVarQye.ycx()) != null) {
                    djVarYcx.lt(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.thx.ry());
                    djVarYcx.lud(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.thx.ry());
                }
                com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.zb, 5);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.zb
            public void zb(View view) {
                TTFullScreenVideoActivity tTFullScreenVideoActivity = TTFullScreenVideoActivity.this;
                ((TTBaseVideoActivity) tTFullScreenVideoActivity).zb.bhi.ycx(((TTBaseVideoActivity) tTFullScreenVideoActivity).sya);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.zb
            public void dj(View view) {
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.zb
            public void ycx(View view, String str) {
                com.bytedance.sdk.openadsdk.core.model.dj djVarQye;
                com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx;
                com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb;
                boolean z = !zbVar.yi;
                zbVar.yi = z;
                zbVar.thx.ycx(z, str);
                if (!av.dy(((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.zb) || ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.jw.get()) {
                    com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb;
                    zbVar2.rmf.lud(zbVar2.yi);
                    com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar3 = ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb;
                    zbVar3.tn.zb(zbVar3.yi);
                    tn tnVar = ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb.zb;
                    if (tnVar == null || (djVarQye = tnVar.qye()) == null || (djVarYcx = djVarQye.ycx()) == null) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar4 = ((TTBaseVideoActivity) TTFullScreenVideoActivity.this).zb;
                    if (zbVar4.yi) {
                        djVarYcx.fby(zbVar4.thx.ry());
                    } else {
                        djVarYcx.jw(zbVar4.thx.ry());
                    }
                }
            }
        });
    }

    public void finalize() throws Throwable {
        super.finalize();
        if (this.jc) {
            return;
        }
        syc = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void finish() {
        if (((TTBaseVideoActivity) this).zb != null) {
            com.bytedance.sdk.openadsdk.lt.zb.ycx().ycx("videoForceBreak", ((TTBaseVideoActivity) this).zb.zb);
        }
        try {
            ul();
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oLgA+wWsSST9JTuhikLVTPLoEKqmDTmQ==", "XecjnBC0", 423);
        }
        super.finish();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public boolean hf() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public dy jw() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = ((TTBaseVideoActivity) this).zb;
        if (zbVar == null || tn.lud(zbVar.zb)) {
            return;
        }
        com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb zbVarCi = ((TTBaseVideoActivity) this).zb.zb.ci();
        if (zbVarCi == null) {
            com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb zbVar2 = new com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb();
            zbVar2.ycx(10.0d);
            ((TTBaseVideoActivity) this).zb.zb.ycx(zbVar2);
        } else if (zbVarCi.lt() <= 0.0d) {
            zbVarCi.ycx(10.0d);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ul();
        ycx(isFinishing(), isChangingConfigurations());
        if (this.jc) {
            return;
        }
        this.xkz = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (!this.jc) {
            syc = this.xkz;
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = ((TTBaseVideoActivity) this).zb;
        if (zbVar == null || !zb(zbVar.zb) || ycx(((TTBaseVideoActivity) this).zb.zb)) {
            return;
        }
        if (this.dy) {
            this.dy = false;
            finish();
        } else if (((TTBaseVideoActivity) this).zb.rmf.hf()) {
            finish();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public boolean oty() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void rmy() {
        if (((TTBaseVideoActivity) this).zb.zb.oq() != 100.0f) {
            this.dy = true;
        }
        oby();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public void ry() {
        if (tn.lud(((TTBaseVideoActivity) this).zb.zb)) {
            ((TTBaseVideoActivity) this).zb.xz.ycx(null, TTAdDislikeToast.getSkipText());
        } else {
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = ((TTBaseVideoActivity) this).zb;
            if (zbVar.sya) {
                ((TTBaseVideoActivity) this).zb.xz.ycx(null, TTAdDislikeToast.getSkipText());
            } else {
                zbVar.xz.ycx(null, "X");
            }
        }
        ((TTBaseVideoActivity) this).zb.xz.lud(true);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public void thx() {
        com.bytedance.sdk.openadsdk.component.reward.view.sya syaVarYcx;
        super.thx();
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = ((TTBaseVideoActivity) this).zb;
        if (zbVar == null || (syaVarYcx = zbVar.dv.ycx()) == null) {
            return;
        }
        syaVarYcx.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.lt() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTFullScreenVideoActivity.1
            @Override // com.bytedance.sdk.openadsdk.core.widget.lt
            public void ycx() {
                TTFullScreenVideoActivity.this.oby();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public void uh() {
        com.bytedance.sdk.openadsdk.ycx.sya.zb zbVar = this.xkz;
        if (zbVar != null) {
            zbVar.ycx();
        } else {
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = ((TTBaseVideoActivity) this).zb;
            jc.ycx(zbVar2 != null ? zbVar2.zb : null, "show", 0);
        }
        if (tru()) {
            ((TTBaseVideoActivity) this).zb.dv.ry();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void ui() {
        oby();
        ((TTBaseVideoActivity) this).zb.zb.goq();
        ((TTBaseVideoActivity) this).zb.zb.dj(true);
        if (((TTBaseVideoActivity) this).zb.jw.get() || !tn.lud(((TTBaseVideoActivity) this).zb.zb)) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = ((TTBaseVideoActivity) this).zb;
        tn tnVar = zbVar.zb;
        com.bytedance.sdk.openadsdk.dj.sya.zb(tnVar, zbVar.lud, tnVar.eu());
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public FrameLayout xz() {
        return ((TTBaseVideoActivity) this).zb.kgy.lt();
    }

    public void ycx(int i2) {
        int iJvd = ((TTBaseVideoActivity) this).zb.zb.jvd();
        if (!pmi.dj().lt(String.valueOf(((TTBaseVideoActivity) this).zb.lt)) || (!tn.lud(((TTBaseVideoActivity) this).zb.zb) && !((TTBaseVideoActivity) this).zb.sya)) {
            if (i2 >= iJvd) {
                com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = ((TTBaseVideoActivity) this).zb;
                if (!zbVar.lv) {
                    zbVar.ycx(true);
                }
                ry();
                return;
            }
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = ((TTBaseVideoActivity) this).zb;
        if (!zbVar2.lv) {
            zbVar2.ycx(true);
        }
        if (i2 > iJvd) {
            ry();
        } else {
            sya(iJvd - i2);
            ((TTBaseVideoActivity) this).zb.xz.lud(false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void kgy() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public void lt() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void zb(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void zb(int i2) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public void sya() {
        toString();
        com.bytedance.sdk.openadsdk.ycx.sya.zb zbVar = this.xkz;
        if (zbVar != null) {
            zbVar.zb();
        } else {
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = ((TTBaseVideoActivity) this).zb;
            jc.ycx(zbVar2 != null ? zbVar2.zb : null, "close", 0);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public void ycx(@NonNull Intent intent) {
        super.ycx(intent);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void ycx(Bundle bundle) {
        if (this.jc) {
            super.ycx(bundle);
            this.xkz = (com.bytedance.sdk.openadsdk.ycx.sya.zb) com.bytedance.sdk.openadsdk.core.av.ycx().ycx(this.kgy, com.bytedance.sdk.openadsdk.ycx.sya.zb.class);
            return;
        }
        com.bytedance.sdk.openadsdk.ycx.sya.zb zbVarSya = com.bytedance.sdk.openadsdk.core.av.ycx().sya();
        this.xkz = zbVarSya;
        if (zbVarSya != null || bundle == null) {
            return;
        }
        this.xkz = syc;
        syc = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public void ycx(long j, long j2) {
        ycx((int) (j / 1000));
        int i2 = this.lud;
        if (i2 >= 0) {
            ((TTBaseVideoActivity) this).zb.xz.ycx(String.valueOf(i2), null);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void ycx(String str, JSONObject jSONObject) {
    }

    private boolean ycx(tn tnVar) {
        return tnVar == null || tnVar.oq() == 100.0f;
    }
}
