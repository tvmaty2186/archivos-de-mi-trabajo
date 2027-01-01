package com.crazymaple.im.core;

import com.crazymaple.im.token.CmImTokens;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\tJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/crazymaple/im/core/UserTokenCache;", "", "", "userKey", "Lcom/crazymaple/im/token/CmImTokens;", "tokens", "<init>", "(Ljava/lang/String;Lcom/crazymaple/im/token/CmImTokens;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/crazymaple/im/token/CmImTokens;", "copy", "(Ljava/lang/String;Lcom/crazymaple/im/token/CmImTokens;)Lcom/crazymaple/im/core/UserTokenCache;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getUserKey", "b", "Lcom/crazymaple/im/token/CmImTokens;", "getTokens", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
final /* data */ class UserTokenCache {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String userKey;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final CmImTokens tokens;

    public UserTokenCache(@NotNull String str, @NotNull CmImTokens cmImTokens) {
        str.getClass();
        cmImTokens.getClass();
        this.userKey = str;
        this.tokens = cmImTokens;
    }

    public static /* synthetic */ UserTokenCache copy$default(UserTokenCache userTokenCache, String str, CmImTokens cmImTokens, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = userTokenCache.userKey;
        }
        if ((i2 & 2) != 0) {
            cmImTokens = userTokenCache.tokens;
        }
        return userTokenCache.copy(str, cmImTokens);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getUserKey() {
        return this.userKey;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CmImTokens getTokens() {
        return this.tokens;
    }

    @NotNull
    public final UserTokenCache copy(@NotNull String userKey, @NotNull CmImTokens tokens) {
        userKey.getClass();
        tokens.getClass();
        return new UserTokenCache(userKey, tokens);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserTokenCache)) {
            return false;
        }
        UserTokenCache userTokenCache = (UserTokenCache) other;
        return Intrinsics.b(this.userKey, userTokenCache.userKey) && Intrinsics.b(this.tokens, userTokenCache.tokens);
    }

    @NotNull
    public final CmImTokens getTokens() {
        return this.tokens;
    }

    @NotNull
    public final String getUserKey() {
        return this.userKey;
    }

    public int hashCode() {
        return this.tokens.hashCode() + (this.userKey.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "UserTokenCache(userKey=" + this.userKey + ", tokens=" + this.tokens + ')';
    }
}
