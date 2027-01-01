package com.bytedance.sdk.component.adexpress.dynamic.sya;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.lt.oty;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class jw extends FrameLayout implements fby {
    private View dj;
    private com.bytedance.sdk.component.adexpress.dynamic.dj.jc ea;
    private View.OnTouchListener fby;
    private boolean jc;
    private int jw;
    private String lt;
    private ul lud;
    private com.bytedance.sdk.component.adexpress.zb.ry ok;
    private com.bytedance.sdk.component.adexpress.dynamic.dj.ul sya;
    private com.bytedance.sdk.component.adexpress.lt.wie ul;
    private Context ycx;
    private com.bytedance.sdk.component.adexpress.dynamic.dynamicview.lud zb;

    public jw(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.lud ludVar, com.bytedance.sdk.component.adexpress.dynamic.dj.ul ulVar, com.bytedance.sdk.component.adexpress.dynamic.dj.jc jcVar, com.bytedance.sdk.component.adexpress.zb.ry ryVar) {
        super(context);
        this.ycx = context;
        this.zb = ludVar;
        this.sya = ulVar;
        this.ea = jcVar;
        this.ok = ryVar;
        ul();
    }

    private boolean fby() {
        return (this.sya.lv() || TextUtils.equals("9", this.lt) || TextUtils.equals("16", this.lt) || TextUtils.equals("17", this.lt) || TextUtils.equals("18", this.lt) || TextUtils.equals("20", this.lt) || TextUtils.equals("29", this.lt) || TextUtils.equals("10", this.lt)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jw() {
        if (this.fby != null) {
            setOnClickListener((View.OnClickListener) this.zb.getDynamicClickListener());
            performClick();
            if (this.sya.tx()) {
                return;
            }
            setVisibility(8);
        }
    }

    private void ul() {
        setBackgroundColor(0);
        setClipChildren(false);
        setClipToPadding(false);
        this.lt = this.sya.dc();
        this.jw = this.sya.xym();
        this.jc = this.sya.lv();
        ul ulVarYcx = jc.ycx(this.ycx, this.zb, this.sya, this.ea, this.ok);
        this.lud = ulVarYcx;
        if (ulVarYcx != null) {
            this.dj = ulVarYcx.sya();
            if (this.sya.sz()) {
                setBackgroundColor(Color.parseColor("#50000000"));
            }
            if (TextUtils.equals(this.lt, "6")) {
                if (!this.sya.ui() || TextUtils.isEmpty(this.sya.hpv())) {
                    this.ul = new com.bytedance.sdk.component.adexpress.lt.wie(this.ycx, Color.parseColor("#99000000"));
                } else {
                    this.ul = new com.bytedance.sdk.component.adexpress.lt.wie(this.ycx, com.bytedance.sdk.component.adexpress.dynamic.dj.ul.ycx(this.sya.hpv()));
                }
                FrameLayout frameLayout = new FrameLayout(this.ycx);
                frameLayout.addView(this.ul, new FrameLayout.LayoutParams(-1, -1));
                frameLayout.setClipChildren(true);
                addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.sya.jw.1
                    @Override // java.lang.Runnable
                    public void run() {
                        jw.this.ul.zb();
                    }
                });
            }
            if (ycx(this.lt) && com.bytedance.sdk.component.adexpress.dj.zb()) {
                int color = Color.parseColor("#99000000");
                if (this.sya.ui() && !TextUtils.isEmpty(this.sya.hpv())) {
                    try {
                        color = com.bytedance.sdk.component.adexpress.dynamic.dj.ul.ycx(this.sya.hpv());
                    } catch (Exception e) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX6kmT+s/lACo", "cuA5kBG9atO2Q9JKrx6uPFrnI5AR", "UuAkgTW1bNA=", 110);
                    }
                }
                View view = new View(this.ycx);
                view.setBackgroundColor(color);
                addView(view, new FrameLayout.LayoutParams(-1, -1));
            }
            addView(this.lud.sya());
            ycx(this.lud.sya());
            setVisibility(0);
        }
    }

    private void ycx(ViewGroup viewGroup) {
        if (this.dj == null) {
            return;
        }
        String str = this.lt;
        str.getClass();
        switch (str) {
            case "0":
                this.fby = new com.bytedance.sdk.component.adexpress.dynamic.sya.ycx.lud(this, this.jw);
                setBackgroundColor(Color.parseColor("#80000000"));
                break;
            case "1":
            case "6":
                if (!this.sya.ui() || TextUtils.isEmpty(this.sya.hpv())) {
                    setBackgroundColor(Color.parseColor("#80000000"));
                }
                this.fby = new com.bytedance.sdk.component.adexpress.dynamic.sya.ycx.lt(this);
                break;
            case "2":
            case "7":
                setBackgroundColor(Color.parseColor("#80000000"));
                this.fby = new com.bytedance.sdk.component.adexpress.dynamic.sya.ycx.zb(this, this);
                break;
            case "5":
                if (!this.sya.ui() || TextUtils.isEmpty(this.sya.hpv())) {
                    setBackgroundColor(Color.parseColor("#80000000"));
                } else {
                    setBackgroundColor(com.bytedance.sdk.component.adexpress.dynamic.dj.ul.ycx(this.sya.hpv()));
                }
                this.fby = new com.bytedance.sdk.component.adexpress.dynamic.sya.ycx.sya(this);
                this.dj.setTag(2);
                break;
            case "8":
            case "11":
                this.zb.setClipChildren(false);
                this.zb.setClipChildren(false);
                ViewGroup viewGroup2 = (ViewGroup) this.zb.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.setClipChildren(false);
                    viewGroup2.setClipToPadding(false);
                }
                this.fby = new com.bytedance.sdk.component.adexpress.dynamic.sya.ycx.lt(this);
                break;
            case "9":
            case "17":
                this.dj.setTag(2);
                break;
            case "10":
                this.fby = new com.bytedance.sdk.component.adexpress.dynamic.sya.ycx.dj(this, this.jw, this.jc);
                break;
            case "12":
                this.fby = new com.bytedance.sdk.component.adexpress.dynamic.sya.ycx.sya(this);
                this.dj.setTag(2);
                break;
            case "13":
            case "24":
                if (!this.lt.equals("24") || !com.bytedance.sdk.component.adexpress.dj.zb()) {
                    this.fby = new com.bytedance.sdk.component.adexpress.dynamic.sya.ycx.lud(this, this.jw);
                    break;
                } else {
                    this.zb.setClipChildren(false);
                    this.fby = new com.bytedance.sdk.component.adexpress.dynamic.sya.ycx.lt(this);
                    break;
                }
                break;
            case "14":
                this.fby = new com.bytedance.sdk.component.adexpress.dynamic.sya.ycx.zb(this, this);
                break;
            case "16":
                View view = this.dj;
                if (view != null && (view instanceof com.bytedance.sdk.component.adexpress.lt.pmi) && ((com.bytedance.sdk.component.adexpress.lt.pmi) view).getShakeLayout() != null) {
                    ((com.bytedance.sdk.component.adexpress.lt.pmi) this.dj).getShakeLayout().setTag(2);
                }
                this.dj.setTag(2);
                break;
            case "18":
                View view2 = this.dj;
                if (view2 != null && (view2 instanceof oty) && ((oty) view2).getWriggleLayout() != null) {
                    ((oty) this.dj).getWriggleLayout().setTag(2);
                }
                this.dj.setTag(2);
                break;
            case "20":
                this.fby = new com.bytedance.sdk.component.adexpress.dynamic.sya.ycx.ycx(this, this.jw, viewGroup);
                break;
            case "22":
                if (!com.bytedance.sdk.component.adexpress.dj.zb()) {
                    this.fby = new com.bytedance.sdk.component.adexpress.dynamic.sya.ycx.ul(this, this.jw, viewGroup);
                    break;
                } else {
                    this.fby = new com.bytedance.sdk.component.adexpress.dynamic.sya.ycx.fby(this, this.jc);
                    break;
                }
                break;
            case "23":
                if (com.bytedance.sdk.component.adexpress.dj.zb()) {
                    this.fby = new com.bytedance.sdk.component.adexpress.dynamic.sya.ycx.lt(this);
                    break;
                }
                break;
            case "25":
                if (com.bytedance.sdk.component.adexpress.dj.zb()) {
                    this.fby = new com.bytedance.sdk.component.adexpress.dynamic.sya.ycx.fby(this, this.jc);
                    break;
                }
                break;
            case "29":
                View view3 = this.dj;
                if (view3 != null && (view3 instanceof com.bytedance.sdk.component.adexpress.lt.lt) && ((com.bytedance.sdk.component.adexpress.lt.lt) view3).getShakeView() != null) {
                    ((com.bytedance.sdk.component.adexpress.lt.lt) this.dj).getShakeView().setTag(2);
                }
                this.fby = new com.bytedance.sdk.component.adexpress.dynamic.sya.ycx.lud(this, this.jw);
                break;
        }
        View.OnTouchListener onTouchListener = this.fby;
        if (onTouchListener != null) {
            setOnTouchListener(onTouchListener);
        }
        if (fby()) {
            this.dj.setTag(2);
            setOnClickListener((View.OnClickListener) this.zb.getDynamicClickListener());
        }
    }

    public void dj() {
        ul ulVar = this.lud;
        if (ulVar != null) {
            ulVar.zb();
        }
    }

    public void lt() {
        if (this.dj != null && TextUtils.equals(this.lt, "2")) {
            View view = this.dj;
            if (view instanceof com.bytedance.sdk.component.adexpress.lt.sya) {
                ((com.bytedance.sdk.component.adexpress.lt.sya) view).dj();
            }
        }
    }

    public void lud() {
        if (this.dj != null && TextUtils.equals(this.lt, "2")) {
            View view = this.dj;
            if (view instanceof com.bytedance.sdk.component.adexpress.lt.sya) {
                ((com.bytedance.sdk.component.adexpress.lt.sya) view).sya();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            ul ulVar = this.lud;
            if (ulVar != null) {
                ulVar.zb();
            }
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX6kmT+s/lACo", "cuA5kBG9atO2Q9JKrx6uPFrnI5AR", "VOAJkBe9as+FTvFPgxyXIVXqIoI=", Sdk.SDKError.Reason.INVALID_IFA_STATUS_VALUE);
            e.getMessage();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.fby instanceof com.bytedance.sdk.component.adexpress.dynamic.sya.ycx.sya) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void sya() {
        ul ulVar = this.lud;
        if (ulVar != null) {
            ulVar.ycx();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.sya.fby
    public void zb() {
        if (fby()) {
            setOnClickListener((View.OnClickListener) this.zb.getDynamicClickListener());
            performClick();
            if (this.sya.tx()) {
                return;
            }
            setVisibility(8);
        }
    }

    public jw(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.lud ludVar, com.bytedance.sdk.component.adexpress.dynamic.dj.ul ulVar) {
        super(context);
        this.ycx = context;
        this.zb = ludVar;
        this.sya = ulVar;
        ul();
    }

    private boolean ycx(String str) {
        return TextUtils.equals(str, "24") || TextUtils.equals(str, "23") || TextUtils.equals(str, "25") || TextUtils.equals(str, "22") || TextUtils.equals(str, "1");
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.sya.fby
    public void ycx() {
        if (TextUtils.equals(this.lt, "6")) {
            com.bytedance.sdk.component.adexpress.lt.wie wieVar = this.ul;
            if (wieVar != null) {
                wieVar.sya();
                postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.sya.jw.2
                    @Override // java.lang.Runnable
                    public void run() {
                        jw.this.jw();
                    }
                }, 300L);
                return;
            }
            return;
        }
        if (TextUtils.equals(this.lt, "20")) {
            postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.sya.jw.3
                @Override // java.lang.Runnable
                public void run() {
                    jw.this.jw();
                }
            }, 400L);
        } else {
            jw();
        }
    }
}
