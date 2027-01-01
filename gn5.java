package defpackage;

import com.crazymaple.apm.stability.a;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class gn5 implements Function0 {
    public final /* synthetic */ y62 a;
    public final /* synthetic */ s46 b;
    public final /* synthetic */ a c;
    public final /* synthetic */ long d;

    public /* synthetic */ gn5(y62 y62Var, s46 s46Var, a aVar, long j) {
        this.a = y62Var;
        this.b = s46Var;
        this.c = aVar;
        this.d = j;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0032  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean z;
        if (((AtomicLong) this.a.f).get() == 0) {
            s46 s46Var = this.b;
            if (s46Var.c.a(s46Var.d) && ((Number) this.c.g.invoke()).longValue() == this.d) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
