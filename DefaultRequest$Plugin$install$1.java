package io.ktor.client.plugins;

import defpackage.cz5;
import defpackage.j2b;
import defpackage.js1;
import defpackage.m55;
import defpackage.u44;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HeadersImpl;
import io.ktor.http.HttpHeaders;
import io.ktor.http.ParametersBuilder;
import io.ktor.http.ParametersBuilderImpl;
import io.ktor.http.ParametersKt;
import io.ktor.http.QueryKt;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLBuilderKt;
import io.ktor.http.URLUtilsKt;
import io.ktor.http.Url;
import io.ktor.http.UrlDecodedParametersBuilder;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.StringValuesKt;
import io.ktor.util.pipeline.PipelineContext;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u0006\u0010\u0005\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/util/pipeline/PipelineContext;", "", "Lio/ktor/client/request/HttpRequestBuilder;", "it"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "io.ktor.client.plugins.DefaultRequest$Plugin$install$1", f = "DefaultRequest.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class DefaultRequest$Plugin$install$1 extends SuspendLambda implements u44 {
    final /* synthetic */ DefaultRequest $plugin;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultRequest$Plugin$install$1(DefaultRequest defaultRequest, Continuation<? super DefaultRequest$Plugin$install$1> continuation) {
        super(3, continuation);
        this.$plugin = defaultRequest;
    }

    @Override // defpackage.u44
    public final Object invoke(PipelineContext<Object, HttpRequestBuilder> pipelineContext, Object obj, Continuation<? super Unit> continuation) {
        DefaultRequest$Plugin$install$1 defaultRequest$Plugin$install$1 = new DefaultRequest$Plugin$install$1(this.$plugin, continuation);
        defaultRequest$Plugin$install$1.L$0 = pipelineContext;
        return defaultRequest$Plugin$install$1.invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Set setT0;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        Object obj2 = ((PipelineContext) this.L$0).a;
        String string = ((HttpRequestBuilder) obj2).a.toString();
        DefaultRequest.DefaultRequestBuilder defaultRequestBuilder = new DefaultRequest.DefaultRequestBuilder();
        DefaultRequest defaultRequest = this.$plugin;
        HttpRequestBuilder httpRequestBuilder = (HttpRequestBuilder) obj2;
        HeadersBuilder headersBuilder = httpRequestBuilder.c;
        HeadersBuilder headersBuilder2 = defaultRequestBuilder.a;
        StringValuesKt.a(headersBuilder2, headersBuilder);
        Map map = headersBuilder2.b;
        HeadersImpl headersImplK = headersBuilder2.k();
        defaultRequest.a.invoke(defaultRequestBuilder);
        for (Map.Entry entry : headersImplK.entries()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            List listA = headersBuilder2.a(str);
            if (listA == null) {
                headersBuilder2.c(list, str);
            } else if (!listA.equals(list)) {
                HttpHeaders.a.getClass();
                if (!str.equals(HttpHeaders.l)) {
                    map.remove(str);
                    headersBuilder2.c(list, str);
                    List list2 = listA;
                    List list3 = (List) map.get(str);
                    if (list3 == null || (setT0 = CollectionsKt.t0(list3)) == null) {
                        setT0 = EmptySet.INSTANCE;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj3 : list2) {
                        if (!setT0.contains((String) obj3)) {
                            arrayList.add(obj3);
                        }
                    }
                    headersBuilder2.c(arrayList, str);
                }
            }
        }
        Url urlB = defaultRequestBuilder.b.b();
        DefaultRequest.Plugin plugin = DefaultRequest.b;
        URLBuilder uRLBuilder = httpRequestBuilder.a;
        plugin.getClass();
        if (uRLBuilder.d == null) {
            uRLBuilder.d = urlB.getProtocolOrNull();
        }
        if (uRLBuilder.a.length() <= 0) {
            URLBuilder uRLBuilder2 = new URLBuilder(0);
            uRLBuilder2.d = urlB.getProtocolOrNull();
            String host = urlB.getHost();
            host.getClass();
            uRLBuilder2.a = host;
            uRLBuilder2.e(urlB.getPort());
            URLBuilderKt.d(uRLBuilder2, urlB.getEncodedPath());
            uRLBuilder2.e = urlB.getEncodedUser();
            uRLBuilder2.f = urlB.getEncodedPassword();
            ParametersBuilderImpl parametersBuilderImplA = ParametersKt.a();
            parametersBuilderImplA.e(QueryKt.b(urlB.getEncodedQuery()));
            uRLBuilder2.f3304i = parametersBuilderImplA;
            uRLBuilder2.j = new UrlDecodedParametersBuilder(parametersBuilderImplA);
            String encodedFragment = urlB.getEncodedFragment();
            encodedFragment.getClass();
            uRLBuilder2.g = encodedFragment;
            uRLBuilder2.b = urlB.getTrailingQuery();
            uRLBuilder2.d = uRLBuilder.d;
            int i2 = uRLBuilder.c;
            if (i2 != 0) {
                uRLBuilder2.e(i2);
            }
            List listBuild = uRLBuilder2.f3303h;
            List list4 = uRLBuilder.f3303h;
            if (!list4.isEmpty()) {
                if (listBuild.isEmpty() || ((CharSequence) CollectionsKt.P(list4)).length() == 0) {
                    listBuild = list4;
                } else {
                    ListBuilder listBuilder = new ListBuilder((list4.size() + listBuild.size()) - 1);
                    int size = listBuild.size() - 1;
                    for (int i3 = 0; i3 < size; i3++) {
                        listBuilder.add(listBuild.get(i3));
                    }
                    listBuilder.addAll(list4);
                    listBuild = listBuilder.build();
                }
            }
            uRLBuilder2.d(listBuild);
            if (uRLBuilder.g.length() > 0) {
                String str2 = uRLBuilder.g;
                str2.getClass();
                uRLBuilder2.g = str2;
            }
            ParametersBuilderImpl parametersBuilderImplA2 = ParametersKt.a();
            StringValuesKt.a(parametersBuilderImplA2, uRLBuilder2.f3304i);
            ParametersBuilder parametersBuilder = uRLBuilder.f3304i;
            parametersBuilder.getClass();
            uRLBuilder2.f3304i = parametersBuilder;
            uRLBuilder2.j = new UrlDecodedParametersBuilder(parametersBuilder);
            for (Map.Entry entry2 : parametersBuilderImplA2.entries()) {
                String str3 = (String) entry2.getKey();
                List list5 = (List) entry2.getValue();
                if (!uRLBuilder2.f3304i.contains(str3)) {
                    uRLBuilder2.f3304i.c(list5, str3);
                }
            }
            URLUtilsKt.b(uRLBuilder, uRLBuilder2);
        }
        Attributes attributes = defaultRequestBuilder.c;
        for (AttributeKey attributeKey : attributes.b()) {
            if (!httpRequestBuilder.f.d(attributeKey)) {
                httpRequestBuilder.f.a(attributeKey, attributes.f(attributeKey));
            }
        }
        httpRequestBuilder.c.clear();
        httpRequestBuilder.c.e(headersBuilder2.k());
        cz5 cz5Var = DefaultRequestKt.a;
        StringBuilder sbO = js1.o("Applied DefaultRequest to ", string, ". New url: ");
        sbO.append(httpRequestBuilder.a);
        cz5Var.trace(sbO.toString());
        return Unit.a;
    }
}
