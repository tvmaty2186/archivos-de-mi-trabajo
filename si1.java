package defpackage;

import java.util.Comparator;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class si1 implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ si1(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int iA;
        int iA2;
        int i2 = this.a;
        Object obj3 = this.b;
        switch (i2) {
            case 0:
                for (Function1 function1 : (Function1[]) obj3) {
                    int iB = ti1.b((Comparable) function1.invoke(obj), (Comparable) function1.invoke(obj2));
                    if (iB != 0) {
                        return iB;
                    }
                }
                return 0;
            case 1:
                return ((Number) ((lm4) obj3).invoke(obj, obj2)).intValue();
            case 2:
                lc6 lc6Var = (lc6) obj3;
                iA = lc6Var.a(obj2);
                iA2 = lc6Var.a(obj);
                break;
            case 3:
                mc6 mc6Var = (mc6) obj3;
                iA = mc6Var.a(obj2);
                iA2 = mc6Var.a(obj);
                break;
            default:
                return ((Number) ((lm4) obj3).invoke(obj, obj2)).intValue();
        }
        return iA - iA2;
    }
}
