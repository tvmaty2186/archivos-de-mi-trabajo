package defpackage;

import io.bidmachine.util.log.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class wya implements a {
    @Override // io.bidmachine.util.log.a
    public final void a(Object obj, Function0 function0) {
        function0.getClass();
        if (obj == null) {
            az5.a(new vya(0, function0));
        } else {
            az5.b(obj, new vya(1, function0));
        }
    }

    @Override // io.bidmachine.util.log.a
    public final void b(Object obj, Function0 function0) {
        if (obj == null) {
            az5.e(new vya(2, function0));
        } else {
            az5.f(obj, new vya(3, function0));
        }
    }

    @Override // io.bidmachine.util.log.a
    public final void c(Object obj, Function0 function0) {
        if (obj == null) {
            az5.d.l(new vya(4, function0));
        } else {
            az5.d.j(obj, new vya(5, function0));
        }
    }
}
