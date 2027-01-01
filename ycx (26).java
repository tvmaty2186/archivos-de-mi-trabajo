package com.bytedance.sdk.openadsdk.activity.single;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.tru;
import com.bytedance.sdk.openadsdk.component.reward.ycx.ea;
import com.bytedance.sdk.openadsdk.component.reward.ycx.wie;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.htf;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.dy;
import com.vungle.ads.internal.protos.Sdk;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ycx extends fby implements tru.ycx, com.bytedance.sdk.openadsdk.component.reward.ycx.lt.ycx {
    private boolean av;
    private CountDownTimer bhi;
    protected boolean dj;
    private boolean dv;
    private long hf;
    private int htf;
    protected boolean lud;
    private long oty;
    protected int sya;
    private Bundle thx;
    private boolean tn;
    private boolean tru;
    private int wwx;
    protected final tru ycx;

    @Nullable
    protected com.bytedance.sdk.openadsdk.component.reward.zb.zb zb;

    public ycx(zb zbVar, tn tnVar, int i2, int i3, boolean z) {
        super(zbVar, tnVar, i2, i3, z);
        this.ycx = new tru(Looper.getMainLooper(), this);
        this.htf = 1;
        this.wwx = 0;
        this.tn = false;
        this.dj = false;
        ur();
    }

    private void aq() {
        com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar;
        if (this.lt.lt() || (zbVar = this.zb) == null) {
            return;
        }
        zbVar.ycx(this.jw.kgy.lt());
        this.zb.tn();
    }

    private void bh() {
        if (this.lt.lt() && !this.tn) {
            this.tn = true;
            ycx().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.single.ycx.3
                @Override // java.lang.Runnable
                public void run() {
                    float[] fArrYcx;
                    boolean zOty = ycx.this.ul.oty();
                    ycx ycxVar = ycx.this;
                    if (zOty) {
                        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = ycxVar.jw;
                        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = ycx.this.jw;
                        fArrYcx = new float[]{dc.sya(zbVar.yzp, zbVar.ifb.getWidth()), dc.sya(zbVar2.yzp, zbVar2.ifb.getHeight())};
                    } else {
                        fArrYcx = ycxVar.jw.oty.ycx(ycxVar.htf);
                    }
                    boolean zYcx = ycx.this.jw.tru.ycx();
                    ycx ycxVar2 = ycx.this;
                    if (zYcx) {
                        ycxVar2.jw.tru.ycx(ycxVar2.lt);
                    } else {
                        ycxVar2.jw.tru.ycx(fArrYcx);
                    }
                }
            });
        }
    }

    private void giw() {
        this.zb.dv();
        this.sya = (int) this.jw.thx.dwi();
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.jw;
        if (zbVar.sg) {
            ycx(zbVar.hf.lud());
            ycx(this.jw.hf.dj());
        }
        b_();
        aq();
    }

    private boolean sg() {
        if (this.lt.lt()) {
            return this.jw.jw.get();
        }
        return true;
    }

    private void ur() {
        boolean z = av.sya(this.lt) && this.lt.sim();
        this.tru = z;
        if (z) {
            this.hf = ((long) this.lt.qu()) * 1000;
        }
    }

    private void wr() {
        this.jw.ifb.ycx(this.zb);
        this.zb.ycx(this, this.ycx);
        this.zb.jc();
    }

    private void ycx(Activity activity, tn tnVar, Bundle bundle) {
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = new com.bytedance.sdk.openadsdk.component.reward.ycx.zb(activity, this.ycx, tnVar, this, 1, this.jw);
        this.jw = zbVar;
        zbVar.sg = this.ul.lud();
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = this.jw;
        zbVar2.bh = this.ry;
        zbVar2.wk = zbVar2.sg && htf.lt(tnVar);
        this.jw.aq = this.ul.sya();
        this.jw.bjp = this.ul.tn();
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar3 = this.jw;
        zbVar3.uu = this;
        zbVar3.av = this.ul.thx();
        Intent intent = activity.getIntent();
        com.bytedance.sdk.openadsdk.component.reward.ycx.sya.ycx(this.jw, intent, bundle);
        if (intent != null) {
            com.bytedance.sdk.openadsdk.component.reward.ycx.sya.ycx(intent, this.jw);
            tnVar.ycx(intent.getLongExtra("start_show_time", 0L));
        }
        if (bundle != null && this.jw.lv) {
            zb();
        }
        com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVarYcx = com.bytedance.sdk.openadsdk.component.reward.zb.lt.ycx(this.jw);
        this.zb = zbVarYcx;
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar4 = this.jw;
        zbVar4.ur = zbVarYcx;
        zbVar4.rmy.ycx(this);
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar5 = this.jw;
        if (zbVar5.sg) {
            zbVar5.thx.ycx(new com.bytedance.sdk.openadsdk.core.syc.dj.ycx.InterfaceC0119ycx() { // from class: com.bytedance.sdk.openadsdk.activity.single.ycx.1
                @Override // com.bytedance.sdk.openadsdk.core.syc.dj.ycx.InterfaceC0119ycx
                public void ycx(int i2) {
                    ycx ycxVar = ycx.this;
                    zb zbVar6 = ycxVar.ul;
                    if (zbVar6 == null) {
                        return;
                    }
                    zbVar6.zb(ycxVar, i2);
                }
            });
            if (!this.ul.oty()) {
                this.ul.tn().setShowSound(tn.lud(tnVar));
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar6 = this.jw;
        dy.ycx(tnVar, zbVar6.oby, zbVar6.lud, zbVar6.dwi);
        Objects.toString(this.zb);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public boolean aeu() {
        return this.lt.tx() == 10 && !oty();
    }

    public void av() {
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.jw;
        if (zbVar != null && zbVar.thx.jw()) {
            this.jw.thx.thx();
        }
    }

    public void bhi() {
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.jw;
        if (zbVar == null) {
            return;
        }
        zbVar.thx.dy();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public void dj() {
        super.dj();
        com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar = this.zb;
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
        return this.jw.thx.nji();
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public final void ea() {
        com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar = this.zb;
        if (zbVar == null) {
            return;
        }
        zbVar.ea();
    }

    public Map<String, Object> fby() {
        tn tnVar;
        HashMap map = new HashMap();
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.jw;
        if (zbVar != null && zbVar.dv != null && (tnVar = this.lt) != null && tnVar.aq() == 2) {
            map.put("dynamic_show_type", Integer.valueOf(this.jw.dv.ea()));
            JSONObject jSONObjectYcx = this.jw.dv.ycx((JSONObject) null);
            if (jSONObjectYcx != null) {
                Iterator<String> itKeys = jSONObjectYcx.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        map.put(next, jSONObjectYcx.get(next));
                    } catch (JSONException e) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "euoelgaybA==", "XOs5sBuoe8atS8c=", 588);
                    }
                }
            }
        }
        return map;
    }

    public void hf() {
        bh();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public void htf() {
        super.htf();
        com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar = this.zb;
        if (zbVar != null) {
            zbVar.htf();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby, com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void jc() {
        super.jc();
        if (this.lt.lt()) {
            this.jw.dv.ry();
        }
    }

    public com.bytedance.sdk.openadsdk.dj.ul jw() {
        com.bytedance.sdk.openadsdk.component.reward.view.jw jwVar;
        if (!this.lt.lt()) {
            com.bytedance.sdk.openadsdk.dj.ul ulVar = new com.bytedance.sdk.openadsdk.dj.ul();
            ulVar.ycx(System.currentTimeMillis(), 1.0f);
            return ulVar;
        }
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.jw;
        if (zbVar != null && (jwVar = zbVar.dv) != null && jwVar.ycx() != null) {
            return this.jw.dv.ycx().getAdShowTime();
        }
        com.bytedance.sdk.openadsdk.dj.ul ulVar2 = new com.bytedance.sdk.openadsdk.dj.ul();
        ulVar2.ycx(System.currentTimeMillis(), 1.0f);
        return ulVar2;
    }

    public final void lt() {
        Message message = new Message();
        message.what = 400;
        if (this.lt.um()) {
            zb(10000);
        }
        this.ycx.sendMessageDelayed(message, 2000L);
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void lud() {
        zb zbVar = this.ul;
        if (zbVar != null) {
            zbVar.ycx(this);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void ok() {
        zb zbVar = this.ul;
        if (zbVar == null) {
            return;
        }
        zbVar.zb(this, ycx(10));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public boolean oty() {
        return this.jw.dv.jw();
    }

    public final void pmi() {
        this.ycx.removeMessages(400);
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void rmf() {
        this.dj = true;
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
    public void sya() {
        com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar;
        super.sya();
        if (this.jw == null || (zbVar = this.zb) == null) {
            return;
        }
        zbVar.syc();
        this.jw.xym = true;
        if (sg()) {
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = this.jw;
            zbVar2.xz.ycx(zbVar2.zb.kfb());
        }
        this.jw.kgy.dy();
        this.jw.rmf.wie();
        this.jw.tn.lud();
        if (this.zb.zb()) {
            this.jw.thx.ycx(this.zb);
            boolean zRl = this.jw.thx.rl();
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar3 = this.jw;
            if (zRl) {
                ycx(zbVar3.thx.syc(), true);
            } else if (zbVar3.thx.ul() && this.ul.oty()) {
                ifb();
            } else {
                this.jw.thx.ycx(false, this, this.wwx != 0);
            }
        }
        this.wwx++;
        bh();
        com.bytedance.sdk.openadsdk.component.reward.view.jw jwVar = this.jw.dv;
        if (jwVar != null) {
            jwVar.ul();
        }
        this.jw.oty.ycx(this.ycx);
        if (this.ul.oty()) {
            this.jw.dv.ycx(0, false);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.tru) {
            long j = this.oty;
            if (j != 0 && jCurrentTimeMillis - j > this.hf) {
                nji().ycx(this, ycx(8));
                return;
            }
            if (j != 0) {
                this.hf -= jCurrentTimeMillis - j;
            }
            ycx(this.hf);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public final void syc() {
        this.jw.thx.oby();
    }

    public void thx() {
        if (this.dv) {
            return;
        }
        this.dv = true;
        uf();
    }

    public void tn() {
        this.ul.ycx(this, ycx(com.bytedance.sdk.openadsdk.dj.zb.C0133zb.zb));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public void tru() {
        com.bytedance.sdk.openadsdk.component.reward.view.sya syaVarYcx;
        super.tru();
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.jw;
        if (zbVar == null || (syaVarYcx = zbVar.dv.ycx()) == null || !syaVarYcx.oty()) {
            return;
        }
        dqs();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public void uh() {
        super.uh();
        com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar = this.zb;
        if (zbVar == null) {
            return;
        }
        zbVar.zb(this.pmi);
    }

    public abstract FrameLayout ul();

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public boolean wwx() {
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.jw;
        return zbVar != null && zbVar.thx.rmy();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public void xkz() {
        super.xkz();
        if (this.tru) {
            this.oty = System.currentTimeMillis();
            CountDownTimer countDownTimer = this.bhi;
            if (countDownTimer != null) {
                countDownTimer.cancel();
            }
        }
        com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar = this.zb;
        if (zbVar == null) {
            return;
        }
        zbVar.wie();
        com.bytedance.sdk.openadsdk.component.reward.view.jw jwVar = this.jw.dv;
        if (jwVar != null) {
            jwVar.fby();
        }
        if (this.ul.oty()) {
            this.jw.dv.ycx(8, false);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public boolean xz() {
        return this.jw.dv.jc() && !oty();
    }

    public abstract void zb();

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void dj(boolean z) {
        zb zbVar = this.ul;
        if (zbVar != null) {
            zbVar.ycx(this, z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void wie() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void zb(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public final void ycx(Activity activity, Bundle bundle) {
        this.thx = bundle;
        super.ycx(activity, bundle);
        ycx(bundle);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public final com.bytedance.sdk.openadsdk.component.reward.view.fby ycx() {
        return this.jw.ifb;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public void ycx(Activity activity, zb.lud ludVar) {
        try {
            this.htf = this.lt.pvm();
            ycx(activity, this.lt, this.thx);
            if (this.jw.sg && this.lt.sim()) {
                this.jw.yi = ludVar.dj;
            }
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.jw;
            if (zbVar.sg && this.jc > 0) {
                zbVar.yi = ludVar.dj;
            }
            wr();
            giw();
            if (htf.lt(this.lt)) {
                iq();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "euoelgaybA==", "VOAMgRe9as8=", Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE);
            com.bytedance.sdk.component.utils.htf.ycx("TTAD.AdScene", "onCreate: ", th);
            com.bytedance.sdk.openadsdk.dy.dj.zb();
            sz();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void ycx(boolean z) {
    }

    private void ycx(com.bytedance.sdk.openadsdk.core.sya.zb zbVar) {
        if (zbVar != null) {
            HashMap map = new HashMap();
            try {
                int i2 = this.ea + 1;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ad_show_order", i2);
                map.put("pag_json_data", jSONObject.toString());
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "euoelgaybA==", "SOs5tAePYciXZcVZiQOGJ0nNIZwAt0zRhUTD", 218);
            }
            zbVar.ycx(map);
        }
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

    private void ycx(long j) {
        this.bhi = new CountDownTimer(j, 1000L) { // from class: com.bytedance.sdk.openadsdk.activity.single.ycx.2
            @Override // android.os.CountDownTimer
            public void onFinish() {
                zb zbVarNji = ycx.this.nji();
                ycx ycxVar = ycx.this;
                zbVarNji.ycx(ycxVar, ycxVar.ycx(8));
            }

            @Override // android.os.CountDownTimer
            public void onTick(long j2) {
                ycx.this.hf = j2;
            }
        }.start();
    }

    public final void ycx(boolean z, int i2) {
        ycx(z, false, i2);
    }

    public final void ycx(boolean z, boolean z2, int i2) {
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.jw;
        zbVar.rmy.ycx(z, z2, false, zbVar.ur, i2);
    }

    @Override // com.bytedance.sdk.component.utils.tru.ycx
    public void ycx(Message message) {
        com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar = this.zb;
        if (zbVar == null) {
            return;
        }
        zbVar.ycx(message);
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void ycx(String str, JSONObject jSONObject) {
        zb zbVar;
        if (str == null || !"skipToNextAd".equals(str) || (zbVar = this.ul) == null) {
            return;
        }
        zbVar.zb(this, ycx(7));
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public boolean ycx(long j, boolean z) {
        htf htfVar;
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.jw;
        if (zbVar == null) {
            return false;
        }
        zbVar.dv.zb(false);
        this.lud = false;
        com.bytedance.sdk.openadsdk.dj.ul ulVarJw = jw();
        if (ul() == null) {
            return false;
        }
        this.jw.thx.ycx(ul(), ulVarJw);
        Map<String, Object> mapFby = this.lt.lt() ? fby() : null;
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx ycxVar = new com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx() { // from class: com.bytedance.sdk.openadsdk.activity.single.ycx.4
            @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx
            public void ycx(long j2, long j3) {
                com.bytedance.sdk.openadsdk.component.reward.view.jw jwVar;
                com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = ycx.this.jw;
                if (!zbVar2.xym && zbVar2.thx.lt()) {
                    ycx.this.jw.thx.zb(true);
                }
                if (ycx.this.jw.jw.get()) {
                    return;
                }
                if (j2 != ycx.this.jw.thx.xkz()) {
                    ycx.this.pmi();
                }
                boolean zLt = ycx.this.jw.thx.lt();
                ycx ycxVar2 = ycx.this;
                if (!zLt) {
                    ycxVar2.ycx.removeMessages(300);
                    return;
                }
                ycxVar2.jw.thx.ycx(j2, j3);
                int i2 = (int) (j2 / 1000);
                if ((ycx.this.jw.wie.get() || ycx.this.jw.jc.get()) && ycx.this.jw.thx.lt()) {
                    ycx.this.jw.thx.wwx();
                }
                com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar3 = ycx.this.jw;
                if (zbVar3.dj) {
                    zbVar3.kgy.lt(i2);
                }
                if (ycx.this.lt.lt() && (jwVar = ycx.this.jw.dv) != null && jwVar.ycx() != null) {
                    ycx.this.jw.dv.ycx().setTime(String.valueOf(ycx.this.sya), i2, 0, false);
                    ycx.this.jw.dv.ycx().ycx(j2, j3);
                }
                ycx.this.ycx((j2 * 1.0f) / j3);
                ycx.this.jw.ycx(true);
            }

            @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx
            public void zb(long j2, int i2) {
                ycx.this.jw.thx.ea();
                htf htfVar2 = ycx.this.jw.kgy.dy;
                if (htfVar2 != null) {
                    htfVar2.ea();
                }
                boolean zLt = ycx.this.jw.thx.lt();
                ycx ycxVar2 = ycx.this;
                if (zLt) {
                    ycxVar2.lt();
                    return;
                }
                ycxVar2.jw.thx.htf();
                if (ycx.this.lt.lt()) {
                    ycx.this.jw.dv.ycx(true);
                }
                ycx ycxVar3 = ycx.this;
                ycxVar3.ul.ycx(ycxVar3, ycxVar3.ycx(3));
            }

            @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx
            public void zb() {
                tru truVar;
                com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = ycx.this.jw;
                if (zbVar2 == null || (truVar = zbVar2.nji) == null) {
                    return;
                }
                truVar.removeMessages(300);
            }

            @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx
            public void ycx() {
                ycx.this.jw.thx.ea();
                ycx.this.pmi();
                ycx ycxVar2 = ycx.this;
                ycxVar2.ul.ycx(ycxVar2, ycxVar2.ycx(6));
            }

            @Override // com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx
            public void ycx(long j2, int i2) {
                ycx ycxVar2 = ycx.this;
                if (ycxVar2.lud) {
                    return;
                }
                ycxVar2.lud = true;
                boolean zLt = ycxVar2.lt.lt();
                ycx.this.ycx.removeMessages(300);
                ycx.this.pmi();
                ycx.this.jw.thx.ycx(j2, j2);
                ycx ycxVar3 = ycx.this;
                if (zLt) {
                    ycxVar3.jw.dv.zb(true);
                } else {
                    ycxVar3.jw.dy.set(true);
                }
                if (ycx.this.jw.zb.iq() == 36) {
                    com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = ycx.this.jw;
                    if (zbVar2.sya) {
                        zbVar2.wwx.sya().ycx(ycx.this.jw.zb);
                        dy.zb();
                    }
                }
                if (!zLt && ycx.this.jw.zb.zmn()) {
                    ycx.this.jw.zb.mp(1);
                    ycx.this.jw.kgy.uh();
                }
                if (ycx.this.jw.zb.iq() == 21 && !ycx.this.jw.zb.htf()) {
                    ycx.this.jw.zb.lud(true);
                    ycx.this.jw.kgy.uh();
                }
                zb.lud ludVarYcx = ycx.this.ycx(5);
                ludVarYcx.lud = true;
                ycx ycxVar4 = ycx.this;
                ycxVar4.ul.ycx(ycxVar4, ludVarYcx);
            }
        };
        this.jw.thx.ycx(ycxVar);
        if (!this.lt.lt() && (htfVar = this.jw.kgy.dy) != null) {
            htfVar.ycx(ycxVar);
        }
        return this.jw.thx.ycx(j, z, mapFby, this.zb);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public void sya(boolean z) {
        ea eaVar;
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.jw;
        if (zbVar == null || (eaVar = zbVar.hf) == null) {
            return;
        }
        eaVar.zb(z);
        this.jw.hf.sya(z);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.ycx.lt.ycx
    public void ycx(boolean z, boolean z2, boolean z3, com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar, int i2) {
        ycx(z, z2, z3, i2);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public void ycx(fby fbyVar, fby fbyVar2, zb.lud ludVar) {
        super.ycx(fbyVar, fbyVar2, ludVar);
        if (fbyVar == this && (fbyVar2 instanceof lud)) {
            int i2 = ludVar.zb;
            if (i2 == 3) {
                wie wieVar = this.jw.thx;
                wieVar.ycx(!wieVar.yzp() ? 1 : 0, 2);
            } else if (i2 == 6) {
                wie wieVar2 = this.jw.thx;
                wieVar2.ycx(!wieVar2.yzp() ? 1 : 0, !this.jw.thx.yzp() ? 1 : 0);
            } else if (i2 == 5 && !tn.lud(this.jw.zb) && ludVar.lud) {
                this.jw.thx.ycx("skip", true);
            }
            this.jw.xz.ycx(false);
            this.jw.xz.dj(false);
        }
    }

    public void ycx(float f) {
        zb zbVar = this.ul;
        if (zbVar == null) {
            return;
        }
        zbVar.ycx(f);
        if (this.dv || this.lt.iq() == 43 || f < this.lt.rl() / 100.0f) {
            return;
        }
        fby fbyVarDv = this.ul.dv();
        if (fbyVarDv instanceof ycx) {
            ((ycx) fbyVarDv).thx();
        }
    }

    public zb.lud ycx(int i2) {
        zb.lud ludVar = new zb.lud(i2, this.jw);
        ludVar.dj = this.jw.yi;
        return ludVar;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public void ycx(Map<String, Object> map, float f, float f2) {
        super.ycx(map, f, f2);
        this.ul.ycx(map, this, f, f2);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.fby
    public void ycx(tn tnVar, int i2, int i3) {
        super.ycx(tnVar, i2, i3);
        ur();
        this.tn = false;
        this.av = true;
    }
}
