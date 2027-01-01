package defpackage;

import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class bia {
    public static final Lazy b = a.b(new i7a(29));
    public final ArrayList a = new ArrayList();

    public static int d(int i2, boolean z) {
        if (z) {
            if (i2 == 0) {
                return 5;
            }
            if (i2 == 1) {
                return 8;
            }
            if (i2 != 2) {
                return i2 != 3 ? 5 : 7;
            }
            return 6;
        }
        if (i2 != 0) {
            if (i2 == 1) {
                return 2;
            }
            if (i2 == 2) {
                return 3;
            }
            if (i2 == 3) {
                return 4;
            }
        }
        return 1;
    }

    public final void a(bf7 bf7Var) {
        bf7Var.getClass();
        ArrayList arrayList = this.a;
        if (arrayList.contains(bf7Var)) {
            return;
        }
        arrayList.add(bf7Var);
    }

    public final void b() {
        this.a.clear();
    }

    public final void c(int i2, int i3, String str) {
        str.getClass();
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            ((bf7) obj).a(i2, i3, str);
        }
    }

    public final void e(bf7 bf7Var) {
        bf7Var.getClass();
        ArrayList arrayList = this.a;
        if (arrayList.contains(bf7Var)) {
            arrayList.remove(bf7Var);
        }
    }
}
