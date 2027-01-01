package defpackage;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class zj3 implements wn {
    public float a;

    @Override // defpackage.wn
    public final boolean a() {
        return true;
    }

    @Override // defpackage.wn
    public final void b(View view) {
        view.getClass();
        this.a = view.getAlpha();
    }

    @Override // defpackage.wn
    public final boolean c() {
        return false;
    }

    @Override // defpackage.wn
    public final void d(View view) {
        view.setAlpha(this.a);
    }

    @Override // defpackage.wn
    public final Animator e(View view, boolean z) {
        view.getClass();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, z ? this.a : 0.0f);
        objectAnimatorOfFloat.getClass();
        return objectAnimatorOfFloat;
    }

    @Override // defpackage.wn
    public final void f(View view, boolean z) {
        view.getClass();
        view.setAlpha(z ? 0.0f : this.a);
    }
}
