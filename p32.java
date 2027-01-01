package defpackage;

import androidx.compose.material.b;
import androidx.compose.material.ripple.f;
import androidx.compose.runtime.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class p32 implements lz8 {
    public static final p32 b = new p32(0);
    public static final p32 c = new p32(1);
    public final /* synthetic */ int a;

    public /* synthetic */ p32(int i2) {
        this.a = i2;
    }

    @Override // defpackage.lz8
    public final iz8 a(d dVar) {
        iz8 iz8Var;
        switch (this.a) {
            case 0:
                dVar.O(-1629816343);
                iz8 iz8Var2 = ((double) in7.x0(kd1.b)) > 0.5d ? f.b : f.c;
                dVar.p(false);
                return iz8Var2;
            default:
                dVar.O(-1419762518);
                long j = ((kd1) dVar.j(androidx.compose.material.d.a)).a;
                if (((de1) dVar.j(b.a)).d()) {
                    iz8Var = ((double) in7.x0(j)) > 0.5d ? f.b : f.c;
                } else {
                    iz8Var = f.d;
                }
                dVar.p(false);
                return iz8Var;
        }
    }

    @Override // defpackage.lz8
    public final long b(d dVar) {
        switch (this.a) {
            case 0:
                dVar.O(2042140174);
                long j = kd1.b;
                in7.x0(j);
                dVar.p(false);
                return j;
            default:
                dVar.O(550536719);
                long j2 = ((kd1) dVar.j(androidx.compose.material.d.a)).a;
                boolean zD = ((de1) dVar.j(b.a)).d();
                float fX0 = in7.x0(j2);
                if (!zD && fX0 < 0.5d) {
                    j2 = kd1.d;
                }
                dVar.p(false);
                return j2;
        }
    }
}
