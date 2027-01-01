package defpackage;

import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class rb9 {
    public static mb9 a(Function2 function2) {
        mb9 mb9Var = new mb9();
        mb9Var.d = IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted(function2, mb9Var, mb9Var);
        return mb9Var;
    }

    public static nz b(Function2 function2) {
        return new nz(function2, 2);
    }
}
