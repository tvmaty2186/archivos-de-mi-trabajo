package com.bytedance.sdk.openadsdk.activity.single;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.dy;
import com.bytedance.sdk.openadsdk.component.reward.ok;
import com.bytedance.sdk.openadsdk.core.bhi;
import com.bytedance.sdk.openadsdk.core.dv;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.htf;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.dj.jc;
import com.bytedance.sdk.openadsdk.dj.lud.zb.syc;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.tru;
import com.bytedance.sdk.openadsdk.utils.yzp;
import com.facebook.AccessToken;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class TTRewardVideoActivity extends TTBaseVideoActivity {
    private static com.bytedance.sdk.openadsdk.ycx.lud.ycx dv;
    private static String htf;
    private static String pmi;
    private static String thx;
    private static String uh;
    private static String wie;
    protected com.bytedance.sdk.openadsdk.ycx.lud.ycx dy;
    protected int syc;
    private String tn;
    private String wwx;
    protected int xkz;
    private final AtomicBoolean oty = new AtomicBoolean(false);
    private int hf = -1;

    /* JADX INFO: Access modifiers changed from: private */
    public void dc() {
        toString();
        com.bytedance.sdk.openadsdk.ycx.lud.ycx ycxVar = this.dy;
        if (ycxVar != null) {
            ycxVar.onAdClicked();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x00a1  */
    public void nji() {
        com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx;
        com.bytedance.sdk.openadsdk.component.reward.view.sya syaVarYcx;
        syc.ycx ycxVar = new syc.ycx();
        ycxVar.zb(((TTBaseVideoActivity) this).zb.thx.ry());
        ycxVar.dj(((TTBaseVideoActivity) this).zb.thx.hf());
        ycxVar.sya(((TTBaseVideoActivity) this).zb.thx.wie());
        ycxVar.sya(3);
        ycxVar.dj(((TTBaseVideoActivity) this).zb.thx.oty());
        ycxVar.ycx(((TTBaseVideoActivity) this).zb.thx.zb());
        com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.ycx(((TTBaseVideoActivity) this).zb.thx.fby(), ycxVar, ((TTBaseVideoActivity) this).zb.thx.lud());
        bhi.sya(((TTBaseVideoActivity) this).zb.lt);
        ((TTBaseVideoActivity) this).zb.thx.ycx("skip", false);
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = ((TTBaseVideoActivity) this).zb;
        if (zbVar.sya) {
            if (htf.sya(zbVar.zb) && (syaVarYcx = ((TTBaseVideoActivity) this).zb.dv.ycx()) != null && syaVarYcx.dj == 0) {
                finish();
            } else {
                ycx(true, 4);
            }
            if (htf.ycx(((TTBaseVideoActivity) this).zb.zb) && !((TTBaseVideoActivity) this).zb.ry.get()) {
                finish();
            }
        } else {
            finish();
        }
        com.bytedance.sdk.openadsdk.core.model.dj djVarQye = ((TTBaseVideoActivity) this).zb.zb.qye();
        if (djVarQye != null && (djVarYcx = djVarQye.ycx()) != null) {
            long jRy = ((TTBaseVideoActivity) this).zb.thx.ry();
            djVarYcx.lt(jRy);
            djVarYcx.lud(jRy);
        }
        com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(((TTBaseVideoActivity) this).zb.zb, 5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sya(final boolean z, boolean z2) {
        tn tnVar;
        com.bytedance.sdk.openadsdk.component.reward.view.jw jwVar;
        tn tnVar2;
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = ((TTBaseVideoActivity) this).zb;
        if (zbVar == null || (tnVar = zbVar.zb) == null) {
            return;
        }
        if (!z2 && tnVar.wie() && ((TTBaseVideoActivity) this).zb.jw.get() && av.fby(((TTBaseVideoActivity) this).zb.zb)) {
            ((TTBaseVideoActivity) this).zb.tn.jw();
            return;
        }
        if (!pmi.dj().fby(String.valueOf(((TTBaseVideoActivity) this).zb.lt))) {
            if (!z2 && ((TTBaseVideoActivity) this).zb.jw.get() && av.fby(((TTBaseVideoActivity) this).zb.zb)) {
                ((TTBaseVideoActivity) this).zb.tn.jw();
                return;
            } else if (z) {
                finish();
                return;
            } else {
                nji();
                return;
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = ((TTBaseVideoActivity) this).zb;
        if (zbVar2 != null && (tnVar2 = zbVar2.zb) != null && tnVar2.dc()) {
            if (((TTBaseVideoActivity) this).zb.jw.get() && av.fby(((TTBaseVideoActivity) this).zb.zb)) {
                ((TTBaseVideoActivity) this).zb.tn.jw();
                return;
            } else if (z) {
                finish();
                return;
            } else {
                nji();
                return;
            }
        }
        if (av.fby(((TTBaseVideoActivity) this).zb.zb) && ((TTBaseVideoActivity) this).zb.rmf.fby().getVisibility() == 0) {
            ((TTBaseVideoActivity) this).zb.tn.jw();
            return;
        }
        ((TTBaseVideoActivity) this).zb.wie.set(true);
        ((TTBaseVideoActivity) this).zb.thx.wwx();
        if (z) {
            ((TTBaseVideoActivity) this).zb.tn.lt();
        }
        final com.bytedance.sdk.openadsdk.core.widget.zb zbVar3 = new com.bytedance.sdk.openadsdk.core.widget.zb(this);
        ((TTBaseVideoActivity) this).sya.ok = zbVar3;
        if (z) {
            zbVar3.ycx(pmi).sya(thx).dj(uh);
        } else {
            zbVar3.ycx(wie).sya(htf).dj(uh);
        }
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar4 = ((TTBaseVideoActivity) this).zb;
        if (zbVar4 != null && (jwVar = zbVar4.dv) != null && jwVar.ycx() != null) {
            com.bytedance.sdk.openadsdk.core.widget.lud.ycx(zbVar3, ((TTBaseVideoActivity) this).zb.dv.ycx(), "reward_popup");
        }
        ((TTBaseVideoActivity) this).sya.ok.ycx(new com.bytedance.sdk.openadsdk.core.widget.zb.InterfaceC0123zb() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTRewardVideoActivity.6
            @Override // com.bytedance.sdk.openadsdk.core.widget.zb.InterfaceC0123zb
            public void ycx() {
                ((TTBaseVideoActivity) TTRewardVideoActivity.this).zb.thx.thx();
                if (z) {
                    ((TTBaseVideoActivity) TTRewardVideoActivity.this).zb.tn.ycx(1000);
                }
                zbVar3.dismiss();
                ((TTBaseVideoActivity) TTRewardVideoActivity.this).zb.wie.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.zb.InterfaceC0123zb
            public void zb() {
                zbVar3.dismiss();
                TTRewardVideoActivity.this.lud(true);
                ((TTBaseVideoActivity) TTRewardVideoActivity.this).zb.wie.set(false);
                ((TTBaseVideoActivity) TTRewardVideoActivity.this).zb.tn.zb(Integer.MAX_VALUE);
                if (!z || !av.lt(((TTBaseVideoActivity) TTRewardVideoActivity.this).zb.zb)) {
                    TTRewardVideoActivity.this.nji();
                    return;
                }
                boolean zFby = av.fby(((TTBaseVideoActivity) TTRewardVideoActivity.this).zb.zb);
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                if (zFby) {
                    ((TTBaseVideoActivity) tTRewardVideoActivity).zb.tn.jw();
                } else {
                    ((TTBaseVideoActivity) tTRewardVideoActivity).zb.hf.lt();
                    TTRewardVideoActivity.this.finish();
                }
            }
        }).show();
    }

    private JSONObject sz() {
        JSONObject jSONObject = new JSONObject();
        int iTru = (int) ((TTBaseVideoActivity) this).zb.thx.tru();
        try {
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put(CampaignEx.JSON_KEY_REWARD_NAME, ((TTBaseVideoActivity) this).zb.zb.sg());
            jSONObject.put(CampaignEx.JSON_KEY_REWARD_AMOUNT, ((TTBaseVideoActivity) this).zb.zb.bh());
            jSONObject.put("network", com.bytedance.sdk.component.utils.pmi.sya(getApplicationContext()));
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            int iRow = ((TTBaseVideoActivity) this).zb.zb.row();
            String strDj = "unKnow";
            if (iRow == 2) {
                strDj = oby.zb();
            } else if (iRow == 1) {
                strDj = oby.dj();
            }
            jSONObject.put("user_agent", strDj);
            JSONObject jSONObjectPu = ((TTBaseVideoActivity) this).zb.zb.pu();
            jSONObjectPu.put("gaid", com.bytedance.sdk.openadsdk.thx.ycx.zb.ycx.ycx().zb());
            jSONObject.put("extra", jSONObjectPu);
            jSONObject.put("media_extra", this.wwx);
            jSONObject.put("video_duration", ((TTBaseVideoActivity) this).zb.zb.ci().lt());
            jSONObject.put("play_start_ts", this.xkz);
            jSONObject.put("play_end_ts", this.syc);
            jSONObject.put("duration", iTru);
            jSONObject.put(AccessToken.USER_ID_KEY, this.tn);
            jSONObject.put("trans_id", tru.ycx().replace("-", ""));
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9ofkBS9e8O2Q9NYgzCjPFL4JIEa", "WfskmQeKbNWJTM5/gxW5", 701);
            com.bytedance.sdk.component.utils.htf.ycx("TTAD.RVA", "", th);
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public void aeu() {
        this.syc = (int) (System.currentTimeMillis() / 1000);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public void av() {
        oby();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public void dv() {
        final View viewJc = ((TTBaseVideoActivity) this).zb.kgy.jc();
        if (viewJc != null) {
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTRewardVideoActivity.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (((TTBaseVideoActivity) TTRewardVideoActivity.this).zb.rmf.htf() && ((TTBaseVideoActivity) TTRewardVideoActivity.this).zb.jw.get()) {
                        boolean zRy = ((TTBaseVideoActivity) TTRewardVideoActivity.this).zb.aeu.ry();
                        ((TTBaseVideoActivity) TTRewardVideoActivity.this).zb.rmf.lt(zRy);
                        ((TTBaseVideoActivity) TTRewardVideoActivity.this).zb.kgy.ul(8);
                        View view2 = viewJc;
                        if (view2 instanceof com.bytedance.sdk.openadsdk.core.lt.dj) {
                            ((com.bytedance.sdk.openadsdk.core.lt.dj) view2).setImageResource(wwx.dj(((TTBaseVideoActivity) TTRewardVideoActivity.this).zb.oby, "tt_close_btn"));
                        }
                        ((TTBaseVideoActivity) TTRewardVideoActivity.this).zb.nji.sendEmptyMessageDelayed(600, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                        if (!tn.sya(((TTBaseVideoActivity) TTRewardVideoActivity.this).zb.zb)) {
                            return;
                        }
                        if (tn.sya(((TTBaseVideoActivity) TTRewardVideoActivity.this).zb.zb) && zRy) {
                            return;
                        }
                    }
                    ((TTBaseVideoActivity) TTRewardVideoActivity.this).zb.rmf.thx();
                    ((TTBaseVideoActivity) TTRewardVideoActivity.this).zb.aeu.ea();
                    ((TTBaseVideoActivity) TTRewardVideoActivity.this).zb.hf.lt();
                    boolean zDj = av.dj(((TTBaseVideoActivity) TTRewardVideoActivity.this).zb.zb);
                    TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                    if (zDj) {
                        tTRewardVideoActivity.sya(true, true);
                    } else {
                        tTRewardVideoActivity.finish();
                    }
                }
            };
            viewJc.setOnClickListener(onClickListener);
            viewJc.setTag(viewJc.getId(), onClickListener);
        }
        ((TTBaseVideoActivity) this).zb.xz.ycx(new com.bytedance.sdk.openadsdk.component.reward.top.zb() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTRewardVideoActivity.5
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.zb
            public void sya(View view) {
                View view2 = viewJc;
                if (view2 != null) {
                    view2.performClick();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.zb
            public void ycx(View view, String str) {
                com.bytedance.sdk.openadsdk.core.model.dj djVarQye;
                com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx;
                com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = ((TTBaseVideoActivity) TTRewardVideoActivity.this).zb;
                zbVar.yi = !zbVar.yi;
                StringBuilder sb = new StringBuilder("will set is Mute ");
                sb.append(((TTBaseVideoActivity) TTRewardVideoActivity.this).zb.yi);
                sb.append(" mLastVolume=");
                sb.append(((TTBaseVideoActivity) TTRewardVideoActivity.this).zb.av.ycx());
                com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = ((TTBaseVideoActivity) TTRewardVideoActivity.this).zb;
                zbVar2.thx.ycx(zbVar2.yi, str);
                if (!av.dy(((TTBaseVideoActivity) TTRewardVideoActivity.this).zb.zb) || ((TTBaseVideoActivity) TTRewardVideoActivity.this).zb.jw.get()) {
                    com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar3 = ((TTBaseVideoActivity) TTRewardVideoActivity.this).zb;
                    zbVar3.rmf.lud(zbVar3.yi);
                    com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar4 = ((TTBaseVideoActivity) TTRewardVideoActivity.this).zb;
                    zbVar4.tn.zb(zbVar4.yi);
                    tn tnVar = ((TTBaseVideoActivity) TTRewardVideoActivity.this).zb.zb;
                    if (tnVar == null || (djVarQye = tnVar.qye()) == null || (djVarYcx = djVarQye.ycx()) == null) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar5 = ((TTBaseVideoActivity) TTRewardVideoActivity.this).zb;
                    if (zbVar5.yi) {
                        djVarYcx.fby(zbVar5.thx.ry());
                    } else {
                        djVarYcx.jw(zbVar5.thx.ry());
                    }
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.zb
            public void zb(View view) {
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                ((TTBaseVideoActivity) tTRewardVideoActivity).zb.bhi.ycx(((TTBaseVideoActivity) tTRewardVideoActivity).sya);
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.zb
            public void dj(View view) {
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.zb
            public void ycx(View view) {
                TTRewardVideoActivity tTRewardVideoActivity = TTRewardVideoActivity.this;
                tTRewardVideoActivity.sya(av.sya(((TTBaseVideoActivity) tTRewardVideoActivity).zb.zb), false);
            }
        });
    }

    public void finalize() throws Throwable {
        super.finalize();
        if (this.jc) {
            return;
        }
        dv = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void finish() {
        if (((TTBaseVideoActivity) this).zb != null) {
            com.bytedance.sdk.openadsdk.lt.zb.ycx().ycx("videoForceBreak", ((TTBaseVideoActivity) this).zb.zb);
        }
        ul();
        super.finish();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public boolean hf() {
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public dy jw() {
        return new dy(((TTBaseVideoActivity) this).zb) { // from class: com.bytedance.sdk.openadsdk.activity.single.TTRewardVideoActivity.2
            @Override // com.bytedance.sdk.openadsdk.common.dy
            public void sya() {
                TTRewardVideoActivity.this.finish();
            }

            @Override // com.bytedance.sdk.openadsdk.common.dy
            public boolean ycx() {
                tn tnVar;
                com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.ul;
                return (zbVar == null || (tnVar = zbVar.zb) == null || !tnVar.wie()) ? false : true;
            }

            @Override // com.bytedance.sdk.openadsdk.common.dy
            public boolean zb() {
                tn tnVar;
                com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.ul;
                return (zbVar == null || (tnVar = zbVar.zb) == null || !tnVar.dc()) ? false : true;
            }

            @Override // com.bytedance.sdk.openadsdk.common.dy
            public void ycx(boolean z) {
                TTRewardVideoActivity.this.lud(z);
            }

            @Override // com.bytedance.sdk.openadsdk.common.dy
            public void ycx(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
                com.bytedance.sdk.openadsdk.common.ycx.ycx(zbVar, new com.bytedance.sdk.openadsdk.common.ycx.zb() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTRewardVideoActivity.2.1
                    @Override // com.bytedance.sdk.openadsdk.common.ycx.zb
                    public void ycx(boolean z, int i2) {
                        TTRewardVideoActivity.this.ycx(z, i2);
                    }

                    @Override // com.bytedance.sdk.openadsdk.common.ycx.zb
                    public void ycx() {
                        TTRewardVideoActivity.this.finish();
                    }
                });
            }
        };
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void kgy() {
        ycx(2);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public void lt() {
        ok okVar;
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = ((TTBaseVideoActivity) this).zb;
        if (zbVar == null || (okVar = zbVar.xf) == null) {
            return;
        }
        okVar.dj();
    }

    public void lud(boolean z) {
        tn tnVar;
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = ((TTBaseVideoActivity) this).zb;
        if (zbVar == null || (tnVar = zbVar.zb) == null) {
            return;
        }
        tnVar.sya(z);
        ok.ycx(((TTBaseVideoActivity) this).zb.zb, false, 3);
    }

    public void oby() {
        ycx(0);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            if (wie == null) {
                wie = wwx.ycx(this, "tt_reward_msg");
                pmi = wwx.ycx(this, "tt_msgPlayable");
                uh = wwx.ycx(this, "tt_negtiveBtnBtnText");
                htf = wwx.ycx(this, "tt_postiveBtnText");
                thx = wwx.ycx(this, "tt_postiveBtnTextPlayable");
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9ofkBS9e8O2Q9NYgzCjPFL4JIEa", "VOAOhwa9fcI=", 136);
            com.bytedance.sdk.component.utils.htf.sya("TTAD.RVA", th.getMessage());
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
        this.dy = null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onPause() {
        ok okVar;
        super.onPause();
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = ((TTBaseVideoActivity) this).zb;
        if (zbVar == null || (okVar = zbVar.xf) == null) {
            return;
        }
        okVar.ycx();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    public void onResume() {
        ok okVar;
        super.onResume();
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = ((TTBaseVideoActivity) this).zb;
        if (zbVar == null || (okVar = zbVar.xf) == null) {
            return;
        }
        okVar.zb();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        if (!this.jc) {
            dv = this.dy;
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public boolean oty() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void rmy() {
        dc();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public void ry() {
        ((TTBaseVideoActivity) this).zb.xz.ycx(null, TTAdDislikeToast.getSkipText());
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
        syaVarYcx.setJsbLandingPageOpenListener(new com.bytedance.sdk.openadsdk.core.widget.lt() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTRewardVideoActivity.3
            @Override // com.bytedance.sdk.openadsdk.core.widget.lt
            public void ycx() {
                TTRewardVideoActivity.this.dc();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public void uh() {
        com.bytedance.sdk.openadsdk.ycx.lud.ycx ycxVar = this.dy;
        if (ycxVar != null) {
            ycxVar.ycx();
        } else {
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = ((TTBaseVideoActivity) this).zb;
            jc.ycx(zbVar != null ? zbVar.zb : null, "show", 0);
        }
        if (tru()) {
            ((TTBaseVideoActivity) this).zb.dv.ry();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void ui() {
        dc();
        ((TTBaseVideoActivity) this).zb.zb.goq();
        ((TTBaseVideoActivity) this).zb.zb.dj(true);
        if (((TTBaseVideoActivity) this).zb.jw.get() || !tn.lud(((TTBaseVideoActivity) this).zb.zb)) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = ((TTBaseVideoActivity) this).zb;
        tn tnVar = zbVar.zb;
        com.bytedance.sdk.openadsdk.dj.sya.zb(tnVar, zbVar.lud, tnVar.eu());
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void wie() {
        oby();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public FrameLayout xz() {
        return ((TTBaseVideoActivity) this).zb.kgy.lt();
    }

    public void ycx(final int i2) {
        tn tnVar;
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = ((TTBaseVideoActivity) this).zb;
        if (zbVar == null || (tnVar = zbVar.zb) == null || tnVar.dc() || ((TTBaseVideoActivity) this).zb.zb.wie()) {
            return;
        }
        ((TTBaseVideoActivity) this).zb.zb.jw(true);
        ok okVar = ((TTBaseVideoActivity) this).zb.xf;
        if (okVar != null) {
            okVar.sya();
        }
        if (pmi.dj().wie(String.valueOf(((TTBaseVideoActivity) this).zb.lt))) {
            ycx(true, ((TTBaseVideoActivity) this).zb.zb.bh(), ((TTBaseVideoActivity) this).zb.zb.sg(), 0, "", i2);
        } else {
            pmi.sya().ycx(sz(), new com.bytedance.sdk.openadsdk.core.tn.zb() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTRewardVideoActivity.8
                @Override // com.bytedance.sdk.openadsdk.core.tn.zb
                public void ycx(dv.zb zbVar2) {
                    boolean z = zbVar2.zb;
                    TTRewardVideoActivity.this.ycx(zbVar2.zb, zbVar2.sya.ycx(), zbVar2.sya.zb(), 0, "", i2);
                }

                @Override // com.bytedance.sdk.openadsdk.core.tn.zb
                public void ycx(int i3, String str) {
                    TTRewardVideoActivity.this.ycx(false, 0, "", i3, str, i2);
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void zb(boolean z) {
        if (z) {
            oby();
            return;
        }
        if ((1.0d - (((double) this.lud) / ((TTBaseVideoActivity) this).zb.thx.dwi())) * 100.0d >= pmi.dj().tru(String.valueOf(((TTBaseVideoActivity) this).zb.lt)).lt) {
            oby();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public void zb() {
        final tn tnVar;
        super.zb();
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = ((TTBaseVideoActivity) this).zb;
        if (zbVar == null || (tnVar = zbVar.zb) == null || tnVar.dc()) {
            return;
        }
        ((TTBaseVideoActivity) this).zb.xf = new ok(new ok.ycx() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTRewardVideoActivity.1
            @Override // com.bytedance.sdk.openadsdk.component.reward.ok.ycx
            public void ycx(int i2, boolean z) {
                if (tnVar.dc()) {
                    return;
                }
                if (z || !tnVar.wie()) {
                    TTRewardVideoActivity.this.ycx(i2);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public void zb(boolean z, boolean z2) {
        this.xkz = (int) (System.currentTimeMillis() / 1000);
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void zb(int i2) {
        if (i2 == 10000) {
            oby();
        }
    }

    public void zb(long j, long j2) {
        if (j2 <= 0) {
            return;
        }
        if (this.hf == -1) {
            this.hf = Math.min(100, ((TTBaseVideoActivity) this).zb.zb.bjp());
        }
        if (((j / 1000.0f) / j2) * 100.0f >= this.hf) {
            oby();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity, com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void ycx(Bundle bundle) {
        if (this.jc) {
            super.ycx(bundle);
            this.dy = (com.bytedance.sdk.openadsdk.ycx.lud.ycx) com.bytedance.sdk.openadsdk.core.av.ycx().ycx(this.kgy, com.bytedance.sdk.openadsdk.ycx.lud.ycx.class);
        } else {
            com.bytedance.sdk.openadsdk.ycx.lud.ycx ycxVarZb = com.bytedance.sdk.openadsdk.core.av.ycx().zb();
            this.dy = ycxVarZb;
            if (ycxVarZb == null && bundle != null) {
                this.dy = dv;
                dv = null;
            }
        }
        Log.e("TTAD.RVA", "initListener: listenerKey = " + this.kgy + ",mRewardAdInteractionListener = " + this.dy + ",savedInstanceState = " + bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public void ycx(@NonNull Intent intent) {
        super.ycx(intent);
        this.wwx = intent.getStringExtra("media_extra");
        this.tn = intent.getStringExtra(AccessToken.USER_ID_KEY);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public void ycx(long j, long j2) {
        int i2 = (int) (j / 1000);
        int iJxj = ((TTBaseVideoActivity) this).zb.zb.jxj();
        boolean z = iJxj >= 0;
        sya(j, j2);
        if (this.lud > 0) {
            ((TTBaseVideoActivity) this).zb.xz.dj(true);
            if (z && i2 >= iJxj) {
                ((TTBaseVideoActivity) this).zb.ycx(true);
                ((TTBaseVideoActivity) this).zb.xz.ycx(String.valueOf(this.lud), TTAdDislikeToast.getSkipText());
                ((TTBaseVideoActivity) this).zb.xz.lud(true);
                return;
            }
            ((TTBaseVideoActivity) this).zb.xz.ycx(String.valueOf(this.lud), null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(final boolean z, final int i2, final String str, final int i3, final String str2, final int i4) {
        toString();
        yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTRewardVideoActivity.7
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.ycx.lud.ycx ycxVar = TTRewardVideoActivity.this.dy;
                if (ycxVar != null) {
                    ycxVar.ycx(z, i2, str, i3, str2);
                    ok.ycx(((TTBaseVideoActivity) TTRewardVideoActivity.this).zb.zb, z, i4);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void ycx(String str, JSONObject jSONObject) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseVideoActivity
    public void sya() {
        com.bytedance.sdk.openadsdk.ycx.lud.ycx ycxVar = this.dy;
        if (ycxVar != null) {
            ycxVar.zb();
        } else {
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = ((TTBaseVideoActivity) this).zb;
            jc.ycx(zbVar != null ? zbVar.zb : null, "close", 0);
        }
    }

    public void sya(long j, long j2) {
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = ((TTBaseVideoActivity) this).zb;
        boolean z = false;
        if (zbVar != null) {
            if (zbVar.zb.bjp() >= 0 && ((TTBaseVideoActivity) this).zb.zb.vsb() >= 0) {
                z = true;
            }
            if (z) {
                j2 = ((TTBaseVideoActivity) this).zb.zb.vsb();
            }
        }
        long j3 = (((long) ((TTBaseVideoActivity) this).zb.rl) * 1000) + j;
        if (z) {
            zb(j3, j2);
            return;
        }
        if (this.hf == -1) {
            this.hf = pmi.dj().tru(String.valueOf(((TTBaseVideoActivity) this).zb.lt)).lt;
        }
        if (j2 <= 0) {
            return;
        }
        if (j2 >= 30000 && j3 >= 27000) {
            oby();
        } else if ((j3 * 100) / j2 >= this.hf) {
            oby();
        }
    }
}
