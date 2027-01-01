package com.newleaf.app.android.victor.profile.setting.deleteaccount.v2;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J3\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/newleaf/app/android/victor/profile/setting/deleteaccount/v2/DeleteAccountNoticeInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "title", "", CampaignEx.JSON_KEY_DESC, "replaceableMap", "", "Lcom/newleaf/app/android/victor/profile/setting/deleteaccount/v2/DeleteAccountReplaceableInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getTitle", "()Ljava/lang/String;", "getDesc", "getReplaceableMap", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class DeleteAccountNoticeInfo extends BaseBean {

    @Nullable
    private final String desc;

    @SerializedName("replaceable_map")
    @Nullable
    private final List<DeleteAccountReplaceableInfo> replaceableMap;

    @Nullable
    private final String title;

    public /* synthetic */ DeleteAccountNoticeInfo(String str, String str2, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DeleteAccountNoticeInfo copy$default(DeleteAccountNoticeInfo deleteAccountNoticeInfo, String str, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = deleteAccountNoticeInfo.title;
        }
        if ((i2 & 2) != 0) {
            str2 = deleteAccountNoticeInfo.desc;
        }
        if ((i2 & 4) != 0) {
            list = deleteAccountNoticeInfo.replaceableMap;
        }
        return deleteAccountNoticeInfo.copy(str, str2, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    @Nullable
    public final List<DeleteAccountReplaceableInfo> component3() {
        return this.replaceableMap;
    }

    @NotNull
    public final DeleteAccountNoticeInfo copy(@Nullable String title, @Nullable String desc, @Nullable List<DeleteAccountReplaceableInfo> replaceableMap) {
        return new DeleteAccountNoticeInfo(title, desc, replaceableMap);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeleteAccountNoticeInfo)) {
            return false;
        }
        DeleteAccountNoticeInfo deleteAccountNoticeInfo = (DeleteAccountNoticeInfo) other;
        return Intrinsics.b(this.title, deleteAccountNoticeInfo.title) && Intrinsics.b(this.desc, deleteAccountNoticeInfo.desc) && Intrinsics.b(this.replaceableMap, deleteAccountNoticeInfo.replaceableMap);
    }

    @Nullable
    public final String getDesc() {
        return this.desc;
    }

    @Nullable
    public final List<DeleteAccountReplaceableInfo> getReplaceableMap() {
        return this.replaceableMap;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.desc;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<DeleteAccountReplaceableInfo> list = this.replaceableMap;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.desc;
        return dv9.m(dv9.o("DeleteAccountNoticeInfo(title=", str, ", desc=", str2, ", replaceableMap="), this.replaceableMap, ")");
    }

    public DeleteAccountNoticeInfo(@Nullable String str, @Nullable String str2, @Nullable List<DeleteAccountReplaceableInfo> list) {
        this.title = str;
        this.desc = str2;
        this.replaceableMap = list;
    }

    public DeleteAccountNoticeInfo() {
        this(null, null, null, 7, null);
    }
}
