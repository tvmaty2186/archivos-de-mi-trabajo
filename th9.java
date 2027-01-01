package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class th9 {
    public float a;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public final ArrayList g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f4202h = new ArrayList();

    public th9() {
        e(0.0f, 0.0f, 270.0f, 0.0f);
    }

    public final void a(float f, float f2, float f3, float f4, float f5, float f6) {
        ph9 ph9Var = new ph9(f, f2, f3, f4);
        ph9Var.f = f5;
        ph9Var.g = f6;
        this.g.add(ph9Var);
        nh9 nh9Var = new nh9(ph9Var);
        float f7 = f5 + f6;
        boolean z = f6 < 0.0f;
        if (z) {
            f5 = (f5 + 180.0f) % 360.0f;
        }
        float f8 = z ? (180.0f + f7) % 360.0f : f7;
        b(f5);
        this.f4202h.add(nh9Var);
        this.e = f8;
        double d = f7;
        this.c = (((f3 - f) / 2.0f) * ((float) Math.cos(Math.toRadians(d)))) + ((f + f3) * 0.5f);
        this.d = (((f4 - f2) / 2.0f) * ((float) Math.sin(Math.toRadians(d)))) + ((f2 + f4) * 0.5f);
    }

    public final void b(float f) {
        float f2 = this.e;
        if (f2 == f) {
            return;
        }
        float f3 = ((f - f2) + 360.0f) % 360.0f;
        if (f3 > 180.0f) {
            return;
        }
        float f4 = this.c;
        float f5 = this.d;
        ph9 ph9Var = new ph9(f4, f5, f4, f5);
        ph9Var.f = this.e;
        ph9Var.g = f3;
        this.f4202h.add(new nh9(ph9Var));
        this.e = f;
    }

    public final void c(Matrix matrix, Path path) {
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((rh9) arrayList.get(i2)).a(matrix, path);
        }
    }

    public final void d(float f, float f2) {
        qh9 qh9Var = new qh9();
        qh9Var.b = f;
        qh9Var.c = f2;
        this.g.add(qh9Var);
        oh9 oh9Var = new oh9(qh9Var, this.c, this.d);
        float fB = oh9Var.b() + 270.0f;
        float fB2 = oh9Var.b() + 270.0f;
        b(fB);
        this.f4202h.add(oh9Var);
        this.e = fB2;
        this.c = f;
        this.d = f2;
    }

    public final void e(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = (f3 + f4) % 360.0f;
        this.g.clear();
        this.f4202h.clear();
    }
}
