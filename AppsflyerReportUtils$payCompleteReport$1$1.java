package com.newleaf.app.android.victor.report.kissreport;

import com.applovin.sdk.AppLovinEventParameters;
import com.appsflyer.AFInAppEventParameterName;
import com.appsflyer.AFInAppEventType;
import com.appsflyer.AppsFlyerLib;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.config.AppConstants;
import defpackage.j2b;
import defpackage.m55;
import defpackage.qc4;
import defpackage.ws1;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.report.kissreport.AppsflyerReportUtils$payCompleteReport$1$1", f = "AppsflyerReportUtils.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class AppsflyerReportUtils$payCompleteReport$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $gid;
    final /* synthetic */ double $price;
    final /* synthetic */ String $sku;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppsflyerReportUtils$payCompleteReport$1$1(double d, String str, String str2, Continuation<? super AppsflyerReportUtils$payCompleteReport$1$1> continuation) {
        super(2, continuation);
        this.$price = d;
        this.$sku = str;
        this.$gid = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppsflyerReportUtils$payCompleteReport$1$1(this.$price, this.$sku, this.$gid, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((AppsflyerReportUtils$payCompleteReport$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        String str = new DecimalFormat("#.00", new DecimalFormatSymbols(Locale.US)).format(this.$price);
        str.getClass();
        float f = Float.parseFloat(str);
        HashMap map = new HashMap();
        map.put(AFInAppEventParameterName.REVENUE, Boxing.boxFloat(f));
        map.put(AppLovinEventParameters.PRODUCT_IDENTIFIER, this.$sku);
        map.put(AFInAppEventParameterName.CONTENT_ID, this.$gid);
        map.put(AFInAppEventParameterName.CURRENCY, AppConstants.CURRENCY_TYPE);
        AppsFlyerLib.getInstance().logEvent(AppConfig.INSTANCE.getApplication(), AFInAppEventType.PURCHASE, map);
        qc4.a.toJson(map);
        return Unit.a;
    }
}
