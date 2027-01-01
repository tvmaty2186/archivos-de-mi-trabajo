package com.bytedance.sdk.component.lud.zb.sya;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.widget.ImageView;
import com.bytedance.sdk.component.lud.dy;
import com.bytedance.sdk.component.lud.ea;
import com.bytedance.sdk.component.lud.fby;
import com.bytedance.sdk.component.lud.jc;
import com.bytedance.sdk.component.lud.jw;
import com.bytedance.sdk.component.lud.thx;
import com.bytedance.sdk.component.lud.uh;
import com.bytedance.sdk.component.lud.xkz;
import com.tiktok.util.UrlConst;
import defpackage.l2c;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class sya implements jw {
    private byte[] av;
    private xkz bhi;
    private String dj;
    private int dv;
    private uh dy;
    private int ea;
    private int fby;
    private ExecutorService hf;
    private com.bytedance.sdk.component.lud.ul htf;
    private fby jc;
    private int jw;
    private ImageView.ScaleType lt;
    private dy lud;
    private WeakReference<ImageView> ok;
    private int oty;
    private final Handler pmi;
    private volatile boolean ry;
    private String sya;
    private boolean syc;
    private int thx;
    private com.bytedance.sdk.component.lud.zb tn;
    private boolean tru;
    private boolean uh;
    private Bitmap.Config ul;
    private int wie;
    private lt wwx;
    private boolean xkz;
    Future<?> ycx;
    private String zb;

    private sya(zb zbVar) {
        this.pmi = new Handler(Looper.getMainLooper());
        this.uh = true;
        this.av = null;
        this.zb = zbVar.dj;
        this.lud = new ycx(zbVar.ycx);
        this.ok = new WeakReference<>(zbVar.zb);
        this.lt = zbVar.lud;
        this.ul = zbVar.lt;
        this.fby = zbVar.ul;
        this.jw = zbVar.fby;
        this.ea = zbVar.jw;
        this.wie = zbVar.jc;
        this.dy = zbVar.ea;
        this.tn = ycx(zbVar);
        if (!TextUtils.isEmpty(zbVar.sya)) {
            zb(zbVar.sya);
            ycx(zbVar.sya);
        }
        this.xkz = zbVar.ok;
        this.syc = zbVar.ry;
        this.wwx = zbVar.dy;
        this.jc = zbVar.wie;
        this.oty = zbVar.uh;
        this.dv = zbVar.pmi;
        this.hf = zbVar.htf;
        this.tru = zbVar.thx;
        this.bhi = zbVar.wwx;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public jw htf() {
        try {
            if (this.wwx == null) {
                dy dyVar = this.lud;
                if (dyVar != null) {
                    dyVar.ycx(1005, "not init !", null);
                    return this;
                }
            } else {
                String strYcx = ycx();
                if (TextUtils.isEmpty(strYcx)) {
                    this.lud.ycx(2000, "url is empty", null);
                    return this;
                }
                thx thxVarUl = this.wwx.ul();
                if (!strYcx.startsWith("http://") && !strYcx.startsWith(UrlConst.HTTPS) && thxVarUl != null) {
                    thxVarUl.ycx(1006, "url is not validate ".concat(strYcx));
                }
                ExecutorService executorServiceLt = this.hf == null ? this.wwx.lt() : null;
                Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.lud.zb.sya.sya.1
                    @Override // java.lang.Runnable
                    public void run() {
                        sya syaVar = sya.this;
                        com.bytedance.sdk.component.lud.zb.sya.ycx ycxVar = new com.bytedance.sdk.component.lud.zb.sya.ycx(syaVar, syaVar.dy);
                        try {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(new com.bytedance.sdk.component.lud.zb.zb.zb());
                            arrayList.add(new com.bytedance.sdk.component.lud.zb.zb.lud());
                            arrayList.add(new com.bytedance.sdk.component.lud.zb.zb.ycx());
                            arrayList.add(new com.bytedance.sdk.component.lud.zb.zb.sya());
                            arrayList.add(new com.bytedance.sdk.component.lud.zb.zb.dj());
                            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                                if (sya.this.ry) {
                                    ycxVar.ycx(1003, "canceled", null);
                                    return;
                                }
                                com.bytedance.sdk.component.lud.zb.zb.lt ltVar = (com.bytedance.sdk.component.lud.zb.zb.lt) arrayList.get(i2);
                                if (sya.this.dy != null && ltVar != null && !"data_intercept".equals(ltVar.ycx())) {
                                    sya.this.dy.ycx(ltVar.ycx(), sya.this);
                                }
                                sya syaVar2 = sya.this;
                                boolean zYcx = ltVar.ycx(syaVar2, syaVar2.dy, ycxVar);
                                if (sya.this.dy != null && !"data_intercept".equals(ltVar.ycx())) {
                                    sya.this.dy.zb(ltVar.ycx(), sya.this);
                                }
                                if (!zYcx) {
                                    return;
                                }
                            }
                        } catch (Throwable th) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pVw==", "a+8qvA69bsKyT8ZIiQK0bAo=", "Sfsj", 378);
                            ycxVar.ycx(2000, th.getMessage(), th);
                        }
                    }
                };
                if (this.tru) {
                    runnable.run();
                    return this;
                }
                ExecutorService executorService = this.hf;
                if (executorService != null) {
                    this.ycx = executorService.submit(runnable);
                    return this;
                }
                if (executorServiceLt != null) {
                    this.ycx = executorServiceLt.submit(runnable);
                }
            }
            return this;
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pVw==", "a+8qvA69bsKyT8ZIiQK0", "Ses8gAavfQ==", 391);
            Log.e("ImageRequest", e.getMessage());
            return this;
        }
    }

    private com.bytedance.sdk.component.lud.zb ycx(zb zbVar) {
        if (zbVar.syc != null) {
            return zbVar.syc;
        }
        return !TextUtils.isEmpty(zbVar.xkz) ? com.bytedance.sdk.component.lud.zb.sya.ycx.zb.ycx(new File(zbVar.xkz)) : com.bytedance.sdk.component.lud.zb.sya.ycx.zb.jw();
    }

    public lt dy() {
        return this.wwx;
    }

    public int ea() {
        return this.ea;
    }

    public Bitmap.Config jc() {
        return this.ul;
    }

    public boolean ok() {
        return this.uh;
    }

    public xkz pmi() {
        return this.bhi;
    }

    public byte[] ry() {
        return this.av;
    }

    public int syc() {
        return this.thx;
    }

    public String uh() {
        return fby() + ea();
    }

    public com.bytedance.sdk.component.lud.zb wie() {
        return this.tn;
    }

    public com.bytedance.sdk.component.lud.ul xkz() {
        return this.htf;
    }

    public void zb(String str) {
        WeakReference<ImageView> weakReference = this.ok;
        if (weakReference != null && weakReference.get() != null) {
            this.ok.get().setTag(1094453505, str);
        }
        this.sya = str;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class zb implements jc {
        private String dj;
        private lt dy;
        private uh ea;
        private int fby;
        private ExecutorService htf;
        private Bitmap.Config lt;
        private ImageView.ScaleType lud;
        private boolean ok;
        private int pmi;
        private boolean ry;
        private String sya;
        private com.bytedance.sdk.component.lud.zb syc;
        private boolean thx;
        private int uh;
        private int ul;
        private fby wie;
        private xkz wwx;
        private String xkz;
        private dy ycx;
        private ImageView zb;
        private int jw = 1;
        private int jc = 5;

        public zb(lt ltVar) {
            this.dy = ltVar;
        }

        @Override // com.bytedance.sdk.component.lud.jc
        public jw ycx(dy dyVar) {
            this.ycx = dyVar;
            return new sya(this).htf();
        }

        @Override // com.bytedance.sdk.component.lud.jc
        public jc dj(int i2) {
            this.pmi = i2;
            return this;
        }

        @Override // com.bytedance.sdk.component.lud.jc
        public jc lud(int i2) {
            this.uh = i2;
            return this;
        }

        public jc sya(String str) {
            this.dj = str;
            return this;
        }

        @Override // com.bytedance.sdk.component.lud.jc
        public jc zb(int i2) {
            this.fby = i2;
            return this;
        }

        @Override // com.bytedance.sdk.component.lud.jc
        public jc sya(int i2) {
            this.jw = i2;
            return this;
        }

        @Override // com.bytedance.sdk.component.lud.jc
        public jc zb(String str) {
            this.xkz = str;
            return this;
        }

        @Override // com.bytedance.sdk.component.lud.jc
        public jc ycx(String str) {
            this.sya = str;
            return this;
        }

        @Override // com.bytedance.sdk.component.lud.jc
        public jc ycx(ImageView.ScaleType scaleType) {
            this.lud = scaleType;
            return this;
        }

        @Override // com.bytedance.sdk.component.lud.jc
        public jc ycx(Bitmap.Config config) {
            this.lt = config;
            return this;
        }

        @Override // com.bytedance.sdk.component.lud.jc
        public jc ycx(int i2) {
            this.ul = i2;
            return this;
        }

        @Override // com.bytedance.sdk.component.lud.jc
        public jc ycx(uh uhVar) {
            this.ea = uhVar;
            return this;
        }

        @Override // com.bytedance.sdk.component.lud.jc
        public jc ycx(boolean z) {
            this.ry = z;
            return this;
        }

        @Override // com.bytedance.sdk.component.lud.jc
        public jw ycx(dy dyVar, int i2) {
            this.jc = i2;
            return ycx(dyVar);
        }

        @Override // com.bytedance.sdk.component.lud.jc
        public jw ycx(ImageView imageView) {
            this.zb = imageView;
            return new sya(this).htf();
        }

        @Override // com.bytedance.sdk.component.lud.jc
        public jc ycx(fby fbyVar) {
            this.wie = fbyVar;
            return this;
        }
    }

    public int dj() {
        return this.dv;
    }

    public String fby() {
        return this.sya;
    }

    public ImageView.ScaleType jw() {
        return this.lt;
    }

    public dy lt() {
        return this.lud;
    }

    public int lud() {
        return this.oty;
    }

    public String ul() {
        return this.dj;
    }

    @Override // com.bytedance.sdk.component.lud.jw
    public int sya() {
        return this.jw;
    }

    @Override // com.bytedance.sdk.component.lud.jw
    public int zb() {
        return this.fby;
    }

    @Override // com.bytedance.sdk.component.lud.jw
    public String ycx() {
        return this.zb;
    }

    public void ycx(String str) {
        this.dj = str;
    }

    public void ycx(boolean z) {
        this.uh = z;
    }

    public void ycx(byte[] bArr) {
        this.av = bArr;
    }

    public void ycx(int i2) {
        this.thx = i2;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class ycx implements dy {
        private dy zb;

        public ycx(dy dyVar) {
            this.zb = dyVar;
        }

        @Override // com.bytedance.sdk.component.lud.dy
        public void ycx(final ea eaVar) {
            Bitmap bitmapYcx;
            final ImageView imageView = (ImageView) sya.this.ok.get();
            if (imageView != null && sya.this.ea != 3 && ycx(imageView)) {
                Object objZb = eaVar.zb();
                if (objZb instanceof Bitmap) {
                    final Bitmap bitmap = (Bitmap) eaVar.zb();
                    sya.this.pmi.post(new Runnable() { // from class: com.bytedance.sdk.component.lud.zb.sya.sya.ycx.1
                        @Override // java.lang.Runnable
                        public void run() {
                            imageView.setImageBitmap(bitmap);
                        }
                    });
                } else if (objZb instanceof Drawable) {
                    final Drawable drawable = (Drawable) eaVar.zb();
                    sya.this.pmi.post(new Runnable() { // from class: com.bytedance.sdk.component.lud.zb.sya.sya.ycx.2
                        @Override // java.lang.Runnable
                        public void run() {
                            if (Build.VERSION.SDK_INT >= 28) {
                                Drawable drawable2 = drawable;
                                if (l2c.r(drawable2)) {
                                    l2c.d(drawable2).start();
                                }
                            }
                            imageView.setImageDrawable(drawable);
                        }
                    });
                }
            }
            try {
                if (sya.this.jc != null && (eaVar.zb() instanceof Bitmap) && (bitmapYcx = sya.this.jc.ycx((Bitmap) eaVar.zb())) != null) {
                    eaVar.ycx(bitmapYcx);
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pVw==", "a+8qvA69bsKyT8ZIiQK0bHLjLJIGkGbGhE/FcYUCtC1V6z+iEb1514VY", "VOAegAC/bNST", 620);
            }
            if (sya.this.wie == 5) {
                sya.this.pmi.postAtFrontOfQueue(new Runnable() { // from class: com.bytedance.sdk.component.lud.zb.sya.sya.ycx.3
                    @Override // java.lang.Runnable
                    public void run() {
                        if (ycx.this.zb != null) {
                            ycx.this.zb.ycx(eaVar);
                        }
                    }
                });
                return;
            }
            dy dyVar = this.zb;
            if (dyVar != null) {
                dyVar.ycx(eaVar);
            }
        }

        private boolean ycx(ImageView imageView) {
            Object tag;
            return (imageView == null || (tag = imageView.getTag(1094453505)) == null || !tag.equals(sya.this.sya)) ? false : true;
        }

        @Override // com.bytedance.sdk.component.lud.dy
        public void ycx(final int i2, final String str, final Throwable th) {
            if (sya.this.wie == 5) {
                sya.this.pmi.post(new Runnable() { // from class: com.bytedance.sdk.component.lud.zb.sya.sya.ycx.4
                    @Override // java.lang.Runnable
                    public void run() {
                        if (ycx.this.zb != null) {
                            ycx.this.zb.ycx(i2, str, th);
                        }
                    }
                });
                return;
            }
            dy dyVar = this.zb;
            if (dyVar != null) {
                dyVar.ycx(i2, str, th);
            }
        }
    }
}
