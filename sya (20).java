package com.bytedance.sdk.openadsdk.component;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.activity.single.IABLandingPageActivity;
import com.bytedance.sdk.openadsdk.activity.single.TTAppOpenAdTransActivity;
import com.bytedance.sdk.openadsdk.activity.single.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.lt.fby;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.pmi;
import com.bytedance.sdk.openadsdk.core.widget.wie;
import com.bytedance.sdk.openadsdk.utils.dc;
import defpackage.dv9;
import defpackage.l2c;
import java.io.File;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class sya {
    private View bhi;
    protected final FrameLayout dj;
    private com.bytedance.sdk.openadsdk.component.fby.sya dv;
    private fby dy;
    protected fby ea;
    protected FrameLayout fby;
    private com.bytedance.sdk.openadsdk.core.lt.dj hf;
    private fby htf;
    protected com.bytedance.sdk.openadsdk.core.lt.dj jc;
    protected View jw;
    protected final int lt;
    protected final com.bytedance.sdk.openadsdk.component.ycx lud;
    protected final com.bytedance.sdk.openadsdk.component.fby.ycx ok;
    private fby oty;
    private pmi pmi;
    private RelativeLayout ry;
    protected final boolean sya;
    private PAGLogoView syc;
    private float thx;

    @NonNull
    private final com.bytedance.sdk.openadsdk.component.jw.fby tn = new com.bytedance.sdk.openadsdk.component.jw.fby();
    private wie tru;
    private fby uh;
    protected int ul;
    private ImageView wie;
    private float wwx;
    private ImageView xkz;
    protected final Activity ycx;
    protected final tn zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx implements lt.sya {
        WeakReference<Activity> ycx;
        private final WeakReference<sya> zb;

        public ycx(Activity activity, sya syaVar) {
            this.ycx = new WeakReference<>(activity);
            this.zb = new WeakReference<>(syaVar);
        }

        @Override // com.bytedance.sdk.openadsdk.component.lt.sya
        public void ycx(Object obj) {
            sya syaVar;
            if (this.ycx.get() == null || this.ycx.get().isFinishing() || (syaVar = this.zb.get()) == null) {
                return;
            }
            syaVar.ycx(obj);
        }
    }

    public sya(Activity activity, tn tnVar, FrameLayout frameLayout, com.bytedance.sdk.openadsdk.component.ycx ycxVar, int i2, boolean z, com.bytedance.sdk.openadsdk.component.fby.ycx ycxVar2) {
        this.ycx = activity;
        this.zb = tnVar;
        this.dj = frameLayout;
        this.ul = i2;
        this.sya = z;
        this.lud = ycxVar;
        this.lt = tnVar.ksy();
        this.ok = ycxVar2;
    }

    private void jc() {
        com.bytedance.sdk.openadsdk.core.model.pmi pmiVar = this.zb.cu().get(0);
        String strYcx = TextUtils.isEmpty(pmiVar.ul()) ? com.bytedance.sdk.component.utils.lud.ycx(pmiVar.ycx()) : pmiVar.ul();
        if (TextUtils.isEmpty(strYcx) || strYcx.contains("../") || strYcx.contains("/") || strYcx.contains("..")) {
            return;
        }
        File fileYcx = com.bytedance.sdk.openadsdk.component.ul.ycx.ycx(strYcx);
        com.bytedance.sdk.openadsdk.utils.pmi.ycx(new com.bytedance.sdk.openadsdk.htf.ycx(pmiVar.ycx(), pmiVar.ul()), pmiVar.zb(), pmiVar.sya(), new zb(this), fileYcx != null ? fileYcx.getParent() : null, 25);
    }

    private void jw() {
        if (this.uh != null) {
            if (this.zb.znc() == null || TextUtils.isEmpty(this.zb.znc().zb())) {
                boolean zIsEmpty = TextUtils.isEmpty(this.zb.sp());
                fby fbyVar = this.uh;
                if (zIsEmpty) {
                    fbyVar.setVisibility(8);
                } else {
                    fbyVar.setText(this.zb.sp());
                }
            } else {
                this.uh.setText(this.zb.znc().zb());
            }
        }
        if (this.htf != null) {
            boolean zIsEmpty2 = TextUtils.isEmpty(this.zb.spv());
            fby fbyVar2 = this.htf;
            if (zIsEmpty2) {
                fbyVar2.setVisibility(8);
            } else {
                fbyVar2.setText(this.zb.spv());
            }
        }
        if (this.pmi != null && this.zb.yyc() != null && !TextUtils.isEmpty(this.zb.yyc().ycx())) {
            com.bytedance.sdk.openadsdk.htf.zb.zb().ycx(this.zb.yyc().ycx(), this.zb.yyc().zb(), this.zb.yyc().sya(), this.pmi, this.zb);
        }
        this.lud.dj();
    }

    /* JADX WARN: Code duplicated, block: B:23:0x008d  */
    private void ycx() {
        boolean z;
        this.tn.ycx();
        this.dy.setText(this.zb.bah());
        if (this.zb.aeu()) {
            jw();
            return;
        }
        if (this.sya) {
            zb(0);
            ycx(8);
            boolean zYcx = ycx(this.fby);
            com.bytedance.sdk.openadsdk.component.ycx ycxVar = this.lud;
            if (zYcx) {
                ycxVar.dj();
            } else {
                ycxVar.lud();
            }
            lt.ycx(this.zb, new ycx(this.ycx, this), 25);
        } else {
            zb(8);
            ycx(0);
            jc();
            this.lud.dj();
        }
        boolean z2 = true;
        if (this.oty == null) {
            z = false;
        } else {
            if (!TextUtils.isEmpty(this.zb.sp())) {
                this.oty.setText(this.zb.sp());
            } else if (this.zb.znc() != null) {
                this.oty.setText(this.zb.znc().zb());
            } else {
                z = false;
            }
            z = true;
        }
        if (this.hf != null) {
            com.bytedance.sdk.openadsdk.htf.zb.zb().ycx(this.zb.yyc(), this.hf, this.zb);
        }
        wie wieVar = this.tru;
        if (wieVar != null) {
            dc.ycx((TextView) null, wieVar, this.zb);
            if (this.zb.znc() == null || this.zb.znc().dj() < 0.0d) {
                this.tru.setVisibility(8);
                z2 = z;
            }
        } else {
            z2 = z;
        }
        View view = this.bhi;
        if (view != null) {
            view.setVisibility(z2 ? 0 : 8);
        }
    }

    public void dj() {
        com.bytedance.sdk.openadsdk.component.fby.sya syaVar = this.dv;
        if (syaVar != null) {
            syaVar.ok();
        }
    }

    public com.bytedance.sdk.openadsdk.component.fby.sya fby() {
        return this.dv;
    }

    public int lud() {
        return -1;
    }

    public void sya() {
        Window window;
        if (this.zb.mu()) {
            this.lud.dj();
        } else {
            ycx();
        }
        Activity activity = this.ycx;
        if (!(activity instanceof TTAppOpenAdTransActivity) || (window = activity.getWindow()) == null) {
            return;
        }
        window.setBackgroundDrawable(new ColorDrawable(Color.parseColor("#1E1E1E")));
    }

    public void ul() {
        View view = this.jw;
        if (view == null || this.jc == null) {
            return;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.sya.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                com.bytedance.sdk.openadsdk.component.ycx ycxVar = sya.this.lud;
                if (ycxVar != null) {
                    ycxVar.zb(view2);
                }
            }
        });
        this.jc.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.sya.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                com.bytedance.sdk.openadsdk.component.ycx ycxVar = sya.this.lud;
                if (ycxVar != null) {
                    ycxVar.ycx(view2);
                }
            }
        });
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void zb() {
        this.syc.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.sya.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    if (com.bytedance.sdk.openadsdk.utils.zb.lud() && com.bytedance.sdk.openadsdk.core.pmi.dj().av()) {
                        sya syaVar = sya.this;
                        IABLandingPageActivity.ycx(syaVar.ycx, syaVar.zb, "open_ad");
                    } else {
                        sya syaVar2 = sya.this;
                        TTWebsiteActivity.ycx(syaVar2.ycx, syaVar2.zb, "open_ad");
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibFw==", "ev49uhO5Z+aEZNZJhQelBVrgLJIGri2V", "VOAOmQq/Yg==", 183);
                    htf.sya("AppOpenAdNativeManager", th.getMessage());
                }
            }
        });
        ul();
        if (this.zb.mu()) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.ycx.ycx ycxVarYcx = com.bytedance.sdk.openadsdk.component.ycx.zb.ycx(this.zb, this.ycx, this.ok);
        ycxVarYcx.ycx(new com.bytedance.sdk.openadsdk.core.sya.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.component.sya.3
            @Override // com.bytedance.sdk.openadsdk.core.sya.zb.ycx
            public void ycx(View view, int i2) {
                sya.this.lud.lt();
            }
        });
        ycxVarYcx.ycx(this.dv);
        if (this.zb.uz() == 1) {
            this.ry.setOnClickListener(ycxVarYcx);
            this.ry.setOnTouchListener(ycxVarYcx);
        }
        this.dy.setOnClickListener(ycxVarYcx);
        this.dy.setOnTouchListener(ycxVarYcx);
    }

    public void lt() {
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class zb implements com.bytedance.sdk.openadsdk.utils.pmi.ycx {
        private final WeakReference<sya> ycx;

        public zb(sya syaVar) {
            this.ycx = new WeakReference<>(syaVar);
        }

        @Override // com.bytedance.sdk.openadsdk.utils.pmi.ycx
        public void ycx(com.bytedance.sdk.openadsdk.htf.ycx.zb zbVar) {
            sya syaVar;
            if (!zbVar.lud() || (syaVar = this.ycx.get()) == null) {
                return;
            }
            syaVar.ycx(zbVar);
            if (zbVar.zb() != null) {
                syaVar.ycx(zbVar.ycx());
            }
        }

        @Override // com.bytedance.sdk.openadsdk.utils.pmi.ycx
        public void ycx() {
        }
    }

    private void zb(int i2) {
        dc.ycx((View) this.fby, i2);
    }

    public void ycx(ViewGroup viewGroup) {
        com.bytedance.sdk.openadsdk.component.jw.sya djVar = new com.bytedance.sdk.openadsdk.component.jw.dj(this.ycx, this.zb);
        int iLv = this.zb.lv();
        if (iLv == 5) {
            djVar = new com.bytedance.sdk.openadsdk.component.jw.lt(this.ycx, this.zb);
        } else if (iLv == 4) {
            djVar = new com.bytedance.sdk.openadsdk.component.jw.lud(this.ycx, this.zb);
        }
        com.bytedance.sdk.openadsdk.component.jw.sya syaVar = djVar;
        this.ry = syaVar;
        viewGroup.addView(syaVar);
        this.wie = syaVar.getBackImage();
        this.fby = syaVar.getVideoContainer();
        this.xkz = syaVar.getImageView();
        this.dy = syaVar.getClickButton();
        this.syc = syaVar.getAdLogo();
        this.oty = syaVar.getAdTitleTextView();
        this.hf = syaVar.getAdIconView();
        this.tru = syaVar.getScoreBar();
        this.bhi = syaVar.getOverlayLayout();
        if (this.zb.aeu()) {
            this.pmi = syaVar.getIconOnlyView();
            this.uh = syaVar.getTitle();
            this.htf = syaVar.getContent();
        }
        if (syaVar.getDspAdChoice() != null) {
            syaVar.getDspAdChoice().ycx(14, this.zb);
        }
        if (!this.zb.mu()) {
            this.tn.ycx(syaVar, this.zb, this.wwx, this.thx, this.sya);
        }
        this.jw = syaVar.getTopDisLike();
        this.jc = syaVar.getTopSkip();
        this.ea = syaVar.getTopCountDown();
        if (syaVar instanceof com.bytedance.sdk.openadsdk.component.jw.lud) {
            ((com.bytedance.sdk.openadsdk.component.jw.lud) syaVar).setRenderListener(new com.bytedance.sdk.openadsdk.component.jw.lud.ycx() { // from class: com.bytedance.sdk.openadsdk.component.sya.1
                @Override // com.bytedance.sdk.openadsdk.component.jw.lud.ycx
                public void ycx(View view, int i2) {
                    sya.this.lud.lt();
                }
            });
        }
    }

    public JSONObject ycx(JSONObject jSONObject) {
        return null;
    }

    public boolean ycx(FrameLayout frameLayout) {
        com.bytedance.sdk.openadsdk.component.fby.sya syaVar = new com.bytedance.sdk.openadsdk.component.fby.sya(this.ycx);
        this.dv = syaVar;
        return syaVar.ycx(frameLayout, this.lud, this.zb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(Object obj) {
        try {
            if (obj instanceof Bitmap) {
                this.wie.setImageDrawable(new BitmapDrawable(com.bytedance.sdk.openadsdk.core.pmi.ycx().getResources(), (Bitmap) obj));
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibFw==", "ev49uhO5Z+aEZNZJhQelBVrgLJIGrg==", "WecjkSG9asynWNhIghWJJVrpKA==", 371);
            htf.sya("AppOpenAdNativeManager", "open_ad", "bindBackGroundImage error");
        }
    }

    public void ycx(com.bytedance.sdk.openadsdk.htf.ycx.zb zbVar) {
        if (this.xkz == null) {
            return;
        }
        if (zbVar.zb() != null) {
            this.xkz.setImageBitmap(zbVar.zb());
            return;
        }
        Drawable drawableDj = zbVar.dj();
        if (drawableDj != null) {
            this.xkz.setScaleType(ImageView.ScaleType.FIT_CENTER);
            if (Build.VERSION.SDK_INT >= 28 && l2c.r(drawableDj)) {
                l2c.d(drawableDj).start();
            }
            this.xkz.setImageDrawable(drawableDj);
            return;
        }
        if (this.zb.cu() == null || this.zb.cu().get(0) == null) {
            return;
        }
        Drawable drawableYcx = com.bytedance.sdk.openadsdk.utils.pmi.ycx(zbVar.sya(), this.zb.cu().get(0).zb());
        this.xkz.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.xkz.setImageDrawable(drawableYcx);
    }

    public void ycx(int i2) {
        dc.ycx((View) this.xkz, i2);
    }

    public void ycx(float f, float f2) {
        this.wwx = f;
        this.thx = f2;
    }

    public void ycx(int i2, boolean z) {
        fby fbyVar;
        if (this.jc == null || (fbyVar = this.ea) == null) {
            return;
        }
        if (z) {
            if (fbyVar.getVisibility() != 8) {
                this.ea.setVisibility(8);
            }
            if (this.jc.getVisibility() != 0) {
                this.jc.setVisibility(0);
                return;
            }
            return;
        }
        this.ea.setText(dv9.f(i2, "s"));
        if (this.ea.getVisibility() != 0) {
            this.ea.setVisibility(0);
        }
    }
}
