package com.newleaf.app.android.victor.login.email;

import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import defpackage.b46;
import defpackage.bm0;
import defpackage.bs3;
import defpackage.gr3;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ow2;
import defpackage.p7;
import defpackage.pa2;
import defpackage.ws1;
import defpackage.x39;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.g;
import kotlinx.coroutines.flow.h;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.login.email.EmailCodeVerifyActivity$startCountdown$1", f = "EmailCodeVerifyActivity.kt", i = {0}, l = {352}, m = "invokeSuspend", n = {"duration"}, nl = {353}, s = {"I$0"}, v = 2)
final class EmailCodeVerifyActivity$startCountdown$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int I$0;
    int label;
    final /* synthetic */ EmailCodeVerifyActivity this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.login.email.EmailCodeVerifyActivity$startCountdown$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.newleaf.app.android.victor.login.email.EmailCodeVerifyActivity$startCountdown$1$2", f = "EmailCodeVerifyActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ EmailCodeVerifyActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(EmailCodeVerifyActivity emailCodeVerifyActivity, Continuation<? super AnonymousClass2> continuation) {
            super(1, continuation);
            this.this$0 = emailCodeVerifyActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return new AnonymousClass2(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            EmailCodeVerifyActivity emailCodeVerifyActivity = this.this$0;
            int i2 = EmailCodeVerifyActivity.F;
            TextView textView = ((p7) emailCodeVerifyActivity.C()).u;
            textView.getClass();
            textView.setVisibility(8);
            TextView textView2 = ((p7) this.this$0.C()).w;
            textView2.getClass();
            textView2.setVisibility(0);
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmailCodeVerifyActivity$startCountdown$1(EmailCodeVerifyActivity emailCodeVerifyActivity, Continuation<? super EmailCodeVerifyActivity$startCountdown$1> continuation) {
        super(2, continuation);
        this.this$0 = emailCodeVerifyActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EmailCodeVerifyActivity$startCountdown$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((EmailCodeVerifyActivity$startCountdown$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            EmailCodeVerifyActivity emailCodeVerifyActivity = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(emailCodeVerifyActivity, null);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, null);
            int i3 = EmailCodeVerifyActivity.F;
            emailCodeVerifyActivity.getClass();
            bm0 bm0Var = new bm0(new g(new h(new bs3(new x39(new EmailCodeVerifyActivity$countdown$1(60, 1, null)), new EmailCodeVerifyActivity$countdown$2(1, null), 1), new EmailCodeVerifyActivity$countdown$3(60, null)), new EmailCodeVerifyActivity$countdown$4(anonymousClass2, null)), anonymousClass1, 2);
            pa2 pa2Var = ow2.a;
            gr3 gr3VarN = kotlinx.coroutines.flow.e.n(bm0Var, b46.a);
            this.I$0 = 60;
            this.label = 1;
            if (kotlinx.coroutines.flow.e.e(gr3VarN, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.login.email.EmailCodeVerifyActivity$startCountdown$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "value", ""}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.newleaf.app.android.victor.login.email.EmailCodeVerifyActivity$startCountdown$1$1", f = "EmailCodeVerifyActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<Integer, Continuation<? super Unit>, Object> {
        /* synthetic */ int I$0;
        int label;
        final /* synthetic */ EmailCodeVerifyActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(EmailCodeVerifyActivity emailCodeVerifyActivity, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = emailCodeVerifyActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
            anonymousClass1.I$0 = ((Number) obj).intValue();
            return anonymousClass1;
        }

        public final Object invoke(int i2, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(Integer.valueOf(i2), continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i2 = this.I$0;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            EmailCodeVerifyActivity emailCodeVerifyActivity = this.this$0;
            int i3 = EmailCodeVerifyActivity.F;
            TextView textView = ((p7) emailCodeVerifyActivity.C()).u;
            textView.getClass();
            textView.setVisibility(0);
            TextView textView2 = ((p7) this.this$0.C()).w;
            textView2.getClass();
            textView2.setVisibility(8);
            TextView textView3 = ((p7) this.this$0.C()).u;
            String string = this.this$0.getString(R.string.email_code_countdown);
            string.getClass();
            textView3.setText(String.format(string, Arrays.copyOf(new Object[]{String.valueOf(i2)}, 1)));
            return Unit.a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Number) obj).intValue(), (Continuation<? super Unit>) obj2);
        }
    }
}
