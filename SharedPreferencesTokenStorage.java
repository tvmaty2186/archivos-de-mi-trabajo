package com.crazymaple.im.core;

import com.crazymaple.im.token.CmImTokenStore;
import com.crazymaple.im.token.CmImTokens;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/crazymaple/im/core/SharedPreferencesTokenStorage;", "Lcom/crazymaple/im/core/CmImTokenStorage;", "Lcom/crazymaple/im/token/CmImTokenStore;", "tokenStore", "<init>", "(Lcom/crazymaple/im/token/CmImTokenStore;)V", "", "userKey", "Lcom/crazymaple/im/token/CmImTokens;", "tokens", "", "save", "(Ljava/lang/String;Lcom/crazymaple/im/token/CmImTokens;)V", "load", "(Ljava/lang/String;)Lcom/crazymaple/im/token/CmImTokens;", "clear", "(Ljava/lang/String;)V", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
final class SharedPreferencesTokenStorage implements CmImTokenStorage {
    public final CmImTokenStore a;

    public SharedPreferencesTokenStorage(@NotNull CmImTokenStore cmImTokenStore) {
        cmImTokenStore.getClass();
        this.a = cmImTokenStore;
    }

    @Override // com.crazymaple.im.core.CmImTokenStorage
    public void clear(@NotNull String userKey) {
        userKey.getClass();
        this.a.clear(userKey);
    }

    @Override // com.crazymaple.im.core.CmImTokenStorage
    @Nullable
    public CmImTokens load(@NotNull String userKey) {
        userKey.getClass();
        return this.a.load(userKey);
    }

    @Override // com.crazymaple.im.core.CmImTokenStorage
    public void save(@NotNull String userKey, @NotNull CmImTokens tokens) {
        userKey.getClass();
        tokens.getClass();
        this.a.save(userKey, tokens);
    }
}
