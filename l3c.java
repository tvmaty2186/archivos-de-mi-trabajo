package defpackage;

import com.mbridge.msdk.config.component.common.express.operator.f;
import io.adjoe.protection.core.i;
import io.adjoe.protection.core.x;
import java.util.function.BiFunction;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class l3c implements BiFunction {
    public final /* synthetic */ int a;

    public /* synthetic */ l3c(int i2) {
        this.a = i2;
    }

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return f.c((Comparable) obj, (Comparable) obj2);
            case 1:
                return f.a((Comparable) obj, (Comparable) obj2);
            case 2:
                return f.d((Comparable) obj, (Comparable) obj2);
            case 3:
                return f.b((Comparable) obj, (Comparable) obj2);
            case 4:
                return f.e((Comparable) obj, (Comparable) obj2);
            case 5:
                return f.f((Comparable) obj, (Comparable) obj2);
            default:
                return i.a((x) obj, (x) obj2);
        }
    }
}
