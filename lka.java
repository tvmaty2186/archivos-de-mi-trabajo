package defpackage;

import com.google.common.collect.a2;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class lka extends tx3 implements Set {
    public final Collection a;

    public lka(Collection collection) {
        this.a = collection;
    }

    @Override // defpackage.ey3
    public final Object delegate() {
        return this.a;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        return a2.e(this, obj);
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return a2.g(this);
    }

    @Override // defpackage.tx3, defpackage.ey3
    public final Collection delegate() {
        return this.a;
    }
}
