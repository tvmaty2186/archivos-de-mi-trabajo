package com.newleaf.app.android.victor.login.email;

import com.newleaf.app.android.victor.base.UIStatus;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.j63;
import defpackage.m55;
import defpackage.u44;
import defpackage.ws1;
import defpackage.x39;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import net.premiumads.sdk.PremiumAdConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.login.email.EmailCodeVerifyViewModel$emailRegister$1", f = "EmailCodeVerifyViewModel.kt", i = {}, l = {87}, m = "invokeSuspend", n = {}, nl = {PremiumAdConstants.ERROR_PREMIUMADS_NOT_INITIALIZED}, s = {}, v = 2)
final class EmailCodeVerifyViewModel$emailRegister$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $code;
    final /* synthetic */ String $email;
    final /* synthetic */ String $password;
    int label;
    final /* synthetic */ j63 this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.login.email.EmailCodeVerifyViewModel$emailRegister$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lir3;", "", "", "<anonymous>", "(Lir3;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.login.email.EmailCodeVerifyViewModel$emailRegister$1$1", f = "EmailCodeVerifyViewModel.kt", i = {1}, l = {64, 67}, m = "invokeSuspend", n = {"resp"}, nl = {65, 69}, s = {"L$0"}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ir3, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $code;
        final /* synthetic */ String $email;
        final /* synthetic */ String $password;
        Object L$0;
        int label;
        final /* synthetic */ j63 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, String str3, j63 j63Var, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$email = str;
            this.$password = str2;
            this.$code = str3;
            this.this$0 = j63Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$email, this.$password, this.$code, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ir3 ir3Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ir3Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:28:0x0088, code lost:
        
            if (r0.emit(r1, r9) == r2) goto L29;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) throws com.newleaf.app.android.victor.net.exception.ErrException {
            /*
                r9 = this;
                java.lang.String r1 = ""
                java.lang.Object r2 = defpackage.m55.getCOROUTINE_SUSPENDED()
                int r0 = r9.label
                r3 = 0
                r4 = 2
                r5 = 1
                if (r0 == 0) goto L25
                if (r0 == r5) goto L21
                if (r0 != r4) goto L1a
                java.lang.Object r9 = r9.L$0
                com.newleaf.app.android.victor.base.BaseResp r9 = (com.newleaf.app.android.victor.base.BaseResp) r9
                kotlin.b.b(r10)
                goto L8b
            L1a:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j2b.h(r9)
                r9 = 0
                return r9
            L21:
                kotlin.b.b(r10)
                goto L67
            L25:
                kotlin.b.b(r10)
                n3b r10 = defpackage.qp.c()
                java.lang.String r6 = r9.$email
                java.lang.String r0 = r9.$password
                int r7 = com.newleaf.app.android.victor.util.SBUtil.PRIVATE_KEY_VERSION
                r0.getClass()
                java.nio.charset.Charset r8 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Exception -> L58
                r8.getClass()     // Catch: java.lang.Exception -> L58
                byte[] r0 = r0.getBytes(r8)     // Catch: java.lang.Exception -> L58
                r0.getClass()     // Catch: java.lang.Exception -> L58
                byte[] r0 = defpackage.rv.p(r0)     // Catch: java.lang.Exception -> L58
                java.lang.String r0 = android.util.Base64.encodeToString(r0, r3)     // Catch: java.lang.Exception -> L58
                java.lang.String r0 = com.newleaf.app.android.victor.util.SBUtil.encryptSrc(r0, r7)     // Catch: java.lang.Exception -> L4e
                goto L53
            L4e:
                r0 = move-exception
                r0.printStackTrace()     // Catch: java.lang.Exception -> L58
                r0 = r1
            L53:
                if (r0 != 0) goto L56
                goto L5c
            L56:
                r1 = r0
                goto L5c
            L58:
                r0 = move-exception
                r0.printStackTrace()
            L5c:
                java.lang.String r0 = r9.$code
                r9.label = r5
                java.lang.Object r10 = r10.n0(r6, r1, r0, r9)
                if (r10 != r2) goto L67
                goto L8a
            L67:
                com.newleaf.app.android.victor.base.BaseResp r10 = (com.newleaf.app.android.victor.base.BaseResp) r10
                boolean r0 = r10.isResponceOk()
                if (r0 == 0) goto L8e
                com.newleaf.app.android.victor.report.kissreport.c r0 = defpackage.lt8.a
                r0.B(r5)
                j63 r0 = r9.this$0
                kotlinx.coroutines.flow.b0 r0 = r0.l
                java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)
                java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
                r9.L$0 = r10
                r9.label = r4
                java.lang.Object r9 = r0.emit(r1, r9)
                if (r9 != r2) goto L8b
            L8a:
                return r2
            L8b:
                kotlin.Unit r9 = kotlin.Unit.a
                return r9
            L8e:
                com.newleaf.app.android.victor.net.exception.ErrException r0 = new com.newleaf.app.android.victor.net.exception.ErrException
                int r9 = r10.code
                java.lang.String r1 = java.lang.String.valueOf(r9)
                java.lang.String r2 = r10.msg
                r4 = 4
                r5 = 0
                r3 = 0
                r0.<init>(r1, r2, r3, r4, r5)
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.login.email.EmailCodeVerifyViewModel$emailRegister$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.login.email.EmailCodeVerifyViewModel$emailRegister$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lir3;", "", "", "<anonymous>", "(Lir3;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.login.email.EmailCodeVerifyViewModel$emailRegister$1$2", f = "EmailCodeVerifyViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ir3, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ j63 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(j63 j63Var, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = j63Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ir3 ir3Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ir3Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            this.this$0.g.setValue(UIStatus.STATE_SHOW_LOADING);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.login.email.EmailCodeVerifyViewModel$emailRegister$1$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lir3;", "", "", "it", "", "<anonymous>", "(Lir3;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.login.email.EmailCodeVerifyViewModel$emailRegister$1$3", f = "EmailCodeVerifyViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass3 extends SuspendLambda implements u44 {
        int label;
        final /* synthetic */ j63 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(j63 j63Var, Continuation<? super AnonymousClass3> continuation) {
            super(3, continuation);
            this.this$0 = j63Var;
        }

        @Override // defpackage.u44
        public final Object invoke(ir3 ir3Var, Throwable th, Continuation<? super Unit> continuation) {
            return new AnonymousClass3(this.this$0, continuation).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            this.this$0.g.setValue(UIStatus.STATE_HIDE_LOADING);
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.login.email.EmailCodeVerifyViewModel$emailRegister$1$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Lir3;", "", "", "it", "", "<anonymous>", "(Lir3;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.login.email.EmailCodeVerifyViewModel$emailRegister$1$4", f = "EmailCodeVerifyViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass4 extends SuspendLambda implements u44 {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ j63 this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(j63 j63Var, Continuation<? super AnonymousClass4> continuation) {
            super(3, continuation);
            this.this$0 = j63Var;
        }

        @Override // defpackage.u44
        public final Object invoke(ir3 ir3Var, Throwable th, Continuation<? super Unit> continuation) {
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.this$0, continuation);
            anonymousClass4.L$0 = th;
            return anonymousClass4.invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Throwable th = (Throwable) this.L$0;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            j63 j63Var = this.this$0;
            d dVar = new d(j63Var, 2);
            j63Var.getClass();
            com.newleaf.app.android.victor.base.mvvm.a.e(th, "api/video/user/emailRegister", dVar);
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailCodeVerifyViewModel$emailRegister$1(String str, String str2, String str3, j63 j63Var, Continuation<? super EmailCodeVerifyViewModel$emailRegister$1> continuation) {
        super(2, continuation);
        this.$email = str;
        this.$password = str2;
        this.$code = str3;
        this.this$0 = j63Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EmailCodeVerifyViewModel$emailRegister$1(this.$email, this.$password, this.$code, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((EmailCodeVerifyViewModel$emailRegister$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            j jVar = new j(new g(new h(new x39(new AnonymousClass1(this.$email, this.$password, this.$code, this.this$0, null)), new AnonymousClass2(this.this$0, null)), new AnonymousClass3(this.this$0, null)), new AnonymousClass4(this.this$0, null));
            this.label = 1;
            if (kotlinx.coroutines.flow.e.e(jVar, this) == coroutine_suspended) {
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
