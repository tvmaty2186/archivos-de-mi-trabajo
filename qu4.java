package defpackage;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class qu4 implements e92, r7a {
    public boolean a;
    public final ImageView b;

    public qu4(ImageView imageView) {
        this.b = imageView;
    }

    @Override // defpackage.r7a
    public final void a(Drawable drawable) {
        e(drawable);
    }

    @Override // defpackage.r7a
    public final void b(Drawable drawable) {
        e(drawable);
    }

    public final void c() {
        Object drawable = this.b.getDrawable();
        Animatable animatable = drawable instanceof Animatable ? (Animatable) drawable : null;
        if (animatable == null) {
            return;
        }
        if (this.a) {
            animatable.start();
        } else {
            animatable.stop();
        }
    }

    @Override // defpackage.r7a
    public final void d(Drawable drawable) {
        e(drawable);
    }

    public final void e(Drawable drawable) {
        ImageView imageView = this.b;
        Object drawable2 = imageView.getDrawable();
        Animatable animatable = drawable2 instanceof Animatable ? (Animatable) drawable2 : null;
        if (animatable != null) {
            animatable.stop();
        }
        imageView.setImageDrawable(drawable);
        c();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qu4) {
            return this.b.equals(((qu4) obj).b);
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    @Override // defpackage.e92
    public final void onStart(ds5 ds5Var) {
        this.a = true;
        c();
    }

    @Override // defpackage.e92
    public final void onStop(ds5 ds5Var) {
        this.a = false;
        c();
    }
}
