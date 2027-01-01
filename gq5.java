package defpackage;

import com.google.protobuf.ByteString;
import com.google.protobuf.LazyStringArrayList;
import java.util.AbstractList;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class gq5 extends AbstractList implements RandomAccess {
    public final /* synthetic */ int a;
    public final LazyStringArrayList b;

    public /* synthetic */ gq5(LazyStringArrayList lazyStringArrayList, int i2) {
        this.a = i2;
        this.b = lazyStringArrayList;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        switch (this.a) {
            case 0:
                this.b.add(i2, (byte[]) obj);
                ((AbstractList) this).modCount++;
                break;
            default:
                this.b.add(i2, (ByteString) obj);
                ((AbstractList) this).modCount++;
                break;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        switch (this.a) {
            case 0:
                return this.b.getByteArray(i2);
            default:
                return this.b.getByteString(i2);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i2) {
        switch (this.a) {
            case 0:
                String strRemove = this.b.remove(i2);
                ((AbstractList) this).modCount++;
                return LazyStringArrayList.asByteArray(strRemove);
            default:
                String strRemove2 = this.b.remove(i2);
                ((AbstractList) this).modCount++;
                return LazyStringArrayList.asByteString(strRemove2);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        switch (this.a) {
            case 0:
                Object andReturn = this.b.setAndReturn(i2, (byte[]) obj);
                ((AbstractList) this).modCount++;
                return LazyStringArrayList.asByteArray(andReturn);
            default:
                Object andReturn2 = this.b.setAndReturn(i2, (ByteString) obj);
                ((AbstractList) this).modCount++;
                return LazyStringArrayList.asByteString(andReturn2);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.size();
    }
}
