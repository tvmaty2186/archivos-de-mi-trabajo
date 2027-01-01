package com.newleaf.app.android.victor.rewards.bindemail;

import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.BaseResp;
import defpackage.cm0;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.rea;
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

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.rewards.bindemail.BindEmailCodeActivity$initView$2$4$2$1$1", f = "BindEmailCodeActivity.kt", i = {}, l = {170}, m = "invokeSuspend", n = {}, nl = {174}, s = {}, v = 2)
final class BindEmailCodeActivity$initView$2$4$2$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ BindEmailCodeActivity this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.rewards.bindemail.BindEmailCodeActivity$initView$2$4$2$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/base/BaseResp;", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.newleaf.app.android.victor.rewards.bindemail.BindEmailCodeActivity$initView$2$4$2$1$1$1", f = "BindEmailCodeActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<BaseResp<Object>, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ BindEmailCodeActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BindEmailCodeActivity bindEmailCodeActivity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = bindEmailCodeActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(BaseResp<Object> baseResp, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(baseResp, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            BindEmailCodeActivity bindEmailCodeActivity = this.this$0;
            int i2 = BindEmailCodeActivity.G;
            rea.j(bindEmailCodeActivity.getString(R.string.bind_email_code_send_success_toast));
            ki1.C(androidx.lifecycle.b.a(bindEmailCodeActivity), null, null, new BindEmailCodeActivity$startCountdown$1(bindEmailCodeActivity, null), 3);
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindEmailCodeActivity$initView$2$4$2$1$1(BindEmailCodeActivity bindEmailCodeActivity, Continuation<? super BindEmailCodeActivity$initView$2$4$2$1$1> continuation) {
        super(2, continuation);
        this.this$0 = bindEmailCodeActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BindEmailCodeActivity$initView$2$4$2$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((BindEmailCodeActivity$initView$2$4$2$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            BindEmailCodeActivity bindEmailCodeActivity = this.this$0;
            int i3 = BindEmailCodeActivity.G;
            cm0 cm0Var = (cm0) bindEmailCodeActivity.D();
            String str = ((cm0) this.this$0.D()).f458h;
            str.getClass();
            j jVar = new j(new g(new h(new x39(new BindEmailCodeViewModel$sendEmailCode$1(str, cm0Var, null)), new BindEmailCodeViewModel$sendEmailCode$2(cm0Var, null)), new BindEmailCodeViewModel$sendEmailCode$3(cm0Var, null)), new BindEmailCodeViewModel$sendEmailCode$4(cm0Var, str, null));
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, null);
            this.label = 1;
            if (kotlinx.coroutines.flow.e.f(jVar, anonymousClass1, this) == coroutine_suspended) {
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
