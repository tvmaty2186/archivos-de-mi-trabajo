package defpackage;

import com.google.common.collect.Range;
import com.google.common.collect.w0;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class tc1 implements BiConsumer {
    public final /* synthetic */ int a;

    public /* synthetic */ tc1(int i2) {
        this.a = i2;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                ((ev4) obj).d(obj2);
                break;
            case 1:
                ((w0) obj).a(obj2);
                break;
            case 2:
                rv4 rv4Var = (rv4) obj;
                Range range = (Range) obj2;
                rv4Var.getClass();
                xz8.k(!range.isEmpty(), "range must not be empty, but was %s", range);
                rv4Var.a.add(range);
                break;
            default:
                ((wv4) obj).o(obj2);
                break;
        }
    }
}
