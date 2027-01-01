package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import defpackage.d7b;
import defpackage.qg3;
import defpackage.rg3;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public abstract class ExpandableBehavior extends CoordinatorLayout.Behavior<View> {
    public int a;

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 0;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public abstract boolean f(View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean h(CoordinatorLayout coordinatorLayout, View view, View view2) {
        Object obj = (rg3) view2;
        boolean z = ((FloatingActionButton) obj).o.a;
        int i2 = this.a;
        if (z) {
            if (i2 != 0 && i2 != 2) {
                return false;
            }
        } else if (i2 != 1) {
            return false;
        }
        boolean z2 = ((FloatingActionButton) obj).o.a;
        this.a = z2 ? 1 : 2;
        w((View) obj, view, z2, true);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean l(CoordinatorLayout coordinatorLayout, View view, int i2) {
        rg3 rg3Var;
        WeakHashMap weakHashMap = d7b.a;
        if (!view.isLaidOut()) {
            List listO = coordinatorLayout.o(view);
            int size = listO.size();
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    rg3Var = null;
                    break;
                }
                View view2 = (View) listO.get(i3);
                if (f(view, view2)) {
                    rg3Var = (rg3) view2;
                    break;
                }
                i3++;
            }
            if (rg3Var != null) {
                boolean z = ((FloatingActionButton) rg3Var).o.a;
                int i4 = this.a;
                if (!z ? i4 == 1 : !(i4 != 0 && i4 != 2)) {
                    int i5 = z ? 1 : 2;
                    this.a = i5;
                    view.getViewTreeObserver().addOnPreDrawListener(new qg3(this, view, i5, rg3Var));
                }
            }
        }
        return false;
    }

    public abstract void w(View view, View view2, boolean z, boolean z2);

    public ExpandableBehavior() {
        this.a = 0;
    }
}
