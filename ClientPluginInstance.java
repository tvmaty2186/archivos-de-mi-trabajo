package io.ktor.client.plugins.api;

import defpackage.ba1;
import io.ktor.util.AttributeKey;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00060\u0003j\u0002`\u0004¨\u0006\u0005"}, d2 = {"Lio/ktor/client/plugins/api/ClientPluginInstance;", "", "PluginConfig", "Ljava/io/Closeable;", "Lio/ktor/utils/io/core/Closeable;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ClientPluginInstance<PluginConfig> implements Closeable {
    public final AttributeKey a;
    public final Object b;
    public final Function1 c;
    public Function0 d;

    public ClientPluginInstance(AttributeKey attributeKey, Object obj, Function1 function1) {
        attributeKey.getClass();
        obj.getClass();
        this.a = attributeKey;
        this.b = obj;
        this.c = function1;
        this.d = new ba1(1);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.d.invoke();
    }
}
