package com.crazymaple.im.model;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import defpackage.l2c;
import java.io.ByteArrayOutputStream;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\f\rB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0006H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/crazymaple/im/model/Fossil;", "", "()V", "zValue", "", "applyDelta", "", "source", "delta", "checksum", "", "arr", "Reader", "Writer", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Fossil {

    @NotNull
    public static final Fossil INSTANCE = new Fossil();

    @NotNull
    private static final int[] zValue = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, -1, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, 36, -1, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, -1, -1, -1, 63, -1};

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\r\u001a\u00020\bJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\bJ\u0006\u0010\u0011\u001a\u00020\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/crazymaple/im/model/Fossil$Reader;", "", "a", "", "([B)V", "getA", "()[B", "pos", "", "getPos", "()I", "setPos", "(I)V", "getByte", "getChar", "", "getInt", "haveBytes", "", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Reader {

        @NotNull
        private final byte[] a;
        private int pos;

        public Reader(@NotNull byte[] bArr) {
            bArr.getClass();
            this.a = bArr;
        }

        @NotNull
        public final byte[] getA() {
            return this.a;
        }

        public final int getByte() {
            int i2 = this.pos;
            byte[] bArr = this.a;
            if (i2 < bArr.length) {
                this.pos = i2 + 1;
                return bArr[i2] & 255;
            }
            l2c.i("out of bounds");
            return 0;
        }

        public final char getChar() {
            return (char) getByte();
        }

        public final int getInt() {
            int i2;
            int i3 = 0;
            while (haveBytes() && (i2 = Fossil.zValue[getByte() & 127]) >= 0) {
                i3 = (i3 << 6) + i2;
            }
            this.pos--;
            return i3;
        }

        public final int getPos() {
            return this.pos;
        }

        public final boolean haveBytes() {
            return this.pos < this.a.length;
        }

        public final void setPos(int i2) {
            this.pos = i2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\f\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/crazymaple/im/model/Fossil$Writer;", "", "()V", "a", "Ljava/io/ByteArrayOutputStream;", "putArray", "", "arr", "", "start", "", TtmlNode.END, "toByteArray", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Writer {

        @NotNull
        private final ByteArrayOutputStream a = new ByteArrayOutputStream();

        public final void putArray(@NotNull byte[] arr, int start, int end) {
            arr.getClass();
            if (start < 0 || end > arr.length || start > end) {
                l2c.i("Invalid start or end index");
            } else {
                this.a.write(arr, start, end - start);
            }
        }

        @NotNull
        public final byte[] toByteArray() {
            byte[] byteArray = this.a.toByteArray();
            byteArray.getClass();
            return byteArray;
        }
    }

    private Fossil() {
    }

    @NotNull
    public static final byte[] applyDelta(@NotNull byte[] source, @NotNull byte[] delta) throws Exception {
        source.getClass();
        delta.getClass();
        Reader reader = new Reader(delta);
        int length = source.length;
        int length2 = delta.length;
        int i2 = reader.getInt();
        char c = reader.getChar();
        if (c == '\r' && reader.haveBytes()) {
            c = reader.getChar();
        }
        if (c != '\n') {
            throw new Exception("size integer not terminated by '\\n'");
        }
        Writer writer = new Writer();
        int i3 = 0;
        while (reader.haveBytes()) {
            int i4 = reader.getInt();
            char c2 = reader.getChar();
            if (c2 == '@') {
                int i5 = reader.getInt();
                if (reader.haveBytes() && reader.getChar() != ',') {
                    throw new Exception("copy command not terminated by ','");
                }
                i3 += i4;
                if (i3 > i2) {
                    throw new Exception("copy exceeds output file size");
                }
                int i6 = i4 + i5;
                if (i6 > length) {
                    throw new Exception("copy extends past end of input");
                }
                writer.putArray(source, i5, i6);
            } else {
                if (c2 != ':') {
                    if (c2 != ';') {
                        throw new Exception("unknown delta operator");
                    }
                    byte[] byteArray = writer.toByteArray();
                    if (i4 != ((int) checksum(byteArray))) {
                        throw new Exception("bad checksum");
                    }
                    if (i3 == i2) {
                        return byteArray;
                    }
                    throw new Exception("generated size does not match predicted size");
                }
                i3 += i4;
                if (i3 > i2) {
                    throw new Exception("insert command gives an output larger than predicted");
                }
                if (i4 > length2 - reader.getPos()) {
                    throw new Exception("insert count exceeds size of delta");
                }
                writer.putArray(reader.getA(), reader.getPos(), reader.getPos() + i4);
                reader.setPos(reader.getPos() + i4);
            }
        }
        throw new Exception("unterminated delta");
    }

    public static final long checksum(@NotNull byte[] arr) {
        byte b;
        arr.getClass();
        int length = arr.length;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (length >= 16) {
            int i7 = i2 + (arr[i3] & 255);
            int i8 = i4 + (arr[i3 + 1] & 255);
            int i9 = i5 + (arr[i3 + 2] & 255);
            int i10 = i6 + (arr[i3 + 3] & 255);
            int i11 = i7 + (arr[i3 + 4] & 255);
            int i12 = i8 + (arr[i3 + 5] & 255);
            int i13 = i9 + (arr[i3 + 6] & 255);
            int i14 = i10 + (arr[i3 + 7] & 255);
            int i15 = i11 + (arr[i3 + 8] & 255);
            int i16 = i12 + (arr[i3 + 9] & 255);
            int i17 = i13 + (arr[i3 + 10] & 255);
            int i18 = i14 + (arr[i3 + 11] & 255);
            i2 = i15 + (arr[i3 + 12] & 255);
            i4 = i16 + (arr[i3 + 13] & 255);
            i5 = i17 + (arr[i3 + 14] & 255);
            i6 = i18 + (arr[i3 + 15] & 255);
            i3 += 16;
            length -= 16;
        }
        while (length >= 4) {
            i2 += arr[i3] & 255;
            i4 += arr[i3 + 1] & 255;
            i5 += arr[i3 + 2] & 255;
            i6 += arr[i3 + 3] & 255;
            i3 += 4;
            length -= 4;
        }
        int i19 = (i5 << 8) + (i4 << 16) + (i2 << 24) + i6;
        if (length == 1) {
            b = arr[i3];
        } else {
            if (length != 2) {
                if (length == 3) {
                    i19 = i19 + ((arr[i3 + 2] & 255) << 8) + ((arr[i3 + 1] & 255) << 16);
                    b = arr[i3];
                }
                return ((long) i19) & 4294967295L;
            }
            i19 += (arr[i3 + 1] & 255) << 16;
            b = arr[i3];
        }
        i19 += (b & 255) << 24;
        return ((long) i19) & 4294967295L;
    }
}
