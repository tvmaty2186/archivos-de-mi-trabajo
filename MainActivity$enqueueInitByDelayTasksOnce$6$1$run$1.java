package com.newleaf.app.android.victor;

import com.alibaba.netspeed.network.Diagnosis;
import com.aliyun.sls.android.core.SLSAndroid;
import com.aliyun.sls.android.core.configuration.Credentials;
import com.aliyun.sls.android.core.configuration.UserInfo;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.config.AppConstants;
import defpackage.aa4;
import defpackage.gx;
import defpackage.gx8;
import defpackage.j2b;
import defpackage.m55;
import defpackage.tt8;
import defpackage.ws1;
import defpackage.xxa;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.MainActivity$enqueueInitByDelayTasksOnce$6$1$run$1", f = "MainActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class MainActivity$enqueueInitByDelayTasksOnce$6$1$run$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;

    public MainActivity$enqueueInitByDelayTasksOnce$6$1$run$1(Continuation<? super MainActivity$enqueueInitByDelayTasksOnce$6$1$run$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivity$enqueueInitByDelayTasksOnce$6$1$run$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((MainActivity$enqueueInitByDelayTasksOnce$6$1$run$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        Credentials credentials = new Credentials();
        credentials.project = "project-v";
        Credentials.NetworkDiagnosisCredentials networkDiagnosisCredentials = credentials.getNetworkDiagnosisCredentials();
        credentials.endpoint = "https://ap-southeast-1.log.aliyuncs.com";
        networkDiagnosisCredentials.secretKey = "eyJhbGl5dW5fdWlkIjoiNTI3MDA4MDY1MjY5NjQyOSIsImlwYV9hcHBfaWQiOiJLazM1d1NpNkFEQ2tEVmhONFdrREF1Iiwic2VjX2tleSI6ImFhOTRmMmFhMjQ1YTU5MTA5YmMyNzQ2YTNhOWY5MWY2ODMyMjVmMjNjYTczM2UzNDkzNDk3YjE3MjVjZDhhZDM5ZGU3ZDBhMTkzODJjZGQ5YzY5ZjJkODUyZmQ3MGEwZjY5MDg5ODU1NmNjYWY4N2Q3MzI0MTI0NzNiOTM4NmNiIiwic2lnbiI6IjM3ZTBiNjIwYWVjNTllMDdlZWYwMDBlMGFmNWVlNjVkNWU5YmE4M2Y1YjE4ZDEyYTc0Njg1YWE0ZGY2YTNiYWVkYzNkYmI1NzUyY2M5YTZhZjFhNGEwMTMyNmYxMjg2MTY5YjQ2ZTJlNjA2NzBkNWRlZmQxZGIwZDkxNTYxMzAwIn0=";
        SLSAndroid.setLogLevel(6);
        AppConfig appConfig = AppConfig.INSTANCE;
        boolean zInitialize = SLSAndroid.initialize(appConfig.getApplication(), credentials, new gx8(6));
        aa4 aa4Var = tt8.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("ipa_sdk_init", Boolean.valueOf(zInitialize));
        Unit unit = Unit.a;
        aa4Var.m("m_performance_event", "ipa_sdk_init", linkedHashMap);
        Diagnosis.setBackgroundDetectionDisabled(true);
        SLSAndroid.registerCredentialsCallback(new gx8(7));
        SLSAndroid.setUtdid(appConfig.getApplication(), gx.g());
        UserInfo userInfo = new UserInfo();
        userInfo.uid = xxa.a.A();
        userInfo.channel = AppConstants.CHANNEL_ID;
        SLSAndroid.setUserInfo(userInfo);
        return Unit.a;
    }
}
