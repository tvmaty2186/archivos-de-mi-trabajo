package defpackage;

import android.graphics.Rect;
import android.util.Log;
import androidx.constraintlayout.widget.c;
import androidx.constraintlayout.widget.d;
import com.tapjoy.TJAdUnitConstants;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class en6 implements Comparable {
    public int c;
    public float a = 1.0f;
    public int b = 0;
    public float d = 0.0f;
    public float e = 0.0f;
    public float f = 0.0f;
    public float g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f2699h = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f2700i = 1.0f;
    public float j = Float.NaN;
    public float k = Float.NaN;
    public float l = 0.0f;
    public float m = 0.0f;
    public float n = 0.0f;
    public float o = Float.NaN;
    public float p = Float.NaN;
    public final LinkedHashMap q = new LinkedHashMap();

    public static boolean b(float f, float f2) {
        if (Float.isNaN(f) || Float.isNaN(f2)) {
            return Float.isNaN(f) != Float.isNaN(f2);
        }
        return Math.abs(f - f2) > 1.0E-6f;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void a(int i2, HashMap map) {
        for (String str : map.keySet()) {
            beb bebVar = (beb) map.get(str);
            str.getClass();
            byte b = -1;
            switch (str.hashCode()) {
                case -1249320806:
                    if (str.equals("rotationX")) {
                        b = 0;
                    }
                    break;
                case -1249320805:
                    if (str.equals("rotationY")) {
                        b = 1;
                    }
                    break;
                case -1225497657:
                    if (str.equals("translationX")) {
                        b = 2;
                    }
                    break;
                case -1225497656:
                    if (str.equals("translationY")) {
                        b = 3;
                    }
                    break;
                case -1225497655:
                    if (str.equals("translationZ")) {
                        b = 4;
                    }
                    break;
                case -1001078227:
                    if (str.equals("progress")) {
                        b = 5;
                    }
                    break;
                case -908189618:
                    if (str.equals("scaleX")) {
                        b = 6;
                    }
                    break;
                case -908189617:
                    if (str.equals("scaleY")) {
                        b = 7;
                    }
                    break;
                case -760884510:
                    if (str.equals("transformPivotX")) {
                        b = 8;
                    }
                    break;
                case -760884509:
                    if (str.equals("transformPivotY")) {
                        b = 9;
                    }
                    break;
                case -40300674:
                    if (str.equals(TJAdUnitConstants.String.ROTATION)) {
                        b = 10;
                    }
                    break;
                case -4379043:
                    if (str.equals("elevation")) {
                        b = 11;
                    }
                    break;
                case 37232917:
                    if (str.equals("transitionPathRotate")) {
                        b = 12;
                    }
                    break;
                case 92909918:
                    if (str.equals("alpha")) {
                        b = 13;
                    }
                    break;
            }
            switch (b) {
                case 0:
                    bebVar.b(Float.isNaN(this.f) ? 0.0f : this.f, i2);
                    break;
                case 1:
                    bebVar.b(Float.isNaN(this.g) ? 0.0f : this.g, i2);
                    break;
                case 2:
                    bebVar.b(Float.isNaN(this.l) ? 0.0f : this.l, i2);
                    break;
                case 3:
                    bebVar.b(Float.isNaN(this.m) ? 0.0f : this.m, i2);
                    break;
                case 4:
                    bebVar.b(Float.isNaN(this.n) ? 0.0f : this.n, i2);
                    break;
                case 5:
                    bebVar.b(Float.isNaN(this.p) ? 0.0f : this.p, i2);
                    break;
                case 6:
                    bebVar.b(Float.isNaN(this.f2699h) ? 1.0f : this.f2699h, i2);
                    break;
                case 7:
                    bebVar.b(Float.isNaN(this.f2700i) ? 1.0f : this.f2700i, i2);
                    break;
                case 8:
                    bebVar.b(Float.isNaN(this.j) ? 0.0f : this.j, i2);
                    break;
                case 9:
                    bebVar.b(Float.isNaN(this.k) ? 0.0f : this.k, i2);
                    break;
                case 10:
                    bebVar.b(Float.isNaN(this.e) ? 0.0f : this.e, i2);
                    break;
                case 11:
                    bebVar.b(Float.isNaN(this.d) ? 0.0f : this.d, i2);
                    break;
                case 12:
                    bebVar.b(Float.isNaN(this.o) ? 0.0f : this.o, i2);
                    break;
                case 13:
                    bebVar.b(Float.isNaN(this.a) ? 1.0f : this.a, i2);
                    break;
                default:
                    if (str.startsWith("CUSTOM")) {
                        String str2 = str.split(",")[1];
                        LinkedHashMap linkedHashMap = this.q;
                        if (linkedHashMap.containsKey(str2)) {
                            vn1 vn1Var = (vn1) linkedHashMap.get(str2);
                            if (bebVar instanceof ydb) {
                                ((ydb) bebVar).f.append(i2, vn1Var);
                            } else {
                                Log.e("MotionPaths", str + " ViewSpline not a CustomSet frame = " + i2 + ", value" + vn1Var.a() + bebVar);
                            }
                        }
                    } else {
                        Log.e("MotionPaths", "UNKNOWN spline ".concat(str));
                    }
                    break;
            }
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ((en6) obj).getClass();
        return Float.compare(0.0f, 0.0f);
    }

    public final void d(Rect rect, d dVar, int i2, int i3) {
        rect.width();
        rect.height();
        c cVarK = dVar.k(i3);
        fo1 fo1Var = cVarK.c;
        eo1 eo1Var = cVarK.d;
        int i4 = fo1Var.c;
        this.b = i4;
        int i5 = fo1Var.b;
        this.c = i5;
        this.a = (i5 == 0 || i4 != 0) ? fo1Var.d : 0.0f;
        go1 go1Var = cVarK.f;
        boolean z = go1Var.m;
        this.d = go1Var.n;
        this.e = go1Var.b;
        this.f = go1Var.c;
        this.g = go1Var.d;
        this.f2699h = go1Var.e;
        this.f2700i = go1Var.f;
        this.j = go1Var.g;
        this.k = go1Var.f2873h;
        this.l = go1Var.j;
        this.m = go1Var.k;
        this.n = go1Var.l;
        a53.f(eo1Var.d);
        this.o = eo1Var.f2701h;
        this.p = cVarK.c.e;
        for (String str : cVarK.g.keySet()) {
            vn1 vn1Var = (vn1) cVarK.g.get(str);
            vn1Var.getClass();
            int i6 = un1.a[vn1Var.c.ordinal()];
            if (i6 != 1 && i6 != 2 && i6 != 3) {
                this.q.put(str, vn1Var);
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        return;
                    }
                }
            }
            float f = this.e + 90.0f;
            this.e = f;
            if (f > 180.0f) {
                this.e = f - 360.0f;
                return;
            }
            return;
        }
        this.e -= 90.0f;
    }
}
