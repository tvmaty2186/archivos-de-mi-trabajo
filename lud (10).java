package com.bytedance.sdk.openadsdk.activity.single;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.tru;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.common.dy;
import com.bytedance.sdk.openadsdk.component.reward.ycx.ea;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.htf;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.facebook.AccessToken;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lud extends fby implements tru.ycx {
    private static String dj;
    private static String htf;
    private static String lud;
    private static String thx;
    private static String wwx;
    private boolean aeu;
    private JSONObject av;
    private long bhi;
    private int dv;
    private boolean hf;
    private zb.lud oty;
    private int rmf;

    @Nullable
    protected com.bytedance.sdk.openadsdk.component.reward.zb.zb sya;
    private Bundle tn;
    private boolean tru;
    public boolean ycx;
    protected final tru zb;

    public lud(zb zbVar, tn tnVar, int i2, int i3, boolean z, boolean z2, boolean z3) {
        super(zbVar, tnVar, i2, i3, z2);
        this.zb = new tru(Looper.getMainLooper(), this);
        this.dv = 0;
        this.aeu = true;
        this.dy = z;
        this.ry = zbVar.dj();
        this.ycx = z3;
        ycx(tnVar, this.tn);
    }

    private void av() {
        if (this.hf) {
            return;
        }
        this.hf = true;
        boolean z = this.ry;
        zb zbVar = this.ul;
        if (z) {
            zbVar.ycx(ycx(), yzp());
        } else {
            zbVar.ycx(ycx());
        }
        this.sya.dv();
    }

    private void bhi() {
        if (this.tru) {
            return;
        }
        this.tru = true;
        if (!this.ycx) {
            this.jw.bjp = this.ul.tn();
        }
        this.jw.ifb.ycx(this.sya);
        this.sya.ycx(this, this.zb);
        this.sya.jc();
    }

    private void giw() {
        try {
            bhi();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "fuAptgKubfSDT9lY", "XvYolhaobO6OQ8N8ghWQOl7iIpQH", 646);
            sz();
        }
        av();
        if (!htf.ul(this.lt) || this.ycx) {
            return;
        }
        iq();
    }

    private boolean ur() {
        if (this.lt.lt()) {
            return this.jw.jw.get();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wr() {
        zb.lud ludVar = new zb.lud(7, this.jw);
        ludVar.dj = this.jw.yi;
        this.ul.zb(this, ludVar);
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
            View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.lud.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (lud.this.jw.rmf.htf()) {
                        boolean zRy = lud.this.jw.aeu.ry();
                        lud.this.jw.rmf.lt(zRy);
                        lud.this.jw.kgy.ul(8);
                        View view2 = viewJc;
                        if (view2 instanceof com.bytedance.sdk.openadsdk.core.lt.dj) {
                            ((com.bytedance.sdk.openadsdk.core.lt.dj) view2).setImageResource(wwx.dj(lud.this.jw.oby, "tt_close_btn"));
                        }
                        lud.this.jw.nji.sendEmptyMessageDelayed(600, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                        if (!tn.sya(lud.this.jw.zb)) {
                            return;
                        }
                        if (tn.sya(lud.this.jw.zb) && zRy) {
                            return;
                        }
                    }
                    lud.this.jw.rmf.thx();
                    lud.this.jw.aeu.ea();
                    lud.this.jw.hf.lt();
                    if (av.dj(lud.this.jw.zb) && lud.this.ycx(true, true, (Runnable) null)) {
                        return;
                    }
                    lud.this.sz();
                }
            };
            viewJc.setOnClickListener(onClickListener);
            viewJc.setTag(viewJc.getId(), onClickListener);
        }
        this.jw.xz.ycx(new com.bytedance.sdk.openadsdk.component.reward.top.zb() { // from class: com.bytedance.sdk.openadsdk.activity.single.lud.2
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.zb
            public void dj(View view) {
                lud ludVar = lud.this;
                ludVar.zb(ludVar.jw);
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
                lud ludVar = lud.this;
                if (ludVar.ycx(av.sya(ludVar.jw.zb), false, (Runnable) null) || lud.this.fby()) {
                    return;
                }
                boolean zLud = av.lud(lud.this.jw.zb);
                lud ludVar2 = lud.this;
                if (!zLud) {
                    if (!htf.ycx(ludVar2.jw.zb) || lud.this.jw.ry.get()) {
                        lud.this.sz();
                        return;
                    } else {
                        lud.this.sz();
                        return;
                    }
                }
                if (av.fby(ludVar2.jw.zb)) {
                    lud.this.jw.tn.jw();
                    return;
                }
                View view2 = viewJc;
                if (view2 != null) {
                    view2.performClick();
                } else {
                    lud.this.sz();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.zb
            public void zb(View view) {
                lud.this.f_();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.zb
            public void ycx(View view, String str) {
                lud.this.ycx(str);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public boolean c_() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public boolean d_() {
        return this.jw.dj;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public void dj() {
        super.dj();
        com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar = this.sya;
        if (zbVar == null) {
            return;
        }
        zbVar.pmi();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public com.bytedance.sdk.openadsdk.component.reward.ycx.zb dv() {
        return this.jw;
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public final View dy() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public String e_() {
        return this.jw.lud;
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public final void ea() {
        if (this.ul == null) {
            return;
        }
        this.jw.rmy.ycx(this.oty.ycx.getBoolean("isSkip", false), this.oty.ycx.getBoolean("force", false), this.oty.ycx.getBoolean("isFromLandingPage", false), this.sya, this.oty.zb);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public void f_() {
        this.jw.bhi.ycx(this.sya);
    }

    public boolean fby() {
        zb zbVar;
        if (this.ycx || (zbVar = this.ul) == null || !zbVar.uh()) {
            return false;
        }
        try {
            com.bytedance.sdk.openadsdk.dj.sya.ycx(System.currentTimeMillis(), this.lt, this.jw.lud, "skip", new com.bytedance.sdk.openadsdk.dy.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.activity.single.lud.3
                @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
                public JSONObject ycx() {
                    if (lud.this.av != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("scene_type", lud.this.jw.ycx);
                            return jSONObject;
                        } catch (Throwable th) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "fuAptgKubfSDT9lYyEI=", "XOs5pQK7Q9SPRPNcmBA=", 377);
                        }
                    }
                    return null;
                }

                @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
                public JSONObject zb() {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("duration", lud.this.bhi);
                        jSONObject.put("percent", lud.this.rmf);
                        return jSONObject;
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "fuAptgKubfSDT9lYyEI=", "XOs5sBuoQ9SPRA==", 365);
                        return jSONObject;
                    }
                }
            });
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "fuAptgKubfSDT9lY", "XvYolhaobPSLQ8dpjQKr", 384);
        }
        this.ul.ycx(this, true, false, false, 4);
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public boolean g_() {
        return this.jw.yi;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public void htf() {
        super.htf();
        com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar = this.sya;
        if (zbVar != null) {
            zbVar.htf();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void lud() {
        com.bytedance.sdk.component.utils.htf.ycx("TTAD.EndCardScene", "onPlayableLoadingDismiss()---" + this.jc + ",scene = " + this);
        zb zbVar = this.ul;
        if (zbVar != null) {
            zbVar.ycx(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public final void ry() {
        super.ry();
        if (this.jw == null || com.bytedance.sdk.component.utils.zb.ycx(dc())) {
            return;
        }
        this.jw.rmf.oty();
        com.bytedance.sdk.openadsdk.utils.dj.ycx(dc(), this.jw.zb);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public final void sya() {
        com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar;
        super.sya();
        if (this.jw == null || (zbVar = this.sya) == null) {
            return;
        }
        zbVar.syc();
        this.jw.xym = true;
        if (ur()) {
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = this.jw;
            zbVar2.xz.ycx(zbVar2.zb.kfb());
        }
        this.jw.kgy.dy();
        this.jw.rmf.wie();
        this.jw.tn.lud();
        if (this.sya.zb()) {
            this.jw.thx.ycx(this.sya);
            this.jw.thx.ycx(false, this, this.dv != 0);
        }
        this.dv++;
        com.bytedance.sdk.openadsdk.component.reward.view.jw jwVar = this.jw.dv;
        if (jwVar != null) {
            jwVar.ul();
        }
        this.jw.oty.ycx(this.zb);
    }

    public void thx() {
        if (yzp()) {
            return;
        }
        zb.lud ludVar = new zb.lud(8, this.jw);
        ludVar.dj = this.jw.yi;
        zb zbVar = this.ul;
        if (zbVar != null) {
            zbVar.ycx(this, ludVar);
        }
    }

    public boolean tn() {
        return this.jw.rmf.tru();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public void uh() {
        super.uh();
        com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar = this.sya;
        if (zbVar == null) {
            return;
        }
        zbVar.uh();
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void wie() {
        bba();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public boolean wwx() {
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.jw;
        return zbVar != null && zbVar.thx.rmy();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public final void xkz() {
        super.xkz();
        com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar = this.sya;
        if (zbVar == null) {
            return;
        }
        zbVar.wie();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.bytedance.sdk.openadsdk.core.model.tn] */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [int] */
    /* JADX WARN: Type inference failed for: r6v34 */
    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public void ycx(Activity activity, zb.lud ludVar) {
        zb zbVar;
        zb zbVar2;
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar3;
        this.oty = ludVar;
        Intent intent = activity.getIntent();
        this.syc = intent.getStringExtra("media_extra");
        this.xkz = intent.getStringExtra(AccessToken.USER_ID_KEY);
        try {
            if (thx == null) {
                thx = wwx.ycx(this.jw.oby, "tt_reward_msg");
                dj = wwx.ycx(this.jw.oby, "tt_msgPlayable");
                htf = wwx.ycx(this.jw.oby, "tt_negtiveBtnBtnText");
                wwx = wwx.ycx(this.jw.oby, "tt_postiveBtnText");
                lud = wwx.ycx(this.jw.oby, "tt_postiveBtnTextPlayable");
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "fuAptgKubfSDT9lY", "VOAMgRe9as8=", 101);
            com.bytedance.sdk.component.utils.htf.sya("TTAD.EndCardScene", th.getMessage());
        }
        if (ludVar != null && (zbVar3 = ludVar.sya) != null) {
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar4 = this.jw;
            zbVar4.ui = zbVar3.ui;
            zbVar4.yi = zbVar3.yi;
            if ((this.ry || this.dy) && !yzp()) {
                this.jw.ea.set(zbVar3.ea.get());
            }
            this.jw.thx.ycx(zbVar3.thx.lud());
            ycx(this.jw, zbVar3);
        }
        if (this.ry || this.dy) {
            try {
                bhi();
            } catch (Throwable th2) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "fuAptgKubfSDT9lY", "VOAMgRe9as8=", Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE);
                sz();
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar5 = this.jw;
        if (zbVar5 != null && (zbVar2 = this.ul) != null) {
            zbVar5.xf = zbVar2.ycx;
        }
        av();
        b_();
        ea();
        if (!this.ycx || (zbVar = this.ul) == null || zbVar.ycx() == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar6 = this.jw;
        this.ul.ycx().lt(zbVar6 != null ? zbVar6.jw.get() : -1);
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void zb(boolean z) {
        if (!z || this.jw.sg) {
            return;
        }
        bba();
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void dj(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void ok() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void rmf() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public final void syc() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public void sya(boolean z) {
        ea eaVar;
        long j = this.aeu ? this.jw.ui : 0L;
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.jw;
        if (zbVar != null && (eaVar = zbVar.hf) != null) {
            eaVar.zb(z);
            this.jw.hf.sya(z);
            if (z && j > 0) {
                this.jw.ui = j;
            }
        }
        if (z) {
            this.aeu = false;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public final void ycx(Activity activity, Bundle bundle) {
        this.tn = bundle;
        super.ycx(activity, bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public final com.bytedance.sdk.openadsdk.component.reward.view.fby ycx() {
        return this.jw.ifb;
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public boolean ycx(long j, boolean z) {
        return false;
    }

    private void ycx(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar, com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2) {
        if (!this.ry || yzp() || zbVar == null || zbVar2 == null) {
            return;
        }
        try {
            this.bhi = zbVar2.thx.xkz();
            if (this.lt.uf()) {
                this.bhi = zbVar2.lt();
            }
            this.rmf = zbVar2.thx.dv();
            this.av = oby.ycx(this.lt, zbVar2.thx.wie(), zbVar2.thx.pmi());
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "fuAptgKubfSDT9lY", "SO87kC+9etOhTuReiR+lGFfvNLEWrmjTiUXZ", 158);
        }
    }

    private void ycx(tn tnVar, Bundle bundle) {
        Activity activityDc = dc();
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = new com.bytedance.sdk.openadsdk.component.reward.ycx.zb(activityDc, this.zb, tnVar, this, 2);
        this.jw = zbVar;
        zbVar.tx = this.dy;
        boolean z = this.ycx;
        zbVar.nzi = z;
        zbVar.wk = zbVar.sg && !z;
        zbVar.sg = this.ul.lud();
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = this.jw;
        zbVar2.bh = this.ry;
        zbVar2.aq = this.ul.sya();
        if (!this.ycx) {
            this.jw.bjp = this.ul.tn();
        }
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar3 = this.jw;
        zbVar3.uu = this;
        zbVar3.av = this.ul.thx();
        com.bytedance.sdk.openadsdk.component.reward.ycx.sya.ycx(this.jw, activityDc.getIntent(), bundle);
        com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVarYcx = com.bytedance.sdk.openadsdk.component.reward.zb.lt.ycx(this.jw);
        this.sya = zbVarYcx;
        this.jw.ur = zbVarYcx;
        Objects.toString(zbVarYcx);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public void ycx(String str) {
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.jw;
        zbVar.yi = !zbVar.yi;
        StringBuilder sb = new StringBuilder("will set is Mute ");
        sb.append(this.jw.yi);
        sb.append(" mLastVolume=");
        sb.append(this.jw.av.ycx());
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = this.jw;
        zbVar2.thx.ycx(zbVar2.yi, str);
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar3 = this.jw;
        zbVar3.rmf.lud(zbVar3.yi);
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar4 = this.jw;
        zbVar4.tn.zb(zbVar4.yi);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public void ycx(Activity activity) {
        super.ycx(activity);
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.jw;
        if (zbVar == null) {
            return;
        }
        zbVar.oty.zb();
    }

    @Override // com.bytedance.sdk.component.utils.tru.ycx
    public final void ycx(Message message) {
        com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar = this.sya;
        if (zbVar == null) {
            return;
        }
        zbVar.ycx(message);
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void ycx(String str, JSONObject jSONObject) {
        if (str == null || !"skipToNextAd".equals(str) || this.ul == null || yzp()) {
            return;
        }
        zb zbVar = this.ul;
        if (zbVar != null && zbVar.dv() == null) {
            if (this.ul.zb()) {
                dy dyVar = this.uh;
                if (dyVar != null && dyVar.ycx(av.sya(this.jw.zb), false, new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.single.lud.4
                    @Override // java.lang.Runnable
                    public void run() {
                        lud.this.wr();
                    }
                })) {
                    return;
                }
            } else if (ycx(av.sya(this.jw.zb), false, new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.single.lud.5
                @Override // java.lang.Runnable
                public void run() {
                    lud.this.wr();
                }
            })) {
                return;
            }
        }
        wr();
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void ycx(boolean z) {
        zb zbVar = this.ul;
        if (zbVar != null) {
            zbVar.ycx(this, z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public void ycx(fby fbyVar, fby fbyVar2, zb.lud ludVar) {
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar;
        super.ycx(fbyVar, fbyVar2, ludVar);
        com.bytedance.sdk.component.utils.htf.ycx("TTAD.EndCardScene", "【onActiveSceneChanged】" + this.jc + ",scene = " + this + ",newScene = " + fbyVar2 + ",oldScene = " + fbyVar + ",isPlayable = " + this.dy);
        boolean z = this.jc == fbyVar2.jc + 1;
        if (fbyVar != null && (zbVar = this.jw) != null) {
            zbVar.yi = ludVar.dj;
        }
        if (z) {
            com.bytedance.sdk.component.utils.htf.ycx("TTAD.EndCardScene", "preload index =" + this.jc + ",new index =" + fbyVar2.jc + ",isPlayableProxy = " + this.dy);
            giw();
        }
        if (fbyVar == null && this.ycx) {
            com.bytedance.sdk.component.utils.htf.ycx("TTAD.EndCardScene", "preload agg-endcard =" + this.jc + ",new index =" + fbyVar2.jc + ",isPlayableProxy = " + this.dy);
            giw();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean ycx(final boolean z, boolean z2, final Runnable runnable) {
        if (!this.jw.dj || this.ul.dy()) {
            return false;
        }
        if (!z2 && this.ul.ok()) {
            return false;
        }
        if (!pmi.dj().fby(String.valueOf(this.jw.lt))) {
            if (!z2) {
                return false;
            }
            if (runnable == null && z) {
                sz();
                return true;
            }
        }
        this.jw.wie.set(true);
        if (z) {
            this.jw.tn.lt();
        }
        final com.bytedance.sdk.openadsdk.core.widget.zb zbVar = new com.bytedance.sdk.openadsdk.core.widget.zb(this.jw.yzp);
        this.sya.ok = zbVar;
        if (z) {
            zbVar.ycx(dj).sya(lud).dj(htf);
        } else {
            zbVar.ycx(thx).sya(wwx).dj(htf);
        }
        this.sya.ok.ycx(new com.bytedance.sdk.openadsdk.core.widget.zb.InterfaceC0123zb() { // from class: com.bytedance.sdk.openadsdk.activity.single.lud.6
            @Override // com.bytedance.sdk.openadsdk.core.widget.zb.InterfaceC0123zb
            public void ycx() {
                if (z) {
                    lud.this.jw.tn.ycx(1000);
                }
                zbVar.dismiss();
                lud.this.jw.wie.set(false);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.zb.InterfaceC0123zb
            public void zb() {
                zbVar.dismiss();
                lud.this.ul.zb(true);
                lud.this.jw.wie.set(false);
                lud.this.jw.tn.zb(Integer.MAX_VALUE);
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                    return;
                }
                boolean z3 = z;
                lud ludVar = lud.this;
                if (!z3) {
                    ludVar.fby();
                } else {
                    ludVar.jw.hf.lt();
                    lud.this.sz();
                }
            }
        }).show();
        return true;
    }
}
