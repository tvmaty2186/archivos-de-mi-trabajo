package defpackage;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.os.Handler;
import android.os.Looper;
import android.text.TextPaint;
import android.view.Choreographer;
import androidx.compose.ui.platform.e;
import j$.util.DesugarTimeZone;
import java.nio.ByteBuffer;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class jm extends ThreadLocal {
    public final /* synthetic */ int a;

    public /* synthetic */ jm(int i2) {
        this.a = i2;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.a) {
            case 0:
                Choreographer choreographer = Choreographer.getInstance();
                choreographer.getClass();
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper == null) {
                    j2b.h("no Looper on this thread");
                    return null;
                }
                Handler handlerW = xz8.w(looperMyLooper);
                handlerW.getClass();
                e eVar = new e(choreographer, handlerW);
                return eVar.plus(eVar.k);
            case 1:
                jm jmVar = u32.a;
                return ByteBuffer.allocate(16384);
            case 2:
                jm jmVar2 = nw4.a;
                Locale locale = Locale.ROOT;
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", locale);
                simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
                simpleDateFormat.setLenient(false);
                SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", locale);
                simpleDateFormat2.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
                simpleDateFormat2.setLenient(false);
                return new SimpleDateFormat[]{simpleDateFormat, simpleDateFormat2};
            case 3:
                return new char[1024];
            case 4:
                return new d6a();
            case 5:
                return new TextPaint(1);
            case 6:
                return new double[16];
            case 7:
                return new PathMeasure();
            case 8:
                return new Path();
            case 9:
                return new Path();
            case 10:
                return new float[4];
            default:
                return Boolean.FALSE;
        }
    }
}
