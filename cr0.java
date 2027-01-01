package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import android.widget.TextView;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.textfield.TextInputLayout;
import com.newleaf.app.android.victor.view.SwitchButton;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class cr0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ cr0(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                g96 g96Var = ((BottomSheetBehavior) obj).f1008i;
                if (g96Var != null) {
                    g96Var.o(fFloatValue);
                }
                break;
            case 1:
                ((CollapsingToolbarLayout) obj).setScrimAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
                break;
            case 2:
                ((View) obj).invalidate();
                break;
            case 3:
                int iFloatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
                ik3 ik3Var = (ik3) obj;
                ik3Var.c.setAlpha(iFloatValue);
                ik3Var.d.setAlpha(iFloatValue);
                ik3Var.s.invalidate();
                break;
            case 4:
                ((re5) obj).m = valueAnimator.getAnimatedFraction();
                break;
            case 5:
                ((SmartRefreshLayout) obj).y0.v(((Integer) valueAnimator.getAnimatedValue()).intValue(), false);
                break;
            case 6:
                SmartRefreshLayout smartRefreshLayout = ((fo9) obj).b;
                if (smartRefreshLayout.I0 != null && smartRefreshLayout.t0 != null) {
                    smartRefreshLayout.y0.v(((Integer) valueAnimator.getAnimatedValue()).intValue(), true);
                    break;
                }
                break;
            case 7:
                SwitchButton switchButton = (SwitchButton) obj;
                switchButton.f2399i = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                switchButton.invalidate();
                break;
            case 8:
                ((TabLayout) obj).scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
                break;
            case 9:
                ((TextInputLayout) obj).v0.p(((Float) valueAnimator.getAnimatedValue()).floatValue());
                break;
            default:
                float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                TextView textView = (TextView) obj;
                textView.setScaleX(fFloatValue2);
                textView.setScaleY(fFloatValue2);
                break;
        }
    }
}
