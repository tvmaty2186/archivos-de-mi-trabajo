package com.bytedance.adsdk.ugeno.jc.dj;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.core.ea;
import com.bytedance.adsdk.ugeno.fby.dj;
import com.bytedance.adsdk.ugeno.fby.fby;
import com.bytedance.adsdk.ugeno.lt;
import defpackage.l2c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class sya extends com.bytedance.adsdk.ugeno.zb.sya<ycx> {
    private float ci;
    protected String nc;
    private float pg;
    protected ImageView.ScaleType qt;
    private int sp;
    protected boolean te;
    private float tpg;
    private int vbt;
    protected String ycx;

    public sya(Context context) {
        super(context);
        this.qt = ImageView.ScaleType.FIT_XY;
        this.vbt = -1;
        this.pg = -1.0f;
        this.ci = -1.0f;
        this.sp = 0;
        this.tpg = 50.0f;
    }

    private void jc() {
        if (this.pg > 0.0f) {
            lt.ycx().zb().ycx(this.jw, this.ycx, new com.bytedance.adsdk.ugeno.zb.ycx() { // from class: com.bytedance.adsdk.ugeno.jc.dj.sya.1
                @Override // com.bytedance.adsdk.ugeno.zb.ycx
                public void ycx(Bitmap bitmap) {
                    sya syaVar = sya.this;
                    if (bitmap == null) {
                        if (((com.bytedance.adsdk.ugeno.zb.sya) syaVar).vyl != null) {
                            com.bytedance.adsdk.ugeno.core.lt unused = ((com.bytedance.adsdk.ugeno.zb.sya) sya.this).vyl;
                            return;
                        }
                        return;
                    }
                    if (((com.bytedance.adsdk.ugeno.zb.sya) syaVar).vyl != null) {
                        com.bytedance.adsdk.ugeno.core.lt unused2 = ((com.bytedance.adsdk.ugeno.zb.sya) sya.this).vyl;
                    }
                    final Bitmap bitmapYcx = fby.ycx(((com.bytedance.adsdk.ugeno.zb.sya) sya.this).zb, bitmap, (int) sya.this.pg);
                    if (bitmapYcx != null) {
                        fby.ycx(new Runnable() { // from class: com.bytedance.adsdk.ugeno.jc.dj.sya.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                ((ycx) ((com.bytedance.adsdk.ugeno.zb.sya) sya.this).lud).setImageBitmap(bitmapYcx);
                            }
                        });
                    }
                    sya syaVar2 = sya.this;
                    if (syaVar2.te || syaVar2.ci > 0.0f) {
                        Bitmap bitmapYcx2 = fby.ycx(((com.bytedance.adsdk.ugeno.zb.sya) sya.this).zb, bitmap, sya.this.ci > 0.0f ? (int) sya.this.ci : 10);
                        if (bitmapYcx2 != null) {
                            final BitmapDrawable bitmapDrawable = new BitmapDrawable(((com.bytedance.adsdk.ugeno.zb.sya) sya.this).zb.getResources(), bitmapYcx2);
                            fby.ycx(new Runnable() { // from class: com.bytedance.adsdk.ugeno.jc.dj.sya.1.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    ((ycx) ((com.bytedance.adsdk.ugeno.zb.sya) sya.this).lud).setBackground(bitmapDrawable);
                                }
                            });
                        }
                    }
                }
            });
            return;
        }
        com.bytedance.adsdk.ugeno.zb zbVarZb = lt.ycx().zb();
        ea eaVar = this.jw;
        String str = this.ycx;
        T t = this.lud;
        zbVarZb.ycx(eaVar, str, (ImageView) t, ((ycx) t).getWidth(), ((ycx) this.lud).getHeight(), new com.bytedance.adsdk.ugeno.zb.ycx() { // from class: com.bytedance.adsdk.ugeno.jc.dj.sya.2
            @Override // com.bytedance.adsdk.ugeno.zb.ycx
            public void ycx(Bitmap bitmap) {
                sya syaVar = sya.this;
                if (bitmap == null) {
                    if (((com.bytedance.adsdk.ugeno.zb.sya) syaVar).vyl != null) {
                        com.bytedance.adsdk.ugeno.core.lt unused = ((com.bytedance.adsdk.ugeno.zb.sya) sya.this).vyl;
                    }
                } else if (((com.bytedance.adsdk.ugeno.zb.sya) syaVar).vyl != null) {
                    com.bytedance.adsdk.ugeno.core.lt unused2 = ((com.bytedance.adsdk.ugeno.zb.sya) sya.this).vyl;
                }
            }
        });
        if (this.te || this.ci > 0.0f) {
            lt.ycx().zb().ycx(this.jw, this.ycx, new com.bytedance.adsdk.ugeno.zb.ycx() { // from class: com.bytedance.adsdk.ugeno.jc.dj.sya.3
                @Override // com.bytedance.adsdk.ugeno.zb.ycx
                public void ycx(Bitmap bitmap) {
                    if (bitmap == null) {
                        return;
                    }
                    final Bitmap bitmapYcx = fby.ycx(((com.bytedance.adsdk.ugeno.zb.sya) sya.this).zb, bitmap, sya.this.ci > 0.0f ? (int) sya.this.ci : 10);
                    fby.ycx(new Runnable() { // from class: com.bytedance.adsdk.ugeno.jc.dj.sya.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (bitmapYcx != null) {
                                ((ycx) ((com.bytedance.adsdk.ugeno.zb.sya) sya.this).lud).setBackground(new BitmapDrawable(((com.bytedance.adsdk.ugeno.zb.sya) sya.this).zb.getResources(), bitmapYcx));
                            }
                        }
                    });
                }
            });
        }
    }

    private void jw() {
        if (TextUtils.isEmpty(this.ycx)) {
            return;
        }
        ((ycx) this.lud).setImageDrawable(null);
        boolean zStartsWith = this.ycx.startsWith("local://");
        String str = this.ycx;
        if (!zStartsWith) {
            if (!str.startsWith("@")) {
                jc();
                return;
            } else {
                ((ycx) this.lud).setImageResource(Integer.parseInt(this.ycx.substring(1)));
                return;
            }
        }
        try {
            String strReplace = str.replace("local://", "");
            boolean zEquals = TextUtils.equals(sya(), "raw");
            T t = this.lud;
            if (zEquals) {
                ((ycx) t).setImageResource(dj.ycx(this.zb, strReplace));
            } else {
                ycx((ImageView) t, strReplace);
            }
        } catch (Exception unused) {
        }
    }

    private ImageView.ScaleType ry(String str) {
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        str.getClass();
        switch (str) {
            case "center":
                return ImageView.ScaleType.CENTER;
            case "fitEnd":
                return ImageView.ScaleType.FIT_END;
            case "fitStart":
                return ImageView.ScaleType.FIT_START;
            case "centerInside":
                return ImageView.ScaleType.CENTER_INSIDE;
            case "fit":
            case "fitCenter":
                return ImageView.ScaleType.FIT_CENTER;
            case "crop":
            case "centerCrop":
                return ImageView.ScaleType.CENTER_CROP;
            default:
                return scaleType;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    /* JADX INFO: renamed from: dj, reason: merged with bridge method [inline-methods] */
    public ycx ycx() {
        ycx ycxVar = new ycx(this.zb);
        ycxVar.ycx(this);
        return ycxVar;
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya, com.bytedance.adsdk.ugeno.lud
    public void fby() {
        super.fby();
        Drawable drawable = ((ycx) this.lud).getDrawable();
        if (Build.VERSION.SDK_INT < 28 || !l2c.r(drawable)) {
            return;
        }
        l2c.d(drawable).stop();
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya, com.bytedance.adsdk.ugeno.lud
    public void ul() {
        super.ul();
        ((ycx) this.lud).post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.jc.dj.sya.4
            @Override // java.lang.Runnable
            public void run() {
                Drawable drawable = ((ycx) ((com.bytedance.adsdk.ugeno.zb.sya) sya.this).lud).getDrawable();
                if (Build.VERSION.SDK_INT < 28 || !l2c.r(drawable)) {
                    return;
                }
                l2c.d(drawable).start();
            }
        });
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    public void ycx(String str, String str2) {
        T t;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        super.ycx(str, str2);
        str.getClass();
        switch (str) {
            case "scaleMode":
            case "scaleType":
                this.qt = ry(str2);
                break;
            case "imageBlur":
                this.pg = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, -1.0f);
                break;
            case "eraseRadius":
                float fYcx = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 50.0f);
                this.tpg = fYcx;
                T t2 = this.lud;
                if (t2 != 0) {
                    ((ycx) t2).setEraseRadius(fYcx);
                    break;
                }
                break;
            case "isBgGaussianBlur":
                this.te = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, false);
                break;
            case "src":
                this.ycx = str2;
                break;
            case "erase":
                int iYcx = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, 0);
                this.sp = iYcx;
                if (iYcx == 1 && (t = this.lud) != 0) {
                    ((ycx) t).setEraseEnabled(true);
                    break;
                }
                break;
            case "tintColor":
                this.vbt = com.bytedance.adsdk.ugeno.fby.ycx.ycx(str2);
                break;
            case "imageBgBlur":
                this.ci = com.bytedance.adsdk.ugeno.fby.sya.ycx(str2, -1.0f);
                break;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya
    public void zb() {
        super.zb();
        jw();
        ((ycx) this.lud).setScaleType(this.qt);
        ((ycx) this.lud).setBorderColor(this.ui);
        ((ycx) this.lud).setCornerRadius(this.yi);
        ((ycx) this.lud).setBorderWidth(this.lv);
        int i2 = this.vbt;
        if (i2 != -1) {
            ((ycx) this.lud).setColorFilter(i2);
        }
        ((ycx) this.lud).setEraseEnabled(this.sp == 1);
        ((ycx) this.lud).setEraseRadius(this.tpg);
    }

    public String sya() {
        return this.nc;
    }

    public void xkz(String str) {
        this.ycx = str;
    }

    public void ycx(ImageView imageView, String str) {
        imageView.setImageResource(dj.zb(this.zb, str));
    }

    @Override // com.bytedance.adsdk.ugeno.zb.sya, com.bytedance.adsdk.ugeno.lud
    public void ycx(String str, Map<String, Object> map) {
        this.ul = (com.bytedance.adsdk.ugeno.zb.ycx) zb((com.bytedance.adsdk.ugeno.zb.sya) this);
        ArrayList arrayList = new ArrayList();
        arrayList.add(rmy());
        Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().getValue());
        }
        ycx(this.ul, str, arrayList.toArray());
    }

    private void ycx(com.bytedance.adsdk.ugeno.zb.sya syaVar, String str, Object... objArr) {
        List<com.bytedance.adsdk.ugeno.zb.sya<View>> listJw;
        if (syaVar == null) {
            return;
        }
        syaVar.ycx(str, objArr);
        if (!(syaVar instanceof com.bytedance.adsdk.ugeno.zb.ycx) || (listJw = ((com.bytedance.adsdk.ugeno.zb.ycx) syaVar).jw()) == null || listJw.isEmpty()) {
            return;
        }
        Iterator<com.bytedance.adsdk.ugeno.zb.sya<View>> it = listJw.iterator();
        while (it.hasNext()) {
            ycx(it.next(), str, objArr);
        }
    }
}
