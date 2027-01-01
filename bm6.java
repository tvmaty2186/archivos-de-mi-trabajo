package defpackage;

import androidx.compose.ui.a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface bm6 {
    Object a(Object obj, Function2 function2);

    boolean b(Function1 function1);

    Object d(Object obj, Function2 function2);

    default bm6 w(bm6 bm6Var) {
        bm6Var.getClass();
        return bm6Var == zl6.a ? this : new a(this, bm6Var);
    }
}
