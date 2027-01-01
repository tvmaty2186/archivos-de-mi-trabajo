package defpackage;

import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.n5;
import com.explorestack.protobuf.w3;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class hq5 extends n2 implements iq5, RandomAccess {
    public static final hq5 c;
    public final ArrayList b;

    static {
        hq5 hq5Var = new hq5();
        hq5Var.a = false;
        c = hq5Var;
    }

    public hq5(iq5 iq5Var) {
        this.b = new ArrayList(iq5Var.size());
        addAll(iq5Var);
    }

    @Override // defpackage.iq5
    public final void a(ByteString byteString) {
        b();
        this.b.add(byteString);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        b();
        this.b.add(i2, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // defpackage.n2, java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        b();
        if (collection instanceof iq5) {
            collection = ((iq5) collection).getUnderlyingElements();
        }
        boolean zAddAll = this.b.addAll(i2, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // defpackage.n2, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        b();
        this.b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i2);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            String stringUtf8 = byteString.toStringUtf8();
            if (byteString.isValidUtf8()) {
                arrayList.set(i2, stringUtf8);
            }
            return stringUtf8;
        }
        byte[] bArr = (byte[]) obj;
        String str = new String(bArr, w3.a);
        if (n5.a.r0(0, 0, bArr.length, bArr) == 0) {
            arrayList.set(i2, str);
        }
        return str;
    }

    @Override // defpackage.iq5
    public final ByteString getByteString(int i2) {
        ByteString byteStringCopyFromUtf8;
        ArrayList arrayList = this.b;
        Object obj = arrayList.get(i2);
        if (obj instanceof ByteString) {
            byteStringCopyFromUtf8 = (ByteString) obj;
        } else {
            byteStringCopyFromUtf8 = obj instanceof String ? ByteString.copyFromUtf8((String) obj) : ByteString.copyFrom((byte[]) obj);
        }
        if (byteStringCopyFromUtf8 != obj) {
            arrayList.set(i2, byteStringCopyFromUtf8);
        }
        return byteStringCopyFromUtf8;
    }

    @Override // defpackage.iq5
    public final Object getRaw(int i2) {
        return this.b.get(i2);
    }

    @Override // defpackage.iq5
    public final List getUnderlyingElements() {
        return Collections.unmodifiableList(this.b);
    }

    @Override // defpackage.iq5
    public final iq5 getUnmodifiableView() {
        return this.a ? new eva(this) : this;
    }

    @Override // defpackage.f45
    public final f45 mutableCopyWithCapacity(int i2) {
        ArrayList arrayList = this.b;
        if (i2 < arrayList.size()) {
            gx8.c();
            return null;
        }
        ArrayList arrayList2 = new ArrayList(i2);
        arrayList2.addAll(arrayList);
        return new hq5(arrayList2);
    }

    @Override // defpackage.n2, java.util.AbstractList, java.util.List
    public final Object remove(int i2) {
        b();
        Object objRemove = this.b.remove(i2);
        ((AbstractList) this).modCount++;
        if (objRemove instanceof String) {
            return (String) objRemove;
        }
        return objRemove instanceof ByteString ? ((ByteString) objRemove).toStringUtf8() : new String((byte[]) objRemove, w3.a);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        b();
        Object obj2 = this.b.set(i2, (String) obj);
        if (obj2 instanceof String) {
            return (String) obj2;
        }
        return obj2 instanceof ByteString ? ((ByteString) obj2).toStringUtf8() : new String((byte[]) obj2, w3.a);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.b.size();
    }

    public hq5(int i2) {
        this(new ArrayList(i2));
    }

    public hq5() {
        this(10);
    }

    public hq5(ArrayList arrayList) {
        this.b = arrayList;
    }

    @Override // defpackage.n2, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(this.b.size(), collection);
    }
}
