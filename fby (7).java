package com.bytedance.sdk.openadsdk.activity.single;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.utils.pmi;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.api.reward.BackupConstant;
import com.bytedance.sdk.openadsdk.common.dy;
import com.bytedance.sdk.openadsdk.common.xkz;
import com.bytedance.sdk.openadsdk.component.reward.ok;
import com.bytedance.sdk.openadsdk.core.dv;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.widget.uh;
import com.bytedance.sdk.openadsdk.dj.jc;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.tru;
import com.facebook.AccessToken;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class fby implements com.bytedance.sdk.openadsdk.core.syc.dj.zb {
    public int ea;
    public int jc;
    protected com.bytedance.sdk.openadsdk.component.reward.ycx.zb jw;
    protected tn lt;
    public boolean ok;
    protected boolean pmi;
    public boolean ry;
    private uh sya;
    public String syc;
    protected dy uh;
    protected final zb ul;
    public boolean wie;
    public String xkz;
    private boolean ycx;
    private boolean zb;
    protected final AtomicBoolean fby = new AtomicBoolean(false);
    public boolean dy = false;

    public fby(zb zbVar, tn tnVar, int i2, int i3, boolean z) {
        this.ul = zbVar;
        this.lt = tnVar;
        this.jc = i2;
        this.ea = i3;
        this.wie = z;
    }

    private com.bytedance.sdk.openadsdk.common.ycx.InterfaceC0087ycx bhi() {
        return new com.bytedance.sdk.openadsdk.common.ycx.InterfaceC0087ycx() { // from class: com.bytedance.sdk.openadsdk.activity.single.fby.4
            @Override // com.bytedance.sdk.openadsdk.common.ycx.InterfaceC0087ycx
            public void ycx(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar, View view) {
                fby.this.zb(zbVar);
            }
        };
    }

    private dy fby() {
        return new dy(this.jw) { // from class: com.bytedance.sdk.openadsdk.activity.single.fby.1
            @Override // com.bytedance.sdk.openadsdk.common.dy
            public void sya() {
                fby.this.sz();
            }

            @Override // com.bytedance.sdk.openadsdk.common.dy
            public boolean ycx() {
                return fby.this.ul.ok();
            }

            @Override // com.bytedance.sdk.openadsdk.common.dy
            public boolean zb() {
                return fby.this.ul.ea().getBoolean("reward_verify", false) || fby.this.ul.dy();
            }

            @Override // com.bytedance.sdk.openadsdk.common.dy
            public void ycx(boolean z) {
                fby.this.ul.zb(z);
            }

            @Override // com.bytedance.sdk.openadsdk.common.dy
            public void ycx(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
                fby.this.ycx(zbVar);
            }
        };
    }

    private Runnable thx() {
        return new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.single.fby.2
            @Override // java.lang.Runnable
            public void run() {
                fby.this.sz();
            }
        };
    }

    private com.bytedance.sdk.openadsdk.common.ycx.zb tn() {
        return new com.bytedance.sdk.openadsdk.common.ycx.zb() { // from class: com.bytedance.sdk.openadsdk.activity.single.fby.3
            @Override // com.bytedance.sdk.openadsdk.common.ycx.zb
            public void ycx(boolean z, int i2) {
                fby fbyVar = fby.this;
                if (fbyVar instanceof ycx) {
                    ((ycx) fbyVar).ycx(z, i2);
                } else if (fbyVar instanceof lud) {
                    fbyVar.ea();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.common.ycx.zb
            public void ycx() {
                fby.this.sz();
            }
        };
    }

    private void ycx(dy dyVar) {
        com.bytedance.sdk.openadsdk.common.ycx.zb(new xkz.ycx(this.jw, "BVA", thx(), tn()).ycx(c_()).ycx(dyVar).ycx(bhi()).ycx());
    }

    public boolean aeu() {
        return false;
    }

    public void b_() {
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar;
        zb zbVar2 = this.ul;
        boolean z = zbVar2 != null && zbVar2.zb();
        if (z && (zbVar = this.jw) != null && !(zbVar.uu instanceof lt)) {
            this.uh = fby();
        }
        if (z) {
            ycx(this.uh);
        }
    }

    public void bba() {
        sya(0);
    }

    public boolean c_() {
        return false;
    }

    public abstract boolean d_();

    public Activity dc() {
        return this.ul.ul();
    }

    public void dj(int i2) {
        zb zbVar = this.ul;
        if (zbVar != null) {
            zbVar.ycx(i2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void dqs() {
        if (dv() != null) {
            dv().hf.ycx();
        }
    }

    public boolean duz() {
        return this.zb;
    }

    public abstract com.bytedance.sdk.openadsdk.component.reward.ycx.zb dv();

    public boolean dwi() {
        return this.wie;
    }

    public abstract String e_();

    public abstract void f_();

    public abstract boolean g_();

    public boolean hpv() {
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVarDv;
        uh uhVar;
        if (dwi() || (zbVarDv = dv()) == null || !zbVarDv.zb.qlw() || (uhVar = this.sya) == null) {
            return false;
        }
        return uhVar.ycx(zbVarDv.yzp);
    }

    public void iq() {
        if (dwi() || dv() == null || dv().ifb == null || !dv().zb.qlw()) {
            return;
        }
        uh uhVar = new uh(dv(), new uh.ycx() { // from class: com.bytedance.sdk.openadsdk.activity.single.fby.7
            @Override // com.bytedance.sdk.openadsdk.core.widget.uh.ycx
            public int dj() {
                zb zbVar = fby.this.ul;
                if (zbVar != null) {
                    return zbVar.aeu();
                }
                return 0;
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.uh.ycx
            public void lt() {
                fby.this.dj(1);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.uh.ycx
            public void lud() {
                fby.this.dj(2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.uh.ycx
            public void sya() {
                zb zbVar = fby.this.ul;
                if (zbVar != null) {
                    zbVar.rmf();
                }
                fby.this.dj(2);
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.uh.ycx
            public void ycx() {
                fby fbyVar = fby.this;
                fbyVar.sya(fbyVar.dv());
            }

            @Override // com.bytedance.sdk.openadsdk.core.widget.uh.ycx
            public void zb() {
                zb zbVar = fby.this.ul;
                if (zbVar != null) {
                    zbVar.av();
                }
                fby.this.dj(1);
            }
        });
        this.sya = uhVar;
        uhVar.ycx(dv().ifb);
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void jc() {
        toString();
        rl();
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void kgy() {
        sya(2);
    }

    public void lt(boolean z) {
        this.pmi = z;
    }

    public void lud(boolean z) {
        this.zb = z;
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void lv() {
        zb zbVar = this.ul;
        if (zbVar != null) {
            zbVar.ycx(this, true);
        }
    }

    public JSONObject mp() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("media_extra", this.syc);
            jSONObject.put("play_start_ts", 0);
            jSONObject.put("play_end_ts", 0);
            jSONObject.put(AccessToken.USER_ID_KEY, this.xkz);
            jSONObject.put("trans_id", tru.ycx().replace("-", ""));
            if (dv() != null) {
                com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVarDv = dv();
                jSONObject.put("duration", (int) zbVarDv.thx.tru());
                jSONObject.put(CampaignEx.JSON_KEY_REWARD_NAME, zbVarDv.zb.sg());
                jSONObject.put(CampaignEx.JSON_KEY_REWARD_AMOUNT, zbVarDv.zb.bh());
                jSONObject.put("network", pmi.sya(zbVarDv.oby));
                JSONObject jSONObjectPu = zbVarDv.zb.pu();
                jSONObjectPu.put("gaid", com.bytedance.sdk.openadsdk.thx.ycx.zb.ycx.ycx().zb());
                jSONObject.put("extra", jSONObjectPu);
                jSONObject.put("video_duration", zbVarDv.zb.ci().lt());
                String strDj = "unKnow";
                int iRow = zbVarDv.zb.row();
                if (iRow == 2) {
                    strDj = oby.zb();
                } else if (iRow == 1) {
                    strDj = oby.dj();
                }
                jSONObject.put("user_agent", strDj);
            }
            return jSONObject;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "aO0omwY=", "WfskmQeKbNWJTM5/gxW5", 476);
            htf.ycx("Scene", "", th);
            return null;
        }
    }

    public zb nji() {
        return this.ul;
    }

    public int oby() {
        return this.ea;
    }

    public boolean oty() {
        return false;
    }

    public void rl() {
        zb zbVar = this.ul;
        if (zbVar == null || zbVar.pmi()) {
            return;
        }
        this.ul.syc();
        this.ul.htf();
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void rmy() {
        zr();
    }

    public void sya(final int i2) {
        if (this.ul.ea().getBoolean("reward_verify", false) || this.ul.dy() || this.ul.ok()) {
            return;
        }
        this.ul.ea().putBoolean("reward_verify", true);
        if (dv() == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVarDv = dv();
        if (com.bytedance.sdk.openadsdk.core.pmi.dj().wie(String.valueOf(zbVarDv.lt))) {
            ycx(true, zbVarDv.zb.bh(), zbVarDv.zb.sg(), 0, "", i2);
        } else {
            com.bytedance.sdk.openadsdk.core.pmi.sya().ycx(mp(), new com.bytedance.sdk.openadsdk.core.tn.zb() { // from class: com.bytedance.sdk.openadsdk.activity.single.fby.5
                @Override // com.bytedance.sdk.openadsdk.core.tn.zb
                public void ycx(dv.zb zbVar) {
                    fby.this.ycx(zbVar.zb, zbVar.sya.ycx(), zbVar.sya.zb(), 0, "", i2);
                }

                @Override // com.bytedance.sdk.openadsdk.core.tn.zb
                public void ycx(int i3, String str) {
                    fby.this.ycx(false, 0, "", i3, str, i2);
                }
            });
        }
    }

    public abstract void sya(boolean z);

    public void sz() {
        if (this.lt != null) {
            com.bytedance.sdk.openadsdk.lt.zb.ycx().ycx("videoForceBreak", this.lt);
        }
        this.ul.lt();
    }

    public void uf() {
        com.bytedance.sdk.openadsdk.core.syc.ycx.zb zbVarLt = tn.lt(this.lt);
        zbVarLt.ycx("material_meta", this.lt);
        zbVarLt.ycx("ad_slot", this.lt.qn());
        com.bytedance.sdk.openadsdk.core.syc.lud.ycx.ycx(zbVarLt, new com.bykv.vk.openvk.ycx.ycx.ycx.lud.zb() { // from class: com.bytedance.sdk.openadsdk.activity.single.fby.6
            @Override // com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx
            public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar, int i2, String str) {
            }

            @Override // com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx
            public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar, int i2) {
            }
        });
    }

    public void uh() {
        uh uhVar = this.sya;
        if (uhVar != null) {
            uhVar.fby();
            this.sya = null;
        }
        this.ycx = false;
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public final void ui() {
        tn tnVar;
        zr();
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.jw;
        if (zbVar == null || (tnVar = zbVar.zb) == null) {
            return;
        }
        tnVar.goq();
        this.jw.zb.dj(true);
        if (tn.lud(this.jw.zb)) {
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = this.jw;
            tn tnVar2 = zbVar2.zb;
            com.bytedance.sdk.openadsdk.dj.sya.zb(tnVar2, zbVar2.lud, tnVar2.eu());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public List<tn> uz() {
        return this.ul.tru();
    }

    public abstract boolean wwx();

    public void xym() {
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar;
        ok okVar;
        if (!d_() || (zbVar = this.jw) == null || (okVar = zbVar.xf) == null) {
            return;
        }
        okVar.dj();
    }

    public boolean xz() {
        return false;
    }

    public abstract com.bytedance.sdk.openadsdk.component.reward.view.fby ycx();

    public abstract void ycx(Activity activity, zb.lud ludVar);

    public abstract void ycx(String str);

    public boolean yi() {
        tn tnVarYcx = this.ul.ycx();
        if (tnVarYcx != null) {
            List<tn> listSzb = tnVarYcx.szb();
            for (int i2 = 0; i2 < listSzb.size(); i2++) {
                tn tnVar = listSzb.get(i2);
                if (tnVar != null && tnVar.yi()) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean yzp() {
        zb zbVar = this.ul;
        return zbVar != null && zbVar.ycx(this, this.jc);
    }

    public void zb(Activity activity) {
        if (com.bytedance.sdk.openadsdk.dv.lud.jw() && activity != null && activity.isChangingConfigurations()) {
            zb zbVar = this.ul;
            if (zbVar == null || zbVar.ycx() == null) {
                return;
            }
            jc.ycx(this.ul.ycx(), "close_interception_config_change", this.ul.ycx().lud(), (String) null);
            return;
        }
        Objects.toString(this.ul);
        if (!this.ul.pmi() && !yi()) {
            long jJw = this.ul.ycx().jw();
            if (jJw > 0) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - jJw;
                if (jElapsedRealtime > 0) {
                    this.lt.zb(jElapsedRealtime);
                }
            }
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVarDv = dv();
            if (zbVarDv != null) {
                zbVarDv.ycx(BackupConstant.CLOSE_NOT_SHOW_ONE_TO_N_CODE, BackupConstant.CLOSE_NOT_SHOW_CODE_MSG, 1004);
                zbVarDv.hf.ycx();
            }
        }
        xym();
        this.ul.xkz();
    }

    public final void zr() {
        this.ul.ry();
    }

    public void dj() {
    }

    public void htf() {
    }

    public void ifb() {
    }

    public void ry() {
    }

    public void tru() {
    }

    public void xkz() {
    }

    public void ycx(Activity activity) {
    }

    public void ycx(Activity activity, Bundle bundle) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void ycx(Bundle bundle) {
    }

    public void ycx(fby fbyVar, fby fbyVar2, zb.lud ludVar) {
    }

    public void ycx(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
    }

    public void ycx(Map<String, Object> map, float f, float f2) {
    }

    public void ycx(boolean z, boolean z2, boolean z3, int i2) {
        this.ul.ycx(this, z, z2, z3, i2);
    }

    public final void ycx(boolean z, int i2, String str, int i3, String str2, int i4) {
        if (this.ul.dy()) {
            return;
        }
        this.ul.ycx(this, z, i2, str, i3, str2, i4);
        ok.ycx(this.lt, z, i4);
    }

    public void ycx(tn tnVar, int i2, int i3) {
        this.lt = tnVar;
        this.jc = i2;
        this.ea = i3;
    }

    public void sya() {
    }

    public void sya(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        if (yzp()) {
            return;
        }
        zb.lud ludVar = new zb.lud(8, zbVar);
        ludVar.dj = zbVar.yi;
        zb zbVar2 = this.ul;
        if (zbVar2 != null) {
            zbVar2.zb(this, ludVar);
        }
    }

    public final void zb(Activity activity, zb.lud ludVar) {
        if (this.ycx) {
            return;
        }
        this.ycx = true;
        ycx(activity, ludVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.syc.dj.zb
    public void zb(int i2) {
    }

    public void zb(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        if (zbVar == null) {
            return;
        }
        try {
            int iAeu = this.ul.aeu();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("click_countdown_remaining", Math.max(iAeu, 0));
            com.bytedance.sdk.openadsdk.dj.sya.lud(this.lt, zbVar.lud, jSONObject);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "aO0omwY=", "VOAdmQKlaMWMT/RVjR+nLXXrNYE=", 597);
        }
        sya(zbVar);
    }
}
