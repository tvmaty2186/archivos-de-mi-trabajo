package io.ktor.client.plugins.api;

import defpackage.bma;
import defpackage.c81;
import defpackage.ema;
import defpackage.wq8;
import io.ktor.client.HttpClient;
import io.ktor.util.AttributeKey;
import io.ktor.util.reflect.TypeInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.KVariance;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/client/plugins/api/ClientPluginImpl;", "", "PluginConfigT", "Lio/ktor/client/plugins/api/ClientPlugin;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class ClientPluginImpl<PluginConfigT> implements ClientPlugin<PluginConfigT> {
    public final Function0 a;
    public final Function1 b;
    public final AttributeKey c;

    public ClientPluginImpl(String str, Function0 function0, Function1 function1) {
        function0.getClass();
        this.a = function0;
        this.b = function1;
        c81 c81VarA = wq8.a(ClientPluginInstance.class);
        ema emaVarD = null;
        try {
            KTypeProjection.Companion companion = KTypeProjection.INSTANCE;
            c81 c81VarA2 = wq8.a(ClientPluginImpl.class);
            KVariance kVariance = KVariance.INVARIANT;
            wq8.a.getClass();
            bma bmaVar = new bma(c81VarA2, kVariance);
            List listSingletonList = Collections.singletonList(wq8.c(Object.class));
            listSingletonList.getClass();
            if (bmaVar.c != null) {
                throw new IllegalStateException(("Upper bounds of type parameter '" + bmaVar + "' have already been initialized.").toString());
            }
            bmaVar.c = listSingletonList;
            List list = Collections.EMPTY_LIST;
            list.getClass();
            emaVarD = wq8.d(ClientPluginInstance.class, companion.invariant(new ema(bmaVar, list, null, 0)));
            this.c = new AttributeKey(str, new TypeInfo(c81VarA, emaVarD));
        } catch (Throwable unused) {
        }
    }

    @Override // io.ktor.client.plugins.HttpClientPlugin
    public final Object a(Function1 function1) {
        Object objInvoke = this.a.invoke();
        function1.invoke(objInvoke);
        return new ClientPluginInstance(this.c, objInvoke, this.b);
    }

    @Override // io.ktor.client.plugins.HttpClientPlugin
    public final void b(Object obj, HttpClient httpClient) {
        ClientPluginInstance clientPluginInstance = (ClientPluginInstance) obj;
        clientPluginInstance.getClass();
        httpClient.getClass();
        ClientPluginBuilder clientPluginBuilder = new ClientPluginBuilder(clientPluginInstance.a, httpClient, clientPluginInstance.b);
        clientPluginInstance.c.invoke(clientPluginBuilder);
        clientPluginInstance.d = clientPluginBuilder.d;
        ArrayList arrayList = clientPluginBuilder.c;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            HookHandler hookHandler = (HookHandler) obj2;
            hookHandler.getClass();
            hookHandler.a.a(httpClient, hookHandler.b);
        }
    }

    @Override // io.ktor.client.plugins.HttpClientPlugin
    /* JADX INFO: renamed from: getKey, reason: from getter */
    public final AttributeKey getC() {
        return this.c;
    }
}
