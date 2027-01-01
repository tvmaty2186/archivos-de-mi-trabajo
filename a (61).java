package io.ktor.client.plugins;

import defpackage.cz5;
import defpackage.j2b;
import defpackage.m96;
import defpackage.mm4;
import defpackage.nm4;
import defpackage.rq;
import defpackage.ti1;
import defpackage.v76;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import io.ktor.client.plugins.api.RequestHook;
import io.ktor.client.plugins.api.Send;
import io.ktor.client.plugins.api.SetupRequest;
import io.ktor.client.plugins.api.TransformResponseBodyHook;
import io.ktor.client.statement.HttpReceivePipeline;
import io.ktor.util.AttributeKey;
import io.ktor.utils.io.charsets.CharsetJVMKt;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class a implements Function1 {
    public final /* synthetic */ int a;

    public /* synthetic */ a(HttpClientConfig httpClientConfig) {
        this.a = 1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                ClientPluginBuilder clientPluginBuilder = (ClientPluginBuilder) obj;
                AttributeKey attributeKey = BodyProgressKt.a;
                clientPluginBuilder.getClass();
                clientPluginBuilder.a(AfterRenderHook.a, new BodyProgressKt$BodyProgress$1$1(null));
                clientPluginBuilder.a(AfterReceiveHook.a, new BodyProgressKt$BodyProgress$1$2(null));
                return Unit.a;
            case 1:
                HttpCallValidatorConfig httpCallValidatorConfig = (HttpCallValidatorConfig) obj;
                AttributeKey attributeKey2 = DefaultResponseValidationKt.a;
                httpCallValidatorConfig.getClass();
                httpCallValidatorConfig.c = false;
                httpCallValidatorConfig.a.add(new DefaultResponseValidationKt$addDefaultResponseValidation$1$1(null));
                return Unit.a;
            case 2:
                ClientPluginBuilder clientPluginBuilder2 = (ClientPluginBuilder) obj;
                AttributeKey attributeKey3 = DoubleReceivePluginKt.a;
                clientPluginBuilder2.getClass();
                HttpReceivePipeline httpReceivePipeline = clientPluginBuilder2.a.f3281h;
                HttpReceivePipeline.g.getClass();
                httpReceivePipeline.g(HttpReceivePipeline.f3295h, new DoubleReceivePluginKt$SaveBody$1$1(null));
                return Unit.a;
            case 3:
                ClientPluginBuilder clientPluginBuilder3 = (ClientPluginBuilder) obj;
                cz5 cz5Var = HttpCallValidatorKt.a;
                clientPluginBuilder3.getClass();
                HttpCallValidatorConfig httpCallValidatorConfig2 = (HttpCallValidatorConfig) clientPluginBuilder3.b;
                List listD0 = CollectionsKt.d0(httpCallValidatorConfig2.a);
                List listD1 = CollectionsKt.d0(httpCallValidatorConfig2.b);
                clientPluginBuilder3.a(SetupRequest.a, new HttpCallValidatorKt$HttpCallValidator$2$1(httpCallValidatorConfig2.c, null));
                clientPluginBuilder3.a(Send.a, new HttpCallValidatorKt$HttpCallValidator$2$2(listD0, null));
                clientPluginBuilder3.a(RequestError.a, new HttpCallValidatorKt$HttpCallValidator$2$3(listD1, null));
                clientPluginBuilder3.a(ReceiveError.a, new HttpCallValidatorKt$HttpCallValidator$2$4(listD1, null));
                return Unit.a;
            case 4:
                ClientPluginBuilder clientPluginBuilder4 = (ClientPluginBuilder) obj;
                cz5 cz5Var2 = HttpPlainTextKt.a;
                clientPluginBuilder4.getClass();
                HttpPlainTextConfig httpPlainTextConfig = (HttpPlainTextConfig) clientPluginBuilder4.b;
                List listI0 = CollectionsKt.i0(v76.s(httpPlainTextConfig.b), new Comparator() { // from class: io.ktor.client.plugins.HttpPlainTextKt$HttpPlainText$lambda$6$$inlined$sortedByDescending$1
                    @Override // java.util.Comparator
                    public final int compare(Object obj2, Object obj3) {
                        return ti1.b((Float) ((Pair) obj3).getSecond(), (Float) ((Pair) obj2).getSecond());
                    }
                });
                Charset charset = httpPlainTextConfig.c;
                LinkedHashSet linkedHashSet = httpPlainTextConfig.a;
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : linkedHashSet) {
                    if (!httpPlainTextConfig.b.containsKey((Charset) obj2)) {
                        arrayList.add(obj2);
                    }
                }
                List<Charset> listI1 = CollectionsKt.i0(arrayList, new Comparator() { // from class: io.ktor.client.plugins.HttpPlainTextKt$HttpPlainText$lambda$6$$inlined$sortedBy$1
                    @Override // java.util.Comparator
                    public final int compare(Object obj3, Object obj4) {
                        return ti1.b(CharsetJVMKt.b((Charset) obj3), CharsetJVMKt.b((Charset) obj4));
                    }
                });
                StringBuilder sb = new StringBuilder();
                for (Charset charset2 : listI1) {
                    if (sb.length() > 0) {
                        sb.append(",");
                    }
                    sb.append(CharsetJVMKt.b(charset2));
                }
                Iterator it = listI0.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        if (sb.length() == 0) {
                            sb.append(CharsetJVMKt.b(charset));
                        }
                        String string = sb.toString();
                        Charset charset3 = (Charset) CollectionsKt.firstOrNull(listI1);
                        if (charset3 == null) {
                            Pair pair = (Pair) CollectionsKt.firstOrNull(listI0);
                            charset3 = pair != null ? (Charset) pair.getFirst() : null;
                            if (charset3 == null) {
                                charset3 = Charsets.UTF_8;
                            }
                        }
                        clientPluginBuilder4.a(RenderRequestHook.a, new HttpPlainTextKt$HttpPlainText$2$1(string, charset3, null));
                        clientPluginBuilder4.a(TransformResponseBodyHook.a, new HttpPlainTextKt$HttpPlainText$2$2(charset, null));
                        return Unit.a;
                    }
                    Pair pair2 = (Pair) it.next();
                    Charset charset4 = (Charset) pair2.component1();
                    float fFloatValue = ((Number) pair2.component2()).floatValue();
                    if (sb.length() > 0) {
                        sb.append(",");
                    }
                    double d = fFloatValue;
                    if (0.0d > d || d > 1.0d) {
                        break;
                    }
                    sb.append(CharsetJVMKt.b(charset4) + ";q=" + (((double) m96.c(100.0f * fFloatValue)) / 100.0d));
                }
                j2b.h("Check failed.");
                return null;
            case 5:
                ClientPluginBuilder clientPluginBuilder5 = (ClientPluginBuilder) obj;
                Set set = HttpRedirectKt.a;
                clientPluginBuilder5.getClass();
                ((HttpRedirectConfig) clientPluginBuilder5.b).getClass();
                clientPluginBuilder5.a(Send.a, new HttpRedirectKt$HttpRedirect$2$1(true, false, clientPluginBuilder5, null));
                return Unit.a;
            case 6:
                ClientPluginBuilder clientPluginBuilder6 = (ClientPluginBuilder) obj;
                cz5 cz5Var3 = HttpRequestLifecycleKt.a;
                clientPluginBuilder6.getClass();
                clientPluginBuilder6.a(SetupRequestContext.a, new HttpRequestLifecycleKt$HttpRequestLifecycle$1$1(clientPluginBuilder6, null));
                return Unit.a;
            case 7:
                ClientPluginBuilder clientPluginBuilder7 = (ClientPluginBuilder) obj;
                cz5 cz5Var4 = HttpRequestRetryKt.a;
                clientPluginBuilder7.getClass();
                HttpRequestRetryConfig httpRequestRetryConfig = (HttpRequestRetryConfig) clientPluginBuilder7.b;
                rq rqVar = httpRequestRetryConfig.a;
                if (rqVar == null) {
                    Intrinsics.h("shouldRetry");
                    throw null;
                }
                mm4 mm4Var = httpRequestRetryConfig.b;
                if (mm4Var == null) {
                    Intrinsics.h("shouldRetryOnException");
                    throw null;
                }
                nm4 nm4Var = httpRequestRetryConfig.c;
                if (nm4Var == null) {
                    Intrinsics.h("delayMillis");
                    throw null;
                }
                clientPluginBuilder7.a(Send.a, new HttpRequestRetryKt$HttpRequestRetry$2$1(rqVar, mm4Var, httpRequestRetryConfig.f, nm4Var, httpRequestRetryConfig.e, clientPluginBuilder7, httpRequestRetryConfig.d, null));
                return Unit.a;
            case 8:
                ClientPluginBuilder clientPluginBuilder8 = (ClientPluginBuilder) obj;
                cz5 cz5Var5 = HttpTimeoutKt.a;
                clientPluginBuilder8.getClass();
                HttpTimeoutConfig httpTimeoutConfig = (HttpTimeoutConfig) clientPluginBuilder8.b;
                clientPluginBuilder8.a(Send.a, new HttpTimeoutKt$HttpTimeout$3$1(httpTimeoutConfig.a, httpTimeoutConfig.b, httpTimeoutConfig.c, null));
                return Unit.a;
            default:
                ClientPluginBuilder clientPluginBuilder9 = (ClientPluginBuilder) obj;
                cz5 cz5Var6 = UserAgentKt.a;
                clientPluginBuilder9.getClass();
                clientPluginBuilder9.a(RequestHook.a, new UserAgentKt$UserAgent$3$1(((UserAgentConfig) clientPluginBuilder9.b).a, null));
                return Unit.a;
        }
    }

    public /* synthetic */ a(int i2) {
        this.a = i2;
    }
}
