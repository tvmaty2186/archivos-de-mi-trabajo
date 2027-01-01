package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import androidx.appcompat.widget.ActionMenuView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ck3 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final View b;
    public final View c;
    public final Object d;

    public ck3(ActionMenuView actionMenuView, ActionMenuView actionMenuView2) {
        this.a = 0;
        this.b = actionMenuView;
        this.c = actionMenuView2;
        this.d = new float[2];
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.a;
        View view = this.c;
        View view2 = this.b;
        Object obj = this.d;
        switch (i2) {
            case 0:
                float[] fArr = (float[]) obj;
                jx6.d(fArr, ((Float) valueAnimator.getAnimatedValue()).floatValue());
                if (view2 != null) {
                    view2.setAlpha(fArr[0]);
                }
                if (view != null) {
                    view.setAlpha(fArr[1]);
                }
                break;
            default:
                ((l6a) obj).c(view2, view, valueAnimator.getAnimatedFraction());
                break;
        }
    }

    public ck3(l6a l6aVar, View view, View view2) {
        this.a = 1;
        this.d = l6aVar;
        this.b = view;
        this.c = view2;
    }
}
