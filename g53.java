package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class g53 extends r32 {
    @Override // defpackage.r32
    public void F(@NotNull e5a e5aVar, @NotNull e5a e5aVar2, @NotNull Window window, @NotNull View view, boolean z, boolean z2) {
        rv mtbVar;
        e5aVar.getClass();
        e5aVar2.getClass();
        window.getClass();
        view.getClass();
        abc.H(window, false);
        window.setStatusBarColor(z ? e5aVar.b : e5aVar.a);
        window.setNavigationBarColor(z2 ? e5aVar2.b : e5aVar2.a);
        qp9 qp9Var = new qp9(view);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 30) {
            mtbVar = new ntb(window, qp9Var);
        } else {
            mtbVar = i2 >= 26 ? new mtb(window, qp9Var) : new ltb(window, qp9Var);
        }
        mtbVar.k0(!z);
        mtbVar.j0(!z2);
    }
}
