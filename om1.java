package defpackage;

import com.google.common.collect.ImmutableSortedMultiset;
import java.util.Comparator;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class om1 implements Function {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ om1(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i2 = this.a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                return ((ih1) obj2).invoke(obj);
            default:
                return ImmutableSortedMultiset.lambda$toImmutableSortedMultiset$4((Comparator) obj2, (xq6) obj);
        }
    }
}
