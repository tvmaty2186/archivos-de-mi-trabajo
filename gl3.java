package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class gl3 implements iw8 {
    public final /* synthetic */ int a;

    public /* synthetic */ gl3(int i2) {
        this.a = i2;
    }

    @Override // defpackage.iw8
    public final fw8 a(Object obj, int i2, int i3, ih7 ih7Var) {
        switch (this.a) {
            case 0:
                return new ew0((File) obj);
            case 1:
                return new ew0((Bitmap) obj);
            default:
                Drawable drawable = (Drawable) obj;
                if (drawable != null) {
                    return new r84(drawable, 1);
                }
                return null;
        }
    }

    @Override // defpackage.iw8
    public final /* bridge */ /* synthetic */ boolean b(Object obj, ih7 ih7Var) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
            default:
                break;
        }
        return true;
    }
}
