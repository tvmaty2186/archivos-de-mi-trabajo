package defpackage;

import android.animation.ValueAnimator;
import android.view.View;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class kw7 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ float a;
    public final /* synthetic */ Ref$BooleanRef b;
    public final /* synthetic */ PlayerContainerView2 c;

    public kw7(float f, Ref$BooleanRef ref$BooleanRef, PlayerContainerView2 playerContainerView2) {
        this.a = f;
        this.b = ref$BooleanRef;
        this.c = playerContainerView2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) ij6.g(valueAnimator)).floatValue();
        float f = this.a;
        if ((fFloatValue + f) / f >= 0.5f) {
            Ref$BooleanRef ref$BooleanRef = this.b;
            if (ref$BooleanRef.element) {
                return;
            }
            PlayerContainerView2 playerContainerView2 = this.c;
            View hdExperienceIDLayout = playerContainerView2.getHdExperienceIDLayout();
            if (hdExperienceIDLayout != null) {
                hdExperienceIDLayout.setVisibility(0);
            }
            ref$BooleanRef.element = true;
            playerContainerView2.getActionHandler().sendEmptyMessageDelayed(1028, 2000L);
        }
    }
}
