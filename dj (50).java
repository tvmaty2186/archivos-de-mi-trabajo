package com.bytedance.sdk.openadsdk.core.ry.lt;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.core.dy;
import com.bytedance.adsdk.ugeno.core.ok;
import com.bytedance.adsdk.ugeno.core.ry;
import com.bytedance.adsdk.ugeno.core.syc;
import com.bytedance.sdk.component.adexpress.zb.xkz;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.core.jc.thx;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.settings.ea;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.yzp;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dj implements dy, syc, com.bytedance.sdk.component.adexpress.dynamic.dj, com.bytedance.sdk.component.adexpress.zb.dj<View> {
    protected static int thx = 24;
    protected JSONObject dj;
    protected JSONObject dv;
    protected float dy;
    protected com.bytedance.sdk.component.adexpress.zb.fby fby;
    private boolean hf;
    protected xkz jc;
    protected com.bytedance.sdk.openadsdk.core.jc.dy jw;
    protected ycx lt;
    protected tn lud;
    protected com.bytedance.adsdk.ugeno.zb.sya ok;
    private com.bytedance.sdk.component.adexpress.zb.ul oty;
    protected long pmi;
    private thx rmy;
    protected com.bytedance.adsdk.ugeno.zb.sya ry;
    protected com.bytedance.adsdk.ugeno.zb.sya<View> sya;
    protected float syc;
    protected long uh;
    protected FrameLayout ul;
    protected float wie;
    protected String wwx;
    protected float xkz;
    private lud xz;
    protected ok ycx;
    protected Context zb;
    protected boolean htf = true;
    private long tru = 0;
    private float bhi = 0.0f;
    private float av = 0.0f;
    private float rmf = 0.0f;
    private float aeu = 0.0f;
    public SparseArray<com.bytedance.sdk.openadsdk.core.sya.sya.ycx> tn = new SparseArray<>();
    private String kgy = "";
    private final com.bytedance.sdk.component.fby.zb.sya ifb = new com.bytedance.sdk.component.fby.zb.sya("ugen_render_template") { // from class: com.bytedance.sdk.openadsdk.core.ry.lt.dj.1
        @Override // java.lang.Runnable
        public void run() {
            dj djVar = dj.this;
            djVar.dj = djVar.ycx();
            dj djVar2 = dj.this;
            djVar2.dv = djVar2.zb();
            dj djVar3 = dj.this;
            djVar3.xz = new lud(djVar3.zb, djVar3.lud, djVar3.wwx, djVar3.dv);
            thx thxVar = dj.this.rmy;
            dj djVar4 = dj.this;
            if (thxVar != null) {
                djVar4.kgy = djVar4.rmy.getUgenTemplateErrorReason();
            } else {
                djVar4.kgy = "expressView is null";
            }
            com.bytedance.sdk.openadsdk.core.syc.sya().post(dj.this.yzp);
        }
    };
    private final Runnable yzp = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ry.lt.dj.2
        @Override // java.lang.Runnable
        public void run() {
            if (dj.this.oty != null) {
                dj djVar = dj.this;
                djVar.zb(djVar.oty);
            }
        }
    };
    private boolean dwi = false;
    protected AtomicBoolean ea = new AtomicBoolean(false);

    static {
        if (pmi.ycx() != null) {
            thx = pmi.zb();
        }
    }

    public dj(Context context, tn tnVar, boolean z, ycx ycxVar, ViewGroup viewGroup) {
        this.zb = context;
        this.hf = z;
        this.ycx = new ok(context);
        this.lud = tnVar;
        this.lt = ycxVar;
        this.ul = new FrameLayout(context);
        if (viewGroup instanceof thx) {
            this.rmy = (thx) viewGroup;
        }
        this.wwx = ycxVar.dj();
    }

    private void jw() {
        com.bytedance.adsdk.ugeno.zb.sya<T> syaVarLud;
        if (this.sya == null) {
            return;
        }
        if (this.lud.gjd() && (syaVarLud = this.sya.lud("tvskip")) != 0) {
            syaVarLud.sya(8);
        }
        com.bytedance.adsdk.ugeno.zb.sya<T> syaVarLud2 = this.sya.lud("skip");
        if (syaVarLud2 != 0 && (syaVarLud2 instanceof com.bytedance.adsdk.ugeno.jc.dj.sya)) {
            if (!ea.zb().syc(String.valueOf(this.lud.ksy())) || this.lud.iq() == 5 || this.lud.iq() == 6 || this.lud.tz() == 3) {
                ((com.bytedance.adsdk.ugeno.jc.dj.sya) syaVarLud2).xkz("local://tt_close_btn");
                syaVarLud2.zb();
            }
        }
    }

    private void ycx(ry ryVar) {
        JSONObject jSONObjectDj;
        boolean zYcx;
        int i2;
        String str;
        lud ludVar;
        lud ludVar2;
        lud ludVar3;
        if (this.fby == null) {
            return;
        }
        String strOptString = ryVar.sya().optString("type");
        if ("swiperLeft".equals(strOptString) && (ludVar3 = this.xz) != null) {
            ludVar3.zb();
            return;
        }
        if ("swiperRight".equals(strOptString) && (ludVar2 = this.xz) != null) {
            ludVar2.sya();
            return;
        }
        int i3 = 2;
        if (!"swiperClick".equals(strOptString) || (ludVar = this.xz) == null) {
            jSONObjectDj = null;
            zYcx = false;
            i2 = 0;
        } else {
            zYcx = ludVar.ycx(ryVar);
            jSONObjectDj = this.xz.dj();
            i2 = 2;
        }
        strOptString.getClass();
        switch (strOptString) {
            case "privacy":
                i3 = 7;
                break;
            case "feedback":
                i3 = 3;
                break;
            case "mute":
                i3 = 5;
                break;
            case "skip":
                i3 = 6;
                break;
            case "video":
                i3 = 4;
                break;
            case "creative":
                break;
            default:
                i3 = i2;
                break;
        }
        com.bytedance.adsdk.ugeno.zb.sya syaVarYcx = ryVar.ycx();
        com.bytedance.sdk.openadsdk.core.model.dy.ycx ycxVarYcx = new com.bytedance.sdk.openadsdk.core.model.dy.ycx().dj(this.xkz).sya(this.syc).zb(this.dy).ycx(this.wie).zb(this.pmi).ycx(this.uh).ycx(this.tn).ycx(ryVar.zb() != 1 || this.htf);
        if (syaVarYcx == null) {
            str = "";
        } else {
            str = syaVarYcx.kgy() + "_" + syaVarYcx.rmy();
        }
        this.fby.ycx(ryVar.ycx().ea(), i3, ycxVarYcx.ycx(str).zb(zYcx).zb(jSONObjectDj).ycx());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zb(com.bytedance.sdk.component.adexpress.zb.ul ulVar) {
        boolean z = this instanceof com.bytedance.sdk.openadsdk.core.ry.lt.ycx.lt;
        ycx ycxVar = this.lt;
        if (z) {
            ycxVar.lud().ul(1);
        } else {
            ycxVar.rmy().ycx();
        }
        if (this.dj == null) {
            ulVar.ycx(Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, "ugen template is null real reason is " + this.kgy);
            return;
        }
        if (this.dv == null) {
            ulVar.ycx(Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, "ugen data is null");
            return;
        }
        int iDj = dj();
        if (this.ycx.ycx()) {
            List<String> listZb = this.ycx.zb();
            if (listZb == null) {
                ulVar.ycx(138, "unknow widget");
                return;
            }
            ulVar.ycx(138, "unknow widget;" + listZb.toString());
            return;
        }
        if (iDj != 0) {
            ulVar.ycx(iDj, "ugen render fail");
            return;
        }
        if (this.sya == null) {
            ulVar.ycx(138, "ugen render error");
            return;
        }
        zb zbVar = new zb();
        this.jc = zbVar;
        zbVar.zb(true);
        this.jc.ycx(sya());
        setSoundMute(this.hf);
        jw();
        com.bytedance.adsdk.ugeno.zb.sya syaVarFby = fby();
        this.ok = syaVarFby;
        if (syaVarFby != null && (syaVarFby instanceof com.bytedance.sdk.openadsdk.core.ry.zb.ul.zb)) {
            ((zb) this.jc).ycx((FrameLayout) ((com.bytedance.sdk.openadsdk.core.ry.zb.ul.zb) syaVarFby).dj());
        }
        lud ludVar = this.xz;
        if (ludVar != null) {
            ludVar.ycx();
        }
        com.bytedance.adsdk.ugeno.zb.sya syaVarLt = lt();
        this.ry = syaVarLt;
        if (syaVarLt != null && (syaVarLt instanceof com.bytedance.adsdk.ugeno.jc.zb.zb)) {
            ((zb) this.jc).zb((FrameLayout) syaVarLt.ea());
        }
        if (av.sya(this.lud)) {
            com.bytedance.adsdk.ugeno.zb.sya syaVarUl = ul();
            if (syaVarUl instanceof com.bytedance.sdk.openadsdk.core.ry.zb.dj.zb) {
                ((zb) this.jc).sya(((com.bytedance.sdk.openadsdk.core.ry.zb.dj.zb) syaVarUl).dj());
            }
        }
        int iIfb = this.sya.ifb();
        int iYzp = this.sya.yzp();
        this.ul.removeAllViews();
        this.ul.addView(this.sya.ea(), new FrameLayout.LayoutParams(iIfb, iYzp));
        float fRmf = this.lt.rmf();
        float fAeu = this.lt.aeu();
        float fZb = dc.zb(this.zb, fRmf);
        float fZb2 = dc.zb(this.zb, fAeu);
        if (sya() == 7) {
            FrameLayout frameLayout = this.ul;
            if (fAeu <= 0.0f) {
                frameLayout.setLayoutParams(new FrameLayout.LayoutParams((int) fZb, -2));
            } else {
                frameLayout.setLayoutParams(new FrameLayout.LayoutParams((int) fZb, (int) fZb2));
            }
        } else {
            this.ul.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        }
        if (fAeu <= 0.0f || fRmf <= 0.0f) {
            this.ul.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            int iSya = dc.sya(this.zb, this.ul.getMeasuredWidth());
            int iSya2 = dc.sya(this.zb, this.ul.getMeasuredHeight());
            this.jc.ycx(iSya);
            this.jc.zb(iSya2);
        } else {
            this.jc.ycx(fRmf);
            this.jc.zb(fAeu);
        }
        if (this.ea.get()) {
            ulVar.ycx(Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, "ugen render timeout");
        } else {
            this.ycx.ycx(this.sya, "renderDidFinish", new Object[0]);
            ulVar.ycx(this.ul, this.jc);
        }
    }

    public int dj() {
        this.ycx.ycx((syc) this);
        this.ycx.ycx((dy) this);
        com.bytedance.adsdk.ugeno.zb.sya<View> syaVarYcx = this.ycx.ycx(this.dj);
        this.sya = syaVarYcx;
        lud ludVar = this.xz;
        if (ludVar != null && syaVarYcx != null) {
            ludVar.ycx(syaVarYcx);
        }
        if (!(this instanceof com.bytedance.sdk.openadsdk.core.ry.lt.ycx.lt)) {
            this.lt.rmy().zb();
            this.lt.rmy().sya();
        }
        this.ycx.zb(this.dv);
        return 0;
    }

    public com.bytedance.adsdk.ugeno.zb.sya fby() {
        com.bytedance.adsdk.ugeno.zb.sya<View> syaVar = this.sya;
        if (syaVar == null) {
            return null;
        }
        return syaVar.lud("video");
    }

    public com.bytedance.adsdk.ugeno.zb.sya lt() {
        com.bytedance.adsdk.ugeno.zb.sya<View> syaVar = this.sya;
        if (syaVar == null) {
            return null;
        }
        return syaVar.lt("PlayableComponent");
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.dj
    public View lud() {
        return this.ul;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dj
    public void setSoundMute(boolean z) {
        com.bytedance.adsdk.ugeno.zb.sya<T> syaVarLud;
        com.bytedance.adsdk.ugeno.zb.sya<View> syaVar = this.sya;
        if (syaVar == null || (syaVarLud = syaVar.lud(CampaignEx.JSON_NATIVE_VIDEO_MUTE)) == 0) {
            return;
        }
        if (z) {
            ((com.bytedance.adsdk.ugeno.jc.dj.sya) syaVarLud).xkz("local://tt_reward_full_mute");
        } else {
            ((com.bytedance.adsdk.ugeno.jc.dj.sya) syaVarLud).xkz("local://tt_reward_full_unmute");
        }
        syaVarLud.zb();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dj
    public void setTime(CharSequence charSequence, int i2, int i3, boolean z) {
        if (this.sya == null) {
            return;
        }
        boolean z2 = i2 == 1;
        ycx(charSequence, z2, i3, z);
        zb(charSequence, z2, i3, z);
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.dj
    public int sya() {
        return this.lud.tx();
    }

    public com.bytedance.adsdk.ugeno.zb.sya ul() {
        return null;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dj
    public void onvideoComplate() {
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dj
    public void setTimeUpdate(int i2) {
    }

    @Override // com.bytedance.adsdk.ugeno.core.syc
    public void ycx(com.bytedance.adsdk.ugeno.zb.sya syaVar, String str, com.bytedance.adsdk.ugeno.lud.lt.ycx ycxVar) {
    }

    public void ycx(tn tnVar, boolean z, ycx ycxVar, ViewGroup viewGroup) {
        this.lud = tnVar;
        this.lt = ycxVar;
        this.wwx = ycxVar.dj();
        if (viewGroup instanceof thx) {
            this.rmy = (thx) viewGroup;
        }
        this.hf = z;
    }

    @Override // com.bytedance.sdk.component.adexpress.zb.dj
    public void ycx(com.bytedance.sdk.component.adexpress.zb.ul ulVar) {
        this.oty = ulVar;
        yzp.sya((Runnable) this.ifb);
    }

    public JSONObject ycx() {
        return this.lt.sya();
    }

    public void ycx(boolean z) {
        this.ea.set(z);
    }

    public void ycx(com.bytedance.sdk.component.adexpress.zb.fby fbyVar) {
        this.fby = fbyVar;
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.jc.dy dyVar) {
        this.jw = dyVar;
    }

    public void ycx(com.bytedance.sdk.openadsdk.core.widget.lt ltVar) {
        lud ludVar = this.xz;
        if (ludVar != null) {
            ludVar.ycx(ltVar);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.syc
    public void ycx(ry ryVar, syc.zb zbVar, syc.ycx ycxVar) {
        if (ryVar == null) {
            return;
        }
        if (ryVar.zb() == 1 || ryVar.zb() == 4) {
            ycx(ryVar);
        }
        if (ryVar.zb() == 10) {
            ycx(ryVar.sya());
        }
        if (zbVar == null || ryVar.dj() == null) {
            return;
        }
        zbVar.ycx(ryVar.dj());
    }

    private void ycx(JSONObject jSONObject) {
        com.bytedance.adsdk.ugeno.zb.sya<T> syaVarLud;
        if (this.sya == null || jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("type");
        String strOptString2 = jSONObject.optString("nodeId");
        if (TextUtils.isEmpty(strOptString2) || (syaVarLud = this.sya.lud(strOptString2)) == 0) {
            return;
        }
        if (TextUtils.equals(strOptString, "onShow")) {
            syaVarLud.sya(0);
        } else if (TextUtils.equals(strOptString, "onDismiss")) {
            syaVarLud.sya(8);
        }
    }

    public void ycx(long j, long j2) {
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0059  */
    @Override // com.bytedance.adsdk.ugeno.core.dy
    public void ycx(com.bytedance.adsdk.ugeno.zb.sya syaVar, MotionEvent motionEvent) {
        int i2;
        int action = motionEvent.getAction();
        int i3 = 0;
        int i4 = 1;
        if (action != 0) {
            if (action == 1) {
                this.dy = motionEvent.getRawX();
                this.wie = motionEvent.getRawY();
                if (Math.abs(this.dy - this.xkz) >= thx || Math.abs(this.wie - this.syc) >= thx) {
                    this.htf = false;
                }
                this.uh = System.currentTimeMillis();
            } else {
                if (action == 2) {
                    this.rmf = Math.abs(motionEvent.getX() - this.bhi) + this.rmf;
                    this.aeu = Math.abs(motionEvent.getY() - this.av) + this.aeu;
                    this.bhi = motionEvent.getX();
                    this.av = motionEvent.getY();
                    if (System.currentTimeMillis() - this.tru > 200) {
                        float f = this.rmf;
                        int i5 = thx;
                        if (f <= i5 && this.aeu <= i5) {
                            i4 = 2;
                        }
                    } else {
                        i4 = 2;
                    }
                    if (Math.abs(motionEvent.getRawX() - this.xkz) >= thx || Math.abs(motionEvent.getRawY() - this.syc) >= thx) {
                        this.htf = false;
                    }
                    i2 = i4;
                }
                this.tn.put(motionEvent.getActionMasked(), new com.bytedance.sdk.openadsdk.core.sya.sya.ycx(i2, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis()));
            }
            i3 = -1;
        } else {
            this.pmi = System.currentTimeMillis();
            this.xkz = motionEvent.getRawX();
            this.syc = motionEvent.getRawY();
            this.htf = true;
            this.rmf = 0.0f;
            this.aeu = 0.0f;
            this.tru = System.currentTimeMillis();
            com.bytedance.sdk.openadsdk.core.ok.sya.ycx(motionEvent);
            this.bhi = motionEvent.getX();
            this.av = motionEvent.getY();
        }
        i2 = i3;
        this.tn.put(motionEvent.getActionMasked(), new com.bytedance.sdk.openadsdk.core.sya.sya.ycx(i2, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis()));
    }

    private void ycx(CharSequence charSequence, boolean z, int i2, boolean z2) {
        com.bytedance.adsdk.ugeno.zb.sya<T> syaVarLud;
        int i3;
        com.bytedance.adsdk.ugeno.zb.sya<View> syaVar = this.sya;
        if (syaVar == null || (syaVarLud = syaVar.lud("countdown")) == 0) {
            return;
        }
        View viewEa = syaVarLud.ea();
        if (viewEa instanceof TextView) {
            try {
                i3 = Integer.parseInt((String) charSequence);
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDfJs35BY0k6f", "bskomzG5Z8OFWA==", "Tv4plBe5Xc6NT/hImA==", 501);
                htf.sya("UGenRender", "parse duration exception", charSequence);
                i3 = 0;
            }
            if (!z2 && i3 > 0 && !this.dwi) {
                viewEa.setVisibility(0);
                if (!z && this.lt.ycx() && com.bytedance.sdk.component.adexpress.dj.lt.zb(this.lt.dj())) {
                    ((TextView) viewEa).setText(String.format(wwx.ycx(com.bytedance.sdk.component.adexpress.dj.ycx(), "tt_reward_full_skip"), Integer.valueOf(i2)));
                    return;
                }
                if (!"open_ad".equals(this.lt.dj()) && this.lt.ycx()) {
                    this.dwi = true;
                    viewEa.setVisibility(8);
                    return;
                } else {
                    ((TextView) viewEa).setText(((Object) charSequence) + "s");
                    return;
                }
            }
            viewEa.setVisibility(8);
        }
    }

    public JSONObject zb() {
        return this.lt.xz();
    }

    private void zb(CharSequence charSequence, boolean z, int i2, boolean z2) {
        com.bytedance.adsdk.ugeno.zb.sya<T> syaVarLud;
        View viewEa;
        com.bytedance.adsdk.ugeno.zb.sya<View> syaVar = this.sya;
        if (syaVar == null || (syaVarLud = syaVar.lud("skip")) == 0 || (viewEa = syaVarLud.ea()) == null) {
            return;
        }
        int i3 = 0;
        if (!z && !z2) {
            i3 = 8;
        }
        viewEa.setVisibility(i3);
    }
}
