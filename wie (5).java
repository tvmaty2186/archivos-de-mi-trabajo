package com.bytedance.sdk.openadsdk.component.reward.ycx;

import android.app.Activity;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.utils.tru;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.thx;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.oby;
import defpackage.yz0;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class wie {
    private com.bytedance.sdk.openadsdk.dj.ul av;
    private com.bytedance.sdk.openadsdk.core.syc.dj.ycx.InterfaceC0119ycx bhi;
    private long ea;
    private FrameLayout fby;
    private long jc;
    private final String jw;
    private final Activity lt;
    com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya lud;
    private boolean ok;
    private long pmi;
    private boolean ry;
    final boolean sya;
    private boolean thx;
    private boolean tn;
    private String uh;
    private final tn ul;
    private long wie;
    private final zb wwx;
    private boolean xkz;
    boolean zb;
    protected boolean ycx = false;
    protected boolean dj = false;
    private long syc = -1;
    private int dy = -1;
    private boolean dv = false;
    private int oty = 0;
    private float hf = 1.0f;
    private boolean tru = false;
    private volatile boolean rmf = false;
    private HashSet<String> htf = new HashSet<>();

    public wie(zb zbVar) {
        this.wwx = zbVar;
        this.lt = zbVar.yzp;
        this.ul = zbVar.zb;
        this.sya = zbVar.dj;
        this.jw = zbVar.lud;
    }

    private void zb(long j, long j2) {
        int iAbs = (int) Math.abs(((long) this.dy) - j);
        int i2 = this.dy;
        if (i2 < 0 || iAbs > 500 || i2 > j2 || iAbs >= 500 || this.htf.contains(this.uh)) {
            return;
        }
        if (this.dy > j) {
            com.bytedance.sdk.openadsdk.core.syc.sya().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.wie.1
                @Override // java.lang.Runnable
                public void run() {
                    wie.this.ifb();
                    wie.this.wwx.dv.ycx(wie.this.dy, wie.this.uh);
                }
            }, iAbs);
        } else {
            ifb();
            this.wwx.dv.ycx(this.dy, this.uh);
        }
        this.htf.add(this.uh);
    }

    private void zr() {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
        if (syaVar == null || syaVar.ea() == null) {
            return;
        }
        this.jc = this.lud.lt();
        if (this.lud.ea().sya() || !this.lud.ea().zb()) {
            this.lud.zb();
            this.lud.dj();
            this.ycx = true;
        }
    }

    public boolean aeu() {
        return this.rmf;
    }

    public boolean av() {
        return this.lud != null;
    }

    public boolean bhi() {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
        if (syaVar != null) {
            if (syaVar.ea() != null) {
                com.bykv.vk.openvk.ycx.ycx.ycx.ycx ycxVarEa = this.lud.ea();
                if (ycxVarEa.ul() || ycxVarEa.fby()) {
                    com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar2 = this.lud;
                    if (syaVar2 instanceof com.bytedance.sdk.openadsdk.core.syc.dj.ycx) {
                        ((com.bytedance.sdk.openadsdk.core.syc.dj.ycx) syaVar2).ifb();
                    }
                    return true;
                }
            } else if (ok()) {
                ycx(false);
                com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar3 = this.lud;
                if (syaVar3 instanceof com.bytedance.sdk.openadsdk.core.syc.dj.ycx) {
                    ((com.bytedance.sdk.openadsdk.core.syc.dj.ycx) syaVar3).ifb();
                }
                return true;
            }
        }
        return false;
    }

    public void dc() {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
        if (syaVar instanceof com.bytedance.sdk.openadsdk.core.syc.dj.ycx) {
            ((com.bytedance.sdk.openadsdk.core.syc.dj.ycx) syaVar).dwi();
        }
    }

    public void dj(boolean z) {
        this.tn = z;
        if (this.lud instanceof com.bytedance.sdk.openadsdk.core.syc.dj.ycx) {
            tn tnVar = this.ul;
            if (z) {
                ((com.bytedance.sdk.openadsdk.core.syc.dj.ycx) this.lud).zb(tnVar.ci().wwx());
            } else {
                tnVar.ci().jc(1);
                ((com.bytedance.sdk.openadsdk.core.syc.dj.ycx) this.lud).zb(1);
            }
        }
    }

    public int dv() {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
        if (syaVar != null) {
            return syaVar.jc();
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0041  */
    public double dwi() {
        double dLt;
        long jDj;
        com.bytedance.sdk.openadsdk.component.reward.ok okVar;
        thx thxVarOty = this.ul.oty();
        if (!com.bytedance.sdk.openadsdk.core.model.htf.dj(this.ul) || thxVarOty == null) {
            if (!com.bytedance.sdk.openadsdk.core.model.htf.fby(this.ul) || thxVarOty == null) {
                com.bykv.vk.openvk.ycx.ycx.ycx.sya.zb zbVarCi = this.ul.ci();
                dLt = zbVarCi != null ? zbVarCi.lt() * ((double) zbVarCi.wwx()) : 0.0d;
            } else {
                jDj = thxVarOty.dj();
            }
            okVar = this.wwx.xf;
            if (okVar != null) {
                okVar.ycx((long) dLt);
            }
            return dLt;
        }
        jDj = thxVarOty.zb();
        dLt = jDj;
        okVar = this.wwx.xf;
        if (okVar != null) {
            okVar.ycx((long) dLt);
        }
        return dLt;
    }

    public void dy() {
        try {
            if (lt()) {
                this.lud.zb();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuFUiBSvGFfvNJARkWjJgU3STw==", "VOAdlBavbA==", 285);
            com.bytedance.sdk.component.utils.htf.sya(yz0.i(th, new StringBuilder("RewardFullVideoPlayerManager onPause throw Exception :")), new Object[0]);
        }
    }

    public void ea() {
        this.rmf = false;
        tru truVar = this.wwx.nji;
        if (truVar != null) {
            truVar.removeMessages(300);
        }
    }

    public com.bykv.vk.openvk.ycx.ycx.ycx.zb.ycx fby() {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
        if (syaVar != null) {
            return syaVar instanceof com.bytedance.sdk.openadsdk.component.reward.dj ? ((com.bytedance.sdk.openadsdk.component.reward.dj) syaVar).wie() : syaVar.ok();
        }
        return null;
    }

    public long hf() {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
        if (syaVar == null) {
            return 0L;
        }
        return this.lud.ul() + syaVar.jw();
    }

    public void htf() {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
        if (syaVar != null) {
            syaVar.lud();
        }
    }

    public void ifb() {
        try {
            if (lt()) {
                this.dj = true;
                wwx();
            }
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuFUiBSvGFfvNJARkWjJgU3STw==", "S+84hgaae8iNb89NnhSzO23nKII=", 679);
            com.bytedance.sdk.component.utils.htf.sya("TTAD.RFVideoPlayerMag", "onPause throw Exception :" + e.getMessage());
        }
    }

    public boolean jc() {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
        return syaVar != null && syaVar.xkz();
    }

    public boolean jw() {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
        return (syaVar == null || syaVar.ea() == null || !this.lud.ea().ul()) ? false : true;
    }

    public void kgy() {
        this.dv = false;
        uh();
    }

    public boolean lt() {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
        return (syaVar == null || syaVar.ea() == null || !this.lud.ea().lt()) ? false : true;
    }

    public void lud(boolean z) {
        this.xkz = z;
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
        if (syaVar instanceof com.bytedance.sdk.openadsdk.core.syc.dj.ycx) {
            ((com.bytedance.sdk.openadsdk.core.syc.dj.ycx) syaVar).lt(z);
        }
    }

    public View nji() {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
        if (syaVar instanceof com.bytedance.sdk.openadsdk.core.syc.dj.ycx) {
            return (View) ((com.bytedance.sdk.openadsdk.core.syc.dj.ycx) syaVar).yzp();
        }
        return null;
    }

    public void oby() {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
        if (syaVar instanceof com.bytedance.sdk.openadsdk.core.syc.dj.ycx) {
            ((com.bytedance.sdk.openadsdk.core.syc.dj.ycx) syaVar).kgy();
        }
    }

    public boolean ok() {
        return this.ycx;
    }

    public int oty() {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
        if (syaVar != null) {
            return syaVar.fby();
        }
        return 0;
    }

    public com.bykv.vk.openvk.ycx.ycx.ycx.ycx pmi() {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
        if (syaVar != null) {
            return syaVar.ea();
        }
        return null;
    }

    public boolean rl() {
        return this.ok;
    }

    public boolean rmf() {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
        return syaVar != null && syaVar.ea() == null;
    }

    public boolean rmy() {
        return this.zb;
    }

    public long ry() {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
        return syaVar != null ? syaVar.lt() : this.jc;
    }

    public long syc() {
        return this.jc;
    }

    public void sz() {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
        if (syaVar instanceof com.bytedance.sdk.openadsdk.core.syc.dj.ycx) {
            ((com.bytedance.sdk.openadsdk.core.syc.dj.ycx) syaVar).oby();
        }
    }

    public void thx() {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
        if (syaVar != null) {
            syaVar.sya();
        }
    }

    public long tn() {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
        if (syaVar != null) {
            return syaVar.jw();
        }
        return 0L;
    }

    public long tru() {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
        if (syaVar != null) {
            return syaVar.jw();
        }
        return 0L;
    }

    public void uh() {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
        if (syaVar == null) {
            return;
        }
        syaVar.dj();
        this.lud = null;
    }

    public boolean ul() {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
        return syaVar != null && syaVar.ry();
    }

    public long wie() {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
        if (syaVar != null) {
            return syaVar.ul();
        }
        return 0L;
    }

    public void wwx() {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
        if (syaVar != null) {
            syaVar.zb();
        }
    }

    public long xkz() {
        return this.ea;
    }

    public void xym() {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
        if (syaVar == null || syaVar.ea() == null) {
            return;
        }
        this.jc = this.lud.lt();
        htf();
        ycx(true);
        this.ok = true;
    }

    public void xz() {
        int i2 = this.oty;
        if (i2 == 1 || i2 == 2) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("switch", 0);
                ycx(jSONObject);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuFUiBSvGFfvNJARkWjJgU3STw==", "VOAegQysWcuBU+RNiRSk", 587);
                com.bytedance.sdk.component.utils.htf.ycx("TTAD.RFVideoPlayerMag", "onStopPlaySpeed: ", th);
            }
        }
    }

    public boolean ycx(JSONObject jSONObject) {
        int i2;
        if (this.lud == null || jSONObject == null || !((i2 = this.oty) == 1 || i2 == 2)) {
            this.dv = false;
            return false;
        }
        int iOptInt = jSONObject.optInt("switch", 0);
        float fOptDouble = (float) jSONObject.optDouble("speed", 0.0d);
        this.hf = fOptDouble;
        if (fOptDouble <= 0.0f && this.wwx.zb.zg() != null) {
            this.hf = this.wwx.zb.zg().ycx();
        }
        if (iOptInt == 0) {
            this.hf = 1.0f;
            if (this.dv) {
                long jCurrentTimeMillis = (System.currentTimeMillis() - this.pmi) + this.wie;
                this.wie = jCurrentTimeMillis;
                com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
                if (syaVar != null) {
                    syaVar.ycx(jCurrentTimeMillis);
                }
                com.bytedance.sdk.openadsdk.core.syc.dj.zb zbVar = this.wwx.dwi;
                if (zbVar != null) {
                    zbVar.dj(false);
                }
            }
        } else if (iOptInt == 1 && !this.dv) {
            this.pmi = System.currentTimeMillis();
            com.bytedance.sdk.openadsdk.core.syc.dj.zb zbVar2 = this.wwx.dwi;
            if (zbVar2 != null) {
                zbVar2.dj(true);
            }
        }
        this.dv = iOptInt == 1;
        if (this.oty == 1) {
            return true;
        }
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar2 = this.lud;
        if (syaVar2 == null) {
            return false;
        }
        return syaVar2.ycx(this.hf);
    }

    public void yi() {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
        if (syaVar != null) {
            syaVar.ycx();
        }
    }

    public boolean yzp() {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
        if (syaVar == null || syaVar.ea() == null) {
            return false;
        }
        return this.lud.ea().ycx();
    }

    public boolean sya() {
        return this.dv;
    }

    public void sya(boolean z) {
        this.zb = z;
    }

    public com.bytedance.sdk.openadsdk.dj.ul lud() {
        return this.av;
    }

    public boolean dj() {
        int i2;
        boolean z = this.tru;
        boolean z2 = this.dv;
        if (z) {
            return z2 && this.oty == 1;
        }
        return z2 && ((i2 = this.oty) == 2 || i2 == 1);
    }

    public long zb() {
        return this.wie;
    }

    public void zb(long j) {
        this.jc = j;
    }

    public void zb(boolean z) {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
        if (syaVar != null) {
            syaVar.zb();
            this.ry = z;
        }
    }

    public void zb(com.bytedance.sdk.openadsdk.core.syc.dj.zb zbVar) {
        if (!bhi() || zbVar == null) {
            return;
        }
        zbVar.ycx(syc(), true);
    }

    public long ycx() {
        return this.syc;
    }

    public void ycx(long j) {
        this.syc = j;
    }

    public void ycx(FrameLayout frameLayout, com.bytedance.sdk.openadsdk.dj.ul ulVar) {
        if (this.thx) {
            return;
        }
        this.thx = true;
        this.fby = frameLayout;
        if (this.ul.zg() != null) {
            this.oty = this.ul.zg().zb();
            this.hf = this.ul.zg().ycx();
        }
        this.av = ulVar;
        if (tn.lud(this.ul)) {
            this.tru = true;
            this.lud = new com.bytedance.sdk.openadsdk.core.syc.dj.ycx(this.lt, this.fby, this.ul, ulVar);
            dj(this.tn);
            com.bytedance.sdk.openadsdk.core.syc.dj.ycx.InterfaceC0119ycx interfaceC0119ycx = this.bhi;
            if (interfaceC0119ycx != null) {
                ((com.bytedance.sdk.openadsdk.core.syc.dj.ycx) this.lud).ycx(interfaceC0119ycx);
            }
            ((com.bytedance.sdk.openadsdk.core.syc.dj.ycx) this.lud).lt(this.xkz);
            return;
        }
        this.tru = false;
        com.bytedance.sdk.openadsdk.component.reward.dj djVar = new com.bytedance.sdk.openadsdk.component.reward.dj(this.ul, ulVar);
        this.lud = djVar;
        com.bytedance.sdk.openadsdk.core.syc.dj.ycx.InterfaceC0119ycx interfaceC0119ycx2 = this.bhi;
        if (interfaceC0119ycx2 != null) {
            djVar.ycx(interfaceC0119ycx2);
        }
    }

    public void ycx(com.bytedance.sdk.openadsdk.dj.ul ulVar) {
        this.av = ulVar;
    }

    public void ycx(long j, long j2) {
        this.ea = j;
        if (this.rmf && (yzp() || lt() || j > 0)) {
            ea();
        }
        zb(j, j2);
    }

    public void ycx(int i2, String str) {
        this.dy = i2;
        this.uh = str;
    }

    public void ycx(boolean z) {
        this.ycx = z;
    }

    public void ycx(int i2, int i3) {
        if (this.lud != null) {
            com.bytedance.sdk.openadsdk.dj.lud.zb.syc.ycx ycxVar = new com.bytedance.sdk.openadsdk.dj.lud.zb.syc.ycx();
            ycxVar.sya(wie());
            ycxVar.dj(hf());
            ycxVar.zb(ry());
            ycxVar.ycx(i2);
            ycxVar.zb(i3);
            com.bytedance.sdk.openadsdk.dj.lud.ycx.ycx.dj(this.lud.ok(), ycxVar);
        }
    }

    public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya.ycx ycxVar) {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
        if (syaVar != null) {
            syaVar.ycx(ycxVar);
        }
    }

    public void ycx(boolean z, String str) {
        com.bykv.vk.openvk.ycx.ycx.ycx.dj.sya syaVar = this.lud;
        if (syaVar != null) {
            syaVar.ycx(z, str);
        }
    }

    public void ycx(String str, boolean z) {
        if (this.lud != null) {
            long jRy = ry();
            if (this.ul.uf()) {
                jRy = this.wwx.lt();
            }
            long j = jRy;
            JSONObject jSONObjectYcx = oby.ycx(this.ul, this.lud.ul(), this.lud.ea());
            try {
                jSONObjectYcx.put("auto_click", z);
                if (!z) {
                    zb zbVar = this.wwx;
                    com.bytedance.sdk.openadsdk.dj.sya.ycx(jSONObjectYcx, zbVar.dj ? zbVar.zb.jxj() : zbVar.zb.jvd(), (int) j);
                }
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuFUiBSvGFfvNJARkWjJgU3STw==", "SOsjkTC3YNejRt5ehzS2LVX6", 438);
            }
            com.bytedance.sdk.openadsdk.dj.sya.ycx(this.ul, this.jw, str, j, dv(), jSONObjectYcx, this.av);
            hf();
            dv();
        }
        dc();
    }

    public boolean ycx(long j, boolean z, Map<String, Object> map, com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar) {
        boolean zYcx;
        boolean zAv = av();
        zb zbVar2 = this.wwx;
        boolean z2 = false;
        if (!zAv) {
            com.bytedance.sdk.openadsdk.dj.jc.ycx(zbVar2.zb, "show_ad_fail", zbVar2.lud, "video_controller_not_ready");
            return false;
        }
        if (com.bytedance.sdk.openadsdk.core.model.htf.dj(zbVar2.zb) || com.bytedance.sdk.openadsdk.core.model.htf.fby(this.wwx.zb)) {
            return true;
        }
        if (!z || !rmf()) {
            ycx(zbVar);
        }
        try {
            zYcx = ycx(j, this.wwx.yi);
            try {
                this.ok = false;
            } catch (Exception e) {
                e = e;
                z2 = zYcx;
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuFUiBSvGFfvNJARkWjJgU3STw==", "S+IsjDW1bcKP", 506);
                Log.e("TTAD.RFVideoPlayerMag", "playVideo: ", e);
                zYcx = z2;
            }
        } catch (Exception e2) {
            e = e2;
        }
        if (zYcx && !z) {
            this.wwx.hf.ycx(map);
        } else if (!zYcx) {
            zb zbVar3 = this.wwx;
            com.bytedance.sdk.openadsdk.dj.jc.ycx(zbVar3.zb, "show_ad_fail", zbVar3.lud, "video_play_fail");
        }
        return zYcx;
    }

    public void ycx(com.bytedance.sdk.openadsdk.component.reward.zb.zb zbVar) {
        if (this.wwx.jw.get()) {
            return;
        }
        zb zbVar2 = this.wwx;
        if (zbVar2.xym && !av.sya(zbVar2.zb)) {
            boolean zLud = tn.lud(this.wwx.zb);
            boolean zDj = this.wwx.dv.dj();
            int iXkz = com.bytedance.sdk.openadsdk.core.pmi.dj().xkz(String.valueOf(this.wwx.lt));
            if ((!zLud && iXkz == 1 && zDj) || com.bytedance.sdk.openadsdk.core.model.htf.dj(this.wwx.zb) || com.bytedance.sdk.openadsdk.core.model.htf.fby(this.wwx.zb) || this.dj || !zbVar.lud()) {
                return;
            }
            this.wwx.thx.ea();
            Message messageObtain = Message.obtain();
            messageObtain.what = 300;
            this.wwx.nji.sendMessageDelayed(messageObtain, ((long) com.bytedance.sdk.openadsdk.core.pmi.dj().zr()) * 1000);
            this.rmf = true;
        }
    }

    private boolean ycx(long j, boolean z) {
        if (this.lud == null || this.ul.ci() == null) {
            return false;
        }
        com.bytedance.sdk.openadsdk.core.syc.ycx.zb zbVarLt = tn.lt(this.ul);
        zbVarLt.zb(this.ul.m336if());
        zbVarLt.zb(this.fby.getWidth());
        zbVarLt.sya(this.fby.getHeight());
        zbVarLt.sya(this.ul.pks());
        zbVarLt.ycx(j);
        zbVarLt.ycx(z);
        return this.lud.ycx(zbVarLt);
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.syc.dj.zb zbVar) {
        try {
            this.dj = false;
            if (ok()) {
                zr();
                zb(zbVar);
            } else if (jw()) {
                thx();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuFUiBSvGFfvNJARkWjJgU3STw==", "WOEjgQqyfMKmWNhQqQmwOl79PqMKuX4=", 699);
            com.bytedance.sdk.component.utils.htf.sya("TTAD.RFVideoPlayerMag", "onContinue throw Exception :" + th.getMessage());
        }
    }

    public void ycx(boolean z, com.bytedance.sdk.openadsdk.core.syc.dj.zb zbVar, boolean z2) {
        if (this.ry || !(!z2 || z || this.dj)) {
            if (jw()) {
                thx();
                Log.i("TTAD.RFVideoPlayerMag", "resumeOrRestartVideo: continue play");
            } else {
                zr();
                zb(zbVar);
                Log.i("TTAD.RFVideoPlayerMag", "resumeOrRestartVideo: recreate video player & exec play");
            }
            this.ry = false;
        }
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.syc.dj.ycx.InterfaceC0119ycx interfaceC0119ycx) {
        this.bhi = interfaceC0119ycx;
    }
}
