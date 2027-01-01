package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import java.nio.ByteBuffer;
import java.security.MessageDigest;
import java.util.concurrent.locks.Lock;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class y09 extends on0 {
    public static final byte[] c = "com.bumptech.glide.load.resource.bitmap.RoundedCorners".getBytes(ll5.a);
    public final int b;

    public y09(int i2) {
        in7.m("roundingRadius must be greater than 0.", i2 > 0);
        this.b = i2;
    }

    @Override // defpackage.on0
    public final Bitmap a(mn0 mn0Var, Bitmap bitmap, int i2, int i3) {
        Paint paint = xia.a;
        int i4 = this.b;
        in7.m("roundingRadius must be greater than 0.", i4 > 0);
        Bitmap.Config configF = xia.f(bitmap);
        Bitmap bitmapE = xia.e(mn0Var, bitmap);
        Bitmap bitmapG = mn0Var.g(bitmapE.getWidth(), bitmapE.getHeight(), configF);
        bitmapG.setHasAlpha(true);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmapE, tileMode, tileMode);
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setShader(bitmapShader);
        RectF rectF = new RectF(0.0f, 0.0f, bitmapG.getWidth(), bitmapG.getHeight());
        Lock lock = xia.d;
        lock.lock();
        try {
            Canvas canvas = new Canvas(bitmapG);
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            float f = i4;
            canvas.drawRoundRect(rectF, f, f, paint2);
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

    @Override // defpackage.ll5
    public final boolean equals(Object obj) {
        return (obj instanceof y09) && this.b == ((y09) obj).b;
    }

    @Override // defpackage.ll5
    public final int hashCode() {
        return hya.P(-569625254, hya.P(this.b, 17));
    }

    @Override // defpackage.ll5
    public final void updateDiskCacheKey(MessageDigest messageDigest) {
        messageDigest.update(c);
        messageDigest.update(ByteBuffer.allocate(4).putInt(this.b).array());
    }
}
