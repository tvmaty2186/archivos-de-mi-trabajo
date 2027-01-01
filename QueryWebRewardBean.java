package com.newleaf.app.android.victor.webReward;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.do3;
import defpackage.dv9;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J;\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/QueryWebRewardBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "version", "", "zipPath", "md5", "url", "h5id", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getVersion", "()Ljava/lang/String;", "getZipPath", "getMd5", "getUrl", "getH5id", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class QueryWebRewardBean extends BaseBean {

    @SerializedName("activity_id")
    @NotNull
    private final String h5id;

    @NotNull
    private final String md5;

    @NotNull
    private final String url;

    @NotNull
    private final String version;

    @SerializedName("zip_path")
    @NotNull
    private final String zipPath;

    public QueryWebRewardBean(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5) {
        do3.r(str, str2, str3, str4, str5);
        this.version = str;
        this.zipPath = str2;
        this.md5 = str3;
        this.url = str4;
        this.h5id = str5;
    }

    public static /* synthetic */ QueryWebRewardBean copy$default(QueryWebRewardBean queryWebRewardBean, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = queryWebRewardBean.version;
        }
        if ((i2 & 2) != 0) {
            str2 = queryWebRewardBean.zipPath;
        }
        if ((i2 & 4) != 0) {
            str3 = queryWebRewardBean.md5;
        }
        if ((i2 & 8) != 0) {
            str4 = queryWebRewardBean.url;
        }
        if ((i2 & 16) != 0) {
            str5 = queryWebRewardBean.h5id;
        }
        String str6 = str5;
        String str7 = str3;
        return queryWebRewardBean.copy(str, str2, str7, str4, str6);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getZipPath() {
        return this.zipPath;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMd5() {
        return this.md5;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getH5id() {
        return this.h5id;
    }

    @NotNull
    public final QueryWebRewardBean copy(@NotNull String version, @NotNull String zipPath, @NotNull String md5, @NotNull String url, @NotNull String h5id) {
        version.getClass();
        zipPath.getClass();
        md5.getClass();
        url.getClass();
        h5id.getClass();
        return new QueryWebRewardBean(version, zipPath, md5, url, h5id);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QueryWebRewardBean)) {
            return false;
        }
        QueryWebRewardBean queryWebRewardBean = (QueryWebRewardBean) other;
        return Intrinsics.b(this.version, queryWebRewardBean.version) && Intrinsics.b(this.zipPath, queryWebRewardBean.zipPath) && Intrinsics.b(this.md5, queryWebRewardBean.md5) && Intrinsics.b(this.url, queryWebRewardBean.url) && Intrinsics.b(this.h5id, queryWebRewardBean.h5id);
    }

    @NotNull
    public final String getH5id() {
        return this.h5id;
    }

    @NotNull
    public final String getMd5() {
        return this.md5;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    @NotNull
    public final String getZipPath() {
        return this.zipPath;
    }

    public int hashCode() {
        return this.h5id.hashCode() + y02.d(y02.d(y02.d(this.version.hashCode() * 31, 31, this.zipPath), 31, this.md5), 31, this.url);
    }

    @NotNull
    public String toString() {
        String str = this.version;
        String str2 = this.zipPath;
        String str3 = this.md5;
        String str4 = this.url;
        String str5 = this.h5id;
        StringBuilder sbO = dv9.o("QueryWebRewardBean(version=", str, ", zipPath=", str2, ", md5=");
        dv9.x(sbO, str3, ", url=", str4, ", h5id=");
        return dv9.l(sbO, str5, ")");
    }

    public /* synthetic */ QueryWebRewardBean(String str, String str2, String str3, String str4, String str5, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i2 & 8) != 0 ? "" : str4, str5);
    }
}
