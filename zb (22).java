package com.bytedance.sdk.openadsdk.activity.single;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.component.reward.ok;
import com.bytedance.sdk.openadsdk.component.reward.pmi;
import com.bytedance.sdk.openadsdk.component.reward.wie;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.dv;
import com.bytedance.sdk.openadsdk.core.model.htf;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.ry.jc;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb {
    private static com.bytedance.sdk.openadsdk.ycx.sya.zb sya;
    private static com.bytedance.sdk.openadsdk.ycx.lud.ycx zb;
    private final tn dj;
    private Runnable dy;
    private com.bytedance.sdk.openadsdk.activity.single.sya ea;
    private com.bytedance.sdk.openadsdk.ycx.sya.zb fby;
    private final boolean htf;
    private final boolean jc;
    private final boolean jw;
    private final jc lt;
    private final boolean ok;
    private boolean pmi;
    private Activity ry;
    private Bundle syc;
    private boolean uh;
    private com.bytedance.sdk.openadsdk.ycx.lud.ycx ul;
    private int xkz;
    public ok ycx;
    private final Bundle lud = new Bundle();
    private final com.bytedance.sdk.openadsdk.component.reward.ycx.ok.zb wie = new com.bytedance.sdk.openadsdk.component.reward.ycx.ok.zb();
    private final boolean thx = com.bytedance.sdk.openadsdk.dv.lud.ea();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class lud {
        public boolean dj;
        public boolean lud;
        public final com.bytedance.sdk.openadsdk.component.reward.ycx.zb sya;
        public final Bundle ycx = new Bundle();
        public final int zb;

        public lud(int i2, com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
            this.zb = i2;
            this.sya = zbVar;
        }

        public String toString() {
            return super.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class sya implements Runnable {
        private final tn ycx;

        public sya(tn tnVar) {
            this.ycx = tnVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.ycx.oiz() || tn.ul(this.ycx)) {
                return;
            }
            if (this.ycx.um()) {
                if (com.bytedance.sdk.openadsdk.utils.zb.sya()) {
                    pmi.ycx(com.bytedance.sdk.openadsdk.core.pmi.ycx()).ycx(this.ycx.qn());
                    return;
                } else {
                    wie.ycx(com.bytedance.sdk.openadsdk.core.pmi.ycx()).ycx(this.ycx.qn());
                    return;
                }
            }
            if (com.bytedance.sdk.openadsdk.utils.zb.sya()) {
                com.bytedance.sdk.openadsdk.component.reward.ul.ycx(com.bytedance.sdk.openadsdk.core.pmi.ycx()).ycx(this.ycx.qn());
            } else {
                com.bytedance.sdk.openadsdk.component.reward.lt.ycx(com.bytedance.sdk.openadsdk.core.pmi.ycx()).ycx(this.ycx.qn());
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx extends AbstractC0086zb {
        public ycx(zb zbVar, tn tnVar, com.bytedance.sdk.openadsdk.component.reward.top.sya syaVar) {
            super(zbVar, tnVar, syaVar);
        }

        @Override // com.bytedance.sdk.openadsdk.activity.single.zb.AbstractC0086zb
        public int ycx(tn tnVar) {
            if (tnVar != null) {
                return tnVar.jl();
            }
            return 5;
        }
    }

    public zb(Activity activity, tn tnVar, boolean z) {
        this.dj = tnVar;
        this.uh = z;
        this.ry = activity;
        this.lt = new jc(activity.getApplicationContext());
        boolean zXym = tnVar.xym();
        this.jw = zXym;
        this.jc = zXym && 39 == tnVar.iq();
        this.ok = zXym && 40 == tnVar.iq();
        int iIq = tnVar.iq();
        if (iIq == 43 || iIq == 44) {
            this.ea = new com.bytedance.sdk.openadsdk.activity.single.dj(this.ry, tnVar, this);
        } else {
            this.ea = new jw(this.ry, tnVar, this);
        }
        this.htf = com.bytedance.sdk.openadsdk.dv.lud.ycx("adapt_decor_size", 0) == 1;
        this.ea.ycx();
        xz();
    }

    private void xz() {
        if (this.dj.um()) {
            this.ycx = new ok(new ok.ycx() { // from class: com.bytedance.sdk.openadsdk.activity.single.zb.1
                @Override // com.bytedance.sdk.openadsdk.component.reward.ok.ycx
                public void ycx(int i2, boolean z) {
                    fby fbyVarJc;
                    if (zb.this.ea().getBoolean("reward_verify", false) || zb.this.dy()) {
                        return;
                    }
                    if ((z || !zb.this.ok()) && (fbyVarJc = zb.this.jc()) != null) {
                        fbyVarJc.sya(i2);
                    }
                }
            });
        }
    }

    public int aeu() {
        return this.ea.fby();
    }

    public void av() {
        this.ea.pmi();
    }

    public void bhi() {
        this.ea.wie();
    }

    public boolean dj() {
        if (this.dj != null && this.jw) {
            return this.jc || this.ok;
        }
        return false;
    }

    public fby dv() {
        return this.ea.ry();
    }

    public boolean dy() {
        tn tnVar = this.dj;
        return tnVar != null && tnVar.dc();
    }

    public Bundle ea() {
        return this.lud;
    }

    public void fby() {
        this.ea.jw();
    }

    public boolean hf() {
        return this.pmi;
    }

    public void htf() {
        this.dj.fby(true);
        this.ea.dy();
    }

    public fby jc() {
        return this.ea.ea();
    }

    public int jw() {
        return this.ea.jc();
    }

    public void lt() {
        Activity activity = this.ry;
        if (activity != null) {
            activity.finish();
        }
    }

    public void lud(TTAdActivity tTAdActivity) {
        this.xkz = 6;
        this.ea.ycx(tTAdActivity);
        this.wie.ycx(tTAdActivity);
        this.ry = null;
    }

    public boolean ok() {
        return this.dj.wie();
    }

    public boolean oty() {
        return this.ea instanceof com.bytedance.sdk.openadsdk.activity.single.dj;
    }

    public boolean pmi() {
        return this.dj.nji();
    }

    public void rmf() {
        this.ea.uh();
    }

    public void ry() {
        com.bytedance.sdk.openadsdk.ycx.lud.ycx ycxVar = this.ul;
        if (ycxVar != null) {
            ycxVar.onAdClicked();
            return;
        }
        com.bytedance.sdk.openadsdk.ycx.sya.zb zbVar = this.fby;
        if (zbVar != null) {
            zbVar.onAdClicked();
        }
    }

    public void sya(TTAdActivity tTAdActivity) {
        this.xkz = 4;
        this.ea.sya();
        ok okVar = this.ycx;
        if (okVar != null) {
            okVar.ycx();
        }
    }

    public void syc() {
        if (pmi()) {
            return;
        }
        htf();
        Objects.toString(this.ul);
        Objects.toString(this.fby);
        com.bytedance.sdk.openadsdk.ycx.lud.ycx ycxVar = this.ul;
        if (ycxVar != null) {
            ycxVar.ycx();
        } else {
            com.bytedance.sdk.openadsdk.ycx.sya.zb zbVar = this.fby;
            if (zbVar != null) {
                zbVar.ycx();
            } else {
                fby fbyVarJc = jc();
                com.bytedance.sdk.openadsdk.dj.jc.ycx(this.dj, "show", fbyVarJc != null ? fbyVarJc.oby() : 0);
            }
        }
        Runnable runnable = this.dy;
        if (runnable != null) {
            runnable.run();
            this.dy = null;
        }
    }

    public jc thx() {
        return this.lt;
    }

    public com.bytedance.sdk.openadsdk.component.reward.top.sya tn() {
        return this.ea.ok();
    }

    public List<tn> tru() {
        return this.ea.syc();
    }

    public boolean uh() {
        return this.ea.dj();
    }

    public Activity ul() {
        com.bytedance.sdk.openadsdk.activity.single.sya syaVar = this.ea;
        return syaVar == null ? this.ry : syaVar.ycx;
    }

    public void wie() {
        tn tnVar = this.dj;
        if (tnVar != null) {
            tnVar.jw(true);
        }
        ok okVar = this.ycx;
        if (okVar != null) {
            okVar.sya();
        }
    }

    public boolean wwx() {
        return this.ea.lud();
    }

    public void xkz() {
        com.bytedance.sdk.openadsdk.ycx.lud.ycx ycxVar = this.ul;
        if (ycxVar != null) {
            ycxVar.zb();
            return;
        }
        com.bytedance.sdk.openadsdk.ycx.sya.zb zbVar = this.fby;
        if (zbVar != null) {
            zbVar.zb();
        } else {
            fby fbyVarJc = jc();
            com.bytedance.sdk.openadsdk.dj.jc.ycx(this.dj, "close", fbyVarJc != null ? fbyVarJc.oby() : 0);
        }
    }

    public void ycx(final fby fbyVar, final boolean z, final int i2, final String str, final int i3, final String str2, final int i4) {
        Activity activity;
        if (!pmi()) {
            this.dy = new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.single.zb.2
                @Override // java.lang.Runnable
                public void run() {
                    zb.this.ycx(fbyVar, z, i2, str, i3, str2, i4);
                }
            };
            return;
        }
        if (dy()) {
            return;
        }
        wie();
        if (this.ul == null || (activity = this.ry) == null) {
            ok.ycx(this.dj, false, i4);
        } else {
            activity.runOnUiThread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.single.zb.3
                @Override // java.lang.Runnable
                public void run() {
                    zb.this.ul.ycx(z, i2, str, i3, str2);
                }
            });
            ok.ycx(this.dj, z, i4);
        }
    }

    public void zb(fby fbyVar) {
        fbyVar.ycx(this.ry, this.syc);
        int i2 = this.xkz;
        if (i2 == 2) {
            fbyVar.ry();
            return;
        }
        if (i2 == 3) {
            fbyVar.ry();
            fbyVar.sya();
            fbyVar.sya(true);
        } else if (i2 == 4) {
            fbyVar.sya(false);
            fbyVar.xkz();
        } else {
            if (i2 != 5) {
                return;
            }
            fbyVar.dj();
        }
    }

    public boolean sya() {
        return this.ok;
    }

    public boolean lud() {
        return this.jw;
    }

    public void sya(boolean z) {
        this.pmi = z;
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.single.zb$zb, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static abstract class AbstractC0086zb implements Handler.Callback {
        private boolean av;
        private int bhi;
        private int dc;
        protected int dj;
        private int dv;
        private boolean dwi;
        private boolean dy;
        private final com.bytedance.sdk.openadsdk.component.reward.top.sya ea;
        private boolean hf;
        private int htf;
        private boolean ifb;
        private int kgy;
        protected int lt;
        protected int lud;
        private int nji;
        private int oby;
        private final Context ok;
        private int oty;
        private float pmi;
        private int rmf;
        private int rmy;
        protected float sya;
        private boolean syc;
        private boolean sz;
        private int thx;
        private int tn;
        private boolean tru;
        private boolean wie;
        private int wwx;
        private boolean xkz;
        private boolean xym;
        private int xz;
        protected final zb ycx;
        private boolean yi;
        private boolean yzp;
        protected tn zb;
        private final Handler jc = new Handler(Looper.getMainLooper(), this);
        private final int ry = 1000;
        protected int ul = -1;
        private int uh = 1000;
        private boolean aeu = false;
        boolean fby = false;
        public int jw = -1;

        public AbstractC0086zb(zb zbVar, tn tnVar, com.bytedance.sdk.openadsdk.component.reward.top.sya syaVar) {
            this.ycx = zbVar;
            this.zb = tnVar;
            this.ea = syaVar;
            this.ok = syaVar.getContext();
            this.dj = ycx(tnVar);
        }

        private void ea() {
            if (this.ycx.uh()) {
                this.ea.showSkipButton();
                this.syc = true;
            } else {
                this.dy = true;
                this.ea.showCloseButton();
            }
            this.ea.setShowPlayableNextAd(false, this.zb);
        }

        private void jc() {
            int i2 = this.ul;
            if (i2 > 0) {
                this.ul = i2 - 1;
            }
            if (this.ul == 0 && this.wie) {
                this.wie = false;
                zb zbVar = this.ycx;
                if (zbVar == null || zbVar.jc() == null) {
                    return;
                }
                fby fbyVarJc = this.ycx.jc();
                if (fbyVarJc instanceof com.bytedance.sdk.openadsdk.activity.single.lud) {
                    ((com.bytedance.sdk.openadsdk.activity.single.lud) fbyVarJc).thx();
                }
            }
        }

        private void ok() {
            com.bytedance.sdk.openadsdk.component.reward.top.sya syaVar;
            if (this.av || this.syc || this.dy || (syaVar = this.ea) == null) {
                return;
            }
            syaVar.setShowEndCardNextAd(true, this.zb);
        }

        private void ry() {
            int i2 = this.rmy;
            int i3 = this.oby;
            boolean z = this.yi;
            int i4 = this.dc;
            int i5 = this.nji;
            if (i2 < i3 || z) {
                return;
            }
            if (i4 >= i5) {
                this.sz = false;
            } else {
                this.dc = i4 + 1;
                xkz();
            }
        }

        private void xkz() {
            fby fbyVarJc;
            this.yi = true;
            this.rmy = 0;
            zb zbVar = this.ycx;
            if (zbVar == null || (fbyVarJc = zbVar.jc()) == null || fbyVarJc.hpv()) {
                return;
            }
            ok();
        }

        public void dj() {
            if (this.syc || this.dy) {
                return;
            }
            ycx(-1);
            this.aeu = true;
            com.bytedance.sdk.openadsdk.component.reward.top.sya syaVar = this.ea;
            if (syaVar != null) {
                syaVar.setCountDownFor1InN("", -1);
                this.ea.setShowEndCardNextAd(true, this.zb);
            }
        }

        public void fby() {
            if (this.sz) {
                ok();
                this.yi = false;
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(@NonNull Message message) {
            int i2 = message.what;
            if (i2 == 1 || i2 == 2) {
                ycx(message);
            } else if (i2 == 3) {
                if (this.ul > 0) {
                    jc();
                    if (this.ul >= 0) {
                        ycx(message.what, 1000);
                    }
                }
            } else if (i2 == 4) {
                if (this.xym) {
                    lud();
                    if (this.xym && !this.av) {
                        ycx(message.what, 1000);
                    }
                }
            } else if (i2 == 5 && this.sz) {
                ul();
                if (this.sz && !this.av) {
                    ycx(message.what, 1000);
                }
            }
            return true;
        }

        public void jw() {
            if (this.sz) {
                this.yi = true;
            }
        }

        public void lt() {
            this.tru = true;
        }

        public void lud() {
            if (this.tru && this.xym) {
                if (this.dy) {
                    this.xym = false;
                }
                if (this.av) {
                    return;
                }
                int i2 = this.bhi;
                boolean z = this.hf;
                int i3 = i2 + 1;
                this.bhi = i3;
                if (z) {
                    this.dv = this.tn;
                } else {
                    this.dv = this.htf + this.thx;
                }
                if (i3 >= this.htf) {
                    if (!this.fby) {
                        this.rmf++;
                        this.fby = true;
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("click_countdown_remaining", this.dj);
                            jSONObject.put("hint_sequence", this.rmf);
                            com.bytedance.sdk.openadsdk.dj.sya.dj(this.zb, this.ycx.jc().e_(), jSONObject);
                        } catch (Throwable th) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "euoelgaybOqBRNZaiQPkD1fhL5QPn2bSjl7zUpsf", "VOAdmQKlaMWMT/RSmR+0DFT5Iw==", 960);
                        }
                    }
                    com.bytedance.sdk.openadsdk.activity.single.sya syaVar = this.ycx.ea;
                    int i4 = this.oty;
                    this.oty = i4 - 1;
                    syaVar.ycx(i4, this.dj);
                } else {
                    this.fby = false;
                    this.ycx.ea.ycx(-1, this.dj);
                }
                if (this.hf && this.bhi >= this.wwx) {
                    boolean z2 = this.syc;
                    boolean z3 = this.dy;
                    if (!z2 && !z3) {
                        this.ea.setShowPlayableNextAd(true, this.zb);
                    }
                }
                if (this.bhi < this.dv || this.ycx.jc() == null) {
                    return;
                }
                fby fbyVarJc = this.ycx.jc();
                if (fbyVarJc instanceof com.bytedance.sdk.openadsdk.activity.single.lud) {
                    this.jc.removeMessages(4);
                    ((com.bytedance.sdk.openadsdk.activity.single.lud) fbyVarJc).thx();
                }
            }
        }

        public void sya(int i2) {
            this.ul = i2;
            if (i2 > 0) {
                this.wie = true;
                if (this.dj <= 0 || this.syc) {
                    dj(3);
                }
            }
        }

        public void ul() {
            if (this.tru && this.sz && !this.av) {
                int i2 = this.xz;
                int i3 = this.rmy;
                boolean z = this.hf;
                int i4 = i2 + 1;
                this.xz = i4;
                this.rmy = i3 + 1;
                if (z && i4 >= this.kgy) {
                    ok();
                }
                if (this.yzp || this.ifb) {
                    ry();
                }
            }
        }

        public abstract int ycx(tn tnVar);

        public void ycx(int i2, tn tnVar) {
            if (tnVar != null && tnVar.zg() != null) {
                this.pmi = tnVar.zg().ycx();
                this.zb = tnVar;
            }
            int i3 = this.dj;
            boolean z = this.syc;
            boolean z2 = this.dy;
            int i4 = this.lt;
            if (z || z2) {
                return;
            }
            float f = i2;
            this.sya = f;
            if (f <= i3) {
                this.lt = 2;
                this.dj = (int) f;
            } else if (i4 == 0) {
                this.lt = 1;
            }
            if (!this.xkz) {
                this.lud = this.dj;
                this.xkz = true;
            }
            int i5 = this.lt;
            if (i4 == i5 && this.jc.hasMessages(i5)) {
                return;
            }
            this.jc.removeCallbacksAndMessages(null);
            this.jc.sendEmptyMessage(this.lt);
        }

        public void zb(int i2) {
            if (this.jw != 2 || i2 == 1) {
                if (i2 != -1) {
                    this.jw = i2;
                }
                if (this.jc.hasMessages(this.lt) || this.aeu) {
                    return;
                }
                zb zbVar = this.ycx;
                if (zbVar == null || zbVar.jc() == null || this.ycx.jc().dv() == null || !this.ycx.jc().dv().jc.get()) {
                    int i3 = this.dj;
                    boolean z = this.syc;
                    int i4 = this.lt;
                    if (i4 == 1 || i4 == 2) {
                        if (i3 < 0 || z || this.dy) {
                            return;
                        }
                        this.jc.sendEmptyMessageDelayed(i4, this.uh);
                        return;
                    }
                    if (i4 == 3) {
                        dj(3);
                    } else if (i4 == 4) {
                        lud(4);
                    } else if (i4 == 5) {
                        ycx(5, true);
                    }
                }
            }
        }

        public void sya() {
            this.jc.removeMessages(this.lt);
        }

        private void dj(int i2) {
            if (this.ul > 0 && this.wie && i2 == 3) {
                this.lt = i2;
                ycx(i2, 1000);
            }
        }

        public int ycx() {
            return this.dj;
        }

        public void ycx(boolean z) {
            this.hf = z;
            this.rmy = 0;
            if (z) {
                int i2 = this.tn;
                int i3 = this.thx;
                this.htf = i2 - i3;
                this.oty = i3;
                this.dv = i2;
            }
        }

        public void ycx(int i2) {
            int i3 = this.lt;
            if (i2 != -1) {
                this.jw = i2;
            }
            this.jc.removeMessages(i3);
        }

        private void ycx(@NonNull Message message) {
            int i2 = this.dj;
            if (i2 > 0) {
                int i3 = this.lud;
                int i4 = (int) ((((double) (i3 - i2)) * 100.0d) / ((double) i3));
                com.bytedance.sdk.openadsdk.component.reward.top.sya syaVar = this.ea;
                StringBuilder sb = new StringBuilder();
                int i5 = this.dj;
                this.dj = i5 - 1;
                sb.append(i5);
                sb.append("s");
                syaVar.setCountDownFor1InN(sb.toString(), i4);
                jc();
                lud();
                if (this.dj >= 0) {
                    ycx(message.what, this.uh);
                }
                ul();
                return;
            }
            dj(3);
            lud(4);
            ycx(5, true);
            ea();
        }

        private void ycx(int i2, int i3) {
            if (this.aeu) {
                return;
            }
            this.jc.removeMessages(i2);
            this.jc.sendEmptyMessageDelayed(i2, i3);
        }

        private void ycx(int i2, boolean z) {
            if (this.sz && i2 == 5) {
                this.lt = i2;
                if (z) {
                    ycx(i2, 1000);
                } else {
                    this.jc.sendEmptyMessage(i2);
                }
            }
        }

        public void ycx(tn tnVar, boolean z) {
            this.htf = av.thx(tnVar);
            this.thx = av.oty(tnVar);
            this.wwx = av.hf(tnVar);
            this.tn = av.tru(tnVar);
            this.oty = this.thx;
            this.tru = false;
            this.hf = false;
            this.bhi = 0;
            this.xym = true;
            com.bytedance.sdk.openadsdk.component.reward.top.sya syaVar = this.ea;
            if (syaVar != null) {
                syaVar.setShowPlayableNextAd(false, tnVar);
            }
            this.av = z;
            if (this.dj <= 0 || this.syc) {
                lud(4);
            }
        }

        public void zb() {
            this.xym = false;
            this.sz = false;
            this.fby = false;
            this.rmf = 0;
            this.jw = -1;
            this.yi = false;
            this.nji = 0;
            this.rmy = 0;
            this.xz = 0;
            this.hf = false;
            this.dc = 0;
            this.aeu = false;
            com.bytedance.sdk.openadsdk.component.reward.top.sya syaVar = this.ea;
            if (syaVar != null) {
                syaVar.setShowPlayableNextAd(false, this.zb);
            }
        }

        public void ycx(fby fbyVar) {
            tn tnVar;
            dv dvVarYcx;
            if (fbyVar == null || (tnVar = fbyVar.lt) == null || (dvVarYcx = tnVar.ycx()) == null) {
                return;
            }
            this.kgy = dvVarYcx.sya();
            this.av = fbyVar.wie;
            this.nji = dvVarYcx.ycx();
            this.dwi = fbyVar.dy;
            this.oby = dvVarYcx.zb();
            this.ifb = htf.ul(fbyVar.lt);
            this.yzp = htf.lt(fbyVar.lt);
            this.sz = true;
            if ((this.dj <= 0 || this.syc) && !this.jc.hasMessages(5)) {
                ycx(5, false);
            }
        }

        public void zb(boolean z) {
            if (z) {
                this.uh = (int) (1000.0f / this.pmi);
            } else {
                this.uh = 1000;
            }
        }

        private void lud(int i2) {
            if (this.xym && i2 == 4) {
                this.lt = i2;
                ycx(i2, 1000);
            }
        }
    }

    public void dj(TTAdActivity tTAdActivity) {
        this.xkz = 5;
        this.ea.ul();
    }

    public boolean zb() {
        return this.thx;
    }

    public void zb(TTAdActivity tTAdActivity) {
        this.xkz = 3;
        this.ea.zb();
        ok okVar = this.ycx;
        if (okVar != null) {
            okVar.zb();
        }
        this.wie.ycx(tTAdActivity, this.dj.pvm(), this.dj.oq());
    }

    public void zb(boolean z) {
        try {
            tn tnVar = this.dj;
            if (tnVar != null) {
                tnVar.sya(z);
            }
            ok.ycx(this.dj, false, 3);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "euoelgaybOqBRNZaiQM=", "SOs5oBC5e++BWfBUmhSVOGnrOpQRuA==", 326);
        }
    }

    public void zb(fby fbyVar, lud ludVar) {
        this.ea.ycx(fbyVar, ludVar);
    }

    public void zb(fby fbyVar, int i2) {
        this.ea.zb(fbyVar, i2);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class dj extends AbstractC0086zb {
        private int ea;
        private final int jc;
        private boolean ok;

        public dj(zb zbVar, tn tnVar, com.bytedance.sdk.openadsdk.component.reward.top.sya syaVar) {
            super(zbVar, tnVar, syaVar);
            if (tnVar == null) {
                this.jc = 100;
            } else if (tnVar.bjp() >= 0) {
                this.jc = Math.min(100, tnVar.bjp());
            } else {
                this.jc = com.bytedance.sdk.openadsdk.core.pmi.dj().tru(String.valueOf(tnVar.ksy())).lt;
            }
        }

        @Override // com.bytedance.sdk.openadsdk.activity.single.zb.AbstractC0086zb, android.os.Handler.Callback
        public boolean handleMessage(@NonNull Message message) {
            if (!this.ok && this.dj <= this.ea) {
                this.ok = true;
                fby fbyVarJc = this.ycx.jc();
                if (fbyVarJc != null) {
                    fbyVarJc.bba();
                }
            }
            super.handleMessage(message);
            return true;
        }

        @Override // com.bytedance.sdk.openadsdk.activity.single.zb.AbstractC0086zb
        public void ycx(int i2, tn tnVar) {
            boolean z = this.lt == 0;
            int i3 = this.dj;
            super.ycx(i2, tnVar);
            if (!z) {
                if (this.sya < i3) {
                    this.ea = (int) ((1.0f - (this.jc / 100.0f)) * this.dj);
                    return;
                }
                return;
            }
            if (this.lt == 1) {
                this.ea = 3;
            } else {
                this.ea = (int) ((1.0f - (this.jc / 100.0f)) * this.sya);
            }
            ok okVar = this.ycx.ycx;
            if (okVar != null) {
                okVar.ycx(this.dj);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.activity.single.zb.AbstractC0086zb
        public int ycx(tn tnVar) {
            if (tnVar != null) {
                return tnVar.uc();
            }
            return 30;
        }
    }

    public tn ycx() {
        return this.dj;
    }

    public boolean ycx(tn tnVar) {
        return (tnVar == null || htf.xkz(tnVar) || tnVar.qlw() || tnVar.ln() == null || tnVar.ln().dj() <= 0) ? false : true;
    }

    public void ycx(TTAdActivity tTAdActivity, Bundle bundle, com.bytedance.sdk.openadsdk.ycx.lud.ycx ycxVar, com.bytedance.sdk.openadsdk.ycx.sya.zb zbVar) {
        this.syc = bundle;
        this.xkz = 1;
        this.ul = ycxVar;
        this.fby = zbVar;
        if (!this.uh && bundle != null) {
            if (ycxVar == null) {
                this.ul = zb;
                zb = null;
            }
            if (zbVar == null) {
                this.fby = sya;
                sya = null;
            }
        }
        this.ea.ycx(bundle);
    }

    public void ycx(TTAdActivity tTAdActivity) {
        this.xkz = 2;
        this.ea.lt();
    }

    public void ycx(boolean z) {
        this.ea.ycx(z);
    }

    public void ycx(TTAdActivity tTAdActivity, Bundle bundle, int i2) {
        com.bytedance.sdk.openadsdk.component.reward.ycx.sya.ycx(this.dj, tTAdActivity != null ? tTAdActivity.getIntent() : null, bundle, i2);
        if (this.uh) {
            return;
        }
        com.bytedance.sdk.openadsdk.ycx.lud.ycx ycxVar = this.ul;
        if (ycxVar != null) {
            zb = ycxVar;
            return;
        }
        com.bytedance.sdk.openadsdk.ycx.sya.zb zbVar = this.fby;
        if (zbVar != null) {
            sya = zbVar;
        }
    }

    public void ycx(fby fbyVar, lud ludVar) {
        this.ea.ycx(fbyVar, null, ludVar);
    }

    public void ycx(Activity activity) {
        this.ea.zb(activity);
    }

    public void ycx(com.bytedance.sdk.openadsdk.activity.single.ycx ycxVar, boolean z) {
        this.ea.ycx(ycxVar, z);
    }

    public void ycx(fby fbyVar) {
        com.bytedance.sdk.openadsdk.activity.single.sya syaVar = this.ea;
        if (syaVar == null) {
            return;
        }
        syaVar.ycx(fbyVar);
    }

    public void ycx(fby fbyVar, boolean z) {
        com.bytedance.sdk.openadsdk.activity.single.sya syaVar = this.ea;
        if (syaVar == null) {
            return;
        }
        syaVar.ycx(fbyVar, z);
    }

    public void ycx(View view) {
        this.ea.ycx(view);
    }

    public void ycx(View view, boolean z) {
        this.ea.ycx(view, z);
    }

    public boolean ycx(fby fbyVar, int i2) {
        return this.ea.ycx(fbyVar, i2);
    }

    public void ycx(float f) {
        this.ea.ycx(f);
    }

    public void ycx(Map<String, Object> map, fby fbyVar, float f, float f2) {
        this.ea.ycx(map, fbyVar, f, f2);
    }

    public void ycx(int i2) {
        this.ea.ycx(i2);
    }

    public void ycx(fby fbyVar, boolean z, boolean z2, boolean z3, int i2) {
        this.ea.ycx(fbyVar, z, z2, z3, i2);
    }
}
