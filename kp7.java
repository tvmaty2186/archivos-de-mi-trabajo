package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class kp7 extends z2 implements sv4 {
    public final /* synthetic */ int b;
    public final dp7 c;

    public /* synthetic */ kp7(dp7 dp7Var, int i2) {
        this.b = i2;
        this.c = dp7Var;
    }

    @Override // defpackage.j0, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        int i2 = this.b;
        dp7 dp7Var = this.c;
        switch (i2) {
            case 0:
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    Object obj2 = dp7Var.get(entry.getKey());
                    if (obj2 != null) {
                        return obj2.equals(entry.getValue());
                    }
                    if (entry.getValue() == null && dp7Var.containsKey(entry.getKey())) {
                        return true;
                    }
                }
                return false;
            default:
                return dp7Var.containsKey(obj);
        }
    }

    @Override // defpackage.j0
    public final int getSize() {
        int i2 = this.b;
        dp7 dp7Var = this.c;
        switch (i2) {
            case 0:
                break;
        }
        return dp7Var.e;
    }

    @Override // defpackage.z2, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i2 = this.b;
        dp7 dp7Var = this.c;
        switch (i2) {
            case 0:
                pka pkaVar = dp7Var.d;
                qka[] qkaVarArr = new qka[8];
                for (int i3 = 0; i3 < 8; i3++) {
                    qkaVarArr[i3] = new rka(0);
                }
                return new lp7(pkaVar, qkaVarArr);
            default:
                pka pkaVar2 = dp7Var.d;
                qka[] qkaVarArr2 = new qka[8];
                for (int i4 = 0; i4 < 8; i4++) {
                    qkaVarArr2[i4] = new rka(1);
                }
                return new lp7(pkaVar2, qkaVarArr2);
        }
    }
}
