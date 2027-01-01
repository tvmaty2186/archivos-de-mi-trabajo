package com.newleaf.app.android.victor.login.rstvauth;

import com.newleaf.app.android.victor.R;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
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
import net.premiumads.sdk.PremiumAdConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.login.rstvauth.RstvAuthViewModel$loadAccount$1", f = "RstvAuthViewModel.kt", i = {1, 2, 2}, l = {85, 90, 91}, m = "invokeSuspend", n = {"current", "current", "response"}, nl = {PremiumAdConstants.ERROR_PREMIUMADS_NOT_INITIALIZED, 91, 92}, s = {"L$0", "L$0", "L$1"}, v = 2)
final class RstvAuthViewModel$loadAccount$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ v19 $previous;
    final /* synthetic */ boolean $retrying;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ RstvAuthViewModel this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.login.rstvauth.RstvAuthViewModel$loadAccount$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)Z"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.login.rstvauth.RstvAuthViewModel$loadAccount$1$1", f = "RstvAuthViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RstvAuthViewModel$loadAccount$1(RstvAuthViewModel rstvAuthViewModel, boolean z, v19 v19Var, Continuation<? super RstvAuthViewModel$loadAccount$1> continuation) {
        super(2, continuation);
        this.this$0 = rstvAuthViewModel;
        this.$retrying = z;
        this.$previous = v19Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RstvAuthViewModel$loadAccount$1(this.this$0, this.$retrying, this.$previous, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((RstvAuthViewModel$loadAccount$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0083  */
    /* JADX WARN: Code duplicated, block: B:30:0x008d A[Catch: CancellationException -> 0x00ff, Exception -> 0x0102, TryCatch #2 {CancellationException -> 0x00ff, Exception -> 0x0102, blocks: (B:8:0x001b, B:28:0x0085, B:30:0x008d, B:32:0x0095, B:34:0x00a4, B:39:0x00b0, B:42:0x00ba, B:44:0x00c0, B:46:0x00c6, B:48:0x00cc, B:50:0x00d2, B:52:0x00e5, B:54:0x00e9, B:56:0x00f1, B:57:0x00f7, B:58:0x00fe, B:13:0x0029, B:24:0x0069, B:14:0x002d, B:20:0x004a, B:17:0x0034), top: B:78:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0095 A[Catch: CancellationException -> 0x00ff, Exception -> 0x0102, TryCatch #2 {CancellationException -> 0x00ff, Exception -> 0x0102, blocks: (B:8:0x001b, B:28:0x0085, B:30:0x008d, B:32:0x0095, B:34:0x00a4, B:39:0x00b0, B:42:0x00ba, B:44:0x00c0, B:46:0x00c6, B:48:0x00cc, B:50:0x00d2, B:52:0x00e5, B:54:0x00e9, B:56:0x00f1, B:57:0x00f7, B:58:0x00fe, B:13:0x0029, B:24:0x0069, B:14:0x002d, B:20:0x004a, B:17:0x0034), top: B:78:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00af  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        v19 v19Var;
        RstvProfileResponse rstvProfileResponse;
        Object objS;
        RstvProfileResponse rstvProfileResponse2;
        boolean z;
        String title;
        String description;
        v19 v19Var2;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        try {
            if (i2 == 0) {
                kotlin.b.b(obj);
                pa2 pa2Var = ow2.a;
                u82 u82Var = u82.b;
                RstvAuthViewModel$loadAccount$1$current$1 rstvAuthViewModel$loadAccount$1$current$1 = new RstvAuthViewModel$loadAccount$1$current$1(this.this$0, this.$retrying, null);
                this.label = 1;
                obj = ki1.S(u82Var, rstvAuthViewModel$loadAccount$1$current$1, this);
                if (obj == coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                kotlin.b.b(obj);
            } else {
                if (i2 == 2) {
                    v19Var = (v19) this.L$0;
                    kotlin.b.b(obj);
                    rstvProfileResponse = (RstvProfileResponse) obj;
                    pa2 pa2Var2 = ow2.a;
                    u82 u82Var2 = u82.b;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, v19Var, null);
                    this.L$0 = v19Var;
                    this.L$1 = rstvProfileResponse;
                    this.label = 3;
                    objS = ki1.S(u82Var2, anonymousClass1, this);
                    if (objS != coroutine_suspended) {
                        rstvProfileResponse2 = rstvProfileResponse;
                        obj = objS;
                    }
                    return coroutine_suspended;
                }
                if (i2 != 3) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                rstvProfileResponse2 = (RstvProfileResponse) this.L$1;
                v19Var = (v19) this.L$0;
                kotlin.b.b(obj);
            }
            if (!((Boolean) obj).booleanValue()) {
                this.this$0.n(false);
                return Unit.a;
            }
            RstvPanelProfile data = rstvProfileResponse2.getData();
            RstvAuthViewModel rstvAuthViewModel = this.this$0;
            if (rstvProfileResponse2.getCode() != 6300007 || rstvProfileResponse2.getCode() == 101) {
                z = true;
            } else {
                z = false;
            }
            rstvAuthViewModel.r = z;
            if (rstvProfileResponse2.getCode() == 0 || data == null || (title = data.getTitle()) == null || StringsKt.V(title) || (description = data.getDescription()) == null || StringsKt.V(description)) {
                throw new IllegalStateException("Check failed.");
            }
            RstvAuthViewModel rstvAuthViewModel2 = this.this$0;
            rstvAuthViewModel2.n = data;
            rstvAuthViewModel2.g.setValue(rstvAuthViewModel2.j(RstvAuthViewModel.Phase.READY));
            if (this.$retrying && ((v19Var2 = this.$previous) == null || v19Var2.a == v19Var.a)) {
                this.this$0.k();
            }
            return Unit.a;
            v19 v19Var3 = (v19) obj;
            RstvAuthViewModel rstvAuthViewModel3 = this.this$0;
            rstvAuthViewModel3.m = v19Var3;
            rstvAuthViewModel3.r = false;
            pa2 pa2Var3 = ow2.a;
            u82 u82Var3 = u82.b;
            RstvAuthViewModel$loadAccount$1$response$1 rstvAuthViewModel$loadAccount$1$response$1 = new RstvAuthViewModel$loadAccount$1$response$1(rstvAuthViewModel3, null);
            this.L$0 = v19Var3;
            this.label = 2;
            Object objS2 = ki1.S(u82Var3, rstvAuthViewModel$loadAccount$1$response$1, this);
            if (objS2 != coroutine_suspended) {
                v19Var = v19Var3;
                obj = objS2;
                rstvProfileResponse = (RstvProfileResponse) obj;
                pa2 pa2Var4 = ow2.a;
                u82 u82Var4 = u82.b;
                AnonymousClass1 anonymousClass2 = new AnonymousClass1(this.this$0, v19Var, null);
                this.L$0 = v19Var;
                this.L$1 = rstvProfileResponse;
                this.label = 3;
                objS = ki1.S(u82Var4, anonymousClass2, this);
                if (objS != coroutine_suspended) {
                    rstvProfileResponse2 = rstvProfileResponse;
                    obj = objS;
                    if (!((Boolean) obj).booleanValue()) {
                        this.this$0.n(false);
                        return Unit.a;
                    }
                    RstvPanelProfile data2 = rstvProfileResponse2.getData();
                    RstvAuthViewModel rstvAuthViewModel4 = this.this$0;
                    if (rstvProfileResponse2.getCode() != 6300007) {
                        z = true;
                    } else {
                        z = true;
                    }
                    rstvAuthViewModel4.r = z;
                    if (rstvProfileResponse2.getCode() == 0) {
                    }
                    throw new IllegalStateException("Check failed.");
                }
            }
            return coroutine_suspended;
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            RstvAuthViewModel rstvAuthViewModel5 = this.this$0;
            boolean z2 = rstvAuthViewModel5.m != null;
            rstvAuthViewModel5.g.setValue(z2 ? new c(RstvAuthViewModel.Phase.PROFILE_ERROR, null, false, null, false, 62) : new c(RstvAuthViewModel.Phase.ERROR, null, false, null, false, 62));
            if (z2 || this.$retrying || this.this$0.r) {
                this.this$0.f2136h.setValue(Boxing.boxInt(R.string.rstv_auth_account_error));
            }
        }
    }
}
