package io.ktor.client.plugins.api;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/client/plugins/api/HookHandler;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HookHandler<T> {
    public final ClientHook a;
    public final SuspendLambda b;

    public HookHandler(ClientHook clientHook, SuspendLambda suspendLambda) {
        clientHook.getClass();
        this.a = clientHook;
        this.b = suspendLambda;
    }
}
