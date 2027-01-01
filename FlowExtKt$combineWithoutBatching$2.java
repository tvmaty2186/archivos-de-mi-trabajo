package androidx.paging;

import defpackage.gr3;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.mj1;
import defpackage.sl9;
import defpackage.tl9;
import defpackage.w44;
import defpackage.yh5;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T1", "T2", "R", "Lsl9;", "", "<anonymous>", "(Lsl9;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "androidx.paging.FlowExtKt$combineWithoutBatching$2", f = "FlowExt.kt", i = {}, l = {161}, m = "invokeSuspend", n = {}, s = {})
public final class FlowExtKt$combineWithoutBatching$2 extends SuspendLambda implements Function2<sl9, Continuation<? super Unit>, Object> {
    final /* synthetic */ gr3 $otherFlow;
    final /* synthetic */ gr3 $this_combineWithoutBatching;
    final /* synthetic */ w44 $transform;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowExtKt$combineWithoutBatching$2(gr3 gr3Var, gr3 gr3Var2, w44 w44Var, Continuation<? super FlowExtKt$combineWithoutBatching$2> continuation) {
        super(2, continuation);
        this.$this_combineWithoutBatching = gr3Var;
        this.$otherFlow = gr3Var2;
        this.$transform = w44Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        FlowExtKt$combineWithoutBatching$2 flowExtKt$combineWithoutBatching$2 = new FlowExtKt$combineWithoutBatching$2(this.$this_combineWithoutBatching, this.$otherFlow, this.$transform, continuation);
        flowExtKt$combineWithoutBatching$2.L$0 = obj;
        return flowExtKt$combineWithoutBatching$2;
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    public final Object invoke(@NotNull sl9 sl9Var, @Nullable Continuation<? super Unit> continuation) {
        return ((FlowExtKt$combineWithoutBatching$2) create(sl9Var, continuation)).invokeSuspend(Unit.a);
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
            d dVar = new d(new FlowExtKt$combineWithoutBatching$2$unbatchedFlowCombiner$1(sl9Var, this.$transform, null));
            yh5 yh5VarA = kotlinx.coroutines.c.a();
            int i3 = 0;
            gr3[] gr3VarArr = {this.$this_combineWithoutBatching, this.$otherFlow};
            int i4 = 0;
            while (i4 < 2) {
                ki1.C(sl9Var, yh5VarA, null, new FlowExtKt$combineWithoutBatching$2$1$1(gr3VarArr[i4], atomicInteger, sl9Var, dVar, i3, null), 2);
                i4++;
                i3++;
            }
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(yh5VarA);
            this.label = 1;
            if (((tl9) sl9Var).a(anonymousClass2, this) == coroutine_suspended) {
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

    @Nullable
    public final Object invokeSuspend$$forInline(@NotNull Object obj) {
        sl9 sl9Var = (sl9) this.L$0;
        AtomicInteger atomicInteger = new AtomicInteger(2);
        d dVar = new d(new FlowExtKt$combineWithoutBatching$2$unbatchedFlowCombiner$1(sl9Var, this.$transform, null));
        yh5 yh5VarA = kotlinx.coroutines.c.a();
        int i2 = 0;
        gr3[] gr3VarArr = {this.$this_combineWithoutBatching, this.$otherFlow};
        int i3 = 0;
        while (i3 < 2) {
            ki1.C(sl9Var, yh5VarA, null, new FlowExtKt$combineWithoutBatching$2$1$1(gr3VarArr[i3], atomicInteger, sl9Var, dVar, i2, null), 2);
            Unit unit = Unit.a;
            i3++;
            i2++;
        }
        ((tl9) sl9Var).a(new AnonymousClass2(yh5VarA), this);
        return Unit.a;
    }

    /* JADX INFO: renamed from: androidx.paging.FlowExtKt$combineWithoutBatching$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003\"\u0004\b\u0002\u0010\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "T1", "T2", "R", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 176)
    public static final class AnonymousClass2 extends Lambda implements Function0<Unit> {
        final /* synthetic */ mj1 $parentJob;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(mj1 mj1Var) {
            super(0);
            this.$parentJob = mj1Var;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m163invoke() {
            ((kotlinx.coroutines.d) this.$parentJob).h(null);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m163invoke();
            return Unit.a;
        }
    }
}
