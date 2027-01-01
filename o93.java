package defpackage;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.b;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class o93 implements ir3 {
    public static final o93 a = new o93();

    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        au0 au0Var = (au0) obj;
        au0Var.getClass();
        yzb.F("rn_first_screen_render_count", b.h(new Pair("bundleName", au0Var.b()), new Pair("bundleVersion", au0Var.c)));
        return Unit.a;
    }
}
