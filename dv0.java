package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.a;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class dv0 implements iw8 {
    public static final kl4 f = new kl4(5);
    public static final oz6 g = new oz6(12);
    public final Context a;
    public final ArrayList b;
    public final b72 e;
    public final kl4 d = f;
    public final oz6 c = g;

    public dv0(Context context, ArrayList arrayList, mn0 mn0Var, a36 a36Var) {
        this.a = context.getApplicationContext();
        this.b = arrayList;
        this.e = new b72(17, mn0Var, a36Var);
    }

    @Override // defpackage.iw8
    public final fw8 a(Object obj, int i2, int i3, ih7 ih7Var) {
        y84 y84Var;
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        oz6 oz6Var = this.c;
        synchronized (oz6Var) {
            try {
                y84 y84Var2 = (y84) ((ArrayDeque) oz6Var.b).poll();
                if (y84Var2 == null) {
                    y84Var2 = new y84();
                }
                y84Var = y84Var2;
                y84Var.b = null;
                Arrays.fill(y84Var.a, (byte) 0);
                y84Var.c = new x84();
                y84Var.d = 0;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                y84Var.b = byteBufferAsReadOnlyBuffer;
                byteBufferAsReadOnlyBuffer.position(0);
                y84Var.b.order(ByteOrder.LITTLE_ENDIAN);
            } catch (Throwable th) {
                throw th;
            }
        }
        try {
            return c(byteBuffer, i2, i3, y84Var, ih7Var);
        } finally {
            this.c.D(y84Var);
        }
    }

    @Override // defpackage.iw8
    public final boolean b(Object obj, ih7 ih7Var) {
        return !((Boolean) ih7Var.a(z84.b)).booleanValue() && in7.s0(this.b, (ByteBuffer) obj) == ImageHeaderParser$ImageType.GIF;
    }

    public final r84 c(ByteBuffer byteBuffer, int i2, int i3, y84 y84Var, ih7 ih7Var) {
        boolean zIsLoggable;
        int i4 = sy5.a;
        SystemClock.elapsedRealtimeNanos();
        try {
            x84 x84VarB = y84Var.b();
            if (x84VarB.c > 0 && x84VarB.b == 0) {
                Bitmap.Config config = ih7Var.a(z84.a) == DecodeFormat.PREFER_RGB_565 ? Bitmap.Config.RGB_565 : Bitmap.Config.ARGB_8888;
                int iMin = Math.min(x84VarB.g / i3, x84VarB.f / i2);
                int iMax = Math.max(1, iMin == 0 ? 0 : Integer.highestOneBit(iMin));
                kl4 kl4Var = this.d;
                b72 b72Var = this.e;
                kl4Var.getClass();
                au9 au9Var = new au9(b72Var, x84VarB, byteBuffer, iMax);
                au9Var.c(config);
                au9Var.k = (au9Var.k + 1) % au9Var.l.c;
                Bitmap bitmapB = au9Var.b();
                if (bitmapB != null) {
                    return new r84(new q84(new kn(new w84(a.b(this.a), au9Var, i2, i3, bitmapB), 2)), 0);
                }
                if (zIsLoggable) {
                    return null;
                }
            }
            return null;
        } finally {
            if (Log.isLoggable("BufferGifDecoder", 2)) {
                SystemClock.elapsedRealtimeNanos();
            }
        }
    }
}
