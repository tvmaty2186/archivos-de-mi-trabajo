package androidx.datastore.preferences.protobuf;

import defpackage.gha;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class t implements Iterator {
    public final ArrayDeque a;
    public ByteString.LeafByteString b;

    public t(ByteString byteString) {
        if (!(byteString instanceof RopeByteString)) {
            this.a = null;
            this.b = (ByteString.LeafByteString) byteString;
            return;
        }
        RopeByteString ropeByteString = (RopeByteString) byteString;
        ArrayDeque arrayDeque = new ArrayDeque(ropeByteString.getTreeDepth());
        this.a = arrayDeque;
        arrayDeque.push(ropeByteString);
        ByteString byteString2 = ropeByteString.left;
        while (byteString2 instanceof RopeByteString) {
            RopeByteString ropeByteString2 = (RopeByteString) byteString2;
            this.a.push(ropeByteString2);
            byteString2 = ropeByteString2.left;
        }
        this.b = (ByteString.LeafByteString) byteString2;
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ByteString.LeafByteString next() {
        ByteString.LeafByteString leafByteString;
        ByteString.LeafByteString leafByteString2 = this.b;
        ByteString.LeafByteString leafByteString3 = null;
        if (leafByteString2 == null) {
            gha.e();
            return null;
        }
        do {
            ArrayDeque arrayDeque = this.a;
            if (arrayDeque != null && !arrayDeque.isEmpty()) {
                ByteString byteString = ((RopeByteString) arrayDeque.pop()).right;
                while (byteString instanceof RopeByteString) {
                    RopeByteString ropeByteString = (RopeByteString) byteString;
                    arrayDeque.push(ropeByteString);
                    byteString = ropeByteString.left;
                }
                leafByteString = (ByteString.LeafByteString) byteString;
            }
            this.b = leafByteString3;
            return leafByteString2;
        } while (leafByteString.isEmpty());
        leafByteString3 = leafByteString;
        this.b = leafByteString3;
        return leafByteString2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.b != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
