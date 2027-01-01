package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class bp7 implements cp7 {
    public final int a;
    public final cp7[] b;
    public final int c;

    public bp7(int i2, cp7[] cp7VarArr, int i3) {
        this.a = i2;
        this.b = cp7VarArr;
        this.c = i3;
    }

    public static bp7 c(ap7 ap7Var, int i2, cp7 cp7Var, int i3, int i4) {
        int i5 = (i2 >>> i4) & 31;
        int i6 = 1 << i5;
        int i7 = (i3 >>> i4) & 31;
        int i8 = 1 << i7;
        cp7 cp7Var2 = ap7Var;
        cp7 cp7Var3 = cp7Var;
        if (i6 == i8) {
            bp7 bp7VarC = c(ap7Var, i2, cp7Var, i3, i4 + 5);
            return new bp7(i6, new cp7[]{bp7VarC}, bp7VarC.c);
        }
        if (i5 > i7) {
            cp7Var3 = ap7Var;
            cp7Var2 = cp7Var;
        }
        return new bp7(i6 | i8, new cp7[]{cp7Var2, cp7Var3}, cp7Var3.size() + cp7Var2.size());
    }

    @Override // defpackage.cp7
    public final cp7 a(int i2, Object obj, Object obj2, int i3) {
        int i4 = 1 << ((i2 >>> i3) & 31);
        int i5 = this.a;
        int iBitCount = Integer.bitCount((i4 - 1) & i5);
        int i6 = i5 & i4;
        int i7 = this.c;
        cp7[] cp7VarArr = this.b;
        if (i6 != 0) {
            cp7[] cp7VarArr2 = (cp7[]) Arrays.copyOf(cp7VarArr, cp7VarArr.length);
            cp7 cp7VarA = cp7VarArr[iBitCount].a(i2, obj, obj2, i3 + 5);
            cp7VarArr2[iBitCount] = cp7VarA;
            return new bp7(i5, cp7VarArr2, (cp7VarA.size() + i7) - cp7VarArr[iBitCount].size());
        }
        int i8 = i5 | i4;
        cp7[] cp7VarArr3 = new cp7[cp7VarArr.length + 1];
        System.arraycopy(cp7VarArr, 0, cp7VarArr3, 0, iBitCount);
        cp7VarArr3[iBitCount] = new ap7(1, obj, obj2);
        System.arraycopy(cp7VarArr, iBitCount, cp7VarArr3, iBitCount + 1, cp7VarArr.length - iBitCount);
        return new bp7(i8, cp7VarArr3, i7 + 1);
    }

    @Override // defpackage.cp7
    public final Object b(int i2, int i3, Object obj) {
        int i4 = 1 << ((i2 >>> i3) & 31);
        int i5 = this.a;
        if ((i5 & i4) == 0) {
            return null;
        }
        return this.b[Integer.bitCount((i4 - 1) & i5)].b(i2, i3 + 5, obj);
    }

    @Override // defpackage.cp7
    public final int size() {
        return this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CompressedIndex(");
        sb.append("bitmap=" + Integer.toBinaryString(this.a) + " ");
        for (cp7 cp7Var : this.b) {
            sb.append(cp7Var);
            sb.append(" ");
        }
        sb.append(")");
        return sb.toString();
    }
}
