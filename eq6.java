package defpackage;

import android.graphics.Canvas;
import androidx.compose.ui.text.a;
import androidx.compose.ui.text.platform.b;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class eq6 {
    public final a a;
    public final int b;
    public final boolean c;
    public final float d;
    public final float e;
    public final int f;
    public final ArrayList g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f2710h;

    public eq6(a aVar, long j, int i2, boolean z) {
        boolean z2;
        int i3;
        int iD;
        this.a = aVar;
        this.b = i2;
        if (po1.g(j) != 0 || po1.f(j) != 0) {
            zg0.p("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = aVar.e;
        int size = arrayList2.size();
        float f = 0.0f;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i4 >= size) {
                z2 = false;
                break;
            }
            rk7 rk7Var = (rk7) arrayList2.get(i4);
            b bVar = rk7Var.a;
            int iE = po1.e(j);
            if (po1.b(j)) {
                i3 = size;
                iD = po1.d(j) - ((int) Math.ceil(f));
                if (iD < 0) {
                    iD = 0;
                }
            } else {
                i3 = size;
                iD = po1.d(j);
            }
            androidx.compose.ui.text.platform.a aVar2 = new androidx.compose.ui.text.platform.a(bVar, this.b - i5, z, sa2.b(iE, iD, 5));
            float fB = aVar2.b() + f;
            androidx.compose.ui.text.android.b bVar2 = aVar2.d;
            int i6 = i5 + bVar2.c;
            arrayList.add(new qk7(aVar2, rk7Var.b, rk7Var.c, i5, i6, f, fB));
            if (bVar2.a || (i6 == this.b && i4 != cd1.h(this.a.e))) {
                z2 = true;
                i5 = i6;
                f = fB;
                break;
            } else {
                i4++;
                size = i3;
                i5 = i6;
                f = fB;
            }
        }
        this.e = f;
        this.f = i5;
        this.c = z2;
        this.f2710h = arrayList;
        this.d = po1.e(j);
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i7 = 0; i7 < size2; i7++) {
            qk7 qk7Var = (qk7) arrayList.get(i7);
            List list = qk7Var.a.e;
            ArrayList arrayList4 = new ArrayList(list.size());
            int size3 = list.size();
            for (int i8 = 0; i8 < size3; i8++) {
                bp8 bp8Var = (bp8) list.get(i8);
                arrayList4.add(bp8Var != null ? bp8Var.f(lu0.c(0.0f, qk7Var.f)) : null);
            }
            hd1.s(arrayList4, arrayList3);
        }
        if (arrayList3.size() < this.a.b.size()) {
            int size4 = this.a.b.size() - arrayList3.size();
            ArrayList arrayList5 = new ArrayList(size4);
            for (int i9 = 0; i9 < size4; i9++) {
                arrayList5.add(null);
            }
            arrayList3 = CollectionsKt.b0(arrayList5, arrayList3);
        }
        this.g = arrayList3;
    }

    public final void a(d01 d01Var, long j, ug9 ug9Var, i9a i9aVar) {
        d01Var.o();
        ArrayList arrayList = this.f2710h;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            qk7 qk7Var = (qk7) arrayList.get(i2);
            androidx.compose.ui.text.platform.a aVar = qk7Var.a;
            hm hmVar = aVar.a.d;
            hmVar.a(j);
            hmVar.b(ug9Var);
            hmVar.c(i9aVar);
            Canvas canvas = rk.a;
            Canvas canvas2 = ((qk) d01Var).a;
            androidx.compose.ui.text.android.b bVar = aVar.d;
            if (bVar.a) {
                canvas2.save();
                canvas2.clipRect(0.0f, 0.0f, aVar.c(), aVar.b());
            }
            canvas2.getClass();
            int i3 = bVar.d;
            if (i3 != 0) {
                canvas2.translate(0.0f, i3);
            }
            bVar.b.draw(canvas2);
            if (i3 != 0) {
                canvas2.translate(0.0f, (-1.0f) * i3);
            }
            if (bVar.a) {
                canvas2.restore();
            }
            d01Var.c(0.0f, qk7Var.a.b());
        }
        d01Var.m();
    }

    public final void b(int i2) {
        so soVar = this.a.a;
        if (i2 < 0 || i2 > soVar.a.length()) {
            gx8.k(js1.m(i2, "offset(", ") is out of bounds [0, "), soVar.a.length(), 93);
        }
    }

    public final void c(int i2) {
        if (i2 < 0 || i2 >= this.f) {
            throw new IllegalArgumentException(("lineIndex(" + i2 + ") is out of bounds [0, " + i2 + ')').toString());
        }
    }
}
