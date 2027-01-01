package defpackage;

import com.facebook.react.common.mapbuffer.WritableMapBuffer;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class f1 implements Iterator, bl5 {
    public final /* synthetic */ int a;
    public int b;
    public final Object c;

    public f1(ca3 ca3Var) {
        this.a = 2;
        this.c = ca3Var;
        this.b = ca3Var.c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.a;
        Object obj = this.c;
        switch (i2) {
            case 0:
                return this.b < ((i1) obj).size();
            case 1:
                return this.b < ((Object[]) obj).length;
            case 2:
                return this.b > 0;
            case 3:
                return this.b < ((byte[]) obj).length;
            case 4:
                return this.b < ((int[]) obj).length;
            case 5:
                return this.b < ((long[]) obj).length;
            case 6:
                return this.b < ((short[]) obj).length;
            default:
                return this.b < ((WritableMapBuffer) obj).a.size();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.a;
        Object obj = this.c;
        switch (i2) {
            case 0:
                if (!hasNext()) {
                    gha.e();
                    return null;
                }
                int i3 = this.b;
                this.b = i3 + 1;
                return ((i1) obj).get(i3);
            case 1:
                try {
                    int i4 = this.b;
                    this.b = i4 + 1;
                    return ((Object[]) obj)[i4];
                } catch (ArrayIndexOutOfBoundsException e) {
                    this.b--;
                    qh1.d(e.getMessage());
                    return null;
                }
            case 2:
                ca3 ca3Var = (ca3) obj;
                int i5 = ca3Var.c;
                int i6 = this.b;
                this.b = i6 - 1;
                return ca3Var.e[i5 - i6];
            case 3:
                int i7 = this.b;
                byte[] bArr = (byte[]) obj;
                if (i7 < bArr.length) {
                    this.b = i7 + 1;
                    return new qna(bArr[i7]);
                }
                qh1.d(String.valueOf(i7));
                return null;
            case 4:
                int i8 = this.b;
                int[] iArr = (int[]) obj;
                if (i8 < iArr.length) {
                    this.b = i8 + 1;
                    return new dpa(iArr[i8]);
                }
                qh1.d(String.valueOf(i8));
                return null;
            case 5:
                int i9 = this.b;
                long[] jArr = (long[]) obj;
                if (i9 < jArr.length) {
                    this.b = i9 + 1;
                    return new jpa(jArr[i9]);
                }
                qh1.d(String.valueOf(i9));
                return null;
            case 6:
                int i10 = this.b;
                short[] sArr = (short[]) obj;
                if (i10 < sArr.length) {
                    this.b = i10 + 1;
                    return new spa(sArr[i10]);
                }
                qh1.d(String.valueOf(i10));
                return null;
            default:
                int i11 = this.b;
                this.b = i11 + 1;
                return new fwb((WritableMapBuffer) obj, i11);
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.a) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 3:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 4:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 5:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 6:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public f1(Object[] objArr) {
        this.a = 1;
        objArr.getClass();
        this.c = objArr;
    }

    public /* synthetic */ f1(Object obj, int i2) {
        this.a = i2;
        this.c = obj;
    }
}
