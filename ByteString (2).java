package androidx.datastore.preferences.protobuf;

import defpackage.a23;
import defpackage.bwa;
import defpackage.dv9;
import defpackage.h45;
import defpackage.ij6;
import defpackage.ik;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.js1;
import defpackage.kv0;
import defpackage.l2c;
import defpackage.m53;
import defpackage.nl4;
import defpackage.ov0;
import defpackage.tv;
import defpackage.uo;
import defpackage.v10;
import defpackage.vv0;
import defpackage.x7c;
import defpackage.xj6;
import defpackage.yb1;
import defpackage.yv0;
import defpackage.zg0;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.WritableByteChannel;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ByteString implements Iterable<Byte>, Serializable {
    static final int CONCATENATE_BY_COPY_SIZE = 128;
    public static final ByteString EMPTY = new LiteralByteString(h45.b);
    static final int MAX_READ_FROM_CHUNK_SIZE = 8192;
    static final int MIN_READ_FROM_CHUNK_SIZE = 256;
    private static final int UNSIGNED_BYTE_MASK = 255;
    private static final Comparator<ByteString> UNSIGNED_LEXICOGRAPHICAL_COMPARATOR;
    private static final yv0 byteArrayCopier;
    private static final long serialVersionUID = 1;
    private int hash = 0;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class BoundedByteString extends LiteralByteString {
        private static final long serialVersionUID = 1;
        private final int bytesLength;
        private final int bytesOffset;

        public BoundedByteString(byte[] bArr, int i2, int i3) {
            super(bArr);
            ByteString.checkRange(i2, i2 + i3, bArr.length);
            this.bytesOffset = i2;
            this.bytesLength = i3;
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            throw new InvalidObjectException("BoundedByteStream instances are not to be serialized directly");
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString, androidx.datastore.preferences.protobuf.ByteString
        public byte byteAt(int i2) {
            ByteString.checkIndex(i2, size());
            return this.bytes[this.bytesOffset + i2];
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString, androidx.datastore.preferences.protobuf.ByteString
        public void copyToInternal(byte[] bArr, int i2, int i3, int i4) {
            System.arraycopy(this.bytes, getOffsetIntoBytes() + i2, bArr, i3, i4);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString
        public int getOffsetIntoBytes() {
            return this.bytesOffset;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString, androidx.datastore.preferences.protobuf.ByteString
        public byte internalByteAt(int i2) {
            return this.bytes[this.bytesOffset + i2];
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LiteralByteString, androidx.datastore.preferences.protobuf.ByteString
        public int size() {
            return this.bytesLength;
        }

        public Object writeReplace() {
            return ByteString.wrap(toByteArray());
        }
    }

    static {
        byteArrayCopier = ik.a() ? new xj6(15) : new nl4(5);
        UNSIGNED_LEXICOGRAPHICAL_COMPARATOR = new uo(7);
    }

    private static ByteString balancedConcat(Iterator<ByteString> it, int i2) {
        if (i2 < 1) {
            zg0.p(ij6.k(i2, "length (", ") must be >= 1"));
            return null;
        }
        if (i2 == 1) {
            return it.next();
        }
        int i3 = i2 >>> 1;
        return balancedConcat(it, i3).concat(balancedConcat(it, i2 - i3));
    }

    public static void checkIndex(int i2, int i3) {
        if (((i3 - (i2 + 1)) | i2) < 0) {
            if (i2 < 0) {
                a23.h(dv9.h("Index < 0: ", i2));
            } else {
                a23.h(jl5.e(i2, i3, "Index > length: ", ", "));
            }
        }
    }

    public static int checkRange(int i2, int i3, int i4) {
        int i5 = i3 - i2;
        if ((i2 | i3 | i5 | (i4 - i3)) >= 0) {
            return i5;
        }
        if (i2 < 0) {
            l2c.i(ij6.k(i2, "Beginning index: ", " < 0"));
            return 0;
        }
        if (i3 < i2) {
            l2c.i(jl5.e(i2, i3, "Beginning index larger than ending index: ", ", "));
            return 0;
        }
        l2c.i(jl5.e(i3, i4, "End index: ", " >= "));
        return 0;
    }

    public static ByteString copyFrom(Iterable<ByteString> iterable) {
        int size;
        if (iterable instanceof Collection) {
            size = ((Collection) iterable).size();
        } else {
            Iterator<ByteString> it = iterable.iterator();
            size = 0;
            while (it.hasNext()) {
                it.next();
                size++;
            }
        }
        return size == 0 ? EMPTY : balancedConcat(iterable.iterator(), size);
    }

    public static ByteString copyFromUtf8(String str) {
        return new LiteralByteString(str.getBytes(h45.a));
    }

    public static final ByteString empty() {
        return EMPTY;
    }

    private static int extractHexDigit(String str, int i2) {
        int iHexDigit = hexDigit(str.charAt(i2));
        if (iHexDigit != -1) {
            return iHexDigit;
        }
        StringBuilder sbO = js1.o("Invalid hexString ", str, " must only contain [0-9a-fA-F] but contained ");
        sbO.append(str.charAt(i2));
        sbO.append(" at index ");
        sbO.append(i2);
        throw new NumberFormatException(sbO.toString());
    }

    public static ByteString fromHex(String str) {
        if (str.length() % 2 != 0) {
            StringBuilder sbO = js1.o("Invalid hexString ", str, " of length ");
            sbO.append(str.length());
            sbO.append(" must be even.");
            throw new NumberFormatException(sbO.toString());
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 2;
            bArr[i2] = (byte) (extractHexDigit(str, i3 + 1) | (extractHexDigit(str, i3) << 4));
        }
        return new LiteralByteString(bArr);
    }

    private static int hexDigit(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'A' && c <= 'F') {
            return c - '7';
        }
        if (c < 'a' || c > 'f') {
            return -1;
        }
        return c - 'W';
    }

    public static b newCodedBuilder(int i2) {
        return new b(i2);
    }

    public static d newOutput() {
        return new d(128);
    }

    public static ByteString nioByteString(ByteBuffer byteBuffer) {
        return new NioByteString(byteBuffer);
    }

    private static ByteString readChunk(InputStream inputStream, int i2) throws IOException {
        byte[] bArr = new byte[i2];
        int i3 = 0;
        while (i3 < i2) {
            int i4 = inputStream.read(bArr, i3, i2 - i3);
            if (i4 == -1) {
                break;
            }
            i3 += i4;
        }
        if (i3 == 0) {
            return null;
        }
        return copyFrom(bArr, 0, i3);
    }

    public static ByteString readFrom(InputStream inputStream, int i2, int i3) throws IOException {
        ArrayList arrayList = new ArrayList();
        while (true) {
            ByteString chunk = readChunk(inputStream, i2);
            if (chunk == null) {
                return copyFrom(arrayList);
            }
            arrayList.add(chunk);
            i2 = Math.min(i2 * 2, i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int toInt(byte b) {
        return b & 255;
    }

    private String truncateAndEscapeForDisplay() {
        return size() <= 50 ? tv.l(this) : tv.l(substring(0, 47)).concat("...");
    }

    public static Comparator<ByteString> unsignedLexicographicalComparator() {
        return UNSIGNED_LEXICOGRAPHICAL_COMPARATOR;
    }

    public static ByteString wrap(ByteBuffer byteBuffer) {
        if (!byteBuffer.hasArray()) {
            return new NioByteString(byteBuffer);
        }
        return wrap(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining());
    }

    public abstract ByteBuffer asReadOnlyByteBuffer();

    public abstract List<ByteBuffer> asReadOnlyByteBufferList();

    public abstract byte byteAt(int i2);

    public final ByteString concat(ByteString byteString) {
        if (Integer.MAX_VALUE - size() >= byteString.size()) {
            return RopeByteString.concatenate(this, byteString);
        }
        zg0.h(size(), byteString.size());
        return null;
    }

    public abstract void copyTo(ByteBuffer byteBuffer);

    @Deprecated
    public final void copyTo(byte[] bArr, int i2, int i3, int i4) {
        checkRange(i2, i2 + i4, size());
        checkRange(i3, i3 + i4, bArr.length);
        if (i4 > 0) {
            copyToInternal(bArr, i2, i3, i4);
        }
    }

    public abstract void copyToInternal(byte[] bArr, int i2, int i3, int i4);

    public final boolean endsWith(ByteString byteString) {
        return size() >= byteString.size() && substring(size() - byteString.size()).equals(byteString);
    }

    public abstract boolean equals(Object obj);

    public abstract int getTreeDepth();

    public final int hashCode() {
        int iPartialHash = this.hash;
        if (iPartialHash == 0) {
            int size = size();
            iPartialHash = partialHash(size, 0, size);
            if (iPartialHash == 0) {
                iPartialHash = 1;
            }
            this.hash = iPartialHash;
        }
        return iPartialHash;
    }

    public abstract byte internalByteAt(int i2);

    public abstract boolean isBalanced();

    public final boolean isEmpty() {
        return size() == 0;
    }

    public abstract boolean isValidUtf8();

    @Override // java.lang.Iterable
    public Iterator<Byte> iterator() {
        return new vv0(this);
    }

    public abstract yb1 newCodedInput();

    public abstract InputStream newInput();

    public abstract int partialHash(int i2, int i3, int i4);

    public abstract int partialIsValidUtf8(int i2, int i3, int i4);

    public final int peekCachedHashCode() {
        return this.hash;
    }

    public abstract int size();

    public final boolean startsWith(ByteString byteString) {
        return size() >= byteString.size() && substring(0, byteString.size()).equals(byteString);
    }

    public final ByteString substring(int i2) {
        return substring(i2, size());
    }

    public abstract ByteString substring(int i2, int i3);

    public final byte[] toByteArray() {
        int size = size();
        if (size == 0) {
            return h45.b;
        }
        byte[] bArr = new byte[size];
        copyToInternal(bArr, 0, 0, size);
        return bArr;
    }

    public final String toString() {
        Locale locale = Locale.ROOT;
        String hexString = Integer.toHexString(System.identityHashCode(this));
        int size = size();
        return dv9.l(v10.l(size, "<ByteString@", hexString, " size=", " contents=\""), truncateAndEscapeForDisplay(), "\">");
    }

    public abstract String toStringInternal(Charset charset);

    public final String toStringUtf8() {
        return toString(h45.a);
    }

    public abstract void writeTo(OutputStream outputStream) throws IOException;

    public final void writeTo(OutputStream outputStream, int i2, int i3) throws IOException {
        checkRange(i2, i2 + i3, size());
        if (i3 > 0) {
            writeToInternal(outputStream, i2, i3);
        }
    }

    public abstract void writeTo(ov0 ov0Var) throws IOException;

    public abstract void writeToInternal(OutputStream outputStream, int i2, int i3) throws IOException;

    public abstract void writeToReverse(ov0 ov0Var) throws IOException;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static abstract class LeafByteString extends ByteString {
        private static final long serialVersionUID = 1;

        public /* synthetic */ LeafByteString(vv0 vv0Var) {
            this();
        }

        public abstract boolean equalsRange(ByteString byteString, int i2, int i3);

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final int getTreeDepth() {
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final boolean isBalanced() {
            return true;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString, java.lang.Iterable
        public /* bridge */ /* synthetic */ Iterator<Byte> iterator() {
            return super.iterator();
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public void writeToReverse(ov0 ov0Var) throws IOException {
            writeTo(ov0Var);
        }

        private LeafByteString() {
        }
    }

    public static d newOutput(int i2) {
        return new d(i2);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes3.dex */
    public static final class NioByteString extends LeafByteString {
        private final ByteBuffer buffer;

        public NioByteString(ByteBuffer byteBuffer) {
            super(null);
            h45.a(byteBuffer, "buffer");
            this.buffer = byteBuffer.slice().order(ByteOrder.nativeOrder());
        }

        private void readObject(ObjectInputStream objectInputStream) throws IOException {
            throw new InvalidObjectException("NioByteString instances are not to be serialized directly");
        }

        private Object writeReplace() {
            return ByteString.copyFrom(this.buffer.slice());
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public ByteBuffer asReadOnlyByteBuffer() {
            return this.buffer.asReadOnlyBuffer();
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public List<ByteBuffer> asReadOnlyByteBufferList() {
            return Collections.singletonList(asReadOnlyByteBuffer());
        }

        public final ByteBuffer b(int i2, int i3) {
            if (i2 < this.buffer.position() || i3 > this.buffer.limit() || i2 > i3) {
                m53.j("Invalid indices [%d, %d]", new Object[]{Integer.valueOf(i2), Integer.valueOf(i3)});
                return null;
            }
            ByteBuffer byteBufferSlice = this.buffer.slice();
            byteBufferSlice.position(i2 - this.buffer.position());
            byteBufferSlice.limit(i3 - this.buffer.position());
            return byteBufferSlice;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public byte byteAt(int i2) {
            try {
                return this.buffer.get(i2);
            } catch (ArrayIndexOutOfBoundsException e) {
                throw e;
            } catch (IndexOutOfBoundsException e2) {
                a23.h(e2.getMessage());
                return (byte) 0;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public void copyTo(ByteBuffer byteBuffer) {
            byteBuffer.put(this.buffer.slice());
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public void copyToInternal(byte[] bArr, int i2, int i3, int i4) {
            ByteBuffer byteBufferSlice = this.buffer.slice();
            byteBufferSlice.position(i2);
            byteBufferSlice.get(bArr, i3, i4);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ByteString)) {
                return false;
            }
            ByteString byteString = (ByteString) obj;
            if (size() != byteString.size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (obj instanceof NioByteString) {
                return this.buffer.equals(((NioByteString) obj).buffer);
            }
            return obj instanceof RopeByteString ? obj.equals(this) : this.buffer.equals(byteString.asReadOnlyByteBuffer());
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LeafByteString
        public boolean equalsRange(ByteString byteString, int i2, int i3) {
            return substring(0, i3).equals(byteString.substring(i2, i3 + i2));
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public byte internalByteAt(int i2) {
            return byteAt(i2);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public boolean isValidUtf8() {
            ByteBuffer byteBuffer = this.buffer;
            return a0.a.a0(0, byteBuffer.position(), byteBuffer.remaining(), byteBuffer) == 0;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public yb1 newCodedInput() {
            ByteBuffer byteBuffer = this.buffer;
            if (byteBuffer.hasArray()) {
                return yb1.f(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining(), true);
            }
            if (byteBuffer.isDirect() && bwa.d) {
                return new h(byteBuffer);
            }
            int iRemaining = byteBuffer.remaining();
            byte[] bArr = new byte[iRemaining];
            byteBuffer.duplicate().get(bArr);
            return yb1.f(bArr, 0, iRemaining, true);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public InputStream newInput() {
            return new c(this);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public int partialHash(int i2, int i3, int i4) {
            for (int i5 = i3; i5 < i3 + i4; i5++) {
                i2 = (i2 * 31) + this.buffer.get(i5);
            }
            return i2;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public int partialIsValidUtf8(int i2, int i3, int i4) {
            ByteBuffer byteBuffer = this.buffer;
            return a0.a.a0(i2, i3, i4 + i3, byteBuffer);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public int size() {
            return this.buffer.remaining();
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public ByteString substring(int i2, int i3) {
            try {
                return new NioByteString(b(i2, i3));
            } catch (ArrayIndexOutOfBoundsException e) {
                throw e;
            } catch (IndexOutOfBoundsException e2) {
                a23.h(e2.getMessage());
                return null;
            }
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public String toStringInternal(Charset charset) {
            byte[] byteArray;
            int length;
            int iPosition;
            if (this.buffer.hasArray()) {
                byteArray = this.buffer.array();
                iPosition = this.buffer.position() + this.buffer.arrayOffset();
                length = this.buffer.remaining();
            } else {
                byteArray = toByteArray();
                length = byteArray.length;
                iPosition = 0;
            }
            return new String(byteArray, iPosition, length, charset);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public void writeTo(ov0 ov0Var) throws IOException {
            ov0Var.a(this.buffer.slice());
        }

        /* JADX WARN: Code duplicated, block: B:21:0x006b A[Catch: all -> 0x0047, TryCatch #1 {all -> 0x0047, blocks: (B:7:0x002b, B:9:0x0031, B:12:0x004a, B:14:0x0053, B:16:0x005b, B:20:0x0067, B:21:0x006b, B:26:0x0089, B:28:0x008c, B:33:0x00a3, B:35:0x00a9, B:30:0x0095, B:32:0x009b, B:24:0x0080), top: B:43:0x002b }] */
        /* JADX WARN: Code duplicated, block: B:23:0x007f  */
        /* JADX WARN: Code duplicated, block: B:24:0x0080 A[Catch: all -> 0x0047, TryCatch #1 {all -> 0x0047, blocks: (B:7:0x002b, B:9:0x0031, B:12:0x004a, B:14:0x0053, B:16:0x005b, B:20:0x0067, B:21:0x006b, B:26:0x0089, B:28:0x008c, B:33:0x00a3, B:35:0x00a9, B:30:0x0095, B:32:0x009b, B:24:0x0080), top: B:43:0x002b }] */
        /* JADX WARN: Code duplicated, block: B:30:0x0095 A[Catch: all -> 0x0047, TryCatch #1 {all -> 0x0047, blocks: (B:7:0x002b, B:9:0x0031, B:12:0x004a, B:14:0x0053, B:16:0x005b, B:20:0x0067, B:21:0x006b, B:26:0x0089, B:28:0x008c, B:33:0x00a3, B:35:0x00a9, B:30:0x0095, B:32:0x009b, B:24:0x0080), top: B:43:0x002b }] */
        /* JADX WARN: Code duplicated, block: B:32:0x009b A[Catch: all -> 0x0047, TryCatch #1 {all -> 0x0047, blocks: (B:7:0x002b, B:9:0x0031, B:12:0x004a, B:14:0x0053, B:16:0x005b, B:20:0x0067, B:21:0x006b, B:26:0x0089, B:28:0x008c, B:33:0x00a3, B:35:0x00a9, B:30:0x0095, B:32:0x009b, B:24:0x0080), top: B:43:0x002b }] */
        /* JADX WARN: Code duplicated, block: B:35:0x00a9 A[Catch: all -> 0x0047, LOOP:0: B:33:0x00a3->B:35:0x00a9, LOOP_END, TRY_LEAVE, TryCatch #1 {all -> 0x0047, blocks: (B:7:0x002b, B:9:0x0031, B:12:0x004a, B:14:0x0053, B:16:0x005b, B:20:0x0067, B:21:0x006b, B:26:0x0089, B:28:0x008c, B:33:0x00a3, B:35:0x00a9, B:30:0x0095, B:32:0x009b, B:24:0x0080), top: B:43:0x002b }] */
        @Override // androidx.datastore.preferences.protobuf.ByteString
        public void writeToInternal(OutputStream outputStream, int i2, int i3) throws IOException {
            int iMax;
            ThreadLocal threadLocal;
            SoftReference softReference;
            int length;
            WritableByteChannel writableByteChannel;
            if (this.buffer.hasArray()) {
                outputStream.write(this.buffer.array(), this.buffer.position() + this.buffer.arrayOffset() + i2, i3);
                return;
            }
            ByteBuffer byteBufferB = b(i2, i3 + i2);
            ThreadLocal threadLocal2 = kv0.a;
            int iPosition = byteBufferB.position();
            try {
                if (byteBufferB.hasArray()) {
                    outputStream.write(byteBufferB.array(), byteBufferB.arrayOffset() + byteBufferB.position(), byteBufferB.remaining());
                } else {
                    long j = kv0.c;
                    byte[] bArr = null;
                    if (j < 0 || !kv0.b.isInstance(outputStream)) {
                        iMax = Math.max(byteBufferB.remaining(), 1024);
                        threadLocal = kv0.a;
                        softReference = (SoftReference) threadLocal.get();
                        if (softReference == null) {
                            bArr = (byte[]) softReference.get();
                        }
                        if (bArr != null || ((length = bArr.length) < iMax && length < iMax * 0.5f)) {
                            bArr = new byte[iMax];
                            if (iMax <= 16384) {
                                threadLocal.set(new SoftReference(bArr));
                            }
                        }
                        while (byteBufferB.hasRemaining()) {
                            int iMin = Math.min(byteBufferB.remaining(), bArr.length);
                            byteBufferB.get(bArr, 0, iMin);
                            outputStream.write(bArr, 0, iMin);
                        }
                    } else {
                        try {
                            writableByteChannel = (WritableByteChannel) bwa.c.l(j, outputStream);
                        } catch (ClassCastException unused) {
                            writableByteChannel = null;
                        }
                        if (writableByteChannel != null) {
                            writableByteChannel.write(byteBufferB);
                        } else {
                            iMax = Math.max(byteBufferB.remaining(), 1024);
                            threadLocal = kv0.a;
                            softReference = (SoftReference) threadLocal.get();
                            if (softReference == null) {
                                bArr = (byte[]) softReference.get();
                            }
                            if (bArr != null) {
                                bArr = new byte[iMax];
                                if (iMax <= 16384) {
                                    threadLocal.set(new SoftReference(bArr));
                                }
                            } else {
                                bArr = new byte[iMax];
                                if (iMax <= 16384) {
                                    threadLocal.set(new SoftReference(bArr));
                                }
                            }
                            while (byteBufferB.hasRemaining()) {
                                int iMin2 = Math.min(byteBufferB.remaining(), bArr.length);
                                byteBufferB.get(bArr, 0, iMin2);
                                outputStream.write(bArr, 0, iMin2);
                            }
                        }
                    }
                }
            } finally {
                byteBufferB.position(iPosition);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public void writeTo(OutputStream outputStream) throws IOException {
            outputStream.write(toByteArray());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class LiteralByteString extends LeafByteString {
        private static final long serialVersionUID = 1;
        protected final byte[] bytes;

        public LiteralByteString(byte[] bArr) {
            super(null);
            bArr.getClass();
            this.bytes = bArr;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final ByteBuffer asReadOnlyByteBuffer() {
            return ByteBuffer.wrap(this.bytes, getOffsetIntoBytes(), size()).asReadOnlyBuffer();
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final List<ByteBuffer> asReadOnlyByteBufferList() {
            return Collections.singletonList(asReadOnlyByteBuffer());
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public byte byteAt(int i2) {
            return this.bytes[i2];
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final void copyTo(ByteBuffer byteBuffer) {
            byteBuffer.put(this.bytes, getOffsetIntoBytes(), size());
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public void copyToInternal(byte[] bArr, int i2, int i3, int i4) {
            System.arraycopy(this.bytes, i2, bArr, i3, i4);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof ByteString) || size() != ((ByteString) obj).size()) {
                return false;
            }
            if (size() == 0) {
                return true;
            }
            if (!(obj instanceof LiteralByteString)) {
                return obj.equals(this);
            }
            LiteralByteString literalByteString = (LiteralByteString) obj;
            int iPeekCachedHashCode = peekCachedHashCode();
            int iPeekCachedHashCode2 = literalByteString.peekCachedHashCode();
            if (iPeekCachedHashCode == 0 || iPeekCachedHashCode2 == 0 || iPeekCachedHashCode == iPeekCachedHashCode2) {
                return equalsRange(literalByteString, 0, size());
            }
            return false;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString.LeafByteString
        public final boolean equalsRange(ByteString byteString, int i2, int i3) {
            if (i3 > byteString.size()) {
                x7c.r(i3, size());
                return false;
            }
            int i4 = i2 + i3;
            if (i4 > byteString.size()) {
                j2b.f(byteString.size(), jl5.m(i2, i3, "Ran off end of other: ", ", ", ", "));
                return false;
            }
            if (!(byteString instanceof LiteralByteString)) {
                return byteString.substring(i2, i4).equals(substring(0, i3));
            }
            LiteralByteString literalByteString = (LiteralByteString) byteString;
            byte[] bArr = this.bytes;
            byte[] bArr2 = literalByteString.bytes;
            int offsetIntoBytes = getOffsetIntoBytes() + i3;
            int offsetIntoBytes2 = getOffsetIntoBytes();
            int offsetIntoBytes3 = literalByteString.getOffsetIntoBytes() + i2;
            while (offsetIntoBytes2 < offsetIntoBytes) {
                if (bArr[offsetIntoBytes2] != bArr2[offsetIntoBytes3]) {
                    return false;
                }
                offsetIntoBytes2++;
                offsetIntoBytes3++;
            }
            return true;
        }

        public int getOffsetIntoBytes() {
            return 0;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public byte internalByteAt(int i2) {
            return this.bytes[i2];
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final boolean isValidUtf8() {
            int offsetIntoBytes = getOffsetIntoBytes();
            return a0.a.b0(0, offsetIntoBytes, size() + offsetIntoBytes, this.bytes) == 0;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final yb1 newCodedInput() {
            return yb1.f(this.bytes, getOffsetIntoBytes(), size(), true);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final InputStream newInput() {
            return new ByteArrayInputStream(this.bytes, getOffsetIntoBytes(), size());
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final int partialHash(int i2, int i3, int i4) {
            byte[] bArr = this.bytes;
            int offsetIntoBytes = getOffsetIntoBytes() + i3;
            Charset charset = h45.a;
            for (int i5 = offsetIntoBytes; i5 < offsetIntoBytes + i4; i5++) {
                i2 = (i2 * 31) + bArr[i5];
            }
            return i2;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final int partialIsValidUtf8(int i2, int i3, int i4) {
            int offsetIntoBytes = getOffsetIntoBytes() + i3;
            byte[] bArr = this.bytes;
            return a0.a.b0(i2, offsetIntoBytes, i4 + offsetIntoBytes, bArr);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public int size() {
            return this.bytes.length;
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final ByteString substring(int i2, int i3) {
            int iCheckRange = ByteString.checkRange(i2, i3, size());
            return iCheckRange == 0 ? ByteString.EMPTY : new BoundedByteString(this.bytes, getOffsetIntoBytes() + i2, iCheckRange);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final String toStringInternal(Charset charset) {
            return new String(this.bytes, getOffsetIntoBytes(), size(), charset);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final void writeTo(ov0 ov0Var) throws IOException {
            ov0Var.b(this.bytes, getOffsetIntoBytes(), size());
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final void writeToInternal(OutputStream outputStream, int i2, int i3) throws IOException {
            outputStream.write(this.bytes, getOffsetIntoBytes() + i2, i3);
        }

        @Override // androidx.datastore.preferences.protobuf.ByteString
        public final void writeTo(OutputStream outputStream) throws IOException {
            outputStream.write(toByteArray());
        }
    }

    public void copyTo(byte[] bArr, int i2) {
        copyTo(bArr, 0, i2, size());
    }

    public static ByteString readFrom(InputStream inputStream, int i2) throws IOException {
        return readFrom(inputStream, i2, i2);
    }

    public static ByteString readFrom(InputStream inputStream) throws IOException {
        return readFrom(inputStream, 256, 8192);
    }

    public static ByteString wrap(byte[] bArr) {
        return new LiteralByteString(bArr);
    }

    public static ByteString wrap(byte[] bArr, int i2, int i3) {
        return new BoundedByteString(bArr, i2, i3);
    }

    public final String toString(Charset charset) {
        return size() == 0 ? "" : toStringInternal(charset);
    }

    public final String toString(String str) throws UnsupportedEncodingException {
        try {
            return toString(Charset.forName(str));
        } catch (UnsupportedCharsetException e) {
            UnsupportedEncodingException unsupportedEncodingException = new UnsupportedEncodingException(str);
            unsupportedEncodingException.initCause(e);
            throw unsupportedEncodingException;
        }
    }

    public static ByteString copyFrom(byte[] bArr) {
        return copyFrom(bArr, 0, bArr.length);
    }

    public static ByteString copyFrom(ByteBuffer byteBuffer, int i2) {
        checkRange(0, i2, byteBuffer.remaining());
        byte[] bArr = new byte[i2];
        byteBuffer.get(bArr);
        return new LiteralByteString(bArr);
    }

    public static ByteString copyFrom(ByteBuffer byteBuffer) {
        return copyFrom(byteBuffer, byteBuffer.remaining());
    }

    public static ByteString copyFrom(String str, String str2) throws UnsupportedEncodingException {
        return new LiteralByteString(str.getBytes(str2));
    }

    public static ByteString copyFrom(String str, Charset charset) {
        return new LiteralByteString(str.getBytes(charset));
    }

    public static ByteString copyFrom(byte[] bArr, int i2, int i3) {
        checkRange(i2, i2 + i3, bArr.length);
        return new LiteralByteString(byteArrayCopier.copyFrom(bArr, i2, i3));
    }
}
