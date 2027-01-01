package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class lv8 implements ln1 {
    public final hm9 a;
    public final /* synthetic */ mv8 b;

    public lv8(mv8 mv8Var, hm9 hm9Var) {
        this.b = mv8Var;
        this.a = hm9Var;
    }

    @Override // defpackage.ln1
    public final void a(boolean z) {
        if (z) {
            synchronized (this.b) {
                hm9 hm9Var = this.a;
                ArrayList arrayListG = hya.G((Set) hm9Var.c);
                int size = arrayListG.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayListG.get(i2);
                    i2++;
                    nu8 nu8Var = (nu8) obj;
                    if (!nu8Var.e() && !nu8Var.d()) {
                        nu8Var.clear();
                        if (hm9Var.b) {
                            ((HashSet) hm9Var.d).add(nu8Var);
                        } else {
                            nu8Var.j();
                        }
                    }
                }
            }
        }
    }
}
