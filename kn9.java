package defpackage;

import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class kn9 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final v54 f3510h = new v54(8);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final v54 f3511i = new v54(10);
    public final int a;
    public int e;
    public int f;
    public int g;
    public final in9[] c = new in9[5];
    public final ArrayList b = new ArrayList();
    public int d = -1;

    public kn9(int i2) {
        this.a = i2;
    }

    public final void a(int i2, float f) {
        in9 in9Var;
        int i3 = this.d;
        ArrayList arrayList = this.b;
        if (i3 != 1) {
            Collections.sort(arrayList, f3510h);
            this.d = 1;
        }
        int i4 = this.g;
        in9[] in9VarArr = this.c;
        if (i4 > 0) {
            int i5 = i4 - 1;
            this.g = i5;
            in9Var = in9VarArr[i5];
        } else {
            in9Var = new in9();
        }
        int i6 = this.e;
        this.e = i6 + 1;
        in9Var.a = i6;
        in9Var.b = i2;
        in9Var.c = f;
        arrayList.add(in9Var);
        this.f += i2;
        while (true) {
            int i7 = this.f;
            int i8 = this.a;
            if (i7 <= i8) {
                return;
            }
            int i9 = i7 - i8;
            in9 in9Var2 = (in9) arrayList.get(0);
            int i10 = in9Var2.b;
            if (i10 <= i9) {
                this.f -= i10;
                arrayList.remove(0);
                int i11 = this.g;
                if (i11 < 5) {
                    this.g = i11 + 1;
                    in9VarArr[i11] = in9Var2;
                }
            } else {
                in9Var2.b = i10 - i9;
                this.f -= i9;
            }
        }
    }

    public final float b() {
        int i2 = this.d;
        ArrayList arrayList = this.b;
        if (i2 != 0) {
            Collections.sort(arrayList, f3511i);
            this.d = 0;
        }
        float f = 0.5f * this.f;
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            in9 in9Var = (in9) arrayList.get(i4);
            i3 += in9Var.b;
            if (i3 >= f) {
                return in9Var.c;
            }
        }
        if (arrayList.isEmpty()) {
            return Float.NaN;
        }
        return ((in9) yz0.e(1, arrayList)).c;
    }
}
