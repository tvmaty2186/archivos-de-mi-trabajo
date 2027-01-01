package defpackage;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class jn9 {
    public static final v54 g = new v54(7);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final v54 f3412h = new v54(9);
    public int d;
    public int e;
    public int f;
    public final hn9[] b = new hn9[5];
    public final ArrayList a = new ArrayList();
    public int c = -1;

    public final void a(int i2, float f) {
        hn9 hn9Var;
        int i3 = this.c;
        ArrayList arrayList = this.a;
        if (i3 != 1) {
            Collections.sort(arrayList, g);
            this.c = 1;
        }
        int i4 = this.f;
        hn9[] hn9VarArr = this.b;
        if (i4 > 0) {
            int i5 = i4 - 1;
            this.f = i5;
            hn9Var = hn9VarArr[i5];
        } else {
            hn9Var = new hn9();
        }
        int i6 = this.d;
        this.d = i6 + 1;
        hn9Var.a = i6;
        hn9Var.b = i2;
        hn9Var.c = f;
        arrayList.add(hn9Var);
        this.e += i2;
        while (true) {
            int i7 = this.e;
            if (i7 <= 2000) {
                return;
            }
            int i8 = i7 - 2000;
            hn9 hn9Var2 = (hn9) arrayList.get(0);
            int i9 = hn9Var2.b;
            if (i9 <= i8) {
                this.e -= i9;
                arrayList.remove(0);
                int i10 = this.f;
                if (i10 < 5) {
                    this.f = i10 + 1;
                    hn9VarArr[i10] = hn9Var2;
                }
            } else {
                hn9Var2.b = i9 - i8;
                this.e -= i8;
            }
        }
    }

    public final float b() {
        int i2 = this.c;
        ArrayList arrayList = this.a;
        if (i2 != 0) {
            Collections.sort(arrayList, f3412h);
            this.c = 0;
        }
        float f = 0.5f * this.e;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            hn9 hn9Var = (hn9) arrayList.get(i4);
            i3 += hn9Var.b;
            if (i3 >= f) {
                return hn9Var.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((hn9) yz0.e(1, arrayList)).c;
    }
}
