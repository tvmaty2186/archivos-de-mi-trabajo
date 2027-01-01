package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class dc4 extends cza {
    public float[] b;
    public cm f;
    public oc2 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Function0 f2610h;
    public float j;
    public float k;
    public float l;
    public float o;
    public float p;
    public final ArrayList c = new ArrayList();
    public List d = a1b.a;
    public boolean e = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f2611i = "";
    public float m = 1.0f;
    public float n = 1.0f;
    public boolean q = true;

    @Override // defpackage.cza
    public final void a(h03 h03Var) {
        h03Var.getClass();
        if (this.q) {
            float[] fArrJ = this.b;
            if (fArrJ == null) {
                fArrJ = c94.j();
                this.b = fArrJ;
            } else {
                c94.C(fArrJ);
            }
            c94.K(fArrJ, this.o + this.k, this.p + this.l);
            double d = (((double) this.j) * 3.141592653589793d) / 180.0d;
            float fCos = (float) Math.cos(d);
            float fSin = (float) Math.sin(d);
            float f = fArrJ[0];
            float f2 = fArrJ[4];
            float f3 = (fSin * f2) + (fCos * f);
            float f4 = -fSin;
            float f5 = (f2 * fCos) + (f * f4);
            float f6 = fArrJ[1];
            float f7 = fArrJ[5];
            float f8 = (fSin * f7) + (fCos * f6);
            float f9 = (f7 * fCos) + (f6 * f4);
            float f10 = fArrJ[2];
            float f11 = fArrJ[6];
            float f12 = (fSin * f11) + (fCos * f10);
            float f13 = (f11 * fCos) + (f10 * f4);
            float f14 = fArrJ[3];
            float f15 = fArrJ[7];
            float f16 = (fSin * f15) + (fCos * f14);
            float f17 = (fCos * f15) + (f4 * f14);
            fArrJ[0] = f3;
            fArrJ[1] = f8;
            fArrJ[2] = f12;
            fArrJ[3] = f16;
            fArrJ[4] = f5;
            fArrJ[5] = f9;
            fArrJ[6] = f13;
            fArrJ[7] = f17;
            float f18 = this.m;
            float f19 = this.n;
            fArrJ[0] = f3 * f18;
            fArrJ[1] = f8 * f18;
            fArrJ[2] = f12 * f18;
            fArrJ[3] = f16 * f18;
            fArrJ[4] = f5 * f19;
            fArrJ[5] = f9 * f19;
            fArrJ[6] = f13 * f19;
            fArrJ[7] = f17 * f19;
            fArrJ[8] = fArrJ[8] * 1.0f;
            fArrJ[9] = fArrJ[9] * 1.0f;
            fArrJ[10] = fArrJ[10] * 1.0f;
            fArrJ[11] = fArrJ[11] * 1.0f;
            c94.K(fArrJ, -this.k, -this.l);
            this.q = false;
        }
        if (this.e) {
            if (!this.d.isEmpty()) {
                oc2 oc2Var = this.g;
                if (oc2Var == null) {
                    oc2Var = new oc2(7);
                    this.g = oc2Var;
                } else {
                    ((ArrayList) oc2Var.d).clear();
                }
                cm cmVarA = this.f;
                if (cmVarA == null) {
                    cmVarA = lb0.a();
                    this.f = cmVarA;
                } else {
                    cmVarA.c();
                }
                List list = this.d;
                list.getClass();
                ((ArrayList) oc2Var.d).addAll(list);
                oc2Var.t(cmVarA);
            }
            this.e = false;
        }
        pz pzVarO = h03Var.o();
        long jA0 = pzVarO.a0();
        pzVarO.Y().o();
        pz pzVar = (pz) ((ab6) pzVarO.a).b;
        float[] fArr = this.b;
        if (fArr != null) {
            pzVar.Y().p(fArr);
        }
        cm cmVar = this.f;
        if (!this.d.isEmpty() && cmVar != null) {
            pzVar.Y().i(cmVar);
        }
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((cza) arrayList.get(i2)).a(h03Var);
        }
        pzVarO.Y().m();
        pzVarO.o0(jA0);
    }

    @Override // defpackage.cza
    public final Function0 b() {
        return this.f2610h;
    }

    @Override // defpackage.cza
    public final void d(Function0 function0) {
        this.f2610h = function0;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((cza) arrayList.get(i2)).d(function0);
        }
    }

    public final void e(int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            ArrayList arrayList = this.c;
            if (i2 < arrayList.size()) {
                ((cza) arrayList.get(i2)).d(null);
                arrayList.remove(i2);
            }
        }
        c();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VGroup: ");
        sb.append(this.f2611i);
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            cza czaVar = (cza) arrayList.get(i2);
            sb.append("\t");
            sb.append(czaVar.toString());
            sb.append("\n");
        }
        return sb.toString();
    }
}
