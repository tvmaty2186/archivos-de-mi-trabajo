package com.bytedance.sdk.openadsdk.core.ry;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageDecoder;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.bytedance.adsdk.ugeno.core.ea;
import com.bytedance.sdk.component.lud.dy;
import com.bytedance.sdk.component.lud.jc;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.utils.ul;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.utils.yzp;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.l2c;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class zb implements com.bytedance.adsdk.ugeno.zb {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface ycx {
        void ycx(Drawable drawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(final ImageView imageView, byte[] bArr, int i2, int i3) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (Build.VERSION.SDK_INT < 28) {
            zb(imageView, bArr, i2, i3);
            return;
        }
        try {
            final Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(byteBufferWrap));
            if (drawableDecodeDrawable != null) {
                yzp.ycx((Runnable) new com.bytedance.sdk.component.fby.zb.sya("loadAnimatedDrawable") { // from class: com.bytedance.sdk.openadsdk.core.ry.zb.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Drawable drawable = drawableDecodeDrawable;
                        if (l2c.r(drawable)) {
                            l2c.d(drawable).start();
                        }
                        imageView.setImageDrawable(drawableDecodeDrawable);
                    }
                });
            }
        } catch (IOException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDQ==", "cuMskgaQZsaET8Vtnh62IV/rPw==", "V+EskSKyYMqBXtJZqAOhP1rsIZA=", 174);
            htf.sya("ImageLoaderProvider", e.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Drawable zb(byte[] bArr) {
        FileOutputStream fileOutputStream;
        try {
            File fileYcx = ul.ycx(pmi.ycx(), "UGEN_GIF_CACHE", "TT_UGEN_GIF_FILE");
            fileOutputStream = new FileOutputStream(fileYcx);
            try {
                fileOutputStream.write(bArr, 0, bArr.length);
                if (Build.VERSION.SDK_INT >= 28) {
                    Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(ImageDecoder.createSource(fileYcx));
                    try {
                        fileOutputStream.close();
                        return drawableDecodeDrawable;
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDQ==", "cuMskgaQZsaET8Vtnh62IV/rPw==", "V+EskSKyYMqBXt5SgjWyKUzvL5kGnnDhiUbS", 267);
                        return drawableDecodeDrawable;
                    }
                }
                BitmapDrawable bitmapDrawable = new BitmapDrawable(pmi.ycx().getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
                try {
                    fileOutputStream.close();
                    return bitmapDrawable;
                } catch (Throwable th2) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDQ==", "cuMskgaQZsaET8Vtnh62IV/rPw==", "V+EskSKyYMqBXt5SgjWyKUzvL5kGnnDhiUbS", 267);
                    return bitmapDrawable;
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDQ==", "cuMskgaQZsaET8Vtnh62IV/rPw==", "V+EskSKyYMqBXt5SgjWyKUzvL5kGnnDhiUbS", 260);
                    htf.ycx("ImageLoaderProvider", "GifView  getSourceByFile fail : ", th);
                    return null;
                } finally {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th4) {
                            com.bytedance.sdk.openadsdk.oty.sya.ycx(th4, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDQ==", "cuMskgaQZsaET8Vtnh62IV/rPw==", "V+EskSKyYMqBXt5SgjWyKUzvL5kGnnDhiUbS", 267);
                        }
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream = null;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.zb
    public void ycx(ea eaVar, String str, ImageView imageView, int i2, int i3, com.bytedance.adsdk.ugeno.zb.ycx ycxVar) {
        String strYcx = lud.ycx(str);
        jc jcVarSya = com.bytedance.sdk.openadsdk.jc.dj.ycx(strYcx).sya(1);
        ycx(eaVar, jcVarSya, strYcx);
        jcVarSya.ycx(new sya(imageView, this, i2, i3), 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(byte[] bArr, final ImageView imageView) {
        try {
            ycx(bArr, new ycx() { // from class: com.bytedance.sdk.openadsdk.core.ry.zb.3
                @Override // com.bytedance.sdk.openadsdk.core.ry.zb.ycx
                public void ycx(final Drawable drawable) {
                    yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ry.zb.3.1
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
            });
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDQ==", "cuMskgaQZsaET8Vtnh62IV/rPw==", "V+EskSKyYMqBXt5SgjWyKUzvL5kGmmbVoXr+Dtw=", 218);
            htf.sya("ImageLoaderProvider", e.getMessage());
        }
    }

    private void ycx(final byte[] bArr, final ycx ycxVar) {
        yzp.sya((Runnable) new com.bytedance.sdk.component.fby.zb.sya("pag_animation_drawable") { // from class: com.bytedance.sdk.openadsdk.core.ry.zb.4
            @Override // java.lang.Runnable
            public void run() {
                Drawable drawableZb = zb.this.zb(bArr);
                ycx ycxVar2 = ycxVar;
                if (ycxVar2 != null) {
                    ycxVar2.ycx(drawableZb);
                }
            }
        });
    }

    public boolean ycx(byte[] bArr) {
        return com.bytedance.sdk.component.utils.ea.ycx(bArr, 0);
    }

    @Override // com.bytedance.adsdk.ugeno.zb
    public void ycx(ea eaVar, String str, com.bytedance.adsdk.ugeno.zb.ycx ycxVar) {
        zb(eaVar, lud.ycx(str), ycxVar);
    }

    private void ycx(ea eaVar, @NonNull jc jcVar, String str) {
        Map<String, Object> mapZb;
        if (eaVar == null || (mapZb = eaVar.zb()) == null) {
            return;
        }
        Object obj = mapZb.get("image_info");
        if (obj instanceof Map) {
            jcVar.ycx((String) ((Map) obj).get(str));
        }
        String str2 = (String) mapZb.get("cache_dir");
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        jcVar.zb(str2);
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.ry.zb$zb, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class C0110zb implements dy {
        private final WeakReference<com.bytedance.adsdk.ugeno.zb.ycx> ycx;

        public C0110zb(com.bytedance.adsdk.ugeno.zb.ycx ycxVar) {
            this.ycx = new WeakReference<>(ycxVar);
        }

        @Override // com.bytedance.sdk.component.lud.dy
        public void ycx(com.bytedance.sdk.component.lud.ea eaVar) {
            com.bytedance.adsdk.ugeno.zb.ycx ycxVar = this.ycx.get();
            if (eaVar == null) {
                if (ycxVar != null) {
                    ycxVar.ycx(null);
                }
            } else if (ycxVar != null) {
                Object objZb = eaVar.zb();
                if (objZb instanceof Bitmap) {
                    ycxVar.ycx((Bitmap) objZb);
                    return;
                }
                if (eaVar.zb() instanceof byte[]) {
                    try {
                        ycxVar.ycx(BitmapFactory.decodeByteArray((byte[]) eaVar.zb(), 0, ((byte[]) eaVar.zb()).length));
                        return;
                    } catch (Throwable th) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDQ==", "cuMskgaQZsaET8Vtnh62IV/rP9EqsWjAhWbYXIgjpTtO4jk=", "VOAegAC/bNST", Sdk.SDKError.Reason.GENERATE_JSON_DATA_ERROR_VALUE);
                    }
                }
                ycxVar.ycx(null);
            }
        }

        @Override // com.bytedance.sdk.component.lud.dy
        public void ycx(int i2, String str, Throwable th) {
            com.bytedance.adsdk.ugeno.zb.ycx ycxVar = this.ycx.get();
            if (ycxVar != null) {
                ycxVar.ycx(null);
            }
        }
    }

    private void zb(final ImageView imageView, byte[] bArr, int i2, int i3) {
        final Bitmap bitmapYcx = new com.bytedance.sdk.component.lud.zb.sya.zb.zb(i2, i3, imageView.getScaleType(), Bitmap.Config.ARGB_4444, i2, i3).ycx(bArr, new com.bytedance.sdk.component.lud.zb.sya.lt(pmi.ycx(), new com.bytedance.sdk.component.lud.zb.sya.lud.ycx().ycx(com.bytedance.sdk.openadsdk.jc.dj.zb()).ycx()));
        if (bitmapYcx != null) {
            yzp.ycx((Runnable) new com.bytedance.sdk.component.fby.zb.sya("loadStaticImage") { // from class: com.bytedance.sdk.openadsdk.core.ry.zb.2
                @Override // java.lang.Runnable
                public void run() {
                    imageView.setImageBitmap(bitmapYcx);
                }
            });
        }
    }

    public void zb(ea eaVar, String str, com.bytedance.adsdk.ugeno.zb.ycx ycxVar) {
        jc jcVarSya = com.bytedance.sdk.openadsdk.jc.dj.ycx(str).sya(2);
        ycx(eaVar, jcVarSya, str);
        jcVarSya.ycx(new C0110zb(ycxVar), 4);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class sya implements dy {
        private final int dj;
        private final int sya;
        private final WeakReference<ImageView> ycx;
        private final zb zb;

        public sya(ImageView imageView, zb zbVar, int i2, int i3) {
            this.ycx = new WeakReference<>(imageView);
            this.zb = zbVar;
            this.sya = i2;
            this.dj = i3;
        }

        @Override // com.bytedance.sdk.component.lud.dy
        public void ycx(com.bytedance.sdk.component.lud.ea eaVar) {
            try {
                final ImageView imageView = this.ycx.get();
                if (imageView == null) {
                    return;
                }
                final Object objZb = eaVar.zb();
                if (objZb instanceof Drawable) {
                    yzp.ycx((Runnable) new com.bytedance.sdk.component.fby.zb.sya("load_draw_img") { // from class: com.bytedance.sdk.openadsdk.core.ry.zb.sya.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (Build.VERSION.SDK_INT >= 28) {
                                Object obj = objZb;
                                if (l2c.r(obj)) {
                                    l2c.d(obj).start();
                                }
                            }
                            imageView.setImageDrawable((Drawable) objZb);
                        }
                    });
                    return;
                }
                if (!(objZb instanceof byte[])) {
                    if (objZb instanceof Bitmap) {
                        yzp.ycx((Runnable) new com.bytedance.sdk.component.fby.zb.sya("ug_load_bitmap") { // from class: com.bytedance.sdk.openadsdk.core.ry.zb.sya.3
                            @Override // java.lang.Runnable
                            public void run() {
                                imageView.setImageBitmap((Bitmap) objZb);
                            }
                        });
                        return;
                    }
                    return;
                }
                if (eaVar.lud()) {
                    int i2 = Build.VERSION.SDK_INT;
                    zb zbVar = this.zb;
                    if (i2 <= 30) {
                        zbVar.ycx((byte[]) objZb, imageView);
                        return;
                    } else {
                        zbVar.ycx(imageView, (byte[]) objZb, this.sya, this.dj);
                        return;
                    }
                }
                if (this.zb.ycx((byte[]) objZb)) {
                    this.zb.ycx(imageView, (byte[]) objZb, this.sya, this.dj);
                    return;
                }
                final Bitmap bitmapYcx = new com.bytedance.sdk.component.lud.zb.sya.zb.zb(this.sya, this.dj, imageView.getScaleType(), Bitmap.Config.RGB_565, this.sya, this.dj).ycx((byte[]) objZb, new com.bytedance.sdk.component.lud.zb.sya.lt(pmi.ycx(), new com.bytedance.sdk.component.lud.zb.sya.lud.ycx().ycx(com.bytedance.sdk.openadsdk.jc.dj.zb()).ycx()));
                if (bitmapYcx != null) {
                    yzp.ycx((Runnable) new com.bytedance.sdk.component.fby.zb.sya("load_static_img") { // from class: com.bytedance.sdk.openadsdk.core.ry.zb.sya.2
                        @Override // java.lang.Runnable
                        public void run() {
                            imageView.setImageBitmap(bitmapYcx);
                        }
                    });
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+yqQDQ==", "cuMskgaQZsaET8Vtnh62IV/rP9EqsWjAhWbYXIgUsgRS/TmQDbl77o1a2w==", "VOAegAC/bNST", 145);
                htf.sya("ImageLoaderProvider", th.getMessage());
            }
        }

        @Override // com.bytedance.sdk.component.lud.dy
        public void ycx(int i2, String str, Throwable th) {
        }
    }
}
