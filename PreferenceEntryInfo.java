package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.profile.preference.PreferenceGroupInfo;
import defpackage.dv9;
import defpackage.js1;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u0016\b\u0002\u0010\n\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b\u0018\u00010\b\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u0017\u0010\u001e\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b\u0018\u00010\bHÆ\u0003J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\bHÆ\u0003Jg\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0016\b\u0002\u0010\n\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b\u0018\u00010\b2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\bHÆ\u0001J\u0014\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\fHÖ\u0083\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010%\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R$\u0010\n\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\b\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R&\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0015\"\u0004\b\u0018\u0010\u0019¨\u0006&"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/PreferenceEntryInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "scene", "", "title", "", CampaignEx.JSON_KEY_DESC, "tasteProfile", "", "Lcom/newleaf/app/android/victor/profile/preference/PreferenceGroupInfo;", "splitGroup", "convertList", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getScene", "()I", "getTitle", "()Ljava/lang/String;", "getDesc", "getTasteProfile", "()Ljava/util/List;", "getSplitGroup", "getConvertList", "setConvertList", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PreferenceEntryInfo extends BaseBean {

    @Expose(deserialize = false, serialize = false)
    @Nullable
    private List<? extends Object> convertList;

    @Nullable
    private final String desc;
    private final int scene;

    @SerializedName("split_group")
    @Nullable
    private final List<List<String>> splitGroup;

    @SerializedName("taste_profile")
    @Nullable
    private final List<PreferenceGroupInfo> tasteProfile;

    @Nullable
    private final String title;

    public /* synthetic */ PreferenceEntryInfo(int i2, String str, String str2, List list, List list2, List list3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i3 & 2) != 0 ? "" : str, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? null : list, (i3 & 16) != 0 ? null : list2, (i3 & 32) != 0 ? null : list3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PreferenceEntryInfo copy$default(PreferenceEntryInfo preferenceEntryInfo, int i2, String str, String str2, List list, List list2, List list3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = preferenceEntryInfo.scene;
        }
        if ((i3 & 2) != 0) {
            str = preferenceEntryInfo.title;
        }
        if ((i3 & 4) != 0) {
            str2 = preferenceEntryInfo.desc;
        }
        if ((i3 & 8) != 0) {
            list = preferenceEntryInfo.tasteProfile;
        }
        if ((i3 & 16) != 0) {
            list2 = preferenceEntryInfo.splitGroup;
        }
        if ((i3 & 32) != 0) {
            list3 = preferenceEntryInfo.convertList;
        }
        List list4 = list2;
        List list5 = list3;
        return preferenceEntryInfo.copy(i2, str, str2, list, list4, list5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getScene() {
        return this.scene;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    @Nullable
    public final List<PreferenceGroupInfo> component4() {
        return this.tasteProfile;
    }

    @Nullable
    public final List<List<String>> component5() {
        return this.splitGroup;
    }

    @Nullable
    public final List<Object> component6() {
        return this.convertList;
    }

    @NotNull
    public final PreferenceEntryInfo copy(int scene, @Nullable String title, @Nullable String desc, @Nullable List<PreferenceGroupInfo> tasteProfile, @Nullable List<? extends List<String>> splitGroup, @Nullable List<? extends Object> convertList) {
        return new PreferenceEntryInfo(scene, title, desc, tasteProfile, splitGroup, convertList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreferenceEntryInfo)) {
            return false;
        }
        PreferenceEntryInfo preferenceEntryInfo = (PreferenceEntryInfo) other;
        return this.scene == preferenceEntryInfo.scene && Intrinsics.b(this.title, preferenceEntryInfo.title) && Intrinsics.b(this.desc, preferenceEntryInfo.desc) && Intrinsics.b(this.tasteProfile, preferenceEntryInfo.tasteProfile) && Intrinsics.b(this.splitGroup, preferenceEntryInfo.splitGroup) && Intrinsics.b(this.convertList, preferenceEntryInfo.convertList);
    }

    @Nullable
    public final List<Object> getConvertList() {
        return this.convertList;
    }

    @Nullable
    public final String getDesc() {
        return this.desc;
    }

    public final int getScene() {
        return this.scene;
    }

    @Nullable
    public final List<List<String>> getSplitGroup() {
        return this.splitGroup;
    }

    @Nullable
    public final List<PreferenceGroupInfo> getTasteProfile() {
        return this.tasteProfile;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.scene) * 31;
        String str = this.title;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.desc;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<PreferenceGroupInfo> list = this.tasteProfile;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<List<String>> list2 = this.splitGroup;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<? extends Object> list3 = this.convertList;
        return iHashCode5 + (list3 != null ? list3.hashCode() : 0);
    }

    public final void setConvertList(@Nullable List<? extends Object> list) {
        this.convertList = list;
    }

    @NotNull
    public String toString() {
        int i2 = this.scene;
        String str = this.title;
        String str2 = this.desc;
        List<PreferenceGroupInfo> list = this.tasteProfile;
        List<List<String>> list2 = this.splitGroup;
        List<? extends Object> list3 = this.convertList;
        StringBuilder sbN = dv9.n(i2, "PreferenceEntryInfo(scene=", ", title=", str, ", desc=");
        js1.t(sbN, str2, ", tasteProfile=", list, ", splitGroup=");
        sbN.append(list2);
        sbN.append(", convertList=");
        sbN.append(list3);
        sbN.append(")");
        return sbN.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PreferenceEntryInfo(int i2, @Nullable String str, @Nullable String str2, @Nullable List<PreferenceGroupInfo> list, @Nullable List<? extends List<String>> list2, @Nullable List<? extends Object> list3) {
        this.scene = i2;
        this.title = str;
        this.desc = str2;
        this.tasteProfile = list;
        this.splitGroup = list2;
        this.convertList = list3;
    }
}
