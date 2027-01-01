package com.newleaf.app.android.victor.rewards.bindemail;

import android.content.Intent;
import com.newleaf.app.android.victor.base.BaseResp;
import defpackage.j2b;
import defpackage.lm0;
import defpackage.m55;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.rewards.bindemail.BindEmailV2Activity$initView$2$3$1", f = "BindEmailV2Activity.kt", i = {}, l = {108}, m = "invokeSuspend", n = {}, nl = {115}, s = {}, v = 2)
final class BindEmailV2Activity$initView$2$3$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $email;
    int label;
    final /* synthetic */ BindEmailV2Activity this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.rewards.bindemail.BindEmailV2Activity$initView$2$3$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/base/BaseResp;", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.newleaf.app.android.victor.rewards.bindemail.BindEmailV2Activity$initView$2$3$1$1", f = "BindEmailV2Activity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<BaseResp<Object>, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $email;
        int label;
        final /* synthetic */ BindEmailV2Activity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BindEmailV2Activity bindEmailV2Activity, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = bindEmailV2Activity;
            this.$email = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$email, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(BaseResp<Object> baseResp, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(baseResp, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String stringExtra;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            int i2 = BindEmailCodeActivity.G;
            BindEmailV2Activity bindEmailV2Activity = this.this$0;
            String str = this.$email;
            Intent intent = bindEmailV2Activity.getIntent();
            if (intent == null || (stringExtra = intent.getStringExtra("scene")) == null) {
                stringExtra = "reward";
            }
            str.getClass();
            Intent intent2 = new Intent(bindEmailV2Activity, (Class<?>) BindEmailCodeActivity.class);
            intent2.putExtra("email", str);
            intent2.putExtra("scene", stringExtra);
            bindEmailV2Activity.startActivity(intent2);
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BindEmailV2Activity$initView$2$3$1(BindEmailV2Activity bindEmailV2Activity, String str, Continuation<? super BindEmailV2Activity$initView$2$3$1> continuation) {
        super(2, continuation);
        this.this$0 = bindEmailV2Activity;
        this.$email = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BindEmailV2Activity$initView$2$3$1(this.this$0, this.$email, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((BindEmailV2Activity$initView$2$3$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            BindEmailV2Activity bindEmailV2Activity = this.this$0;
            int i3 = BindEmailV2Activity.G;
            lm0 lm0Var = (lm0) bindEmailV2Activity.D();
            String str = this.$email;
            str.getClass();
            j jVar = new j(new g(new h(new x39(new BindEmailV2ViewModel$sendEmailCode$1(str, lm0Var, null)), new BindEmailV2ViewModel$sendEmailCode$2(lm0Var, null)), new BindEmailV2ViewModel$sendEmailCode$3(lm0Var, null)), new BindEmailV2ViewModel$sendEmailCode$4(lm0Var, str, null));
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$email, null);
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
