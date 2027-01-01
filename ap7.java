package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ap7 implements cp7 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public /* synthetic */ ap7(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.cp7
    public final cp7 a(int i2, Object obj, Object obj2, int i3) {
        int i4 = this.a;
        Object obj3 = this.c;
        Object obj4 = this.b;
        int i5 = 0;
        int i6 = 1;
        switch (i4) {
            case 0:
                Object[] objArr = (Object[]) obj3;
                Object[] objArr2 = (Object[]) obj4;
                int iHashCode = objArr2[0].hashCode();
                if (iHashCode != i2) {
                    return bp7.c(new ap7(i6, obj, obj2), i2, this, iHashCode, i3);
                }
                int i7 = 0;
                while (true) {
                    if (i7 >= objArr2.length) {
                        i7 = -1;
                        break;
                    }
                    if (objArr2[i7] == obj) {
                        break;
                    }
                    i7++;
                }
                if (i7 != -1) {
                    Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
                    Object[] objArrCopyOf2 = Arrays.copyOf(objArr, objArr2.length);
                    objArrCopyOf[i7] = obj;
                    objArrCopyOf2[i7] = obj2;
                    return new ap7(i5, objArrCopyOf, objArrCopyOf2);
                }
                Object[] objArrCopyOf3 = Arrays.copyOf(objArr2, objArr2.length + 1);
                Object[] objArrCopyOf4 = Arrays.copyOf(objArr, objArr2.length + 1);
                objArrCopyOf3[objArr2.length] = obj;
                objArrCopyOf4[objArr2.length] = obj2;
                return new ap7(i5, objArrCopyOf3, objArrCopyOf4);
            default:
                int iHashCode2 = obj4.hashCode();
                if (iHashCode2 != i2) {
                    return bp7.c(new ap7(i6, obj, obj2), i2, this, iHashCode2, i3);
                }
                return obj4 == obj ? new ap7(i6, obj, obj2) : new ap7(i5, new Object[]{obj4, obj}, new Object[]{obj3, obj2});
        }
    }

    @Override // defpackage.cp7
    public final Object b(int i2, int i3, Object obj) {
        int i4 = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (i4) {
            case 0:
                int i5 = 0;
                while (true) {
                    Object[] objArr = (Object[]) obj3;
                    if (i5 >= objArr.length) {
                        return null;
                    }
                    if (objArr[i5] == obj) {
                        return ((Object[]) obj2)[i5];
                    }
                    i5++;
                }
                break;
            default:
                if (obj3 == obj) {
                    return obj2;
                }
                return null;
        }
    }

    @Override // defpackage.cp7
    public final int size() {
        switch (this.a) {
            case 0:
                return ((Object[]) this.c).length;
            default:
                return 1;
        }
    }

    public final String toString() {
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                Object[] objArr = (Object[]) obj;
                StringBuilder sb = new StringBuilder("CollisionLeaf(");
                for (int i3 = 0; i3 < objArr.length; i3++) {
                    sb.append("(key=");
                    sb.append(((Object[]) obj2)[i3]);
                    sb.append(" value=");
                    sb.append(objArr[i3]);
                    sb.append(") ");
                }
                sb.append(")");
                return sb.toString();
            default:
                return String.format("Leaf(key=%s value=%s)", obj2, obj);
        }
    }
}
