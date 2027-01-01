package defpackage;

import com.google.common.collect.ImmutableSortedMultiset;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.ToIntFunction;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class wc1 implements BiConsumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function b;
    public final /* synthetic */ ToIntFunction c;

    public /* synthetic */ wc1(Function function, ToIntFunction toIntFunction, int i2) {
        this.a = i2;
        this.b = function;
        this.c = toIntFunction;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int i2 = this.a;
        ToIntFunction toIntFunction = this.c;
        Function function = this.b;
        xq6 xq6Var = (xq6) obj;
        switch (i2) {
            case 0:
                Object objApply = function.apply(obj2);
                objApply.getClass();
                xq6Var.add(objApply, toIntFunction.applyAsInt(obj2));
                break;
            default:
                ImmutableSortedMultiset.mapAndAdd(obj2, xq6Var, function, toIntFunction);
                break;
        }
    }
}
