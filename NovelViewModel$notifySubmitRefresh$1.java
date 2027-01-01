package com.crazymaple.reelshort.novel.read.activity;

import defpackage.j2b;
import defpackage.m41;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.crazymaple.reelshort.novel.read.activity.NovelViewModel$notifySubmitRefresh$1", f = "NovelViewModel.kt", i = {1}, l = {1183, 1782}, m = "invokeSuspend", n = {"$i$f$runOnMain"}, nl = {1184, 1785}, s = {"I$0"}, v = 2)
final class NovelViewModel$notifySubmitRefresh$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $chapterId;
    final /* synthetic */ boolean $isNext;
    final /* synthetic */ Function0<Unit> $onError;
    final /* synthetic */ Function1<Function0<Unit>, Unit> $onPreLoad;
    final /* synthetic */ Function0<Unit> $onSuccess;
    int I$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX INFO: renamed from: com.crazymaple.reelshort.novel.read.activity.NovelViewModel$notifySubmitRefresh$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)I"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.crazymaple.reelshort.novel.read.activity.NovelViewModel$notifySubmitRefresh$1$1", f = "NovelViewModel.kt", i = {}, l = {1183}, m = "invokeSuspend", n = {}, nl = {-1}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Integer>, Object> {
        int label;
        final /* synthetic */ c this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(c cVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Integer> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0) {
                if (i2 == 1) {
                    kotlin.b.b(obj);
                    return obj;
                }
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            m41 m41VarW = this.this$0.w();
            this.label = 1;
            Object objJ = m41VarW.j(this);
            return objJ == coroutine_suspended ? coroutine_suspended : objJ;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NovelViewModel$notifySubmitRefresh$1(c cVar, Function1<? super Function0<Unit>, Unit> function1, String str, boolean z, Function0<Unit> function0, Function0<Unit> function2, Continuation<? super NovelViewModel$notifySubmitRefresh$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$onPreLoad = function1;
        this.$chapterId = str;
        this.$isNext = z;
        this.$onError = function0;
        this.$onSuccess = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NovelViewModel$notifySubmitRefresh$1(this.this$0, this.$onPreLoad, this.$chapterId, this.$isNext, this.$onError, this.$onSuccess, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NovelViewModel$notifySubmitRefresh$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0051, code lost:
    
        if (defpackage.ki1.S(r13, r4, r12) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1d
            if (r1 == r4) goto L19
            if (r1 != r3) goto L13
            kotlin.b.b(r13)
            goto L54
        L13:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r12)
            return r2
        L19:
            kotlin.b.b(r13)
            goto L32
        L1d:
            kotlin.b.b(r13)
            com.crazymaple.reelshort.novel.read.activity.NovelViewModel$notifySubmitRefresh$1$1 r13 = new com.crazymaple.reelshort.novel.read.activity.NovelViewModel$notifySubmitRefresh$1$1
            com.crazymaple.reelshort.novel.read.activity.c r1 = r12.this$0
            r13.<init>(r1, r2)
            r12.label = r4
            r1 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r13 = kotlinx.coroutines.c.k(r1, r13, r12)
            if (r13 != r0) goto L32
            goto L53
        L32:
            kotlin.jvm.functions.Function1<kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.Unit> r6 = r12.$onPreLoad
            com.crazymaple.reelshort.novel.read.activity.c r7 = r12.this$0
            java.lang.String r8 = r12.$chapterId
            boolean r9 = r12.$isNext
            kotlin.jvm.functions.Function0<kotlin.Unit> r10 = r12.$onError
            kotlin.jvm.functions.Function0<kotlin.Unit> r11 = r12.$onSuccess
            pa2 r13 = defpackage.ow2.a
            yg4 r13 = defpackage.b46.a
            com.crazymaple.reelshort.novel.read.activity.NovelViewModel$notifySubmitRefresh$1$invokeSuspend$$inlined$runOnMain$1 r4 = new com.crazymaple.reelshort.novel.read.activity.NovelViewModel$notifySubmitRefresh$1$invokeSuspend$$inlined$runOnMain$1
            r5 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            r1 = 0
            r12.I$0 = r1
            r12.label = r3
            java.lang.Object r12 = defpackage.ki1.S(r13, r4, r12)
            if (r12 != r0) goto L54
        L53:
            return r0
        L54:
            kotlin.Unit r12 = kotlin.Unit.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.crazymaple.reelshort.novel.read.activity.NovelViewModel$notifySubmitRefresh$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
