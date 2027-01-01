package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import defpackage.bk3;
import defpackage.ck3;
import defpackage.cp8;
import defpackage.d7b;
import defpackage.e96;
import defpackage.ed6;
import defpackage.f94;
import defpackage.fb0;
import defpackage.g13;
import defpackage.gk3;
import defpackage.h71;
import defpackage.ho;
import defpackage.iy8;
import defpackage.lg;
import defpackage.ys6;
import defpackage.yzb;
import defpackage.zi3;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class g {
    public final SearchView a;
    public final View b;
    public final ClippableRoundedCornerLayout c;
    public final FrameLayout d;
    public final FrameLayout e;
    public final MaterialToolbar f;
    public final Toolbar g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextView f1056h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final EditText f1057i;
    public final ImageButton j;
    public final View k;
    public final TouchObserverFrameLayout l;
    public final e96 m;
    public AnimatorSet n;
    public SearchBar o;

    public g(SearchView searchView) {
        this.a = searchView;
        this.b = searchView.a;
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = searchView.b;
        this.c = clippableRoundedCornerLayout;
        this.d = searchView.e;
        this.e = searchView.f;
        this.f = searchView.g;
        this.g = searchView.f1054h;
        this.f1056h = searchView.f1055i;
        this.f1057i = searchView.j;
        this.j = searchView.k;
        this.k = searchView.l;
        this.l = searchView.m;
        this.m = new e96(clippableRoundedCornerLayout);
    }

    public static void a(g gVar, float f) {
        ActionMenuView actionMenuViewS;
        gVar.j.setAlpha(f);
        gVar.k.setAlpha(f);
        gVar.l.setAlpha(f);
        if (!gVar.a.w || (actionMenuViewS = yzb.s(gVar.f)) == null) {
            return;
        }
        actionMenuViewS.setAlpha(f);
    }

    public final void b(AnimatorSet animatorSet) {
        ImageButton imageButtonT = yzb.t(this.f);
        if (imageButtonT == null) {
            return;
        }
        Drawable drawable = imageButtonT.getDrawable();
        if (!this.a.v) {
            if (drawable instanceof g13) {
                g13 g13Var = (g13) drawable;
                if (g13Var.f2820i != 1.0f) {
                    g13Var.f2820i = 1.0f;
                    g13Var.invalidateSelf();
                }
            }
            if (drawable instanceof bk3) {
                ((bk3) drawable).a(1.0f);
                return;
            }
            return;
        }
        if (drawable instanceof g13) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.addUpdateListener(new lg((g13) drawable, 17));
            animatorSet.playTogether(valueAnimatorOfFloat);
        }
        if (drawable instanceof bk3) {
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat2.addUpdateListener(new lg((bk3) drawable, 18));
            animatorSet.playTogether(valueAnimatorOfFloat2);
        }
    }

    public final void c() {
        SearchBar searchBar = this.o;
        e96 e96Var = this.m;
        fb0 fb0Var = e96Var.f;
        e96Var.f = null;
        if (fb0Var != null) {
            AnimatorSet animatorSetA = e96Var.a(searchBar);
            View view = e96Var.b;
            if (view instanceof ClippableRoundedCornerLayout) {
                ClippableRoundedCornerLayout clippableRoundedCornerLayout = (ClippableRoundedCornerLayout) view;
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(clippableRoundedCornerLayout.getCornerRadius(), e96Var.b());
                valueAnimatorOfFloat.addUpdateListener(new lg(clippableRoundedCornerLayout, 12));
                animatorSetA.playTogether(valueAnimatorOfFloat);
            }
            animatorSetA.setDuration(e96Var.e);
            animatorSetA.start();
            e96Var.f2666i = 0.0f;
            e96Var.j = null;
            e96Var.k = null;
        }
        AnimatorSet animatorSet = this.n;
        if (animatorSet != null) {
            animatorSet.reverse();
        }
        this.n = null;
    }

    public final AnimatorSet d(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        MaterialToolbar materialToolbar = this.f;
        ImageButton imageButtonT = yzb.t(materialToolbar);
        int i2 = 16;
        if (imageButtonT != null) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(g(imageButtonT), 0.0f);
            valueAnimatorOfFloat.addUpdateListener(new h71(new ed6(i2), new View[]{imageButtonT}));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(h(), 0.0f);
            valueAnimatorOfFloat2.addUpdateListener(h71.a(imageButtonT));
            animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        }
        ActionMenuView actionMenuViewS = yzb.s(materialToolbar);
        if (actionMenuViewS != null) {
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(f(actionMenuViewS), 0.0f);
            valueAnimatorOfFloat3.addUpdateListener(new h71(new ed6(i2), new View[]{actionMenuViewS}));
            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(h(), 0.0f);
            valueAnimatorOfFloat4.addUpdateListener(h71.a(actionMenuViewS));
            animatorSet.playTogether(valueAnimatorOfFloat3, valueAnimatorOfFloat4);
        }
        animatorSet.setDuration(z ? 300L : 250L);
        animatorSet.setInterpolator(iy8.a(z, ho.b));
        return animatorSet;
    }

    public final AnimatorSet e(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        if (this.n == null) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            b(animatorSet2);
            animatorSet2.setDuration(z ? 300L : 250L);
            animatorSet2.setInterpolator(iy8.a(z, ho.b));
            animatorSet.playTogether(animatorSet2, d(z));
        }
        TimeInterpolator timeInterpolator = z ? ho.a : ho.b;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(z ? 300L : 250L);
        valueAnimatorOfFloat.setInterpolator(iy8.a(z, timeInterpolator));
        int i2 = 19;
        valueAnimatorOfFloat.addUpdateListener(new h71(new ed6(i2), new View[]{this.b}));
        e96 e96Var = this.m;
        Rect rect = e96Var.j;
        Rect rectH = e96Var.k;
        SearchView searchView = this.a;
        if (rect == null) {
            rect = new Rect(searchView.getLeft(), searchView.getTop(), searchView.getRight(), searchView.getBottom());
        }
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.c;
        if (rectH == null) {
            rectH = f94.h(clippableRoundedCornerLayout, this.o);
        }
        Rect rect2 = new Rect(rectH);
        float cornerSize = this.o.getCornerSize();
        float fMax = Math.max(clippableRoundedCornerLayout.getCornerRadius(), e96Var.b());
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new cp8(rect2), rectH, rect);
        valueAnimatorOfObject.addUpdateListener(new ys6(this, cornerSize, fMax, rect2));
        valueAnimatorOfObject.setDuration(z ? 300L : 250L);
        gk3 gk3Var = ho.b;
        valueAnimatorOfObject.setInterpolator(iy8.a(z, gk3Var));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.setDuration(z ? 50L : 42L);
        valueAnimatorOfFloat2.setStartDelay(z ? 250L : 0L);
        LinearInterpolator linearInterpolator = ho.a;
        valueAnimatorOfFloat2.setInterpolator(iy8.a(z, linearInterpolator));
        valueAnimatorOfFloat2.addUpdateListener(new h71(new ed6(i2), new View[]{this.j}));
        AnimatorSet animatorSet3 = new AnimatorSet();
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat3.setDuration(z ? 150L : 83L);
        valueAnimatorOfFloat3.setStartDelay(z ? 75L : 0L);
        valueAnimatorOfFloat3.setInterpolator(iy8.a(z, linearInterpolator));
        View view = this.k;
        TouchObserverFrameLayout touchObserverFrameLayout = this.l;
        valueAnimatorOfFloat3.addUpdateListener(new h71(new ed6(i2), new View[]{view, touchObserverFrameLayout}));
        ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat((touchObserverFrameLayout.getHeight() * 0.050000012f) / 2.0f, 0.0f);
        valueAnimatorOfFloat4.setDuration(z ? 300L : 250L);
        valueAnimatorOfFloat4.setInterpolator(iy8.a(z, gk3Var));
        valueAnimatorOfFloat4.addUpdateListener(h71.a(view));
        ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.95f, 1.0f);
        valueAnimatorOfFloat5.setDuration(z ? 300L : 250L);
        valueAnimatorOfFloat5.setInterpolator(iy8.a(z, gk3Var));
        valueAnimatorOfFloat5.addUpdateListener(new h71(new ed6(18), new View[]{touchObserverFrameLayout}));
        animatorSet3.playTogether(valueAnimatorOfFloat3, valueAnimatorOfFloat4, valueAnimatorOfFloat5);
        Animator animatorJ = j(this.d, z, false);
        Toolbar toolbar = this.g;
        Animator animatorJ2 = j(toolbar, z, false);
        ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat6.setDuration(z ? 300L : 250L);
        valueAnimatorOfFloat6.setInterpolator(iy8.a(z, gk3Var));
        if (searchView.w) {
            valueAnimatorOfFloat6.addUpdateListener(new ck3(yzb.s(toolbar), yzb.s(this.f)));
        }
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfObject, valueAnimatorOfFloat2, animatorSet3, animatorJ, animatorJ2, valueAnimatorOfFloat6, j(this.f1057i, z, true), j(this.f1056h, z, true));
        animatorSet.addListener(new zi3(this, z));
        return animatorSet;
    }

    public final int f(View view) {
        int marginEnd = ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).getMarginEnd();
        boolean zY = f94.y(this.o);
        SearchBar searchBar = this.o;
        return zY ? searchBar.getLeft() - marginEnd : (searchBar.getRight() - this.a.getWidth()) + marginEnd;
    }

    public final int g(View view) {
        int marginStart = ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).getMarginStart();
        SearchBar searchBar = this.o;
        WeakHashMap weakHashMap = d7b.a;
        int paddingStart = searchBar.getPaddingStart();
        boolean zY = f94.y(this.o);
        SearchBar searchBar2 = this.o;
        return zY ? ((searchBar2.getWidth() - this.o.getRight()) + marginStart) - paddingStart : (searchBar2.getLeft() - marginStart) + paddingStart;
    }

    public final int h() {
        FrameLayout frameLayout = this.e;
        return ((this.o.getBottom() + this.o.getTop()) / 2) - ((frameLayout.getBottom() + frameLayout.getTop()) / 2);
    }

    public final AnimatorSet i(boolean z) {
        AnimatorSet animatorSet = new AnimatorSet();
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.c;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(clippableRoundedCornerLayout.getHeight(), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(h71.a(clippableRoundedCornerLayout));
        animatorSet.playTogether(valueAnimatorOfFloat);
        b(animatorSet);
        animatorSet.setInterpolator(iy8.a(z, ho.b));
        animatorSet.setDuration(z ? 350L : 300L);
        return animatorSet;
    }

    public final AnimatorSet j(View view, boolean z, boolean z2) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(z2 ? g(view) : f(view), 0.0f);
        valueAnimatorOfFloat.addUpdateListener(new h71(new ed6(16), new View[]{view}));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(h(), 0.0f);
        valueAnimatorOfFloat2.addUpdateListener(h71.a(view));
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.setDuration(z ? 300L : 250L);
        animatorSet.setInterpolator(iy8.a(z, ho.b));
        return animatorSet;
    }

    public final AnimatorSet k() {
        SearchBar searchBar = this.o;
        SearchView searchView = this.a;
        if (searchBar != null) {
            if (searchView.g()) {
                searchView.f();
            }
            AnimatorSet animatorSetE = e(false);
            animatorSetE.addListener(new d(this));
            animatorSetE.start();
            return animatorSetE;
        }
        if (searchView.g()) {
            searchView.f();
        }
        AnimatorSet animatorSetI = i(false);
        animatorSetI.addListener(new f(this));
        animatorSetI.start();
        return animatorSetI;
    }

    public final void l(fb0 fb0Var) {
        float f = fb0Var.c;
        if (f <= 0.0f) {
            return;
        }
        SearchBar searchBar = this.o;
        float cornerSize = searchBar.getCornerSize();
        e96 e96Var = this.m;
        fb0 fb0Var2 = e96Var.f;
        e96Var.f = fb0Var;
        if (fb0Var2 != null) {
            if (searchBar.getVisibility() != 4) {
                searchBar.setVisibility(4);
            }
            boolean z = fb0Var.d == 0;
            float f2 = fb0Var.b;
            float f3 = e96Var.g;
            float interpolation = e96Var.a.getInterpolation(f);
            View view = e96Var.b;
            float width = view.getWidth();
            float height = view.getHeight();
            if (width > 0.0f && height > 0.0f) {
                float fA = ho.a(1.0f, 0.9f, interpolation);
                float fA2 = ho.a(0.0f, Math.max(0.0f, ((width - (0.9f * width)) / 2.0f) - f3), interpolation) * (z ? 1 : -1);
                float fMin = Math.min(Math.max(0.0f, ((height - (fA * height)) / 2.0f) - f3), e96Var.f2665h);
                float f4 = f2 - e96Var.f2666i;
                float fA3 = ho.a(0.0f, fMin, Math.abs(f4) / height) * Math.signum(f4);
                view.setScaleX(fA);
                view.setScaleY(fA);
                view.setTranslationX(fA2);
                view.setTranslationY(fA3);
                if (view instanceof ClippableRoundedCornerLayout) {
                    ClippableRoundedCornerLayout clippableRoundedCornerLayout = (ClippableRoundedCornerLayout) view;
                    clippableRoundedCornerLayout.a(clippableRoundedCornerLayout.getLeft(), clippableRoundedCornerLayout.getTop(), clippableRoundedCornerLayout.getRight(), clippableRoundedCornerLayout.getBottom(), ho.a(e96Var.b(), cornerSize, interpolation));
                }
            }
        }
        AnimatorSet animatorSet = this.n;
        if (animatorSet != null) {
            animatorSet.setCurrentPlayTime((long) (f * animatorSet.getDuration()));
            return;
        }
        SearchView searchView = this.a;
        if (searchView.g()) {
            searchView.f();
        }
        if (searchView.v) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            b(animatorSet2);
            animatorSet2.setDuration(250L);
            animatorSet2.setInterpolator(iy8.a(false, ho.b));
            this.n = animatorSet2;
            animatorSet2.start();
            this.n.pause();
        }
    }
}
