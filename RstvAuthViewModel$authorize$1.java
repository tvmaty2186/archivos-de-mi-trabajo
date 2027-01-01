package com.newleaf.app.android.victor.login.rstvauth;

import com.newleaf.app.android.victor.R;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.u19;
import defpackage.u82;
import defpackage.v19;
import defpackage.ws1;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.login.rstvauth.RstvAuthViewModel$authorize$1", f = "RstvAuthViewModel.kt", i = {2}, l = {158, 162, 163}, m = "invokeSuspend", n = {"response"}, nl = {159, 163, 164}, s = {"L$0"}, v = 2)
final class RstvAuthViewModel$authorize$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ v19 $current;
    final /* synthetic */ u19 $pending;
    Object L$0;
    int label;
    final /* synthetic */ RstvAuthViewModel this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.login.rstvauth.RstvAuthViewModel$authorize$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)Z"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.login.rstvauth.RstvAuthViewModel$authorize$1$1", f = "RstvAuthViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Boolean>, Object> {
        final /* synthetic */ v19 $current;
        int label;
        final /* synthetic */ RstvAuthViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(RstvAuthViewModel rstvAuthViewModel, v19 v19Var, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = rstvAuthViewModel;
            this.$current = v19Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$current, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Boolean> continuation) {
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
            b bVar = this.this$0.f2137i;
            v19 v19Var = this.$current;
            bVar.getClass();
            return Boxing.boxBoolean(b.c(v19Var));
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.login.rstvauth.RstvAuthViewModel$authorize$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)Z"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.login.rstvauth.RstvAuthViewModel$authorize$1$2", f = "RstvAuthViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Boolean>, Object> {
        final /* synthetic */ v19 $current;
        int label;
        final /* synthetic */ RstvAuthViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(RstvAuthViewModel rstvAuthViewModel, v19 v19Var, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.this$0 = rstvAuthViewModel;
            this.$current = v19Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, this.$current, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Boolean> continuation) {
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
            b bVar = this.this$0.f2137i;
            v19 v19Var = this.$current;
            bVar.getClass();
            return Boxing.boxBoolean(b.c(v19Var));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RstvAuthViewModel$authorize$1(RstvAuthViewModel rstvAuthViewModel, v19 v19Var, u19 u19Var, Continuation<? super RstvAuthViewModel$authorize$1> continuation) {
        super(2, continuation);
        this.this$0 = rstvAuthViewModel;
        this.$current = v19Var;
        this.$pending = u19Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RstvAuthViewModel$authorize$1(this.this$0, this.$current, this.$pending, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((RstvAuthViewModel$authorize$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0095 A[Catch: CancellationException -> 0x010b, Exception -> 0x010d, TryCatch #2 {CancellationException -> 0x010b, Exception -> 0x010d, blocks: (B:8:0x001e, B:30:0x008d, B:32:0x0095, B:34:0x009d, B:36:0x00aa, B:39:0x00b3, B:42:0x00bb, B:45:0x00c3, B:48:0x00ca, B:50:0x00ce, B:52:0x00d4, B:53:0x00e6, B:55:0x00ff, B:12:0x0028, B:26:0x0071, B:13:0x002c, B:19:0x0049, B:21:0x0051, B:23:0x0059, B:16:0x0033), top: B:63:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x009d A[Catch: CancellationException -> 0x010b, Exception -> 0x010d, TryCatch #2 {CancellationException -> 0x010b, Exception -> 0x010d, blocks: (B:8:0x001e, B:30:0x008d, B:32:0x0095, B:34:0x009d, B:36:0x00aa, B:39:0x00b3, B:42:0x00bb, B:45:0x00c3, B:48:0x00ca, B:50:0x00ce, B:52:0x00d4, B:53:0x00e6, B:55:0x00ff, B:12:0x0028, B:26:0x0071, B:13:0x002c, B:19:0x0049, B:21:0x0051, B:23:0x0059, B:16:0x0033), top: B:63:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00bb A[Catch: CancellationException -> 0x010b, Exception -> 0x010d, TryCatch #2 {CancellationException -> 0x010b, Exception -> 0x010d, blocks: (B:8:0x001e, B:30:0x008d, B:32:0x0095, B:34:0x009d, B:36:0x00aa, B:39:0x00b3, B:42:0x00bb, B:45:0x00c3, B:48:0x00ca, B:50:0x00ce, B:52:0x00d4, B:53:0x00e6, B:55:0x00ff, B:12:0x0028, B:26:0x0071, B:13:0x002c, B:19:0x0049, B:21:0x0051, B:23:0x0059, B:16:0x0033), top: B:63:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ce A[Catch: CancellationException -> 0x010b, Exception -> 0x010d, TryCatch #2 {CancellationException -> 0x010b, Exception -> 0x010d, blocks: (B:8:0x001e, B:30:0x008d, B:32:0x0095, B:34:0x009d, B:36:0x00aa, B:39:0x00b3, B:42:0x00bb, B:45:0x00c3, B:48:0x00ca, B:50:0x00ce, B:52:0x00d4, B:53:0x00e6, B:55:0x00ff, B:12:0x0028, B:26:0x0071, B:13:0x002c, B:19:0x0049, B:21:0x0051, B:23:0x0059, B:16:0x0033), top: B:63:0x0012 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00d3  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        RstvAuthResponse rstvAuthResponse;
        Object objS;
        RstvAuthResponse rstvAuthResponse2;
        RstvAuthCode data;
        String authCode;
        String authCode2;
        Integer numValueOf = Integer.valueOf(R.string.rstv_auth_network_error);
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                kotlin.b.b(obj);
                pa2 pa2Var = ow2.a;
                u82 u82Var = u82.b;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$current, null);
                this.label = 1;
                obj = ki1.S(u82Var, anonymousClass1, this);
                if (obj == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                kotlin.b.b(obj);
            } else {
                if (i2 == 2) {
                    kotlin.b.b(obj);
                    rstvAuthResponse = (RstvAuthResponse) obj;
                    pa2 pa2Var2 = ow2.a;
                    u82 u82Var2 = u82.b;
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$current, null);
                    this.L$0 = rstvAuthResponse;
                    this.label = 3;
                    objS = ki1.S(u82Var2, anonymousClass2, this);
                    if (objS != coroutine_suspended) {
                        rstvAuthResponse2 = rstvAuthResponse;
                        obj = objS;
                    }
                    return coroutine_suspended;
                }
                if (i2 != 3) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                rstvAuthResponse2 = (RstvAuthResponse) this.L$0;
                kotlin.b.b(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                this.this$0.n(false);
                return Unit.a;
            }
            data = rstvAuthResponse2.getData();
            if (rstvAuthResponse2.getCode() != 6300007 && rstvAuthResponse2.getCode() != 101) {
                if (rstvAuthResponse2.getCode() == 0) {
                    if (data != null) {
                        authCode = data.getAuthCode();
                    } else {
                        authCode = null;
                    }
                    if (authCode != null && !StringsKt.V(authCode)) {
                        RstvAuthViewModel rstvAuthViewModel = this.this$0;
                        if (data != null) {
                            authCode2 = data.getAuthCode();
                        } else {
                            authCode2 = null;
                        }
                        rstvAuthViewModel.p = authCode2;
                        RstvAuthViewModel rstvAuthViewModel2 = this.this$0;
                        rstvAuthViewModel2.q = 0;
                        rstvAuthViewModel2.g.setValue(rstvAuthViewModel2.j(RstvAuthViewModel.Phase.RETURNING));
                        return Unit.a;
                    }
                }
                RstvAuthViewModel rstvAuthViewModel3 = this.this$0;
                rstvAuthViewModel3.p = null;
                rstvAuthViewModel3.q = 2;
                rstvAuthViewModel3.g.setValue(rstvAuthViewModel3.j(RstvAuthViewModel.Phase.READY));
                rstvAuthViewModel3.f2136h.setValue(numValueOf);
                return Unit.a;
            }
            RstvAuthViewModel rstvAuthViewModel4 = this.this$0;
            rstvAuthViewModel4.m = null;
            rstvAuthViewModel4.r = true;
            rstvAuthViewModel4.n(false);
            return Unit.a;
            if (!((Boolean) obj).booleanValue()) {
                this.this$0.n(false);
                return Unit.a;
            }
            pa2 pa2Var3 = ow2.a;
            u82 u82Var3 = u82.b;
            RstvAuthViewModel$authorize$1$response$1 rstvAuthViewModel$authorize$1$response$1 = new RstvAuthViewModel$authorize$1$response$1(this.this$0, this.$pending, this.$current, null);
            this.label = 2;
            obj = ki1.S(u82Var3, rstvAuthViewModel$authorize$1$response$1, this);
            if (obj != coroutine_suspended) {
                rstvAuthResponse = (RstvAuthResponse) obj;
                pa2 pa2Var4 = ow2.a;
                u82 u82Var4 = u82.b;
                AnonymousClass2 anonymousClass3 = new AnonymousClass2(this.this$0, this.$current, null);
                this.L$0 = rstvAuthResponse;
                this.label = 3;
                objS = ki1.S(u82Var4, anonymousClass3, this);
                if (objS != coroutine_suspended) {
                    rstvAuthResponse2 = rstvAuthResponse;
                    obj = objS;
                    if (!((Boolean) obj).booleanValue()) {
                        this.this$0.n(false);
                        return Unit.a;
                    }
                    data = rstvAuthResponse2.getData();
                    if (rstvAuthResponse2.getCode() != 6300007) {
                        if (rstvAuthResponse2.getCode() == 0) {
                            if (data != null) {
                                authCode = data.getAuthCode();
                            } else {
                                authCode = null;
                            }
                            if (authCode != null) {
                                RstvAuthViewModel rstvAuthViewModel5 = this.this$0;
                                if (data != null) {
                                    authCode2 = data.getAuthCode();
                                } else {
                                    authCode2 = null;
                                }
                                rstvAuthViewModel5.p = authCode2;
                                RstvAuthViewModel rstvAuthViewModel6 = this.this$0;
                                rstvAuthViewModel6.q = 0;
                                rstvAuthViewModel6.g.setValue(rstvAuthViewModel6.j(RstvAuthViewModel.Phase.RETURNING));
                                return Unit.a;
                            }
                        }
                        RstvAuthViewModel rstvAuthViewModel7 = this.this$0;
                        rstvAuthViewModel7.p = null;
                        rstvAuthViewModel7.q = 2;
                        rstvAuthViewModel7.g.setValue(rstvAuthViewModel7.j(RstvAuthViewModel.Phase.READY));
                        rstvAuthViewModel7.f2136h.setValue(numValueOf);
                        return Unit.a;
                    }
                    RstvAuthViewModel rstvAuthViewModel8 = this.this$0;
                    rstvAuthViewModel8.m = null;
                    rstvAuthViewModel8.r = true;
                    rstvAuthViewModel8.n(false);
                    return Unit.a;
                }
            }
            return coroutine_suspended;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            RstvAuthViewModel rstvAuthViewModel9 = this.this$0;
            rstvAuthViewModel9.p = null;
            rstvAuthViewModel9.q = 2;
            rstvAuthViewModel9.g.setValue(rstvAuthViewModel9.j(RstvAuthViewModel.Phase.READY));
            rstvAuthViewModel9.f2136h.setValue(numValueOf);
        }
    }
}
