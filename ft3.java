package defpackage;

import com.google.common.base.Optional;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class ft3 implements Iterable {
    public final Optional a;

    public ft3() {
        this.a = Optional.absent();
    }

    public static ft3 b(Iterable iterable) {
        return iterable instanceof ft3 ? (ft3) iterable : new et3(iterable, iterable);
    }

    public final String toString() {
        return l55.a0((Iterable) this.a.or(this));
    }

    public ft3(Iterable iterable) {
        this.a = Optional.of(iterable);
    }
}
