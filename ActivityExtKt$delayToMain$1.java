package com.newleaf.app.android.victor.common;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.j2b;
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
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.common.ActivityExtKt$delayToMain$1", f = "ActivityExt.kt", i = {}, l = {Sdk.SDKError.Reason.ASSET_FAILED_TO_DELETE_VALUE, Sdk.SDKError.Reason.AD_HTML_FAILED_TO_LOAD_VALUE}, m = "invokeSuspend", n = {}, nl = {Sdk.SDKError.Reason.AD_HTML_FAILED_TO_LOAD_VALUE, Sdk.SDKError.Reason.EVALUATE_JAVASCRIPT_FAILED_VALUE}, s = {}, v = 2)
final class ActivityExtKt$delayToMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $delayTime;
    final /* synthetic */ Function1<Exception, Unit> $error;
    final /* synthetic */ Function0<Unit> $mainAction;
    int label;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.common.ActivityExtKt$delayToMain$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.common.ActivityExtKt$delayToMain$1$1", f = "ActivityExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function0<Unit> $mainAction;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Function0<Unit> function0, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$mainAction = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$mainAction, continuation);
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
            Function0<Unit> function0 = this.$mainAction;
            if (function0 == null) {
                return null;
            }
            function0.invoke();
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ActivityExtKt$delayToMain$1(long j, Function1<? super Exception, Unit> function1, Function0<Unit> function0, Continuation<? super ActivityExtKt$delayToMain$1> continuation) {
        super(2, continuation);
        this.$delayTime = j;
        this.$error = function1;
        this.$mainAction = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ActivityExtKt$delayToMain$1(this.$delayTime, this.$error, this.$mainAction, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ActivityExtKt$delayToMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
    
        if (r8 == r0) goto L20;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) throws java.lang.Throwable {
        /*
            r7 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1f
            if (r1 == r4) goto L1b
            if (r1 != r3) goto L15
            kotlin.b.b(r8)     // Catch: java.lang.Exception -> L13
            goto L41
        L13:
            r8 = move-exception
            goto L44
        L15:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r2
        L1b:
            kotlin.b.b(r8)     // Catch: java.lang.Exception -> L13
            goto L2d
        L1f:
            kotlin.b.b(r8)
            long r5 = r7.$delayTime     // Catch: java.lang.Exception -> L13
            r7.label = r4     // Catch: java.lang.Exception -> L13
            java.lang.Object r8 = defpackage.l8c.e(r5, r7)     // Catch: java.lang.Exception -> L13
            if (r8 != r0) goto L2d
            goto L40
        L2d:
            pa2 r8 = defpackage.ow2.a     // Catch: java.lang.Exception -> L13
            yg4 r8 = defpackage.b46.a     // Catch: java.lang.Exception -> L13
            com.newleaf.app.android.victor.common.ActivityExtKt$delayToMain$1$1 r1 = new com.newleaf.app.android.victor.common.ActivityExtKt$delayToMain$1$1     // Catch: java.lang.Exception -> L13
            kotlin.jvm.functions.Function0<kotlin.Unit> r4 = r7.$mainAction     // Catch: java.lang.Exception -> L13
            r1.<init>(r4, r2)     // Catch: java.lang.Exception -> L13
            r7.label = r3     // Catch: java.lang.Exception -> L13
            java.lang.Object r8 = defpackage.ki1.S(r8, r1, r7)     // Catch: java.lang.Exception -> L13
            if (r8 != r0) goto L41
        L40:
            return r0
        L41:
            kotlin.Unit r8 = (kotlin.Unit) r8     // Catch: java.lang.Exception -> L13
            goto L4e
        L44:
            r8.printStackTrace()
            kotlin.jvm.functions.Function1<java.lang.Exception, kotlin.Unit> r7 = r7.$error
            if (r7 == 0) goto L4e
            r7.invoke(r8)
        L4e:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.common.ActivityExtKt$delayToMain$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
