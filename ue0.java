package defpackage;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.os.Build;
import com.airbnb.lottie.AsyncUpdates;
import com.airbnb.lottie.b;
import com.airbnb.lottie.model.content.LBlendMode;
import com.airbnb.lottie.model.content.Mask$MaskMode;
import com.airbnb.lottie.model.layer.Layer$MatteType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ue0 implements p13, ne0, yl5 {
    public float A;
    public BlurMaskFilter B;
    public vm5 C;
    public final Path a = new Path();
    public final Matrix b = new Matrix();
    public final Matrix c = new Matrix();
    public final vm5 d = new vm5(1, 0);
    public final vm5 e;
    public final vm5 f;
    public final vm5 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final vm5 f4287h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f4288i;
    public final RectF j;
    public final RectF k;
    public final RectF l;
    public final RectF m;
    public final Matrix n;
    public final b o;
    public final co5 p;
    public final i93 q;
    public final pq3 r;
    public ue0 s;
    public ue0 t;
    public List u;
    public final ArrayList v;
    public final ria w;
    public boolean x;
    public boolean y;
    public vm5 z;

    public ue0(b bVar, co5 co5Var) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.e = new vm5(mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.f = new vm5(mode2);
        vm5 vm5Var = new vm5(1, 0);
        this.g = vm5Var;
        PorterDuff.Mode mode3 = PorterDuff.Mode.CLEAR;
        vm5 vm5Var2 = new vm5();
        vm5Var2.setXfermode(new PorterDuffXfermode(mode3));
        this.f4287h = vm5Var2;
        this.f4288i = new RectF();
        this.j = new RectF();
        this.k = new RectF();
        this.l = new RectF();
        this.m = new RectF();
        this.n = new Matrix();
        this.v = new ArrayList();
        this.x = true;
        this.A = 0.0f;
        this.o = bVar;
        this.p = co5Var;
        List list = co5Var.f467h;
        if (co5Var.u == Layer$MatteType.INVERT) {
            vm5Var.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            vm5Var.setXfermode(new PorterDuffXfermode(mode));
        }
        dn dnVar = co5Var.f468i;
        dnVar.getClass();
        ria riaVar = new ria(dnVar);
        this.w = riaVar;
        riaVar.b(this);
        if (list != null && !list.isEmpty()) {
            i93 i93Var = new i93(list);
            this.q = i93Var;
            ArrayList arrayList = (ArrayList) i93Var.b;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((re0) obj).a(this);
            }
            ArrayList arrayList2 = (ArrayList) this.q.c;
            int size2 = arrayList2.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                re0 re0Var = (re0) obj2;
                d(re0Var);
                re0Var.a(this);
            }
        }
        co5 co5Var2 = this.p;
        if (co5Var2.t.isEmpty()) {
            if (true != this.x) {
                this.x = true;
                this.o.invalidateSelf();
                return;
            }
            return;
        }
        pq3 pq3Var = new pq3(co5Var2.t);
        this.r = pq3Var;
        pq3Var.b = true;
        pq3Var.a(new ne0() { // from class: se0
            @Override // defpackage.ne0
            public final void f() {
                ue0 ue0Var = this.a;
                boolean z = ue0Var.r.m() == 1.0f;
                if (z != ue0Var.x) {
                    ue0Var.x = z;
                    ue0Var.o.invalidateSelf();
                }
            }
        });
        boolean z = ((Float) this.r.f()).floatValue() == 1.0f;
        if (z != this.x) {
            this.x = z;
            this.o.invalidateSelf();
        }
        d(this.r);
    }

    @Override // defpackage.yl5
    public final void a(xl5 xl5Var, int i2, ArrayList arrayList, xl5 xl5Var2) {
        ue0 ue0Var = this.s;
        co5 co5Var = this.p;
        if (ue0Var != null) {
            String str = ue0Var.p.c;
            xl5 xl5Var3 = new xl5(xl5Var2);
            xl5Var3.a.add(str);
            if (xl5Var.a(i2, this.s.p.c)) {
                ue0 ue0Var2 = this.s;
                xl5 xl5Var4 = new xl5(xl5Var3);
                xl5Var4.b = ue0Var2;
                arrayList.add(xl5Var4);
            }
            if (xl5Var.c(i2, this.s.p.c) && xl5Var.d(i2, co5Var.c)) {
                this.s.o(xl5Var, xl5Var.b(i2, this.s.p.c) + i2, arrayList, xl5Var3);
            }
        }
        String str2 = co5Var.c;
        String str3 = co5Var.c;
        if (xl5Var.c(i2, str2)) {
            if (!"__container".equals(str3)) {
                xl5 xl5Var5 = new xl5(xl5Var2);
                xl5Var5.a.add(str3);
                if (xl5Var.a(i2, str3)) {
                    xl5 xl5Var6 = new xl5(xl5Var5);
                    xl5Var6.b = this;
                    arrayList.add(xl5Var6);
                }
                xl5Var2 = xl5Var5;
            }
            if (xl5Var.d(i2, str3)) {
                o(xl5Var, xl5Var.b(i2, str3) + i2, arrayList, xl5Var2);
            }
        }
    }

    @Override // defpackage.p13
    public void b(RectF rectF, Matrix matrix, boolean z) {
        this.f4288i.set(0.0f, 0.0f, 0.0f, 0.0f);
        h();
        Matrix matrix2 = this.n;
        matrix2.set(matrix);
        if (z) {
            List list = this.u;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    matrix2.preConcat(((ue0) this.u.get(size)).w.e());
                }
            } else {
                ue0 ue0Var = this.t;
                if (ue0Var != null) {
                    matrix2.preConcat(ue0Var.w.e());
                }
            }
        }
        matrix2.preConcat(this.w.e());
    }

    public void c(j72 j72Var, Object obj) {
        this.w.c(j72Var, obj);
    }

    public final void d(re0 re0Var) {
        if (re0Var == null) {
            return;
        }
        this.v.add(re0Var);
    }

    @Override // defpackage.p13
    public final void e(Canvas canvas, Matrix matrix, int i2, m23 m23Var) {
        i93 i93Var;
        float f;
        vm5 vm5Var;
        Integer num;
        AsyncUpdates asyncUpdates = um5.a;
        if (this.x) {
            co5 co5Var = this.p;
            boolean z = co5Var.v;
            LBlendMode lBlendMode = co5Var.y;
            if (z) {
                return;
            }
            h();
            Matrix matrix2 = this.b;
            matrix2.reset();
            matrix2.set(matrix);
            for (int size = this.u.size() - 1; size >= 0; size--) {
                matrix2.preConcat(((ue0) this.u.get(size)).w.e());
            }
            AsyncUpdates asyncUpdates2 = um5.a;
            ria riaVar = this.w;
            re0 re0Var = riaVar.j;
            int iIntValue = (int) ((((i2 / 255.0f) * ((re0Var == null || (num = (Integer) re0Var.f()) == null) ? 100 : num.intValue())) / 100.0f) * 255.0f);
            if (this.s == null && !l() && lBlendMode == LBlendMode.NORMAL) {
                matrix2.preConcat(riaVar.e());
                j(canvas, matrix2, iIntValue, m23Var);
                m();
                return;
            }
            RectF rectF = this.f4288i;
            b(rectF, matrix2, false);
            if (this.s != null && co5Var.u != Layer$MatteType.INVERT) {
                RectF rectF2 = this.l;
                rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
                this.s.b(rectF2, matrix, true);
                if (!rectF.intersect(rectF2)) {
                    rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                }
            }
            matrix2.preConcat(riaVar.e());
            RectF rectF3 = this.k;
            rectF3.set(0.0f, 0.0f, 0.0f, 0.0f);
            boolean zL = l();
            i93 i93Var2 = this.q;
            Path path = this.a;
            if (zL) {
                int size2 = ((List) i93Var2.d).size();
                int i3 = 0;
                while (true) {
                    if (i3 < size2) {
                        b86 b86Var = (b86) ((List) i93Var2.d).get(i3);
                        Path path2 = (Path) ((re0) ((ArrayList) i93Var2.b).get(i3)).f();
                        if (path2 != null) {
                            path.set(path2);
                            path.transform(matrix2);
                            int i4 = te0.b[b86Var.a.ordinal()];
                            if (i4 == 1 || i4 == 2 || ((i4 == 3 || i4 == 4) && b86Var.d)) {
                                i93Var = i93Var2;
                                f = 0.0f;
                            } else {
                                RectF rectF4 = this.m;
                                path.computeBounds(rectF4, false);
                                if (i3 == 0) {
                                    rectF3.set(rectF4);
                                } else {
                                    rectF3.set(Math.min(rectF3.left, rectF4.left), Math.min(rectF3.top, rectF4.top), Math.max(rectF3.right, rectF4.right), Math.max(rectF3.bottom, rectF4.bottom));
                                }
                            }
                        }
                        i3++;
                        size2 = size2;
                        i93Var2 = i93Var2;
                    } else {
                        i93Var = i93Var2;
                        if (rectF.intersect(rectF3)) {
                            f = 0.0f;
                        } else {
                            f = 0.0f;
                            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                    }
                }
            } else {
                i93Var = i93Var2;
                f = 0.0f;
            }
            float width = canvas.getWidth();
            float height = canvas.getHeight();
            RectF rectF5 = this.j;
            rectF5.set(f, f, width, height);
            Matrix matrix3 = this.c;
            canvas.getMatrix(matrix3);
            if (!matrix3.isIdentity()) {
                matrix3.invert(matrix3);
                matrix3.mapRect(rectF5);
            }
            if (!rectF.intersect(rectF5)) {
                rectF.set(f, f, f, f);
            }
            AsyncUpdates asyncUpdates3 = um5.a;
            if (rectF.width() >= 1.0f && rectF.height() >= 1.0f) {
                vm5 vm5Var2 = this.d;
                vm5Var2.setAlpha(255);
                wj7.a(vm5Var2, lBlendMode.toNativeBlendMode());
                tya.e(canvas, rectF, vm5Var2);
                if (lBlendMode != LBlendMode.MULTIPLY) {
                    i(canvas);
                } else {
                    if (this.C == null) {
                        vm5 vm5Var3 = new vm5();
                        this.C = vm5Var3;
                        vm5Var3.setColor(-1);
                    }
                    canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.C);
                }
                j(canvas, matrix2, iIntValue, m23Var);
                if (l()) {
                    Paint paint = this.e;
                    canvas.saveLayer(rectF, paint);
                    if (Build.VERSION.SDK_INT < 28) {
                        i(canvas);
                    }
                    int i5 = 0;
                    while (true) {
                        List list = (List) i93Var.d;
                        ArrayList arrayList = (ArrayList) i93Var.b;
                        if (i5 >= list.size()) {
                            break;
                        }
                        b86 b86Var2 = (b86) list.get(i5);
                        re0 re0Var2 = (re0) arrayList.get(i5);
                        re0 re0Var3 = (re0) ((ArrayList) i93Var.c).get(i5);
                        int[] iArr = te0.b;
                        int i6 = i5;
                        Mask$MaskMode mask$MaskMode = b86Var2.a;
                        boolean z2 = b86Var2.d;
                        int i7 = iArr[mask$MaskMode.ordinal()];
                        if (i7 != 1) {
                            Paint paint2 = this.f;
                            if (i7 == 2) {
                                if (i6 == 0) {
                                    vm5Var2.setColor(-16777216);
                                    vm5Var2.setAlpha(255);
                                    canvas.drawRect(rectF, vm5Var2);
                                }
                                if (z2) {
                                    tya.e(canvas, rectF, paint2);
                                    canvas.drawRect(rectF, vm5Var2);
                                    paint2.setAlpha((int) (((Integer) re0Var3.f()).intValue() * 2.55f));
                                    path.set((Path) re0Var2.f());
                                    path.transform(matrix2);
                                    canvas.drawPath(path, paint2);
                                    canvas.restore();
                                } else {
                                    path.set((Path) re0Var2.f());
                                    path.transform(matrix2);
                                    canvas.drawPath(path, paint2);
                                }
                            } else if (i7 != 3) {
                                if (i7 == 4) {
                                    if (z2) {
                                        tya.e(canvas, rectF, vm5Var2);
                                        canvas.drawRect(rectF, vm5Var2);
                                        path.set((Path) re0Var2.f());
                                        path.transform(matrix2);
                                        vm5Var2.setAlpha((int) (((Integer) re0Var3.f()).intValue() * 2.55f));
                                        canvas.drawPath(path, paint2);
                                        canvas.restore();
                                    } else {
                                        path.set((Path) re0Var2.f());
                                        path.transform(matrix2);
                                        vm5Var2.setAlpha((int) (((Integer) re0Var3.f()).intValue() * 2.55f));
                                        canvas.drawPath(path, vm5Var2);
                                    }
                                }
                            } else if (z2) {
                                tya.e(canvas, rectF, paint);
                                canvas.drawRect(rectF, vm5Var2);
                                paint2.setAlpha((int) (((Integer) re0Var3.f()).intValue() * 2.55f));
                                path.set((Path) re0Var2.f());
                                path.transform(matrix2);
                                canvas.drawPath(path, paint2);
                                canvas.restore();
                            } else {
                                tya.e(canvas, rectF, paint);
                                path.set((Path) re0Var2.f());
                                path.transform(matrix2);
                                vm5Var2.setAlpha((int) (((Integer) re0Var3.f()).intValue() * 2.55f));
                                canvas.drawPath(path, vm5Var2);
                                canvas.restore();
                            }
                        } else {
                            if (!arrayList.isEmpty()) {
                                int i8 = 0;
                                while (true) {
                                    if (i8 >= list.size()) {
                                        vm5Var2.setAlpha(255);
                                        canvas.drawRect(rectF, vm5Var2);
                                        break;
                                    } else if (((b86) list.get(i8)).a == Mask$MaskMode.MASK_MODE_NONE) {
                                        i8++;
                                    }
                                }
                            }
                            i5 = i6 + 1;
                        }
                        i5 = i6 + 1;
                    }
                    AsyncUpdates asyncUpdates4 = um5.a;
                    canvas.restore();
                }
                if (this.s != null) {
                    canvas.saveLayer(rectF, this.g);
                    i(canvas);
                    this.s.e(canvas, matrix, iIntValue, null);
                    canvas.restore();
                }
                canvas.restore();
            }
            if (this.y && (vm5Var = this.z) != null) {
                vm5Var.setStyle(Paint.Style.STROKE);
                this.z.setColor(-251901);
                this.z.setStrokeWidth(4.0f);
                canvas.drawRect(rectF, this.z);
                this.z.setStyle(Paint.Style.FILL);
                this.z.setColor(1357638635);
                canvas.drawRect(rectF, this.z);
            }
            m();
        }
    }

    @Override // defpackage.ne0
    public final void f() {
        this.o.invalidateSelf();
    }

    public final void h() {
        if (this.u != null) {
            return;
        }
        if (this.t == null) {
            this.u = Collections.EMPTY_LIST;
            return;
        }
        this.u = new ArrayList();
        for (ue0 ue0Var = this.t; ue0Var != null; ue0Var = ue0Var.t) {
            this.u.add(ue0Var);
        }
    }

    public final void i(Canvas canvas) {
        AsyncUpdates asyncUpdates = um5.a;
        RectF rectF = this.f4288i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f4287h);
    }

    public abstract void j(Canvas canvas, Matrix matrix, int i2, m23 m23Var);

    public ab6 k() {
        return this.p.w;
    }

    public final boolean l() {
        i93 i93Var = this.q;
        return (i93Var == null || ((ArrayList) i93Var.b).isEmpty()) ? false : true;
    }

    public final void m() {
        ao7 ao7Var = this.o.a.a;
        String str = this.p.c;
        HashMap map = ao7Var.c;
        if (ao7Var.a) {
            ha6 ha6Var = (ha6) map.get(str);
            if (ha6Var == null) {
                ha6Var = new ha6();
                map.put(str, ha6Var);
            }
            int i2 = ha6Var.a + 1;
            ha6Var.a = i2;
            if (i2 == Integer.MAX_VALUE) {
                ha6Var.a = i2 / 2;
            }
            if (str.equals("__container")) {
                yy yyVar = ao7Var.b;
                yyVar.getClass();
                xy xyVar = new xy(yyVar);
                if (xyVar.hasNext()) {
                    xyVar.next().getClass();
                    j2b.c();
                }
            }
        }
    }

    public final void n(re0 re0Var) {
        this.v.remove(re0Var);
    }

    public void p(boolean z) {
        if (z && this.z == null) {
            this.z = new vm5();
        }
        this.y = z;
    }

    public void q(float f) {
        AsyncUpdates asyncUpdates = um5.a;
        ria riaVar = this.w;
        re0 re0Var = riaVar.j;
        if (re0Var != null) {
            re0Var.j(f);
        }
        re0 re0Var2 = riaVar.m;
        if (re0Var2 != null) {
            re0Var2.j(f);
        }
        re0 re0Var3 = riaVar.n;
        if (re0Var3 != null) {
            re0Var3.j(f);
        }
        re0 re0Var4 = riaVar.f;
        if (re0Var4 != null) {
            re0Var4.j(f);
        }
        re0 re0Var5 = riaVar.g;
        if (re0Var5 != null) {
            re0Var5.j(f);
        }
        re0 re0Var6 = riaVar.f4052h;
        if (re0Var6 != null) {
            re0Var6.j(f);
        }
        re0 re0Var7 = riaVar.f4053i;
        if (re0Var7 != null) {
            re0Var7.j(f);
        }
        pq3 pq3Var = riaVar.k;
        if (pq3Var != null) {
            pq3Var.j(f);
        }
        pq3 pq3Var2 = riaVar.l;
        if (pq3Var2 != null) {
            pq3Var2.j(f);
        }
        int i2 = 0;
        i93 i93Var = this.q;
        if (i93Var != null) {
            ArrayList arrayList = (ArrayList) i93Var.b;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                ((re0) arrayList.get(i3)).j(f);
            }
            AsyncUpdates asyncUpdates2 = um5.a;
        }
        pq3 pq3Var3 = this.r;
        if (pq3Var3 != null) {
            pq3Var3.j(f);
        }
        ue0 ue0Var = this.s;
        if (ue0Var != null) {
            ue0Var.q(f);
        }
        while (true) {
            ArrayList arrayList2 = this.v;
            if (i2 >= arrayList2.size()) {
                AsyncUpdates asyncUpdates3 = um5.a;
                return;
            } else {
                ((re0) arrayList2.get(i2)).j(f);
                i2++;
            }
        }
    }

    @Override // defpackage.fp1
    public final void g(List list, List list2) {
    }

    public void o(xl5 xl5Var, int i2, ArrayList arrayList, xl5 xl5Var2) {
    }
}
