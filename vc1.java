package defpackage;

import java.util.function.Function;
import java.util.stream.Stream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class vc1 implements Function {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function b;

    public /* synthetic */ vc1(Function function, int i2) {
        this.a = i2;
        this.b = function;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i2 = this.a;
        Function function = this.b;
        switch (i2) {
            case 0:
                Object objApply = function.apply(obj);
                objApply.getClass();
                return objApply;
            case 1:
                return ((Stream) function.apply(obj)).peek(new yc1());
            case 2:
                Object objApply2 = function.apply(obj);
                objApply2.getClass();
                return objApply2;
            default:
                return ((Stream) function.apply(obj)).peek(new yc1());
        }
    }
}
