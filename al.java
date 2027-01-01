package defpackage;

import android.R;
import androidx.compose.ui.semantics.b;
import androidx.compose.ui.semantics.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class al {
    public static final void a(@NotNull l4 l4Var, @NotNull c cVar) {
        o3 o3Var;
        l4Var.getClass();
        cVar.getClass();
        if (!f6c.e(cVar) || (o3Var = (o3) b.a(cVar.e, sa9.e)) == null) {
            return;
        }
        l4Var.b(new f4(R.id.accessibilityActionSetProgress, o3Var.a));
    }
}
