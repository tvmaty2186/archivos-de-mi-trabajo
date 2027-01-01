package defpackage;

import android.util.SparseIntArray;
import com.facebook.imagepipeline.memory.BasePool$InvalidSizeException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class vg6 extends cg0 {
    public final int[] j;

    public vg6(dh6 dh6Var, y28 y28Var, z28 z28Var) {
        super(dh6Var, y28Var, z28Var);
        SparseIntArray sparseIntArray = y28Var.c;
        sparseIntArray.getClass();
        this.j = new int[sparseIntArray.size()];
        int i2 = 0;
        while (true) {
            int[] iArr = this.j;
            if (i2 >= iArr.length) {
                this.b.getClass();
                this.f440i.getClass();
                return;
            } else {
                iArr[i2] = sparseIntArray.keyAt(i2);
                i2++;
            }
        }
    }

    @Override // defpackage.cg0
    public final void c(Object obj) {
        ug6 ug6Var = (ug6) obj;
        ug6Var.getClass();
        ug6Var.close();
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
        ug6 ug6Var = (ug6) obj;
        ug6Var.getClass();
        return ug6Var.getSize();
    }

    @Override // defpackage.cg0
    public final boolean k(Object obj) {
        ug6 ug6Var = (ug6) obj;
        ug6Var.getClass();
        return !ug6Var.isClosed();
    }

    @Override // defpackage.cg0
    public final int h(int i2) {
        return i2;
    }
}
