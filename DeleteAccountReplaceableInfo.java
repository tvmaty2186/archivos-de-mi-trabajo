package com.newleaf.app.android.victor.profile.setting.deleteaccount.v2;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.v10;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0005HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/profile/setting/deleteaccount/v2/DeleteAccountReplaceableInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "replaceableType", "", "replaceableKey", "", "replaceableValue", "replaceableUrl", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getReplaceableType", "()I", "getReplaceableKey", "()Ljava/lang/String;", "getReplaceableValue", "getReplaceableUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeleteAccountReplaceableInfo extends BaseBean {

    @SerializedName("replaceable_key")
    @Nullable
    private final String replaceableKey;

    @SerializedName("replaceable_type")
    private final int replaceableType;

    @SerializedName("replaceable_url")
    @Nullable
    private final String replaceableUrl;

    @SerializedName("replaceable_value")
    @Nullable
    private final String replaceableValue;

    public /* synthetic */ DeleteAccountReplaceableInfo(int i2, String str, String str2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i2, (i3 & 2) != 0 ? null : str, (i3 & 4) != 0 ? null : str2, (i3 & 8) != 0 ? null : str3);
    }

    public static /* synthetic */ DeleteAccountReplaceableInfo copy$default(DeleteAccountReplaceableInfo deleteAccountReplaceableInfo, int i2, String str, String str2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = deleteAccountReplaceableInfo.replaceableType;
        }
        if ((i3 & 2) != 0) {
            str = deleteAccountReplaceableInfo.replaceableKey;
        }
        if ((i3 & 4) != 0) {
            str2 = deleteAccountReplaceableInfo.replaceableValue;
        }
        if ((i3 & 8) != 0) {
            str3 = deleteAccountReplaceableInfo.replaceableUrl;
        }
        return deleteAccountReplaceableInfo.copy(i2, str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getReplaceableType() {
        return this.replaceableType;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReplaceableKey() {
        return this.replaceableKey;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getReplaceableValue() {
        return this.replaceableValue;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getReplaceableUrl() {
        return this.replaceableUrl;
    }

    @NotNull
    public final DeleteAccountReplaceableInfo copy(int replaceableType, @Nullable String replaceableKey, @Nullable String replaceableValue, @Nullable String replaceableUrl) {
        return new DeleteAccountReplaceableInfo(replaceableType, replaceableKey, replaceableValue, replaceableUrl);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeleteAccountReplaceableInfo)) {
            return false;
        }
        DeleteAccountReplaceableInfo deleteAccountReplaceableInfo = (DeleteAccountReplaceableInfo) other;
        return this.replaceableType == deleteAccountReplaceableInfo.replaceableType && Intrinsics.b(this.replaceableKey, deleteAccountReplaceableInfo.replaceableKey) && Intrinsics.b(this.replaceableValue, deleteAccountReplaceableInfo.replaceableValue) && Intrinsics.b(this.replaceableUrl, deleteAccountReplaceableInfo.replaceableUrl);
    }

    @Nullable
    public final String getReplaceableKey() {
        return this.replaceableKey;
    }

    public final int getReplaceableType() {
        return this.replaceableType;
    }

    @Nullable
    public final String getReplaceableUrl() {
        return this.replaceableUrl;
    }

    @Nullable
    public final String getReplaceableValue() {
        return this.replaceableValue;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.replaceableType) * 31;
        String str = this.replaceableKey;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.replaceableValue;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.replaceableUrl;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        int i2 = this.replaceableType;
        String str = this.replaceableKey;
        return v10.j(dv9.n(i2, "DeleteAccountReplaceableInfo(replaceableType=", ", replaceableKey=", str, ", replaceableValue="), this.replaceableValue, ", replaceableUrl=", this.replaceableUrl, ")");
    }

    public DeleteAccountReplaceableInfo(int i2, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.replaceableType = i2;
        this.replaceableKey = str;
        this.replaceableValue = str2;
        this.replaceableUrl = str3;
    }

    public DeleteAccountReplaceableInfo() {
        this(0, null, null, null, 15, null);
    }
}
