package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/bean/QueryUserInfoResponse;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "data", "Lcom/newleaf/app/android/victor/bean/QueryData;", "error", "Lcom/newleaf/app/android/victor/bean/ErrorInfo;", "<init>", "(Lcom/newleaf/app/android/victor/bean/QueryData;Lcom/newleaf/app/android/victor/bean/ErrorInfo;)V", "getData", "()Lcom/newleaf/app/android/victor/bean/QueryData;", "setData", "(Lcom/newleaf/app/android/victor/bean/QueryData;)V", "getError", "()Lcom/newleaf/app/android/victor/bean/ErrorInfo;", "setError", "(Lcom/newleaf/app/android/victor/bean/ErrorInfo;)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class QueryUserInfoResponse extends BaseBean {

    @NotNull
    private QueryData data;

    @Nullable
    private ErrorInfo error;

    public QueryUserInfoResponse(@NotNull QueryData queryData, @Nullable ErrorInfo errorInfo) {
        queryData.getClass();
        this.data = queryData;
        this.error = errorInfo;
    }

    public static /* synthetic */ QueryUserInfoResponse copy$default(QueryUserInfoResponse queryUserInfoResponse, QueryData queryData, ErrorInfo errorInfo, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            queryData = queryUserInfoResponse.data;
        }
        if ((i2 & 2) != 0) {
            errorInfo = queryUserInfoResponse.error;
        }
        return queryUserInfoResponse.copy(queryData, errorInfo);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final QueryData getData() {
        return this.data;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ErrorInfo getError() {
        return this.error;
    }

    @NotNull
    public final QueryUserInfoResponse copy(@NotNull QueryData data, @Nullable ErrorInfo error) {
        data.getClass();
        return new QueryUserInfoResponse(data, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QueryUserInfoResponse)) {
            return false;
        }
        QueryUserInfoResponse queryUserInfoResponse = (QueryUserInfoResponse) other;
        return Intrinsics.b(this.data, queryUserInfoResponse.data) && Intrinsics.b(this.error, queryUserInfoResponse.error);
    }

    @NotNull
    public final QueryData getData() {
        return this.data;
    }

    @Nullable
    public final ErrorInfo getError() {
        return this.error;
    }

    public int hashCode() {
        int iHashCode = this.data.hashCode() * 31;
        ErrorInfo errorInfo = this.error;
        return iHashCode + (errorInfo == null ? 0 : errorInfo.hashCode());
    }

    public final void setData(@NotNull QueryData queryData) {
        queryData.getClass();
        this.data = queryData;
    }

    public final void setError(@Nullable ErrorInfo errorInfo) {
        this.error = errorInfo;
    }

    @NotNull
    public String toString() {
        return "QueryUserInfoResponse(data=" + this.data + ", error=" + this.error + ")";
    }
}
