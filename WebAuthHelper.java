package com.tiktok.open.sdk.auth.webauth;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.tiktok.open.sdk.auth.AuthRequest;
import com.tiktok.open.sdk.auth.AuthResponse;
import com.tiktok.open.sdk.auth.constants.Constants;
import com.tiktok.open.sdk.auth.constants.Keys;
import com.tiktok.open.sdk.auth.utils.PKCEUtils;
import com.tiktok.open.sdk.core.utils.SignatureUtils;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0004J\u001a\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/tiktok/open/sdk/auth/webauth/WebAuthHelper;", "", "()V", "DEVICE_ANDROID", "", "composeLoadUrl", "context", "Landroid/content/Context;", "authRequest", "Lcom/tiktok/open/sdk/auth/AuthRequest;", HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, "parseRedirectUriToAuthResponse", "Lcom/tiktok/open/sdk/auth/AuthResponse;", "uri", "Landroid/net/Uri;", HandleInvocationsFromAdViewer.KEY_EXTRAS, "Landroid/os/Bundle;", "tiktok-open-sdk-auth_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class WebAuthHelper {

    @NotNull
    private static final String DEVICE_ANDROID = "android";

    @NotNull
    public static final WebAuthHelper INSTANCE = new WebAuthHelper();

    private WebAuthHelper() {
    }

    public static /* synthetic */ AuthResponse parseRedirectUriToAuthResponse$default(WebAuthHelper webAuthHelper, Uri uri, Bundle bundle, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            bundle = null;
        }
        return webAuthHelper.parseRedirectUriToAuthResponse(uri, bundle);
    }

    @NotNull
    public final String composeLoadUrl(@NotNull Context context, @NotNull AuthRequest authRequest, @NotNull String packageName) throws NoSuchAlgorithmException {
        context.getClass();
        authRequest.getClass();
        packageName.getClass();
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("https").authority(Constants.WEB_AUTH_HOST).path(Constants.WEB_AUTH_ENDPOINT).appendQueryParameter(Keys.WebAuth.QUERY_RESPONSE_TYPE, "code").appendQueryParameter(Keys.WebAuth.QUERY_SDK_NAME, "tiktok_sdk_auth").appendQueryParameter(Keys.WebAuth.QUERY_PLATFORM, "android");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = packageName.getBytes(Charsets.UTF_8);
        bytes.getClass();
        byte[] bArrDigest = messageDigest.digest(bytes);
        bArrDigest.getClass();
        String str = "";
        for (byte b : bArrDigest) {
            str = str + ((Object) String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1)));
        }
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter(Keys.WebAuth.QUERY_APP_IDENTITY, str).appendQueryParameter(Keys.WebAuth.QUERY_CERTIFICATE, SignatureUtils.INSTANCE.getCallerSHA256Certificates(context, packageName));
        builderAppendQueryParameter2.appendQueryParameter(Keys.WebAuth.QUERY_REDIRECT_URI, authRequest.getRedirectUri());
        builderAppendQueryParameter2.appendQueryParameter(Keys.WebAuth.QUERY_CLIENT_KEY, authRequest.getClientKey());
        String state = authRequest.getState();
        if (state != null) {
            builderAppendQueryParameter2.appendQueryParameter("state", state);
        }
        builderAppendQueryParameter2.appendQueryParameter(Keys.WebAuth.QUERY_SCOPE, authRequest.getScope());
        builderAppendQueryParameter2.appendQueryParameter(Keys.WebAuth.QUERY_CODE_CHALLENGE, PKCEUtils.INSTANCE.generateCodeChallenge$tiktok_open_sdk_auth_release(authRequest.getCodeVerifier()));
        String language = authRequest.getLanguage();
        if (language != null) {
            builderAppendQueryParameter2.appendQueryParameter(Keys.WebAuth.QUERY_LANGUAGE, language);
        }
        String string = builderAppendQueryParameter2.build().toString();
        string.getClass();
        return string;
    }

    @NotNull
    public final AuthResponse parseRedirectUriToAuthResponse(@NotNull Uri uri, @Nullable Bundle extras) {
        int i2;
        uri.getClass();
        String queryParameter = uri.getQueryParameter("code");
        if (queryParameter != null) {
            String queryParameter2 = uri.getQueryParameter("state");
            String queryParameter3 = uri.getQueryParameter(Keys.WebAuth.REDIRECT_QUERY_SCOPE);
            if (queryParameter3 == null) {
                queryParameter3 = "";
            }
            return new AuthResponse(queryParameter, queryParameter2, queryParameter3, 0, null, null, null, null, 224, null);
        }
        String queryParameter4 = uri.getQueryParameter(Keys.WebAuth.REDIRECT_QUERY_ERROR_CODE);
        String queryParameter5 = uri.getQueryParameter("error");
        String queryParameter6 = uri.getQueryParameter(Keys.WebAuth.REDIRECT_QUERY_ERROR_DESCRIPTION);
        if (queryParameter4 == null) {
            i2 = -2;
        } else {
            try {
                i2 = Integer.parseInt(queryParameter4);
            } catch (Exception unused) {
                i2 = -1;
            }
        }
        return new AuthResponse("", null, "", i2, uri.getQueryParameter("error"), extras, queryParameter5, queryParameter6);
    }
}
