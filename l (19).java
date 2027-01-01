package androidx.datastore.core;

import defpackage.aa4;
import defpackage.r32;
import defpackage.t41;
import defpackage.ws1;
import defpackage.xh5;
import defpackage.xj6;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class l {
    public final ws1 a;
    public final Function2 b;
    public final kotlinx.coroutines.channels.a c;
    public final aa4 d;

    public l(ws1 ws1Var, final Function1 function1, final Function2 function2, Function2 function3) {
        function2.getClass();
        this.a = ws1Var;
        this.b = function3;
        this.c = r32.a(Integer.MAX_VALUE, 6, null);
        this.d = new aa4(4);
        xh5 xh5Var = (xh5) ws1Var.getB().get(xj6.f4567h);
        if (xh5Var != null) {
            xh5Var.r(new Function1<Throwable, Unit>() { // from class: androidx.datastore.core.SimpleActor$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                public final void invoke(@Nullable Throwable th) {
                    Unit unit;
                    function1.invoke(th);
                    this.c.i(false, th);
                    do {
                        Object objA = t41.a(this.c.l());
                        if (objA != null) {
                            function2.invoke(objA, th);
                            unit = Unit.a;
                        } else {
                            unit = null;
                        }
                    } while (unit != null);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return Unit.a;
                }
            });
        }
    }
}
