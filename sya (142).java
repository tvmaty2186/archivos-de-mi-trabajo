package com.bytedance.adsdk.ugeno.zb;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import com.applovin.shadow.okio.Utf8;
import com.bytedance.adsdk.ugeno.core.IAnimation;
import com.bytedance.adsdk.ugeno.core.dy;
import com.bytedance.adsdk.ugeno.core.ea;
import com.bytedance.adsdk.ugeno.core.fby;
import com.bytedance.adsdk.ugeno.core.jc;
import com.bytedance.adsdk.ugeno.core.pmi;
import com.bytedance.adsdk.ugeno.core.ry;
import com.bytedance.adsdk.ugeno.core.syc;
import com.bytedance.adsdk.ugeno.core.ul;
import com.bytedance.adsdk.ugeno.core.zb.dj;
import com.bytedance.adsdk.ugeno.core.zb.lt;
import com.bytedance.adsdk.ugeno.lud;
import com.bytedance.adsdk.ugeno.lud.jw;
import com.bytedance.adsdk.ugeno.lud.xkz;
import com.tapjoy.TJAdUnitConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class sya<T extends View> implements View.OnTouchListener, syc.ycx, syc.zb, lud {
    private long ab;
    protected boolean aeu;
    protected jw ag;
    protected float aq;
    protected float av;
    private boolean bah;
    protected float bba;
    protected float bh;
    protected float bhi;
    protected float bjp;
    private boolean ci;

    @Deprecated
    private com.bytedance.adsdk.ugeno.core.zb.zb cu;
    protected boolean dc;
    protected dy dfk;
    protected JSONObject dj;
    protected float dqs;
    protected boolean duz;
    protected boolean dv;
    private com.bytedance.adsdk.ugeno.lud.ycx.ycx dw;
    protected String dwi;
    protected float dy;
    protected String ea;
    private xkz eai;
    protected ul.ycx fby;
    private com.bytedance.adsdk.ugeno.zb.ycx.ycx ff;
    private boolean gi;
    protected com.bytedance.adsdk.ugeno.ycx.ycx giw;
    protected float hf;

    @Deprecated
    private dj.ycx hfd;
    protected String hpv;
    protected float htf;
    private boolean hti;

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private boolean f2if;
    protected boolean ifb;
    protected int iq;
    protected boolean jc;

    /* JADX INFO: renamed from: jp, reason: collision with root package name */
    protected com.bytedance.adsdk.ugeno.fby.ycx.C0048ycx f732jp;
    protected ea jw;
    private float kdr;
    protected boolean kgy;

    @Deprecated
    private lt kh;
    private boolean ko;
    protected Map<Integer, ry> kt;
    private boolean liq;
    protected ycx<ViewGroup> lt;
    protected T lud;
    protected float lv;
    protected boolean mp;
    private com.bytedance.adsdk.ugeno.core.ycx mue;
    private boolean nc;
    protected float nji;
    private jc nq;
    protected float nzi;
    protected ImageView.ScaleType oby;
    protected String ok;
    protected boolean oty;
    private boolean pg;
    private boolean pk;
    private JSONObject pks;
    protected float pmi;
    private com.bytedance.adsdk.ugeno.lud.ry pvm;
    protected syc py;

    @Deprecated
    private com.bytedance.adsdk.ugeno.core.zb.sya pyn;
    protected fby qn;
    private boolean qt;
    protected float rl;
    protected float rmf;
    protected boolean rmy;
    protected boolean row;
    private boolean rt;
    protected float ry;
    private pmi rzo;
    protected com.bytedance.adsdk.ugeno.ycx.lt sg;
    private boolean sjd;

    @Deprecated
    private com.bytedance.adsdk.ugeno.core.zb.lud skm;
    private boolean sp;
    private String spv;
    protected JSONObject sya;
    protected float syc;
    protected boolean sz;
    private boolean te;
    protected float thx;
    protected boolean tn;
    private boolean tpg;
    protected float tru;
    protected float tx;
    protected boolean uf;
    protected float ufy;
    protected float uh;
    protected int ui;
    protected float ujb;
    protected ycx<ViewGroup> ul;
    protected boolean ur;
    protected float uu;
    protected boolean uz;
    private boolean vbt;
    private GradientDrawable vy;
    protected com.bytedance.adsdk.ugeno.core.lt vyl;
    protected float wie;
    protected float wk;
    protected ViewGroup.LayoutParams wr;
    protected boolean wwx;
    protected float xf;
    private boolean xh;
    protected float xkz;
    protected float xym;
    protected boolean xz;
    private boolean ycx;
    protected float yi;
    private boolean yl;
    private String yw;
    private com.bytedance.adsdk.ugeno.zb.zb.sya yyc;
    protected int yzp;
    protected Context zb;
    protected float zk;
    private boolean znc;
    protected float zr;

    public sya(Context context, ycx<ViewGroup> ycxVar) {
        this.ry = -2.0f;
        this.xkz = -2.0f;
        this.hpv = "solid";
        this.iq = 0;
        this.ur = true;
        this.bh = 0.0f;
        this.aq = 0.0f;
        this.bjp = 0.0f;
        this.uu = 1.0f;
        this.xf = 1.0f;
        this.tx = 1.0f;
        this.ufy = 0.0f;
        this.nzi = 0.0f;
        this.wk = 0.0f;
        this.zk = 0.0f;
        this.ujb = 1.0f;
        this.tpg = true;
        this.sjd = true;
        this.pk = false;
        this.hti = false;
        this.gi = false;
        this.rt = false;
        this.kdr = 12.0f;
        this.zb = context;
        this.lt = ycxVar;
        this.kt = new HashMap();
        this.vy = new GradientDrawable();
        this.lud = (T) ycx();
    }

    @Deprecated
    private void dj() {
        dj djVarLud;
        this.lud.setVisibility(this.iq);
        float f = this.zk;
        if (f != 0.0f) {
            this.lud.setRotation(f);
        }
        ul.ycx ycxVar = this.fby;
        if (ycxVar != null && TextUtils.isEmpty(ycxVar.zb())) {
            this.lud.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.adsdk.ugeno.zb.sya.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    sya syaVar = sya.this;
                    if (syaVar.qn != null) {
                        boolean unused = syaVar.sjd;
                    }
                }
            });
        } else if (zb(1) && !this.xh) {
            this.lud.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.adsdk.ugeno.zb.sya.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    sya syaVar = sya.this;
                    if (syaVar.py == null || !syaVar.sjd) {
                        return;
                    }
                    sya syaVar2 = sya.this;
                    syc sycVar = syaVar2.py;
                    ry ryVar = syaVar2.kt.get(1);
                    sya syaVar3 = sya.this;
                    sycVar.ycx(ryVar, syaVar3, syaVar3);
                }
            });
        }
        if (this.py != null && zb(4)) {
            if (zb(1)) {
                rmy();
                this.bah = true;
                this.skm = new com.bytedance.adsdk.ugeno.core.zb.lud(this.zb, this.kt.get(4), this.kt.get(1), this.bah, uf(), this.rt);
            } else {
                rmy();
                this.skm = new com.bytedance.adsdk.ugeno.core.zb.lud(this.zb, this.kt.get(4), this.bah, uf(), this.rt);
            }
        }
        if (this.py != null && zb(1) && this.xh) {
            rmy();
            this.pyn = new com.bytedance.adsdk.ugeno.core.zb.sya(this.zb, this.kt.get(1));
        }
        jw();
        if (this.py != null && zb(3) && (djVarLud = com.bytedance.adsdk.ugeno.lt.ycx().lud()) != null) {
            this.hfd = djVarLud.ycx(this.zb, this);
            new Object() { // from class: com.bytedance.adsdk.ugeno.zb.sya.3
            };
        }
        if (this.py != null && zb(9)) {
            lt ltVar = new lt(this.zb, this.kt.get(9), this);
            this.kh = ltVar;
            ltVar.ycx(this.py);
        }
        if (zb(10)) {
            com.bytedance.adsdk.ugeno.core.zb.zb zbVar = new com.bytedance.adsdk.ugeno.core.zb.zb(this.zb, this.kt.get(10), this);
            this.cu = zbVar;
            zbVar.ycx(this.py);
        }
    }

    private void hpv() {
        this.vy.setCornerRadii(iq());
    }

    private float[] iq() {
        float f = this.mp ? this.xym : this.yi;
        float f2 = this.uf ? this.zr : this.yi;
        float f3 = this.duz ? this.rl : this.yi;
        float f4 = this.uz ? this.bba : this.yi;
        return new float[]{f, f, f2, f2, f4, f4, f3, f3};
    }

    private void jc() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.ea);
        this.lud.setContentDescription(sb);
    }

    private void jw() {
        ry ryVar;
        if (this.py == null || !zb(18) || (ryVar = this.kt.get(18)) == null) {
            return;
        }
        JSONObject jSONObjectSya = ryVar.sya();
        if (jSONObjectSya != null) {
            try {
                jSONObjectSya.put("rotateZ", com.bytedance.adsdk.ugeno.dj.zb.ycx(jSONObjectSya.optString("rotateZ"), this.dj));
            } catch (JSONException unused) {
            }
        }
        this.py.ycx(ryVar, this, this);
    }

    private com.bytedance.adsdk.ugeno.zb.ycx.ycx lv() {
        if (this.ff == null) {
            this.ff = new com.bytedance.adsdk.ugeno.zb.ycx.ycx();
        }
        return this.ff;
    }

    private ImageView.ScaleType ry(String str) {
        str.getClass();
        switch (str) {
            case "center":
                this.oby = ImageView.ScaleType.CENTER;
                break;
            case "fit":
                this.oby = ImageView.ScaleType.FIT_CENTER;
                break;
            case "crop":
                this.oby = ImageView.ScaleType.CENTER_CROP;
                break;
            default:
                this.oby = ImageView.ScaleType.FIT_XY;
                break;
        }
        return this.oby;
    }

    private void sya() {
        if (this.ycx) {
            this.lud.setTranslationX(this.aq);
        }
        if (this.qt) {
            this.lud.setTranslationY(this.bjp);
        }
        if (this.te) {
            this.lud.setScaleX(this.xf);
        }
        if (this.nc) {
            this.lud.setScaleY(this.tx);
        }
        if (this.vbt) {
            this.lud.setRotation(this.ufy);
        }
        if (this.pg) {
            this.lud.setRotationX(this.nzi);
        }
        if (this.ci) {
            this.lud.setRotationY(-this.wk);
        }
        if (this.sp) {
            this.lud.setAlpha(this.ujb);
        }
        float f = this.zk;
        if (f != 0.0f) {
            this.lud.setRotation(f);
        }
        if (this.vbt || this.pg || this.ci) {
            this.lud.setCameraDistance(10000.0f);
        }
    }

    private void ui() {
        com.bytedance.adsdk.ugeno.zb.ycx.ycx ycxVar = this.ff;
        if (ycxVar == null || !ycxVar.ycx()) {
            if (TextUtils.equals("dashed", this.hpv)) {
                GradientDrawable gradientDrawable = this.vy;
                float f = this.lv;
                gradientDrawable.setStroke((int) f, this.ui, 3.0f * f, f);
                return;
            }
            boolean zEquals = TextUtils.equals("dotted", this.hpv);
            GradientDrawable gradientDrawable2 = this.vy;
            if (!zEquals) {
                gradientDrawable2.setStroke((int) this.lv, this.ui);
            } else {
                float f2 = this.lv;
                gradientDrawable2.setStroke((int) f2, this.ui, f2 / 2.0f, f2);
            }
        }
    }

    private void uz() {
        com.bytedance.adsdk.ugeno.zb.ycx.ycx ycxVar = this.ff;
        if (ycxVar == null || !ycxVar.zb()) {
            this.lud.setBackground(this.vy);
        } else {
            this.ff.ycx(this.lud, this.vy, this.lv, iq());
        }
    }

    public boolean aeu() {
        return this.jc;
    }

    public ViewGroup.LayoutParams av() {
        return this.wr;
    }

    public float bba() {
        T t = this.lud;
        if (t instanceof com.bytedance.adsdk.ugeno.ycx.ul) {
            return ((com.bytedance.adsdk.ugeno.ycx.ul) t).getRubIn();
        }
        return 0.0f;
    }

    public void bhi() {
        com.bytedance.adsdk.ugeno.lt.ycx().zb().ycx(this.jw, this.dwi, new com.bytedance.adsdk.ugeno.zb.ycx() { // from class: com.bytedance.adsdk.ugeno.zb.sya.4
            @Override // com.bytedance.adsdk.ugeno.zb.ycx
            public void ycx(final Bitmap bitmap) {
                if (bitmap == null) {
                    return;
                }
                sya syaVar = sya.this;
                if (!syaVar.dc) {
                    com.bytedance.adsdk.ugeno.fby.fby.ycx(new Runnable() { // from class: com.bytedance.adsdk.ugeno.zb.sya.4.2
                        @Override // java.lang.Runnable
                        public void run() {
                            sya.this.ycx(new BitmapDrawable(bitmap));
                        }
                    });
                    return;
                }
                final Bitmap bitmapYcx = com.bytedance.adsdk.ugeno.fby.fby.ycx(syaVar.zb, bitmap, (int) syaVar.nji);
                if (bitmapYcx != null) {
                    com.bytedance.adsdk.ugeno.fby.fby.ycx(new Runnable() { // from class: com.bytedance.adsdk.ugeno.zb.sya.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            sya.this.ycx(new BitmapDrawable(bitmapYcx));
                        }
                    });
                }
            }
        });
    }

    public jw duz() {
        return this.ag;
    }

    public syc dv() {
        return this.py;
    }

    public boolean dwi() {
        return this.ur;
    }

    public float dy() {
        return this.bjp;
    }

    public List<com.bytedance.adsdk.ugeno.lud.dj.sya> ea(String str) {
        jw jwVar;
        if (TextUtils.isEmpty(str) || (jwVar = this.ag) == null) {
            return null;
        }
        return jwVar.zb(str);
    }

    public void fby() {
        jc jcVar = this.nq;
        if (jcVar != null) {
            jcVar.zb();
        }
        com.bytedance.adsdk.ugeno.ycx.ycx ycxVar = this.giw;
        if (ycxVar != null) {
            ycxVar.sya();
        }
        com.bytedance.adsdk.ugeno.ycx.lt ltVar = this.sg;
        if (ltVar != null) {
            ltVar.sya();
        }
        com.bytedance.adsdk.ugeno.zb.ycx.ycx ycxVar2 = this.ff;
        if (ycxVar2 != null) {
            ycxVar2.dj();
        }
        com.bytedance.adsdk.ugeno.zb.zb.sya syaVar = this.yyc;
        if (syaVar != null) {
            syaVar.dj();
        }
    }

    public JSONObject hf() {
        return this.sya;
    }

    public float htf() {
        return this.wk;
    }

    public int ifb() {
        return (int) this.ry;
    }

    public String kgy() {
        return this.ok;
    }

    public void lt(int i2) {
        boolean zAeu = aeu();
        T t = this.lud;
        if (!zAeu) {
            ViewGroup.LayoutParams layoutParams = t.getLayoutParams();
            layoutParams.height = i2;
            this.lud.setLayoutParams(layoutParams);
        } else {
            if (t instanceof zb) {
                ((zb) t).zb(i2);
                return;
            }
            ViewParent viewParent = (ViewGroup) t.getParent();
            if (viewParent instanceof zb) {
                ((zb) viewParent).zb(this.lud, i2);
            }
        }
    }

    public void lud(int i2) {
        boolean zAeu = aeu();
        T t = this.lud;
        if (!zAeu) {
            ViewGroup.LayoutParams layoutParams = t.getLayoutParams();
            layoutParams.width = i2;
            this.lud.setLayoutParams(layoutParams);
        } else {
            if (t instanceof zb) {
                ((zb) t).ycx(i2);
                return;
            }
            ViewParent viewParent = (ViewGroup) t.getParent();
            if (viewParent instanceof zb) {
                ((zb) viewParent).ycx(this.lud, i2);
            }
        }
    }

    public boolean mp() {
        return this.liq;
    }

    public com.bytedance.adsdk.ugeno.lud.ycx.ycx nji() {
        return this.dw;
    }

    public int oby() {
        return this.yzp;
    }

    public com.bytedance.adsdk.ugeno.ycx.ycx ok(String str) {
        com.bytedance.adsdk.ugeno.ycx.ycx ycxVar = this.giw;
        if (ycxVar != null && TextUtils.equals(str, ycxVar.lud())) {
            return this.giw;
        }
        com.bytedance.adsdk.ugeno.ycx.lt ltVar = this.sg;
        if (ltVar != null) {
            return ltVar.ycx(str);
        }
        return null;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.adsdk.ugeno.core.zb.lud ludVar;
        syc sycVar;
        com.bytedance.adsdk.ugeno.core.zb.sya syaVar;
        motionEvent.toString();
        int action = motionEvent.getAction();
        if (action == 0) {
            dc();
        } else if (action == 1 || action == 3) {
            sz();
        }
        dy dyVar = this.dfk;
        if (dyVar != null) {
            dyVar.ycx(this, motionEvent);
        }
        if (zb(17) && motionEvent.getAction() == 0) {
            this.py.ycx(this.kt.get(17), this, this);
        }
        if (zb(1) && this.xh && (sycVar = this.py) != null && (syaVar = this.pyn) != null) {
            return syaVar.ycx(sycVar, this, motionEvent);
        }
        syc sycVar2 = this.py;
        if (sycVar2 != null && (ludVar = this.skm) != null) {
            return ludVar.ycx(sycVar2, this, motionEvent, uf());
        }
        jw jwVar = this.ag;
        if (jwVar != null) {
            return jwVar.ycx(motionEvent);
        }
        return false;
    }

    public long oty() {
        return this.ab;
    }

    public float pmi() {
        return this.tx;
    }

    public float rl() {
        T t = this.lud;
        if (t instanceof com.bytedance.adsdk.ugeno.ycx.ul) {
            return ((com.bytedance.adsdk.ugeno.ycx.ul) t).getShine();
        }
        return 0.0f;
    }

    public ul.ycx rmf() {
        return this.fby;
    }

    public String rmy() {
        return this.ea;
    }

    public float syc() {
        return this.aq;
    }

    public float thx() {
        return this.zk;
    }

    public float tn() {
        return this.yi;
    }

    public void tru() {
        BitmapDrawable bitmapDrawable;
        Bitmap bitmapYcx;
        if (TextUtils.isEmpty(this.dwi)) {
            if (this.row) {
                ycx(this.f732jp);
                return;
            } else {
                this.vy.setColor(this.yzp);
                dj(this.yzp);
                return;
            }
        }
        if (!this.dwi.startsWith("local://")) {
            bhi();
            return;
        }
        String strReplace = this.dwi.replace("local://", "");
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inPreferredConfig = this.dc ? Bitmap.Config.ARGB_4444 : Bitmap.Config.RGB_565;
            options.inPurgeable = true;
            options.inInputShareable = true;
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(this.zb.getResources().openRawResource(com.bytedance.adsdk.ugeno.fby.dj.zb(this.zb, strReplace)), null, options);
            if (!this.dc || (bitmapYcx = com.bytedance.adsdk.ugeno.fby.fby.ycx(this.zb, bitmapDecodeStream, (int) this.nji)) == null) {
                BitmapDrawable bitmapDrawable2 = new BitmapDrawable(this.zb.getResources(), bitmapDecodeStream);
                bitmapDrawable = bitmapDrawable2;
            } else {
                bitmapDrawable = new BitmapDrawable(this.zb.getResources(), bitmapYcx);
            }
            ycx(bitmapDrawable);
        } catch (Throwable unused) {
        }
    }

    public boolean uf() {
        return this.gi;
    }

    public float uh() {
        return this.nzi;
    }

    public void ul() {
        com.bytedance.adsdk.ugeno.core.ycx ycxVar = this.mue;
        if (ycxVar != null) {
            jc jcVar = new jc(this.lud, ycxVar);
            this.nq = jcVar;
            jcVar.ycx();
        }
        com.bytedance.adsdk.ugeno.ycx.ycx ycxVar2 = this.giw;
        if (ycxVar2 != null) {
            ycxVar2.ycx();
        }
        com.bytedance.adsdk.ugeno.ycx.lt ltVar = this.sg;
        if (ltVar != null) {
            ltVar.zb();
        }
        jw jwVar = this.ag;
        if (jwVar != null) {
            jwVar.lt();
        }
        if (this.cu != null && zb(10)) {
            this.cu.ycx();
        }
        if (this.kh != null && zb(9)) {
            this.kh.ycx();
        }
        com.bytedance.adsdk.ugeno.core.zb.lud ludVar = this.skm;
        if (ludVar != null) {
            ludVar.ycx();
        }
        com.bytedance.adsdk.ugeno.zb.ycx.ycx ycxVar3 = this.ff;
        if (ycxVar3 != null) {
            ycxVar3.sya();
        }
        com.bytedance.adsdk.ugeno.zb.zb.sya syaVar = this.yyc;
        if (syaVar != null) {
            syaVar.sya();
        }
        this.ab = System.currentTimeMillis();
    }

    public float wie() {
        return this.xf;
    }

    public float wwx() {
        return this.ujb;
    }

    public void xkz() {
        this.lud.setPadding((int) (this.xz ? this.tru : this.hf), (int) (this.kgy ? this.av : this.hf), (int) (this.rmy ? this.bhi : this.hf), (int) (this.ifb ? this.rmf : this.hf));
    }

    public float xym() {
        T t = this.lud;
        if (t instanceof com.bytedance.adsdk.ugeno.ycx.ul) {
            return ((com.bytedance.adsdk.ugeno.ycx.ul) t).getRipple();
        }
        return 0.0f;
    }

    public ycx xz() {
        return this.lt;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void ycx(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -1964681502:
                if (str.equals(TJAdUnitConstants.String.CLICKABLE)) {
                    b = 0;
                }
                break;
            case -1901681170:
                if (str.equals("onRenderSuccess")) {
                    b = 1;
                }
                break;
            case -1721943862:
                if (str.equals("translateX")) {
                    b = 2;
                }
                break;
            case -1721943861:
                if (str.equals("translateY")) {
                    b = 3;
                }
                break;
            case -1501175880:
                if (str.equals("paddingLeft")) {
                    b = 4;
                }
                break;
            case -1375815020:
                if (str.equals("minWidth")) {
                    b = 5;
                }
                break;
            case -1351184668:
                if (str.equals("onDelay")) {
                    b = 6;
                }
                break;
            case -1337252761:
                if (str.equals("onShake")) {
                    b = 7;
                }
                break;
            case -1337126126:
                if (str.equals("onSlide")) {
                    b = 8;
                }
                break;
            case -1336288090:
                if (str.equals("onTimer")) {
                    b = 9;
                }
                break;
            case -1335874424:
                if (str.equals("onTwist")) {
                    b = 10;
                }
                break;
            case -1332194002:
                if (str.equals("background")) {
                    b = 11;
                }
                break;
            case -1291329255:
                if (str.equals("events")) {
                    b = 12;
                }
                break;
            case -1267206133:
                if (str.equals("opacity")) {
                    b = 13;
                }
                break;
            case -1228066334:
                if (str.equals("borderTopLeftRadius")) {
                    b = 14;
                }
                break;
            case -1221029593:
                if (str.equals(TJAdUnitConstants.String.HEIGHT)) {
                    b = 15;
                }
                break;
            case -1081309778:
                if (str.equals("margin")) {
                    b = 16;
                }
                break;
            case -1044792121:
                if (str.equals("marginTop")) {
                    b = 17;
                }
                break;
            case -1013407967:
                if (str.equals("onDown")) {
                    b = 18;
                }
                break;
            case -933876756:
                if (str.equals("backgroundDrawable")) {
                    b = 19;
                }
                break;
            case -925180581:
                if (str.equals("rotate")) {
                    b = 20;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    b = 21;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    b = 22;
                }
                break;
            case -882862153:
                if (str.equals("particleEffect")) {
                    b = 23;
                }
                break;
            case -806339567:
                if (str.equals("padding")) {
                    b = 24;
                }
                break;
            case -681357156:
                if (str.equals("triggerFunc")) {
                    b = 25;
                }
                break;
            case -389160068:
                if (str.equals("borderGradient")) {
                    b = 26;
                }
                break;
            case -289173127:
                if (str.equals("marginBottom")) {
                    b = 27;
                }
                break;
            case -133587431:
                if (str.equals("minHeight")) {
                    b = 28;
                }
                break;
            case 3355:
                if (str.equals("id")) {
                    b = 29;
                }
                break;
            case 3176990:
                if (str.equals("i18n")) {
                    b = 30;
                }
                break;
            case 3373707:
                if (str.equals("name")) {
                    b = 31;
                }
                break;
            case 87811796:
                if (str.equals("backgroundImageBlur")) {
                    b = 32;
                }
                break;
            case 90130308:
                if (str.equals("paddingTop")) {
                    b = 33;
                }
                break;
            case 94750088:
                if (str.equals("click")) {
                    b = 34;
                }
                break;
            case 105871684:
                if (str.equals("onTap")) {
                    b = 35;
                }
                break;
            case 108285963:
                if (str.equals("ratio")) {
                    b = 36;
                }
                break;
            case 109250890:
                if (str.equals("scale")) {
                    b = 37;
                }
                break;
            case 113126854:
                if (str.equals(TJAdUnitConstants.String.WIDTH)) {
                    b = 38;
                }
                break;
            case 197402866:
                if (str.equals("borderFog")) {
                    b = 39;
                }
                break;
            case 202355100:
                if (str.equals("paddingBottom")) {
                    b = 40;
                }
                break;
            case 314070383:
                if (str.equals("animations")) {
                    b = 41;
                }
                break;
            case 320386138:
                if (str.equals("onLoadMore")) {
                    b = 42;
                }
                break;
            case 333432965:
                if (str.equals("borderTopRightRadius")) {
                    b = 43;
                }
                break;
            case 529642498:
                if (str.equals("overflow")) {
                    b = 44;
                }
                break;
            case 581268560:
                if (str.equals("borderBottomLeftRadius")) {
                    b = 45;
                }
                break;
            case 588239831:
                if (str.equals("borderBottomRightRadius")) {
                    b = 46;
                }
                break;
            case 713848971:
                if (str.equals("paddingRight")) {
                    b = 47;
                }
                break;
            case 722830999:
                if (str.equals("borderColor")) {
                    b = 48;
                }
                break;
            case 737768677:
                if (str.equals("borderStyle")) {
                    b = 49;
                }
                break;
            case 741115130:
                if (str.equals("borderWidth")) {
                    b = 50;
                }
                break;
            case 843948038:
                if (str.equals("onExposure")) {
                    b = 51;
                }
                break;
            case 975087886:
                if (str.equals("marginRight")) {
                    b = 52;
                }
                break;
            case 1052832078:
                if (str.equals("translate")) {
                    b = 53;
                }
                break;
            case 1087723621:
                if (str.equals("onAnimation")) {
                    b = 54;
                }
                break;
            case 1118509956:
                if (str.equals(TJAdUnitConstants.String.SPLIT_VIEW_ANIMATION)) {
                    b = 55;
                }
                break;
            case 1151851515:
                if (str.equals("animatorSet")) {
                    b = 56;
                }
                break;
            case 1158381436:
                if (str.equals("onPullToRefresh")) {
                    b = 57;
                }
                break;
            case 1287124693:
                if (str.equals("backgroundColor")) {
                    b = 58;
                }
                break;
            case 1292595405:
                if (str.equals("backgroundImage")) {
                    b = 59;
                }
                break;
            case 1301532860:
                if (str.equals("backgroundScale")) {
                    b = 60;
                }
                break;
            case 1349188574:
                if (str.equals("borderRadius")) {
                    b = 61;
                }
                break;
            case 1384173149:
                if (str.equals("rotateX")) {
                    b = 62;
                }
                break;
            case 1384173150:
                if (str.equals("rotateY")) {
                    b = Utf8.REPLACEMENT_BYTE;
                }
                break;
            case 1384173151:
                if (str.equals("rotateZ")) {
                    b = 64;
                }
                break;
            case 1490730380:
                if (str.equals("onScroll")) {
                    b = 65;
                }
                break;
            case 1671308008:
                if (str.equals("disable")) {
                    b = 66;
                }
                break;
            case 1685004456:
                if (str.equals("onLongTap")) {
                    b = 67;
                }
                break;
            case 1824519034:
                if (str.equals("borderFlow")) {
                    b = 68;
                }
                break;
            case 1941332754:
                if (str.equals("visibility")) {
                    b = 69;
                }
                break;
            case 1970934485:
                if (str.equals("marginLeft")) {
                    b = 70;
                }
                break;
            case 1997542747:
                if (str.equals("availability")) {
                    b = 71;
                }
                break;
        }
        switch (b) {
            case 0:
                this.sjd = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, true);
                break;
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 18:
            case 35:
            case 42:
            case 51:
            case 54:
            case 57:
            case 65:
            case 67:
                zb(str, str2);
                break;
            case 2:
                this.ycx = true;
                this.aq = com.bytedance.adsdk.ugeno.fby.fby.ycx(this.zb, com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f));
                break;
            case 3:
                this.qt = true;
                this.bjp = com.bytedance.adsdk.ugeno.fby.fby.ycx(this.zb, com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f));
                break;
            case 4:
                this.tru = com.bytedance.adsdk.ugeno.fby.fby.ycx(this.zb, str2);
                this.xz = true;
                break;
            case 5:
                this.htf = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f);
                break;
            case 11:
            case 58:
                if (!com.bytedance.adsdk.ugeno.fby.ycx.sya(str2)) {
                    this.yzp = com.bytedance.adsdk.ugeno.fby.ycx.ycx(str2, 0);
                    this.row = false;
                } else {
                    this.row = true;
                    this.f732jp = com.bytedance.adsdk.ugeno.fby.ycx.zb(str2);
                }
                break;
            case 12:
                this.ag = jw.ycx(this, str2);
                break;
            case 13:
                this.sp = true;
                this.ujb = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 1.0f);
                break;
            case 14:
                this.xym = com.bytedance.adsdk.ugeno.fby.fby.ycx(this.zb, str2);
                this.mp = true;
                break;
            case 15:
                if (TextUtils.equals(str2, "match_parent")) {
                    this.xkz = -1.0f;
                } else if (TextUtils.equals(str2, "wrap_content")) {
                    this.xkz = -2.0f;
                } else {
                    this.xkz = com.bytedance.adsdk.ugeno.fby.fby.ycx(this.zb, str2);
                }
                this.hti = true;
                break;
            case 16:
                this.syc = com.bytedance.adsdk.ugeno.fby.fby.ycx(this.zb, str2);
                break;
            case 17:
                this.pmi = com.bytedance.adsdk.ugeno.fby.fby.ycx(this.zb, str2);
                this.dv = true;
                break;
            case 19:
            case 59:
                this.dwi = str2;
                break;
            case 20:
                this.vbt = true;
                this.ufy = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f);
                break;
            case 21:
                this.te = true;
                this.xf = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f);
                break;
            case 22:
                this.nc = true;
                this.tx = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f);
                break;
            case 23:
                if (this.yyc == null) {
                    this.yyc = new com.bytedance.adsdk.ugeno.zb.zb.sya(this.zb);
                }
                this.yyc.ycx(str2);
                break;
            case 24:
                this.hf = com.bytedance.adsdk.ugeno.fby.fby.ycx(this.zb, str2);
                this.aeu = true;
                break;
            case 25:
                this.spv = str2;
                break;
            case 26:
                lv().ycx(str2);
                break;
            case 27:
                this.uh = com.bytedance.adsdk.ugeno.fby.fby.ycx(this.zb, str2);
                this.oty = true;
                break;
            case 28:
                this.thx = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f);
                break;
            case 29:
                this.ea = str2;
                break;
            case 30:
                this.pks = com.bytedance.adsdk.ugeno.fby.zb.ycx(str2, (JSONObject) null);
                break;
            case 31:
                this.ok = str2;
                break;
            case 32:
                float fYcx = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f);
                this.nji = fYcx;
                if (fYcx > 0.0f) {
                    this.dc = true;
                }
                break;
            case 33:
                this.av = com.bytedance.adsdk.ugeno.fby.fby.ycx(this.zb, str2);
                this.kgy = true;
                break;
            case 34:
                this.yw = str2;
                break;
            case 36:
                this.dqs = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f);
                break;
            case 37:
                this.te = true;
                this.nc = true;
                float[] fArrZb = com.bytedance.adsdk.ugeno.ycx.dj.zb(str2, this.dj);
                this.xf = fArrZb[0];
                this.tx = fArrZb[1];
                break;
            case 38:
                if (TextUtils.equals(str2, "match_parent")) {
                    this.ry = -1.0f;
                } else if (TextUtils.equals(str2, "wrap_content")) {
                    this.ry = -2.0f;
                } else {
                    this.ry = com.bytedance.adsdk.ugeno.fby.fby.ycx(this.zb, str2);
                }
                this.pk = true;
                break;
            case 39:
                lv().ycx(str2, this.zb);
                break;
            case 40:
                this.rmf = com.bytedance.adsdk.ugeno.fby.fby.ycx(this.zb, str2);
                this.ifb = true;
                break;
            case 41:
                List<com.bytedance.adsdk.ugeno.ycx.sya> listYcx = com.bytedance.adsdk.ugeno.ycx.dj.ycx(str2, this.dj);
                if (listYcx != null && !listYcx.isEmpty()) {
                    this.sg = new com.bytedance.adsdk.ugeno.ycx.lt(this.zb, this, listYcx);
                    break;
                }
                break;
            case 43:
                this.zr = com.bytedance.adsdk.ugeno.fby.fby.ycx(this.zb, str2);
                this.uf = true;
                break;
            case 44:
                this.tpg = xkz(str2);
                break;
            case 45:
                this.rl = com.bytedance.adsdk.ugeno.fby.fby.ycx(this.zb, str2);
                this.duz = true;
                break;
            case 46:
                this.bba = com.bytedance.adsdk.ugeno.fby.fby.ycx(this.zb, str2);
                this.uz = true;
                break;
            case 47:
                this.bhi = com.bytedance.adsdk.ugeno.fby.fby.ycx(this.zb, str2);
                this.rmy = true;
                break;
            case 48:
                this.ui = com.bytedance.adsdk.ugeno.fby.ycx.ycx(str2);
                break;
            case 49:
                this.hpv = str2;
                break;
            case 50:
                this.lv = com.bytedance.adsdk.ugeno.fby.fby.ycx(this.zb, str2);
                break;
            case 52:
                this.wie = com.bytedance.adsdk.ugeno.fby.fby.ycx(this.zb, str2);
                this.tn = true;
                break;
            case 53:
                this.ycx = true;
                this.qt = true;
                float[] fArrZb2 = com.bytedance.adsdk.ugeno.ycx.dj.zb(str2, this.dj);
                this.aq = com.bytedance.adsdk.ugeno.fby.fby.ycx(this.zb, fArrZb2[0]);
                this.bjp = com.bytedance.adsdk.ugeno.fby.fby.ycx(this.zb, fArrZb2[1]);
                break;
            case 55:
                try {
                    this.giw = new com.bytedance.adsdk.ugeno.ycx.ycx(this.zb, this, com.bytedance.adsdk.ugeno.ycx.dj.ycx(new JSONObject(str2), this.dj));
                } catch (JSONException unused) {
                    return;
                }
                break;
            case 56:
                this.mue = com.bytedance.adsdk.ugeno.core.ycx.ycx(str2, this);
                break;
            case 60:
                this.sz = true;
                this.oby = ry(str2);
                break;
            case 61:
                this.yi = com.bytedance.adsdk.ugeno.fby.fby.ycx(this.zb, str2);
                break;
            case 62:
                this.pg = true;
                this.nzi = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f);
                break;
            case 63:
                this.ci = true;
                this.wk = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f);
                break;
            case 64:
                this.zk = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f);
                break;
            case 66:
                this.liq = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, false);
                break;
            case 68:
                lv().zb(str2);
                break;
            case 69:
                if (TextUtils.equals(TJAdUnitConstants.String.VISIBLE, str2)) {
                    this.iq = 0;
                } else if (TextUtils.equals("invisible", str2)) {
                    this.iq = 4;
                } else if (TextUtils.equals("gone", str2) || TextUtils.equals(TJAdUnitConstants.String.HIDDEN, str2)) {
                    this.iq = 8;
                }
                this.lud.setVisibility(this.iq);
                jw jwVar = this.ag;
                if (jwVar != null) {
                    jwVar.ycx(this.iq);
                }
                break;
            case 70:
                this.dy = com.bytedance.adsdk.ugeno.fby.fby.ycx(this.zb, str2);
                this.wwx = true;
                break;
            case 71:
                this.ur = !TextUtils.equals(str2, "unavailable");
                break;
        }
    }

    public boolean yi() {
        return this.dqs > 0.0f;
    }

    public int yzp() {
        return (int) this.xkz;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void zb() {
        tru();
        xkz();
        sya(this.iq);
        sya();
        dj();
        jw jwVar = this.ag;
        if (jwVar != null) {
            jwVar.ycx();
            this.ag.zb();
            this.ag.sya();
        }
        this.lud.setOnTouchListener(this);
        jc();
        ViewGroup viewGroup = (ViewGroup) this.lud.getParent();
        if (viewGroup != null) {
            viewGroup.setClipChildren(!this.tpg);
        }
        com.bytedance.adsdk.ugeno.ycx.ycx ycxVar = this.giw;
        if (ycxVar != null) {
            ycxVar.dj();
        }
        com.bytedance.adsdk.ugeno.ycx.lt ltVar = this.sg;
        if (ltVar != null) {
            ltVar.ycx();
        }
        jw jwVar2 = this.ag;
        if (jwVar2 != null) {
            jwVar2.dj();
            this.ag.lud();
        }
        if (this.py != null && zb(22)) {
            this.py.ycx(this.kt.get(22), this, this);
        }
        com.bytedance.adsdk.ugeno.zb.zb.sya syaVar = this.yyc;
        if (syaVar == null || !syaVar.ycx()) {
            return;
        }
        this.yyc.ycx(this.lud);
    }

    public float zr() {
        T t = this.lud;
        if (t instanceof com.bytedance.adsdk.ugeno.ycx.ul) {
            return ((com.bytedance.adsdk.ugeno.ycx.ul) t).getStretch();
        }
        return 0.0f;
    }

    public void jc(String str) {
        this.ok = str;
    }

    public T ea() {
        return this.lud;
    }

    public void dc() {
    }

    public void sz() {
    }

    public JSONObject ok() {
        return this.dj;
    }

    public sya<T> fby(String str) {
        return dj(str);
    }

    private boolean xkz(String str) {
        return TextUtils.isEmpty(str) || !TextUtils.equals(str, TJAdUnitConstants.String.HIDDEN);
    }

    @Override // com.bytedance.adsdk.ugeno.lud
    public void lt() {
        if (this.rzo == null || this.yl) {
            return;
        }
        this.yl = true;
    }

    @Override // com.bytedance.adsdk.ugeno.lud
    public void lud() {
        if (this.rzo == null || this.f2if) {
            return;
        }
        this.f2if = true;
    }

    public sya<T> lt(String str) {
        return zb(str);
    }

    public sya<T> lud(String str) {
        return ycx(str);
    }

    public void jw(String str) {
        this.ea = str;
    }

    public void ry() {
        boolean zOptBoolean = this.dj.optBoolean("gesture_through_enable", false);
        ul.ycx ycxVar = this.fby;
        this.gi = zOptBoolean && (ycxVar == null || ycxVar.sya());
        this.rt = this.dj.optBoolean("is_adapt_two_finger", false);
    }

    public sya(Context context) {
        this(context, null);
    }

    public sya<T> ul(String str) {
        return sya(str);
    }

    public void sya(int i2) {
        ViewParent viewParent = (ViewGroup) this.lud.getParent();
        if (viewParent instanceof zb) {
            ((zb) viewParent).sya(this.lud, i2);
        } else {
            this.lud.setVisibility(i2);
        }
        jw jwVar = this.ag;
        if (jwVar != null) {
            jwVar.ycx(i2);
        }
    }

    public void sya(JSONObject jSONObject) {
        this.sya = jSONObject;
    }

    public sya<T> sya(String str) {
        if (!TextUtils.isEmpty(this.ok) && TextUtils.equals(this.ok, str) && this.iq == 0) {
            return this;
        }
        return null;
    }

    public void zb(JSONObject jSONObject) {
        this.dj = jSONObject;
        ry();
    }

    public boolean zb(int i2) {
        Map<Integer, ry> map = this.kt;
        return map != null && map.containsKey(Integer.valueOf(i2));
    }

    public sya<T> zb(String str) {
        if (TextUtils.isEmpty(this.ok) || !TextUtils.equals(this.ok, str)) {
            return null;
        }
        return this;
    }

    public void zb(boolean z) {
        this.jc = z;
    }

    public void zb(String str, String str2) {
        if (TextUtils.isEmpty(str2) || this.kt == null) {
            return;
        }
        try {
            int iYcx = com.bytedance.adsdk.ugeno.core.xkz.ycx(str).ycx();
            ry ryVar = new ry();
            ryVar.ycx(iYcx);
            ryVar.ycx(this);
            JSONObject jSONObject = new JSONObject(str2);
            if (iYcx == 3) {
                try {
                    this.kdr = Float.parseFloat(com.bytedance.adsdk.ugeno.dj.zb.ycx(jSONObject.optString("shakeAmplitude"), this.dj));
                } catch (NumberFormatException unused) {
                    this.kdr = 12.0f;
                }
            }
            if (!(this.py instanceof com.bytedance.adsdk.ugeno.core.ycx.zb)) {
                ycx(iYcx, jSONObject, ryVar);
                return;
            }
            throw null;
        } catch (JSONException unused2) {
        }
    }

    @Override // com.bytedance.adsdk.ugeno.lud
    public void zb(Canvas canvas) {
        if (this instanceof ycx) {
            com.bytedance.adsdk.ugeno.ycx.ycx ycxVar = this.giw;
            if (ycxVar != null) {
                ycxVar.zb(canvas);
            }
            com.bytedance.adsdk.ugeno.ycx.lt ltVar = this.sg;
            if (ltVar != null) {
                ltVar.zb(canvas);
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.lud
    public void zb(int i2, int i3, int i4, int i5) {
        jc jcVar = this.nq;
        if (jcVar != null) {
            jcVar.ycx(i2, i3);
        }
        com.bytedance.adsdk.ugeno.ycx.ycx ycxVar = this.giw;
        if (ycxVar != null) {
            ycxVar.ycx(i2, i3);
        }
        com.bytedance.adsdk.ugeno.ycx.lt ltVar = this.sg;
        if (ltVar != null) {
            ltVar.ycx(i2, i3);
        }
    }

    public sya zb(sya syaVar) {
        return (syaVar.xz() == null && (syaVar instanceof ycx)) ? syaVar : zb(syaVar.xz());
    }

    public void dj(int i2) {
        this.vy.setShape(0);
        this.vy.setColor(i2);
        hpv();
        ui();
        uz();
    }

    public sya<T> dj(String str) {
        if (ok(str) != null) {
            return this;
        }
        return null;
    }

    public void ycx(String str, Map<String, Object> map) {
    }

    public void ycx(JSONObject jSONObject) {
        this.dj = jSONObject;
        ry();
        JSONObject jSONObject2 = this.sya;
        if (jSONObject2 == null) {
            return;
        }
        Iterator<String> itKeys = jSONObject2.keys();
        ycx.C0057ycx c0057ycxJc = this.lt != null ? this.lt.jc() : null;
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strYcx = com.bytedance.adsdk.ugeno.dj.zb.ycx(this.sya.optString(next), jSONObject);
            ycx(next, strYcx);
            if (c0057ycxJc != null) {
                c0057ycxJc.ycx(this.zb, next, strYcx);
            }
        }
        if (c0057ycxJc != null) {
            ycx(c0057ycxJc.ycx());
        }
        if (this.pks == null || this.dj == null) {
            return;
        }
        try {
            if (aeu()) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("i18n", this.pks);
                this.dj.put("xNode", jSONObject3);
                return;
            }
            this.dj.put("i18n", this.pks);
        } catch (JSONException unused) {
        }
    }

    public void ycx(pmi pmiVar) {
        this.rzo = pmiVar;
    }

    @Override // com.bytedance.adsdk.ugeno.lud
    public void ycx(boolean z) {
        jw jwVar = this.ag;
        if (jwVar != null) {
            jwVar.ycx(z);
        }
    }

    public void ycx(dy dyVar) {
        this.dfk = dyVar;
    }

    public void ycx(syc sycVar) {
        this.py = sycVar;
    }

    public void ycx(com.bytedance.adsdk.ugeno.fby.ycx.C0048ycx c0048ycx) {
        if (c0048ycx == null) {
            return;
        }
        this.vy.setShape(0);
        this.vy.setOrientation(c0048ycx.ycx);
        int i2 = Build.VERSION.SDK_INT;
        GradientDrawable gradientDrawable = this.vy;
        if (i2 >= 29) {
            gradientDrawable.setColors(c0048ycx.zb, c0048ycx.sya);
        } else {
            gradientDrawable.setColors(c0048ycx.zb);
        }
        hpv();
        ui();
        uz();
    }

    public void ycx(Drawable drawable) {
        this.lud.setBackground(drawable);
    }

    public void ycx(ViewGroup.LayoutParams layoutParams) {
        T t = this.lud;
        if (t != null) {
            t.setLayoutParams(layoutParams);
        }
        this.wr = layoutParams;
    }

    public void ycx(boolean z, boolean z2) {
        if (this.lud != null) {
            ycx(this.wr);
            if (z) {
                lud((int) this.ry);
            }
            if (z2) {
                lt((int) this.xkz);
            }
        }
    }

    public void ycx(ul.ycx ycxVar) {
        this.fby = ycxVar;
    }

    public sya<T> ycx(String str) {
        if (TextUtils.isEmpty(this.ea) || !TextUtils.equals(this.ea, str)) {
            return null;
        }
        return this;
    }

    public void ycx(ycx ycxVar) {
        this.lt = ycxVar;
    }

    public void ycx(ea eaVar) {
        this.jw = eaVar;
    }

    public void ycx(fby fbyVar) {
        this.qn = fbyVar;
    }

    public T ycx() {
        return null;
    }

    @Deprecated
    public void ycx(int i2, JSONObject jSONObject, ry ryVar) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("success");
        if (jSONObjectOptJSONObject != null) {
            ry ryVar2 = new ry();
            ryVar2.ycx(jSONObjectOptJSONObject);
            ryVar2.ycx(this);
            ryVar.ycx(ryVar2);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("fail");
        if (jSONObjectOptJSONObject2 != null) {
            ry ryVar3 = new ry();
            ryVar3.ycx(jSONObjectOptJSONObject2);
            ryVar3.ycx(this);
            ryVar.zb(ryVar3);
        }
        ryVar.ycx(jSONObject);
        this.kt.put(Integer.valueOf(i2), ryVar);
    }

    @Override // com.bytedance.adsdk.ugeno.lud
    public int[] ycx(int i2, int i3) {
        if (this.dqs > 0.0f) {
            if (this.pk) {
                int size = View.MeasureSpec.getSize(i2);
                float f = this.dqs;
                if (f != 0.0f) {
                    i3 = View.MeasureSpec.makeMeasureSpec((int) (size / f), 1073741824);
                }
            } else if (this.hti) {
                int size2 = View.MeasureSpec.getSize(i3);
                float f2 = this.dqs;
                if (f2 != 0.0f) {
                    i2 = View.MeasureSpec.makeMeasureSpec((int) (size2 * f2), 1073741824);
                }
            }
        }
        if (this.rzo != null && !this.ko) {
            this.ko = true;
        }
        return new int[]{i2, i3};
    }

    @Override // com.bytedance.adsdk.ugeno.lud
    public void ycx(int i2, int i3, int i4, int i5) {
        if (this.rzo == null || this.znc) {
            return;
        }
        this.znc = true;
    }

    @Override // com.bytedance.adsdk.ugeno.lud
    public void ycx(Canvas canvas, IAnimation iAnimation) {
        jc jcVar = this.nq;
        if (jcVar != null) {
            jcVar.ycx(canvas, iAnimation);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.lud
    public void ycx(Canvas canvas) {
        if (this instanceof ycx) {
            return;
        }
        com.bytedance.adsdk.ugeno.ycx.ycx ycxVar = this.giw;
        if (ycxVar != null) {
            ycxVar.ycx(canvas);
        }
        com.bytedance.adsdk.ugeno.ycx.lt ltVar = this.sg;
        if (ltVar != null) {
            ltVar.ycx(canvas);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.syc.zb
    public void ycx(ry ryVar) {
        ycx<ViewGroup> ycxVar;
        sya<T> syaVarLud;
        if (ryVar == null || ryVar.sya() == null || !TextUtils.equals(ryVar.sya().optString("type"), "onDismiss")) {
            return;
        }
        String strOptString = ryVar.sya().optString("nodeId");
        sya(8);
        this.ul = (ycx) zb(this);
        if (TextUtils.isEmpty(strOptString) || (ycxVar = this.ul) == null || (syaVarLud = ycxVar.lud(strOptString)) == null) {
            return;
        }
        syaVarLud.sya(8);
    }

    public void ycx(com.bytedance.adsdk.ugeno.lud.ycx.ycx ycxVar) {
        this.dw = ycxVar;
    }

    public void ycx(String str, Object... objArr) {
        List<com.bytedance.adsdk.ugeno.lud.dj.sya> listEa = ea(str);
        if (listEa == null || listEa.isEmpty()) {
            return;
        }
        for (com.bytedance.adsdk.ugeno.lud.dj.sya syaVar : listEa) {
            syaVar.ycx(this.ag);
            syaVar.ycx(objArr);
        }
    }

    public void ycx(com.bytedance.adsdk.ugeno.core.lud ludVar) {
        jw jwVar = this.ag;
        if (jwVar != null) {
            jwVar.ycx(ludVar);
        }
    }

    public void ycx(com.bytedance.adsdk.ugeno.core.lt ltVar) {
        this.vyl = ltVar;
    }

    public void ycx(xkz xkzVar) {
        jw jwVar = this.ag;
        if (jwVar != null) {
            jwVar.ycx(xkzVar);
        }
        this.eai = xkzVar;
    }

    public void ycx(com.bytedance.adsdk.ugeno.lud.ry ryVar) {
        jw jwVar = this.ag;
        if (jwVar != null) {
            jwVar.ycx(ryVar);
        }
        this.pvm = ryVar;
    }
}
