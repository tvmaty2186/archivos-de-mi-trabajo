package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.newleaf.app.android.victor.R;
import com.tapjoy.TJAdUnitConstants;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zg3 extends nf0 {
    public final ch3 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f4734h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ExtendedFloatingActionButton f4735i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zg3(ExtendedFloatingActionButton extendedFloatingActionButton, h9c h9cVar, ch3 ch3Var, boolean z) {
        super(extendedFloatingActionButton, h9cVar);
        this.f4735i = extendedFloatingActionButton;
        this.g = ch3Var;
        this.f4734h = z;
    }

    @Override // defpackage.nf0
    public final AnimatorSet a() {
        wn6 wn6Var = (wn6) this.f;
        if (wn6Var == null) {
            if (((wn6) this.e) == null) {
                this.e = wn6.b(c(), (Context) this.a);
            }
            wn6Var = (wn6) this.e;
            wn6Var.getClass();
        }
        boolean zG = wn6Var.g(TJAdUnitConstants.String.WIDTH);
        ch3 ch3Var = this.g;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f4735i;
        if (zG) {
            PropertyValuesHolder[] propertyValuesHolderArrE = wn6Var.e(TJAdUnitConstants.String.WIDTH);
            propertyValuesHolderArrE[0].setFloatValues(extendedFloatingActionButton.getWidth(), ch3Var.getWidth());
            wn6Var.h(TJAdUnitConstants.String.WIDTH, propertyValuesHolderArrE);
        }
        if (wn6Var.g(TJAdUnitConstants.String.HEIGHT)) {
            PropertyValuesHolder[] propertyValuesHolderArrE2 = wn6Var.e(TJAdUnitConstants.String.HEIGHT);
            propertyValuesHolderArrE2[0].setFloatValues(extendedFloatingActionButton.getHeight(), ch3Var.getHeight());
            wn6Var.h(TJAdUnitConstants.String.HEIGHT, propertyValuesHolderArrE2);
        }
        if (wn6Var.g("paddingStart")) {
            PropertyValuesHolder[] propertyValuesHolderArrE3 = wn6Var.e("paddingStart");
            PropertyValuesHolder propertyValuesHolder = propertyValuesHolderArrE3[0];
            WeakHashMap weakHashMap = d7b.a;
            propertyValuesHolder.setFloatValues(extendedFloatingActionButton.getPaddingStart(), ch3Var.getPaddingStart());
            wn6Var.h("paddingStart", propertyValuesHolderArrE3);
        }
        if (wn6Var.g("paddingEnd")) {
            PropertyValuesHolder[] propertyValuesHolderArrE4 = wn6Var.e("paddingEnd");
            PropertyValuesHolder propertyValuesHolder2 = propertyValuesHolderArrE4[0];
            WeakHashMap weakHashMap2 = d7b.a;
            propertyValuesHolder2.setFloatValues(extendedFloatingActionButton.getPaddingEnd(), ch3Var.getPaddingEnd());
            wn6Var.h("paddingEnd", propertyValuesHolderArrE4);
        }
        if (wn6Var.g("labelOpacity")) {
            PropertyValuesHolder[] propertyValuesHolderArrE5 = wn6Var.e("labelOpacity");
            boolean z = this.f4734h;
            propertyValuesHolderArrE5[0].setFloatValues(z ? 0.0f : 1.0f, z ? 1.0f : 0.0f);
            wn6Var.h("labelOpacity", propertyValuesHolderArrE5);
        }
        return b(wn6Var);
    }

    @Override // defpackage.nf0
    public final int c() {
        return this.f4734h ? R.animator.mtrl_extended_fab_change_size_expand_motion_spec : R.animator.mtrl_extended_fab_change_size_collapse_motion_spec;
    }

    @Override // defpackage.nf0
    public final void e() {
        ((h9c) this.d).b = null;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f4735i;
        extendedFloatingActionButton.D = false;
        extendedFloatingActionButton.setHorizontallyScrolling(false);
        ViewGroup.LayoutParams layoutParams = extendedFloatingActionButton.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        ch3 ch3Var = this.g;
        layoutParams.width = ch3Var.getLayoutParams().width;
        layoutParams.height = ch3Var.getLayoutParams().height;
    }

    @Override // defpackage.nf0
    public final void f(Animator animator) {
        h9c h9cVar = (h9c) this.d;
        Animator animator2 = (Animator) h9cVar.b;
        if (animator2 != null) {
            animator2.cancel();
        }
        h9cVar.b = animator;
        boolean z = this.f4734h;
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f4735i;
        extendedFloatingActionButton.C = z;
        extendedFloatingActionButton.D = true;
        extendedFloatingActionButton.setHorizontallyScrolling(true);
    }

    @Override // defpackage.nf0
    public final void g() {
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f4735i;
        boolean z = this.f4734h;
        extendedFloatingActionButton.C = z;
        ViewGroup.LayoutParams layoutParams = extendedFloatingActionButton.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        if (!z) {
            extendedFloatingActionButton.G = layoutParams.width;
            extendedFloatingActionButton.H = layoutParams.height;
        }
        ch3 ch3Var = this.g;
        layoutParams.width = ch3Var.getLayoutParams().width;
        layoutParams.height = ch3Var.getLayoutParams().height;
        int paddingStart = ch3Var.getPaddingStart();
        int paddingTop = extendedFloatingActionButton.getPaddingTop();
        int paddingEnd = ch3Var.getPaddingEnd();
        int paddingBottom = extendedFloatingActionButton.getPaddingBottom();
        WeakHashMap weakHashMap = d7b.a;
        extendedFloatingActionButton.setPaddingRelative(paddingStart, paddingTop, paddingEnd, paddingBottom);
        extendedFloatingActionButton.requestLayout();
    }

    @Override // defpackage.nf0
    public final boolean h() {
        ExtendedFloatingActionButton extendedFloatingActionButton = this.f4735i;
        return this.f4734h == extendedFloatingActionButton.C || extendedFloatingActionButton.getIcon() == null || TextUtils.isEmpty(extendedFloatingActionButton.getText());
    }
}
