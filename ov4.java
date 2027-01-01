package defpackage;

import com.google.common.collect.ImmutableMultiset;
import com.google.common.collect.ImmutableSortedMultiset;
import java.util.function.ToIntFunction;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class ov4 implements ToIntFunction {
    public final /* synthetic */ int a;

    public /* synthetic */ ov4(int i2) {
        this.a = i2;
    }

    @Override // java.util.function.ToIntFunction
    public final int applyAsInt(Object obj) {
        switch (this.a) {
            case 0:
                return ImmutableMultiset.lambda$toImmutableMultiset$0(obj);
            default:
                return ImmutableSortedMultiset.lambda$toImmutableSortedMultiset$0(obj);
        }
    }
}
