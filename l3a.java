package defpackage;

import android.view.View;
import android.view.ViewParent;
import com.google.android.material.behavior.SwipeDismissBehavior;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class l3a extends hya {
    public int j;
    public int k = -1;
    public final /* synthetic */ SwipeDismissBehavior l;

    public l3a(SwipeDismissBehavior swipeDismissBehavior) {
        this.l = swipeDismissBehavior;
    }

    @Override // defpackage.hya
    public final int K(View view) {
        return view.getWidth();
    }

    @Override // defpackage.hya
    public final void a0(int i2, View view) {
        this.k = i2;
        this.j = view.getLeft();
        ViewParent parent = view.getParent();
        if (parent != null) {
            SwipeDismissBehavior swipeDismissBehavior = this.l;
            swipeDismissBehavior.d = true;
            parent.requestDisallowInterceptTouchEvent(true);
            swipeDismissBehavior.d = false;
        }
    }

    @Override // defpackage.hya
    public final void b0(int i2) {
        h9c h9cVar = this.l.b;
        if (h9cVar != null) {
            kh0 kh0Var = ((mh0) h9cVar.b).v;
            if (i2 == 0) {
                ve9.H().X(kh0Var);
            } else if (i2 == 1 || i2 == 2) {
                ve9.H().S(kh0Var);
            }
        }
    }

    @Override // defpackage.hya
    public final void c0(View view, int i2, int i3) {
        float width = view.getWidth();
        SwipeDismissBehavior swipeDismissBehavior = this.l;
        float f = width * swipeDismissBehavior.f;
        float width2 = view.getWidth() * swipeDismissBehavior.g;
        float fAbs = Math.abs(i2 - this.j);
        if (fAbs <= f) {
            view.setAlpha(1.0f);
        } else if (fAbs >= width2) {
            view.setAlpha(0.0f);
        } else {
            view.setAlpha(Math.min(Math.max(0.0f, 1.0f - ((fAbs - f) / (width2 - f))), 1.0f));
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0052  */
    /* JADX WARN: Code duplicated, block: B:29:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005f  */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:35:0x0067  */
    @Override // defpackage.hya
    public final void d0(View view, float f, float f2) {
        int i2;
        int left;
        int i3;
        h9c h9cVar;
        this.k = -1;
        int width = view.getWidth();
        boolean z = false;
        SwipeDismissBehavior swipeDismissBehavior = this.l;
        if (f != 0.0f) {
            WeakHashMap weakHashMap = d7b.a;
            boolean z2 = view.getLayoutDirection() == 1;
            int i4 = swipeDismissBehavior.e;
            if (i4 != 2 && (i4 != 0 ? i4 != 1 || (!z2 ? f < 0.0f : f > 0.0f) : !z2 ? f > 0.0f : f < 0.0f)) {
                i2 = this.j;
            } else {
                if (f >= 0.0f) {
                    left = view.getLeft();
                    i3 = this.j;
                    if (left < i3) {
                        i2 = this.j - width;
                    } else {
                        i2 = i3 + width;
                    }
                } else {
                    i2 = this.j - width;
                }
                z = true;
            }
        } else {
            if (Math.abs(view.getLeft() - this.j) >= Math.round(view.getWidth() * 0.5f)) {
                if (f >= 0.0f) {
                    left = view.getLeft();
                    i3 = this.j;
                    if (left < i3) {
                        i2 = this.j - width;
                    } else {
                        i2 = i3 + width;
                    }
                } else {
                    i2 = this.j - width;
                }
                z = true;
            } else {
                i2 = this.j;
            }
        }
        if (swipeDismissBehavior.a.s(i2, view.getTop())) {
            je9 je9Var = new je9(swipeDismissBehavior, view, z);
            WeakHashMap weakHashMap2 = d7b.a;
            view.postOnAnimation(je9Var);
        } else {
            if (!z || (h9cVar = swipeDismissBehavior.b) == null) {
                return;
            }
            h9cVar.C(view);
        }
    }

    @Override // defpackage.hya
    public final int s(int i2, View view) {
        int width;
        int width2;
        WeakHashMap weakHashMap = d7b.a;
        boolean z = view.getLayoutDirection() == 1;
        int i3 = this.l.e;
        if (i3 == 0) {
            width = this.j;
            if (z) {
                width -= view.getWidth();
                width2 = this.j;
            } else {
                width2 = view.getWidth() + width;
            }
        } else {
            int i4 = this.j;
            if (i3 != 1) {
                width = i4 - view.getWidth();
                width2 = this.j + view.getWidth();
            } else if (z) {
                width2 = view.getWidth() + i4;
                width = i4;
            } else {
                width = i4 - view.getWidth();
                width2 = this.j;
            }
        }
        return Math.min(Math.max(width, i2), width2);
    }

    @Override // defpackage.hya
    public final int t(int i2, View view) {
        return view.getTop();
    }

    @Override // defpackage.hya
    public final boolean u0(int i2, View view) {
        int i3 = this.k;
        return (i3 == -1 || i3 == i2) && this.l.w(view);
    }
}
