package defpackage;

import android.graphics.Path;
import com.airbnb.lottie.b;
import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class dh9 implements xl7, ne0, zl5 {
    public final String b;
    public final boolean c;
    public final b d;
    public final kh9 e;
    public boolean f;
    public final Path a = new Path();
    public final yr g = new yr(1);

    public dh9(b bVar, ue0 ue0Var, uh9 uh9Var) {
        this.b = uh9Var.a;
        this.c = uh9Var.d;
        this.d = bVar;
        kh9 kh9Var = new kh9((List) uh9Var.c.b);
        this.e = kh9Var;
        ue0Var.d(kh9Var);
        kh9Var.a(this);
    }

    @Override // defpackage.yl5
    public final void a(xl5 xl5Var, int i2, ArrayList arrayList, xl5 xl5Var2) {
        fl6.g(xl5Var, i2, arrayList, xl5Var2, this);
    }

    @Override // defpackage.yl5
    public final void c(j72 j72Var, Object obj) {
        if (obj == q26.K) {
            this.e.k(j72Var);
        }
    }

    @Override // defpackage.ne0
    public final void f() {
        this.f = false;
        this.d.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0029  */
    /* JADX WARN: Code duplicated, block: B:12:0x002d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:13:0x002f  */
    /* JADX WARN: Code duplicated, block: B:21:0x003e A[SYNTHETIC] */
    @Override // defpackage.fp1
    public final void g(List list, List list2) {
        ArrayList arrayList = null;
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = (ArrayList) list;
            if (i2 >= arrayList2.size()) {
                this.e.m = arrayList;
                return;
            }
            fp1 fp1Var = (fp1) arrayList2.get(i2);
            if (fp1Var instanceof vka) {
                vka vkaVar = (vka) fp1Var;
                if (vkaVar.c == ShapeTrimPath$Type.SIMULTANEOUSLY) {
                    this.g.a.add(vkaVar);
                    vkaVar.a(this);
                } else if (!(fp1Var instanceof a19)) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    a19 a19Var = (a19) fp1Var;
                    a19Var.b.a(this);
                    arrayList.add(a19Var);
                }
            } else if (!(fp1Var instanceof a19)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                a19 a19Var2 = (a19) fp1Var;
                a19Var2.b.a(this);
                arrayList.add(a19Var2);
            }
            i2++;
        }
    }

    @Override // defpackage.fp1
    public final String getName() {
        return this.b;
    }

    @Override // defpackage.xl7
    public final Path getPath() {
        boolean z = this.f;
        kh9 kh9Var = this.e;
        Path path = this.a;
        if (z && kh9Var.e == null) {
            return path;
        }
        path.reset();
        if (this.c) {
            this.f = true;
            return path;
        }
        Path path2 = (Path) kh9Var.f();
        if (path2 == null) {
            return path;
        }
        path.set(path2);
        path.setFillType(Path.FillType.EVEN_ODD);
        this.g.c(path);
        this.f = true;
        return path;
    }
}
