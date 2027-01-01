package com.bytedance.sdk.openadsdk.component.reward.ycx;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.tru;
import com.bytedance.sdk.openadsdk.core.model.tn;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb {
    public final xkz aeu;
    public boolean aq;
    public com.bytedance.sdk.openadsdk.ry.jc av;
    public int bba;
    public boolean bh;
    public final dj bhi;
    public com.bytedance.sdk.openadsdk.component.reward.top.sya bjp;
    public final boolean dc;
    private long dfk;
    public final boolean dj;
    public boolean dqs;
    public int duz;
    public final com.bytedance.sdk.openadsdk.component.reward.view.jw dv;
    public final com.bytedance.sdk.openadsdk.core.syc.dj.zb dwi;
    public final AtomicBoolean dy;
    public final AtomicBoolean ea;
    public int fby;
    public com.bytedance.sdk.openadsdk.utils.xkz giw;
    public final ea hf;
    public boolean hpv;
    public final AtomicBoolean htf;
    public final com.bytedance.sdk.openadsdk.component.reward.view.fby ifb;
    public int iq;
    public final AtomicBoolean jc;
    public final AtomicBoolean jw;
    public final com.bytedance.sdk.openadsdk.component.reward.view.ea kgy;
    public final int lt;
    public final String lud;
    public boolean lv;
    public float mp;
    public final tru nji;
    public boolean nzi;
    public final Context oby;
    public final AtomicBoolean ok;
    public final ok oty;
    public final AtomicBoolean pmi;
    private long py;
    private int qn;
    public int rl;
    public final pmi rmf;
    public final lt rmy;
    public final AtomicBoolean ry;
    public boolean sg;
    public final boolean sya;
    public final AtomicBoolean syc;
    public String sz;

    @NonNull
    public final wie thx;
    public final jw tn;
    public final ul tru;
    public boolean tx;
    public int uf;
    public boolean ufy;
    public final AtomicBoolean uh;
    public long ui;
    private String ujb;
    public int ul;
    public com.bytedance.sdk.openadsdk.component.reward.zb.zb ur;

    @Nullable
    public com.bytedance.sdk.openadsdk.activity.single.fby uu;
    public boolean uz;
    public final AtomicBoolean wie;
    public boolean wk;
    public boolean wr;
    public final lud wwx;
    public com.bytedance.sdk.openadsdk.component.reward.ok xf;
    public final AtomicBoolean xkz;
    public boolean xym;

    @NonNull
    public final ry xz;
    public final int ycx;
    public boolean yi;

    @NonNull
    public final Activity yzp;
    public tn zb;
    private int zk;
    public boolean zr;

    public zb(@NonNull Activity activity, tru truVar, @NonNull tn tnVar, com.bytedance.sdk.openadsdk.core.syc.dj.zb zbVar, int i2, @Nullable zb zbVar2) {
        this.ul = 0;
        this.fby = 0;
        this.jw = new AtomicBoolean(false);
        this.jc = new AtomicBoolean(false);
        this.ea = new AtomicBoolean(false);
        this.ok = new AtomicBoolean(false);
        this.ry = new AtomicBoolean(false);
        this.xkz = new AtomicBoolean(false);
        this.syc = new AtomicBoolean(false);
        this.dy = new AtomicBoolean(false);
        this.wie = new AtomicBoolean(false);
        this.pmi = new AtomicBoolean(false);
        this.uh = new AtomicBoolean(false);
        this.htf = new AtomicBoolean(false);
        this.xym = false;
        this.bba = 1;
        this.ui = 0L;
        this.uu = null;
        this.tx = true;
        this.nzi = false;
        this.wk = false;
        this.zk = -1;
        this.ujb = "";
        this.qn = 0;
        this.yzp = activity;
        this.dwi = zbVar;
        Context contextYcx = com.bytedance.sdk.openadsdk.core.pmi.ycx();
        this.oby = contextYcx;
        this.zb = tnVar;
        this.ycx = i2;
        this.ufy = zbVar2 != null;
        this.wr = i2 == 0 || i2 == 1;
        this.dc = i2 == 0 || i2 == 2;
        this.nji = truVar;
        boolean z = tnVar.qn().getDurationSlotType() == 7;
        this.dj = z;
        String str = z ? "rewarded_video" : "fullscreen_interstitial_ad";
        this.lud = str;
        this.dqs = tnVar.lt();
        int iKsy = tnVar.ksy();
        this.lt = iKsy;
        this.yi = com.bytedance.sdk.openadsdk.core.pmi.dj().pmi(String.valueOf(iKsy));
        this.sya = com.bytedance.sdk.openadsdk.core.settings.ea.zb().syc(String.valueOf(iKsy));
        this.oty = new ok(this);
        this.kgy = i2 == 2 ? new com.bytedance.sdk.openadsdk.component.reward.view.ok(this) : tnVar.lt() ? new com.bytedance.sdk.openadsdk.component.reward.view.ea(this) : new com.bytedance.sdk.openadsdk.component.reward.view.jc(this);
        this.ifb = new com.bytedance.sdk.openadsdk.component.reward.view.fby(this);
        this.thx = new wie(this);
        this.wwx = new lud(tnVar, str, contextYcx, activity);
        this.tn = new jw(this, tnVar);
        com.bytedance.sdk.openadsdk.component.reward.view.jw jwVar = zbVar2 != null ? zbVar2.dv : new com.bytedance.sdk.openadsdk.component.reward.view.jw(this);
        this.dv = jwVar;
        jwVar.ycx(this);
        this.rmf = new pmi(this);
        this.aeu = new xkz(this);
        this.xz = new ry(this);
        this.rmy = new lt(this);
        this.hf = new ea(this);
        ul ulVar = zbVar2 != null ? zbVar2.tru : new ul(this);
        this.tru = ulVar;
        ulVar.ycx(this);
        this.bhi = new dj(this);
        this.av = new com.bytedance.sdk.openadsdk.ry.jc(contextYcx);
        jc();
    }

    private void jc() {
        com.bytedance.sdk.openadsdk.utils.xkz xkzVarYcx = com.bytedance.sdk.openadsdk.utils.jw.ycx(this.yzp, new com.bytedance.sdk.openadsdk.utils.jw.ycx() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.zb.1
            @Override // com.bytedance.sdk.openadsdk.utils.jw.ycx
            public View ycx() {
                com.bytedance.sdk.openadsdk.component.reward.view.ea eaVar = zb.this.kgy;
                if (eaVar != null) {
                    return eaVar.ea();
                }
                return null;
            }

            @Override // com.bytedance.sdk.openadsdk.utils.jw.ycx
            public void zb() {
                ry ryVar = zb.this.xz;
                if (ryVar != null) {
                    ryVar.lud();
                }
            }
        });
        this.giw = xkzVarYcx;
        xkzVarYcx.ycx(new com.bytedance.sdk.openadsdk.utils.syc() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.zb.2
            @Override // com.bytedance.sdk.openadsdk.utils.syc
            public void ycx() {
                com.bytedance.sdk.openadsdk.component.dj.zb.ycx("force_button_tracker", "show", zb.this.zb);
            }
        });
    }

    public void dj() {
        this.py = SystemClock.elapsedRealtime();
    }

    public com.bytedance.sdk.openadsdk.dj.ul fby() {
        if (!this.zb.lt()) {
            com.bytedance.sdk.openadsdk.dj.ul ulVar = new com.bytedance.sdk.openadsdk.dj.ul();
            ulVar.ycx(System.currentTimeMillis(), 1.0f);
            return ulVar;
        }
        com.bytedance.sdk.openadsdk.component.reward.view.jw jwVar = this.dv;
        if (jwVar != null && jwVar.ycx() != null) {
            return this.dv.ycx().getAdShowTime();
        }
        com.bytedance.sdk.openadsdk.dj.ul ulVar2 = new com.bytedance.sdk.openadsdk.dj.ul();
        ulVar2.ycx(System.currentTimeMillis(), 1.0f);
        return ulVar2;
    }

    public Map<String, Object> jw() {
        tn tnVar;
        HashMap map = new HashMap();
        if (this.dv != null && (tnVar = this.zb) != null && tnVar.aq() == 2) {
            map.put("dynamic_show_type", Integer.valueOf(this.dv.ea()));
            JSONObject jSONObjectYcx = this.dv.ycx((JSONObject) null);
            if (jSONObjectYcx != null) {
                Iterator<String> itKeys = jSONObjectYcx.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    try {
                        map.put(next, jSONObjectYcx.get(next));
                    } catch (JSONException e) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRvRSggWlME8=", "XOs5sBuoe8atS8c=", 276);
                    }
                }
            }
        }
        return map;
    }

    public long lt() {
        return (SystemClock.elapsedRealtime() - this.py) + this.dfk;
    }

    public void lud() {
        if (this.py <= 0) {
            this.py = SystemClock.elapsedRealtime();
        }
        this.dfk = (SystemClock.elapsedRealtime() - this.py) + this.dfk;
    }

    public boolean sya() {
        return this.qn != 0;
    }

    public boolean ul() {
        com.bytedance.sdk.openadsdk.activity.single.fby fbyVar;
        return !this.sg || (fbyVar = this.uu) == null || !(fbyVar instanceof com.bytedance.sdk.openadsdk.activity.single.lud) || ((com.bytedance.sdk.openadsdk.activity.single.lud) fbyVar).ycx;
    }

    public void ycx(boolean z) {
        this.lv = z;
        this.xz.dj(z);
    }

    public int zb() {
        return this.zk;
    }

    public void ycx(int i2, String str, int i3) {
        this.zk = i2;
        this.ujb = str;
        this.qn = i3;
    }

    public int ycx() {
        return this.qn;
    }

    public zb(@NonNull Activity activity, tru truVar, @NonNull tn tnVar, com.bytedance.sdk.openadsdk.core.syc.dj.zb zbVar, int i2) {
        this(activity, truVar, tnVar, zbVar, i2, null);
    }
}
