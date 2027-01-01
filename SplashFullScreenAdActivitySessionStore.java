package com.cms.ad.sdk.splashfullscreen;

import com.cms.ad.sdk.util.UniqueIdGenerator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0007J\u0010\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u0006J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\u0006R\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/cms/ad/sdk/splashfullscreen/SplashFullScreenAdActivitySessionStore;", "", "<init>", "()V", "sessionMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lcom/cms/ad/sdk/splashfullscreen/SplashFullScreenAdActivityAd;", "register", "ad", "get", "sessionId", "remove", "", "cms-ad-sdk_release"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class SplashFullScreenAdActivitySessionStore {

    @NotNull
    public static final SplashFullScreenAdActivitySessionStore INSTANCE = new SplashFullScreenAdActivitySessionStore();

    @NotNull
    private static final ConcurrentHashMap<String, SplashFullScreenAdActivityAd> sessionMap = new ConcurrentHashMap<>();

    private SplashFullScreenAdActivitySessionStore() {
    }

    @Nullable
    public final SplashFullScreenAdActivityAd get(@NotNull String sessionId) {
        sessionId.getClass();
        return sessionMap.get(sessionId);
    }

    @NotNull
    public final String register(@NotNull SplashFullScreenAdActivityAd ad) {
        ad.getClass();
        String strGenerateIdWithPrefix$default = UniqueIdGenerator.generateIdWithPrefix$default(UniqueIdGenerator.INSTANCE, "splash_full_screen_host", false, 2, null);
        sessionMap.put(strGenerateIdWithPrefix$default, ad);
        return strGenerateIdWithPrefix$default;
    }

    public final void remove(@NotNull String sessionId) {
        sessionId.getClass();
        sessionMap.remove(sessionId);
    }
}
