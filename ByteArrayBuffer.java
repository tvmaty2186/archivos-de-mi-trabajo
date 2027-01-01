package org.apache.http.util;

import com.applovin.shadow.okio.Utf8;
import defpackage.jl5;
import defpackage.js1;
import defpackage.l57;
import defpackage.yk7;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ByteArrayBuffer implements Serializable {
    private static final long serialVersionUID = 4359112959524048036L;
    private byte[] buffer;
    private int len;

    public ByteArrayBuffer(int i2) {
        yk7.F(i2, "Buffer capacity");
        this.buffer = new byte[i2];
    }

    private void expand(int i2) {
        byte[] bArr = new byte[Math.max(this.buffer.length << 1, i2)];
        System.arraycopy(this.buffer, 0, bArr, 0, this.len);
        this.buffer = bArr;
    }

    public void append(char[] cArr, int i2, int i3) {
        int i4;
        if (cArr == null) {
            return;
        }
        if (i2 < 0 || i2 > cArr.length || i3 < 0 || (i4 = i2 + i3) < 0 || i4 > cArr.length) {
            l57.l(cArr.length, jl5.m(i2, i3, "off: ", " len: ", " b.length: "));
            return;
        }
        if (i3 == 0) {
            return;
        }
        int i5 = this.len;
        int i6 = i3 + i5;
        if (i6 > this.buffer.length) {
            expand(i6);
        }
        while (i5 < i6) {
            char c = cArr[i2];
            if ((c < ' ' || c > '~') && ((c < 160 || c > 255) && c != '\t')) {
                this.buffer[i5] = Utf8.REPLACEMENT_BYTE;
            } else {
                this.buffer[i5] = (byte) c;
            }
            i2++;
            i5++;
        }
        this.len = i6;
    }

    public byte[] buffer() {
        return this.buffer;
    }

    public int byteAt(int i2) {
        return this.buffer[i2];
    }

    public int capacity() {
        return this.buffer.length;
    }

    public void clear() {
        this.len = 0;
    }

    public void ensureCapacity(int i2) {
        if (i2 <= 0) {
            return;
        }
        int length = this.buffer.length;
        int i3 = this.len;
        if (i2 > length - i3) {
            expand(i3 + i2);
        }
    }

    public int indexOf(byte b, int i2, int i3) {
        if (i2 < 0) {
            i2 = 0;
        }
        int i4 = this.len;
        if (i3 > i4) {
            i3 = i4;
        }
        if (i2 > i3) {
            return -1;
        }
        while (i2 < i3) {
            if (this.buffer[i2] == b) {
                return i2;
            }
            i2++;
        }
        return -1;
    }

    public boolean isEmpty() {
        return this.len == 0;
    }

    public boolean isFull() {
        return this.len == this.buffer.length;
    }

    public int length() {
        return this.len;
    }

    public void setLength(int i2) {
        if (i2 >= 0 && i2 <= this.buffer.length) {
            this.len = i2;
        } else {
            l57.l(this.buffer.length, js1.m(i2, "len: ", " < 0 or > buffer len: "));
        }
    }

    public byte[] toByteArray() {
        int i2 = this.len;
        byte[] bArr = new byte[i2];
        if (i2 > 0) {
            System.arraycopy(this.buffer, 0, bArr, 0, i2);
        }
        return bArr;
    }

    public int indexOf(byte b) {
        return indexOf(b, 0, this.len);
    }

    public void append(int i2) {
        int i3 = this.len + 1;
        if (i3 > this.buffer.length) {
            expand(i3);
        }
        this.buffer[this.len] = (byte) i2;
        this.len = i3;
    }

    public void append(byte[] bArr, int i2, int i3) {
        int i4;
        if (bArr == null) {
            return;
        }
        if (i2 < 0 || i2 > bArr.length || i3 < 0 || (i4 = i2 + i3) < 0 || i4 > bArr.length) {
            l57.l(bArr.length, jl5.m(i2, i3, "off: ", " len: ", " b.length: "));
            return;
        }
        if (i3 == 0) {
            return;
        }
        int i5 = this.len + i3;
        if (i5 > this.buffer.length) {
            expand(i5);
        }
        System.arraycopy(bArr, i2, this.buffer, this.len, i3);
        this.len = i5;
    }

    public void append(CharArrayBuffer charArrayBuffer, int i2, int i3) {
        if (charArrayBuffer == null) {
            return;
        }
        append(charArrayBuffer.buffer(), i2, i3);
    }
}
