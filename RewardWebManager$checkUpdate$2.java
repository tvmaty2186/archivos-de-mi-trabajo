package com.newleaf.app.android.victor.webReward;

import com.newleaf.app.android.victor.base.BaseResp;
import defpackage.j2b;
import defpackage.m55;
import defpackage.n3b;
import defpackage.qp;
import defpackage.ws1;
import defpackage.zy5;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.webReward.RewardWebManager$checkUpdate$2", f = "RewardWebManager.kt", i = {0, 0, 1, 1, 1}, l = {731, 422}, m = "invokeSuspend", n = {"$this$withLock_u24default$iv", "$i$f$withLock", "$this$withLock_u24default$iv", "$i$f$withLock", "$i$a$-withLock$default-RewardWebManager$checkUpdate$2$1"}, nl = {732, 423}, s = {"L$0", "I$0", "L$0", "I$0", "I$1"}, v = 2)
final class RewardWebManager$checkUpdate$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardWebManager$checkUpdate$2(b bVar, Continuation<? super RewardWebManager$checkUpdate$2> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RewardWebManager$checkUpdate$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((RewardWebManager$checkUpdate$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b7 A[Catch: all -> 0x001c, TryCatch #0 {all -> 0x001c, blocks: (B:7:0x0018, B:26:0x007b, B:28:0x0088, B:30:0x0098, B:31:0x00b1, B:33:0x00b7, B:35:0x00cd, B:37:0x00d3, B:38:0x00d7), top: B:45:0x0018 }] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        b bVar;
        Mutex mutex;
        int i2;
        Mutex mutex2;
        b bVar2;
        BaseResp baseResp;
        String strH;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        try {
            if (i3 == 0) {
                kotlin.b.b(obj);
                if (this.this$0.c.g()) {
                    zy5.a.h("RewardWebManager", "checkUpdate() is already running");
                    return Unit.a;
                }
                bVar = this.this$0;
                mutex = bVar.c;
                this.L$0 = mutex;
                this.L$1 = bVar;
                this.I$0 = 0;
                this.label = 1;
                if (mutex.a(this) != coroutine_suspended) {
                    i2 = 0;
                }
                return coroutine_suspended;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                bVar2 = (b) this.L$1;
                mutex2 = (Mutex) this.L$0;
                try {
                    kotlin.b.b(obj);
                    baseResp = (BaseResp) obj;
                    zy5 zy5Var = zy5.a;
                    Objects.toString(baseResp);
                    if (baseResp.isResponceOk() && !((QueryWebRewardData) baseResp.data).getLists().isEmpty()) {
                        b.a(bVar2, ((QueryWebRewardData) baseResp.data).getLists());
                        for (QueryWebRewardBean queryWebRewardBean : ((QueryWebRewardData) baseResp.data).getLists()) {
                            strH = b.h(queryWebRewardBean.getH5id(), queryWebRewardBean.getVersion(), EmptyCoroutineContext.INSTANCE);
                            if (strH != null || strH.length() == 0) {
                                b.c(bVar2, queryWebRewardBean);
                            }
                        }
                    }
                    Unit unit = Unit.a;
                    mutex2.b(null);
                    return Unit.a;
                } catch (Throwable th) {
                    th = th;
                    mutex2.b(null);
                    throw th;
                }
            }
            int i4 = this.I$0;
            b bVar3 = (b) this.L$1;
            Mutex mutex3 = (Mutex) this.L$0;
            kotlin.b.b(obj);
            bVar = bVar3;
            i2 = i4;
            mutex = mutex3;
            n3b n3bVarC = qp.c();
            this.L$0 = mutex;
            this.L$1 = bVar;
            this.I$0 = i2;
            this.I$1 = 0;
            this.label = 2;
            Object objN = n3bVarC.N(this);
            if (objN != coroutine_suspended) {
                bVar2 = bVar;
                obj = objN;
                mutex2 = mutex;
                baseResp = (BaseResp) obj;
                zy5 zy5Var2 = zy5.a;
                Objects.toString(baseResp);
                if (baseResp.isResponceOk()) {
                    b.a(bVar2, ((QueryWebRewardData) baseResp.data).getLists());
                    while (r8.hasNext()) {
                        strH = b.h(queryWebRewardBean.getH5id(), queryWebRewardBean.getVersion(), EmptyCoroutineContext.INSTANCE);
                        if (strH != null) {
                        }
                        b.c(bVar2, queryWebRewardBean);
                    }
                }
                Unit unit2 = Unit.a;
                mutex2.b(null);
                return Unit.a;
            }
            return coroutine_suspended;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.b(null);
            throw th;
        }
    }
}
