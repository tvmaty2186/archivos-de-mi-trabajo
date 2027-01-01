package com.crazymaple.im.core;

import com.crazymaple.im.callback.ResultCallback;
import com.crazymaple.im.token.CmImTokens;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&J\u0016\u0010\t\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H&¨\u0006\n"}, d2 = {"Lcom/crazymaple/im/core/CmImTokenApi;", "", "refreshToken", "", "sessionToken", "", "callback", "Lcom/crazymaple/im/callback/ResultCallback;", "Lcom/crazymaple/im/token/CmImTokens;", "requestUserToken", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface CmImTokenApi {
    void refreshToken(@NotNull String sessionToken, @NotNull ResultCallback<CmImTokens> callback);

    void requestUserToken(@NotNull ResultCallback<CmImTokens> callback);
}
