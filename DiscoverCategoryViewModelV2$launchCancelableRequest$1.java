package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.newleaf.app.android.victor.net.exception.ErrException;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverCategoryViewModelV2$launchCancelableRequest$1", f = "DiscoverCategoryViewModelV2.kt", i = {0, 1, 1}, l = {Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE, 230}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", "error"}, nl = {Sdk.SDKError.Reason.INVALID_CSB_DATA_VALUE, 234}, s = {"L$0", "L$0", "L$1"}, v = 2)
final class DiscoverCategoryViewModelV2$launchCancelableRequest$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function2<ws1, Continuation<? super Unit>, Object> $block;
    final /* synthetic */ Function1<ErrException, Unit> $err;
    final /* synthetic */ String $flag;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ b this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverCategoryViewModelV2$launchCancelableRequest$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverCategoryViewModelV2$launchCancelableRequest$1$1", f = "DiscoverCategoryViewModelV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<ErrException, Unit> $err;
        final /* synthetic */ Throwable $error;
        final /* synthetic */ String $flag;
        int label;
        final /* synthetic */ b this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(b bVar, Throwable th, String str, Function1<? super ErrException, Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = bVar;
            this.$error = th;
            this.$flag = str;
            this.$err = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$error, this.$flag, this.$err, continuation);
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
            b bVar = this.this$0;
            Throwable th = this.$error;
            String str = this.$flag;
            Function1<ErrException, Unit> function1 = this.$err;
            bVar.getClass();
            com.newleaf.app.android.victor.base.mvvm.a.e(th, str, function1);
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public DiscoverCategoryViewModelV2$launchCancelableRequest$1(Function2<? super ws1, ? super Continuation<? super Unit>, ? extends Object> function2, b bVar, String str, Function1<? super ErrException, Unit> function1, Continuation<? super DiscoverCategoryViewModelV2$launchCancelableRequest$1> continuation) {
        super(2, continuation);
        this.$block = function2;
        this.this$0 = bVar;
        this.$flag = str;
        this.$err = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverCategoryViewModelV2$launchCancelableRequest$1 discoverCategoryViewModelV2$launchCancelableRequest$1 = new DiscoverCategoryViewModelV2$launchCancelableRequest$1(this.$block, this.this$0, this.$flag, this.$err, continuation);
        discoverCategoryViewModelV2$launchCancelableRequest$1.L$0 = obj;
        return discoverCategoryViewModelV2$launchCancelableRequest$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverCategoryViewModelV2$launchCancelableRequest$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003b, code lost:
    
        if (r10 == r2) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0060, code lost:
    
        if (defpackage.ki1.S(r11, r4, r10) == r2) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
    
        return r2;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = r10.L$0
            r1 = r0
            ws1 r1 = (defpackage.ws1) r1
            java.lang.Object r2 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r0 = r10.label
            r3 = 2
            r4 = 1
            if (r0 == 0) goto L2a
            if (r0 == r4) goto L22
            if (r0 != r3) goto L1b
            java.lang.Object r10 = r10.L$1
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            kotlin.b.b(r11)
            goto L63
        L1b:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r10)
            r10 = 0
            return r10
        L22:
            kotlin.b.b(r11)     // Catch: java.lang.Throwable -> L26 java.util.concurrent.CancellationException -> L66
            goto L63
        L26:
            r0 = move-exception
            r11 = r0
            r6 = r11
            goto L3e
        L2a:
            kotlin.b.b(r11)
            kotlin.jvm.functions.Function2<ws1, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r11 = r10.$block     // Catch: java.lang.Throwable -> L26 java.util.concurrent.CancellationException -> L66
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)     // Catch: java.lang.Throwable -> L26 java.util.concurrent.CancellationException -> L66
            r10.L$0 = r0     // Catch: java.lang.Throwable -> L26 java.util.concurrent.CancellationException -> L66
            r10.label = r4     // Catch: java.lang.Throwable -> L26 java.util.concurrent.CancellationException -> L66
            java.lang.Object r10 = r11.invoke(r1, r10)     // Catch: java.lang.Throwable -> L26 java.util.concurrent.CancellationException -> L66
            if (r10 != r2) goto L63
            goto L62
        L3e:
            pa2 r11 = defpackage.ow2.a
            yg4 r11 = defpackage.b46.a
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverCategoryViewModelV2$launchCancelableRequest$1$1 r4 = new com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverCategoryViewModelV2$launchCancelableRequest$1$1
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.b r5 = r10.this$0
            java.lang.String r7 = r10.$flag
            kotlin.jvm.functions.Function1<com.newleaf.app.android.victor.net.exception.ErrException, kotlin.Unit> r8 = r10.$err
            r9 = 0
            r4.<init>(r5, r6, r7, r8, r9)
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r10.L$0 = r0
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r10.L$1 = r0
            r10.label = r3
            java.lang.Object r10 = defpackage.ki1.S(r11, r4, r10)
            if (r10 != r2) goto L63
        L62:
            return r2
        L63:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        L66:
            r0 = move-exception
            r10 = r0
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverCategoryViewModelV2$launchCancelableRequest$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
