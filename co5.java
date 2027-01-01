package defpackage;

import com.airbnb.lottie.model.content.LBlendMode;
import com.airbnb.lottie.model.layer.Layer$LayerType;
import com.airbnb.lottie.model.layer.Layer$MatteType;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class co5 {
    public final List a;
    public final v16 b;
    public final String c;
    public final long d;
    public final Layer$LayerType e;
    public final long f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f467h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final dn f468i;
    public final int j;
    public final int k;
    public final int l;
    public final float m;
    public final float n;
    public final float o;
    public final float p;
    public final wm q;
    public final j8c r;
    public final xm s;
    public final List t;
    public final Layer$MatteType u;
    public final boolean v;
    public final ab6 w;
    public final x72 x;
    public final LBlendMode y;

    public co5(List list, v16 v16Var, String str, long j, Layer$LayerType layer$LayerType, long j2, String str2, List list2, dn dnVar, int i2, int i3, int i4, float f, float f2, float f3, float f4, wm wmVar, j8c j8cVar, List list3, Layer$MatteType layer$MatteType, xm xmVar, boolean z, ab6 ab6Var, x72 x72Var, LBlendMode lBlendMode) {
        this.a = list;
        this.b = v16Var;
        this.c = str;
        this.d = j;
        this.e = layer$LayerType;
        this.f = j2;
        this.g = str2;
        this.f467h = list2;
        this.f468i = dnVar;
        this.j = i2;
        this.k = i3;
        this.l = i4;
        this.m = f;
        this.n = f2;
        this.o = f3;
        this.p = f4;
        this.q = wmVar;
        this.r = j8cVar;
        this.t = list3;
        this.u = layer$MatteType;
        this.s = xmVar;
        this.v = z;
        this.w = ab6Var;
        this.x = x72Var;
        this.y = lBlendMode;
    }

    public final String a(String str) {
        int i2;
        StringBuilder sbN = js1.n(str);
        sbN.append(this.c);
        sbN.append("\n");
        long j = this.f;
        v16 v16Var = this.b;
        co5 co5Var = (co5) v16Var.f4334i.b(j);
        if (co5Var != null) {
            sbN.append("\t\tParents: ");
            sbN.append(co5Var.c);
            for (co5 co5Var2 = (co5) v16Var.f4334i.b(co5Var.f); co5Var2 != null; co5Var2 = (co5) v16Var.f4334i.b(co5Var2.f)) {
                sbN.append("->");
                sbN.append(co5Var2.c);
            }
            sbN.append(str);
            sbN.append("\n");
        }
        List list = this.f467h;
        if (!list.isEmpty()) {
            sbN.append(str);
            sbN.append("\tMasks: ");
            sbN.append(list.size());
            sbN.append("\n");
        }
        int i3 = this.j;
        if (i3 != 0 && (i2 = this.k) != 0) {
            sbN.append(str);
            sbN.append("\tBackground: ");
            sbN.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(i3), Integer.valueOf(i2), Integer.valueOf(this.l)));
        }
        List list2 = this.a;
        if (!list2.isEmpty()) {
            sbN.append(str);
            sbN.append("\tShapes:\n");
            for (Object obj : list2) {
                sbN.append(str);
                sbN.append("\t\t");
                sbN.append(obj);
                sbN.append("\n");
            }
        }
        return sbN.toString();
    }

    public final String toString() {
        return a("");
    }
}
