package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class c8 implements pr5 {
    public boolean a;
    public boolean b;
    public Object c = Collections.newSetFromMap(new WeakHashMap());

    public void a() {
        this.b = true;
        ArrayList arrayListG = hya.G((Set) this.c);
        int size = arrayListG.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListG.get(i2);
            i2++;
            ((yr5) obj).onDestroy();
        }
    }

    public void b() {
        this.a = true;
        ArrayList arrayListG = hya.G((Set) this.c);
        int size = arrayListG.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListG.get(i2);
            i2++;
            ((yr5) obj).onStart();
        }
    }

    public void c() {
        int i2 = 0;
        this.a = false;
        ArrayList arrayListG = hya.G((Set) this.c);
        int size = arrayListG.size();
        while (i2 < size) {
            Object obj = arrayListG.get(i2);
            i2++;
            ((yr5) obj).onStop();
        }
    }

    @Override // defpackage.pr5
    public void i(yr5 yr5Var) {
        ((Set) this.c).add(yr5Var);
        if (this.b) {
            yr5Var.onDestroy();
        } else if (this.a) {
            yr5Var.onStart();
        } else {
            yr5Var.onStop();
        }
    }

    @Override // defpackage.pr5
    public void m(yr5 yr5Var) {
        ((Set) this.c).remove(yr5Var);
    }
}
