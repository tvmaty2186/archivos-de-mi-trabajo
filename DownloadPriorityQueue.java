package com.unity3d.ads.core.domain.work;

import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.abc;
import defpackage.as6;
import defpackage.j2b;
import defpackage.m55;
import defpackage.px8;
import defpackage.ti1;
import defpackage.y02;
import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.e;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.a;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0019B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J6\u0010\f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u001c\u0010\u000b\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u00010\bH\u0086B¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lcom/unity3d/ads/core/domain/work/DownloadPriorityQueue;", "", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "<init>", "(Lcom/unity3d/ads/core/data/repository/SessionRepository;)V", "", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "downloadAction", "invoke", "(ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "Las6;", "Lcom/unity3d/ads/core/domain/work/DownloadPriorityQueue$PriorityItem;", "nextTurn", "Las6;", "Ljava/util/PriorityQueue;", "queue", "Ljava/util/PriorityQueue;", "PriorityItem", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DownloadPriorityQueue {

    @NotNull
    private final Mutex mutex;

    @NotNull
    private final as6 nextTurn;

    @NotNull
    private final PriorityQueue<PriorityItem> queue;

    @NotNull
    private final SessionRepository sessionRepository;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/unity3d/ads/core/domain/work/DownloadPriorityQueue$PriorityItem;", "", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "", "<init>", "(I)V", "getPriority", "()I", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PriorityItem {
        private final int priority;

        public PriorityItem(int i2) {
            this.priority = i2;
        }

        public final int getPriority() {
            return this.priority;
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.work.DownloadPriorityQueue$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.work.DownloadPriorityQueue", f = "DownloadPriorityQueue.kt", i = {0, 0, 0, 1, 1, 2, 3, 3}, l = {55, 32, 35, 72}, m = "invoke", n = {"downloadAction", "priorityItem", "$this$withLock_u24default$iv", "downloadAction", "priorityItem", "priorityItem", "priorityItem", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$0", "L$0", "L$1"})
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DownloadPriorityQueue.this.invoke(0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.work.DownloadPriorityQueue$invoke$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/unity3d/ads/core/domain/work/DownloadPriorityQueue$PriorityItem;"}, k = 3, mv = {2, 1, 0}, xi = 48)
    @DebugMetadata(c = "com.unity3d.ads.core.domain.work.DownloadPriorityQueue$invoke$3", f = "DownloadPriorityQueue.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<PriorityItem, Continuation<? super Boolean>, Object> {
        final /* synthetic */ PriorityItem $priorityItem;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(PriorityItem priorityItem, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$priorityItem = priorityItem;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$priorityItem, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(PriorityItem priorityItem, Continuation<? super Boolean> continuation) {
            return ((AnonymousClass3) create(priorityItem, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                b.b(obj);
                return Boxing.boxBoolean(((PriorityItem) this.L$0) == this.$priorityItem);
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public DownloadPriorityQueue(@NotNull SessionRepository sessionRepository) {
        sessionRepository.getClass();
        this.sessionRepository = sessionRepository;
        this.mutex = new a(false);
        this.nextTurn = abc.d(null);
        this.queue = new PriorityQueue<>(50, new Comparator() { // from class: com.unity3d.ads.core.domain.work.DownloadPriorityQueue$special$$inlined$compareBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ti1.b(Integer.valueOf(((DownloadPriorityQueue.PriorityItem) t).getPriority()), Integer.valueOf(((DownloadPriorityQueue.PriorityItem) t2).getPriority()));
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c3 A[Catch: all -> 0x004b, CancellationException -> 0x0110, PHI: r10
      0x00c3: PHI (r10v11 ??) = (r10v20 ??), (r10v21 ??) binds: [B:34:0x00c0, B:18:0x0046] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #4 {CancellationException -> 0x0110, all -> 0x004b, blocks: (B:18:0x0046, B:36:0x00c3, B:33:0x00b4), top: B:61:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [int] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r10v21 */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object] */
    @Nullable
    public final Object invoke(int i2, @NotNull Function1<? super Continuation<? super Unit>, ? extends Object> function1, @NotNull Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objH;
        ?? r10;
        Mutex mutex;
        ?? r11;
        Mutex mutex2;
        Mutex mutex3;
        Function1<? super Continuation<? super Unit>, ? extends Object> function2;
        PriorityItem priorityItem;
        PriorityItem priorityItem2;
        Function1<? super Continuation<? super Unit>, ? extends Object> function3;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i3 = anonymousClass1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i3 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i4 = anonymousClass1.label;
        try {
            try {
                if (i4 == 0) {
                    b.b(obj);
                    PriorityItem priorityItem3 = new PriorityItem(i2);
                    mutex3 = this.mutex;
                    anonymousClass1.L$0 = function1;
                    anonymousClass1.L$1 = priorityItem3;
                    anonymousClass1.L$2 = mutex3;
                    anonymousClass1.label = 1;
                    if (mutex3.a(anonymousClass1) != coroutine_suspended) {
                        function2 = function1;
                        priorityItem = priorityItem3;
                    }
                    return coroutine_suspended;
                }
                if (i4 == 1) {
                    mutex3 = (Mutex) anonymousClass1.L$2;
                    priorityItem = (PriorityItem) anonymousClass1.L$1;
                    function2 = (Function1) anonymousClass1.L$0;
                    b.b(obj);
                } else {
                    if (i4 == 2) {
                        PriorityItem priorityItem4 = (PriorityItem) anonymousClass1.L$1;
                        function3 = (Function1) anonymousClass1.L$0;
                        b.b(obj);
                        priorityItem2 = priorityItem4;
                        px8 px8Var = Result.Companion;
                        anonymousClass1.L$0 = priorityItem2;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.label = 3;
                        i2 = priorityItem2;
                        if (function3.invoke(anonymousClass1) == coroutine_suspended) {
                            objH = Result.m806constructorimpl(Unit.a);
                            r10 = i2;
                            if (!this.sessionRepository.getFeatureFlags().getUseTryCatchInDownloadQueue()) {
                                b.b(objH);
                            }
                            mutex = this.mutex;
                            anonymousClass1.L$0 = r10;
                            anonymousClass1.L$1 = mutex;
                            anonymousClass1.label = 4;
                            if (mutex.a(anonymousClass1) != coroutine_suspended) {
                                r11 = r10;
                                mutex2 = mutex;
                            }
                        }
                        return coroutine_suspended;
                    }
                    if (i4 == 3) {
                        PriorityItem priorityItem5 = (PriorityItem) anonymousClass1.L$0;
                        b.b(obj);
                        i2 = priorityItem5;
                        objH = Result.m806constructorimpl(Unit.a);
                        r10 = i2;
                        if (!this.sessionRepository.getFeatureFlags().getUseTryCatchInDownloadQueue()) {
                            b.b(objH);
                        }
                        mutex = this.mutex;
                        anonymousClass1.L$0 = r10;
                        anonymousClass1.L$1 = mutex;
                        anonymousClass1.label = 4;
                        if (mutex.a(anonymousClass1) != coroutine_suspended) {
                            r11 = r10;
                            mutex2 = mutex;
                        }
                        return coroutine_suspended;
                    }
                    if (i4 != 4) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mutex2 = (Mutex) anonymousClass1.L$1;
                    PriorityItem priorityItem6 = (PriorityItem) anonymousClass1.L$0;
                    b.b(obj);
                    r11 = priorityItem6;
                }
                try {
                    this.queue.remove(r11);
                    ((f0) this.nextTurn).j(this.queue.peek());
                    Unit unit = Unit.a;
                    return Unit.a;
                } finally {
                    mutex2.b(null);
                }
                this.queue.offer(priorityItem);
                ((f0) this.nextTurn).j(this.queue.peek());
                Unit unit2 = Unit.a;
                mutex3.b(null);
                as6 as6Var = this.nextTurn;
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(priorityItem, null);
                anonymousClass1.L$0 = function2;
                anonymousClass1.L$1 = priorityItem;
                anonymousClass1.L$2 = null;
                anonymousClass1.label = 2;
                if (e.k(as6Var, anonymousClass3, anonymousClass1) != coroutine_suspended) {
                    priorityItem2 = priorityItem;
                    function3 = function2;
                    px8 px8Var2 = Result.Companion;
                    anonymousClass1.L$0 = priorityItem2;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 3;
                    i2 = priorityItem2;
                    if (function3.invoke(anonymousClass1) == coroutine_suspended) {
                        objH = Result.m806constructorimpl(Unit.a);
                        r10 = i2;
                        if (!this.sessionRepository.getFeatureFlags().getUseTryCatchInDownloadQueue()) {
                            b.b(objH);
                        }
                        mutex = this.mutex;
                        anonymousClass1.L$0 = r10;
                        anonymousClass1.L$1 = mutex;
                        anonymousClass1.label = 4;
                        if (mutex.a(anonymousClass1) != coroutine_suspended) {
                            r11 = r10;
                            mutex2 = mutex;
                            this.queue.remove(r11);
                            ((f0) this.nextTurn).j(this.queue.peek());
                            Unit unit3 = Unit.a;
                            return Unit.a;
                        }
                    }
                }
            } catch (Throwable th) {
                mutex3.b(null);
                throw th;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th2) {
            px8 px8Var3 = Result.Companion;
            objH = y02.h(th2);
            r10 = i2;
        }
        return coroutine_suspended;
    }
}
