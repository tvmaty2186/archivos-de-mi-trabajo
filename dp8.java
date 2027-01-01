package defpackage;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.b;
import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class dp8 implements ne0, zl5, xl7 {
    public final String c;
    public final boolean d;
    public final b e;
    public final re0 f;
    public final re0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final pq3 f2639h;
    public boolean k;
    public final Path a = new Path();
    public final RectF b = new RectF();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final yr f2640i = new yr(1);
    public re0 j = null;

    public dp8(b bVar, ue0 ue0Var, ep8 ep8Var) {
        this.c = (String) ep8Var.b;
        this.d = ep8Var.d;
        this.e = bVar;
        re0 re0VarC = ep8Var.e.c();
        this.f = re0VarC;
        re0 re0VarC2 = ((fn) ep8Var.f).c();
        this.g = re0VarC2;
        pq3 pq3VarC = ep8Var.c.c();
        this.f2639h = pq3VarC;
        ue0Var.d(re0VarC);
        ue0Var.d(re0VarC2);
        ue0Var.d(pq3VarC);
        re0VarC.a(this);
        re0VarC2.a(this);
        pq3VarC.a(this);
    }

    @Override // defpackage.yl5
    public final void a(xl5 xl5Var, int i2, ArrayList arrayList, xl5 xl5Var2) {
        fl6.g(xl5Var, i2, arrayList, xl5Var2, this);
    }

    @Override // defpackage.yl5
    public final void c(j72 j72Var, Object obj) {
        if (obj == q26.g) {
            this.g.k(j72Var);
        } else if (obj == q26.f3932i) {
            this.f.k(j72Var);
        } else if (obj == q26.f3931h) {
            this.f2639h.k(j72Var);
        }
    }

    @Override // defpackage.ne0
    public final void f() {
        this.k = false;
        this.e.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0028  */
    /* JADX WARN: Code duplicated, block: B:12:0x002c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0032 A[SYNTHETIC] */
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
                    this.f2640i.a.add(vkaVar);
                    vkaVar.a(this);
                } else if (fp1Var instanceof a19) {
                    this.j = ((a19) fp1Var).b;
                }
            } else if (fp1Var instanceof a19) {
                this.j = ((a19) fp1Var).b;
            }
            i2++;
        }
    }

    @Override // defpackage.fp1
    public final String getName() {
        return this.c;
    }

    @Override // defpackage.xl7
    public final Path getPath() {
        re0 re0Var;
        boolean z = this.k;
        Path path = this.a;
        if (z) {
            return path;
        }
        path.reset();
        if (this.d) {
            this.k = true;
            return path;
        }
        PointF pointF = (PointF) this.g.f();
        float f = pointF.x / 2.0f;
        float f2 = pointF.y / 2.0f;
        pq3 pq3Var = this.f2639h;
        float fM = pq3Var == null ? 0.0f : pq3Var.m();
        if (fM == 0.0f && (re0Var = this.j) != null) {
            fM = Math.min(((Float) re0Var.f()).floatValue(), Math.min(f, f2));
        }
        float fMin = Math.min(f, f2);
        if (fM > fMin) {
            fM = fMin;
        }
        PointF pointF2 = (PointF) this.f.f();
        path.moveTo(pointF2.x + f, (pointF2.y - f2) + fM);
        path.lineTo(pointF2.x + f, (pointF2.y + f2) - fM);
        RectF rectF = this.b;
        if (fM > 0.0f) {
            float f3 = pointF2.x + f;
            float f4 = fM * 2.0f;
            float f5 = pointF2.y + f2;
            rectF.set(f3 - f4, f5 - f4, f3, f5);
            path.arcTo(rectF, 0.0f, 90.0f, false);
        }
        path.lineTo((pointF2.x - f) + fM, pointF2.y + f2);
        if (fM > 0.0f) {
            float f6 = pointF2.x - f;
            float f7 = pointF2.y + f2;
            float f8 = fM * 2.0f;
            rectF.set(f6, f7 - f8, f8 + f6, f7);
            path.arcTo(rectF, 90.0f, 90.0f, false);
        }
        path.lineTo(pointF2.x - f, (pointF2.y - f2) + fM);
        if (fM > 0.0f) {
            float f9 = pointF2.x - f;
            float f10 = pointF2.y - f2;
            float f11 = fM * 2.0f;
            rectF.set(f9, f10, f9 + f11, f11 + f10);
            path.arcTo(rectF, 180.0f, 90.0f, false);
        }
        path.lineTo((pointF2.x + f) - fM, pointF2.y - f2);
        if (fM > 0.0f) {
            float f12 = pointF2.x + f;
            float f13 = fM * 2.0f;
            float f14 = pointF2.y - f2;
            rectF.set(f12 - f13, f14, f12, f13 + f14);
            path.arcTo(rectF, 270.0f, 90.0f, false);
        }
        path.close();
        this.f2640i.c(path);
        this.k = true;
        return path;
    }
}
