package com.tiktok.open.sdk.auth;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.tiktok.open.sdk.auth.constants.Keys;
import com.tiktok.open.sdk.auth.utils.PKCEUtils;
import com.tiktok.open.sdk.core.model.Base;
import defpackage.ij6;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003JS\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\t\u0010#\u001a\u00020\u0016HÖ\u0001J\u0013\u0010$\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020\u0016HÖ\u0001J\b\u0010(\u001a\u00020)H\u0016J\t\u0010*\u001a\u00020\u0003HÖ\u0001J\b\u0010+\u001a\u00020\bH\u0016J\u0019\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u001a\u0010\u0015\u001a\u00020\u0016X\u0096D¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u00061"}, d2 = {"Lcom/tiktok/open/sdk/auth/AuthRequest;", "Lcom/tiktok/open/sdk/core/model/Base$Request;", "clientKey", "", Keys.WebAuth.QUERY_SCOPE, "redirectUri", "codeVerifier", "autoAuthDisabled", "", "state", Keys.Auth.LANGUAGE, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getAutoAuthDisabled", "()Z", "getClientKey", "()Ljava/lang/String;", "getCodeVerifier", "getLanguage", "getRedirectUri", "getScope", "getState", "type", "", "getType$annotations", "()V", "getType", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "describeContents", "equals", "other", "", "hashCode", "toBundle", "Landroid/os/Bundle;", "toString", "validate", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "tiktok-open-sdk-auth_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class AuthRequest extends Base.Request {

    @NotNull
    public static final Parcelable.Creator<AuthRequest> CREATOR = new Creator();
    private final boolean autoAuthDisabled;

    @NotNull
    private final String clientKey;

    @NotNull
    private final String codeVerifier;

    @Nullable
    private final String language;

    @NotNull
    private final String redirectUri;

    @NotNull
    private final String scope;

    @Nullable
    private final String state;
    private final int type;

    public /* synthetic */ AuthRequest(String str, String str2, String str3, String str4, boolean z, String str5, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i2 & 16) != 0 ? false : z, (i2 & 32) != 0 ? null : str5, (i2 & 64) != 0 ? null : str6);
    }

    public static /* synthetic */ AuthRequest copy$default(AuthRequest authRequest, String str, String str2, String str3, String str4, boolean z, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = authRequest.clientKey;
        }
        if ((i2 & 2) != 0) {
            str2 = authRequest.scope;
        }
        if ((i2 & 4) != 0) {
            str3 = authRequest.redirectUri;
        }
        if ((i2 & 8) != 0) {
            str4 = authRequest.codeVerifier;
        }
        if ((i2 & 16) != 0) {
            z = authRequest.autoAuthDisabled;
        }
        if ((i2 & 32) != 0) {
            str5 = authRequest.state;
        }
        if ((i2 & 64) != 0) {
            str6 = authRequest.language;
        }
        String str7 = str5;
        String str8 = str6;
        boolean z2 = z;
        String str9 = str3;
        return authRequest.copy(str, str2, str9, str4, z2, str7, str8);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClientKey() {
        return this.clientKey;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRedirectUri() {
        return this.redirectUri;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getCodeVerifier() {
        return this.codeVerifier;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getAutoAuthDisabled() {
        return this.autoAuthDisabled;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getState() {
        return this.state;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    @NotNull
    public final AuthRequest copy(@NotNull String clientKey, @NotNull String scope, @NotNull String redirectUri, @NotNull String codeVerifier, boolean autoAuthDisabled, @Nullable String state, @Nullable String language) {
        clientKey.getClass();
        scope.getClass();
        redirectUri.getClass();
        codeVerifier.getClass();
        return new AuthRequest(clientKey, scope, redirectUri, codeVerifier, autoAuthDisabled, state, language);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthRequest)) {
            return false;
        }
        AuthRequest authRequest = (AuthRequest) other;
        return Intrinsics.b(this.clientKey, authRequest.clientKey) && Intrinsics.b(this.scope, authRequest.scope) && Intrinsics.b(this.redirectUri, authRequest.redirectUri) && Intrinsics.b(this.codeVerifier, authRequest.codeVerifier) && this.autoAuthDisabled == authRequest.autoAuthDisabled && Intrinsics.b(this.state, authRequest.state) && Intrinsics.b(this.language, authRequest.language);
    }

    public final boolean getAutoAuthDisabled() {
        return this.autoAuthDisabled;
    }

    @NotNull
    public final String getClientKey() {
        return this.clientKey;
    }

    @NotNull
    public final String getCodeVerifier() {
        return this.codeVerifier;
    }

    @Nullable
    public final String getLanguage() {
        return this.language;
    }

    @NotNull
    public final String getRedirectUri() {
        return this.redirectUri;
    }

    @NotNull
    public final String getScope() {
        return this.scope;
    }

    @Nullable
    public final String getState() {
        return this.state;
    }

    @Override // com.tiktok.open.sdk.core.model.Base.Request
    public int getType() {
        return this.type;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9 */
    public int hashCode() {
        int iD = y02.d(y02.d(y02.d(this.clientKey.hashCode() * 31, 31, this.scope), 31, this.redirectUri), 31, this.codeVerifier);
        boolean z = this.autoAuthDisabled;
        ?? r2 = z;
        if (z) {
            r2 = 1;
        }
        int i2 = (iD + r2) * 31;
        String str = this.state;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.language;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @Override // com.tiktok.open.sdk.core.model.Base.Request
    @NotNull
    public Bundle toBundle() {
        Bundle bundle = toBundle(BuildConfig.AUTH_SDK_NAME, BuildConfig.AUTH_SDK_VERSION);
        bundle.putString(Keys.Auth.CLIENT_KEY, getClientKey());
        bundle.putString(Keys.Auth.STATE, getState());
        bundle.putString(Keys.Auth.SCOPE, getScope());
        bundle.putString(Keys.Auth.LANGUAGE, getLanguage());
        bundle.putString(Keys.Auth.REDIRECT_URI, getRedirectUri());
        bundle.putString(Keys.Auth.CODE_CHALLENGE, PKCEUtils.INSTANCE.generateCodeChallenge$tiktok_open_sdk_auth_release(getCodeVerifier()));
        bundle.putBoolean(Keys.Auth.AUTO_AUTH_DISABLED, getAutoAuthDisabled());
        return bundle;
    }

    @NotNull
    public String toString() {
        return "AuthRequest(clientKey=" + this.clientKey + ", scope=" + this.scope + ", redirectUri=" + this.redirectUri + ", codeVerifier=" + this.codeVerifier + ", autoAuthDisabled=" + this.autoAuthDisabled + ", state=" + ((Object) this.state) + ", language=" + ((Object) this.language) + ')';
    }

    @Override // com.tiktok.open.sdk.core.model.Base.Request
    public boolean validate() {
        return this.scope.length() > 0 && this.clientKey.length() > 0 && this.redirectUri.length() > 0 && this.codeVerifier.length() > 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        parcel.getClass();
        parcel.writeString(this.clientKey);
        parcel.writeString(this.scope);
        parcel.writeString(this.redirectUri);
        parcel.writeString(this.codeVerifier);
        parcel.writeInt(this.autoAuthDisabled ? 1 : 0);
        parcel.writeString(this.state);
        parcel.writeString(this.language);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<AuthRequest> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final AuthRequest createFromParcel(@NotNull Parcel parcel) {
            parcel.getClass();
            return new AuthRequest(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt() != 0, parcel.readString(), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public final AuthRequest[] newArray(int i2) {
            return new AuthRequest[i2];
        }
    }

    public static /* synthetic */ void getType$annotations() {
    }

    public AuthRequest(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, boolean z, @Nullable String str5, @Nullable String str6) {
        ij6.w(str, str2, str3, str4);
        this.clientKey = str;
        this.scope = str2;
        this.redirectUri = str3;
        this.codeVerifier = str4;
        this.autoAuthDisabled = z;
        this.state = str5;
        this.language = str6;
        this.type = 1;
    }
}
