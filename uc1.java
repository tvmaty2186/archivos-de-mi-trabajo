package defpackage;

import com.google.common.collect.Range;
import com.google.common.collect.l0;
import com.google.common.collect.m0;
import com.google.common.collect.t0;
import com.google.common.collect.x0;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Stream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class uc1 implements BiConsumer {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function b;
    public final /* synthetic */ Function c;

    public /* synthetic */ uc1(Function function, Function function2, int i2) {
        this.a = i2;
        this.b = function;
        this.c = function2;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        int i2 = this.a;
        Function function = this.c;
        Function function2 = this.b;
        switch (i2) {
            case 0:
                ((t0) obj).b((Range) function2.apply(obj2), function.apply(obj2));
                break;
            case 1:
                ((m0) obj).f(function2.apply(obj2), function.apply(obj2));
                break;
            case 2:
                ((hv4) obj).g(function2.apply(obj2), function.apply(obj2));
                break;
            case 3:
                ((tv4) obj).g(function2.apply(obj2), function.apply(obj2));
                break;
            case 4:
                final Collection collection = ((mq6) obj).get(function2.apply(obj2));
                Stream stream = (Stream) function.apply(obj2);
                Objects.requireNonNull(collection);
                stream.forEachOrdered(new Consumer() { // from class: zc1
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj3) {
                        collection.add(obj3);
                    }
                });
                break;
            case 5:
                x0 x0Var = (x0) obj;
                Object objApply = function2.apply(obj2);
                Object objApply2 = function.apply(obj2);
                int i3 = x0Var.b + 1;
                Object[] objArr = x0Var.d;
                if (i3 > objArr.length) {
                    int iC = yu4.c(objArr.length, i3);
                    x0Var.d = Arrays.copyOf(x0Var.d, iC);
                    x0Var.e = Arrays.copyOf(x0Var.e, iC);
                }
                rv.j(objApply, objApply2);
                Object[] objArr2 = x0Var.d;
                int i4 = x0Var.b;
                objArr2[i4] = objApply;
                x0Var.e[i4] = objApply2;
                x0Var.b = i4 + 1;
                break;
            default:
                ((l0) obj).k(function2.apply(obj2), function.apply(obj2));
                break;
        }
    }
}
