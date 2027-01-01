package defpackage;

import com.google.common.collect.HashBasedTable;
import java.util.ArrayList;
import java.util.function.BinaryOperator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class u6a {
    public final ArrayList a = new ArrayList();
    public final HashBasedTable b = HashBasedTable.create();

    public final void a(Object obj, Object obj2, Object obj3, BinaryOperator binaryOperator) {
        HashBasedTable hashBasedTable = this.b;
        v6a v6aVar = (v6a) hashBasedTable.get(obj, obj2);
        if (v6aVar == null) {
            v6a v6aVar2 = new v6a(obj, obj2, obj3);
            this.a.add(v6aVar2);
            hashBasedTable.put(obj, obj2, v6aVar2);
        } else {
            xz8.o(obj3, "value");
            Object objApply = binaryOperator.apply(v6aVar.c, obj3);
            xz8.o(objApply, "mergeFunction.apply");
            v6aVar.c = objApply;
        }
    }
}
