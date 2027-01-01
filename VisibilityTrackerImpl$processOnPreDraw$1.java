package io.bidmachine.util.visibilitytracking;

import android.view.View;
import defpackage.j2b;
import defpackage.l8c;
import defpackage.m55;
import defpackage.mk6;
import defpackage.vfb;
import defpackage.ws1;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "io.bidmachine.util.visibilitytracking.VisibilityTrackerImpl$processOnPreDraw$1", f = "VisibilityTrackerImpl.kt", i = {0}, l = {141}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
final class VisibilityTrackerImpl$processOnPreDraw$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisibilityTrackerImpl$processOnPreDraw$1(c cVar, Continuation<? super VisibilityTrackerImpl$processOnPreDraw$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        VisibilityTrackerImpl$processOnPreDraw$1 visibilityTrackerImpl$processOnPreDraw$1 = new VisibilityTrackerImpl$processOnPreDraw$1(this.this$0, continuation);
        visibilityTrackerImpl$processOnPreDraw$1.L$0 = obj;
        return visibilityTrackerImpl$processOnPreDraw$1;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Unit> continuation) {
        return ((VisibilityTrackerImpl$processOnPreDraw$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3, types: [io.bidmachine.util.visibilitytracking.VisibilityTrackerImpl$processOnPreDraw$1] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5, types: [java.lang.Object, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0040 -> B:16:0x0043). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ws1 ws1Var;
        boolean z;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                kotlin.b.b(obj);
                ws1Var = (ws1) this.L$0;
                if (this.this$0.e.get() || !this.this$0.f.get()) {
                    return Unit.a;
                }
                this.L$0 = ws1Var;
                this.label = 1;
                if (l8c.e(100L, this) == coroutine_suspended) {
                    this = this;
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ws1Var = (ws1) this.L$0;
                kotlin.b.b(obj);
                this = this;
            }
        } catch (Throwable unused) {
        }
        this = this;
        c cVar = this.this$0;
        WeakReference weakReference = cVar.j;
        View view = weakReference != null ? (View) weakReference.get() : null;
        vfb vfbVar = (vfb) cVar.a.a;
        if (view == null) {
            cVar.b();
            this = Unit.a;
            return this;
        }
        ArrayList arrayList = cVar.f3279h;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                z = true;
                break;
            }
            try {
                Object obj2 = arrayList.get(i3);
                i3++;
                if (!((mk6) obj2).a(view)) {
                    z = false;
                    break;
                }
                Unit unit = Unit.a;
            } catch (Throwable unused2) {
            }
        }
        AtomicBoolean atomicBoolean = cVar.g;
        if (z) {
            if (atomicBoolean.compareAndSet(false, true)) {
                if (vfbVar.b == null && vfbVar.d.compareAndSet(false, true)) {
                    vfbVar.a.z();
                }
                vfbVar.b(true);
            }
        } else if (atomicBoolean.compareAndSet(true, false)) {
            vfbVar.b(false);
        }
        Unit unit2 = Unit.a;
        if (this.this$0.e.get()) {
        }
        return Unit.a;
    }
}
