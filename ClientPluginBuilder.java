package io.ktor.client.plugins.api;

import defpackage.ba1;
import io.ktor.client.HttpClient;
import io.ktor.util.AttributeKey;
import io.ktor.utils.io.KtorDsl;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@KtorDsl
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001¨\u0006\u0003"}, d2 = {"Lio/ktor/client/plugins/api/ClientPluginBuilder;", "", "PluginConfig", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ClientPluginBuilder<PluginConfig> {
    public final HttpClient a;
    public final Object b;
    public final ArrayList c;
    public final ba1 d;

    public ClientPluginBuilder(AttributeKey attributeKey, HttpClient httpClient, Object obj) {
        attributeKey.getClass();
        httpClient.getClass();
        obj.getClass();
        this.a = httpClient;
        this.b = obj;
        this.c = new ArrayList();
        this.d = new ba1(0);
    }

    public final void a(ClientHook clientHook, SuspendLambda suspendLambda) {
        clientHook.getClass();
        this.c.add(new HookHandler(clientHook, suspendLambda));
    }
}
