package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class otb {
    public final rv a;

    public otb(Window window, View view) {
        qp9 qp9Var = new qp9(view);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            this.a = new ntb(window, qp9Var);
        } else if (i2 >= 26) {
            this.a = new mtb(window, qp9Var);
        } else {
            this.a = new ltb(window, qp9Var);
        }
    }

    public otb(WindowInsetsController windowInsetsController) {
        qp9 qp9Var = new qp9();
        pp9 pp9Var = new pp9(null, 29);
        pp9Var.f3900i = windowInsetsController;
        qp9Var.a = pp9Var;
        this.a = new ntb(windowInsetsController, qp9Var);
    }
}
