package com.moloco.sdk.service_locator;

import io.ktor.client.HttpClient;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class j {
    public static final Lazy a = kotlin.a.b(new com.moloco.sdk.publisher.b(27));
    public static final Lazy b = kotlin.a.b(new com.moloco.sdk.publisher.b(28));
    public static final Lazy c = kotlin.a.b(new com.moloco.sdk.publisher.b(29));
    public static final Lazy d = kotlin.a.b(new i(0));

    public static HttpClient a() {
        return (HttpClient) a.getValue();
    }

    public static com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.f b() {
        return (com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.f) d.getValue();
    }
}
