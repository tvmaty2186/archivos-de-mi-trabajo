package com.moloco.sdk.internal.http;

import android.os.Build;
import com.moloco.sdk.acm.http.b;
import com.moloco.sdk.internal.services.a0;
import com.moloco.sdk.internal.services.r;
import com.moloco.sdk.publisher.Moloco;
import defpackage.b73;
import defpackage.cz5;
import defpackage.op0;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.plugins.DefaultRequest;
import io.ktor.client.plugins.DefaultRequestKt;
import io.ktor.client.plugins.HttpRequestRetryKt;
import io.ktor.client.plugins.HttpTimeoutKt;
import io.ktor.client.plugins.UserAgentKt;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.http.HeadersBuilder;
import io.ktor.util.AttributeKey;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ r b;
    public final /* synthetic */ a0 c;

    public /* synthetic */ a(r rVar, a0 a0Var, int i2) {
        this.a = i2;
        this.b = rVar;
        this.c = a0Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        a0 a0Var = this.c;
        r rVar = this.b;
        switch (i2) {
            case 0:
                HttpClientConfig httpClientConfig = (HttpClientConfig) obj;
                httpClientConfig.getClass();
                int i3 = 1;
                httpClientConfig.a(UserAgentKt.b, new b(i3));
                httpClientConfig.a(HttpTimeoutKt.b, new b73(24));
                httpClientConfig.a(HttpRequestRetryKt.c, new b73(24));
                a aVar = new a(rVar, a0Var, i3);
                cz5 cz5Var = DefaultRequestKt.a;
                httpClientConfig.a(DefaultRequest.b, new op0(aVar, 25));
                break;
            case 1:
                DefaultRequest.DefaultRequestBuilder defaultRequestBuilder = (DefaultRequest.DefaultRequestBuilder) obj;
                defaultRequestBuilder.getClass();
                a aVar2 = new a(rVar, a0Var, 2);
                AttributeKey attributeKey = HttpRequestKt.a;
                aVar2.invoke(defaultRequestBuilder.getA());
                break;
            default:
                HeadersBuilder headersBuilder = (HeadersBuilder) obj;
                headersBuilder.getClass();
                headersBuilder.d("X-Moloco-App-Info", "AppBundle/" + rVar.a + "; AppVersion/" + rVar.b + "; AppKey/" + Moloco.INSTANCE.getAppKey$moloco_sdk_release() + ';');
                headersBuilder.d("X-Moloco-Device-Info", "make/" + a0Var.a + "; model/" + a0Var.b + "; hwv/" + a0Var.c + "; osv/" + Build.VERSION.RELEASE + "; OS/Android;");
                headersBuilder.d("X-Moloco-SDK-Info", "SdkVersion/4.11.1");
                break;
        }
        return Unit.a;
    }
}
