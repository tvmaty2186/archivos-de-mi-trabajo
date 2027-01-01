package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import com.facebook.imagepipeline.nativecode.Bitmaps;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ng0 implements c48 {
    public static final Bitmap.Config a = Bitmap.Config.ARGB_8888;
    public static Method b;

    @Override // defpackage.c48
    public u62 a(Bitmap bitmap, pz pzVar) {
        Bitmap.Config config = bitmap.getConfig();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (config == null) {
            config = a;
        }
        u62 u62VarU = pzVar.U(width, height, config);
        try {
            d((Bitmap) u62VarU.r(), bitmap);
            return u62VarU.clone();
        } finally {
            u62VarU.close();
        }
    }

    @Override // defpackage.c48
    public px0 b() {
        return null;
    }

    public final void d(Bitmap bitmap, Bitmap bitmap2) {
        if (bitmap.getConfig() == bitmap2.getConfig()) {
            try {
                if (b == null) {
                    int i2 = Bitmaps.a;
                    b = Bitmaps.class.getDeclaredMethod("copyBitmap", Bitmap.class, Bitmap.class);
                }
                b.invoke(null, bitmap, bitmap2);
            } catch (ClassNotFoundException e) {
                x7c.o("Wrong Native code setup, reflection failed.", e);
                return;
            } catch (IllegalAccessException e2) {
                x7c.o("Wrong Native code setup, reflection failed.", e2);
                return;
            } catch (NoSuchMethodException e3) {
                x7c.o("Wrong Native code setup, reflection failed.", e3);
                return;
            } catch (InvocationTargetException e4) {
                x7c.o("Wrong Native code setup, reflection failed.", e4);
                return;
            }
        } else {
            new Canvas(bitmap).drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
        }
        c(bitmap);
    }

    @Override // defpackage.c48
    public final String getName() {
        return "Unknown postprocessor";
    }

    public void c(Bitmap bitmap) {
    }
}
