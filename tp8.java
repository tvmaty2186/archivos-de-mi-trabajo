package defpackage;

import android.util.SparseArray;
import androidx.recyclerview.widget.c0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class tp8 {
    public final SparseArray a = new SparseArray();
    public int b = 0;
    public final Set c = Collections.newSetFromMap(new IdentityHashMap());

    public final void a() {
        int i2 = 0;
        while (true) {
            SparseArray sparseArray = this.a;
            if (i2 >= sparseArray.size()) {
                return;
            }
            sp8 sp8Var = (sp8) sparseArray.valueAt(i2);
            ArrayList arrayList = sp8Var.a;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                jx6.f(((c0) obj).itemView);
            }
            sp8Var.a.clear();
            i2++;
        }
    }

    public final sp8 b(int i2) {
        SparseArray sparseArray = this.a;
        sp8 sp8Var = (sp8) sparseArray.get(i2);
        if (sp8Var != null) {
            return sp8Var;
        }
        sp8 sp8Var2 = new sp8();
        sparseArray.put(i2, sp8Var2);
        return sp8Var2;
    }

    public final void c(int i2, int i3) {
        sp8 sp8VarB = b(i2);
        sp8VarB.b = i3;
        ArrayList arrayList = sp8VarB.a;
        while (arrayList.size() > i3) {
            arrayList.remove(arrayList.size() - 1);
        }
    }
}
