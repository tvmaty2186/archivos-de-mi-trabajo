package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Binder;
import android.os.Process;
import android.util.Base64;
import android.view.View;
import com.google.android.gms.internal.measurement.zzr;
import com.google.android.gms.measurement.internal.b;
import com.google.android.gms.measurement.internal.zzbl;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class wv2 implements Callable {
    public final /* synthetic */ int a;
    public Object b;

    public wv2(View view) {
        this.a = 2;
        this.b = new WeakReference(view);
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
            case 0:
                synchronized (((cw2) this.b)) {
                    try {
                        cw2 cw2Var = (cw2) this.b;
                        if (cw2Var.f2575i != null) {
                            cw2Var.Z();
                            if (((cw2) this.b).k()) {
                                ((cw2) this.b).s();
                                ((cw2) this.b).k = 0;
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return null;
            case 1:
                v00 v00Var = (v00) this.b;
                v00Var.d.set(true);
                try {
                    Process.setThreadPriority(10);
                    v00Var.a();
                    Binder.flushPendingCommands();
                    v00Var.c(null);
                    return null;
                } catch (Throwable th2) {
                    try {
                        v00Var.c.set(true);
                        throw th2;
                    } catch (Throwable th3) {
                        v00Var.c(null);
                        throw th3;
                    }
                }
            case 2:
                View view = (View) ((WeakReference) this.b).get();
                if (view == null || view.getWidth() == 0 || view.getHeight() == 0) {
                    return "";
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
                bitmapCreateBitmap.getClass();
                view.draw(new Canvas(bitmapCreateBitmap));
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 10, byteArrayOutputStream);
                String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                strEncodeToString.getClass();
                return strEncodeToString;
            case 3:
                return new zzr(((cec) this.b).l);
            default:
                b bVar = ((pec) this.b).a;
                bVar.e0();
                rfc rfcVar = bVar.f996h;
                b.w(rfcVar);
                rfcVar.I();
                ((oec) rfcVar.b).getClass();
                throw new IllegalStateException("Unexpected call on client side");
        }
    }

    public /* synthetic */ wv2(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    public wv2(pec pecVar, zzbl zzblVar, String str) {
        this.a = 4;
        this.b = pecVar;
    }
}
