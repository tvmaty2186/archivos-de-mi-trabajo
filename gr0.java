package defpackage;

import android.content.res.ColorStateList;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class gr0 extends er0 {
    public final Boolean a;
    public final ktb b;
    public Window c;
    public boolean d;

    public gr0(View view, ktb ktbVar) {
        ColorStateList colorStateListG;
        this.b = ktbVar;
        g96 g96Var = BottomSheetBehavior.D(view).f1008i;
        if (g96Var != null) {
            colorStateListG = g96Var.a.c;
        } else {
            WeakHashMap weakHashMap = d7b.a;
            colorStateListG = r6b.g(view);
        }
        if (colorStateListG != null) {
            this.a = Boolean.valueOf(lb0.G(colorStateListG.getDefaultColor()));
            return;
        }
        ColorStateList colorStateListH = nk.h(view.getBackground());
        Integer numValueOf = colorStateListH != null ? Integer.valueOf(colorStateListH.getDefaultColor()) : null;
        if (numValueOf != null) {
            this.a = Boolean.valueOf(lb0.G(numValueOf.intValue()));
        } else {
            this.a = null;
        }
    }

    @Override // defpackage.er0
    public final void a(View view) {
        d(view);
    }

    @Override // defpackage.er0
    public final void b(View view) {
        d(view);
    }

    @Override // defpackage.er0
    public final void c(int i2, View view) {
        d(view);
    }

    public final void d(View view) {
        rv mtbVar;
        rv mtbVar2;
        int top = view.getTop();
        ktb ktbVar = this.b;
        if (top < ktbVar.d()) {
            Window window = this.c;
            if (window != null) {
                Boolean bool = this.a;
                boolean zBooleanValue = bool == null ? this.d : bool.booleanValue();
                qp9 qp9Var = new qp9(window.getDecorView());
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 30) {
                    mtbVar2 = new ntb(window, qp9Var);
                } else {
                    mtbVar2 = i2 >= 26 ? new mtb(window, qp9Var) : new ltb(window, qp9Var);
                }
                mtbVar2.k0(zBooleanValue);
            }
            view.setPadding(view.getPaddingLeft(), ktbVar.d() - view.getTop(), view.getPaddingRight(), view.getPaddingBottom());
            return;
        }
        if (view.getTop() != 0) {
            Window window2 = this.c;
            if (window2 != null) {
                boolean z = this.d;
                qp9 qp9Var2 = new qp9(window2.getDecorView());
                int i3 = Build.VERSION.SDK_INT;
                if (i3 >= 30) {
                    mtbVar = new ntb(window2, qp9Var2);
                } else {
                    mtbVar = i3 >= 26 ? new mtb(window2, qp9Var2) : new ltb(window2, qp9Var2);
                }
                mtbVar.k0(z);
            }
            view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    public final void e(Window window) {
        if (this.c == window) {
            return;
        }
        this.c = window;
        if (window != null) {
            this.d = new otb(window, window.getDecorView()).a.T();
        }
    }
}
