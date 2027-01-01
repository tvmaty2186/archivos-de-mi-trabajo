package defpackage;

import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class kz extends i1 implements RandomAccess {
    public final /* synthetic */ byte[] a;

    public kz(byte[] bArr) {
        this.a = bArr;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x001d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:15:0x001f A[RETURN] */
    @Override // defpackage.j0, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        if (!(obj instanceof Byte)) {
            return false;
        }
        byte bByteValue = ((Number) obj).byteValue();
        byte[] bArr = this.a;
        int length = bArr.length;
        int i2 = 0;
        while (i2 < length) {
            if (bByteValue == bArr[i2]) {
                if (i2 >= 0) {
                    return true;
                }
                return false;
            }
            i2++;
        }
        i2 = -1;
        if (i2 >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        return Byte.valueOf(this.a[i2]);
    }

    @Override // defpackage.j0
    public final int getSize() {
        return this.a.length;
    }

    @Override // defpackage.i1, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Byte)) {
            return -1;
        }
        byte bByteValue = ((Number) obj).byteValue();
        byte[] bArr = this.a;
        int length = bArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (bByteValue == bArr[i2]) {
                return i2;
            }
        }
        return -1;
    }

    @Override // defpackage.j0, java.util.Collection
    public final boolean isEmpty() {
        return this.a.length == 0;
    }

    @Override // defpackage.i1, java.util.List
    public final int lastIndexOf(Object obj) {
        if (obj instanceof Byte) {
            byte bByteValue = ((Number) obj).byteValue();
            byte[] bArr = this.a;
            int length = bArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i2 = length - 1;
                    if (bByteValue == bArr[length]) {
                        return length;
                    }
                    if (i2 >= 0) {
                        length = i2;
                    }
                }
            }
        }
        return -1;
    }
}
