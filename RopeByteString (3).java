package com.explorestack.protobuf;

import defpackage.gha;
import defpackage.nv0;
import defpackage.ug5;
import io.bidmachine.protobuf.EventTypeExtended;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
final class RopeByteString extends ByteString {
    static final int[] minLengthByDepth = {1, 1, 2, 3, 5, 8, 13, 21, 34, 55, 89, 144, 233, 377, EventTypeExtended.EVENT_TYPE_EXTENDED_RESUME_VALUE, 987, 1597, 2584, 4181, 6765, 10946, 17711, 28657, 46368, 75025, 121393, 196418, 317811, 514229, 832040, 1346269, 2178309, 3524578, 5702887, 9227465, 14930352, 24157817, 39088169, 63245986, 102334155, 165580141, 267914296, 433494437, 701408733, 1134903170, 1836311903, Integer.MAX_VALUE};
    private static final long serialVersionUID = 1;
    private final ByteString left;
    private final int leftLength;
    private final ByteString right;
    private final int totalLength;
    private final int treeDepth;

    public RopeByteString(ByteString byteString, ByteString byteString2) {
        this.left = byteString;
        this.right = byteString2;
        int size = byteString.size();
        this.leftLength = size;
        this.totalLength = byteString2.size() + size;
        this.treeDepth = Math.max(byteString.getTreeDepth(), byteString2.getTreeDepth()) + 1;
    }

    public static ByteString concatenate(ByteString byteString, ByteString byteString2) {
        if (byteString2.size() == 0) {
            return byteString;
        }
        if (byteString.size() == 0) {
            return byteString2;
        }
        int size = byteString2.size() + byteString.size();
        if (size < 128) {
            int size2 = byteString.size();
            int size3 = byteString2.size();
            byte[] bArr = new byte[size2 + size3];
            byteString.copyTo(bArr, 0, 0, size2);
            byteString2.copyTo(bArr, 0, size2, size3);
            return ByteString.wrap(bArr);
        }
        if (byteString instanceof RopeByteString) {
            RopeByteString ropeByteString = (RopeByteString) byteString;
            if (byteString2.size() + ropeByteString.right.size() < 128) {
                ByteString byteString3 = ropeByteString.right;
                int size4 = byteString3.size();
                int size5 = byteString2.size();
                byte[] bArr2 = new byte[size4 + size5];
                byteString3.copyTo(bArr2, 0, 0, size4);
                byteString2.copyTo(bArr2, 0, size4, size5);
                return new RopeByteString(ropeByteString.left, ByteString.wrap(bArr2));
            }
            if (ropeByteString.left.getTreeDepth() > ropeByteString.right.getTreeDepth() && ropeByteString.getTreeDepth() > byteString2.getTreeDepth()) {
                return new RopeByteString(ropeByteString.left, new RopeByteString(ropeByteString.right, byteString2));
            }
        }
        if (size >= minLength(Math.max(byteString.getTreeDepth(), byteString2.getTreeDepth()) + 1)) {
            return new RopeByteString(byteString, byteString2);
        }
        v4 v4Var = new v4();
        v4Var.a(byteString);
        v4Var.a(byteString2);
        ArrayDeque arrayDeque = v4Var.a;
        ByteString ropeByteString2 = (ByteString) arrayDeque.pop();
        while (!arrayDeque.isEmpty()) {
            ropeByteString2 = new RopeByteString((ByteString) arrayDeque.pop(), ropeByteString2, null);
        }
        return ropeByteString2;
    }

    public static int minLength(int i2) {
        int[] iArr = minLengthByDepth;
        if (i2 >= iArr.length) {
            return Integer.MAX_VALUE;
        }
        return iArr[i2];
    }

