package com.newleaf.app.android.victor.webReward;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.tapjoy.TJAdUnitConstants;
import defpackage.b46;
import defpackage.c94;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qc4;
import defpackage.ws1;
import defpackage.yg4;
import java.lang.reflect.Type;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.webReward.WebJsFunctionHelper$process$36$1", f = "WebJsFunctionHelper.kt", i = {0}, l = {975}, m = "invokeSuspend", n = {TJAdUnitConstants.String.BEACON_PARAMS}, nl = {978}, s = {"L$0"}, v = 2)
final class WebJsFunctionHelper$process$36$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<String, Unit> $callToWeb;
    final /* synthetic */ JsonObject $it;
    final /* synthetic */ WebProtocol $webProtocol;
    Object L$0;
    int label;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002¸\u0006\u0000"}, d2 = {"pc4", "Lcom/google/gson/reflect/TypeToken;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class a extends TypeToken<SwitchHostParams> {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public WebJsFunctionHelper$process$36$1(JsonObject jsonObject, Function1<? super String, Unit> function1, WebProtocol webProtocol, Continuation<? super WebJsFunctionHelper$process$36$1> continuation) {
        super(2, continuation);
        this.$it = jsonObject;
        this.$callToWeb = function1;
        this.$webProtocol = webProtocol;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WebJsFunctionHelper$process$36$1(this.$it, this.$callToWeb, this.$webProtocol, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((WebJsFunctionHelper$process$36$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            Gson gson = qc4.a;
            String strH = c94.H(this.$it);
            Type type = new a().getType();
            type.getClass();
            SwitchHostParams switchHostParams = (SwitchHostParams) gson.fromJson(strH, type);
            pa2 pa2Var = ow2.a;
            yg4 yg4Var = b46.a;
            WebJsFunctionHelper$process$36$1$switchHost$1 webJsFunctionHelper$process$36$1$switchHost$1 = new WebJsFunctionHelper$process$36$1$switchHost$1(switchHostParams, null);
            this.L$0 = SpillingKt.nullOutSpilledVariable(switchHostParams);
            this.label = 1;
            obj = ki1.S(yg4Var, webJsFunctionHelper$process$36$1$switchHost$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        Function1<String, Unit> function1 = this.$callToWeb;
        String json = qc4.a.toJson(new NativeProtocol(this.$webProtocol.getId(), 0, null, this.$webProtocol.getName(), new SwitchHostData((String) obj), 6, null));
        json.getClass();
        function1.invoke(json);
        return Unit.a;
    }
}
