package io.bidmachine.util.viewabilitytracker.checker;

import android.view.View;
import defpackage.b46;
import defpackage.c33;
import defpackage.d33;
import defpackage.eb3;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.l8c;
import defpackage.m55;
import defpackage.mk6;
import defpackage.n21;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.rv;
import defpackage.uq1;
import defpackage.ws1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.c;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "io.bidmachine.util.viewabilitytracker.checker.ViewabilityCheckerImpl$scheduleCheck$1", f = "ViewabilityCheckerImpl.kt", i = {}, l = {101}, m = "invokeSuspend", n = {}, s = {})
final class ViewabilityCheckerImpl$scheduleCheck$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $delayMs;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewabilityCheckerImpl$scheduleCheck$1(long j, a aVar, Continuation<? super ViewabilityCheckerImpl$scheduleCheck$1> continuation) {
        super(2, continuation);
        this.$delayMs = j;
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ViewabilityCheckerImpl$scheduleCheck$1(this.$delayMs, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Unit> continuation) {
        return ((ViewabilityCheckerImpl$scheduleCheck$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        boolean z = true;
        if (i2 == 0) {
            b.b(obj);
            long j = this.$delayMs;
            if (j > 0) {
                c33 c33Var = d33.b;
                long jQ0 = rv.q0(j, DurationUnit.MILLISECONDS);
                this.label = 1;
                if (l8c.f(jQ0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
        }
        try {
            WeakReference weakReference = this.this$0.f3278h;
            View view = weakReference != null ? (View) weakReference.get() : null;
            a aVar = this.this$0;
            if (view == null) {
                c.d(aVar.g.a);
                return Unit.a;
            }
            aVar.getClass();
            ArrayList arrayList = aVar.a.c;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList.get(i3);
                i3++;
                try {
                    if (!((mk6) obj2).a(view)) {
                        z = false;
                        break;
                    }
                    Unit unit = Unit.a;
                } catch (Throwable unused) {
                }
            }
            a aVar2 = this.this$0;
            if (z) {
                n21 n21Var = aVar2.a.b;
                if (aVar2.f.incrementAndGet() >= n21Var.a) {
                    this.this$0.b();
                } else {
                    long j2 = n21Var.b;
                    if (j2 > 0) {
                        a aVar3 = this.this$0;
                        uq1 uq1Var = aVar3.g;
                        c.d(uq1Var.a);
                        pa2 pa2Var = ow2.a;
                        ki1.C(uq1Var, b46.a.e, null, new ViewabilityCheckerImpl$scheduleCheck$1(j2, aVar3, null), 2);
                    } else {
                        eb3 eb3Var = new eb3("Can't schedule check - intervalMs must be greater than 0");
                        io.bidmachine.util.log.a.d(this.this$0.c, eb3Var);
                        this.this$0.a(eb3Var);
                    }
                }
            } else {
                aVar2.c();
            }
            return Unit.a;
        } catch (Throwable unused2) {
            this.this$0.c();
        }
    }
}
