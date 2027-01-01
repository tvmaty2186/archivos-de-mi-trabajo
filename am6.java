package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface am6 extends bm6 {
    @Override // defpackage.bm6
    default Object a(Object obj, Function2 function2) {
        function2.getClass();
        return function2.invoke(obj, this);
    }

    @Override // defpackage.bm6
    default boolean b(Function1 function1) {
        function1.getClass();
        return ((Boolean) function1.invoke(this)).booleanValue();
    }

    @Override // defpackage.bm6
    default Object d(Object obj, Function2 function2) {
        return function2.invoke(this, obj);
    }
}
