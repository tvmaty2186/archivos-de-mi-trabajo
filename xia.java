package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.HashSet;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class xia {
    public static final Paint a = new Paint(6);
    public static final Paint b = new Paint(7);
    public static final Paint c;
    public static final Lock d;

    static {
        d = new HashSet(Arrays.asList("XT1085", "XT1092", "XT1093", "XT1094", "XT1095", "XT1096", "XT1097", "XT1098", "XT1031", "XT1028", "XT937C", "XT1032", "XT1008", "XT1033", "XT1035", "XT1034", "XT939G", "XT1039", "XT1040", "XT1042", "XT1045", "XT1063", "XT1064", "XT1068", "XT1069", "XT1072", "XT1077", "XT1078", "XT1079")).contains(Build.MODEL) ? new ReentrantLock() : new wia();
        Paint paint = new Paint(7);
        c = paint;
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
    }

    public static void a(Bitmap bitmap, Bitmap bitmap2, Matrix matrix) {
        Lock lock = d;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmap2);
            canvas.drawBitmap(bitmap, matrix, a);
            canvas.setBitmap(null);
        } finally {
            lock.unlock();
        }
    }

    public static Bitmap b(mn0 mn0Var, Bitmap bitmap, int i2, int i3) {
        float width;
        float fB;
        if (bitmap.getWidth() == i2 && bitmap.getHeight() == i3) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float fB2 = 0.0f;
        if (bitmap.getWidth() * i3 > bitmap.getHeight() * i2) {
            width = i3 / bitmap.getHeight();
            fB2 = ij6.b(bitmap.getWidth(), width, i2, 0.5f);
            fB = 0.0f;
        } else {
            width = i2 / bitmap.getWidth();
            fB = ij6.b(bitmap.getHeight(), width, i3, 0.5f);
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (fB2 + 0.5f), (int) (fB + 0.5f));
        Bitmap bitmapG = mn0Var.g(i2, i3, bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
        bitmapG.setHasAlpha(bitmap.hasAlpha());
        a(bitmap, bitmapG, matrix);
        return bitmapG;
    }

    public static Bitmap c(mn0 mn0Var, Bitmap bitmap, int i2, int i3) {
        int iMin = Math.min(i2, i3);
        float f = iMin;
        float f2 = f / 2.0f;
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        float fMax = Math.max(f / width, f / height);
        float f3 = width * fMax;
        float f4 = fMax * height;
        float f5 = (f - f3) / 2.0f;
        float f6 = (f - f4) / 2.0f;
        RectF rectF = new RectF(f5, f6, f3 + f5, f4 + f6);
        Bitmap bitmapE = e(mn0Var, bitmap);
        Bitmap bitmapG = mn0Var.g(iMin, iMin, f(bitmap));
        bitmapG.setHasAlpha(true);
        Lock lock = d;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapG);
            canvas.drawCircle(f2, f2, f2, b);
            canvas.drawBitmap(bitmapE, (Rect) null, rectF, c);
            canvas.setBitmap(null);
            lock.unlock();
            if (!bitmapE.equals(bitmap)) {
                mn0Var.c(bitmapE);
            }
            return bitmapG;
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    public static Bitmap d(mn0 mn0Var, Bitmap bitmap, int i2, int i3) {
        if (bitmap.getWidth() != i2 || bitmap.getHeight() != i3) {
            float fMin = Math.min(i2 / bitmap.getWidth(), i3 / bitmap.getHeight());
            int iRound = Math.round(bitmap.getWidth() * fMin);
            int iRound2 = Math.round(bitmap.getHeight() * fMin);
            if (bitmap.getWidth() != iRound || bitmap.getHeight() != iRound2) {
                Bitmap bitmapG = mn0Var.g((int) (bitmap.getWidth() * fMin), (int) (bitmap.getHeight() * fMin), bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
                bitmapG.setHasAlpha(bitmap.hasAlpha());
                if (Log.isLoggable("TransformationUtils", 2)) {
                    bitmap.getWidth();
                    bitmap.getHeight();
                    bitmapG.getWidth();
                    bitmapG.getHeight();
                }
                Matrix matrix = new Matrix();
                matrix.setScale(fMin, fMin);
                a(bitmap, bitmapG, matrix);
                return bitmapG;
            }
        }
        return bitmap;
    }

    public static Bitmap e(mn0 mn0Var, Bitmap bitmap) {
        Bitmap.Config configF = f(bitmap);
        if (configF.equals(bitmap.getConfig())) {
            return bitmap;
        }
        Bitmap bitmapG = mn0Var.g(bitmap.getWidth(), bitmap.getHeight(), configF);
        new Canvas(bitmapG).drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        return bitmapG;
    }

    public static Bitmap.Config f(Bitmap bitmap) {
        if (Build.VERSION.SDK_INT >= 26) {
            Bitmap.Config config = Bitmap.Config.RGBA_F16;
            if (config.equals(bitmap.getConfig())) {
                return config;
            }
        }
        return Bitmap.Config.ARGB_8888;
    }
}
