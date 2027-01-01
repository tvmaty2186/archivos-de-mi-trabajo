package defpackage;

import io.bidmachine.util.log.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ps8 implements a {
    public static void e(Object obj, Function0 function0) {
        if (mq5.o) {
            if (obj != null) {
                mq5.b(obj, (String) function0.invoke(), false, new Object[0]);
            } else {
                mq5.b(null, (String) function0.invoke(), false, new Object[0]);
            }
        }
    }

    @Override // io.bidmachine.util.log.a
    public final void a(Object obj, Function0 function0) {
        function0.getClass();
        e(obj, function0);
    }

    @Override // io.bidmachine.util.log.a
    public final void b(Object obj, Function0 function0) {
        if (mq5.o) {
            if (obj != null) {
                mq5.b(obj, (String) function0.invoke(), true, new Object[0]);
            } else {
                mq5.b(null, (String) function0.invoke(), true, new Object[0]);
            }
        }
    }

    @Override // io.bidmachine.util.log.a
    public final void c(Object obj, Function0 function0) {
        e(obj, function0);
    }
}
