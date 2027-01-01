package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import com.airbnb.lottie.b;
import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class w53 implements xl7, ne0, zl5 {
    public final String b;
    public final b c;
    public final bb4 d;
    public final re0 e;
    public final c71 f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4454h;
    public final Path a = new Path();
    public final yr g = new yr(1);

    public w53(b bVar, ue0 ue0Var, c71 c71Var) {
        this.b = c71Var.a;
        this.c = bVar;
        re0 re0VarC = c71Var.c.c();
        this.d = (bb4) re0VarC;
        re0 re0VarC2 = c71Var.b.c();
        this.e = re0VarC2;
        this.f = c71Var;
        ue0Var.d(re0VarC);
        ue0Var.d(re0VarC2);
        re0VarC.a(this);
        re0VarC2.a(this);
    }

    @Override // defpackage.yl5
    public final void a(xl5 xl5Var, int i2, ArrayList arrayList, xl5 xl5Var2) {
        fl6.g(xl5Var, i2, arrayList, xl5Var2, this);
    }

    @Override // defpackage.yl5
    public final void c(j72 j72Var, Object obj) {
        if (obj == q26.f) {
            this.d.k(j72Var);
        } else if (obj == q26.f3932i) {
            this.e.k(j72Var);
        }
    }

    @Override // defpackage.ne0
    public final void f() {
        this.f4454h = false;
        this.c.invalidateSelf();
    }

    @Override // defpackage.fp1
    public final void g(List list, List list2) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i2 >= arrayList.size()) {
                return;
            }
            fp1 fp1Var = (fp1) arrayList.get(i2);
            if (fp1Var instanceof vka) {
                vka vkaVar = (vka) fp1Var;
                if (vkaVar.c == ShapeTrimPath$Type.SIMULTANEOUSLY) {
                    this.g.a.add(vkaVar);
                    vkaVar.a(this);
                }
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
        boolean z = this.f4454h;
        Path path = this.a;
        if (z) {
            return path;
        }
        path.reset();
        c71 c71Var = this.f;
        if (c71Var.e) {
            this.f4454h = true;
            return path;
        }
        PointF pointF = (PointF) this.d.f();
        float f = pointF.x / 2.0f;
        float f2 = pointF.y / 2.0f;
        float f3 = f * 0.55228f;
        float f4 = f2 * 0.55228f;
        path.reset();
        if (c71Var.d) {
            float f5 = -f2;
            path.moveTo(0.0f, f5);
            float f6 = 0.0f - f3;
            float f7 = -f;
            float f8 = 0.0f - f4;
            path.cubicTo(f6, f5, f7, f8, f7, 0.0f);
            float f9 = f4 + 0.0f;
            path.cubicTo(f7, f9, f6, f2, 0.0f, f2);
            float f10 = f3 + 0.0f;
            path.cubicTo(f10, f2, f, f9, f, 0.0f);
            path.cubicTo(f, f8, f10, f5, 0.0f, f5);
        } else {
            float f11 = -f2;
            path.moveTo(0.0f, f11);
            float f12 = f3 + 0.0f;
            float f13 = 0.0f - f4;
            path.cubicTo(f12, f11, f, f13, f, 0.0f);
            float f14 = f4 + 0.0f;
            path.cubicTo(f, f14, f12, f2, 0.0f, f2);
            float f15 = 0.0f - f3;
            float f16 = -f;
            path.cubicTo(f15, f2, f16, f14, f16, 0.0f);
            path.cubicTo(f16, f13, f15, f11, 0.0f, f11);
        }
        PointF pointF2 = (PointF) this.e.f();
        path.offset(pointF2.x, pointF2.y);
        path.close();
        this.g.c(path);
        this.f4454h = true;
        return path;
    }
}
