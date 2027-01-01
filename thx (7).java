package com.bytedance.sdk.openadsdk.core.jc;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.single.IABLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.single.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.single.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.ifb;
import com.bytedance.sdk.openadsdk.core.kgy;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.yzp;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import defpackage.dv9;
import defpackage.js1;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class thx extends com.bytedance.sdk.openadsdk.core.lt.sya implements com.bytedance.sdk.component.adexpress.dynamic.dj, com.bytedance.sdk.component.adexpress.zb.fby, com.bytedance.sdk.component.adexpress.zb.syc, dy, com.bytedance.sdk.openadsdk.core.sya.ycx.InterfaceC0116ycx {
    private float aeu;
    private float aq;
    public com.bytedance.sdk.component.adexpress.zb.dj<? extends View> av;
    private final Runnable bba;
    private float bh;
    protected com.bytedance.sdk.component.adexpress.zb.zb bhi;
    private long bjp;
    private tn dc;
    private TTDislikeDialogAbstract dj;
    private com.bytedance.sdk.component.adexpress.zb.ry dqs;
    private List<com.bytedance.sdk.component.adexpress.zb.jc> duz;
    int dv;
    private String dwi;
    protected com.bytedance.sdk.component.adexpress.zb.sya dy;
    protected AdSlot ea;
    private String fby;
    private float giw;
    public com.bytedance.sdk.openadsdk.dj.ul hf;
    private com.bytedance.sdk.openadsdk.core.ry.lt.dj hpv;
    protected String htf;
    private boolean ifb;
    private com.bytedance.sdk.component.adexpress.zb.jw iq;
    protected String jc;
    protected final Context jw;
    private com.bytedance.sdk.openadsdk.core.ry.sya.zb kgy;
    private jw lt;
    private PAGExpressAdWrapperListener lud;
    private com.bytedance.sdk.component.adexpress.zb.lt lv;
    private tru mp;
    private boolean nji;
    private com.bytedance.sdk.openadsdk.core.dj.ul.ycx oby;
    protected com.bytedance.sdk.openadsdk.core.model.tn ok;
    boolean oty;
    boolean pmi;
    private final Runnable rl;
    protected Activity rmf;
    private String rmy;
    public FrameLayout ry;
    private float sg;
    private com.bytedance.sdk.openadsdk.sya.sya sya;
    protected boolean syc;
    private final AtomicBoolean sz;
    protected HashSet<String> thx;
    public boolean tn;
    long tru;
    private final Runnable tx;
    private com.bytedance.sdk.component.adexpress.zb.jc.ycx uf;
    protected int uh;
    private com.bytedance.sdk.openadsdk.core.ry.zb.ul ui;
    private jc ul;
    private int ur;
    private com.bytedance.sdk.openadsdk.core.dj.jw uu;
    private com.bytedance.sdk.component.adexpress.zb.dy uz;
    protected com.bytedance.sdk.openadsdk.dj.dj.lud wie;
    private final SparseArray<com.bytedance.sdk.openadsdk.core.sya.sya.ycx> wr;
    protected ViewGroup wwx;
    private com.bytedance.sdk.openadsdk.utils.ycx.zb xf;
    protected boolean xkz;
    private final ViewTreeObserver.OnScrollChangedListener xym;
    private float xz;
    private boolean ycx;
    private com.bytedance.sdk.openadsdk.core.jc.sya yi;
    private final ycx yzp;
    private int zb;
    private final Runnable zr;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class zb {
        final boolean sya;
        final String ycx;
        final String zb;

        private zb(String str, String str2, boolean z) {
            this.ycx = str;
            this.zb = str2;
            this.sya = z;
        }
    }

    public thx(Activity activity, @NonNull Context context, com.bytedance.sdk.openadsdk.core.model.tn tnVar, AdSlot adSlot, String str) {
        super(context);
        this.ycx = true;
        this.zb = 0;
        this.jc = "embeded_ad";
        this.fby = null;
        this.syc = false;
        this.pmi = true;
        this.uh = -1;
        this.rmy = "";
        this.yzp = new ycx();
        this.tn = false;
        this.nji = true;
        this.dv = -1;
        this.hf = new com.bytedance.sdk.openadsdk.dj.ul();
        this.tru = 0L;
        this.sz = new AtomicBoolean(false);
        this.xym = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.jc.thx.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                thx thxVar = thx.this;
                if (thxVar.pmi && thxVar.jc()) {
                    thx.this.av();
                    thx thxVar2 = thx.this;
                    thxVar2.removeCallbacks(thxVar2.rl);
                    thx thxVar3 = thx.this;
                    thxVar3.postDelayed(thxVar3.rl, 500L);
                }
            }
        };
        this.rl = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jc.thx.3
            @Override // java.lang.Runnable
            public void run() {
                boolean zYcx = ifb.ycx(thx.this, 0, 5, false);
                thx thxVar = thx.this;
                if (zYcx) {
                    thxVar.lt(thxVar.getVisibility());
                } else {
                    thxVar.lt(8);
                }
            }
        };
        this.zr = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jc.thx.4
            @Override // java.lang.Runnable
            public void run() {
                thx.this.lt(0);
            }
        };
        this.bba = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jc.thx.5
            @Override // java.lang.Runnable
            public void run() {
                thx.this.lt(8);
            }
        };
        this.ur = 8;
        this.wr = new SparseArray<>();
        this.giw = -1.0f;
        this.sg = -1.0f;
        this.bh = -1.0f;
        this.aq = -1.0f;
        this.bjp = 0L;
        this.tx = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jc.thx.10
            @Override // java.lang.Runnable
            public void run() {
                thx.this.dj("delayed_confirm");
            }
        };
        this.rmf = activity;
        this.jc = str;
        this.jw = context;
        this.ok = tnVar;
        this.ea = adSlot;
        this.tn = false;
        ul();
    }

    private void aeu() {
        List<com.bytedance.sdk.component.adexpress.zb.jc> list = this.duz;
        if (list == null) {
            return;
        }
        Iterator<com.bytedance.sdk.component.adexpress.zb.jc> it = list.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void av() {
        if (this.sz.get()) {
            this.hf.ycx(System.currentTimeMillis(), ifb.ycx(this));
        }
    }

    private void bhi() {
        thx thxVar;
        com.bytedance.sdk.openadsdk.core.ry.lt.dj djVar;
        com.bytedance.sdk.openadsdk.core.model.tn tnVar;
        com.bytedance.sdk.openadsdk.core.model.tn tnVar2 = this.ok;
        if (tnVar2 == null || tnVar2.an() != 1 || this.ok.aq() == 2) {
            if (!com.bytedance.sdk.openadsdk.core.ry.lt.ycx.lt.ycx(this.jc) || (tnVar = this.ok) == null || tnVar.aq() == 2) {
                com.bytedance.sdk.openadsdk.core.fby.ycx.ycx ycxVar = new com.bytedance.sdk.openadsdk.core.fby.ycx.ycx();
                int i2 = this.zb;
                if (i2 != 0) {
                    if (i2 == 3) {
                        com.bytedance.sdk.component.adexpress.dynamic.lud.ul ulVar = new com.bytedance.sdk.component.adexpress.dynamic.lud.ul();
                        Context applicationContext = this.jw.getApplicationContext();
                        com.bytedance.sdk.component.adexpress.zb.ry ryVar = this.dqs;
                        boolean z = this.tn;
                        com.bytedance.sdk.component.adexpress.zb.zb zbVar = new com.bytedance.sdk.component.adexpress.zb.zb(applicationContext, ryVar, z, ulVar, this, ycxVar, new ul(this.jw, z, ulVar, ryVar, ycxVar));
                        this.bhi = zbVar;
                        this.duz.add(zbVar);
                        return;
                    }
                    if (i2 == 7) {
                        com.bytedance.sdk.openadsdk.core.ry.lt.dj djVar2 = new com.bytedance.sdk.openadsdk.core.ry.lt.dj(this.jw, this.ok, this.tn, (com.bytedance.sdk.openadsdk.core.ry.lt.ycx) this.dqs, this);
                        this.hpv = djVar2;
                        com.bytedance.sdk.openadsdk.core.ry.zb.ul ulVar2 = new com.bytedance.sdk.openadsdk.core.ry.zb.ul(this.jw, djVar2, this, this.dqs);
                        this.ui = ulVar2;
                        ulVar2.ycx(this);
                        this.duz.add(this.ui);
                        return;
                    }
                    switch (i2) {
                        case 10:
                            if (!this.ifb || (djVar = this.hpv) == null) {
                                thxVar = this;
                                thxVar.hpv = new com.bytedance.sdk.openadsdk.core.ry.lt.ul(this.jw, this.ok, this.tn, (com.bytedance.sdk.openadsdk.core.ry.lt.ycx) this.dqs, this);
                            } else {
                                djVar.ycx(this.ok, this.tn, (com.bytedance.sdk.openadsdk.core.ry.lt.ycx) this.dqs, this);
                                thxVar = this;
                            }
                            com.bytedance.sdk.openadsdk.core.ry.zb.ul ulVar3 = new com.bytedance.sdk.openadsdk.core.ry.zb.ul(thxVar.jw, thxVar.hpv, thxVar, thxVar.dqs);
                            thxVar.ui = ulVar3;
                            ulVar3.ycx(thxVar);
                            thxVar.duz.add(thxVar.ui);
                            break;
                        case 11:
                            oty otyVar = new oty(this.jw, this.dqs, this.wie, this.ok);
                            this.mp = otyVar;
                            otyVar.zb(this.rmf);
                            com.bytedance.sdk.component.adexpress.zb.dy dyVar = new com.bytedance.sdk.component.adexpress.zb.dy(this.jw, this.dqs, this.mp, this);
                            this.uz = dyVar;
                            this.duz.add(dyVar);
                            break;
                    }
                    return;
                }
                tru truVar = new tru(this.jw, this.dqs, this.wie, this.ok);
                this.mp = truVar;
                com.bytedance.sdk.component.adexpress.zb.dy dyVar2 = new com.bytedance.sdk.component.adexpress.zb.dy(this.jw, this.dqs, truVar, this);
                this.uz = dyVar2;
                this.duz.add(dyVar2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dj(String str) {
        if (this.yzp.ycx) {
            lt("confirmSystemInterruptState ignore: in background");
            return;
        }
        boolean zKgy = kgy();
        if (this.yzp.sya == zKgy) {
            lt("confirmSystemInterruptState ignore: same interrupt state");
        } else {
            zb(zKgy, "raw_confirm:".concat(String.valueOf(str)));
        }
    }

    private void dy() {
        if (this.ok.an() == 1 && this.ok.wnd()) {
            pmi();
            this.uf = new com.bytedance.sdk.component.adexpress.zb.ok(this.duz, this.iq);
            return;
        }
        if (rmy()) {
            wie();
            return;
        }
        try {
            tru();
            tru truVar = new tru(this.jw, this.dqs, this.wie, this.ok);
            this.mp = truVar;
            com.bytedance.sdk.component.adexpress.zb.dy dyVar = new com.bytedance.sdk.component.adexpress.zb.dy(this.jw, this.dqs, truVar, this);
            this.uz = dyVar;
            this.duz.add(dyVar);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "de85nBW5TN+QWNJOnyepLUw=", "UuAkgTG5Z8OFWPRVjRiu", EventTypeExtended.EVENT_TYPE_EXTENDED_ACCEPT_INVITATION_VALUE);
            com.bytedance.sdk.component.utils.htf.ycx("NativeExpressView", "NativeExpressView dynamicRender fail", e);
        }
        pmi();
        this.uf = new com.bytedance.sdk.component.adexpress.zb.ok(this.duz, this.iq);
    }

    private void fby(String str) {
        removeCallbacks(this.tx);
        this.yzp.ycx(getWindowToken() != null, getWindowVisibility() == 0, hasWindowFocus());
        ul(str);
        boolean unused = this.yzp.zb.sya;
        boolean unused2 = this.yzp.zb.zb;
        boolean unused3 = this.yzp.zb.ycx;
    }

    private boolean ifb() {
        return this.yzp.sya();
    }

    private boolean kgy() {
        return this.yzp.zb();
    }

    private boolean lud(String str) {
        return "privacy".equals(str) || "reward_popup".equals(str) || "feedback".equals(str);
    }

    private void pmi() {
        if (com.bytedance.sdk.openadsdk.core.ry.lt.ycx.lt.ycx(this.jc)) {
            com.bytedance.sdk.openadsdk.core.ry.lt.ycx.lt ltVar = new com.bytedance.sdk.openadsdk.core.ry.lt.ycx.lt(this.jw, this.ok, this.tn, (com.bytedance.sdk.openadsdk.core.ry.lt.ycx) this.dqs, this, this.aeu, this.xz, this.syc, this.jc);
            com.bytedance.sdk.openadsdk.core.ry.zb.ul ulVar = new com.bytedance.sdk.openadsdk.core.ry.zb.ul(this.jw, ltVar, this, this.dqs);
            ltVar.ycx((dy) this);
            this.duz.add(ulVar);
            return;
        }
        com.bytedance.sdk.component.adexpress.zb.lt ltVar2 = new com.bytedance.sdk.component.adexpress.zb.lt(this.jw, this.dqs, new wwx(this, this.dqs));
        this.lv = ltVar2;
        this.duz.add(ltVar2);
    }

    private boolean rmf() {
        return com.bytedance.sdk.openadsdk.core.model.tn.lud(this.ok);
    }

    private boolean rmy() {
        return TextUtils.equals(this.jc, "fullscreen_interstitial_ad") || TextUtils.equals(this.jc, "rewarded_video") || TextUtils.equals("open_ad", this.jc) || tru.zb(this.jc) || TextUtils.equals(this.jc, "embeded_ad");
    }

    private void sya(String str) {
        boolean zKgy = kgy();
        removeCallbacks(this.tx);
        if (zKgy) {
            postDelayed(this.tx, 100L);
        } else {
            dj("raw_clear:".concat(String.valueOf(str)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0048  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:49:0x00da  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00fe  */
    private void syc() {
        long jOptLong;
        boolean z;
        double dLt;
        com.bytedance.sdk.openadsdk.core.ry.lt.ycx.C0109ycx c0109ycx;
        com.bytedance.sdk.component.adexpress.zb.ry.ycx ycxVar;
        fby();
        this.iq = new xkz(this.wie, this.jc, this.ok, this.fby, this.ifb);
        final boolean zAg = this.ok.ag();
        try {
            com.bytedance.sdk.openadsdk.core.model.tn.ycx ycxVarJp = this.ok.jp();
            if (ycxVarJp != null) {
                String strJw = ycxVarJp.jw();
                if (TextUtils.isEmpty(strJw)) {
                    jOptLong = 0;
                } else {
                    jOptLong = new JSONObject(strJw).optLong("render_delay_time");
                }
            } else {
                jOptLong = 0;
            }
        } catch (Exception e) {
            try {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "de85nBW5TN+QWNJOnyepLUw=", "UuAkgTG5Z8OFWOVYnQSlO08=", 481);
            } catch (Exception e2) {
                e = e2;
                jOptLong = 0;
                z = false;
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "de85nBW5TN+QWNJOnyepLUw=", "UuAkgTG5Z8OFWOVYnQSlO08=", 495);
                long jMin = Math.min(Math.max(jOptLong, 0L), 10000L);
                int renderTimeout = getRenderTimeout();
                if (this.ok.ci() != null) {
                    dLt = this.ok.ci().lt() * ((double) this.ok.ci().wwx());
                } else {
                    dLt = 0.0d;
                }
                int i2 = this.dv;
                this.oty = i2 == -1 && i2 < ((int) dLt);
                if (com.bytedance.sdk.openadsdk.core.ry.lt.ycx(this.ok)) {
                    c0109ycx = new com.bytedance.sdk.openadsdk.core.ry.lt.ycx.C0109ycx();
                    if (com.bytedance.sdk.openadsdk.core.ry.lt.ycx(this.ok)) {
                        c0109ycx.ycx(com.bytedance.sdk.openadsdk.core.ry.lt.ycx(this.ok, this.jc));
                    }
                    c0109ycx.ycx((com.bytedance.adsdk.ugeno.core.pmi) this.iq);
                    c0109ycx.ycx(this.aeu);
                    c0109ycx.zb(this.xz);
                    c0109ycx.ul(this.ifb);
                    ycxVar = c0109ycx;
                } else {
                    c0109ycx = new com.bytedance.sdk.openadsdk.core.ry.lt.ycx.C0109ycx();
                    if (com.bytedance.sdk.openadsdk.core.ry.lt.ycx(this.ok)) {
                        c0109ycx.ycx(com.bytedance.sdk.openadsdk.core.ry.lt.ycx(this.ok, this.jc));
                    }
                    c0109ycx.ycx((com.bytedance.adsdk.ugeno.core.pmi) this.iq);
                    c0109ycx.ycx(this.aeu);
                    c0109ycx.zb(this.xz);
                    c0109ycx.ul(this.ifb);
                    ycxVar = c0109ycx;
                }
                ycxVar.lud(zAg);
                ycxVar.ycx(this.jc).zb(this.ok.m336if()).sya(this.ok.wbt()).dj(this.ok.pks()).ycx(this.iq).dj(this.ok.bxj()).ycx(renderTimeout).zb(this.ok.kfb()).sya(this.nji).zb(this.ok.wk()).ycx(jMin).sya(this.ok.liq()).ycx(com.bytedance.sdk.openadsdk.core.jc.zb.sya.zb(this.ok)).dj(z).lud(this.dv).ycx(this.oty).ycx(dLt).lt(com.bytedance.sdk.openadsdk.core.settings.ea.zb().uh()).lt(com.bytedance.sdk.openadsdk.dv.lud.ycx("inject_data_reuse_open", 0)).ul(this.ok.mnf().ycx()).fby(this.ok.mnf().zb()).ycx(new com.bytedance.sdk.component.adexpress.zb.lud() { // from class: com.bytedance.sdk.openadsdk.core.jc.thx.6
                    @Override // com.bytedance.sdk.component.adexpress.zb.lud
                    public JSONObject ycx() {
                        try {
                            thx thxVar = thx.this;
                            com.bytedance.sdk.openadsdk.core.model.tn tnVar = thxVar.ok;
                            if (tnVar == null) {
                                thxVar.rmy = "material is null";
                                return null;
                            }
                            if (zAg) {
                                thxVar.dc = new tn();
                                float f = thx.this.aeu;
                                float f2 = thx.this.xz;
                                thx thxVar2 = thx.this;
                                JSONObject jSONObjectYcx = com.bytedance.sdk.openadsdk.core.jc.zb.sya.ycx(f, f2, thxVar2.syc, thxVar2.ok, thxVar2.jc, thxVar2.dc);
                                thx.this.rmy = com.bytedance.sdk.openadsdk.core.jc.zb.sya.ycx();
                                return jSONObjectYcx;
                            }
                            boolean zYcx = com.bytedance.sdk.openadsdk.core.ry.lt.ycx(tnVar);
                            thx thxVar3 = thx.this;
                            if (zYcx) {
                                thxVar3.dc = new tn();
                                thx thxVar4 = thx.this;
                                JSONObject jSONObjectYcx2 = com.bytedance.sdk.openadsdk.core.ry.lt.ycx(thxVar4.ok, thxVar4.dc);
                                thx.this.rmy = com.bytedance.sdk.openadsdk.core.ry.lt.ycx();
                                return jSONObjectYcx2;
                            }
                            float f3 = thxVar3.aeu;
                            float f4 = thx.this.xz;
                            thx thxVar5 = thx.this;
                            JSONObject jSONObjectYcx3 = com.bytedance.sdk.openadsdk.core.jc.zb.sya.ycx(f3, f4, thxVar5.syc, thxVar5.ok);
                            thx.this.sya(jSONObjectYcx3);
                            return jSONObjectYcx3;
                        } catch (Throwable th) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "de85nBW5TN+QWNJOnyepLUyqeA==", "XOs5oQaxecuBXtJ0ghc=", 570);
                            return null;
                        }
                    }
                });
                ycx(ycxVar);
                this.dqs = ycxVar.ycx();
            }
        }
        try {
            z = !com.bytedance.sdk.openadsdk.core.model.tn.lud(this.ok) && com.bytedance.sdk.openadsdk.core.pmi.dj().xkz(this.fby) == 1;
            try {
                if (!com.bytedance.sdk.openadsdk.core.settings.ea.zb().syc(this.fby) || this.ok.iq() == 5 || this.ok.iq() == 6 || this.ok.tz() == 3) {
                    z = true;
                }
            } catch (Exception e3) {
                e = e3;
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "de85nBW5TN+QWNJOnyepLUw=", "UuAkgTG5Z8OFWOVYnQSlO08=", 495);
            }
        } catch (Exception e4) {
            e = e4;
            z = false;
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "de85nBW5TN+QWNJOnyepLUw=", "UuAkgTG5Z8OFWOVYnQSlO08=", 495);
            long jMin2 = Math.min(Math.max(jOptLong, 0L), 10000L);
            int renderTimeout2 = getRenderTimeout();
            if (this.ok.ci() != null) {
                dLt = this.ok.ci().lt() * ((double) this.ok.ci().wwx());
            } else {
                dLt = 0.0d;
            }
            int i3 = this.dv;
            this.oty = i3 == -1 && i3 < ((int) dLt);
            if (com.bytedance.sdk.openadsdk.core.ry.lt.ycx(this.ok)) {
                c0109ycx = new com.bytedance.sdk.openadsdk.core.ry.lt.ycx.C0109ycx();
                if (com.bytedance.sdk.openadsdk.core.ry.lt.ycx(this.ok)) {
                    c0109ycx.ycx(com.bytedance.sdk.openadsdk.core.ry.lt.ycx(this.ok, this.jc));
                }
                c0109ycx.ycx((com.bytedance.adsdk.ugeno.core.pmi) this.iq);
                c0109ycx.ycx(this.aeu);
                c0109ycx.zb(this.xz);
                c0109ycx.ul(this.ifb);
                ycxVar = c0109ycx;
            } else {
                c0109ycx = new com.bytedance.sdk.openadsdk.core.ry.lt.ycx.C0109ycx();
                if (com.bytedance.sdk.openadsdk.core.ry.lt.ycx(this.ok)) {
                    c0109ycx.ycx(com.bytedance.sdk.openadsdk.core.ry.lt.ycx(this.ok, this.jc));
                }
                c0109ycx.ycx((com.bytedance.adsdk.ugeno.core.pmi) this.iq);
                c0109ycx.ycx(this.aeu);
                c0109ycx.zb(this.xz);
                c0109ycx.ul(this.ifb);
                ycxVar = c0109ycx;
            }
            ycxVar.lud(zAg);
            ycxVar.ycx(this.jc).zb(this.ok.m336if()).sya(this.ok.wbt()).dj(this.ok.pks()).ycx(this.iq).dj(this.ok.bxj()).ycx(renderTimeout2).zb(this.ok.kfb()).sya(this.nji).zb(this.ok.wk()).ycx(jMin2).sya(this.ok.liq()).ycx(com.bytedance.sdk.openadsdk.core.jc.zb.sya.zb(this.ok)).dj(z).lud(this.dv).ycx(this.oty).ycx(dLt).lt(com.bytedance.sdk.openadsdk.core.settings.ea.zb().uh()).lt(com.bytedance.sdk.openadsdk.dv.lud.ycx("inject_data_reuse_open", 0)).ul(this.ok.mnf().ycx()).fby(this.ok.mnf().zb()).ycx(new com.bytedance.sdk.component.adexpress.zb.lud() { // from class: com.bytedance.sdk.openadsdk.core.jc.thx.6
                @Override // com.bytedance.sdk.component.adexpress.zb.lud
                public JSONObject ycx() {
                    try {
                        thx thxVar = thx.this;
                        com.bytedance.sdk.openadsdk.core.model.tn tnVar = thxVar.ok;
                        if (tnVar == null) {
                            thxVar.rmy = "material is null";
                            return null;
                        }
                        if (zAg) {
                            thxVar.dc = new tn();
                            float f = thx.this.aeu;
                            float f2 = thx.this.xz;
                            thx thxVar2 = thx.this;
                            JSONObject jSONObjectYcx = com.bytedance.sdk.openadsdk.core.jc.zb.sya.ycx(f, f2, thxVar2.syc, thxVar2.ok, thxVar2.jc, thxVar2.dc);
                            thx.this.rmy = com.bytedance.sdk.openadsdk.core.jc.zb.sya.ycx();
                            return jSONObjectYcx;
                        }
                        boolean zYcx = com.bytedance.sdk.openadsdk.core.ry.lt.ycx(tnVar);
                        thx thxVar3 = thx.this;
                        if (zYcx) {
                            thxVar3.dc = new tn();
                            thx thxVar4 = thx.this;
                            JSONObject jSONObjectYcx2 = com.bytedance.sdk.openadsdk.core.ry.lt.ycx(thxVar4.ok, thxVar4.dc);
                            thx.this.rmy = com.bytedance.sdk.openadsdk.core.ry.lt.ycx();
                            return jSONObjectYcx2;
                        }
                        float f3 = thxVar3.aeu;
                        float f4 = thx.this.xz;
                        thx thxVar5 = thx.this;
                        JSONObject jSONObjectYcx3 = com.bytedance.sdk.openadsdk.core.jc.zb.sya.ycx(f3, f4, thxVar5.syc, thxVar5.ok);
                        thx.this.sya(jSONObjectYcx3);
                        return jSONObjectYcx3;
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "de85nBW5TN+QWNJOnyepLUyqeA==", "XOs5oQaxecuBXtJ0ghc=", 570);
                        return null;
                    }
                }
            });
            ycx(ycxVar);
            this.dqs = ycxVar.ycx();
        }
        long jMin3 = Math.min(Math.max(jOptLong, 0L), 10000L);
        int renderTimeout3 = getRenderTimeout();
        if (this.ok.ci() != null) {
            dLt = this.ok.ci().lt() * ((double) this.ok.ci().wwx());
        } else {
            dLt = 0.0d;
        }
        int i4 = this.dv;
        this.oty = i4 == -1 && i4 < ((int) dLt);
        if (com.bytedance.sdk.openadsdk.core.ry.lt.ycx(this.ok) || com.bytedance.sdk.openadsdk.core.ry.lt.zb(this.ok) || com.bytedance.sdk.openadsdk.core.ry.lt.ycx.lt.ycx(this.jc)) {
            c0109ycx = new com.bytedance.sdk.openadsdk.core.ry.lt.ycx.C0109ycx();
            if (com.bytedance.sdk.openadsdk.core.ry.lt.ycx(this.ok)) {
                c0109ycx.ycx(com.bytedance.sdk.openadsdk.core.ry.lt.ycx(this.ok, this.jc));
            }
            c0109ycx.ycx((com.bytedance.adsdk.ugeno.core.pmi) this.iq);
            c0109ycx.ycx(this.aeu);
            c0109ycx.zb(this.xz);
            c0109ycx.ul(this.ifb);
            ycxVar = c0109ycx;
        } else {
            ycxVar = new com.bytedance.sdk.component.adexpress.zb.ry.ycx();
        }
        ycxVar.lud(zAg);
        ycxVar.ycx(this.jc).zb(this.ok.m336if()).sya(this.ok.wbt()).dj(this.ok.pks()).ycx(this.iq).dj(this.ok.bxj()).ycx(renderTimeout3).zb(this.ok.kfb()).sya(this.nji).zb(this.ok.wk()).ycx(jMin3).sya(this.ok.liq()).ycx(com.bytedance.sdk.openadsdk.core.jc.zb.sya.zb(this.ok)).dj(z).lud(this.dv).ycx(this.oty).ycx(dLt).lt(com.bytedance.sdk.openadsdk.core.settings.ea.zb().uh()).lt(com.bytedance.sdk.openadsdk.dv.lud.ycx("inject_data_reuse_open", 0)).ul(this.ok.mnf().ycx()).fby(this.ok.mnf().zb()).ycx(new com.bytedance.sdk.component.adexpress.zb.lud() { // from class: com.bytedance.sdk.openadsdk.core.jc.thx.6
            @Override // com.bytedance.sdk.component.adexpress.zb.lud
            public JSONObject ycx() {
                try {
                    thx thxVar = thx.this;
                    com.bytedance.sdk.openadsdk.core.model.tn tnVar = thxVar.ok;
                    if (tnVar == null) {
                        thxVar.rmy = "material is null";
                        return null;
                    }
                    if (zAg) {
                        thxVar.dc = new tn();
                        float f = thx.this.aeu;
                        float f2 = thx.this.xz;
                        thx thxVar2 = thx.this;
                        JSONObject jSONObjectYcx = com.bytedance.sdk.openadsdk.core.jc.zb.sya.ycx(f, f2, thxVar2.syc, thxVar2.ok, thxVar2.jc, thxVar2.dc);
                        thx.this.rmy = com.bytedance.sdk.openadsdk.core.jc.zb.sya.ycx();
                        return jSONObjectYcx;
                    }
                    boolean zYcx = com.bytedance.sdk.openadsdk.core.ry.lt.ycx(tnVar);
                    thx thxVar3 = thx.this;
                    if (zYcx) {
                        thxVar3.dc = new tn();
                        thx thxVar4 = thx.this;
                        JSONObject jSONObjectYcx2 = com.bytedance.sdk.openadsdk.core.ry.lt.ycx(thxVar4.ok, thxVar4.dc);
                        thx.this.rmy = com.bytedance.sdk.openadsdk.core.ry.lt.ycx();
                        return jSONObjectYcx2;
                    }
                    float f3 = thxVar3.aeu;
                    float f4 = thx.this.xz;
                    thx thxVar5 = thx.this;
                    JSONObject jSONObjectYcx3 = com.bytedance.sdk.openadsdk.core.jc.zb.sya.ycx(f3, f4, thxVar5.syc, thxVar5.ok);
                    thx.this.sya(jSONObjectYcx3);
                    return jSONObjectYcx3;
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "de85nBW5TN+QWNJOnyepLUyqeA==", "XOs5oQaxecuBXtJ0ghc=", 570);
                    return null;
                }
            }
        });
        ycx(ycxVar);
        this.dqs = ycxVar.ycx();
    }

    private void tru() {
        if (com.bytedance.sdk.openadsdk.core.syc.lud()) {
            return;
        }
        ry.ycx();
    }

    private void wie() {
        this.zb = this.ok.tx();
        try {
            tru();
            bhi();
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "de85nBW5TN+QWNJOnyepLUw=", "UuAkgTG5Z8OFWA==", 627);
            com.bytedance.sdk.component.utils.htf.ycx("NativeExpressView", "NativeExpressView dynamicRender fail", e);
        }
        this.ycx = this.ok.ufy() == 1;
        boolean zYcx = com.bytedance.sdk.openadsdk.component.reward.sya.fby.ycx(this.ok);
        if (this.ycx && !zYcx) {
            pmi();
        }
        Objects.toString(this.duz);
        this.uf = new com.bytedance.sdk.component.adexpress.zb.ok(this.duz, this.iq);
    }

    private void xkz() {
        com.bytedance.sdk.openadsdk.core.model.tn.ycx ycxVarJp = this.ok.jp();
        if (!TextUtils.equals(this.jc, "embeded_ad") || ycxVarJp == null) {
            return;
        }
        String strJc = ycxVarJp.jc();
        if (TextUtils.isEmpty(strJc)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(strJc);
            int iOptInt = jSONObject.optInt(TJAdUnitConstants.String.WIDTH);
            int iOptInt2 = jSONObject.optInt(TJAdUnitConstants.String.HEIGHT);
            if (iOptInt == 0 || iOptInt2 == 0) {
                return;
            }
            this.xz = iOptInt2;
            this.aeu = iOptInt;
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "de85nBW5TN+QWNJOnyepLUw=", "UuAkgSW5bMOlUsdPiQKzCVjtKIUXj2DdhQ==", 448);
        }
    }

    private void xz() {
        List<com.bytedance.sdk.component.adexpress.zb.jc> list = this.duz;
        if (list == null) {
            return;
        }
        Iterator<com.bytedance.sdk.component.adexpress.zb.jc> it = list.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    private void yzp() {
        kgy jsObject = getJsObject();
        if (jsObject == null) {
            return;
        }
        jsObject.ycx(new kgy.lud() { // from class: com.bytedance.sdk.openadsdk.core.jc.thx.2
            @Override // com.bytedance.sdk.openadsdk.core.kgy.lud
            public void ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
                thx.this.ycx(tnVar);
            }
        });
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.syc
    public void a_(int i2) {
        com.bytedance.sdk.component.adexpress.zb.jw jwVar = this.iq;
        if (jwVar != null) {
            if (!this.ycx) {
                jwVar.ul();
            }
            this.iq.fby();
            ((xkz) this.iq).jc();
        }
        PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.lud;
        if (pAGExpressAdWrapperListener != null) {
            pAGExpressAdWrapperListener.onRenderFail(this, com.bytedance.sdk.openadsdk.core.jw.ycx(i2), i2);
        }
        tn tnVar = this.dc;
        if (tnVar != null) {
            tnVar.ycx(this.ok, this.jc);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i2;
        jw jwVar = this.lt;
        if (jwVar != null) {
            jwVar.zb(motionEvent.getDeviceId());
            this.lt.ycx(motionEvent.getSource());
            this.lt.sya(motionEvent.getToolType(0));
        }
        jc jcVar = this.ul;
        if (jcVar != null) {
            jcVar.zb(motionEvent.getDeviceId());
            this.ul.ycx(motionEvent.getSource());
            this.ul.sya(motionEvent.getToolType(0));
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            int i3 = 3;
            if (actionMasked == 1) {
                i2 = i3;
            } else if (actionMasked != 2) {
                i3 = actionMasked != 3 ? -1 : 4;
                i2 = i3;
            } else {
                this.bh = Math.abs(motionEvent.getX() - this.giw) + this.bh;
                this.aq = Math.abs(motionEvent.getY() - this.sg) + this.aq;
                this.giw = motionEvent.getX();
                this.sg = motionEvent.getY();
                i2 = (System.currentTimeMillis() - this.bjp <= 200 || (this.bh <= 8.0f && this.aq <= 8.0f)) ? 2 : 1;
            }
        } else {
            this.giw = motionEvent.getRawX();
            this.sg = motionEvent.getRawY();
            this.bjp = System.currentTimeMillis();
            com.bytedance.sdk.openadsdk.core.ok.sya.ycx(motionEvent);
            i2 = 0;
        }
        SparseArray<com.bytedance.sdk.openadsdk.core.sya.sya.ycx> sparseArray = this.wr;
        if (sparseArray != null) {
            sparseArray.put(motionEvent.getActionMasked(), new com.bytedance.sdk.openadsdk.core.sya.sya.ycx(i2, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis()));
        }
        try {
            return super.dispatchTouchEvent(motionEvent);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "de85nBW5TN+QWNJOnyepLUw=", "X+c+hQKoas+0RcJehDS2LVX6", 1007);
            return false;
        }
    }

    public void dv() {
        com.bytedance.sdk.openadsdk.core.model.dj djVarQye;
        com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx;
        com.bytedance.sdk.openadsdk.core.model.tn tnVar = this.ok;
        if (tnVar == null || (djVarQye = tnVar.qye()) == null || (djVarYcx = djVarQye.ycx()) == null) {
            return;
        }
        djVarYcx.lud(getVideoProgress());
    }

    public void ea() {
        tru truVar = this.mp;
        if (truVar == null || truVar.lud() == null) {
            return;
        }
        this.mp.jw();
    }

    public com.bytedance.sdk.openadsdk.dj.ul getAdShowTime() {
        return this.hf;
    }

    public com.bytedance.sdk.openadsdk.core.jc.sya getBrandBannerController() {
        return this.yi;
    }

    public jw getClickCreativeListener() {
        return this.lt;
    }

    public jc getClickListener() {
        return this.ul;
    }

    public String getClosedListenerKey() {
        return this.dwi;
    }

    public int getDynamicShowType() {
        com.bytedance.sdk.component.adexpress.zb.dj<? extends View> djVar = this.av;
        if (djVar != null) {
            return djVar.sya();
        }
        return 0;
    }

    public int getExpectExpressHeight() {
        return Float.valueOf(this.xz).intValue();
    }

    public int getExpectExpressWidth() {
        return Float.valueOf(this.aeu).intValue();
    }

    public PAGExpressAdWrapperListener getExpressInteractionListener() {
        return this.lud;
    }

    public kgy getJsObject() {
        tru truVar = this.mp;
        if (truVar != null) {
            return truVar.oty();
        }
        return null;
    }

    public int getRenderEngineCacheType() {
        ea eaVarDv;
        com.bytedance.sdk.component.adexpress.zb.dj<? extends View> djVar = this.av;
        if (!(djVar instanceof tru) || (eaVarDv = ((tru) djVar).dv()) == null) {
            return 0;
        }
        return eaVarDv.ycx();
    }

    public int getRenderTimeout() {
        return com.bytedance.sdk.openadsdk.core.pmi.dj().rmy();
    }

    public String getUgenTemplateErrorReason() {
        return this.rmy;
    }

    @Override // com.bytedance.sdk.openadsdk.core.sya.ycx.InterfaceC0116ycx
    public long getVideoProgress() {
        com.bytedance.sdk.openadsdk.core.dj.jw jwVar = this.uu;
        if (jwVar != null) {
            return jwVar.getVideoProgress();
        }
        return 0L;
    }

    public com.bytedance.sdk.component.jw.fby getWebView() {
        tru truVar = this.mp;
        if (truVar == null) {
            return null;
        }
        return truVar.dj();
    }

    public void hf() {
        com.bytedance.sdk.openadsdk.core.ry.sya.zb zbVar = new com.bytedance.sdk.openadsdk.core.ry.sya.zb(this.jw, this.ok);
        this.kgy = zbVar;
        zbVar.ycx(this);
        this.kgy.ycx(new com.bytedance.sdk.openadsdk.core.ry.sya.ycx() { // from class: com.bytedance.sdk.openadsdk.core.jc.thx.9
            @Override // com.bytedance.sdk.openadsdk.core.ry.sya.ycx
            public void ycx(View view, int i2, com.bytedance.sdk.component.adexpress.sya syaVar) {
                ycx(view, i2, syaVar);
            }
        });
    }

    public boolean htf() {
        return true;
    }

    public boolean jc() {
        return true;
    }

    public boolean jw() {
        return true;
    }

    public void lt(int i2) {
        com.bytedance.sdk.component.adexpress.zb.dj<? extends View> djVar = this.av;
        if (djVar == null || !(djVar instanceof tru)) {
            return;
        }
        ((tru) djVar).ycx(i2);
        this.ur = i2;
    }

    public void ok() {
        tru truVar = this.mp;
        if (truVar == null || truVar.lud() == null) {
            return;
        }
        this.mp.uh();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.yzp.zb.sya = true;
        sya("onAttachedToWindow");
        av();
        aeu();
        getViewTreeObserver().addOnScrollChangedListener(this.xym);
        com.bytedance.sdk.openadsdk.core.jc.zb().ycx(this.dwi, this.oby);
        this.xf = new com.bytedance.sdk.openadsdk.utils.ycx.zb() { // from class: com.bytedance.sdk.openadsdk.core.jc.thx.8
            @Override // com.bytedance.sdk.openadsdk.utils.ycx.zb
            public void ycx() {
                thx.zb(thx.this, "appForeground");
                if (thx.this.yzp.ycx) {
                    thx.this.yzp.ycx = false;
                    thx thxVar = thx.this;
                    thxVar.removeCallbacks(thxVar.tx);
                    thx thxVar2 = thx.this;
                    thxVar2.postDelayed(thxVar2.tx, 100L);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.utils.ycx.zb
            public void zb() {
                thx.zb(thx.this, "appBackground");
                if (thx.this.yzp.ycx) {
                    return;
                }
                thx.this.yzp.ycx = true;
                thx thxVar = thx.this;
                thxVar.removeCallbacks(thxVar.tx);
                thx.this.zb(true, "app_background");
            }
        };
        com.bytedance.sdk.openadsdk.core.dy.ycx().lud().ycx(this.xf);
        Objects.toString(this.xf);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.yzp.zb.sya = false;
        sya("onDetachedFromWindow");
        getViewTreeObserver().removeOnScrollChangedListener(this.xym);
        com.bytedance.sdk.openadsdk.core.jc.zb().lt(this.dwi);
        xz();
        ycx(8, true, true);
        if (this.xf != null) {
            com.bytedance.sdk.openadsdk.core.dy.ycx().lud().zb(this.xf);
            this.xf = null;
        }
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        av();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (!z || this.yzp.sya) {
            "windowFocusChanged focus=".concat(String.valueOf(z));
        }
        this.yzp.zb.ycx = z;
        sya("onWindowFocusChanged:".concat(String.valueOf(z)));
        onWindowVisibilityChanged(z ? getVisibility() : 8);
        av();
        com.bytedance.sdk.openadsdk.oty.ycx.sya.ycx(this.ok, z);
        if (com.bytedance.sdk.openadsdk.component.reward.sya.fby.ycx(this.ok)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.model.tn tnVar = this.ok;
        if (z) {
            com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(tnVar, 4);
        } else {
            com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(tnVar, 8);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i2) {
        super.onWindowVisibilityChanged(i2);
        if (i2 != 0 || this.yzp.sya) {
            "windowVisibilityChanged visibility=".concat(String.valueOf(i2));
        }
        this.yzp.zb.zb = i2 == 0;
        sya("onWindowVisibilityChanged:".concat(String.valueOf(i2)));
        if (htf()) {
            ycx(i2, true, false);
        }
    }

    public boolean oty() {
        return this.sz.get();
    }

    public void ry() {
        try {
            fby("destory");
            com.bytedance.sdk.openadsdk.core.jc.sya syaVar = this.yi;
            if (syaVar != null) {
                syaVar.zb();
            }
            dv();
            removeAllViews();
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
            List<com.bytedance.sdk.component.adexpress.zb.jc> list = this.duz;
            if (list != null) {
                Iterator<com.bytedance.sdk.component.adexpress.zb.jc> it = list.iterator();
                while (it.hasNext()) {
                    it.next().ycx();
                }
            }
            com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(this.ok);
            com.bytedance.sdk.openadsdk.oty.ycx.sya.zb(this.ok);
            this.sya = null;
            this.dj = null;
            this.ea = null;
            this.ok = null;
            this.lud = null;
            this.lt = null;
            this.dy = null;
            this.ul = null;
            com.bytedance.sdk.openadsdk.core.ry.sya.zb zbVar = this.kgy;
            if (zbVar != null) {
                zbVar.dj();
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "de85nBW5TN+QWNJOnyepLUw=", "X+s+gRGzcA==", 1361);
            com.bytedance.sdk.component.utils.htf.ycx("NativeExpressView", "detach error", th);
        }
    }

    public void setActivity(Activity activity) {
        this.rmf = activity;
    }

    public void setBackupListener(com.bytedance.sdk.component.adexpress.zb.sya syaVar) {
        this.dy = syaVar;
        com.bytedance.sdk.component.adexpress.zb.lt ltVar = this.lv;
        if (ltVar != null) {
            ltVar.ycx(syaVar);
        }
    }

    public void setBannerClickClosedListener(com.bytedance.sdk.openadsdk.core.dj.ul.ycx ycxVar) {
        this.oby = ycxVar;
    }

    public void setClickCreativeListener(jw jwVar) {
        this.lt = jwVar;
        if (jwVar != null) {
            jwVar.ycx((com.bytedance.sdk.openadsdk.core.sya.ycx.InterfaceC0116ycx) this);
        }
    }

    public void setClickListener(jc jcVar) {
        this.ul = jcVar;
    }

    public void setClosedListenerKey(String str) {
        this.dwi = str;
        com.bytedance.sdk.openadsdk.core.jc.sya syaVar = this.yi;
        if (syaVar != null) {
            syaVar.ycx(str);
        }
    }

    public void setDirectDestroyWebView(boolean z) {
        com.bytedance.sdk.component.adexpress.zb.dj<? extends View> djVar = this.av;
        if (djVar instanceof com.bytedance.sdk.component.adexpress.lud.ycx) {
            ((com.bytedance.sdk.component.adexpress.lud.ycx) djVar).zb(z);
        }
    }

    public void setDislike(com.bytedance.sdk.openadsdk.sya.sya syaVar) {
        com.bytedance.sdk.openadsdk.core.jc.ycx ycxVar;
        com.bytedance.sdk.component.adexpress.zb.dj<? extends View> djVar = this.av;
        if (djVar != null && (djVar instanceof wwx) && (ycxVar = (com.bytedance.sdk.openadsdk.core.jc.ycx) djVar.lud()) != null) {
            ycxVar.setDislikeInner(syaVar);
        }
        com.bytedance.sdk.openadsdk.core.jc.sya syaVar2 = this.yi;
        if (syaVar2 != null) {
            syaVar2.ycx(syaVar);
        }
        this.sya = syaVar;
    }

    public void setExpressInteractionListener(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
        this.lud = pAGExpressAdWrapperListener;
        com.bytedance.sdk.openadsdk.core.jc.sya syaVar = this.yi;
        if (syaVar != null) {
            syaVar.ycx(pAGExpressAdWrapperListener);
        }
    }

    public void setJsbLandingPageOpenListener(com.bytedance.sdk.openadsdk.core.widget.lt ltVar) {
        if (this.mp != null && getJsObject() != null) {
            getJsObject().ycx(ltVar);
        }
        com.bytedance.sdk.openadsdk.core.ry.lt.dj djVar = this.hpv;
        if (djVar != null) {
            djVar.ycx(ltVar);
        }
    }

    public void setOuterDislike(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        com.bytedance.sdk.openadsdk.core.jc.ycx ycxVar;
        com.bytedance.sdk.component.adexpress.zb.dj<? extends View> djVar = this.av;
        if (djVar != null && (djVar instanceof wwx) && (ycxVar = (com.bytedance.sdk.openadsdk.core.jc.ycx) djVar.lud()) != null) {
            ycxVar.setDislikeOuter(tTDislikeDialogAbstract);
        }
        com.bytedance.sdk.openadsdk.core.jc.sya syaVar = this.yi;
        if (syaVar != null) {
            syaVar.ycx(tTDislikeDialogAbstract);
        }
        this.dj = tTDislikeDialogAbstract;
    }

    public void setSoundMute(boolean z) {
        this.tn = z;
        com.bytedance.sdk.component.adexpress.zb.zb zbVar = this.bhi;
        if (zbVar != null && zbVar.zb() != null) {
            this.bhi.zb().setSoundMute(z);
        }
        com.bytedance.sdk.component.adexpress.zb.dj<? extends View> djVar = this.av;
        if (djVar instanceof com.bytedance.sdk.openadsdk.core.ry.lt.dj) {
            ((com.bytedance.sdk.openadsdk.core.ry.lt.dj) djVar).setSoundMute(z);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dj
    public void setTime(CharSequence charSequence, int i2, int i3, boolean z) {
        try {
            int i4 = Integer.parseInt(String.valueOf(charSequence));
            zb(i4, i2);
            com.bytedance.sdk.openadsdk.core.ry.sya.zb zbVar = this.kgy;
            if (zbVar != null) {
                zbVar.ycx(i4);
            }
        } catch (NumberFormatException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "de85nBW5TN+QWNJOnyepLUw=", "SOs5oQqxbA==", 1672);
        }
    }

    public void setVastVideoHelper(com.bytedance.sdk.openadsdk.core.dj.jw jwVar) {
        this.uu = jwVar;
    }

    public void setVideoBusiness(com.bytedance.sdk.openadsdk.core.syc.dj.zb zbVar) {
        tru truVar = this.mp;
        if (truVar != null) {
            truVar.ycx(zbVar);
        }
    }

    public void setVideoFrameChangeListener(com.bytedance.sdk.openadsdk.ry.fby fbyVar) {
        if (this.mp == null || getJsObject() == null) {
            return;
        }
        getJsObject().ycx(fbyVar);
    }

    public void thx() {
        if (this.ok == null) {
            return;
        }
        fby("render");
        this.tru = SystemClock.elapsedRealtime();
        if (this.ok.mu()) {
            com.bytedance.sdk.openadsdk.core.jc.sya syaVar = this.yi;
            if (syaVar == null) {
                a_(106);
                return;
            } else {
                syaVar.ycx((com.bytedance.sdk.component.adexpress.zb.syc) this);
                this.yi.ycx();
                return;
            }
        }
        this.wie.ycx();
        com.bytedance.sdk.component.adexpress.zb.jc.ycx ycxVar = this.uf;
        if (ycxVar != null) {
            ycxVar.ycx(this);
        }
        try {
            this.uf.ycx();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "de85nBW5TN+QWNJOnyepLUw=", "SesjkQau", 944);
        }
    }

    public boolean tn() {
        com.bytedance.sdk.component.adexpress.zb.dj<? extends View> djVar = this.av;
        return djVar != null && (djVar instanceof wwx);
    }

    public void uh() {
        com.bytedance.sdk.openadsdk.core.model.dj djVarQye;
        com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx;
        com.bytedance.sdk.component.adexpress.zb.dj<? extends View> djVar = this.av;
        if (djVar instanceof tru) {
            if (djVar == null) {
                return;
            }
            ((tru) djVar).ea();
            ycx("show", "adShow", "notifyAdShow");
            com.bytedance.sdk.openadsdk.core.model.tn tnVar = this.ok;
            com.bytedance.sdk.component.utils.jw.zb().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jc.thx.7
                @Override // java.lang.Runnable
                public void run() {
                    thx.this.lud(1);
                }
            }, ((long) (tnVar != null ? tnVar.tru().dj() : 5)) * 1000);
        } else if (djVar instanceof com.bytedance.sdk.openadsdk.core.ry.lt.ul) {
            ((com.bytedance.sdk.openadsdk.core.ry.lt.ul) djVar).ea();
        }
        com.bytedance.sdk.openadsdk.core.model.tn tnVar2 = this.ok;
        if (tnVar2 != null && (djVarQye = tnVar2.qye()) != null && (djVarYcx = djVarQye.ycx()) != null) {
            djVarYcx.ycx(0L);
        }
        if ((this.av instanceof com.bytedance.sdk.openadsdk.core.ry.lt.ul) && com.bytedance.sdk.openadsdk.core.model.wie.ycx(this.ok)) {
            ycx(this.av);
        }
    }

    public void ul() {
        this.thx = new HashSet<>();
        AdSlot adSlot = this.ea;
        if (adSlot != null) {
            this.aeu = adSlot.getExpressViewAcceptedWidth();
            this.xz = this.ea.getExpressViewAcceptedHeight();
            xkz();
            this.fby = this.ea.getCodeId();
            if (TextUtils.equals(this.jc, "fullscreen_interstitial_ad")) {
                this.dv = this.ok.jvd();
            } else if (TextUtils.equals(this.jc, "rewarded_video")) {
                this.dv = this.ok.jxj();
            } else if (TextUtils.equals(this.jc, "open_ad")) {
                com.bytedance.sdk.openadsdk.core.model.tn tnVar = this.ok;
                if (tnVar == null || tnVar.zb() < 0) {
                    this.dv = com.bytedance.sdk.openadsdk.core.pmi.dj().tn(this.fby);
                } else {
                    this.dv = this.ok.zb();
                }
                if (this.dv < 0) {
                    this.dv = 5;
                }
            }
        }
        setBackgroundColor(0);
        if (this.ok.mu()) {
            this.yi = new com.bytedance.sdk.openadsdk.core.jc.sya(this.jw, this, this.ok, this.jc);
            return;
        }
        syc();
        this.duz = new ArrayList();
        dy();
        com.bytedance.sdk.component.adexpress.zb.dy dyVar = this.uz;
        if (dyVar != null) {
            this.mp = (tru) dyVar.zb();
        }
        kgy jsObject = getJsObject();
        if (jsObject != null) {
            jsObject.lt(this.jc);
        }
    }

    public void wwx() {
        try {
            FrameLayout frameLayout = this.ry;
            if (frameLayout == null || frameLayout.getParent() == null) {
                return;
            }
            removeView(this.ry);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "de85nBW5TN+QWNJOnyepLUw=", "We8unhasTcKTXsVSlQ==", 1371);
        }
    }

    public void ycx(View view, int i2, com.bytedance.sdk.component.adexpress.sya syaVar) {
        JSONObject jSONObject;
        View view2 = view;
        com.bytedance.sdk.component.utils.htf.ycx("ClickCreativeListener", "trigger Class2 method1", Integer.valueOf(i2));
        if (i2 == -1 || syaVar == null) {
            return;
        }
        HashMap map = new HashMap();
        if (av.sya(this.ok)) {
            map.put("click_scence", 3);
        } else {
            map.put("click_scence", 1);
        }
        map.put("dynamic_show_type", Integer.valueOf(getDynamicShowType()));
        com.bytedance.sdk.openadsdk.core.model.dy dyVar = (com.bytedance.sdk.openadsdk.core.model.dy) syaVar;
        if (com.bytedance.sdk.openadsdk.component.reward.sya.fby.ycx(this.ok)) {
            map.put("duration", Integer.valueOf(dyVar.wie));
        }
        if (com.bytedance.sdk.openadsdk.core.model.htf.sya(this.ok)) {
            try {
                JSONObject jSONObject2 = dyVar.ry;
                if (jSONObject2 != null) {
                    int iOptInt = jSONObject2.optInt("click_type", 0);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("click_type", iOptInt);
                    map.put("pag_json_data", jSONObject3.toString());
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "de85nBW5TN+QWNJOnyepLUw=", "VOAOmQq/YuKWT9lJ", 1043);
                com.bytedance.sdk.component.utils.htf.sya(th.toString(), new Object[0]);
            }
        }
        jw jwVar = this.lt;
        if (jwVar != null) {
            jwVar.dj(getDynamicShowType());
            this.lt.ycx(map);
        }
        jc jcVar = this.ul;
        if (jcVar != null) {
            jcVar.dj(getDynamicShowType());
            this.ul.ycx(map);
        }
        float f = dyVar.ycx;
        float f2 = dyVar.zb;
        float f3 = dyVar.sya;
        float f4 = dyVar.dj;
        boolean z = dyVar.ea;
        SparseArray<com.bytedance.sdk.openadsdk.core.sya.sya.ycx> sparseArray = dyVar.jc;
        if (sparseArray == null || sparseArray.size() == 0) {
            sparseArray = this.wr;
        }
        SparseArray<com.bytedance.sdk.openadsdk.core.sya.sya.ycx> sparseArray2 = sparseArray;
        String str = dyVar.ul;
        JSONObject jSONObjectYcx = null;
        if (view2 == null) {
            view2 = this;
        } else if (view2 != this) {
            jSONObjectYcx = ycx(view2);
        }
        JSONObject jSONObject4 = jSONObjectYcx;
        dyVar.fby = i2;
        if (jSONObject4 != null && dyVar.jw == null) {
            dyVar.jw = jSONObject4;
        }
        switch (i2) {
            case 1:
                FrameLayout frameLayout = this.ry;
                if (frameLayout != null) {
                    frameLayout.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                }
                com.bytedance.sdk.openadsdk.core.model.tn tnVar = this.ok;
                if (tnVar == null || tnVar.wr() != 1 || z) {
                    jc jcVar2 = this.ul;
                    if (jcVar2 != null) {
                        jcVar2.ycx(dyVar);
                        this.ul.ycx(str);
                        this.ul.ycx(view2, f, f2, f3, f4, sparseArray2, z);
                    }
                    PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.lud;
                    if (pAGExpressAdWrapperListener != null && !dyVar.xkz) {
                        pAGExpressAdWrapperListener.onAdClicked();
                        break;
                    }
                }
                break;
            case 2:
                if (dyVar.ok > 0) {
                    yzp.ycx(true);
                }
                jw jwVar2 = this.lt;
                if (jwVar2 != null) {
                    jwVar2.ycx(dyVar);
                    this.lt.ycx(str);
                    com.bytedance.sdk.component.adexpress.zb.dj<? extends View> djVar = this.av;
                    if (djVar instanceof oty) {
                        this.lt.zb(!((oty) djVar).dy());
                    }
                    if (com.bytedance.sdk.openadsdk.core.model.htf.sya(this.ok) && (jSONObject = dyVar.ry) != null) {
                        this.lt.lud(jSONObject.optBoolean("is_ceiling_page", false));
                    }
                    this.lt.ycx(view2, f, f2, f3, f4, sparseArray2, z);
                }
                PAGExpressAdWrapperListener pAGExpressAdWrapperListener2 = this.lud;
                if (pAGExpressAdWrapperListener2 != null && !dyVar.xkz) {
                    pAGExpressAdWrapperListener2.onAdClicked();
                }
                yzp.ycx(false);
                if (!com.bytedance.sdk.openadsdk.component.reward.sya.fby.ycx(this.ok)) {
                    com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(this.ok, 9);
                }
                break;
            case 3:
                TTDislikeDialogAbstract tTDislikeDialogAbstract = this.dj;
                if (tTDislikeDialogAbstract == null) {
                    com.bytedance.sdk.openadsdk.sya.sya syaVar2 = this.sya;
                    if (syaVar2 == null) {
                        TTDelegateActivity.ycx(this.ok, this.dwi);
                    } else {
                        syaVar2.ycx();
                    }
                } else {
                    tTDislikeDialogAbstract.show();
                }
                break;
            case 4:
                FrameLayout frameLayout2 = this.ry;
                if (frameLayout2 != null) {
                    frameLayout2.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                }
                com.bytedance.sdk.openadsdk.core.model.tn tnVar2 = this.ok;
                if (tnVar2 == null || tnVar2.wr() != 1 || z) {
                    oby.sya(this.ok);
                    if ("embeded_ad".equals(this.jc) && rmf() && !this.xkz && oby.sya(this.ok)) {
                        jw jwVar3 = this.lt;
                        if (jwVar3 != null) {
                            jwVar3.ycx(dyVar);
                            this.lt.ycx(str);
                            this.lt.ycx(view2, f, f2, f3, f4, sparseArray2, z);
                        }
                    } else {
                        jc jcVar3 = this.ul;
                        if (jcVar3 != null) {
                            jcVar3.ycx(dyVar);
                            this.ul.ycx(str);
                            this.ul.ycx(view2, f, f2, f3, f4, sparseArray2, z);
                        }
                    }
                    PAGExpressAdWrapperListener pAGExpressAdWrapperListener3 = this.lud;
                    if (pAGExpressAdWrapperListener3 != null && !dyVar.xkz) {
                        pAGExpressAdWrapperListener3.onAdClicked();
                        break;
                    }
                }
                break;
            case 5:
                ycx(!this.tn, "dynamicClick");
                break;
            case 6:
                ycx();
                break;
            case 7:
                ycx(this.ok);
                break;
            default:
                switch (i2) {
                    case 13:
                        int i3 = dyVar.syc;
                        if (i3 >= 0) {
                            JSONObject jSONObject5 = new JSONObject();
                            try {
                                jSONObject5.put("switch", i3);
                                ycx(jSONObject5);
                            } catch (Throwable th2) {
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "de85nBW5TN+QWNJOnyepLUw=", "VOAOmQq/YuKWT9lJ", 1183);
                                return;
                            }
                        }
                        break;
                    case 14:
                        ycx(2);
                        break;
                    case 15:
                        ycx(3);
                        break;
                }
                break;
        }
    }

    public void zb(int i2, int i3) {
        int iMin;
        if (TextUtils.equals(this.jc, "banner_ad")) {
            return;
        }
        int i4 = this.dv;
        int i5 = ((i3 < i4 || i4 < 0 || !(this.oty || TextUtils.equals(this.jc, "open_ad"))) && !((i2 == 0 && TextUtils.equals(this.jc, "open_ad")) || lud() == 5)) ? 0 : 1;
        if (i3 <= this.dv) {
            com.bytedance.sdk.openadsdk.core.model.tn tnVar = this.ok;
            iMin = (tnVar == null || tnVar.ci() == null) ? this.dv - i3 : (int) (Math.min(this.dv, this.ok.ci().lt() * ((double) this.ok.ci().wwx())) - ((double) i3));
        } else {
            iMin = 0;
        }
        com.bytedance.sdk.component.adexpress.zb.zb zbVar = this.bhi;
        if (zbVar != null && zbVar.zb() != null) {
            this.bhi.zb().setTime(String.valueOf(i2), i5, iMin, false);
        }
        com.bytedance.sdk.component.adexpress.zb.dj<? extends View> djVar = this.av;
        if (djVar instanceof com.bytedance.sdk.openadsdk.core.ry.lt.dj) {
            ((com.bytedance.sdk.openadsdk.core.ry.lt.dj) djVar).setTime(String.valueOf(i2), i5, iMin, false);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class sya {
        private boolean sya;
        private boolean ycx;
        private boolean zb;

        private sya() {
            this.ycx = true;
            this.zb = true;
            this.sya = false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ycx(boolean z, boolean z2, boolean z3) {
            this.sya = z;
            this.zb = z2;
            this.ycx = z3;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class ycx {
        private final Set<String> dj;
        private zb lud;
        private boolean sya;
        private boolean ycx;
        private final sya zb;

        private ycx() {
            this.ycx = false;
            this.zb = new sya();
            this.sya = false;
            this.dj = new HashSet();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean sya() {
            return (this.ycx || this.sya || ycx()) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ycx(boolean z, boolean z2, boolean z3) {
            this.ycx = false;
            this.sya = false;
            this.dj.clear();
            this.zb.ycx(z, z2, z3);
            dj();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean zb() {
            return (this.zb.ycx && this.zb.zb && this.zb.sya) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void dj() {
            this.lud = null;
        }

        private boolean ycx() {
            return !this.dj.isEmpty();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ycx(String str, String str2, boolean z) {
            this.lud = new zb(str, str2, z);
        }
    }

    private void lt(String str) {
    }

    public void lt() {
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dj
    public void onvideoComplate() {
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dj
    public void setTimeUpdate(int i2) {
    }

    public void lud(int i2) {
        if (com.bytedance.sdk.openadsdk.core.model.htf.sya(this.ok)) {
            com.bytedance.sdk.component.adexpress.zb.dj<? extends View> djVar = this.av;
            if (djVar instanceof tru) {
                ((tru) djVar).zb(i2);
            }
        }
    }

    public int lud() {
        return 0;
    }

    public void sya(JSONObject jSONObject) {
    }

    public com.bytedance.sdk.openadsdk.oty.zb.lud.ycx sya(int i2) {
        return new com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(i2);
    }

    public long sya() {
        return 0L;
    }

    public long dj() {
        return 0L;
    }

    public void fby() {
        this.wie = new com.bytedance.sdk.openadsdk.dj.uh(1, this.jc, this.ok);
    }

    public thx(@NonNull Context context, com.bytedance.sdk.openadsdk.core.model.tn tnVar, AdSlot adSlot, String str) {
        super(context);
        this.ycx = true;
        this.zb = 0;
        this.jc = "embeded_ad";
        this.fby = null;
        this.syc = false;
        this.pmi = true;
        this.uh = -1;
        this.rmy = "";
        this.yzp = new ycx();
        this.tn = false;
        this.nji = true;
        this.dv = -1;
        this.hf = new com.bytedance.sdk.openadsdk.dj.ul();
        this.tru = 0L;
        this.sz = new AtomicBoolean(false);
        this.xym = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.jc.thx.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                thx thxVar = thx.this;
                if (thxVar.pmi && thxVar.jc()) {
                    thx.this.av();
                    thx thxVar2 = thx.this;
                    thxVar2.removeCallbacks(thxVar2.rl);
                    thx thxVar3 = thx.this;
                    thxVar3.postDelayed(thxVar3.rl, 500L);
                }
            }
        };
        this.rl = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jc.thx.3
            @Override // java.lang.Runnable
            public void run() {
                boolean zYcx = ifb.ycx(thx.this, 0, 5, false);
                thx thxVar = thx.this;
                if (zYcx) {
                    thxVar.lt(thxVar.getVisibility());
                } else {
                    thxVar.lt(8);
                }
            }
        };
        this.zr = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jc.thx.4
            @Override // java.lang.Runnable
            public void run() {
                thx.this.lt(0);
            }
        };
        this.bba = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jc.thx.5
            @Override // java.lang.Runnable
            public void run() {
                thx.this.lt(8);
            }
        };
        this.ur = 8;
        this.wr = new SparseArray<>();
        this.giw = -1.0f;
        this.sg = -1.0f;
        this.bh = -1.0f;
        this.aq = -1.0f;
        this.bjp = 0L;
        this.tx = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jc.thx.10
            @Override // java.lang.Runnable
            public void run() {
                thx.this.dj("delayed_confirm");
            }
        };
        this.jc = str;
        this.jw = context;
        this.ok = tnVar;
        this.ea = adSlot;
        this.tn = false;
        ul();
    }

    public void zb(int i2) {
    }

    public static /* synthetic */ void zb(thx thxVar, String str) {
    }

    public boolean zb(com.bytedance.sdk.component.adexpress.zb.xkz xkzVar) {
        return true;
    }

    public boolean zb(JSONObject jSONObject) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zb(boolean z, String str) {
        if (this.yzp.sya != z) {
            this.yzp.sya = z;
            "dispatchSystemInterrupt before send, reason=".concat(String.valueOf(str));
            ycx("system_interrupt", z ? "adDismiss" : "adShow", str);
            return;
        }
        lt("dispatchSystemInterrupt ignore no state change, reason=".concat(String.valueOf(str)));
    }

    public void zb() {
    }

    public void zb(int i2, String str) {
        kgy kgyVarOty;
        com.bytedance.sdk.component.adexpress.zb.dj<? extends View> djVar = this.av;
        if (djVar == null || !(djVar instanceof tru) || (kgyVarOty = ((tru) djVar).oty()) == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("time", i2);
            jSONObject.put("flag", str);
            kgyVarOty.ycx("onVideoPaused", jSONObject);
        } catch (JSONException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "de85nBW5TN+QWNJOnyepLUw=", "VeE5nAWlX86ET9htjQSzLV8=", 1771);
        }
    }

    public void zb(String str) {
        "exitBizState type=".concat(String.valueOf(str));
        if (lud(str)) {
            if (this.yzp.dj.remove(str)) {
                "exitBizState before send, type=".concat(String.valueOf(str));
                ycx(str, "adShow", "exitBizState:".concat(String.valueOf(str)));
                return;
            } else {
                lt("exitBizState ignore: not active, type=".concat(String.valueOf(str)));
                return;
            }
        }
        lt("exitBizState ignore: unsupported type=".concat(String.valueOf(str)));
    }

    public thx(@NonNull Context context, com.bytedance.sdk.openadsdk.core.model.tn tnVar, AdSlot adSlot, String str, boolean z, boolean z2) {
        super(context);
        this.ycx = true;
        this.zb = 0;
        this.jc = "embeded_ad";
        this.fby = null;
        this.syc = false;
        this.pmi = true;
        this.uh = -1;
        this.rmy = "";
        this.yzp = new ycx();
        this.tn = false;
        this.nji = true;
        this.dv = -1;
        this.hf = new com.bytedance.sdk.openadsdk.dj.ul();
        this.tru = 0L;
        this.sz = new AtomicBoolean(false);
        this.xym = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.jc.thx.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                thx thxVar = thx.this;
                if (thxVar.pmi && thxVar.jc()) {
                    thx.this.av();
                    thx thxVar2 = thx.this;
                    thxVar2.removeCallbacks(thxVar2.rl);
                    thx thxVar3 = thx.this;
                    thxVar3.postDelayed(thxVar3.rl, 500L);
                }
            }
        };
        this.rl = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jc.thx.3
            @Override // java.lang.Runnable
            public void run() {
                boolean zYcx = ifb.ycx(thx.this, 0, 5, false);
                thx thxVar = thx.this;
                if (zYcx) {
                    thxVar.lt(thxVar.getVisibility());
                } else {
                    thxVar.lt(8);
                }
            }
        };
        this.zr = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jc.thx.4
            @Override // java.lang.Runnable
            public void run() {
                thx.this.lt(0);
            }
        };
        this.bba = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jc.thx.5
            @Override // java.lang.Runnable
            public void run() {
                thx.this.lt(8);
            }
        };
        this.ur = 8;
        this.wr = new SparseArray<>();
        this.giw = -1.0f;
        this.sg = -1.0f;
        this.bh = -1.0f;
        this.aq = -1.0f;
        this.bjp = 0L;
        this.tx = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jc.thx.10
            @Override // java.lang.Runnable
            public void run() {
                thx.this.dj("delayed_confirm");
            }
        };
        this.jc = str;
        this.jw = context;
        this.ok = tnVar;
        this.ea = adSlot;
        this.tn = z;
        this.nji = z2;
        ul();
    }

    public void ul(int i2) {
        com.bytedance.sdk.component.adexpress.zb.dj<? extends View> djVar = this.av;
        if ((djVar instanceof com.bytedance.sdk.openadsdk.core.ry.lt.ul) && i2 == 4) {
            ((com.bytedance.sdk.openadsdk.core.ry.lt.ul) djVar).jc();
        }
    }

    private void ul(String str) {
        this.yzp.dj();
        lt("resetLastAdVisibleEventState, reason=".concat(String.valueOf(str)));
    }

    public void ycx(int i2) {
    }

    public void ycx(int i2, com.bytedance.sdk.component.adexpress.zb.xkz xkzVar) {
    }

    public void ycx(int i2, String str) {
    }

    public void ycx(com.bytedance.sdk.component.adexpress.zb.ry.ycx ycxVar) {
    }

    private void ycx(String str, String str2, String str3, boolean z) {
    }

    public void ycx(String str, JSONObject jSONObject) {
    }

    public void ycx(boolean z, String str) {
    }

    public boolean ycx(JSONObject jSONObject) {
        return false;
    }

    private void ycx(String str, String str2, String str3) {
        com.bytedance.sdk.component.adexpress.zb.dj<? extends View> djVar = this.av;
        if (djVar instanceof tru) {
            try {
                kgy kgyVarOty = ((tru) djVar).oty();
                if (kgyVarOty == null) {
                    return;
                }
                boolean zIfb = ifb();
                if (ycx(str, str2, zIfb, str3)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("adVisible", zIfb);
                jSONObject.put(NotificationCompat.CATEGORY_STATUS, str2);
                jSONObject.put("type", str);
                kgyVarOty.ycx("adShowAndStatus", jSONObject);
                this.yzp.ycx(str, str2, zIfb);
                ycx(str3, str, str2, zIfb);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "de85nBW5TN+QWNJOnyepLUw=", "SOsjkSK4Ws+PXfZTiCK0KU/7Pg==", 795);
            }
        }
    }

    public void ycx(int i2, boolean z, boolean z2) {
        this.pmi = z;
        removeCallbacks(this.bba);
        removeCallbacks(this.zr);
        if (i2 == 0) {
            Runnable runnable = this.zr;
            if (z2) {
                runnable.run();
                return;
            } else {
                postDelayed(runnable, 50L);
                return;
            }
        }
        Runnable runnable2 = this.bba;
        if (z2) {
            runnable2.run();
        } else {
            postDelayed(runnable2, 50L);
        }
    }

    public void ycx() {
    }

    public static JSONObject ycx(View view) {
        try {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(TJAdUnitConstants.String.WIDTH, view.getWidth());
            jSONObject.put(TJAdUnitConstants.String.HEIGHT, view.getHeight());
            jSONObject.put(TtmlNode.LEFT, iArr[0]);
            jSONObject.put("top", iArr[1]);
            return jSONObject;
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "de85nBW5TN+QWNJOnyepLUw=", "XOs5pwa/fe6OTNg=", 1215);
            return null;
        }
    }

    public void ycx(com.bytedance.sdk.component.adexpress.zb.dj<? extends View> djVar, com.bytedance.sdk.component.adexpress.zb.xkz xkzVar) {
        com.bytedance.sdk.openadsdk.core.model.tn tnVar;
        this.sz.set(true);
        this.av = djVar;
        yzp();
        djVar.sya();
        if (this.ur != getWindowVisibility() && jw()) {
            lt(getWindowVisibility());
        }
        if (djVar.sya() == 3 && (tnVar = this.ok) != null && tnVar.iq() == 1) {
            this.ok.ry(0);
        }
        if (djVar.sya() != 1 || (djVar instanceof com.bytedance.sdk.openadsdk.core.ry.lt.dj)) {
            View viewLud = djVar.lud();
            if (viewLud.getParent() != null) {
                ((ViewGroup) viewLud.getParent()).removeView(viewLud);
            }
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                arrayList.add(getChildAt(i2));
            }
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                if (arrayList.get(i3) instanceof com.bytedance.sdk.component.jw.fby) {
                    removeView((View) arrayList.get(i3));
                }
            }
            if (com.bytedance.sdk.openadsdk.core.model.htf.sya(this.ok)) {
                addView(djVar.lud(), new FrameLayout.LayoutParams(-1, -1));
            } else {
                addView(djVar.lud());
            }
        }
        com.bytedance.sdk.openadsdk.core.model.tn tnVar2 = this.ok;
        if (tnVar2 != null) {
            com.bytedance.sdk.openadsdk.dy.dj.ycx(tnVar2.jw(), this.tru, this.jc, djVar.sya());
        }
        com.bytedance.sdk.component.adexpress.zb.jw jwVar = this.iq;
        if (jwVar != null) {
            ((xkz) jwVar).jc();
        }
        PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.lud;
        if (pAGExpressAdWrapperListener != null) {
            pAGExpressAdWrapperListener.onRenderSuccess(this, (float) xkzVar.dj(), (float) xkzVar.lud());
        }
        if ((this.av instanceof com.bytedance.sdk.openadsdk.core.ry.lt.ul) && com.bytedance.sdk.openadsdk.core.model.wie.ycx(this.ok)) {
            hf();
        }
        if (!com.bytedance.sdk.openadsdk.component.reward.sya.fby.ycx(this.ok) && zb(xkzVar)) {
            com.bytedance.sdk.openadsdk.oty.zb.lud.ycx(this, this.ok, sya(getDynamicShowType()));
        }
        tn tnVar3 = this.dc;
        if (tnVar3 != null) {
            tnVar3.ycx(this.ok, this.jc);
        }
        com.bytedance.sdk.openadsdk.core.model.tn tnVar4 = this.ok;
        if (tnVar4 != null) {
            tnVar4.bh(djVar.sya());
        }
    }

    public JSONObject ycx(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        if (!(this.av instanceof tru)) {
            return null;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            int renderEngineCacheType = getRenderEngineCacheType();
            if (tnVar != null) {
                if (tnVar.jp() != null && tnVar.jp().ok()) {
                    jSONObject.put("engine_version", tnVar.jp().ea());
                } else if (tnVar.nc() != null) {
                    if (com.bytedance.sdk.openadsdk.component.reward.sya.fby.ycx(tnVar)) {
                        jSONObject.put("engine_version", "v4");
                    } else {
                        jSONObject.put("engine_version", "v3");
                    }
                } else if (com.bytedance.sdk.openadsdk.component.reward.sya.fby.ycx(tnVar) && com.bytedance.sdk.openadsdk.core.model.htf.lud(tnVar)) {
                    jSONObject.put("engine_version", "v4");
                } else {
                    jSONObject.put("engine_version", "v1");
                }
            }
            jSONObject.put("engine_type", renderEngineCacheType);
            return jSONObject;
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "de85nBW5TN+QWNJOnyepLUw=", "XOs5o1CObMmET8VtjQOhJUg=", 1541);
            e.getMessage();
            return jSONObject;
        }
    }

    public void ycx(com.bytedance.sdk.component.adexpress.zb.dj djVar) {
        if (this.kgy == null) {
            return;
        }
        try {
            if (djVar instanceof com.bytedance.sdk.openadsdk.core.ry.lt.ul) {
                ViewGroup viewGroup = (ViewGroup) ((com.bytedance.sdk.openadsdk.core.ry.lt.ul) djVar).lt().ea();
                this.wwx = viewGroup;
                if (viewGroup != null) {
                    this.kgy.zb();
                    View viewSya = this.kgy.sya();
                    if (viewSya != null) {
                        ViewGroup viewGroup2 = (ViewGroup) viewSya.getParent();
                        if (viewGroup2 != null) {
                            viewGroup2.removeView(viewSya);
                        }
                        this.wwx.addView(viewSya, new ViewGroup.LayoutParams(-1, -1));
                    }
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "de85nBW5TN+QWNJOnyepLUw=", "SesjkQauTMaTU+dRjQihKlfr", 1809);
        }
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar, AdSlot adSlot, String str, boolean z, boolean z2) {
        if (tnVar == null) {
            return;
        }
        this.jc = str;
        this.ok = tnVar;
        this.ea = adSlot;
        this.tn = z;
        this.nji = z2;
        int iTx = tnVar.tx();
        this.zb = iTx;
        if (iTx != 10) {
            return;
        }
        this.ifb = true;
        ul();
        thx();
        this.ifb = false;
    }

    public void ycx(String str) {
        "enterBizState type=".concat(String.valueOf(str));
        if (lud(str)) {
            if (this.yzp.dj.add(str)) {
                removeCallbacks(this.tx);
                "enterBizState before send, type=".concat(String.valueOf(str));
                ycx(str, "adDismiss", "enterBizState:".concat(String.valueOf(str)));
                return;
            }
            lt("enterBizState ignore: already active, type=".concat(String.valueOf(str)));
            return;
        }
        lt("enterBizState ignore: unsupported type=".concat(String.valueOf(str)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        if (this.jw == null || tnVar == null) {
            return;
        }
        String strYcx = com.bytedance.sdk.openadsdk.core.widget.lud.ycx();
        com.bytedance.sdk.openadsdk.core.widget.lud.ycx(strYcx, this);
        if (com.bytedance.sdk.openadsdk.utils.zb.lud() && com.bytedance.sdk.openadsdk.core.pmi.dj().av()) {
            IABLandingPageActivity.ycx(this.jw, tnVar, this.jc, strYcx, "privacy");
        } else {
            TTWebsiteActivity.ycx(this.jw, tnVar, this.jc, strYcx, "privacy");
        }
    }

    private boolean ycx(String str, String str2, boolean z, String str3) {
        zb zbVar = this.yzp.lud;
        if (zbVar == null || !TextUtils.equals("system_interrupt", str) || !TextUtils.equals(zbVar.zb, str2) || zbVar.sya != z) {
            return false;
        }
        StringBuilder sbO = js1.o("sendAdShowAndStatus skip duplicate system_interrupt, reason=", str3, ", lastType=");
        dv9.x(sbO, zbVar.ycx, ", currentType=", str, ", status=");
        sbO.append(str2);
        sbO.append(", adVisible=");
        sbO.append(z);
        lt(sbO.toString());
        return true;
    }
}
