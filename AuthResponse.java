package com.tiktok.open.sdk.auth;

import android.os.Bundle;
import com.google.android.gms.fido.u2f.api.common.ErrorResponseData;
import com.tiktok.open.sdk.auth.constants.Keys;
import com.tiktok.open.sdk.core.model.Base;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jc\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020\u0007HÖ\u0001J\b\u0010)\u001a\u00020\nH\u0016J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0016\u0010\t\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000fR\u0014\u0010\u0019\u001a\u00020\u0007X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013¨\u0006+"}, d2 = {"Lcom/tiktok/open/sdk/auth/AuthResponse;", "Lcom/tiktok/open/sdk/core/model/Base$Response;", "authCode", "", "state", "grantedPermissions", ErrorResponseData.JSON_ERROR_CODE, "", "errorMsg", HandleInvocationsFromAdViewer.KEY_EXTRAS, "Landroid/os/Bundle;", "authError", "authErrorDescription", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;)V", "getAuthCode", "()Ljava/lang/String;", "getAuthError", "getAuthErrorDescription", "getErrorCode", "()I", "getErrorMsg", "getExtras", "()Landroid/os/Bundle;", "getGrantedPermissions", "getState", "type", "getType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "", "hashCode", "toBundle", "toString", "tiktok-open-sdk-auth_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final /* data */ class AuthResponse extends Base.Response {

    @NotNull
    private final String authCode;

    @Nullable
    private final String authError;

    @Nullable
    private final String authErrorDescription;
    private final int errorCode;

    @Nullable
    private final String errorMsg;

    @Nullable
    private final Bundle extras;

    @NotNull
    private final String grantedPermissions;

    @Nullable
    private final String state;
    private final int type;

    public AuthResponse(@NotNull String str, @Nullable String str2, @NotNull String str3, int i2, @Nullable String str4, @Nullable Bundle bundle, @Nullable String str5, @Nullable String str6) {
        str.getClass();
        str3.getClass();
        this.authCode = str;
        this.state = str2;
        this.grantedPermissions = str3;
        this.errorCode = i2;
        this.errorMsg = str4;
        this.extras = bundle;
        this.authError = str5;
        this.authErrorDescription = str6;
        this.type = 2;
    }

    public static /* synthetic */ AuthResponse copy$default(AuthResponse authResponse, String str, String str2, String str3, int i2, String str4, Bundle bundle, String str5, String str6, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = authResponse.authCode;
        }
        if ((i3 & 2) != 0) {
            str2 = authResponse.state;
        }
        if ((i3 & 4) != 0) {
            str3 = authResponse.grantedPermissions;
        }
        if ((i3 & 8) != 0) {
            i2 = authResponse.getErrorCode();
        }
        if ((i3 & 16) != 0) {
            str4 = authResponse.getErrorMsg();
        }
        if ((i3 & 32) != 0) {
            bundle = authResponse.getExtras();
        }
        if ((i3 & 64) != 0) {
            str5 = authResponse.authError;
        }
        if ((i3 & 128) != 0) {
            str6 = authResponse.authErrorDescription;
        }
        String str7 = str5;
        String str8 = str6;
        String str9 = str4;
        Bundle bundle2 = bundle;
        return authResponse.copy(str, str2, str3, i2, str9, bundle2, str7, str8);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAuthCode() {
        return this.authCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getState() {
        return this.state;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGrantedPermissions() {
        return this.grantedPermissions;
    }

    public final int component4() {
        return getErrorCode();
    }

    @Nullable
    public final String component5() {
        return getErrorMsg();
    }

    @Nullable
    public final Bundle component6() {
        return getExtras();
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getAuthError() {
        return this.authError;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getAuthErrorDescription() {
        return this.authErrorDescription;
    }

    @NotNull
    public final AuthResponse copy(@NotNull String authCode, @Nullable String state, @NotNull String grantedPermissions, int errorCode, @Nullable String errorMsg, @Nullable Bundle extras, @Nullable String authError, @Nullable String authErrorDescription) {
        authCode.getClass();
        grantedPermissions.getClass();
        return new AuthResponse(authCode, state, grantedPermissions, errorCode, errorMsg, extras, authError, authErrorDescription);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AuthResponse)) {
            return false;
        }
        AuthResponse authResponse = (AuthResponse) other;
        return Intrinsics.b(this.authCode, authResponse.authCode) && Intrinsics.b(this.state, authResponse.state) && Intrinsics.b(this.grantedPermissions, authResponse.grantedPermissions) && getErrorCode() == authResponse.getErrorCode() && Intrinsics.b(getErrorMsg(), authResponse.getErrorMsg()) && Intrinsics.b(getExtras(), authResponse.getExtras()) && Intrinsics.b(this.authError, authResponse.authError) && Intrinsics.b(this.authErrorDescription, authResponse.authErrorDescription);
    }

    @NotNull
    public final String getAuthCode() {
        return this.authCode;
    }

    @Nullable
    public final String getAuthError() {
        return this.authError;
    }

    @Nullable
    public final String getAuthErrorDescription() {
        return this.authErrorDescription;
    }

    @Override // com.tiktok.open.sdk.core.model.Base.Response
    public int getErrorCode() {
        return this.errorCode;
    }

    @Override // com.tiktok.open.sdk.core.model.Base.Response
    @Nullable
    public String getErrorMsg() {
        return this.errorMsg;
    }

    @Override // com.tiktok.open.sdk.core.model.Base.Response
    @Nullable
    public Bundle getExtras() {
        return this.extras;
    }

    @NotNull
    public final String getGrantedPermissions() {
        return this.grantedPermissions;
    }

    @Nullable
    public final String getState() {
        return this.state;
    }

    @Override // com.tiktok.open.sdk.core.model.Base.Response
    public int getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = this.authCode.hashCode() * 31;
        String str = this.state;
        int iHashCode2 = (((((Integer.hashCode(getErrorCode()) + y02.d((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.grantedPermissions)) * 31) + (getErrorMsg() == null ? 0 : getErrorMsg().hashCode())) * 31) + (getExtras() == null ? 0 : getExtras().hashCode())) * 31;
        String str2 = this.authError;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.authErrorDescription;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // com.tiktok.open.sdk.core.model.Base.Response
    @NotNull
    public Bundle toBundle() {
        Bundle bundle = super.toBundle();
        bundle.putString(Keys.Auth.AUTH_CODE, getAuthCode());
        bundle.putString(Keys.Auth.STATE, getState());
        bundle.putString(Keys.Auth.GRANTED_PERMISSION, getGrantedPermissions());
        return bundle;
    }

    @NotNull
    public String toString() {
        return "AuthResponse(authCode=" + this.authCode + ", state=" + ((Object) this.state) + ", grantedPermissions=" + this.grantedPermissions + ", errorCode=" + getErrorCode() + ", errorMsg=" + ((Object) getErrorMsg()) + ", extras=" + getExtras() + ", authError=" + ((Object) this.authError) + ", authErrorDescription=" + ((Object) this.authErrorDescription) + ')';
    }

    public /* synthetic */ AuthResponse(String str, String str2, String str3, int i2, String str4, Bundle bundle, String str5, String str6, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, i2, str4, (i3 & 32) != 0 ? null : bundle, (i3 & 64) != 0 ? null : str5, (i3 & 128) != 0 ? null : str6);
    }
}
