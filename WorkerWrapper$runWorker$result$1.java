package androidx.work.impl;

import android.content.Context;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.evb;
import defpackage.ex3;
import defpackage.fv5;
import defpackage.gv5;
import defpackage.j2b;
import defpackage.m55;
import defpackage.vub;
import defpackage.vy5;
import defpackage.ws1;
import defpackage.zu5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lws1;", "Lfv5;", "kotlin.jvm.PlatformType", "<anonymous>", "(Lws1;)Lfv5;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "androidx.work.impl.WorkerWrapper$runWorker$result$1", f = "WorkerWrapper.kt", i = {}, l = {300, Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY_VALUE}, m = "invokeSuspend", n = {}, s = {})
final class WorkerWrapper$runWorker$result$1 extends SuspendLambda implements Function2<ws1, Continuation<? super fv5>, Object> {
    final /* synthetic */ ex3 $foregroundUpdater;
    final /* synthetic */ gv5 $worker;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WorkerWrapper$runWorker$result$1(d dVar, gv5 gv5Var, ex3 ex3Var, Continuation<? super WorkerWrapper$runWorker$result$1> continuation) {
        super(2, continuation);
        this.this$0 = dVar;
        this.$worker = gv5Var;
        this.$foregroundUpdater = ex3Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkerWrapper$runWorker$result$1(this.this$0, this.$worker, this.$foregroundUpdater, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super fv5> continuation) {
        return ((WorkerWrapper$runWorker$result$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        WorkerWrapper$runWorker$result$1 workerWrapper$runWorker$result$1;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            d dVar = this.this$0;
            Context context = dVar.b;
            evb evbVar = dVar.a;
            gv5 gv5Var = this.$worker;
            ex3 ex3Var = this.$foregroundUpdater;
            vub vubVar = dVar.e;
            this.label = 1;
            workerWrapper$runWorker$result$1 = this;
            if (androidx.work.impl.utils.c.a(context, evbVar, gv5Var, ex3Var, vubVar, workerWrapper$runWorker$result$1) != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                kotlin.b.b(obj);
                return obj;
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        workerWrapper$runWorker$result$1 = this;
        String str = e.a;
        d dVar2 = workerWrapper$runWorker$result$1.this$0;
        vy5 vy5VarC = vy5.c();
        evb evbVar2 = dVar2.a;
        vy5VarC.getClass();
        zu5 zu5VarStartWork = workerWrapper$runWorker$result$1.$worker.startWork();
        zu5VarStartWork.getClass();
        gv5 gv5Var2 = workerWrapper$runWorker$result$1.$worker;
        workerWrapper$runWorker$result$1.label = 2;
        Object objA = e.a(zu5VarStartWork, gv5Var2, workerWrapper$runWorker$result$1);
        return objA == coroutine_suspended ? coroutine_suspended : objA;
    }
}
