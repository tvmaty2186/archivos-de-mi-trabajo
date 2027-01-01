package androidx.lifecycle.compose;

import androidx.compose.runtime.d;
import androidx.compose.runtime.e;
import androidx.lifecycle.Lifecycle$State;
import defpackage.al1;
import defpackage.cv9;
import defpackage.ds5;
import defpackage.kx5;
import defpackage.qr5;
import defpackage.zk1;
import defpackage.zr6;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static final zr6 a(cv9 cv9Var, al1 al1Var, int i2) {
        ds5 ds5Var = (ds5) ((d) al1Var).j(kx5.a);
        Lifecycle$State lifecycle$State = Lifecycle$State.STARTED;
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.INSTANCE;
        Object value = cv9Var.getValue();
        qr5 lifecycle = ds5Var.getLifecycle();
        int i3 = i2 & 14;
        int i4 = i2 << 3;
        int i5 = (i4 & 57344) | i3 | (i4 & 7168);
        Object[] objArr = {cv9Var, lifecycle, lifecycle$State, emptyCoroutineContext};
        d dVar = (d) al1Var;
        boolean zG = ((((i5 & 7168) ^ 3072) > 2048 && dVar.c(lifecycle$State.ordinal())) || (i5 & 3072) == 2048) | dVar.g(lifecycle) | dVar.g(emptyCoroutineContext) | dVar.g(cv9Var);
        Object objF = dVar.F();
        if (zG || objF == zk1.a) {
            objF = new FlowExtKt$collectAsStateWithLifecycle$1$1(lifecycle, lifecycle$State, emptyCoroutineContext, cv9Var, null);
            dVar.V(objF);
        }
        return e.g(value, objArr, (Function2) objF, dVar);
    }
}
