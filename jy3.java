package defpackage;

import com.google.common.collect.a2;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class jy3 extends tx3 implements Set {
    @Override // defpackage.tx3, defpackage.ey3
    public abstract Set delegate();

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        return obj == this || delegate().equals(obj);
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return delegate().hashCode();
    }

    public boolean standardEquals(Object obj) {
        return a2.e(this, obj);
    }

    public int standardHashCode() {
        return a2.g(this);
    }

    @Override // defpackage.tx3
    public boolean standardRemoveAll(Collection<?> collection) {
        collection.getClass();
        return a2.j(this, collection);
    }
}
