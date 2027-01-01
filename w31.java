package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Rect;
import android.view.View;
import androidx.transition.Transition;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class w31 extends AnimatorListenerAdapter implements mja {
    public final View a;
    public final Rect b;
    public final boolean c;
    public final Rect d;
    public final boolean e;
    public final int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4445h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4446i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public boolean n;

    public w31(View view, Rect rect, boolean z, Rect rect2, boolean z2, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.a = view;
        this.b = rect;
        this.c = z;
        this.d = rect2;
        this.e = z2;
        this.f = i2;
        this.g = i3;
        this.f4445h = i4;
        this.f4446i = i5;
        this.j = i6;
        this.k = i7;
        this.l = i8;
        this.m = i9;
    }

    @Override // defpackage.mja
    public final void a() {
        View view = this.a;
        view.setTag(R.id.transition_clip, view.getClipBounds());
        view.setClipBounds(this.e ? null : this.d);
    }

    @Override // defpackage.mja
    public final void c() {
        View view = this.a;
        Rect rect = (Rect) view.getTag(R.id.transition_clip);
        view.setTag(R.id.transition_clip, null);
        view.setClipBounds(rect);
    }

    @Override // defpackage.mja
    public final void g(Transition transition) {
        this.n = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator, boolean z) {
        if (this.n) {
            return;
        }
        Rect rect = null;
        if (z) {
            if (!this.c) {
                rect = this.b;
            }
        } else if (!this.e) {
            rect = this.d;
        }
        View view = this.a;
        view.setClipBounds(rect);
        if (z) {
            bfb.a(view, this.f, this.g, this.f4445h, this.f4446i);
        } else {
            bfb.a(view, this.j, this.k, this.l, this.m);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator, boolean z) {
        int i2 = this.f4445h;
        int i3 = this.f;
        int i4 = this.l;
        int i5 = this.j;
        int iMax = Math.max(i2 - i3, i4 - i5);
        int i6 = this.f4446i;
        int i7 = this.g;
        int i8 = this.m;
        int i9 = this.k;
        int iMax2 = Math.max(i6 - i7, i8 - i9);
        if (z) {
            i3 = i5;
        }
        if (z) {
            i7 = i9;
        }
        View view = this.a;
        bfb.a(view, i3, i7, iMax + i3, iMax2 + i7);
        view.setClipBounds(z ? this.d : this.b);
    }

    @Override // defpackage.mja
    public final void e(Transition transition) {
    }

    @Override // defpackage.mja
    public final void f(Transition transition) {
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        onAnimationStart(animator, false);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        onAnimationEnd(animator, false);
    }
}
