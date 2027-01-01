package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Matrix;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class yq3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ float d;
    public final /* synthetic */ float e;
    public final /* synthetic */ float f;
    public final /* synthetic */ float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Matrix f4653h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ cr3 f4654i;

    public yq3(cr3 cr3Var, float f, float f2, float f3, float f4, float f5, float f6, float f7, Matrix matrix) {
        this.f4654i = cr3Var;
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = f5;
        this.f = f6;
        this.g = f7;
        this.f4653h = matrix;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        cr3 cr3Var = this.f4654i;
        FloatingActionButton floatingActionButton = cr3Var.u;
        floatingActionButton.setAlpha(ho.b(this.a, this.b, 0.0f, 0.2f, fFloatValue));
        float f = this.c;
        float f2 = this.d;
        floatingActionButton.setScaleX(ho.a(f, f2, fFloatValue));
        floatingActionButton.setScaleY(ho.a(this.e, f2, fFloatValue));
        float f3 = this.f;
        float f4 = this.g;
        cr3Var.o = ho.a(f3, f4, fFloatValue);
        float fA = ho.a(f3, f4, fFloatValue);
        Matrix matrix = this.f4653h;
        cr3Var.a(fA, matrix);
        floatingActionButton.setImageMatrix(matrix);
    }
}
