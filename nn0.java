package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class nn0 implements fw8, rx4 {
    public final /* synthetic */ int a = 1;
    public final Object b;
    public final Object c;

    public nn0(mn0 mn0Var, Bitmap bitmap) {
        in7.q(bitmap, "Bitmap must not be null");
        this.b = bitmap;
        in7.q(mn0Var, "BitmapPool must not be null");
        this.c = mn0Var;
    }

    public static nn0 b(mn0 mn0Var, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return new nn0(mn0Var, bitmap);
    }

    @Override // defpackage.fw8
    public final Class a() {
        switch (this.a) {
            case 0:
                return Bitmap.class;
            default:
                return BitmapDrawable.class;
        }
    }

    @Override // defpackage.fw8
    public final Object get() {
        switch (this.a) {
            case 0:
                return (Bitmap) this.b;
            default:
                return new BitmapDrawable((Resources) this.b, (Bitmap) ((fw8) this.c).get());
        }
    }

    @Override // defpackage.fw8
    public final int getSize() {
        switch (this.a) {
            case 0:
                return hya.A((Bitmap) this.b);
            default:
                return ((fw8) this.c).getSize();
        }
    }

    @Override // defpackage.rx4
    public final void initialize() {
        switch (this.a) {
            case 0:
                ((Bitmap) this.b).prepareToDraw();
                break;
            default:
                fw8 fw8Var = (fw8) this.c;
                if (fw8Var instanceof rx4) {
                    ((rx4) fw8Var).initialize();
                }
                break;
        }
    }

    @Override // defpackage.fw8
    public final void recycle() {
        switch (this.a) {
            case 0:
                ((mn0) this.c).c((Bitmap) this.b);
                break;
            default:
                ((fw8) this.c).recycle();
                break;
        }
    }

    public nn0(Resources resources, fw8 fw8Var) {
        in7.q(resources, "Argument must not be null");
        this.b = resources;
        in7.q(fw8Var, "Argument must not be null");
        this.c = fw8Var;
    }
}
