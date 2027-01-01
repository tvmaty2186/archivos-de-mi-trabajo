package defpackage;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class bca {
    public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(bca.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;
    public sc3[] a;

    public final void a(sc3 sc3Var) {
        sc3Var.e((tc3) this);
        sc3[] sc3VarArr = this.a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b;
        if (sc3VarArr == null) {
            sc3VarArr = new sc3[4];
            this.a = sc3VarArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= sc3VarArr.length) {
            sc3VarArr = (sc3[]) Arrays.copyOf(sc3VarArr, atomicIntegerFieldUpdater.get(this) * 2);
            this.a = sc3VarArr;
        }
        int i2 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i2 + 1);
        sc3VarArr[i2] = sc3Var;
        sc3Var.b = i2;
        c(i2);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:14:0x0052  */
    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    /* JADX WARN: Code duplicated, block: B:21:0x0075 A[LOOP:0: B:9:0x003a->B:21:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x007a A[EDGE_INSN: B:24:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x007a A[EDGE_INSN: B:25:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:? A[SYNTHETIC] */
    public final sc3 b(int i2) {
        int i3;
        int i4;
        Object[] objArr;
        int i5;
        Comparable comparable;
        Comparable comparable2;
        Comparable comparable3;
        Object obj;
        Object[] objArr2 = this.a;
        objArr2.getClass();
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i2 < atomicIntegerFieldUpdater.get(this)) {
            d(i2, atomicIntegerFieldUpdater.get(this));
            int i6 = (i2 - 1) / 2;
            if (i2 > 0) {
                sc3 sc3Var = objArr2[i2];
                sc3Var.getClass();
                Object obj2 = objArr2[i6];
                obj2.getClass();
                if (sc3Var.compareTo(obj2) < 0) {
                    d(i2, i6);
                    c(i6);
                } else {
                    while (true) {
                        i3 = i2 * 2;
                        i4 = i3 + 1;
                        if (i4 >= atomicIntegerFieldUpdater.get(this)) {
                            break;
                        }
                        objArr = this.a;
                        objArr.getClass();
                        i5 = i3 + 2;
                        if (i5 < atomicIntegerFieldUpdater.get(this)) {
                            comparable3 = objArr[i5];
                            comparable3.getClass();
                            obj = objArr[i4];
                            obj.getClass();
                            if (comparable3.compareTo(obj) >= 0) {
                                i5 = i4;
                            }
                        } else {
                            i5 = i4;
                        }
                        comparable = objArr[i2];
                        comparable.getClass();
                        comparable2 = objArr[i5];
                        comparable2.getClass();
                        if (comparable.compareTo(comparable2) <= 0) {
                            break;
                        }
                        d(i2, i5);
                        i2 = i5;
                    }
                }
            } else {
                while (true) {
                    i3 = i2 * 2;
                    i4 = i3 + 1;
                    if (i4 >= atomicIntegerFieldUpdater.get(this)) {
                        break;
                        break;
                    }
                    objArr = this.a;
                    objArr.getClass();
                    i5 = i3 + 2;
                    if (i5 < atomicIntegerFieldUpdater.get(this)) {
                        comparable3 = objArr[i5];
                        comparable3.getClass();
                        obj = objArr[i4];
                        obj.getClass();
                        if (comparable3.compareTo(obj) >= 0) {
                            i5 = i4;
                        }
                    } else {
                        i5 = i4;
                    }
                    comparable = objArr[i2];
                    comparable.getClass();
                    comparable2 = objArr[i5];
                    comparable2.getClass();
                    if (comparable.compareTo(comparable2) <= 0) {
                        break;
                        break;
                    }
                    d(i2, i5);
                    i2 = i5;
                }
            }
        }
        sc3 sc3Var2 = objArr2[atomicIntegerFieldUpdater.get(this)];
        sc3Var2.getClass();
        sc3Var2.e(null);
        sc3Var2.b = -1;
        objArr2[atomicIntegerFieldUpdater.get(this)] = null;
        return sc3Var2;
    }

    public final void c(int i2) {
        while (i2 > 0) {
            sc3[] sc3VarArr = this.a;
            sc3VarArr.getClass();
            int i3 = (i2 - 1) / 2;
            sc3 sc3Var = sc3VarArr[i3];
            sc3Var.getClass();
            sc3 sc3Var2 = sc3VarArr[i2];
            sc3Var2.getClass();
            if (sc3Var.compareTo(sc3Var2) <= 0) {
                return;
            }
            d(i2, i3);
            i2 = i3;
        }
    }

    public final void d(int i2, int i3) {
        sc3[] sc3VarArr = this.a;
        sc3VarArr.getClass();
        sc3 sc3Var = sc3VarArr[i3];
        sc3Var.getClass();
        sc3 sc3Var2 = sc3VarArr[i2];
        sc3Var2.getClass();
        sc3VarArr[i2] = sc3Var;
        sc3VarArr[i3] = sc3Var2;
        sc3Var.b = i2;
        sc3Var2.b = i3;
    }
}
