package com.newleaf.app.android.victor.webReward.fragment;

import android.app.Activity;
import com.newleaf.app.android.victor.bean.JumpValue;
import com.newleaf.app.android.victor.config.WebPageParams;
import com.newleaf.app.android.victor.database.HistoryBookEntity;
import com.newleaf.app.android.victor.database.HistoryRepository;
import com.newleaf.app.android.victor.webReward.c;
import defpackage.b46;
import defpackage.eob;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.ki1;
import defpackage.lt8;
import defpackage.m55;
import defpackage.os6;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.ps6;
import defpackage.ws1;
import defpackage.yg4;
import defpackage.yk5;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.webReward.fragment.WebFragment2$processWebMessage$3$4$1", f = "WebFragment2.kt", i = {0}, l = {1197}, m = "invokeSuspend", n = {"historyBookEntity"}, nl = {1213}, s = {"L$0"}, v = 2)
final class WebFragment2$processWebMessage$3$4$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $jumpTo;
    final /* synthetic */ JumpValue $jumpValue;
    Object L$0;
    int label;
    final /* synthetic */ WebFragment2 this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.webReward.fragment.WebFragment2$processWebMessage$3$4$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.webReward.fragment.WebFragment2$processWebMessage$3$4$1$1", f = "WebFragment2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ HistoryBookEntity $historyBookEntity;
        final /* synthetic */ int $jumpTo;
        final /* synthetic */ JumpValue $jumpValue;
        int label;
        final /* synthetic */ WebFragment2 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(HistoryBookEntity historyBookEntity, WebFragment2 webFragment2, int i2, JumpValue jumpValue, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$historyBookEntity = historyBookEntity;
            this.this$0 = webFragment2;
            this.$jumpTo = i2;
            this.$jumpValue = jumpValue;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$historyBookEntity, this.this$0, this.$jumpTo, this.$jumpValue, continuation);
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
            b.b(obj);
            HistoryBookEntity historyBookEntity = this.$historyBookEntity;
            if (historyBookEntity == null || historyBookEntity.getBookType() == 2) {
                WebFragment2 webFragment2 = this.this$0;
                Regex regex = WebFragment2.M;
                ((eob) webFragment2.l()).g.setValue(new yk5(this.$jumpTo, null, false, null, null, null, null, this.$jumpValue, 1022));
            } else {
                ps6 ps6Var = os6.a;
                Activity activityD = ps6Var.d();
                activityD.getClass();
                com.newleaf.app.android.victor.common.a.f(activityD, this.$historyBookEntity.getBookId(), this.$historyBookEntity.getBookType(), null, null, lt8.a.a, false, 0, ji1.j(-1, -1, -1), null, null, null, null, false, 0, 0, null, null, null, null, null, false, false, 536870108);
                AtomicLong atomicLong = c.a;
                WebPageParams webPageParams = this.this$0.l;
                if (Intrinsics.b(webPageParams != null ? webPageParams.getAppEntry() : null, "story_detail")) {
                    ps6Var.b("PlayingDetailActivity");
                }
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebFragment2$processWebMessage$3$4$1(WebFragment2 webFragment2, int i2, JumpValue jumpValue, Continuation<? super WebFragment2$processWebMessage$3$4$1> continuation) {
        super(2, continuation);
        this.this$0 = webFragment2;
        this.$jumpTo = i2;
        this.$jumpValue = jumpValue;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WebFragment2$processWebMessage$3$4$1(this.this$0, this.$jumpTo, this.$jumpValue, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((WebFragment2$processWebMessage$3$4$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            HistoryBookEntity latestCommonBookHistory = HistoryRepository.INSTANCE.getInstance().getLatestCommonBookHistory();
            pa2 pa2Var = ow2.a;
            yg4 yg4Var = b46.a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(latestCommonBookHistory, this.this$0, this.$jumpTo, this.$jumpValue, null);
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
            b.b(obj);
        }
        return Unit.a;
    }
}
