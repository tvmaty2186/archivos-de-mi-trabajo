package com.newleaf.app.android.victor.bean;

import com.facebook.AccessToken;
import com.newleaf.app.android.victor.base.BaseBean;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.v10;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b,\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0007HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0007HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J}\u00102\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u00103\u001a\u0002042\b\u00105\u001a\u0004\u0018\u000106HÖ\u0083\u0004J\n\u00107\u001a\u00020\u0007HÖ\u0081\u0004J\n\u00108\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0011\"\u0004\b\u0017\u0010\u0013R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u0013R\u001a\u0010\t\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0019\"\u0004\b\u001f\u0010\u001bR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0011\"\u0004\b!\u0010\u0013R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010\u0013R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0011\"\u0004\b%\u0010\u0013R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0011\"\u0004\b'\u0010\u0013¨\u00069"}, d2 = {"Lcom/newleaf/app/android/victor/bean/QueryTokenResponse;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "open_id", "", Keys.WebAuth.QUERY_SCOPE, AccessToken.ACCESS_TOKEN_KEY, AccessToken.EXPIRES_IN_KEY, "", "refresh_token", "refresh_expires_in", "token_type", "error", Keys.WebAuth.REDIRECT_QUERY_ERROR_DESCRIPTION, "log_id", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getOpen_id", "()Ljava/lang/String;", "setOpen_id", "(Ljava/lang/String;)V", "getScope", "setScope", "getAccess_token", "setAccess_token", "getExpires_in", "()I", "setExpires_in", "(I)V", "getRefresh_token", "setRefresh_token", "getRefresh_expires_in", "setRefresh_expires_in", "getToken_type", "setToken_type", "getError", "setError", "getError_description", "setError_description", "getLog_id", "setLog_id", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class QueryTokenResponse extends BaseBean {

    @Nullable
    private String access_token;

    @Nullable
    private String error;

    @Nullable
    private String error_description;
    private int expires_in;

    @Nullable
    private String log_id;

    @Nullable
    private String open_id;
    private int refresh_expires_in;

    @Nullable
    private String refresh_token;

    @Nullable
    private String scope;

    @Nullable
    private String token_type;

    public QueryTokenResponse(@Nullable String str, @Nullable String str2, @Nullable String str3, int i2, @Nullable String str4, int i3, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8) {
        this.open_id = str;
        this.scope = str2;
        this.access_token = str3;
        this.expires_in = i2;
        this.refresh_token = str4;
        this.refresh_expires_in = i3;
        this.token_type = str5;
        this.error = str6;
        this.error_description = str7;
        this.log_id = str8;
    }

    public static /* synthetic */ QueryTokenResponse copy$default(QueryTokenResponse queryTokenResponse, String str, String str2, String str3, int i2, String str4, int i3, String str5, String str6, String str7, String str8, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = queryTokenResponse.open_id;
        }
        if ((i4 & 2) != 0) {
            str2 = queryTokenResponse.scope;
        }
        if ((i4 & 4) != 0) {
            str3 = queryTokenResponse.access_token;
        }
        if ((i4 & 8) != 0) {
            i2 = queryTokenResponse.expires_in;
        }
        if ((i4 & 16) != 0) {
            str4 = queryTokenResponse.refresh_token;
        }
        if ((i4 & 32) != 0) {
            i3 = queryTokenResponse.refresh_expires_in;
        }
        if ((i4 & 64) != 0) {
            str5 = queryTokenResponse.token_type;
        }
        if ((i4 & 128) != 0) {
            str6 = queryTokenResponse.error;
        }
        if ((i4 & 256) != 0) {
            str7 = queryTokenResponse.error_description;
        }
        if ((i4 & 512) != 0) {
            str8 = queryTokenResponse.log_id;
        }
        String str9 = str7;
        String str10 = str8;
        String str11 = str5;
        String str12 = str6;
        String str13 = str4;
        int i5 = i3;
        return queryTokenResponse.copy(str, str2, str3, i2, str13, i5, str11, str12, str9, str10);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getOpen_id() {
        return this.open_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getLog_id() {
        return this.log_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getScope() {
        return this.scope;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAccess_token() {
        return this.access_token;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getExpires_in() {
        return this.expires_in;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRefresh_token() {
        return this.refresh_token;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getRefresh_expires_in() {
        return this.refresh_expires_in;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getToken_type() {
        return this.token_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getError() {
        return this.error;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getError_description() {
        return this.error_description;
    }

    @NotNull
    public final QueryTokenResponse copy(@Nullable String open_id, @Nullable String scope, @Nullable String access_token, int expires_in, @Nullable String refresh_token, int refresh_expires_in, @Nullable String token_type, @Nullable String error, @Nullable String error_description, @Nullable String log_id) {
        return new QueryTokenResponse(open_id, scope, access_token, expires_in, refresh_token, refresh_expires_in, token_type, error, error_description, log_id);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QueryTokenResponse)) {
            return false;
        }
        QueryTokenResponse queryTokenResponse = (QueryTokenResponse) other;
        return Intrinsics.b(this.open_id, queryTokenResponse.open_id) && Intrinsics.b(this.scope, queryTokenResponse.scope) && Intrinsics.b(this.access_token, queryTokenResponse.access_token) && this.expires_in == queryTokenResponse.expires_in && Intrinsics.b(this.refresh_token, queryTokenResponse.refresh_token) && this.refresh_expires_in == queryTokenResponse.refresh_expires_in && Intrinsics.b(this.token_type, queryTokenResponse.token_type) && Intrinsics.b(this.error, queryTokenResponse.error) && Intrinsics.b(this.error_description, queryTokenResponse.error_description) && Intrinsics.b(this.log_id, queryTokenResponse.log_id);
    }

    @Nullable
    public final String getAccess_token() {
        return this.access_token;
    }

    @Nullable
    public final String getError() {
        return this.error;
    }

    @Nullable
    public final String getError_description() {
        return this.error_description;
    }

    public final int getExpires_in() {
        return this.expires_in;
    }

    @Nullable
    public final String getLog_id() {
        return this.log_id;
    }

    @Nullable
    public final String getOpen_id() {
        return this.open_id;
    }

    public final int getRefresh_expires_in() {
        return this.refresh_expires_in;
    }

    @Nullable
    public final String getRefresh_token() {
        return this.refresh_token;
    }

    @Nullable
    public final String getScope() {
        return this.scope;
    }

    @Nullable
    public final String getToken_type() {
        return this.token_type;
    }

    public int hashCode() {
        String str = this.open_id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.scope;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.access_token;
        int iD = ij6.d(this.expires_in, (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
        String str4 = this.refresh_token;
        int iD2 = ij6.d(this.refresh_expires_in, (iD + (str4 == null ? 0 : str4.hashCode())) * 31, 31);
        String str5 = this.token_type;
        int iHashCode3 = (iD2 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.error;
        int iHashCode4 = (iHashCode3 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.error_description;
        int iHashCode5 = (iHashCode4 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.log_id;
        return iHashCode5 + (str8 != null ? str8.hashCode() : 0);
    }

    public final void setAccess_token(@Nullable String str) {
        this.access_token = str;
    }

    public final void setError(@Nullable String str) {
        this.error = str;
    }

    public final void setError_description(@Nullable String str) {
        this.error_description = str;
    }

    public final void setExpires_in(int i2) {
        this.expires_in = i2;
    }

    public final void setLog_id(@Nullable String str) {
        this.log_id = str;
    }

    public final void setOpen_id(@Nullable String str) {
        this.open_id = str;
    }

    public final void setRefresh_expires_in(int i2) {
        this.refresh_expires_in = i2;
    }

    public final void setRefresh_token(@Nullable String str) {
        this.refresh_token = str;
    }

    public final void setScope(@Nullable String str) {
        this.scope = str;
    }

    public final void setToken_type(@Nullable String str) {
        this.token_type = str;
    }

    @NotNull
    public String toString() {
        String str = this.open_id;
        String str2 = this.scope;
        String str3 = this.access_token;
        int i2 = this.expires_in;
        String str4 = this.refresh_token;
        int i3 = this.refresh_expires_in;
        String str5 = this.token_type;
        String str6 = this.error;
        String str7 = this.error_description;
        String str8 = this.log_id;
        StringBuilder sbO = dv9.o("QueryTokenResponse(open_id=", str, ", scope=", str2, ", access_token=");
        yz0.l(i2, str3, ", expires_in=", ", refresh_token=", sbO);
        yz0.l(i3, str4, ", refresh_expires_in=", ", token_type=", sbO);
        dv9.x(sbO, str5, ", error=", str6, ", error_description=");
        return v10.j(sbO, str7, ", log_id=", str8, ")");
    }
}
