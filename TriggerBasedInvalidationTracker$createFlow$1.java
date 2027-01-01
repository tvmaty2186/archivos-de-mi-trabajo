package androidx.room;

import defpackage.ir3;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lir3;", "", "", "", "<anonymous>", "(Lir3;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1", f = "InvalidationTracker.kt", i = {0, 1}, l = {239, 239, 243}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
final class TriggerBasedInvalidationTracker$createFlow$1 extends SuspendLambda implements Function2<ir3, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $emitInitialState;
    final /* synthetic */ String[] $resolvedTableNames;
    final /* synthetic */ int[] $tableIds;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ k this$0;

    /* JADX INFO: renamed from: androidx.room.TriggerBasedInvalidationTracker$createFlow$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "androidx.room.TriggerBasedInvalidationTracker$createFlow$1$1", f = "InvalidationTracker.kt", i = {}, l = {239}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ k this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(k kVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = kVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                k kVar = this.this$0;
                this.label = 1;
                if (kVar.f(this) == coroutine_suspended) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TriggerBasedInvalidationTracker$createFlow$1(k kVar, int[] iArr, boolean z, String[] strArr, Continuation<? super TriggerBasedInvalidationTracker$createFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = kVar;
        this.$tableIds = iArr;
        this.$emitInitialState = z;
        this.$resolvedTableNames = strArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TriggerBasedInvalidationTracker$createFlow$1 triggerBasedInvalidationTracker$createFlow$1 = new TriggerBasedInvalidationTracker$createFlow$1(this.this$0, this.$tableIds, this.$emitInitialState, this.$resolvedTableNames, continuation);
        triggerBasedInvalidationTracker$createFlow$1.L$0 = obj;
        return triggerBasedInvalidationTracker$createFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ir3 ir3Var, Continuation<? super Unit> continuation) {
        return ((TriggerBasedInvalidationTracker$createFlow$1) create(ir3Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0068, code lost:
    
        if (defpackage.ki1.S((kotlin.coroutines.CoroutineContext) r12, r5, r11) == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008a, code lost:
    
        if (r12.a(r4, r11) == r0) goto L28;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L31
            if (r1 == r5) goto L29
            if (r1 == r4) goto L21
            if (r1 == r3) goto L18
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r11)
            return r2
        L18:
            kotlin.b.b(r12)     // Catch: java.lang.Throwable -> L1d
            goto L8d
        L1d:
            r0 = move-exception
            r12 = r0
            goto L93
        L21:
            java.lang.Object r1 = r11.L$0
            ir3 r1 = (defpackage.ir3) r1
            kotlin.b.b(r12)
            goto L6b
        L29:
            java.lang.Object r1 = r11.L$0
            ir3 r1 = (defpackage.ir3) r1
            kotlin.b.b(r12)
            goto L57
        L31:
            kotlin.b.b(r12)
            java.lang.Object r12 = r11.L$0
            ir3 r12 = (defpackage.ir3) r12
            androidx.room.k r1 = r11.this$0
            gc7 r1 = r1.f266h
            int[] r6 = r11.$tableIds
            boolean r1 = r1.a(r6)
            if (r1 == 0) goto L6d
            androidx.room.k r1 = r11.this$0
            androidx.room.RoomDatabase r1 = r1.a
            r11.L$0 = r12
            r11.label = r5
            r5 = 0
            kotlin.coroutines.CoroutineContext r1 = androidx.room.util.a.a(r1, r5, r11)
            if (r1 != r0) goto L54
            goto L8c
        L54:
            r10 = r1
            r1 = r12
            r12 = r10
        L57:
            kotlin.coroutines.CoroutineContext r12 = (kotlin.coroutines.CoroutineContext) r12
            androidx.room.TriggerBasedInvalidationTracker$createFlow$1$1 r5 = new androidx.room.TriggerBasedInvalidationTracker$createFlow$1$1
            androidx.room.k r6 = r11.this$0
            r5.<init>(r6, r2)
            r11.L$0 = r1
            r11.label = r4
            java.lang.Object r12 = defpackage.ki1.S(r12, r5, r11)
            if (r12 != r0) goto L6b
            goto L8c
        L6b:
            r7 = r1
            goto L6e
        L6d:
            r7 = r12
        L6e:
            kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch: java.lang.Throwable -> L1d
            r5.<init>()     // Catch: java.lang.Throwable -> L1d
            androidx.room.k r12 = r11.this$0     // Catch: java.lang.Throwable -> L1d
            androidx.room.f r12 = r12.f267i     // Catch: java.lang.Throwable -> L1d
            androidx.room.i r4 = new androidx.room.i     // Catch: java.lang.Throwable -> L1d
            boolean r6 = r11.$emitInitialState     // Catch: java.lang.Throwable -> L1d
            java.lang.String[] r8 = r11.$resolvedTableNames     // Catch: java.lang.Throwable -> L1d
            int[] r9 = r11.$tableIds     // Catch: java.lang.Throwable -> L1d
            r4.<init>(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L1d
            r11.L$0 = r2     // Catch: java.lang.Throwable -> L1d
            r11.label = r3     // Catch: java.lang.Throwable -> L1d
            java.lang.Object r12 = r12.a(r4, r11)     // Catch: java.lang.Throwable -> L1d
            if (r12 != r0) goto L8d
        L8c:
            return r0
        L8d:
            kotlin.KotlinNothingValueException r12 = new kotlin.KotlinNothingValueException     // Catch: java.lang.Throwable -> L1d
            r12.<init>()     // Catch: java.lang.Throwable -> L1d
            throw r12     // Catch: java.lang.Throwable -> L1d
        L93:
            androidx.room.k r0 = r11.this$0
            gc7 r0 = r0.f266h
            int[] r11 = r11.$tableIds
            r0.b(r11)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.TriggerBasedInvalidationTracker$createFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
