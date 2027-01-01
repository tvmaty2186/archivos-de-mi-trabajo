package com.bytedance.adsdk.ugeno.yoga.zb;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.fby.fby;
import com.bytedance.adsdk.ugeno.yoga.dj;
import com.bytedance.adsdk.ugeno.yoga.jc;
import com.bytedance.adsdk.ugeno.yoga.lt;
import com.bytedance.adsdk.ugeno.yoga.lud;
import com.bytedance.adsdk.ugeno.yoga.ry;
import com.bytedance.adsdk.ugeno.yoga.xkz;
import defpackage.v10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx extends com.bytedance.adsdk.ugeno.zb.ycx<sya> {
    private jc ci;
    private lt nc;
    private com.bytedance.adsdk.ugeno.yoga.ycx pg;
    private lud qt;
    private xkz te;
    private com.bytedance.adsdk.ugeno.yoga.ycx vbt;

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.yoga.zb.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class C0056ycx extends com.bytedance.adsdk.ugeno.zb.ycx.C0057ycx {
        public int aeu;
        public int av;
        public float bhi;
        private boolean dc;
        private boolean dwi;
        public int hf;
        public int ifb;
        public int kgy;
        private boolean nji;
        private boolean oby;
        public float rmf;
        public int rmy;
        private boolean sz;
        public float tru;
        public int xz;
        private boolean yi;
        public float yzp;

        public C0056ycx(com.bytedance.adsdk.ugeno.zb.ycx ycxVar) {
            super(ycxVar);
            this.hf = 1;
            this.tru = 0.0f;
            this.bhi = 1.0f;
            this.av = com.bytedance.adsdk.ugeno.yoga.ycx.AUTO.ycx();
            this.rmf = -1.0f;
            this.aeu = ry.RELATIVE.ycx();
        }

        private void dj() {
            com.bytedance.adsdk.ugeno.zb.ycx ycxVar = this.oty;
            if (ycxVar instanceof ycx) {
                if (((ycx) ycxVar).uz() == lud.ROW && this.oty.ifb() == -2 && this.ycx == -1.0f && !this.oty.yi()) {
                    this.ycx = -2.0f;
                    this.bhi = 1.0f;
                    this.tru = 1.0f;
                    this.dwi = true;
                    this.rmf = -1.0f;
                }
                if (((ycx) this.oty).uz() == lud.COLUMN && this.oty.yzp() == -2 && this.zb == -1.0f && !this.oty.yi()) {
                    this.zb = -2.0f;
                    this.bhi = 1.0f;
                    this.tru = 1.0f;
                    this.dwi = true;
                    this.rmf = -1.0f;
                }
            }
        }

        public boolean sya() {
            float f = this.ycx;
            if (f == -1.0f && this.zb == -1.0f) {
                return false;
            }
            return f == -2.0f || this.zb == -2.0f;
        }

        @Override // com.bytedance.adsdk.ugeno.zb.ycx.C0057ycx
        public String toString() {
            StringBuilder sb = new StringBuilder("LayoutParams{mOrder=");
            sb.append(this.hf);
            sb.append(", mFlexGrow=");
            sb.append(this.tru);
            sb.append(", mFlexShrink=");
            sb.append(this.bhi);
            sb.append(", mAlignSelf=");
            sb.append(this.av);
            sb.append(", mFlexBasis=");
            sb.append(this.rmf);
            sb.append(", mPosition=");
            sb.append(this.aeu);
            sb.append(", mTop=");
            sb.append(this.xz);
            sb.append(", mBottom=");
            sb.append(this.rmy);
            sb.append(", mLeft=");
            sb.append(this.kgy);
            sb.append(", mRight=");
            return v10.g(sb, this.ifb, '}');
        }

        @Override // com.bytedance.adsdk.ugeno.zb.ycx.C0057ycx
        public void ycx(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            super.ycx(context, str, str2);
            str.getClass();
            switch (str) {
                case "flexBasis":
                    this.dwi = true;
                    float fYcx = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, -1.0f);
                    this.rmf = fYcx;
                    this.rmf = fby.ycx(context, fYcx);
                    break;
                case "bottom":
                    this.nji = true;
                    this.rmy = (int) fby.ycx(context, com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0));
                    break;
                case "top":
                    this.oby = true;
                    this.xz = (int) fby.ycx(context, com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0));
                    break;
                case "left":
                    this.dc = true;
                    this.kgy = (int) fby.ycx(context, com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0));
                    break;
                case "order":
                    this.hf = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 1);
                    break;
                case "ratio":
                    this.yi = true;
                    this.yzp = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f);
                    break;
                case "right":
                    this.sz = true;
                    this.ifb = (int) fby.ycx(context, com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0));
                    break;
                case "position":
                    this.aeu = ry.ycx(str2).ycx();
                    break;
                case "flexShrink":
                    this.bhi = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 1.0f);
                    break;
                case "flexGrow":
                    this.tru = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0.0f);
                    break;
                case "alignSelf":
                    this.av = com.bytedance.adsdk.ugeno.yoga.ycx.ycx(str2).ycx();
                    break;
            }
        }

        @Override // com.bytedance.adsdk.ugeno.zb.ycx.C0057ycx
        /* JADX INFO: renamed from: zb, reason: merged with bridge method [inline-methods] */
        public sya.ycx ycx() {
            dj();
            sya.ycx ycxVar = new sya.ycx((int) this.ycx, (int) this.zb);
            ycxVar.ok((int) (this.htf ? this.lt : this.lud));
            ycxVar.xkz((int) (this.thx ? this.ul : this.lud));
            ycxVar.ea((int) (this.wwx ? this.fby : this.lud));
            ycxVar.ry((int) (this.tn ? this.jw : this.lud));
            ycxVar.ycx(this.hf);
            ycxVar.lud(this.av);
            ycxVar.zb(this.tru);
            ycxVar.sya(this.bhi);
            ycxVar.dy(this.sya);
            ycxVar.wie(this.dj);
            if (this.dwi) {
                ycxVar.dj(this.rmf);
            }
            ycxVar.lt(this.aeu);
            if (this.oby) {
                ycxVar.ul(this.xz);
            }
            if (this.nji) {
                ycxVar.jw(this.rmy);
            }
            if (this.dc) {
                ycxVar.fby(this.kgy);
            }
            if (this.sz) {
                ycxVar.jc(this.ifb);
            }
            if (this.yi && sya()) {
                float f = this.yzp;
                if (f > 0.0f) {
                    ycxVar.syc(f);
                    ycxVar.sya(0.0f);
                    ycxVar.zb(0.0f);
                }
            }
            return ycxVar;
        }
    }

    public ycx(Context context) {
        super(context);
        this.qt = lud.ROW;
        this.te = xkz.NO_WRAP;
        this.nc = lt.FLEX_START;
        com.bytedance.adsdk.ugeno.yoga.ycx ycxVar = com.bytedance.adsdk.ugeno.yoga.ycx.STRETCH;
        this.vbt = ycxVar;
        this.pg = ycxVar;
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    public void bhi() {
        ImageView.ScaleType scaleType;
        if (this.dc) {
            com.bytedance.adsdk.ugeno.lt.ycx().zb().ycx(this.jw, this.dwi, new com.bytedance.adsdk.ugeno.zb.ycx() { // from class: com.bytedance.adsdk.ugeno.yoga.zb.ycx.1
                @Override // com.bytedance.adsdk.ugeno.zb.ycx
                public void ycx(Bitmap bitmap) {
                    ycx ycxVar = ycx.this;
                    if (bitmap == null) {
                        if (((com.bytedance.adsdk.ugeno.zb.sya) ycxVar).vyl != null) {
                            com.bytedance.adsdk.ugeno.core.lt unused = ((com.bytedance.adsdk.ugeno.zb.sya) ycx.this).vyl;
                            String unused2 = ((com.bytedance.adsdk.ugeno.zb.sya) ycx.this).dwi;
                            return;
                        }
                        return;
                    }
                    if (((com.bytedance.adsdk.ugeno.zb.sya) ycxVar).vyl != null) {
                        com.bytedance.adsdk.ugeno.core.lt unused3 = ((com.bytedance.adsdk.ugeno.zb.sya) ycx.this).vyl;
                        String unused4 = ((com.bytedance.adsdk.ugeno.zb.sya) ycx.this).dwi;
                    }
                    final Bitmap bitmapYcx = fby.ycx(((com.bytedance.adsdk.ugeno.zb.sya) ycx.this).zb, bitmap, (int) ((com.bytedance.adsdk.ugeno.zb.sya) ycx.this).nji);
                    if (bitmapYcx != null) {
                        fby.ycx(new Runnable() { // from class: com.bytedance.adsdk.ugeno.yoga.zb.ycx.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ycx.this.ycx(new BitmapDrawable(bitmapYcx));
                            }
                        });
                    }
                }
            });
            return;
        }
        com.bytedance.adsdk.ugeno.jc.dj.ycx ycxVar = new com.bytedance.adsdk.ugeno.jc.dj.ycx(this.zb);
        com.bytedance.adsdk.ugeno.lt.ycx().zb().ycx(this.jw, this.dwi, ycxVar, this.lud.getWidth(), this.lud.getHeight(), new com.bytedance.adsdk.ugeno.zb.ycx() { // from class: com.bytedance.adsdk.ugeno.yoga.zb.ycx.2
            @Override // com.bytedance.adsdk.ugeno.zb.ycx
            public void ycx(Bitmap bitmap) {
                ycx ycxVar2 = ycx.this;
                if (bitmap == null) {
                    if (((com.bytedance.adsdk.ugeno.zb.sya) ycxVar2).vyl != null) {
                        com.bytedance.adsdk.ugeno.core.lt unused = ((com.bytedance.adsdk.ugeno.zb.sya) ycx.this).vyl;
                        String unused2 = ((com.bytedance.adsdk.ugeno.zb.sya) ycx.this).dwi;
                        return;
                    }
                    return;
                }
                if (((com.bytedance.adsdk.ugeno.zb.sya) ycxVar2).vyl != null) {
                    com.bytedance.adsdk.ugeno.core.lt unused3 = ((com.bytedance.adsdk.ugeno.zb.sya) ycx.this).vyl;
                    String unused4 = ((com.bytedance.adsdk.ugeno.zb.sya) ycx.this).dwi;
                }
            }
        });
        if (!this.sz || (scaleType = this.oby) == ImageView.ScaleType.FIT_XY) {
            ycxVar.setScaleType(ImageView.ScaleType.FIT_XY);
        } else {
            ycxVar.setScaleType(scaleType);
        }
        ycxVar.setCornerRadius(this.yi);
        sya.ycx ycxVar2 = new sya.ycx(-1, -1);
        ycxVar2.lt(ry.ABSOLUTE.ycx());
        ycxVar2.ul(0.0f);
        ycxVar2.fby(0.0f);
        T t = this.lud;
        if (t instanceof sya) {
            ((sya) t).addView(ycxVar, 0, ycxVar2);
            ycx(ycxVar);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.zb.ycx
    /* JADX INFO: renamed from: dj, reason: merged with bridge method [inline-methods] */
    public C0056ycx jc() {
        return new C0056ycx(this);
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    /* JADX INFO: renamed from: sya, reason: merged with bridge method [inline-methods] */
    public sya ycx() {
        sya syaVar = new sya(this.zb);
        syaVar.ycx(this);
        this.ci = syaVar.getYogaNode();
        return syaVar;
    }

    public lud uz() {
        return this.qt;
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    public void xkz() {
        if (this.aeu) {
            this.ci.zb(dj.ALL, this.hf);
        }
        if (this.xz) {
            this.ci.zb(dj.LEFT, this.tru);
        }
        if (this.rmy) {
            this.ci.zb(dj.RIGHT, this.bhi);
        }
        if (this.kgy) {
            this.ci.zb(dj.TOP, this.av);
        }
        if (this.ifb) {
            this.ci.zb(dj.BOTTOM, this.rmf);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    public void ycx(String str, String str2) {
        super.ycx(str, str2);
        str.getClass();
        switch (str) {
            case "alignItems":
                this.vbt = com.bytedance.adsdk.ugeno.yoga.ycx.ycx(str2);
                break;
            case "flexDirection":
                this.qt = lud.ycx(str2);
                break;
            case "alignContent":
                this.pg = com.bytedance.adsdk.ugeno.yoga.ycx.ycx(str2);
                break;
            case "flexWrap":
                this.te = xkz.ycx(str2);
                break;
            case "justifyContent":
                this.nc = lt.ycx(str2);
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.zb.ycx, com.bytedance.adsdk.ugeno.zb.sya
    public void zb() {
        super.zb();
        this.ci.ycx(this.qt);
        this.ci.ycx(this.te);
        this.ci.ycx(this.nc);
        this.ci.ycx(this.vbt);
        this.ci.sya(this.pg);
        this.ci.ycx(true);
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    public void ycx(Drawable drawable) {
        ImageView.ScaleType scaleType;
        com.bytedance.adsdk.ugeno.jc.dj.ycx ycxVar = new com.bytedance.adsdk.ugeno.jc.dj.ycx(this.zb);
        ycxVar.setImageDrawable(drawable);
        if (this.sz && (scaleType = this.oby) != ImageView.ScaleType.FIT_XY) {
            ycxVar.setScaleType(scaleType);
        } else {
            ycxVar.setScaleType(ImageView.ScaleType.FIT_XY);
        }
        ycxVar.setCornerRadius(this.yi);
        sya.ycx ycxVar2 = new sya.ycx(-1, -1);
        ycxVar2.lt(ry.ABSOLUTE.ycx());
        ycxVar2.ul(0.0f);
        ycxVar2.fby(0.0f);
        T t = this.lud;
        if (t instanceof sya) {
            ((sya) t).addView(ycxVar, 0, ycxVar2);
            ycx(ycxVar);
        }
    }

    private void ycx(final com.bytedance.adsdk.ugeno.jc.dj.ycx ycxVar) {
        this.lud.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.adsdk.ugeno.yoga.zb.ycx.3
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                jc jcVarYcx;
                if (((com.bytedance.adsdk.ugeno.zb.sya) ycx.this).lud == null || (jcVarYcx = ((sya) ((com.bytedance.adsdk.ugeno.zb.sya) ycx.this).lud).ycx(ycxVar)) == null) {
                    return;
                }
                int width = ((com.bytedance.adsdk.ugeno.zb.sya) ycx.this).lud.getWidth();
                jcVarYcx.dj(width);
                int height = ((com.bytedance.adsdk.ugeno.zb.sya) ycx.this).lud.getHeight();
                jcVarYcx.lt(height);
                ycxVar.setCornerRadius(((com.bytedance.adsdk.ugeno.zb.sya) ycx.this).yi);
                ((com.bytedance.adsdk.ugeno.zb.sya) ycx.this).lud.requestLayout();
                if (width > 0 || height > 0) {
                    ((com.bytedance.adsdk.ugeno.zb.sya) ycx.this).lud.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                }
            }
        });
    }

    @Override // com.bytedance.adsdk.ugeno.zb.ycx
    public void ycx(com.bytedance.adsdk.ugeno.zb.sya syaVar) {
        super.ycx(syaVar);
    }

    @Override // com.bytedance.adsdk.ugeno.zb.ycx
    public void ycx(com.bytedance.adsdk.ugeno.zb.sya syaVar, ViewGroup.LayoutParams layoutParams) {
        if (syaVar == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.zb.ycx) this).ycx.add(syaVar);
        View viewEa = syaVar.ea();
        if (viewEa != null) {
            ((sya) this.lud).addView(viewEa, layoutParams);
        }
    }
}
