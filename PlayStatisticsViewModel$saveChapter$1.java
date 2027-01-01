package com.newleaf.app.android.victor.player.statistics;

import com.newleaf.app.android.victor.database.PlayStatisticsWatchRecordRepository;
import defpackage.j2b;
import defpackage.jt7;
import defpackage.kt7;
import defpackage.m55;
import defpackage.ss7;
import defpackage.ws1;
import defpackage.zy5;
import io.bidmachine.protobuf.EventTypeExtended;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.player.statistics.PlayStatisticsViewModel$saveChapter$1", f = "PlayStatisticsViewModel.kt", i = {0, 1}, l = {502, EventTypeExtended.EVENT_TYPE_EXTENDED_TOKEN_GENERATED_VALUE}, m = "invokeSuspend", n = {"saved", "error"}, nl = {EventTypeExtended.EVENT_TYPE_EXTENDED_REQUEST_EXPIRED_VALUE, 520}, s = {"Z$0", "L$0"}, v = 2)
final class PlayStatisticsViewModel$saveChapter$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ jt7 $key;
    final /* synthetic */ long $value;
    Object L$0;
    boolean Z$0;
    int label;
    final /* synthetic */ e this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.player.statistics.PlayStatisticsViewModel$saveChapter$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.player.statistics.PlayStatisticsViewModel$saveChapter$1$1", f = "PlayStatisticsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ jt7 $key;
        final /* synthetic */ boolean $saved;
        int label;
        final /* synthetic */ e this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(e eVar, jt7 jt7Var, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = eVar;
            this.$key = jt7Var;
            this.$saved = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$key, this.$saved, continuation);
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
            this.this$0.n.remove(this.$key);
            if (!this.$saved) {
                zy5 zy5Var = zy5.a;
                ss7 ss7Var = this.$key.d;
                zy5Var.f("PlayStatistics", "[record] 忽略旧版本保存 task=" + ss7Var.a + ", index=" + ss7Var.b);
                e eVar = this.this$0;
                kt7 kt7Var = eVar.o;
                if (kt7Var != null) {
                    Boxing.boxBoolean(eVar.o(kt7Var));
                }
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.player.statistics.PlayStatisticsViewModel$saveChapter$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.player.statistics.PlayStatisticsViewModel$saveChapter$1$2", f = "PlayStatisticsViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ jt7 $key;
        int label;
        final /* synthetic */ e this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(e eVar, jt7 jt7Var, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = eVar;
            this.$key = jt7Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$key, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            PlayStatisticsWatchRecordRepository playStatisticsWatchRecordRepository = this.this$0.j;
            ss7 ss7Var = this.$key.d;
            if (playStatisticsWatchRecordRepository.isCurrentTask(ss7Var.a, ss7Var.b)) {
                this.this$0.n.add(this.$key);
                if (Intrinsics.b(this.this$0.s, this.$key)) {
                    this.this$0.k.c = null;
                }
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayStatisticsViewModel$saveChapter$1(e eVar, jt7 jt7Var, long j, Continuation<? super PlayStatisticsViewModel$saveChapter$1> continuation) {
        super(2, continuation);
        this.this$0 = eVar;
        this.$key = jt7Var;
        this.$value = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PlayStatisticsViewModel$saveChapter$1(this.this$0, this.$key, this.$value, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((PlayStatisticsViewModel$saveChapter$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0056, code lost:
    
        if (r13 == r1) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00a8, code lost:
    
        if (defpackage.ki1.S(r0, r4, r13) == r1) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00aa, code lost:
    
        return r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v11 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.lang.Throwable {
        /*
            r13 = this;
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r0 = r13.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r0 == 0) goto L26
            if (r0 == r4) goto L1e
            if (r0 != r3) goto L18
            java.lang.Object r13 = r13.L$0
            java.lang.Exception r13 = (java.lang.Exception) r13
            kotlin.b.b(r14)
            goto Lab
        L18:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r13)
            return r2
        L1e:
            kotlin.b.b(r14)     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lae
            goto Lab
        L23:
            r0 = move-exception
            r14 = r0
            goto L59
        L26:
            kotlin.b.b(r14)
            com.newleaf.app.android.victor.player.statistics.e r14 = r13.this$0     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lae
            com.newleaf.app.android.victor.database.PlayStatisticsWatchRecordRepository r5 = r14.j     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lae
            jt7 r14 = r13.$key     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lae
            java.lang.String r6 = r14.a     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lae
            ss7 r0 = r14.d     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lae
            java.lang.String r7 = r0.a     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lae
            int r8 = r0.b     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lae
            java.lang.String r9 = r14.b     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lae
            java.lang.String r10 = r14.c     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lae
            long r11 = r13.$value     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lae
            boolean r14 = r5.save(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lae
            pa2 r0 = defpackage.ow2.a     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lae
            yg4 r0 = defpackage.b46.a     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lae
            com.newleaf.app.android.victor.player.statistics.PlayStatisticsViewModel$saveChapter$1$1 r5 = new com.newleaf.app.android.victor.player.statistics.PlayStatisticsViewModel$saveChapter$1$1     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lae
            com.newleaf.app.android.victor.player.statistics.e r6 = r13.this$0     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lae
            jt7 r7 = r13.$key     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lae
            r5.<init>(r6, r7, r14, r2)     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lae
            r13.Z$0 = r14     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lae
            r13.label = r4     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lae
            java.lang.Object r13 = defpackage.ki1.S(r0, r5, r13)     // Catch: java.lang.Exception -> L23 java.util.concurrent.CancellationException -> Lae
            if (r13 != r1) goto Lab
            goto Laa
        L59:
            zy5 r0 = defpackage.zy5.a
            jt7 r4 = r13.$key
            java.lang.String r5 = r4.b
            java.lang.String r4 = r4.c
            long r6 = r13.$value
            java.lang.Class r8 = r14.getClass()
            java.lang.String r8 = r8.getSimpleName()
            java.lang.String r9 = r14.getMessage()
            java.lang.String r10 = ", chapter="
            java.lang.String r11 = ", watchedMs="
            java.lang.String r12 = "[record] 保存失败 book="
            java.lang.StringBuilder r4 = defpackage.dv9.o(r12, r5, r10, r4, r11)
            java.lang.String r5 = ", error="
            defpackage.qub.w(r4, r6, r5, r8)
            java.lang.String r5 = ", message="
            r4.append(r5)
            r4.append(r9)
            java.lang.String r4 = r4.toString()
            java.lang.String r5 = "PlayStatistics"
            r0.f(r5, r4)
            pa2 r0 = defpackage.ow2.a
            yg4 r0 = defpackage.b46.a
            com.newleaf.app.android.victor.player.statistics.PlayStatisticsViewModel$saveChapter$1$2 r4 = new com.newleaf.app.android.victor.player.statistics.PlayStatisticsViewModel$saveChapter$1$2
            com.newleaf.app.android.victor.player.statistics.e r5 = r13.this$0
            jt7 r6 = r13.$key
            r4.<init>(r5, r6, r2)
            java.lang.Object r14 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r14)
            r13.L$0 = r14
            r13.label = r3
            java.lang.Object r13 = defpackage.ki1.S(r0, r4, r13)
            if (r13 != r1) goto Lab
        Laa:
            return r1
        Lab:
            kotlin.Unit r13 = kotlin.Unit.a
            return r13
        Lae:
            r0 = move-exception
            r13 = r0
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.player.statistics.PlayStatisticsViewModel$saveChapter$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
