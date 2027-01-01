package defpackage;

import com.google.common.collect.TreeMultiset;
import com.google.common.collect.x0;
import com.google.common.collect.z1;
import java.util.Comparator;
import java.util.TreeMap;
import java.util.function.Supplier;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class xc1 implements Supplier {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xc1(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                return new TreeMap((Comparator) obj);
            case 1:
                return new wv4((Comparator) obj);
            case 2:
                return new x0((Comparator) obj);
            case 3:
                return TreeMultiset.create((Comparator) obj);
            default:
                return ((z1) obj).X();
        }
    }
}
