package defpackage;

import java.util.function.Predicate;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ob1 implements Predicate {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ ob1(int i2, Function1 function1) {
        this.a = i2;
        this.b = function1;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        int i2 = this.a;
        Function1 function1 = this.b;
        switch (i2) {
            case 0:
                return ((Boolean) ((d0) function1).invoke(obj)).booleanValue();
            case 1:
                return ((Boolean) ((vd) function1).invoke(obj)).booleanValue();
            case 2:
                return ((Boolean) ((gd7) function1).invoke(obj)).booleanValue();
            case 3:
                return ((Boolean) ((gd7) function1).invoke(obj)).booleanValue();
            default:
                return ((Boolean) ((vd) function1).invoke(obj)).booleanValue();
        }
    }
}
