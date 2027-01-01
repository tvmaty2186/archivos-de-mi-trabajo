package com.newleaf.app.android.victor.webReward;

import android.os.SystemClock;
import com.newleaf.app.android.victor.manager.k;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
import defpackage.um4;
import defpackage.ws1;
import defpackage.zy5;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)Ljava/lang/String;"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.webReward.WebJsFunctionHelper$process$36$1$switchHost$1", f = "WebJsFunctionHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class WebJsFunctionHelper$process$36$1$switchHost$1 extends SuspendLambda implements Function2<ws1, Continuation<? super String>, Object> {
    final /* synthetic */ SwitchHostParams $params;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebJsFunctionHelper$process$36$1$switchHost$1(SwitchHostParams switchHostParams, Continuation<? super WebJsFunctionHelper$process$36$1$switchHost$1> continuation) {
        super(2, continuation);
        this.$params = switchHostParams;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WebJsFunctionHelper$process$36$1$switchHost$1(this.$params, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super String> continuation) {
        return ((WebJsFunctionHelper$process$36$1$switchHost$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        AtomicLong atomicLong = c.a;
        String originalHost = this.$params.getOriginalHost();
        String error = this.$params.getError();
        if (error == null) {
            error = "";
        }
        String str = "https://d1k8g7qaebqd28.cloudfront.net/";
        try {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jElapsedRealtime - c.a.getAndSet(jElapsedRealtime) <= 15000) {
                zy5.a.f("switch_host", "frequently switch: ".concat(error));
                com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
                String str2 = originalHost == null ? "" : originalHost;
                String str3 = c.b;
                if (str3.length() == 0) {
                    str3 = originalHost;
                }
                String strValueOf = String.valueOf(str3);
                String strConcat = "frequently switch: ".concat(error);
                cVar.getClass();
                com.newleaf.app.android.victor.report.kissreport.c.M("request_failed", str2, strValueOf, strConcat);
                String str4 = c.b;
                return str4.length() == 0 ? originalHost : str4;
            }
            if (originalHost != null && originalHost.length() != 0) {
                um4 um4Var = new um4();
                um4Var.e(null, originalHost);
                String str5 = um4Var.b().d;
                um4 um4Var2 = new um4();
                um4Var2.e(null, "https://v-api.crazymaplestudios.com/");
                String str6 = um4Var2.b().d;
                um4 um4Var3 = new um4();
                um4Var3.e(null, "https://d1k8g7qaebqd28.cloudfront.net/");
                String str7 = um4Var3.b().d;
                k.k.getClass();
                if (!k.a()) {
                    zy5.a.f("switch_host", "disable switch: ".concat(error));
                    com.newleaf.app.android.victor.report.kissreport.c cVar2 = lt8.a;
                    String strConcat2 = "disable switch: ".concat(error);
                    cVar2.getClass();
                    com.newleaf.app.android.victor.report.kissreport.c.M("request_failed", str5, "", strConcat2);
                    return originalHost;
                }
                if (!Intrinsics.b(str5, str6) && !Intrinsics.b(str5, str7)) {
                    zy5.a.f("switch_host", "originalHost Incorrect: ".concat(error));
                    com.newleaf.app.android.victor.report.kissreport.c cVar3 = lt8.a;
                    String strConcat3 = "originalHost Incorrect: ".concat(error);
                    cVar3.getClass();
                    com.newleaf.app.android.victor.report.kissreport.c.M("request_failed", str5, "", strConcat3);
                    return originalHost;
                }
                if (Intrinsics.b(str5, str6)) {
                    zy5.a.f("switch_host", "originalHost: https://v-api.crazymaplestudios.com/,  switchHost: https://d1k8g7qaebqd28.cloudfront.net/");
                    lt8.a.getClass();
                    com.newleaf.app.android.victor.report.kissreport.c.M("host_switch", "https://v-api.crazymaplestudios.com/", "https://d1k8g7qaebqd28.cloudfront.net/", error);
                } else {
                    if (Intrinsics.b(str5, str7)) {
                        zy5.a.f("switch_host", "originalHost: https://d1k8g7qaebqd28.cloudfront.net/,  switchHost: https://v-api.crazymaplestudios.com/");
                        lt8.a.getClass();
                        com.newleaf.app.android.victor.report.kissreport.c.M("host_switch", "https://d1k8g7qaebqd28.cloudfront.net/", "https://v-api.crazymaplestudios.com/", error);
                    } else {
                        zy5.a.f("switch_host", "originalHost: " + originalHost + ",  switchHost: https://v-api.crazymaplestudios.com/");
                        lt8.a.getClass();
                        com.newleaf.app.android.victor.report.kissreport.c.M("host_switch", originalHost, "https://v-api.crazymaplestudios.com/", error);
                    }
                    str = "https://v-api.crazymaplestudios.com/";
                }
                c.b = str;
                return str;
            }
            zy5.a.f("switch_host", "originalHost isNullOrEmpty: ".concat(error));
            com.newleaf.app.android.victor.report.kissreport.c cVar4 = lt8.a;
            String str8 = originalHost == null ? "" : originalHost;
            String strConcat4 = "originalHost isNullOrEmpty: ".concat(error);
            cVar4.getClass();
            com.newleaf.app.android.victor.report.kissreport.c.M("request_failed", str8, "", strConcat4);
            return originalHost;
        } catch (Exception e) {
            zy5.a.e("switch_host", "exception: " + e);
            com.newleaf.app.android.victor.report.kissreport.c cVar5 = lt8.a;
            String str9 = originalHost != null ? originalHost : "";
            String str10 = c.b;
            if (str10.length() == 0) {
                str10 = originalHost;
            }
            cVar5.getClass();
            com.newleaf.app.android.victor.report.kissreport.c.M("request_failed", str9, String.valueOf(str10), "exception: " + e);
            String str11 = c.b;
            return str11.length() == 0 ? originalHost : str11;
        }
    }
}
