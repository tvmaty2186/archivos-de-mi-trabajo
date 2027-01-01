package io.bidmachine.util.file;

import defpackage.abc;
import defpackage.h4c;
import defpackage.j2b;
import defpackage.js1;
import defpackage.l8c;
import defpackage.m55;
import defpackage.px8;
import defpackage.ws1;
import defpackage.yw9;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {1, 7, 1})
@DebugMetadata(c = "io.bidmachine.util.file.StorageSpaceMonitor$start$1", f = "StorageSpaceMonitor.kt", i = {0}, l = {47}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
final class StorageSpaceMonitor$start$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StorageSpaceMonitor$start$1(a aVar, Continuation<? super StorageSpaceMonitor$start$1> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        StorageSpaceMonitor$start$1 storageSpaceMonitor$start$1 = new StorageSpaceMonitor$start$1(this.this$0, continuation);
        storageSpaceMonitor$start$1.L$0 = obj;
        return storageSpaceMonitor$start$1;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Unit> continuation) {
        return ((StorageSpaceMonitor$start$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ws1 ws1Var;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            ws1Var = (ws1) this.L$0;
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ws1Var = (ws1) this.L$0;
            b.b(obj);
        }
        while (abc.C(ws1Var)) {
            a aVar = this.this$0;
            try {
                px8 px8Var = Result.Companion;
                yw9 yw9VarX = aVar.b.x();
                if (yw9VarX != null && yw9VarX.c < aVar.e) {
                    for (h4c h4cVar : aVar.c) {
                        h4cVar.getClass();
                        h4cVar.a.i();
                    }
                }
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                js1.u(th);
            }
            long j = this.this$0.a;
            this.L$0 = ws1Var;
            this.label = 1;
            if (l8c.f(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.a;
    }
}
