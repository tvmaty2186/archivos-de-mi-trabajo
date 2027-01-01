package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.b;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class n52 implements kv5, jv5, xo1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ n52(a2a a2aVar, long j, int i2) {
        this.a = 2;
        this.d = a2aVar;
        this.c = j;
        this.b = i2;
    }

    @Override // defpackage.xo1
    public void accept(Object obj) {
        a2a a2aVar = (a2a) this.d;
        gx1 gx1Var = (gx1) obj;
        bxb.n(a2aVar.f18h);
        byte[] bArrF = q57.f(gx1Var.c, gx1Var.a);
        gl7 gl7Var = a2aVar.c;
        gl7Var.getClass();
        gl7Var.D(bArrF, bArrF.length);
        a2aVar.a.a(gl7Var, bArrF.length, 0);
        long j = gx1Var.b;
        b bVar = a2aVar.f18h;
        long j2 = this.c;
        if (j == C.TIME_UNSET) {
            bxb.m(bVar.s == Long.MAX_VALUE);
        } else {
            long j3 = bVar.s;
            j2 = j3 == Long.MAX_VALUE ? j2 + j : j + j3;
        }
        a2aVar.a.c(j2, this.b | 1, bArrF.length, 0, null);
    }

    @Override // defpackage.kv5
    public void invoke(Object obj) {
        int i2 = this.a;
        long j = this.c;
        int i3 = this.b;
        Object obj2 = this.d;
        switch (i2) {
            case 0:
                bk bkVar = (bk) obj2;
                ge6 ge6Var = (ge6) ((dk) obj);
                HashMap map = ge6Var.g;
                HashMap map2 = ge6Var.f2853h;
                ye6 ye6Var = bkVar.d;
                if (ye6Var != null) {
                    String strB = ge6Var.b.b(bkVar.b, ye6Var);
                    Long l = (Long) map2.get(strB);
                    Long l2 = (Long) map.get(strB);
                    map2.put(strB, Long.valueOf((l == null ? 0L : l.longValue()) + j));
                    map.put(strB, Long.valueOf((l2 != null ? l2.longValue() : 0L) + ((long) i3)));
                }
                break;
            default:
                ak akVar = (ak) obj2;
                fe6 fe6Var = (fe6) ((ck) obj);
                HashMap map3 = fe6Var.f2764h;
                HashMap map4 = fe6Var.f2765i;
                xe6 xe6Var = akVar.d;
                if (xe6Var != null) {
                    String strC = fe6Var.c.c(akVar.b, xe6Var);
                    Long l3 = (Long) map4.get(strC);
                    Long l4 = (Long) map3.get(strC);
                    map4.put(strC, Long.valueOf((l3 == null ? 0L : l3.longValue()) + j));
                    map3.put(strC, Long.valueOf((l4 != null ? l4.longValue() : 0L) + ((long) i3)));
                }
                break;
        }
    }

    public /* synthetic */ n52(Object obj, int i2, long j, long j2, int i3) {
        this.a = i3;
        this.d = obj;
        this.b = i2;
        this.c = j;
    }
}
