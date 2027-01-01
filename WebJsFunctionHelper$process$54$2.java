package com.newleaf.app.android.victor.webReward;

import android.app.Application;
import com.crazymaple.common.base.AppConfig;
import defpackage.b46;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qc4;
import defpackage.ws1;
import defpackage.yg4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.webReward.WebJsFunctionHelper$process$54$2", f = "WebJsFunctionHelper.kt", i = {}, l = {1443}, m = "invokeSuspend", n = {}, nl = {1464}, s = {}, v = 2)
final class WebJsFunctionHelper$process$54$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<String, Unit> $callToWeb;
    final /* synthetic */ SaveImageParams $params;
    final /* synthetic */ WebProtocol $webProtocol;
    int label;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.webReward.WebJsFunctionHelper$process$54$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.webReward.WebJsFunctionHelper$process$54$2$1", f = "WebJsFunctionHelper.kt", i = {0}, l = {1445}, m = "invokeSuspend", n = {"context"}, nl = {1446}, s = {"L$0"}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ Function1<String, Unit> $callToWeb;
        final /* synthetic */ SaveImageParams $params;
        final /* synthetic */ WebProtocol $webProtocol;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AnonymousClass1(SaveImageParams saveImageParams, Function1<? super String, Unit> function1, WebProtocol webProtocol, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$params = saveImageParams;
            this.$callToWeb = function1;
            this.$webProtocol = webProtocol;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$params, this.$callToWeb, this.$webProtocol, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            AnonymousClass1 anonymousClass1;
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                kotlin.b.b(obj);
                Application application = AppConfig.INSTANCE.getApplication();
                String url = this.$params.getUrl();
                this.L$0 = SpillingKt.nullOutSpilledVariable(application);
                this.label = 1;
                anonymousClass1 = this;
                obj = a.a.a(application, url, ij6.l(System.currentTimeMillis(), "image_", ".jpg"), "CMS", anonymousClass1);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kotlin.b.b(obj);
                anonymousClass1 = this;
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            Function1<String, Unit> function1 = anonymousClass1.$callToWeb;
            WebProtocol webProtocol = anonymousClass1.$webProtocol;
            if (zBooleanValue) {
                String json = qc4.a.toJson(new NativeProtocol(webProtocol.getId(), 0, null, anonymousClass1.$webProtocol.getName(), null, 6, null));
                json.getClass();
                function1.invoke(json);
            } else {
                String json2 = qc4.a.toJson(new NativeProtocol(webProtocol.getId(), 2, "save image fail", anonymousClass1.$webProtocol.getName(), null));
                json2.getClass();
                function1.invoke(json2);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WebJsFunctionHelper$process$54$2(SaveImageParams saveImageParams, Function1<? super String, Unit> function1, WebProtocol webProtocol, Continuation<? super WebJsFunctionHelper$process$54$2> continuation) {
        super(2, continuation);
        this.$params = saveImageParams;
        this.$callToWeb = function1;
        this.$webProtocol = webProtocol;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WebJsFunctionHelper$process$54$2(this.$params, this.$callToWeb, this.$webProtocol, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((WebJsFunctionHelper$process$54$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            pa2 pa2Var = ow2.a;
            yg4 yg4Var = b46.a;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$params, this.$callToWeb, this.$webProtocol, null);
            this.label = 1;
            if (ki1.S(yg4Var, anonymousClass1, this) == coroutine_suspended) {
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
