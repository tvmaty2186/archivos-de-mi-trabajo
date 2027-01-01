package defpackage;

import com.explorestack.protobuf.ByteString;
import java.util.AbstractList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class eva extends AbstractList implements iq5, RandomAccess {
    public final hq5 a;

    public eva(hq5 hq5Var) {
        this.a = hq5Var;
    }

    @Override // defpackage.iq5
    public final void a(ByteString byteString) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        return (String) this.a.get(i2);
    }

    @Override // defpackage.iq5
    public final ByteString getByteString(int i2) {
        return this.a.getByteString(i2);
    }

    @Override // defpackage.iq5
    public final Object getRaw(int i2) {
        return this.a.b.get(i2);
    }

    @Override // defpackage.iq5
    public final List getUnderlyingElements() {
        return Collections.unmodifiableList(this.a.b);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        up5 up5Var = new up5(3);
        up5Var.b = this.a.iterator();
        return up5Var;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i2) {
        dva dvaVar = new dva(1);
        dvaVar.b = this.a.listIterator(i2);
        return dvaVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }

    @Override // defpackage.iq5
    public final iq5 getUnmodifiableView() {
        return this;
    }
}
