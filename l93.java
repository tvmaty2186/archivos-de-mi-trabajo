package defpackage;

import com.google.common.base.d;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class l93 implements Iterable {
    public final /* synthetic */ int a;
    public final Object b;

    public /* synthetic */ l93(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.a) {
            case 0:
                return ((ArrayList) this.b).iterator();
            case 1:
                return new d(this);
            default:
                return new hna(this);
        }
    }
}
