package defpackage;

import com.crazymaple.apm.runtime.internal.a;
import com.crazymaple.apm.runtime.internal.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class is implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ a b;

    public /* synthetic */ is(a aVar, int i2) {
        this.a = i2;
        this.b = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        a aVar = this.b;
        switch (i2) {
            case 0:
                return os.r.x(aVar.a);
            case 1:
                return ((os) aVar.e.getValue()).q.g.c;
            case 2:
                uq uqVar = aVar.b.d;
                c0 c0Var = new c0(11, uqVar, aVar);
                is isVar = new is(aVar, 1);
                String str = uqVar.a;
                String str2 = uqVar.b;
                Function0 function0 = uqVar.c;
                Function0 function1 = uqVar.d;
                boolean z = uqVar.f;
                tp tpVar = uqVar.g;
                u44 u44Var = uqVar.f4310h;
                Function0 function2 = uqVar.j;
                str.getClass();
                str2.getClass();
                return new uq(str, str2, function0, function1, c0Var, z, tpVar, u44Var, isVar, function2);
            case 3:
                return jp.f(aVar.a);
            case 4:
                Long l = ((fr) aVar.b.d.e.invoke()).n;
                return Long.valueOf(l != null ? l.longValue() : 0L);
            case 5:
                return new b(aVar.b.c, us.f4315i, new qr(2), new is(aVar, 7), new is(aVar, 8));
            case 6:
                kr.a().execute(new z4(aVar, 10));
                return Unit.a;
            case 7:
                return ((os) aVar.e.getValue()).q.g.c;
            default:
                return Long.valueOf(((Number) aVar.j.getValue()).longValue());
        }
    }
}
