package com.newleaf.app.android.victor.profile.preference;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/newleaf/app/android/victor/profile/preference/PreferenceSaveInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "categoryId", "", "selectedItemIds", "", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getCategoryId", "()Ljava/lang/String;", "getSelectedItemIds", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PreferenceSaveInfo extends BaseBean {

    @SerializedName("category_id")
    @NotNull
    private final String categoryId;

    @SerializedName("selected_item_ids")
    @NotNull
    private final List<String> selectedItemIds;

    public PreferenceSaveInfo(@NotNull String str, @NotNull List<String> list) {
        str.getClass();
        list.getClass();
        this.categoryId = str;
        this.selectedItemIds = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PreferenceSaveInfo copy$default(PreferenceSaveInfo preferenceSaveInfo, String str, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = preferenceSaveInfo.categoryId;
        }
        if ((i2 & 2) != 0) {
            list = preferenceSaveInfo.selectedItemIds;
        }
        return preferenceSaveInfo.copy(str, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCategoryId() {
        return this.categoryId;
    }

    @NotNull
    public final List<String> component2() {
        return this.selectedItemIds;
    }

    @NotNull
    public final PreferenceSaveInfo copy(@NotNull String categoryId, @NotNull List<String> selectedItemIds) {
        categoryId.getClass();
        selectedItemIds.getClass();
        return new PreferenceSaveInfo(categoryId, selectedItemIds);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreferenceSaveInfo)) {
            return false;
        }
        PreferenceSaveInfo preferenceSaveInfo = (PreferenceSaveInfo) other;
        return Intrinsics.b(this.categoryId, preferenceSaveInfo.categoryId) && Intrinsics.b(this.selectedItemIds, preferenceSaveInfo.selectedItemIds);
    }

    @NotNull
    public final String getCategoryId() {
        return this.categoryId;
    }

    @NotNull
    public final List<String> getSelectedItemIds() {
        return this.selectedItemIds;
    }

    public int hashCode() {
        return this.selectedItemIds.hashCode() + (this.categoryId.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "PreferenceSaveInfo(categoryId=" + this.categoryId + ", selectedItemIds=" + this.selectedItemIds + ")";
    }
}
