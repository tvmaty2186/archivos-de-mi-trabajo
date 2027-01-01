package defpackage;

import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class id8 {
    public static final Lazy a = a.b(new vc8(4));

    public static void a(Function0 function0) {
        String name = Thread.currentThread().getName();
        name.getClass();
        if (!d.y(name, "reelshort-push-", false)) {
            ((ExecutorService) a.getValue()).execute(new oc(25, function0));
            return;
        }
        try {
            function0.invoke();
        } catch (Exception e) {
            yz0.n(e, "currentThread executeTask tryCatch: ", "PushThreadPool");
        }
    }
}
