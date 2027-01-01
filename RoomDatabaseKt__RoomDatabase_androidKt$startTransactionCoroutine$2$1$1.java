package androidx.room;

import defpackage.dia;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.px8;
import defpackage.wba;
import defpackage.ws1;
import defpackage.xz0;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1", f = "RoomDatabase.android.kt", i = {}, l = {2087}, m = "invokeSuspend", n = {}, s = {})
final class RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ xz0 $continuation;
    final /* synthetic */ RoomDatabase $this_startTransactionCoroutine;
    final /* synthetic */ Function2<ws1, Continuation<Object>, Object> $transactionBlock;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1(RoomDatabase roomDatabase, xz0 xz0Var, Function2<? super ws1, ? super Continuation<Object>, ? extends Object> function2, Continuation<? super RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1> continuation) {
        super(2, continuation);
        this.$this_startTransactionCoroutine = roomDatabase;
        this.$continuation = xz0Var;
        this.$transactionBlock = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1 roomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1 = new RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1(this.$this_startTransactionCoroutine, this.$continuation, this.$transactionBlock, continuation);
        roomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1.L$0 = obj;
        return roomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Continuation continuation;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            CoroutineContext.Element element = ((ws1) this.L$0).getB().get(kotlin.coroutines.d.o9);
            element.getClass();
            kotlin.coroutines.d dVar = (kotlin.coroutines.d) element;
            RoomDatabase roomDatabase = this.$this_startTransactionCoroutine;
            CoroutineContext coroutineContextPlus = dVar.plus(new dia(dVar));
            CoroutineContext coroutineContextPlus2 = coroutineContextPlus.plus(new wba(coroutineContextPlus, roomDatabase.getSuspendingTransactionContext()));
            xz0 xz0Var = this.$continuation;
            px8 px8Var = Result.Companion;
            Function2<ws1, Continuation<Object>, Object> function2 = this.$transactionBlock;
            this.L$0 = xz0Var;
            this.label = 1;
            obj = ki1.S(coroutineContextPlus2, function2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            continuation = xz0Var;
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            continuation = (Continuation) this.L$0;
            kotlin.b.b(obj);
        }
        continuation.resumeWith(Result.m806constructorimpl(obj));
        return Unit.a;
    }
}
