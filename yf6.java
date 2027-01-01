package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import io.bidmachine.media3.exoplayer.a;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class yf6 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f4625h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f4626i;
    public final Object j;
    public final Object k;
    public Object l;
    public Object m;

    public yf6() {
        this.a = 2;
        this.f4625h = new th9[4];
        this.b = new Matrix[4];
        this.c = new Matrix[4];
        this.d = new PointF();
        this.e = new Path();
        this.f4626i = new Path();
        this.f = new th9();
        this.j = new float[2];
        this.k = new float[2];
        this.l = new Path();
        this.m = new Path();
        this.g = true;
        for (int i2 = 0; i2 < 4; i2++) {
            ((th9[]) this.f4625h)[i2] = new th9();
            ((Matrix[]) this.b)[i2] = new Matrix();
            ((Matrix[]) this.c)[i2] = new Matrix();
        }
    }

    public kda a(int i2, ArrayList arrayList, pk9 pk9Var) {
        ArrayList arrayList2 = (ArrayList) this.b;
        if (!arrayList.isEmpty()) {
            this.l = pk9Var;
            for (int i3 = i2; i3 < arrayList.size() + i2; i3++) {
                xf6 xf6Var = (xf6) arrayList.get(i3 - i2);
                if (i3 > 0) {
                    xf6 xf6Var2 = (xf6) arrayList2.get(i3 - 1);
                    xf6Var.d = xf6Var2.a.o.b.o() + xf6Var2.d;
                    xf6Var.e = false;
                    xf6Var.c.clear();
                } else {
                    xf6Var.d = 0;
                    xf6Var.e = false;
                    xf6Var.c.clear();
                }
                int iO = xf6Var.a.o.b.o();
                for (int i4 = i3; i4 < arrayList2.size(); i4++) {
                    ((xf6) arrayList2.get(i4)).d += iO;
                }
                arrayList2.add(i3, xf6Var);
                ((HashMap) this.d).put(xf6Var.b, xf6Var);
                if (this.g) {
                    k(xf6Var);
                    if (((IdentityHashMap) this.c).isEmpty()) {
                        ((HashSet) this.f).add(xf6Var);
                    } else {
                        vf6 vf6Var = (vf6) ((HashMap) this.e).get(xf6Var);
                        if (vf6Var != null) {
                            vf6Var.a.b(vf6Var.b);
                        }
                    }
                }
            }
        }
        return d();
    }

    public lda b(int i2, ArrayList arrayList, ok9 ok9Var) {
        ArrayList arrayList2 = (ArrayList) this.b;
        if (!arrayList.isEmpty()) {
            this.l = ok9Var;
            for (int i3 = i2; i3 < arrayList.size() + i2; i3++) {
                wf6 wf6Var = (wf6) arrayList.get(i3 - i2);
                if (i3 > 0) {
                    wf6 wf6Var2 = (wf6) arrayList2.get(i3 - 1);
                    wf6Var.d = wf6Var2.a.o.b.o() + wf6Var2.d;
                    wf6Var.e = false;
                    wf6Var.c.clear();
                } else {
                    wf6Var.d = 0;
                    wf6Var.e = false;
                    wf6Var.c.clear();
                }
                int iO = wf6Var.a.o.b.o();
                for (int i4 = i3; i4 < arrayList2.size(); i4++) {
                    ((wf6) arrayList2.get(i4)).d += iO;
                }
                arrayList2.add(i3, wf6Var);
                ((HashMap) this.d).put(wf6Var.b, wf6Var);
                if (this.g) {
                    j(wf6Var);
                    if (((IdentityHashMap) this.c).isEmpty()) {
                        ((HashSet) this.f).add(wf6Var);
                    } else {
                        uf6 uf6Var = (uf6) ((HashMap) this.e).get(wf6Var);
                        if (uf6Var != null) {
                            uf6Var.a.c(uf6Var.b);
                        }
                    }
                }
            }
        }
        return e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void c(bh9 bh9Var, float f, RectF rectF, du4 du4Var, Path path) {
        char c;
        int i2;
        k53 k53Var;
        Path path2;
        du4 du4Var2;
        char c2;
        hs1 hs1Var;
        f94 f94Var;
        du4 du4Var3 = du4Var;
        Path path3 = path;
        Matrix[] matrixArr = (Matrix[]) this.c;
        float[] fArr = (float[]) this.j;
        th9[] th9VarArr = (th9[]) this.f4625h;
        Matrix[] matrixArr2 = (Matrix[]) this.b;
        path3.rewind();
        Path path4 = (Path) this.e;
        path4.rewind();
        Path path5 = (Path) this.f4626i;
        path5.rewind();
        path5.addRect(rectF, Path.Direction.CW);
        int i3 = 0;
        while (true) {
            c = 0;
            if (i3 >= 4) {
                break;
            }
            PointF pointF = (PointF) this.d;
            if (i3 == 1) {
                hs1Var = bh9Var.g;
            } else if (i3 != 2) {
                hs1Var = i3 != 3 ? bh9Var.f : bh9Var.e;
            } else {
                hs1Var = bh9Var.f353h;
            }
            if (i3 == 1) {
                f94Var = bh9Var.c;
            } else if (i3 != 2) {
                f94Var = i3 != 3 ? bh9Var.b : bh9Var.a;
            } else {
                f94Var = bh9Var.d;
            }
            Matrix[] matrixArr3 = matrixArr;
            th9 th9Var = th9VarArr[i3];
            f94Var.getClass();
            f94Var.r(th9Var, f, hs1Var.b(rectF));
            int i4 = i3 + 1;
            float f2 = (i4 % 4) * 90;
            matrixArr2[i3].reset();
            if (i3 == 1) {
                pointF.set(rectF.right, rectF.bottom);
            } else if (i3 == 2) {
                pointF.set(rectF.left, rectF.bottom);
            } else if (i3 != 3) {
                pointF.set(rectF.right, rectF.top);
            } else {
                pointF.set(rectF.left, rectF.top);
            }
            matrixArr2[i3].setTranslate(pointF.x, pointF.y);
            matrixArr2[i3].preRotate(f2);
            th9 th9Var2 = th9VarArr[i3];
            fArr[0] = th9Var2.c;
            fArr[1] = th9Var2.d;
            matrixArr2[i3].mapPoints(fArr);
            matrixArr3[i3].reset();
            matrixArr3[i3].setTranslate(fArr[0], fArr[1]);
            matrixArr3[i3].preRotate(f2);
            i3 = i4;
            matrixArr = matrixArr3;
        }
        Matrix[] matrixArr4 = matrixArr;
        char c3 = 1;
        int i5 = 0;
        for (i2 = 4; i5 < i2; i2 = 4) {
            th9 th9Var3 = th9VarArr[i5];
            fArr[c] = th9Var3.a;
            fArr[c3] = th9Var3.b;
            matrixArr2[i5].mapPoints(fArr);
            if (i5 == 0) {
                path3.moveTo(fArr[c], fArr[c3]);
            } else {
                path3.lineTo(fArr[c], fArr[c3]);
            }
            th9VarArr[i5].c(matrixArr2[i5], path3);
            if (du4Var3 != null) {
                th9 th9Var4 = th9VarArr[i5];
                Matrix matrix = matrixArr2[i5];
                g96 g96Var = (g96) du4Var3.a;
                BitSet bitSet = g96Var.d;
                th9Var4.getClass();
                bitSet.set(i5, (boolean) c);
                sh9[] sh9VarArr = g96Var.b;
                th9Var4.b(th9Var4.f);
                sh9VarArr[i5] = new mh9(new ArrayList(th9Var4.f4202h), new Matrix(matrix));
            }
            Path path6 = (Path) this.l;
            th9 th9Var5 = (th9) this.f;
            int i6 = i5 + 1;
            int i7 = i6 % 4;
            th9 th9Var6 = th9VarArr[i5];
            th9[] th9VarArr2 = th9VarArr;
            fArr[0] = th9Var6.c;
            fArr[1] = th9Var6.d;
            matrixArr2[i5].mapPoints(fArr);
            float[] fArr2 = (float[]) this.k;
            th9 th9Var7 = th9VarArr2[i7];
            Matrix[] matrixArr5 = matrixArr2;
            fArr2[0] = th9Var7.a;
            fArr2[1] = th9Var7.b;
            matrixArr5[i7].mapPoints(fArr2);
            float fMax = Math.max(((float) Math.hypot(fArr[0] - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
            th9 th9Var8 = th9VarArr2[i5];
            fArr[0] = th9Var8.c;
            fArr[1] = th9Var8.d;
            matrixArr5[i5].mapPoints(fArr);
            float fAbs = (i5 == 1 || i5 == 3) ? Math.abs(rectF.centerX() - fArr[0]) : Math.abs(rectF.centerY() - fArr[1]);
            th9Var5.e(0.0f, 0.0f, 270.0f, 0.0f);
            if (i5 == 1) {
                k53Var = bh9Var.k;
            } else if (i5 != 2) {
                k53Var = i5 != 3 ? bh9Var.j : bh9Var.f354i;
            } else {
                k53Var = bh9Var.l;
            }
            k53Var.l(fMax, fAbs, f, th9Var5);
            path6.reset();
            th9Var5.c(matrixArr4[i5], path6);
            if (this.g && (k53Var.k() || i(path6, i5) || i(path6, i7))) {
                path6.op(path6, path5, Path.Op.DIFFERENCE);
                fArr[0] = th9Var5.a;
                c3 = 1;
                fArr[1] = th9Var5.b;
                matrixArr4[i5].mapPoints(fArr);
                path4.moveTo(fArr[0], fArr[1]);
                th9Var5.c(matrixArr4[i5], path4);
                path2 = path;
            } else {
                c3 = 1;
                path2 = path;
                th9Var5.c(matrixArr4[i5], path2);
            }
            if (du4Var != null) {
                Matrix matrix2 = matrixArr4[i5];
                du4Var2 = du4Var;
                g96 g96Var2 = (g96) du4Var2.a;
                c2 = 0;
                g96Var2.d.set(i5 + 4, false);
                sh9[] sh9VarArr2 = g96Var2.c;
                th9Var5.b(th9Var5.f);
                sh9VarArr2[i5] = new mh9(new ArrayList(th9Var5.f4202h), new Matrix(matrix2));
            } else {
                du4Var2 = du4Var;
                c2 = 0;
            }
            path3 = path2;
            du4Var3 = du4Var2;
            i5 = i6;
            c = c2;
            th9VarArr = th9VarArr2;
            matrixArr2 = matrixArr5;
        }
        Path path7 = path3;
        path7.close();
        path4.close();
        if (path4.isEmpty()) {
            return;
        }
        path7.op(path4, Path.Op.UNION);
    }

    public kda d() {
        ArrayList arrayList = (ArrayList) this.b;
        if (arrayList.isEmpty()) {
            return kda.a;
        }
        int iO = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            xf6 xf6Var = (xf6) arrayList.get(i2);
            xf6Var.d = iO;
            iO += xf6Var.a.o.b.o();
        }
        return new h18(arrayList, (pk9) this.l);
    }

    public lda e() {
        ArrayList arrayList = (ArrayList) this.b;
        if (arrayList.isEmpty()) {
            return lda.a;
        }
        int iO = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            wf6 wf6Var = (wf6) arrayList.get(i2);
            wf6Var.d = iO;
            iO += wf6Var.a.o.b.o();
        }
        return new g18(arrayList, (ok9) this.l);
    }

    public void f() {
        int i2 = this.a;
        Object obj = this.e;
        Object obj2 = this.f;
        switch (i2) {
            case 0:
                Iterator it = ((HashSet) obj2).iterator();
                while (it.hasNext()) {
                    wf6 wf6Var = (wf6) it.next();
                    if (wf6Var.c.isEmpty()) {
                        uf6 uf6Var = (uf6) ((HashMap) obj).get(wf6Var);
                        if (uf6Var != null) {
                            uf6Var.a.c(uf6Var.b);
                        }
                        it.remove();
                    }
                }
                break;
            default:
                Iterator it2 = ((HashSet) obj2).iterator();
                while (it2.hasNext()) {
                    xf6 xf6Var = (xf6) it2.next();
                    if (xf6Var.c.isEmpty()) {
                        vf6 vf6Var = (vf6) ((HashMap) obj).get(xf6Var);
                        if (vf6Var != null) {
                            vf6Var.a.b(vf6Var.b);
                        }
                        it2.remove();
                    }
                }
                break;
        }
    }

    public void g(wf6 wf6Var) {
        if (wf6Var.e && wf6Var.c.isEmpty()) {
            uf6 uf6Var = (uf6) ((HashMap) this.e).remove(wf6Var);
            uf6Var.getClass();
            tf6 tf6Var = uf6Var.c;
            af0 af0Var = uf6Var.a;
            af0Var.o(uf6Var.b);
            af0Var.r(tf6Var);
            af0Var.q(tf6Var);
            ((HashSet) this.f).remove(wf6Var);
        }
    }

    public void h(xf6 xf6Var) {
        if (xf6Var.e && xf6Var.c.isEmpty()) {
            vf6 vf6Var = (vf6) ((HashMap) this.e).remove(xf6Var);
            vf6Var.getClass();
            ve9 ve9Var = vf6Var.c;
            bf0 bf0Var = vf6Var.a;
            bf0Var.n(vf6Var.b);
            bf0Var.q(ve9Var);
            bf0Var.p(ve9Var);
            ((HashSet) this.f).remove(xf6Var);
        }
    }

    public boolean i(Path path, int i2) {
        Path path2 = (Path) this.m;
        path2.reset();
        ((th9[]) this.f4625h)[i2].c(((Matrix[]) this.b)[i2], path2);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        path2.computeBounds(rectF, true);
        path.op(path2, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [of6, ze6] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void j(wf6 wf6Var) {
        i86 i86Var = wf6Var.a;
        ?? r1 = new ze6() { // from class: of6
            @Override // defpackage.ze6
            public final void a(af0 af0Var, lda ldaVar) {
                m5a m5aVar = ((a) this.a.f4626i).f3206h;
                m5aVar.d(2);
                m5aVar.e(22);
            }
        };
        tf6 tf6Var = new tf6(this, wf6Var);
        ((HashMap) this.e).put(wf6Var, new uf6(i86Var, r1, tf6Var));
        int i2 = jya.a;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = Looper.getMainLooper();
        }
        Handler handler = new Handler(looperMyLooper, null);
        i86Var.getClass();
        u13 u13Var = i86Var.c;
        u13Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = u13Var.c;
        if6 if6Var = new if6();
        if6Var.a = handler;
        if6Var.b = tf6Var;
        copyOnWriteArrayList.add(if6Var);
        Looper looperMyLooper2 = Looper.myLooper();
        if (looperMyLooper2 == null) {
            looperMyLooper2 = Looper.getMainLooper();
        }
        new Handler(looperMyLooper2, null);
        u13 u13Var2 = i86Var.d;
        u13Var2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = u13Var2.c;
        s13 s13Var = new s13();
        s13Var.a = tf6Var;
        copyOnWriteArrayList2.add(s13Var);
        i86Var.k(r1, (m62) this.m, (zx7) this.f4625h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [af6, pf6] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void k(xf6 xf6Var) {
        j86 j86Var = xf6Var.a;
        ?? r1 = new af6() { // from class: pf6
            @Override // defpackage.af6
            public final void a(bf0 bf0Var, kda kdaVar) {
                ((com.google.android.exoplayer2.a) this.a.f4626i).f968h.c(22);
            }
        };
        ve9 ve9Var = new ve9(this, xf6Var);
        ((HashMap) this.e).put(xf6Var, new vf6(j86Var, r1, ve9Var));
        int i2 = iya.a;
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = Looper.getMainLooper();
        }
        Handler handler = new Handler(looperMyLooper, null);
        j86Var.getClass();
        v13 v13Var = j86Var.c;
        v13Var.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList = v13Var.c;
        jf6 jf6Var = new jf6();
        jf6Var.a = handler;
        jf6Var.b = ve9Var;
        copyOnWriteArrayList.add(jf6Var);
        Looper looperMyLooper2 = Looper.myLooper();
        if (looperMyLooper2 == null) {
            looperMyLooper2 = Looper.getMainLooper();
        }
        new Handler(looperMyLooper2, null);
        v13 v13Var2 = j86Var.d;
        v13Var2.getClass();
        CopyOnWriteArrayList copyOnWriteArrayList2 = v13Var2.c;
        t13 t13Var = new t13();
        t13Var.a = ve9Var;
        copyOnWriteArrayList2.add(t13Var);
        j86Var.j(r1, (n62) this.m, (ay7) this.f4625h);
    }

    public void l(je6 je6Var) {
        IdentityHashMap identityHashMap = (IdentityHashMap) this.c;
        wf6 wf6Var = (wf6) identityHashMap.remove(je6Var);
        wf6Var.getClass();
        wf6Var.a.n(je6Var);
        wf6Var.c.remove(((c86) je6Var).a);
        if (!identityHashMap.isEmpty()) {
            f();
        }
        g(wf6Var);
    }

    public void m(ke6 ke6Var) {
        IdentityHashMap identityHashMap = (IdentityHashMap) this.c;
        xf6 xf6Var = (xf6) identityHashMap.remove(ke6Var);
        xf6Var.getClass();
        xf6Var.a.m(ke6Var);
        xf6Var.c.remove(((d86) ke6Var).a);
        if (!identityHashMap.isEmpty()) {
            f();
        }
        h(xf6Var);
    }

    public void n(int i2, int i3) {
        int i4 = this.a;
        Object obj = this.d;
        Object obj2 = this.b;
        switch (i4) {
            case 0:
                ArrayList arrayList = (ArrayList) obj2;
                for (int i5 = i3 - 1; i5 >= i2; i5--) {
                    wf6 wf6Var = (wf6) arrayList.remove(i5);
                    ((HashMap) obj).remove(wf6Var.b);
                    int i6 = -wf6Var.a.o.b.o();
                    for (int i7 = i5; i7 < arrayList.size(); i7++) {
                        ((wf6) arrayList.get(i7)).d += i6;
                    }
                    wf6Var.e = true;
                    if (this.g) {
                        g(wf6Var);
                    }
                }
                break;
            default:
                ArrayList arrayList2 = (ArrayList) obj2;
                for (int i8 = i3 - 1; i8 >= i2; i8--) {
                    xf6 xf6Var = (xf6) arrayList2.remove(i8);
                    ((HashMap) obj).remove(xf6Var.b);
                    int i9 = -xf6Var.a.o.b.o();
                    for (int i10 = i8; i10 < arrayList2.size(); i10++) {
                        ((xf6) arrayList2.get(i10)).d += i9;
                    }
                    xf6Var.e = true;
                    if (this.g) {
                        h(xf6Var);
                    }
                }
                break;
        }
    }

    public yf6(com.google.android.exoplayer2.a aVar, r52 r52Var, Handler handler, ay7 ay7Var) {
        this.a = 1;
        this.f4625h = ay7Var;
        this.f4626i = aVar;
        this.l = new pk9();
        this.c = new IdentityHashMap();
        this.d = new HashMap();
        this.b = new ArrayList();
        v13 v13Var = new v13(1);
        this.j = v13Var;
        v13 v13Var2 = new v13(0);
        this.k = v13Var2;
        this.e = new HashMap();
        this.f = new HashSet();
        r52Var.getClass();
        jf6 jf6Var = new jf6();
        jf6Var.a = handler;
        jf6Var.b = r52Var;
        v13Var.c.add(jf6Var);
        t13 t13Var = new t13();
        t13Var.a = r52Var;
        v13Var2.c.add(t13Var);
    }

    public yf6(a aVar, q52 q52Var, m5a m5aVar, zx7 zx7Var) {
        this.a = 0;
        this.f4625h = zx7Var;
        this.f4626i = aVar;
        this.l = new ok9();
        this.c = new IdentityHashMap();
        this.d = new HashMap();
        this.b = new ArrayList();
        this.j = q52Var;
        this.k = m5aVar;
        this.e = new HashMap();
        this.f = new HashSet();
    }
}
