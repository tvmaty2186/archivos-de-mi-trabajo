package com.newleaf.app.android.victor.webReward;

import android.content.Context;
import com.newleaf.app.android.victor.database.HistoryBookEntity;
import com.newleaf.app.android.victor.database.HistoryRepository;
import defpackage.b46;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.m55;
import defpackage.os6;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qc4;
import defpackage.ws1;
import defpackage.yg4;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.webReward.WebJsFunctionHelper$process$51", f = "WebJsFunctionHelper.kt", i = {0}, l = {1344}, m = "invokeSuspend", n = {"history"}, nl = {1372}, s = {"L$0"}, v = 2)
final class WebJsFunctionHelper$process$51 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<String, Unit> $callToWeb;
    final /* synthetic */ Context $context;
    final /* synthetic */ Function1<String, String> $getParams;
    final /* synthetic */ WebProtocol $webProtocol;
    Object L$0;
    int label;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.webReward.WebJsFunctionHelper$process$51$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.webReward.WebJsFunctionHelper$process$51$1", f = "WebJsFunctionHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<String, Unit> $callToWeb;
        final /* synthetic */ Context $context;
        final /* synthetic */ Function1<String, String> $getParams;
        final /* synthetic */ HistoryBookEntity $history;
        final /* synthetic */ WebProtocol $webProtocol;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(HistoryBookEntity historyBookEntity, Context context, Function1<? super String, String> function1, Function1<? super String, Unit> function2, WebProtocol webProtocol, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$history = historyBookEntity;
            this.$context = context;
            this.$getParams = function1;
            this.$callToWeb = function2;
            this.$webProtocol = webProtocol;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$history, this.$context, this.$getParams, this.$callToWeb, this.$webProtocol, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            if (this.$history != null) {
                AtomicLong atomicLong = c.a;
                com.newleaf.app.android.victor.common.a.f(c.b(this.$context), this.$history.getBookId(), this.$history.getBookType(), null, null, lt8.a.a, false, 0, ji1.j(-1, -1, -1), null, null, null, null, false, 0, 0, null, null, null, null, null, false, false, 536870364);
                if (Intrinsics.b((String) this.$getParams.invoke("appEntry"), "story_detail")) {
                    os6.a.b("PlayingDetailActivity");
                }
                Function1<String, Unit> function1 = this.$callToWeb;
                String json = qc4.a.toJson(new NativeProtocol(this.$webProtocol.getId(), 0, null, this.$webProtocol.getName(), null, 6, null));
                json.getClass();
                function1.invoke(json);
            } else {
                Function1<String, Unit> function2 = this.$callToWeb;
                String json2 = qc4.a.toJson(new NativeProtocol(this.$webProtocol.getId(), 2, "local have not play history", this.$webProtocol.getName(), null));
                json2.getClass();
                function2.invoke(json2);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WebJsFunctionHelper$process$51(Context context, Function1<? super String, String> function1, Function1<? super String, Unit> function2, WebProtocol webProtocol, Continuation<? super WebJsFunctionHelper$process$51> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$getParams = function1;
        this.$callToWeb = function2;
        this.$webProtocol = webProtocol;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WebJsFunctionHelper$process$51(this.$context, this.$getParams, this.$callToWeb, this.$webProtocol, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((WebJsFunctionHelper$process$51) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            HistoryBookEntity latestCommonBookHistory = HistoryRepository.INSTANCE.getInstance().getLatestCommonBookHistory();
            pa2 pa2Var = ow2.a;
            yg4 yg4Var = b46.a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(latestCommonBookHistory, this.$context, this.$getParams, this.$callToWeb, this.$webProtocol, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(latestCommonBookHistory);
            this.label = 1;
            if (ki1.S(yg4Var, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        return Unit.a;
    }
}
