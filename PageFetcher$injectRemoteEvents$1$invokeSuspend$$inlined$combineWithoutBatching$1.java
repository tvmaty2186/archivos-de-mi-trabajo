package androidx.paging;

import defpackage.aj7;
import defpackage.fb9;
import defpackage.gr3;
import defpackage.iw5;
import defpackage.j2b;
import defpackage.jw5;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.m55;
import defpackage.nr6;
import defpackage.sl9;
import defpackage.tl9;
import defpackage.w44;
import defpackage.ws1;
import defpackage.yh5;
import defpackage.yi7;
import defpackage.zi7;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T1", "T2", "R", "Lsl9;", "", "<anonymous>", "(Lsl9;)V", "androidx/paging/FlowExtKt$combineWithoutBatching$2"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1", f = "PageFetcher.kt", i = {}, l = {161}, m = "invokeSuspend", n = {}, s = {})
public final class PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1 extends SuspendLambda implements Function2<sl9, Continuation<? super Unit>, Object> {
    final /* synthetic */ gr3 $otherFlow;
    final /* synthetic */ nr6 $sourceStates$inlined;
    final /* synthetic */ gr3 $this_combineWithoutBatching;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: renamed from: androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"T1", "T2", "R", "Lws1;", "", "<anonymous>", "(Lws1;)V", "androidx/paging/FlowExtKt$combineWithoutBatching$2$1$1"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "androidx.paging.FlowExtKt$combineWithoutBatching$2$1$1", f = "FlowExt.kt", i = {}, l = {147}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ sl9 $$this$simpleChannelFlow;
        final /* synthetic */ gr3 $flow;
        final /* synthetic */ AtomicInteger $incompleteFlows;
        final /* synthetic */ int $index;
        final /* synthetic */ d $unbatchedFlowCombiner;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(gr3 gr3Var, AtomicInteger atomicInteger, sl9 sl9Var, d dVar, int i2, Continuation continuation) {
            super(2, continuation);
            this.$flow = gr3Var;
            this.$incompleteFlows = atomicInteger;
            this.$unbatchedFlowCombiner = dVar;
            this.$index = i2;
            this.$$this$simpleChannelFlow = sl9Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass2(this.$flow, this.$incompleteFlows, this.$$this$simpleChannelFlow, this.$unbatchedFlowCombiner, this.$index, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull ws1 ws1Var, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v6, types: [int] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            try {
                if (i2 == 0) {
                    kotlin.b.b(obj);
                    gr3 gr3Var = this.$flow;
                    c cVar = new c(this.$unbatchedFlowCombiner, this.$index);
                    this.label = 1;
                    if (gr3Var.collect(cVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kotlin.b.b(obj);
                }
                this = this.$incompleteFlows.decrementAndGet();
                if (this == 0) {
                    fb9 fb9Var = null;
                    fb9Var.v(null);
                }
                return Unit.a;
            } catch (Throwable th) {
                if (this.$incompleteFlows.decrementAndGet() == 0) {
                    fb9 fb9Var2 = null;
                    fb9Var2.v(null);
                }
                throw th;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1(gr3 gr3Var, gr3 gr3Var2, Continuation continuation, nr6 nr6Var) {
        super(2, continuation);
        this.$this_combineWithoutBatching = gr3Var;
        this.$otherFlow = gr3Var2;
        this.$sourceStates$inlined = nr6Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1 pageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1 = new PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1(this.$this_combineWithoutBatching, this.$otherFlow, continuation, this.$sourceStates$inlined);
        pageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1.L$0 = obj;
        return pageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull sl9 sl9Var, @Nullable Continuation<? super Unit> continuation) {
        return ((PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1) create(sl9Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            sl9 sl9Var = (sl9) this.L$0;
            AtomicInteger atomicInteger = new AtomicInteger(2);
            d dVar = new d(new AnonymousClass1(sl9Var, null, this.$sourceStates$inlined));
            final yh5 yh5VarA = kotlinx.coroutines.c.a();
            int i3 = 0;
            gr3[] gr3VarArr = {this.$this_combineWithoutBatching, this.$otherFlow};
            int i4 = 0;
            while (i4 < 2) {
                ki1.C(sl9Var, yh5VarA, null, new AnonymousClass2(gr3VarArr[i4], atomicInteger, sl9Var, dVar, i3, null), 2);
                i4++;
                i3++;
            }
            Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1.3
                {
                    super(0);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m164invoke() {
                    ((kotlinx.coroutines.d) yh5VarA).h(null);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m164invoke();
                    return Unit.a;
                }
            };
            this.label = 1;
            if (((tl9) sl9Var).a(function0, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u00042\u0006\u0010\u0005\u001a\u0002H\u00022\u0006\u0010\u0006\u001a\u0002H\u00032\u0006\u0010\u0007\u001a\u00020\bH\u008a@¨\u0006\t"}, d2 = {"<anonymous>", "", "T1", "T2", "R", "t1", "t2", "updateFrom", "Landroidx/paging/CombineSource;", "androidx/paging/FlowExtKt$combineWithoutBatching$2$unbatchedFlowCombiner$1"}, k = 3, mv = {1, 8, 0}, xi = 48)
    @DebugMetadata(c = "androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1$1", f = "PageFetcher.kt", i = {}, l = {141}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements w44 {
        final /* synthetic */ sl9 $$this$simpleChannelFlow;
        final /* synthetic */ nr6 $sourceStates$inlined;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(sl9 sl9Var, Continuation continuation, nr6 nr6Var) {
            super(4, continuation);
            this.$sourceStates$inlined = nr6Var;
            this.$$this$simpleChannelFlow = sl9Var;
        }

        @Nullable
        public final Object invoke(jw5 jw5Var, aj7 aj7Var, @NotNull CombineSource combineSource, @Nullable Continuation<? super Unit> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$simpleChannelFlow, continuation, this.$sourceStates$inlined);
            anonymousClass1.L$0 = jw5Var;
            anonymousClass1.L$1 = aj7Var;
            anonymousClass1.L$2 = combineSource;
            return anonymousClass1.invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 == 1) {
                    kotlin.b.b(obj);
                    return Unit.a;
                }
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            Object obj2 = this.L$0;
            Object obj3 = this.L$1;
            CombineSource combineSource = (CombineSource) this.L$2;
            sl9 sl9Var = this.$$this$simpleChannelFlow;
            aj7 aj7Var = (aj7) obj3;
            jw5 jw5Var = (jw5) obj2;
            if (combineSource == CombineSource.RECEIVER) {
                nr6 nr6Var = this.$sourceStates$inlined;
                iw5 iw5Var = nr6Var.a;
                iw5 iw5Var2 = nr6Var.b;
            } else if (aj7Var instanceof yi7) {
                nr6 nr6Var2 = this.$sourceStates$inlined;
                yi7 yi7Var = (yi7) aj7Var;
                jw5 jw5Var2 = yi7Var.e;
                nr6Var2.b = jw5Var2.b;
                nr6Var2.a = jw5Var2.a;
                LoadType loadType = yi7Var.a;
                List list = yi7Var.b;
                int i3 = yi7Var.c;
                int i4 = yi7Var.d;
                loadType.getClass();
                list.getClass();
                new yi7(loadType, list, i3, i4, jw5Var2, jw5Var);
            } else {
                if (!(aj7Var instanceof zi7)) {
                    l2c.g();
                    return null;
                }
                nr6 nr6Var3 = this.$sourceStates$inlined;
                jw5 jw5Var3 = ((zi7) aj7Var).a;
                nr6Var3.b = jw5Var3.b;
                nr6Var3.a = jw5Var3.a;
            }
            this.label = 1;
            ((tl9) sl9Var).getClass();
            throw null;
        }

        @Override // defpackage.w44
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return invoke((jw5) obj, (aj7) obj2, (CombineSource) obj3, (Continuation<? super Unit>) obj4);
        }
    }
}
