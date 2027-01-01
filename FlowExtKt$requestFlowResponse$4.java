package com.newleaf.app.android.victor.util.ext;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.gson.JsonSyntaxException;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.net.TimeOutException;
import com.newleaf.app.android.victor.net.exception.ApiException;
import defpackage.ir3;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.u44;
import java.io.FileNotFoundException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0004\b\u0000\u0010\u0000*\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lir3;", "Lcom/newleaf/app/android/victor/base/BaseResp;", "", "e", "", "<anonymous>", "(Lir3;Ljava/lang/Throwable;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.util.ext.FlowExtKt$requestFlowResponse$4", f = "FlowExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class FlowExtKt$requestFlowResponse$4 extends SuspendLambda implements u44 {
    final /* synthetic */ Function2<String, String, Unit> $errorBlock;
    /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FlowExtKt$requestFlowResponse$4(Function2<? super String, ? super String, Unit> function2, Continuation<? super FlowExtKt$requestFlowResponse$4> continuation) {
        super(3, continuation);
        this.$errorBlock = function2;
    }

    @Override // defpackage.u44
    public final Object invoke(ir3 ir3Var, Throwable th, Continuation<? super Unit> continuation) {
        FlowExtKt$requestFlowResponse$4 flowExtKt$requestFlowResponse$4 = new FlowExtKt$requestFlowResponse$4(this.$errorBlock, continuation);
        flowExtKt$requestFlowResponse$4.L$0 = th;
        return flowExtKt$requestFlowResponse$4.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Throwable th = (Throwable) this.L$0;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        th.printStackTrace();
        if ((th instanceof FileNotFoundException) || (th instanceof JsonSyntaxException)) {
            Function2<String, String, Unit> function2 = this.$errorBlock;
            if (function2 != null) {
                String strO = ji1.o(R.string.common_load_fail_data_error);
                strO.getClass();
                function2.invoke("-5", strO);
            }
        } else if (th instanceof TimeOutException) {
            Function2<String, String, Unit> function3 = this.$errorBlock;
            if (function3 != null) {
                String strO2 = ji1.o(R.string.network_exception_des);
                strO2.getClass();
                function3.invoke("-2", strO2);
            }
        } else {
            boolean z = th instanceof ApiException;
            Function2<String, String, Unit> function4 = this.$errorBlock;
            if (z) {
                if (function4 != null) {
                    ApiException apiException = (ApiException) th;
                    function4.invoke(String.valueOf(apiException.getErrCode()), apiException.getErrMsg());
                }
            } else if (function4 != null) {
                String message = th.getMessage();
                if (message == null) {
                    message = "";
                }
                function4.invoke("-6", message);
            }
        }
        return Unit.a;
    }
}
