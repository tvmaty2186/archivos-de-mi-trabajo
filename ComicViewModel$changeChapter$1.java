package com.crazymaple.reelshort.comic.read.activity;

import defpackage.j2b;
import defpackage.l8c;
import defpackage.m55;
import defpackage.rv;
import defpackage.ws1;
import io.bidmachine.protobuf.EventTypeExtended;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.crazymaple.reelshort.comic.read.activity.ComicViewModel$changeChapter$1", f = "ComicViewModel.kt", i = {2, 3, 5, 6}, l = {EventTypeExtended.EVENT_TYPE_EXTENDED_CLOSE_VALUE, EventTypeExtended.EVENT_TYPE_EXTENDED_MRAID_OPEN_VALUE, 1336, 1340, 633, 1344, 1348}, m = "invokeSuspend", n = {"$i$f$runOnMain", "$i$f$runOnMain", "$i$f$runOnMain", "$i$f$runOnMain"}, nl = {EventTypeExtended.EVENT_TYPE_EXTENDED_CREATIVE_VIEW_VALUE, EventTypeExtended.EVENT_TYPE_EXTENDED_MRAID_LOADED_VALUE, 1339, 1343, 639, 1347, 1351}, s = {"I$0", "I$0", "I$0", "I$0"}, v = 2)
final class ComicViewModel$changeChapter$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $chapterId;
    final /* synthetic */ Function0<Unit> $onError;
    int I$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX INFO: renamed from: com.crazymaple.reelshort.comic.read.activity.ComicViewModel$changeChapter$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.crazymaple.reelshort.comic.read.activity.ComicViewModel$changeChapter$1$3", f = "ComicViewModel.kt", i = {}, l = {636}, m = "invokeSuspend", n = {}, nl = {638}, s = {}, v = 2)
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $chapterId;
        int label;
        final /* synthetic */ c this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(c cVar, String str, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = cVar;
            this.$chapterId = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.this$0, this.$chapterId, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 != 0 && i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            while (CollectionsKt.H(this.this$0.h0, this.$chapterId)) {
                long jP0 = rv.p0(1, DurationUnit.SECONDS);
                this.label = 1;
                if (l8c.f(jP0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComicViewModel$changeChapter$1(c cVar, String str, Function0<Unit> function0, Continuation<? super ComicViewModel$changeChapter$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$chapterId = str;
        this.$onError = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComicViewModel$changeChapter$1(this.this$0, this.$chapterId, this.$onError, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ComicViewModel$changeChapter$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005b  */
    /* JADX WARN: Code duplicated, block: B:25:0x005e  */
    /* JADX WARN: Code duplicated, block: B:28:0x006d A[PHI: r8
      0x006d: PHI (r8v17 java.lang.Object) = (r8v10 java.lang.Object), (r8v0 java.lang.Object) binds: [B:26:0x0069, B:11:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x0075  */
    /* JADX WARN: Code duplicated, block: B:35:0x0092  */
    /* JADX WARN: Code duplicated, block: B:37:0x009e  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e7  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008b, code lost:
    
        if (defpackage.ki1.S(r2, r5, r7) == r0) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ff, code lost:
    
        if (defpackage.ki1.S(r5, r6, r7) == r0) goto L48;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.crazymaple.reelshort.comic.read.activity.ComicViewModel$changeChapter$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
