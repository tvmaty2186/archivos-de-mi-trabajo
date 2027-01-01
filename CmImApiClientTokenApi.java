package com.crazymaple.im.core;

import com.crazymaple.im.callback.ResultCallback;
import com.crazymaple.im.client.CmImApiClient;
import com.crazymaple.im.token.CmImTokens;
import java.io.IOException;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/crazymaple/im/core/CmImApiClientTokenApi;", "Lcom/crazymaple/im/core/CmImTokenApi;", "Lcom/crazymaple/im/client/CmImApiClient;", "apiClient", "<init>", "(Lcom/crazymaple/im/client/CmImApiClient;)V", "Lcom/crazymaple/im/callback/ResultCallback;", "Lcom/crazymaple/im/token/CmImTokens;", "callback", "", "requestUserToken", "(Lcom/crazymaple/im/callback/ResultCallback;)V", "", "sessionToken", "refreshToken", "(Ljava/lang/String;Lcom/crazymaple/im/callback/ResultCallback;)V", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
final class CmImApiClientTokenApi implements CmImTokenApi {
    public final CmImApiClient a;

    public CmImApiClientTokenApi(@NotNull CmImApiClient cmImApiClient) {
        cmImApiClient.getClass();
        this.a = cmImApiClient;
    }

    @Override // com.crazymaple.im.core.CmImTokenApi
    public void refreshToken(@NotNull String sessionToken, @NotNull final ResultCallback<CmImTokens> callback) {
        sessionToken.getClass();
        callback.getClass();
        this.a.refreshToken(sessionToken, new CmImApiClient.ApiCallback<CmImTokens>() { // from class: com.crazymaple.im.core.CmImApiClientTokenApi.refreshToken.1
            @Override // com.crazymaple.im.client.CmImApiClient.ApiCallback
            public void onError(@Nullable Throwable error) {
                if (error == null) {
                    error = new IOException("token refresh failed");
                }
                callback.onFail(error);
            }

            @Override // com.crazymaple.im.client.CmImApiClient.ApiCallback
            public void onSuccess(@Nullable CmImTokens value) {
                ResultCallback resultCallback = callback;
                if (value == null) {
                    resultCallback.onFail(new IOException("missing token data"));
                } else {
                    resultCallback.onSuccess(value);
                }
            }
        });
    }

    @Override // com.crazymaple.im.core.CmImTokenApi
    public void requestUserToken(@NotNull final ResultCallback<CmImTokens> callback) {
        callback.getClass();
        this.a.requestUserToken(new CmImApiClient.ApiCallback<CmImTokens>() { // from class: com.crazymaple.im.core.CmImApiClientTokenApi.requestUserToken.1
            @Override // com.crazymaple.im.client.CmImApiClient.ApiCallback
            public void onError(@Nullable Throwable error) {
                if (error == null) {
                    error = new IOException("token request failed");
                }
                callback.onFail(error);
            }

            @Override // com.crazymaple.im.client.CmImApiClient.ApiCallback
            public void onSuccess(@Nullable CmImTokens value) {
                ResultCallback resultCallback = callback;
                if (value == null) {
                    resultCallback.onFail(new IOException("missing token data"));
                } else {
                    resultCallback.onSuccess(value);
                }
            }
        });
    }
}
