package io.ktor.client.plugins.cookies;

import io.ktor.http.Cookie;
import io.ktor.http.Url;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/cookies/ConstantCookiesStorage;", "Lio/ktor/client/plugins/cookies/CookiesStorage;", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConstantCookiesStorage implements CookiesStorage {
    @Override // io.ktor.client.plugins.cookies.CookiesStorage
    public final Object D(Url url, Cookie cookie, ContinuationImpl continuationImpl) {
        return Unit.a;
    }

    @Override // io.ktor.client.plugins.cookies.CookiesStorage
    public final Object R(Url url, Continuation continuation) {
        new ArrayList();
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
