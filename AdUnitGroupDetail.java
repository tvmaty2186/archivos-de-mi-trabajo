package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.dv9;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J3\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, d2 = {"Lcom/newleaf/app/android/victor/bean/AdUnitGroupDetail;", "Lcom/newleaf/app/android/victor/base/BaseBean;", HandleInvocationsFromAdViewer.KEY_AD_UNIT_ID, "", "userGroup", "groupList", "", "Lcom/newleaf/app/android/victor/bean/AdGroupDetail;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getAdUnitId", "()Ljava/lang/String;", "setAdUnitId", "(Ljava/lang/String;)V", "getUserGroup", "setUserGroup", "getGroupList", "()Ljava/util/List;", "setGroupList", "(Ljava/util/List;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AdUnitGroupDetail extends BaseBean {

    @Nullable
    private String adUnitId;

    @Nullable
    private List<AdGroupDetail> groupList;

    @Nullable
    private String userGroup;

    public /* synthetic */ AdUnitGroupDetail(String str, String str2, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdUnitGroupDetail copy$default(AdUnitGroupDetail adUnitGroupDetail, String str, String str2, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = adUnitGroupDetail.adUnitId;
        }
        if ((i2 & 2) != 0) {
            str2 = adUnitGroupDetail.userGroup;
        }
        if ((i2 & 4) != 0) {
            list = adUnitGroupDetail.groupList;
        }
        return adUnitGroupDetail.copy(str, str2, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserGroup() {
        return this.userGroup;
    }

    @Nullable
    public final List<AdGroupDetail> component3() {
        return this.groupList;
    }

    @NotNull
    public final AdUnitGroupDetail copy(@Nullable String adUnitId, @Nullable String userGroup, @Nullable List<AdGroupDetail> groupList) {
        return new AdUnitGroupDetail(adUnitId, userGroup, groupList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdUnitGroupDetail)) {
            return false;
        }
        AdUnitGroupDetail adUnitGroupDetail = (AdUnitGroupDetail) other;
        return Intrinsics.b(this.adUnitId, adUnitGroupDetail.adUnitId) && Intrinsics.b(this.userGroup, adUnitGroupDetail.userGroup) && Intrinsics.b(this.groupList, adUnitGroupDetail.groupList);
    }

    @Nullable
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    @Nullable
    public final List<AdGroupDetail> getGroupList() {
        return this.groupList;
    }

    @Nullable
    public final String getUserGroup() {
        return this.userGroup;
    }

    public int hashCode() {
        String str = this.adUnitId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.userGroup;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<AdGroupDetail> list = this.groupList;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final void setAdUnitId(@Nullable String str) {
        this.adUnitId = str;
    }

    public final void setGroupList(@Nullable List<AdGroupDetail> list) {
        this.groupList = list;
    }

    public final void setUserGroup(@Nullable String str) {
        this.userGroup = str;
    }

    @NotNull
    public String toString() {
        String str = this.adUnitId;
        String str2 = this.userGroup;
        return dv9.m(dv9.o("AdUnitGroupDetail(adUnitId=", str, ", userGroup=", str2, ", groupList="), this.groupList, ")");
    }

    public AdUnitGroupDetail(@Nullable String str, @Nullable String str2, @Nullable List<AdGroupDetail> list) {
        this.adUnitId = str;
        this.userGroup = str2;
        this.groupList = list;
    }

    public AdUnitGroupDetail() {
        this(null, null, null, 7, null);
    }
}
