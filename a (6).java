package coil.size;

import android.view.ViewTreeObserver;
import android.widget.ImageView;
import defpackage.jm9;
import defpackage.m55;
import defpackage.udb;
import defpackage.vdb;
import defpackage.w34;
import defpackage.zz0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements vdb {
    public final ImageView a;

    public a(ImageView imageView) {
        this.a = imageView;
    }

    @Override // defpackage.rm9
    public final Object c(Continuation continuation) {
        jm9 jm9VarX = w34.x(this);
        if (jm9VarX != null) {
            return jm9VarX;
        }
        zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        final ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
        final udb udbVar = new udb(this, viewTreeObserver, zz0Var);
        viewTreeObserver.addOnPreDrawListener(udbVar);
        zz0Var.y(new Function1<Throwable, Unit>() { // from class: coil.size.ViewSizeResolver$size$3$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(@Nullable Throwable th) {
                vdb vdbVar = this;
                ViewTreeObserver viewTreeObserver2 = viewTreeObserver;
                udb udbVar2 = udbVar;
                if (viewTreeObserver2.isAlive()) {
                    viewTreeObserver2.removeOnPreDrawListener(udbVar2);
                } else {
                    ((a) vdbVar).a.getViewTreeObserver().removeOnPreDrawListener(udbVar2);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.a;
            }
        });
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            return this.a.equals(((a) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (this.a.hashCode() * 31);
    }
}
