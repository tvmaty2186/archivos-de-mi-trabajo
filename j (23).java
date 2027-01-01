package androidx.appcompat.widget;

import android.content.Context;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import defpackage.ci6;
import defpackage.hh6;
import defpackage.k0a;
import defpackage.oc1;
import defpackage.qh6;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements ci6 {
    public hh6 a;
    public qh6 b;
    public final /* synthetic */ Toolbar c;

    public j(Toolbar toolbar) {
        this.c = toolbar;
    }

    @Override // defpackage.ci6
    public final Parcelable d() {
        return null;
    }

    @Override // defpackage.ci6
    public final void e(boolean z) {
        if (this.b != null) {
            hh6 hh6Var = this.a;
            if (hh6Var != null) {
                int size = hh6Var.f.size();
                for (int i2 = 0; i2 < size; i2++) {
                    if (this.a.getItem(i2) == this.b) {
                        return;
                    }
                }
            }
            j(this.b);
        }
    }

    @Override // defpackage.ci6
    public final boolean f() {
        return false;
    }

    @Override // defpackage.ci6
    public final boolean g(qh6 qh6Var) {
        Toolbar toolbar = this.c;
        toolbar.c();
        ViewParent parent = toolbar.f103h.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.f103h);
            }
            toolbar.addView(toolbar.f103h);
        }
        View actionView = qh6Var.getActionView();
        toolbar.f104i = actionView;
        this.b = qh6Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.f104i);
            }
            Toolbar.LayoutParams layoutParamsH = Toolbar.h();
            layoutParamsH.a = (toolbar.n & 112) | 8388611;
            layoutParamsH.b = 2;
            toolbar.f104i.setLayoutParams(layoutParamsH);
            toolbar.addView(toolbar.f104i);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((Toolbar.LayoutParams) childAt.getLayoutParams()).b != 2 && childAt != toolbar.a) {
                toolbar.removeViewAt(childCount);
                toolbar.E.add(childAt);
            }
        }
        toolbar.requestLayout();
        qh6Var.C = true;
        qh6Var.n.q(false);
        KeyEvent.Callback callback = toolbar.f104i;
        if (callback instanceof oc1) {
            ((oc1) callback).onActionViewExpanded();
        }
        toolbar.w();
        return true;
    }

    @Override // defpackage.ci6
    public final int getId() {
        return 0;
    }

    @Override // defpackage.ci6
    public final boolean i(k0a k0aVar) {
        return false;
    }

    @Override // defpackage.ci6
    public final boolean j(qh6 qh6Var) {
        Toolbar toolbar = this.c;
        KeyEvent.Callback callback = toolbar.f104i;
        if (callback instanceof oc1) {
            ((oc1) callback).onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.f104i);
        toolbar.removeView(toolbar.f103h);
        toolbar.f104i = null;
        ArrayList arrayList = toolbar.E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.b = null;
        toolbar.requestLayout();
        qh6Var.C = false;
        qh6Var.n.q(false);
        toolbar.w();
        return true;
    }

    @Override // defpackage.ci6
    public final void l(Context context, hh6 hh6Var) {
        qh6 qh6Var;
        hh6 hh6Var2 = this.a;
        if (hh6Var2 != null && (qh6Var = this.b) != null) {
            hh6Var2.e(qh6Var);
        }
        this.a = hh6Var;
    }

    @Override // defpackage.ci6
    public final void k(Parcelable parcelable) {
    }

    @Override // defpackage.ci6
    public final void b(hh6 hh6Var, boolean z) {
    }
}
