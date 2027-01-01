package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class qsb implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ xsb a;
    public final /* synthetic */ ktb b;
    public final /* synthetic */ ktb c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public qsb(xsb xsbVar, ktb ktbVar, ktb ktbVar2, int i2, View view) {
        this.a = xsbVar;
        this.b = ktbVar;
        this.c = ktbVar2;
        this.d = i2;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        xsb xsbVar = this.a;
        wsb wsbVar = xsbVar.a;
        wsbVar.d(animatedFraction);
        float fB = wsbVar.b();
        PathInterpolator pathInterpolator = ssb.e;
        int i2 = Build.VERSION.SDK_INT;
        ktb ktbVar = this.b;
        ctb btbVar = i2 >= 30 ? new btb(ktbVar) : i2 >= 29 ? new atb(ktbVar) : new zsb(ktbVar);
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            int i4 = this.d & i3;
            itb itbVar = ktbVar.a;
            if (i4 == 0) {
                btbVar.c(i3, itbVar.f(i3));
            } else {
                wy4 wy4VarF = itbVar.f(i3);
                wy4 wy4VarF2 = this.c.a.f(i3);
                float f = 1.0f - fB;
                btbVar.c(i3, ktb.e(wy4VarF, (int) (((double) ((wy4VarF.a - wy4VarF2.a) * f)) + 0.5d), (int) (((double) ((wy4VarF.b - wy4VarF2.b) * f)) + 0.5d), (int) (((double) ((wy4VarF.c - wy4VarF2.c) * f)) + 0.5d), (int) (((double) ((wy4VarF.d - wy4VarF2.d) * f)) + 0.5d)));
            }
        }
        ssb.g(this.e, btbVar.b(), Collections.singletonList(xsbVar));
    }
}
