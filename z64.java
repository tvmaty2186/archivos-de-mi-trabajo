package defpackage;

import android.util.SparseIntArray;
import com.facebook.imagepipeline.memory.BasePool$InvalidSizeException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class z64 extends cg0 {
    public final int[] j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z64(dh6 dh6Var, y28 y28Var, v57 v57Var) {
        super(dh6Var, y28Var, v57Var);
        dh6Var.getClass();
        y28Var.getClass();
        v57Var.getClass();
        SparseIntArray sparseIntArray = y28Var.c;
        if (sparseIntArray != null) {
            this.j = new int[sparseIntArray.size()];
            int size = sparseIntArray.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.j[i2] = sparseIntArray.keyAt(i2);
            }
        } else {
            this.j = new int[0];
        }
        this.b.getClass();
        this.f440i.getClass();
    }

    @Override // defpackage.cg0
    public final Object a(int i2) {
        return new byte[i2];
    }

    @Override // defpackage.cg0
    public final void c(Object obj) {
        ((byte[]) obj).getClass();
    }

    @Override // defpackage.cg0
    public final int f(int i2) {
        if (i2 <= 0) {
            throw new BasePool$InvalidSizeException(Integer.valueOf(i2));
        }
        for (int i3 : this.j) {
            if (i3 >= i2) {
                return i3;
            }
        }
        return i2;
    }

    @Override // defpackage.cg0
    public final int g(Object obj) {
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        return bArr.length;
    }

    @Override // defpackage.cg0
    public final int h(int i2) {
        return i2;
    }
}
