package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import coil.decode.DataSource;
import java.io.File;
import java.nio.ByteBuffer;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class dn0 implements rk3 {
    public final /* synthetic */ int a;
    public final kh7 b;
    public final Object c;

    public /* synthetic */ dn0(Object obj, kh7 kh7Var, int i2) {
        this.a = i2;
        this.c = obj;
        this.b = kh7Var;
    }

    @Override // defpackage.rk3
    public final Object a(Continuation continuation) {
        int i2 = this.a;
        Object obj = this.c;
        kh7 kh7Var = this.b;
        switch (i2) {
            case 0:
                return new t03(new BitmapDrawable(kh7Var.a.getResources(), (Bitmap) obj), false, DataSource.MEMORY);
            case 1:
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                try {
                    bt0 bt0Var = new bt0();
                    bt0Var.write(byteBuffer);
                    byteBuffer.position(0);
                    Context context = kh7Var.a;
                    Bitmap.Config[] configArr = i.a;
                    File cacheDir = context.getCacheDir();
                    cacheDir.mkdirs();
                    return new qq9(new nq9(bt0Var, cacheDir, null), null, DataSource.MEMORY);
                } catch (Throwable th) {
                    byteBuffer.position(0);
                    throw th;
                }
            default:
                Drawable bitmapDrawable = (Drawable) obj;
                Bitmap.Config[] configArr2 = i.a;
                boolean z = (bitmapDrawable instanceof VectorDrawable) || (bitmapDrawable instanceof x0b);
                if (z) {
                    bitmapDrawable = new BitmapDrawable(kh7Var.a.getResources(), n39.f(bitmapDrawable, kh7Var.b, kh7Var.c, kh7Var.d, kh7Var.e));
                }
                return new t03(bitmapDrawable, z, DataSource.MEMORY);
        }
    }
}
