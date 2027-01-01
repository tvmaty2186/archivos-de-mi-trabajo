package com.newleaf.app.android.victor.login.email.v2;

import com.newleaf.app.android.victor.base.BaseResp;
import defpackage.gr3;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.m55;
import defpackage.x39;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00000\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/base/BaseResp;", "", "it", "Lgr3;", "<anonymous>", "(Lcom/newleaf/app/android/victor/base/BaseResp;)Lgr3;"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.login.email.v2.EnterEmailViewModel$checkAndSendCode$2", f = "EnterEmailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class EnterEmailViewModel$checkAndSendCode$2 extends SuspendLambda implements Function2<BaseResp<Object>, Continuation<? super gr3>, Object> {
    final /* synthetic */ String $email;
    final /* synthetic */ int $type;
    int label;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.login.email.v2.EnterEmailViewModel$checkAndSendCode$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lir3;", "Lcom/newleaf/app/android/victor/base/BaseResp;", "", "", "<anonymous>", "(Lir3;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.login.email.v2.EnterEmailViewModel$checkAndSendCode$2$1", f = "EnterEmailViewModel.kt", i = {0, 1, 1}, l = {99, 101}, m = "invokeSuspend", n = {"$this$flow", "$this$flow", "resp"}, nl = {100, 103}, s = {"L$0", "L$0", "L$1"}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ir3, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $email;
        final /* synthetic */ int $type;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, int i2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$email = str;
            this.$type = i2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$email, this.$type, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ir3 ir3Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ir3Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
        
            if (r0.emit(r7, r6) == r1) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) throws com.newleaf.app.android.victor.net.exception.ErrException {
            /*
                r6 = this;
                java.lang.Object r0 = r6.L$0
                ir3 r0 = (defpackage.ir3) r0
                java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
                int r2 = r6.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L25
                if (r2 == r4) goto L21
                if (r2 != r3) goto L1a
                java.lang.Object r6 = r6.L$1
                com.newleaf.app.android.victor.base.BaseResp r6 = (com.newleaf.app.android.victor.base.BaseResp) r6
                kotlin.b.b(r7)
                goto L58
            L1a:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j2b.h(r6)
                r6 = 0
                return r6
            L21:
                kotlin.b.b(r7)
                goto L3b
            L25:
                kotlin.b.b(r7)
                n3b r7 = defpackage.qp.c()
                java.lang.String r2 = r6.$email
                int r5 = r6.$type
                r6.L$0 = r0
                r6.label = r4
                java.lang.Object r7 = r7.e1(r2, r5, r6)
                if (r7 != r1) goto L3b
                goto L57
            L3b:
                com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
                boolean r2 = r7.isResponceOk()
                if (r2 == 0) goto L5b
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r6.L$0 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r6.L$1 = r2
                r6.label = r3
                java.lang.Object r6 = r0.emit(r7, r6)
                if (r6 != r1) goto L58
            L57:
                return r1
            L58:
                kotlin.Unit r6 = kotlin.Unit.a
                return r6
            L5b:
                com.newleaf.app.android.victor.net.exception.ErrException r0 = new com.newleaf.app.android.victor.net.exception.ErrException
                int r6 = r7.code
                java.lang.String r1 = java.lang.String.valueOf(r6)
                java.lang.String r2 = r7.msg
                r4 = 4
                r5 = 0
                r3 = 0
                r0.<init>(r1, r2, r3, r4, r5)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.login.email.v2.EnterEmailViewModel$checkAndSendCode$2.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterEmailViewModel$checkAndSendCode$2(String str, int i2, Continuation<? super EnterEmailViewModel$checkAndSendCode$2> continuation) {
        super(2, continuation);
        this.$email = str;
        this.$type = i2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EnterEmailViewModel$checkAndSendCode$2(this.$email, this.$type, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(BaseResp<Object> baseResp, Continuation<? super gr3> continuation) {
        return ((EnterEmailViewModel$checkAndSendCode$2) create(baseResp, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            kotlin.b.b(obj);
            return new x39(new AnonymousClass1(this.$email, this.$type, null));
        }
        j2b.h("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
