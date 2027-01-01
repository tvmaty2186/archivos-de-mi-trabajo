package io.ktor.client.plugins.observer;

import io.ktor.client.plugins.api.ClientPlugin;
import io.ktor.client.plugins.api.ClientPluginBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class a implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ClientPluginBuilder clientPluginBuilder = (ClientPluginBuilder) obj;
        ClientPlugin clientPlugin = ResponseObserverKt.a;
        clientPluginBuilder.getClass();
        clientPluginBuilder.a(AfterReceiveHook.a, new ResponseObserverKt$ResponseObserver$2$1(null, clientPluginBuilder, ((ResponseObserverConfig) clientPluginBuilder.b).a, null));
        return Unit.a;
    }
}