    public static RopeByteString newInstanceForTest(ByteString byteString, ByteString byteString2) {
        return new RopeByteString(byteString, byteString2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("RopeByteStream instances are not to be serialized directly");
    }

    @Override // com.explorestack.protobuf.ByteString
    public ByteBuffer asReadOnlyByteBuffer() {
        return ByteBuffer.wrap(toByteArray()).asReadOnlyBuffer();
    }

    @Override // com.explorestack.protobuf.ByteString
    public List<ByteBuffer> asReadOnlyByteBufferList() {
        ArrayList arrayList = new ArrayList();
        ArrayDeque arrayDeque = new ArrayDeque(getTreeDepth());
        arrayDeque.push(this);
        ByteString byteString = this.left;
        while (byteString instanceof RopeByteString) {
            RopeByteString ropeByteString = (RopeByteString) byteString;
            arrayDeque.push(ropeByteString);
            byteString = ropeByteString.left;
        }
        ByteString.LeafByteString leafByteString = (ByteString.LeafByteString) byteString;
        while (true) {
            if (!(leafByteString != null)) {
                return arrayList;
            }
            ByteString.LeafByteString leafByteString2 = null;
            if (leafByteString == null) {
                gha.e();
                return null;
            }
            while (!arrayDeque.isEmpty()) {
                ByteString byteString2 = ((RopeByteString) arrayDeque.pop()).right;
                while (byteString2 instanceof RopeByteString) {
                    RopeByteString ropeByteString2 = (RopeByteString) byteString2;
                    arrayDeque.push(ropeByteString2);
                    byteString2 = ropeByteString2.left;
                }
                ByteString.LeafByteString leafByteString3 = (ByteString.LeafByteString) byteString2;
                if (!leafByteString3.isEmpty()) {
                    leafByteString2 = leafByteString3;
                    break;
                }
            }
            arrayList.add(leafByteString.asReadOnlyByteBuffer());
            leafByteString = leafByteString2;
        }
    }

    @Override // com.explorestack.protobuf.ByteString
    public byte byteAt(int i2) {
        ByteString.checkIndex(i2, this.totalLength);
        return internalByteAt(i2);
    }

    @Override // com.explorestack.protobuf.ByteString
    public void copyTo(ByteBuffer byteBuffer) {
        this.left.copyTo(byteBuffer);
        this.right.copyTo(byteBuffer);
    }

    @Override // com.explorestack.protobuf.ByteString
    public void copyToInternal(byte[] bArr, int i2, int i3, int i4) {
        int i5 = i2 + i4;
        int i6 = this.leftLength;
        if (i5 <= i6) {
            this.left.copyToInternal(bArr, i2, i3, i4);
        } else {
            if (i2 >= i6) {
                this.right.copyToInternal(bArr, i2 - i6, i3, i4);
                return;
            }
            int i7 = i6 - i2;
            this.left.copyToInternal(bArr, i2, i3, i7);
            this.right.copyToInternal(bArr, 0, i3 + i7, i4 - i7);
        }
    }

    @Override // com.explorestack.protobuf.ByteString
    public boolean equals(Object obj) {
        ByteString.LeafByteString leafByteStringA;
        if (obj == this) {
            return true;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            if (this.totalLength == byteString.size()) {
                if (this.totalLength == 0) {
                    return true;
                }
                int iPeekCachedHashCode = peekCachedHashCode();
                int iPeekCachedHashCode2 = byteString.peekCachedHashCode();
                if (iPeekCachedHashCode == 0 || iPeekCachedHashCode2 == 0 || iPeekCachedHashCode == iPeekCachedHashCode2) {
                    w4 w4Var = new w4(this);
                    ByteString.LeafByteString leafByteStringA2 = w4Var.next();
                    w4 w4Var2 = new w4(byteString);
                    ByteString.LeafByteString leafByteStringA3 = w4Var2.next();
                    int i2 = 0;
                    int i3 = 0;
                    int i4 = 0;
                    while (true) {
                        int size = leafByteStringA2.size() - i2;
                        int size2 = leafByteStringA3.size() - i3;
                        int iMin = Math.min(size, size2);
                        if (!(i2 == 0 ? leafByteStringA2.equalsRange(leafByteStringA3, i3, iMin) : leafByteStringA3.equalsRange(leafByteStringA2, i2, iMin))) {
                            break;
                        }
                        i4 += iMin;
                        int i5 = this.totalLength;
                        if (i4 >= i5) {
                            if (i4 == i5) {
                                return true;
                            }
                            com.facebook.g0.e();
                            return false;
                        }
                        if (iMin == size) {
                            leafByteStringA = w4Var.next();
                            i2 = 0;
                        } else {
                            i2 += iMin;
                        }
                        if (iMin == size2) {
                            leafByteStringA2 = leafByteStringA2;
                            leafByteStringA2 = leafByteStringA;
                            leafByteStringA3 = w4Var2.next();
                            i3 = 0;
                        } else {
                            leafByteStringA2 = leafByteStringA2;
                            leafByteStringA2 = leafByteStringA;
                            i3 += iMin;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.explorestack.protobuf.ByteString
    public int getTreeDepth() {
        return this.treeDepth;
    }

    @Override // com.explorestack.protobuf.ByteString
    public byte internalByteAt(int i2) {
        int i3 = this.leftLength;
        return i2 < i3 ? this.left.internalByteAt(i2) : this.right.internalByteAt(i2 - i3);
    }

    @Override // com.explorestack.protobuf.ByteString
    public boolean isBalanced() {
        return this.totalLength >= minLength(this.treeDepth);
    }

    @Override // com.explorestack.protobuf.ByteString
    public boolean isValidUtf8() {
        int iPartialIsValidUtf8 = this.left.partialIsValidUtf8(0, 0, this.leftLength);
        ByteString byteString = this.right;
        return byteString.partialIsValidUtf8(iPartialIsValidUtf8, 0, byteString.size()) == 0;
    }

    @Override // com.explorestack.protobuf.ByteString, java.lang.Iterable
    /* JADX INFO: renamed from: iterator */
    public Iterator<Byte> iterator2() {
        return new u4(this);
    }

    @Override // com.explorestack.protobuf.ByteString
    public j newCodedInput() {
        List<ByteBuffer> listAsReadOnlyByteBufferList = asReadOnlyByteBufferList();
        int i2 = 0;
        int i3 = 0;
        int iRemaining = 0;
        for (ByteBuffer byteBuffer : listAsReadOnlyByteBufferList) {
            iRemaining += byteBuffer.remaining();
            i3 = byteBuffer.hasArray() ? i3 | 1 : byteBuffer.isDirect() ? i3 | 2 : i3 | 4;
        }
        if (i3 == 2) {
            g gVar = new g();
            gVar.f847h = Integer.MAX_VALUE;
            gVar.f = iRemaining;
            gVar.c = listAsReadOnlyByteBufferList;
            gVar.d = listAsReadOnlyByteBufferList.iterator();
            gVar.j = 0;
            if (iRemaining != 0) {
                gVar.S();
                return gVar;
            }
            gVar.e = w3.d;
            gVar.k = 0L;
            gVar.l = 0L;
            gVar.m = 0L;
            return gVar;
        }
        ug5 ug5Var = new ug5(i2);
        ug5Var.b = listAsReadOnlyByteBufferList.iterator();
        ug5Var.d = 0;
        for (ByteBuffer byteBuffer2 : listAsReadOnlyByteBufferList) {
            ug5Var.d++;
        }
        ug5Var.e = -1;
        if (!ug5Var.d()) {
            ug5Var.c = w3.d;
            ug5Var.e = 0;
            ug5Var.f = 0;
            ug5Var.j = 0L;
        }
        return j.h(ug5Var);
    }

    @Override // com.explorestack.protobuf.ByteString
    public InputStream newInput() {
        return new x4(this);
    }

    @Override // com.explorestack.protobuf.ByteString
    public int partialHash(int i2, int i3, int i4) {
        int i5 = i3 + i4;
        int i6 = this.leftLength;
        if (i5 <= i6) {
            return this.left.partialHash(i2, i3, i4);
        }
        if (i3 >= i6) {
            return this.right.partialHash(i2, i3 - i6, i4);
        }
        int i7 = i6 - i3;
        return this.right.partialHash(this.left.partialHash(i2, i3, i7), 0, i4 - i7);
    }

    @Override // com.explorestack.protobuf.ByteString
    public int partialIsValidUtf8(int i2, int i3, int i4) {
        int i5 = i3 + i4;
        int i6 = this.leftLength;
        if (i5 <= i6) {
            return this.left.partialIsValidUtf8(i2, i3, i4);
        }
        if (i3 >= i6) {
            return this.right.partialIsValidUtf8(i2, i3 - i6, i4);
        }
        int i7 = i6 - i3;
        return this.right.partialIsValidUtf8(this.left.partialIsValidUtf8(i2, i3, i7), 0, i4 - i7);
    }

    @Override // com.explorestack.protobuf.ByteString
    public int size() {
        return this.totalLength;
    }

    @Override // com.explorestack.protobuf.ByteString
    public ByteString substring(int i2, int i3) {
        int iCheckRange = ByteString.checkRange(i2, i3, this.totalLength);
        if (iCheckRange == 0) {
            return ByteString.EMPTY;
        }
        if (iCheckRange == this.totalLength) {
            return this;
        }
        int i4 = this.leftLength;
        if (i3 <= i4) {
            return this.left.substring(i2, i3);
        }
        return i2 >= i4 ? this.right.substring(i2 - i4, i3 - i4) : new RopeByteString(this.left.substring(i2), this.right.substring(0, i3 - this.leftLength));
    }

    @Override // com.explorestack.protobuf.ByteString
    public String toStringInternal(Charset charset) {
        return new String(toByteArray(), charset);
    }

    public Object writeReplace() {
        return ByteString.wrap(toByteArray());
    }

    @Override // com.explorestack.protobuf.ByteString
    public void writeTo(OutputStream outputStream) throws IOException {
        this.left.writeTo(outputStream);
        this.right.writeTo(outputStream);
    }

    @Override // com.explorestack.protobuf.ByteString
    public void writeToInternal(OutputStream outputStream, int i2, int i3) throws IOException {
        int i4 = i2 + i3;
        int i5 = this.leftLength;
        if (i4 <= i5) {
            this.left.writeToInternal(outputStream, i2, i3);
        } else {
            if (i2 >= i5) {
                this.right.writeToInternal(outputStream, i2 - i5, i3);
                return;
            }
            int i6 = i5 - i2;
            this.left.writeToInternal(outputStream, i2, i6);
            this.right.writeToInternal(outputStream, 0, i3 - i6);
        }
    }

    @Override // com.explorestack.protobuf.ByteString
    public void writeToReverse(nv0 nv0Var) throws IOException {
        this.right.writeToReverse(nv0Var);
        this.left.writeToReverse(nv0Var);
    }

    @Override // com.explorestack.protobuf.ByteString
    public void writeTo(nv0 nv0Var) throws IOException {
        this.left.writeTo(nv0Var);
        this.right.writeTo(nv0Var);
    }

    public /* synthetic */ RopeByteString(ByteString byteString, ByteString byteString2, u4 u4Var) {
        this(byteString, byteString2);
    }
}
