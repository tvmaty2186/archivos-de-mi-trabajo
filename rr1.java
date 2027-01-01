package defpackage;

import com.google.common.base.b;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class rr1 implements Iterable {
    public final /* synthetic */ Iterable a;
    public final /* synthetic */ b b;

    public rr1(b bVar, Iterable iterable) {
        this.a = iterable;
        this.b = bVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new qr1(this);
    }
}
