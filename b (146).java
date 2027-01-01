package androidx.compose.material.ripple;

import defpackage.ab6;
import defpackage.e94;
import defpackage.ep5;
import defpackage.f01;
import defpackage.f68;
import defpackage.in7;
import defpackage.iv9;
import defpackage.iz8;
import defpackage.jz8;
import defpackage.kd1;
import defpackage.ki1;
import defpackage.kp9;
import defpackage.lu0;
import defpackage.mm9;
import defpackage.pz;
import defpackage.sr8;
import defpackage.vc7;
import defpackage.ws1;
import defpackage.zr6;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends jz8 implements sr8 {
    public final boolean b;
    public final float c;
    public final zr6 d;
    public final zr6 e;
    public final kp9 f;

    public b(boolean z, zr6 zr6Var, zr6 zr6Var2) {
        super(zr6Var2, z);
        this.b = z;
        this.c = Float.NaN;
        this.d = zr6Var;
        this.e = zr6Var2;
        this.f = new kp9();
    }

    @Override // defpackage.hx4
    public final void b(ep5 ep5Var) {
        b bVar = this;
        ep5 ep5Var2 = ep5Var;
        f01 f01Var = ep5Var2.a;
        long j = ((kd1) bVar.d.getValue()).a;
        ep5Var2.a();
        bVar.f(ep5Var2, bVar.c, j);
        Iterator it = bVar.f.b.iterator();
        while (((iv9) it).hasNext()) {
            e eVar = (e) ((Map.Entry) ((iv9) it).next()).getValue();
            float f = ((iz8) bVar.e.getValue()).d;
            if (f != 0.0f) {
                long jA = kd1.a(j, f);
                androidx.compose.animation.core.a aVar = eVar.f116i;
                boolean z = eVar.c;
                float f2 = eVar.b;
                if (eVar.d == null) {
                    long jC = f01Var.c();
                    eVar.d = Float.valueOf(Math.max(mm9.d(jC), mm9.b(jC)) * 0.3f);
                }
                if (eVar.e == null) {
                    eVar.e = Float.isNaN(f2) ? Float.valueOf(e94.w(ep5Var2, z, f01Var.c())) : Float.valueOf(ep5Var2.G(f2));
                }
                if (eVar.a == null) {
                    eVar.a = new vc7(f01Var.s());
                }
                if (eVar.f == null) {
                    eVar.f = new vc7(lu0.c(mm9.d(f01Var.c()) / 2.0f, mm9.b(f01Var.c()) / 2.0f));
                }
                float fFloatValue = (!((Boolean) eVar.l.getValue()).booleanValue() || ((Boolean) eVar.k.getValue()).booleanValue()) ? ((Number) eVar.g.d()).floatValue() : 1.0f;
                Float f3 = eVar.d;
                f3.getClass();
                float fFloatValue2 = f3.floatValue();
                Float f4 = eVar.e;
                f4.getClass();
                float fFloatValue3 = f4.floatValue();
                float fFloatValue4 = ((Number) eVar.f115h.d()).floatValue();
                float f5 = (fFloatValue4 * fFloatValue3) + ((1.0f - fFloatValue4) * fFloatValue2);
                vc7 vc7Var = eVar.a;
                vc7Var.getClass();
                float fB = vc7.b(vc7Var.a);
                vc7 vc7Var2 = eVar.f;
                vc7Var2.getClass();
                float fB2 = vc7.b(vc7Var2.a);
                float fFloatValue5 = ((Number) aVar.d()).floatValue();
                float f6 = (fFloatValue5 * fB2) + ((1.0f - fFloatValue5) * fB);
                vc7 vc7Var3 = eVar.a;
                vc7Var3.getClass();
                float fC = vc7.c(vc7Var3.a);
                vc7 vc7Var4 = eVar.f;
                vc7Var4.getClass();
                float fC2 = vc7.c(vc7Var4.a);
                float fFloatValue6 = ((Number) aVar.d()).floatValue();
                long jC2 = lu0.c(f6, (fFloatValue6 * fC2) + ((1.0f - fFloatValue6) * fC));
                long jA2 = kd1.a(jA, kd1.c(jA) * fFloatValue);
                if (z) {
                    float fD = mm9.d(f01Var.c());
                    float fB3 = mm9.b(f01Var.c());
                    pz pzVar = f01Var.b;
                    long jA0 = pzVar.a0();
                    pzVar.Y().o();
                    ((pz) ((ab6) pzVar.a).b).Y().b(0.0f, 0.0f, fD, fB3, 1);
                    in7.f0(ep5Var, jA2, f5, jC2, 120);
                    pzVar.Y().m();
                    pzVar.o0(jA0);
                } else {
                    in7.f0(ep5Var, jA2, f5, jC2, 120);
                }
            }
            bVar = this;
            ep5Var2 = ep5Var;
        }
    }

    @Override // defpackage.sr8
    public final void c() {
        this.f.clear();
    }

    @Override // defpackage.sr8
    public final void d() {
        this.f.clear();
    }

    @Override // defpackage.jz8
    public final void e(f68 f68Var, ws1 ws1Var) {
        f68Var.getClass();
        ws1Var.getClass();
        kp9 kp9Var = this.f;
        Iterator it = kp9Var.b.iterator();
        while (it.hasNext()) {
            e eVar = (e) ((Map.Entry) it.next()).getValue();
            eVar.l.setValue(Boolean.TRUE);
            eVar.j.e0(Unit.a);
        }
        boolean z = this.b;
        e eVar2 = new e(z ? new vc7(f68Var.a) : null, this.c, z);
        kp9Var.put(f68Var, eVar2);
        ki1.C(ws1Var, null, null, new CommonRippleIndicationInstance$addRipple$2(eVar2, this, f68Var, null), 3);
    }

    @Override // defpackage.jz8
    public final void g(f68 f68Var) {
        e eVar = (e) this.f.get(f68Var);
        if (eVar != null) {
            eVar.l.setValue(Boolean.TRUE);
            eVar.j.e0(Unit.a);
        }
    }

    @Override // defpackage.sr8
    public final void a() {
    }
}
