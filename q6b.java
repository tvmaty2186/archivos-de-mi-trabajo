package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class q6b implements View.OnApplyWindowInsetsListener {
    public ktb a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ ud7 c;

    public q6b(View view, ud7 ud7Var) {
        this.b = view;
        this.c = ud7Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        ktb ktbVarH = ktb.h(windowInsets, view);
        int i2 = Build.VERSION.SDK_INT;
        ud7 ud7Var = this.c;
        if (i2 < 30) {
            r6b.a(windowInsets, this.b);
            if (ktbVarH.equals(this.a)) {
                return ud7Var.w(view, ktbVarH).g();
            }
        }
        this.a = ktbVarH;
        ktb ktbVarW = ud7Var.w(view, ktbVarH);
        if (i2 >= 30) {
            return ktbVarW.g();
        }
        WeakHashMap weakHashMap = d7b.a;
        p6b.c(view);
        return ktbVarW.g();
    }
}
