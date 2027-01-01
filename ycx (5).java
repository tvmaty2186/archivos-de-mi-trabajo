package com.bytedance.sdk.openadsdk.zb;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.ul;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.yzp;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ycx {
    private static final AtomicBoolean ycx = new AtomicBoolean(false);

    private static long dj() {
        try {
            String strUl = oby.ul();
            if (TextUtils.isEmpty(strUl)) {
                return -1L;
            }
            return Long.parseLong(strUl);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4gYsyNY7y6dBg==", "ev49vACzZ+OJWdx+jRKoLQ==", "WPs/hwayffGFWMRUgx+DJ1/r", 114);
            return -1L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean sya(int i2) {
        File fileYcx;
        Bitmap bitmapCreateBitmap;
        Context contextYcx = pmi.ycx();
        if (contextYcx == null || (fileYcx = ul.ycx(contextYcx, "tt_ad/app_icon")) == null) {
            return false;
        }
        if (!fileYcx.exists() && !fileYcx.mkdirs()) {
            return false;
        }
        File file = new File(fileYcx, "app_icon.webp");
        File file2 = new File(fileYcx, "app_icon.webp.tmp");
        FileOutputStream fileOutputStream = null;
        try {
            Drawable drawable = contextYcx.getDrawable(i2);
            if (drawable == null) {
                ycx((Closeable) null);
                return false;
            }
            int iZb = dc.zb(contextYcx, 24.0f);
            if (iZb <= 0) {
                ycx((Closeable) null);
                return false;
            }
            bitmapCreateBitmap = Bitmap.createBitmap(iZb, iZb, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, iZb, iZb);
            drawable.draw(canvas);
            file2.delete();
            FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
            try {
                if (Build.VERSION.SDK_INT >= 30) {
                    bitmapCreateBitmap.compress(Bitmap.CompressFormat.WEBP_LOSSLESS, 100, fileOutputStream2);
                } else {
                    bitmapCreateBitmap.compress(Bitmap.CompressFormat.WEBP, 100, fileOutputStream2);
                }
                fileOutputStream2.flush();
                ycx(fileOutputStream2);
                file.delete();
                if (file2.renameTo(file)) {
                    ycx((Closeable) null);
                    if (bitmapCreateBitmap == null || bitmapCreateBitmap.isRecycled()) {
                        return true;
                    }
                    bitmapCreateBitmap.recycle();
                    return true;
                }
                file2.delete();
                ycx((Closeable) null);
                if (bitmapCreateBitmap != null && !bitmapCreateBitmap.isRecycled()) {
                    bitmapCreateBitmap.recycle();
                }
                return false;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
            }
        } catch (Throwable th2) {
            th = th2;
            bitmapCreateBitmap = null;
        }
        try {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4gYsyNY7y6dBg==", "ev49vACzZ+OJWdx+jRKoLQ==", "TPwkgQY=", 167);
            th.getMessage();
            file2.delete();
            return false;
        } finally {
            ycx(fileOutputStream);
            if (bitmapCreateBitmap != null && !bitmapCreateBitmap.isRecycled()) {
                bitmapCreateBitmap.recycle();
            }
        }
    }

    public static void ycx(final int i2) {
        if (i2 != 0 && ycx.compareAndSet(false, true)) {
            final long jDj = dj();
            long jYcx = com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_global_file", "app_icon_cached_version_code", -1L);
            int iYcx = com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_global_file", "app_icon_cached_icon_id", 0);
            if (jYcx == jDj && iYcx == i2) {
                return;
            }
            try {
                yzp.sya(new Runnable() { // from class: com.bytedance.sdk.openadsdk.zb.ycx.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (ycx.sya(i2)) {
                            com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_global_file", "app_icon_cached_version_code", Long.valueOf(jDj));
                            com.bytedance.sdk.openadsdk.uh.dj.ycx.ycx("sp_global_file", "app_icon_cached_icon_id", Integer.valueOf(i2));
                        }
                    }
                });
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4gYsyNY7y6dBg==", "ev49vACzZ+OJWdx+jRKoLQ==", "S/wohQKubA==", 73);
                th.getMessage();
            }
        }
    }

    public static InputStream zb() {
        File fileSya = sya();
        if (fileSya != null && fileSya.exists() && fileSya.length() > 0) {
            try {
                return new FileInputStream(fileSya);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4gYsyNY7y6dBg==", "ev49vACzZ+OJWdx+jRKoLQ==", "VP4omyq/ZsmzXsVYjRw=", 93);
                th.getMessage();
            }
        }
        return null;
    }

    public static boolean ycx() {
        File fileSya = sya();
        return fileSya != null && fileSya.exists() && fileSya.length() > 0;
    }

    private static void ycx(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4gYsyNY7y6dBg==", "ev49vACzZ+OJWdx+jRKoLQ==", "WOIihgaNfM6FXttE", 185);
        }
    }

    private static File sya() {
        File fileYcx;
        Context contextYcx = pmi.ycx();
        if (contextYcx == null || (fileYcx = ul.ycx(contextYcx, "tt_ad/app_icon")) == null) {
            return null;
        }
        return new File(fileYcx, "app_icon.webp");
    }
}
