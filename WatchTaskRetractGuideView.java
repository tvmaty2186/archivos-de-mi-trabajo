package com.newleaf.app.android.victor.view.floatview;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.floatview.WatchTaskRetractGuideView;
import defpackage.goa;
import defpackage.nu4;
import defpackage.pq1;
import defpackage.rlb;
import defpackage.tfb;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u0011B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR#\u0010\u0010\u001a\n \u000b*\u0004\u0018\u00010\n0\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/newleaf/app/android/victor/view/floatview/WatchTaskRetractGuideView;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Ltfb;", "kotlin.jvm.PlatformType", "a", "Lkotlin/Lazy;", "getBinding", "()Ltfb;", "binding", "GuideVisualState", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WatchTaskRetractGuideView extends FrameLayout {
    public static final PathInterpolator f = new PathInterpolator(0.434f, 1.607f, 0.618f, 0.873f);
    public static final PathInterpolator g = new PathInterpolator(0.2f, 0.0f, 0.0f, 1.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final PathInterpolator f2417h = new PathInterpolator(0.7f, 0.0f, 1.0f, 0.5f);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy binding;
    public final int[] b;
    public GuideVisualState c;
    public ValueAnimator d;
    public final g e;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/view/floatview/WatchTaskRetractGuideView$GuideVisualState;", "", "HIDDEN", "NORMAL", "HIT", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class GuideVisualState {
        public static final GuideVisualState HIDDEN;
        public static final GuideVisualState HIT;
        public static final GuideVisualState NORMAL;
        public static final /* synthetic */ GuideVisualState[] a;
        public static final /* synthetic */ EnumEntries b;

        static {
            GuideVisualState guideVisualState = new GuideVisualState("HIDDEN", 0);
            HIDDEN = guideVisualState;
            GuideVisualState guideVisualState2 = new GuideVisualState("NORMAL", 1);
            NORMAL = guideVisualState2;
            GuideVisualState guideVisualState3 = new GuideVisualState("HIT", 2);
            HIT = guideVisualState3;
            GuideVisualState[] guideVisualStateArr = {guideVisualState, guideVisualState2, guideVisualState3};
            a = guideVisualStateArr;
            b = kotlin.enums.a.a(guideVisualStateArr);
        }

        @NotNull
        public static EnumEntries getEntries() {
            return b;
        }

        public static GuideVisualState valueOf(String str) {
            return (GuideVisualState) Enum.valueOf(GuideVisualState.class, str);
        }

        public static GuideVisualState[] values() {
            return (GuideVisualState[]) a.clone();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchTaskRetractGuideView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.binding = kotlin.a.b(new rlb(this, 0));
        this.b = new int[2];
        this.c = GuideVisualState.HIDDEN;
        this.e = new g(this, 0);
        getBinding().getClass();
        setVisibility(4);
    }

    public static boolean c() {
        return Build.VERSION.SDK_INT < 26 || ValueAnimator.areAnimatorsEnabled();
    }

    private final tfb getBinding() {
        return (tfb) this.binding.getValue();
    }

    public final void a(int i2, int i3, int i4) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        final int iE = goa.e(i2);
        final int iE2 = goa.e(i3);
        final int iE3 = goa.e(i4);
        if (!isLaidOut() || !c()) {
            j(iE, iE2, iE3);
            return;
        }
        final int i5 = ((ViewGroup.MarginLayoutParams) layoutParams2).height;
        final int marginStart = layoutParams2.getMarginStart();
        final int i6 = ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(200L);
        valueAnimatorOfFloat.setInterpolator(g);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: qlb
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                PathInterpolator pathInterpolator = WatchTaskRetractGuideView.f;
                float fFloatValue = ((Float) ij6.g(valueAnimator2)).floatValue();
                int i7 = i5;
                int i8 = (int) (((iE - i7) * fFloatValue) + i7);
                int i9 = marginStart;
                int i10 = (int) (((iE2 - i9) * fFloatValue) + i9);
                int i11 = i6;
                this.a.j(i8, i10, (int) (((iE3 - i11) * fFloatValue) + i11));
            }
        });
        valueAnimatorOfFloat.start();
        this.d = valueAnimatorOfFloat;
    }

    public final void b(boolean z) {
        getBinding().q.setActivated(z);
        int color = pq1.getColor(getContext(), z ? R.color.rs_texticon_fixed_primary : R.color.rs_texticon_fixed_tertiary);
        getBinding().s.setText(z ? R.string.watch_task_release_to_retract : R.string.watch_task_drag_to_retract);
        getBinding().s.setTextColor(color);
        nu4.c(getBinding().r, ColorStateList.valueOf(color));
    }

    public final void d() {
        this.c = GuideVisualState.HIDDEN;
        removeCallbacks(this.e);
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.d = null;
        animate().cancel();
        setVisibility(4);
        setTranslationY(0.0f);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0023  */
    public final float e() {
        int height;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            Integer numValueOf = Integer.valueOf(((ViewGroup.MarginLayoutParams) layoutParams2).height);
            Integer num = numValueOf.intValue() > 0 ? numValueOf : null;
            if (num != null) {
                height = num.intValue();
            } else {
                height = getHeight();
            }
        } else {
            height = getHeight();
        }
        return height + (layoutParams2 != null ? ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin : goa.e(12.0f));
    }

    public final boolean f(RectF rectF) {
        rectF.getClass();
        if (getVisibility() != 0 || getWidth() <= 0 || getHeight() <= 0) {
            return false;
        }
        int[] iArr = this.b;
        getLocationOnScreen(iArr);
        int i2 = iArr[0];
        rectF.set(i2, iArr[1], i2 + getWidth(), iArr[1] + getHeight());
        return true;
    }

    public final void g() {
        GuideVisualState guideVisualState = this.c;
        GuideVisualState guideVisualState2 = GuideVisualState.HIDDEN;
        if (guideVisualState == guideVisualState2) {
            return;
        }
        this.c = guideVisualState2;
        removeCallbacks(this.e);
        ValueAnimator valueAnimator = this.d;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.d = null;
        animate().cancel();
        if (isLaidOut() && c()) {
            animate().translationY(e()).setDuration(240L).setInterpolator(f2417h).withEndAction(new g(this, 1)).start();
        } else {
            setVisibility(4);
            setTranslationY(0.0f);
        }
    }

    public final void h() {
        GuideVisualState guideVisualState = this.c;
        GuideVisualState guideVisualState2 = GuideVisualState.HIT;
        if (guideVisualState == guideVisualState2) {
            return;
        }
        this.c = guideVisualState2;
        b(true);
        if (guideVisualState != GuideVisualState.HIDDEN) {
            a(152, 4, 4);
            return;
        }
        j(goa.e(152.0f), goa.e(4.0f), goa.e(4.0f));
        g gVar = this.e;
        removeCallbacks(gVar);
        animate().cancel();
        setTranslationY(e());
        setVisibility(0);
        post(gVar);
    }

    public final void i() {
        GuideVisualState guideVisualState = this.c;
        GuideVisualState guideVisualState2 = GuideVisualState.NORMAL;
        if (guideVisualState == guideVisualState2) {
            return;
        }
        this.c = guideVisualState2;
        b(false);
        if (guideVisualState != GuideVisualState.HIDDEN) {
            a(136, 12, 12);
            return;
        }
        j(goa.e(136.0f), goa.e(12.0f), goa.e(12.0f));
        g gVar = this.e;
        removeCallbacks(gVar);
        animate().cancel();
        setTranslationY(e());
        setVisibility(0);
        post(gVar);
    }

    public final void j(int i2, int i3, int i4) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) layoutParams2).height = i2;
        layoutParams2.setMarginStart(i3);
        layoutParams2.setMarginEnd(i3);
        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = i4;
        setLayoutParams(layoutParams2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        d();
        super.onDetachedFromWindow();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WatchTaskRetractGuideView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        context.getClass();
    }

    public /* synthetic */ WatchTaskRetractGuideView(Context context, AttributeSet attributeSet, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, 0);
    }
}
