package defpackage;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class pn implements iw8 {
    public final /* synthetic */ int a;
    public final Object b;

    public pn() {
        this.a = 2;
        this.b = new ds8(5);
    }

    @Override // defpackage.iw8
    public final fw8 a(Object obj, int i2, int i3, ih7 ih7Var) {
        switch (this.a) {
            case 0:
                return qn.a(ImageDecoder.createSource((ByteBuffer) obj), i2, i3, ih7Var);
            case 1:
                return qn.a(ImageDecoder.createSource(hv0.b((InputStream) obj)), i2, i3, ih7Var);
            default:
                return c(zg0.e(obj), i2, i3, ih7Var);
        }
    }

    @Override // defpackage.iw8
    public final boolean b(Object obj, ih7 ih7Var) {
        int i2 = this.a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                return in7.s0(((qn) obj2).a, (ByteBuffer) obj) == ImageHeaderParser$ImageType.ANIMATED_WEBP;
            case 1:
                qn qnVar = (qn) obj2;
                return in7.r0(qnVar.a, (InputStream) obj, qnVar.b) == ImageHeaderParser$ImageType.ANIMATED_WEBP;
            default:
                zg0.e(obj);
                return true;
        }
    }

    public nn0 c(ImageDecoder.Source source, int i2, int i3, ih7 ih7Var) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new ca2(i2, i3, ih7Var));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            bitmapDecodeBitmap.getWidth();
            bitmapDecodeBitmap.getHeight();
        }
        return new nn0((ds8) this.b, bitmapDecodeBitmap);
    }

    public /* synthetic */ pn(qn qnVar, int i2) {
        this.a = i2;
        this.b = qnVar;
    }
}
