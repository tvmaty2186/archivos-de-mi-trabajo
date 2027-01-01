package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class r0b extends s0b {
    public final Matrix a;
    public final ArrayList b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f3998h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f3999i;
    public final Matrix j;
    public String k;

    public r0b(r0b r0bVar, uy uyVar) {
        t0b p0bVar;
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.f3998h = 0.0f;
        this.f3999i = 0.0f;
        Matrix matrix = new Matrix();
        this.j = matrix;
        this.k = null;
        this.c = r0bVar.c;
        this.d = r0bVar.d;
        this.e = r0bVar.e;
        this.f = r0bVar.f;
        this.g = r0bVar.g;
        this.f3998h = r0bVar.f3998h;
        this.f3999i = r0bVar.f3999i;
        String str = r0bVar.k;
        this.k = str;
        if (str != null) {
            uyVar.put(str, this);
        }
        matrix.set(r0bVar.j);
        ArrayList arrayList = r0bVar.b;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            Object obj = arrayList.get(i2);
            if (obj instanceof r0b) {
                this.b.add(new r0b((r0b) obj, uyVar));
            } else {
                if (obj instanceof q0b) {
                    q0b q0bVar = (q0b) obj;
                    q0b q0bVar2 = new q0b(q0bVar);
                    q0bVar2.e = 0.0f;
                    q0bVar2.g = 1.0f;
                    q0bVar2.f3925h = 1.0f;
                    q0bVar2.f3926i = 0.0f;
                    q0bVar2.j = 1.0f;
                    q0bVar2.k = 0.0f;
                    q0bVar2.l = Paint.Cap.BUTT;
                    q0bVar2.m = Paint.Join.MITER;
                    q0bVar2.n = 4.0f;
                    q0bVar2.d = q0bVar.d;
                    q0bVar2.e = q0bVar.e;
                    q0bVar2.g = q0bVar.g;
                    q0bVar2.f = q0bVar.f;
                    q0bVar2.c = q0bVar.c;
                    q0bVar2.f3925h = q0bVar.f3925h;
                    q0bVar2.f3926i = q0bVar.f3926i;
                    q0bVar2.j = q0bVar.j;
                    q0bVar2.k = q0bVar.k;
                    q0bVar2.l = q0bVar.l;
                    q0bVar2.m = q0bVar.m;
                    q0bVar2.n = q0bVar.n;
                    p0bVar = q0bVar2;
                } else {
                    if (!(obj instanceof p0b)) {
                        j2b.h("Unknown object in the tree!");
                        throw null;
                    }
                    p0bVar = new p0b((p0b) obj);
                }
                this.b.add(p0bVar);
                Object obj2 = p0bVar.b;
                if (obj2 != null) {
                    uyVar.put(obj2, p0bVar);
                }
            }
        }
    }

    @Override // defpackage.s0b
    public final boolean a() {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i2 >= arrayList.size()) {
                return false;
            }
            if (((s0b) arrayList.get(i2)).a()) {
                return true;
            }
            i2++;
        }
    }

    @Override // defpackage.s0b
    public final boolean b(int[] iArr) {
        int i2 = 0;
        boolean zB = false;
        while (true) {
            ArrayList arrayList = this.b;
            if (i2 >= arrayList.size()) {
                return zB;
            }
            zB |= ((s0b) arrayList.get(i2)).b(iArr);
            i2++;
        }
    }

    public final void c() {
        Matrix matrix = this.j;
        matrix.reset();
        matrix.postTranslate(-this.d, -this.e);
        matrix.postScale(this.f, this.g);
        matrix.postRotate(this.c, 0.0f, 0.0f);
        matrix.postTranslate(this.f3998h + this.d, this.f3999i + this.e);
    }

    public String getGroupName() {
        return this.k;
    }

    public Matrix getLocalMatrix() {
        return this.j;
    }

    public float getPivotX() {
        return this.d;
    }

    public float getPivotY() {
        return this.e;
    }

    public float getRotation() {
        return this.c;
    }

    public float getScaleX() {
        return this.f;
    }

    public float getScaleY() {
        return this.g;
    }

    public float getTranslateX() {
        return this.f3998h;
    }

    public float getTranslateY() {
        return this.f3999i;
    }

    public void setPivotX(float f) {
        if (f != this.d) {
            this.d = f;
            c();
        }
    }

    public void setPivotY(float f) {
        if (f != this.e) {
            this.e = f;
            c();
        }
    }

    public void setRotation(float f) {
        if (f != this.c) {
            this.c = f;
            c();
        }
    }

    public void setScaleX(float f) {
        if (f != this.f) {
            this.f = f;
            c();
        }
    }

    public void setScaleY(float f) {
        if (f != this.g) {
            this.g = f;
            c();
        }
    }

    public void setTranslateX(float f) {
        if (f != this.f3998h) {
            this.f3998h = f;
            c();
        }
    }

    public void setTranslateY(float f) {
        if (f != this.f3999i) {
            this.f3999i = f;
            c();
        }
    }

    public r0b() {
        this.a = new Matrix();
        this.b = new ArrayList();
        this.c = 0.0f;
        this.d = 0.0f;
        this.e = 0.0f;
        this.f = 1.0f;
        this.g = 1.0f;
        this.f3998h = 0.0f;
        this.f3999i = 0.0f;
        this.j = new Matrix();
        this.k = null;
    }
}
