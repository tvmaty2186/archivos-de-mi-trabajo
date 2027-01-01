package defpackage;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class zq8 implements ValueAnimator.AnimatorUpdateListener {
    public View a;
    public final View b;
    public View c;
    public View d;
    public View e;
    public int f = 0;
    public boolean g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4758h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public il9 f4759i;

    public zq8(View view) {
        il9 il9Var = new il9();
        il9Var.c = true;
        this.f4759i = il9Var;
        this.c = view;
        this.b = view;
        this.a = view;
    }

    public static View c(View view, PointF pointF, View view2) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (ko9.d(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if (!(childAt instanceof ViewPager) && ko9.c(childAt)) {
                        return childAt;
                    }
                    pointF.offset(pointF2.x, pointF2.y);
                    View viewC = c(childAt, pointF, view2);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return viewC;
                }
            }
        }
        return view2;
    }

    public final boolean a() {
        return this.f4758h && this.f4759i.p(this.a);
    }

    public final boolean b() {
        return this.g && this.f4759i.D(this.a);
    }

    public final void d(int i2, int i3, int i4) {
        boolean z;
        View viewFindViewById;
        View viewFindViewById2;
        boolean z2 = true;
        View view = this.b;
        if (i3 == -1 || (viewFindViewById2 = view.findViewById(i3)) == null) {
            z = false;
        } else if (i2 > 0) {
            viewFindViewById2.setTranslationY(i2);
            z = true;
        } else {
            if (viewFindViewById2.getTranslationY() > 0.0f) {
                viewFindViewById2.setTranslationY(0.0f);
            }
            z = false;
        }
        if (i4 == -1 || (viewFindViewById = view.findViewById(i4)) == null) {
            z2 = z;
        } else if (i2 < 0) {
            viewFindViewById.setTranslationY(i2);
        } else {
            if (viewFindViewById.getTranslationY() < 0.0f) {
                viewFindViewById.setTranslationY(0.0f);
            }
            z2 = z;
        }
        if (z2) {
            view.setTranslationY(0.0f);
        } else {
            view.setTranslationY(i2);
        }
        View view2 = this.d;
        if (view2 != null) {
            view2.setTranslationY(Math.max(0, i2));
        }
        View view3 = this.e;
        if (view3 != null) {
            view3.setTranslationY(Math.min(0, i2));
        }
    }

    public final zq8 e(int i2) {
        View view = this.c;
        if (view == null || i2 == 0) {
            return null;
        }
        if ((i2 >= 0 || !view.canScrollVertically(1)) && (i2 <= 0 || !this.c.canScrollVertically(-1))) {
            return null;
        }
        this.f = i2;
        return this;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        try {
            float scaleY = (iIntValue - this.f) * this.c.getScaleY();
            View view = this.c;
            if (view instanceof AbsListView) {
                float f = ko9.a;
                ((AbsListView) view).scrollListBy((int) scaleY);
            } else {
                view.scrollBy(0, (int) scaleY);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.f = iIntValue;
    }
}
