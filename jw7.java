package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewStub;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.util.ValueAnimatorSet$PlayMode;
import com.newleaf.app.android.victor.util.p;
import java.util.Map;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class jw7 implements View.OnLayoutChangeListener {
    public final /* synthetic */ View a;
    public final /* synthetic */ float b;
    public final /* synthetic */ PlayerContainerView2 c;

    public jw7(View view, float f, PlayerContainerView2 playerContainerView2) {
        this.a = view;
        this.b = f;
        this.c = playerContainerView2;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        view.removeOnLayoutChangeListener(this);
        View view2 = this.a;
        view2.bringToFront();
        float f = this.b;
        float f2 = -f;
        view2.setTranslationX(f2);
        view2.setAlpha(0.0f);
        PlayerContainerView2 playerContainerView2 = this.c;
        if (playerContainerView2.getHdExperienceIDLayout() == null) {
            ViewStub viewStub = (ViewStub) playerContainerView2.getMBinding().E.a;
            playerContainerView2.setHdExperienceIDLayout(viewStub != null ? viewStub.inflate() : null);
        }
        View hdExperienceIDLayout = playerContainerView2.getHdExperienceIDLayout();
        TextView textView = hdExperienceIDLayout != null ? (TextView) hdExperienceIDLayout.findViewById(R.id.hd_experience) : null;
        View hdExperienceIDLayout2 = playerContainerView2.getHdExperienceIDLayout();
        TextView textView2 = hdExperienceIDLayout2 != null ? (TextView) hdExperienceIDLayout2.findViewById(R.id.hd_experience_su) : null;
        View hdExperienceIDLayout3 = playerContainerView2.getHdExperienceIDLayout();
        if (hdExperienceIDLayout3 != null) {
            hdExperienceIDLayout3.setVisibility(4);
        }
        if (ji1.x()) {
            if (textView2 != null) {
                textView2.setText("1080P HD");
            }
            if (textView2 != null) {
                textView2.setTextSize(2, 36.0f);
            }
            if (textView != null) {
                textView.setText(ji1.o(R.string.hd_switch_su));
            }
            if (textView != null) {
                textView.setTextSize(2, 18.0f);
            }
        }
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view2, "translationX", f2, 0.0f);
        objectAnimatorOfFloat.setDuration(667L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 0.4f);
        objectAnimatorOfFloat2.setDuration(200L);
        objectAnimatorOfFloat.addUpdateListener(new kw7(f, ref$BooleanRef, playerContainerView2));
        Map map = y94.a;
        if (y94.b()) {
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
            animatorSet.addListener(new d96(1, view2));
            gf8.f(animatorSet, null, 3);
            return;
        }
        p pVar = new p();
        pVar.a(objectAnimatorOfFloat);
        pVar.a(objectAnimatorOfFloat2);
        pVar.f2330i = new xr2(view2, 29);
        pVar.f(ValueAnimatorSet$PlayMode.TOGETHER);
        pVar.g();
    }
}
