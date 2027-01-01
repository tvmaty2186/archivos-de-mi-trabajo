package io.bidmachine.util.log;

import defpackage.eb3;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public interface a {
    static void d(a aVar, final eb3 eb3Var) {
        aVar.getClass();
        aVar.b(null, new Function0<String>() { // from class: io.bidmachine.util.log.LoggerInstance$e$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                return eb3Var.a;
            }
        });
    }

    void a(Object obj, Function0 function0);

    void b(Object obj, Function0 function0);

    void c(Object obj, Function0 function0);
}
