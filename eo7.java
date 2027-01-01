package defpackage;

import java.util.ArrayList;
import java.util.List;
import org.joda.time.MutablePeriod;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class eo7 implements no7, mo7 {
    public final no7[] a;
    public final mo7[] b;

    public eo7(List list) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2 += 2) {
            Object obj = list.get(i2);
            if (obj instanceof no7) {
                if (obj instanceof eo7) {
                    no7[] no7VarArr = ((eo7) obj).a;
                    if (no7VarArr != null) {
                        for (no7 no7Var : no7VarArr) {
                            arrayList.add(no7Var);
                        }
                    }
                } else {
                    arrayList.add(obj);
                }
            }
            Object obj2 = list.get(i2 + 1);
            if (obj2 instanceof mo7) {
                if (obj2 instanceof eo7) {
                    mo7[] mo7VarArr = ((eo7) obj2).b;
                    if (mo7VarArr != null) {
                        for (mo7 mo7Var : mo7VarArr) {
                            arrayList2.add(mo7Var);
                        }
                    }
                } else {
                    arrayList2.add(obj2);
                }
            }
        }
        if (arrayList.size() <= 0) {
            this.a = null;
        } else {
            this.a = (no7[]) arrayList.toArray(new no7[arrayList.size()]);
        }
        if (arrayList2.size() <= 0) {
            this.b = null;
        } else {
            this.b = (mo7[]) arrayList2.toArray(new mo7[arrayList2.size()]);
        }
    }

    @Override // defpackage.mo7
    public final int a(MutablePeriod mutablePeriod, String str, int i2) {
        mo7[] mo7VarArr = this.b;
        if (mo7VarArr == null) {
            cp.g();
            return 0;
        }
        int length = mo7VarArr.length;
        for (int i3 = 0; i3 < length && i2 >= 0; i3++) {
            i2 = mo7VarArr[i3].a(mutablePeriod, str, i2);
        }
        return i2;
    }

    @Override // defpackage.no7
    public final int b(j2 j2Var) {
        no7[] no7VarArr = this.a;
        int length = no7VarArr.length;
        int iB = 0;
        while (true) {
            length--;
            if (length < 0) {
                return iB;
            }
            iB += no7VarArr[length].b(j2Var);
        }
    }

    @Override // defpackage.no7
    public final int c(j2 j2Var, int i2) {
        no7[] no7VarArr = this.a;
        int length = no7VarArr.length;
        int iC = 0;
        while (iC < i2) {
            length--;
            if (length < 0) {
                break;
            }
            iC += no7VarArr[length].c(j2Var, Integer.MAX_VALUE);
        }
        return iC;
    }

    @Override // defpackage.no7
    public final void d(StringBuffer stringBuffer, j2 j2Var) {
        for (no7 no7Var : this.a) {
            no7Var.d(stringBuffer, j2Var);
        }
    }
}
