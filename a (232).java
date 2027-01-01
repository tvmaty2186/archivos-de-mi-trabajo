package androidx.privacysandbox.ads.adservices.java.internal;

import androidx.concurrent.futures.b;
import defpackage.ew8;
import defpackage.js1;
import defpackage.nc2;
import defpackage.ry0;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static ry0 a(final nc2 nc2Var) {
        final b bVar = new b();
        bVar.c = new ew8();
        ry0 ry0Var = new ry0(bVar);
        bVar.b = ry0Var;
        bVar.a = js1.class;
        try {
            nc2Var.r(new Function1<Throwable, Unit>() { // from class: androidx.privacysandbox.ads.adservices.java.internal.CoroutineAdapterKt$asListenableFuture$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                public final void invoke(Throwable th) {
                    b bVar2 = bVar;
                    if (th == null) {
                        bVar2.a(nc2Var.k());
                        return;
                    }
                    if (!(th instanceof CancellationException)) {
                        bVar2.b(th);
                        return;
                    }
                    bVar2.d = true;
                    ry0 ry0Var2 = bVar2.b;
                    if (ry0Var2 == null || !ry0Var2.b.cancel(true)) {
                        return;
                    }
                    bVar2.a = null;
                    bVar2.b = null;
                    bVar2.c = null;
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return Unit.a;
                }
            });
            bVar.a = "Deferred.asListenableFuture";
            return ry0Var;
        } catch (Exception e) {
            ry0Var.b.k(e);
            return ry0Var;
        }
    }
}
