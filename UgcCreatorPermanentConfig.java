package com.newleaf.app.android.victor.bean;

import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/bean/UgcCreatorPermanentConfig;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "h5Url", "", "offlinePackageId", "offlinePackageVersion", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getH5Url", "()Ljava/lang/String;", "setH5Url", "(Ljava/lang/String;)V", "getOfflinePackageId", "setOfflinePackageId", "getOfflinePackageVersion", "setOfflinePackageVersion", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UgcCreatorPermanentConfig extends BaseBean {

    @SerializedName("h5_url")
    @Nullable
    private String h5Url;

    @SerializedName("offline_package_id")
    @Nullable
    private String offlinePackageId;

    @SerializedName("offline_package_version")
    @Nullable
    private String offlinePackageVersion;

    public /* synthetic */ UgcCreatorPermanentConfig(String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3);
    }

    public static /* synthetic */ UgcCreatorPermanentConfig copy$default(UgcCreatorPermanentConfig ugcCreatorPermanentConfig, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = ugcCreatorPermanentConfig.h5Url;
        }
        if ((i2 & 2) != 0) {
            str2 = ugcCreatorPermanentConfig.offlinePackageId;
        }
        if ((i2 & 4) != 0) {
            str3 = ugcCreatorPermanentConfig.offlinePackageVersion;
        }
        return ugcCreatorPermanentConfig.copy(str, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getH5Url() {
        return this.h5Url;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getOfflinePackageId() {
        return this.offlinePackageId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOfflinePackageVersion() {
        return this.offlinePackageVersion;
    }

    @NotNull
    public final UgcCreatorPermanentConfig copy(@Nullable String h5Url, @Nullable String offlinePackageId, @Nullable String offlinePackageVersion) {
        return new UgcCreatorPermanentConfig(h5Url, offlinePackageId, offlinePackageVersion);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UgcCreatorPermanentConfig)) {
            return false;
        }
        UgcCreatorPermanentConfig ugcCreatorPermanentConfig = (UgcCreatorPermanentConfig) other;
        return Intrinsics.b(this.h5Url, ugcCreatorPermanentConfig.h5Url) && Intrinsics.b(this.offlinePackageId, ugcCreatorPermanentConfig.offlinePackageId) && Intrinsics.b(this.offlinePackageVersion, ugcCreatorPermanentConfig.offlinePackageVersion);
    }

    @Nullable
    public final String getH5Url() {
        return this.h5Url;
    }

    @Nullable
    public final String getOfflinePackageId() {
        return this.offlinePackageId;
    }

    @Nullable
    public final String getOfflinePackageVersion() {
        return this.offlinePackageVersion;
    }

    public int hashCode() {
        String str = this.h5Url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.offlinePackageId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.offlinePackageVersion;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setH5Url(@Nullable String str) {
        this.h5Url = str;
    }

    public final void setOfflinePackageId(@Nullable String str) {
        this.offlinePackageId = str;
    }

    public final void setOfflinePackageVersion(@Nullable String str) {
        this.offlinePackageVersion = str;
    }

    @NotNull
    public String toString() {
        String str = this.h5Url;
        String str2 = this.offlinePackageId;
        return dv9.l(dv9.o("UgcCreatorPermanentConfig(h5Url=", str, ", offlinePackageId=", str2, ", offlinePackageVersion="), this.offlinePackageVersion, ")");
    }

    public UgcCreatorPermanentConfig(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.h5Url = str;
        this.offlinePackageId = str2;
        this.offlinePackageVersion = str3;
    }

    public UgcCreatorPermanentConfig() {
        this(null, null, null, 7, null);
    }
}
