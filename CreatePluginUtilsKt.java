package io.ktor.client.plugins.api;

import defpackage.ba1;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class CreatePluginUtilsKt {
    public static final ClientPlugin a(String str, Function0 function0, Function1 function1) {
        function0.getClass();
        return new ClientPluginImpl(str, function0, function1);
    }

    public static final ClientPlugin b(String str, Function1 function1) {
        return new ClientPluginImpl(str, new ba1(23), function1);
    }
}
