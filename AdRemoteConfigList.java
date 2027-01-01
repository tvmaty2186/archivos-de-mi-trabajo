package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.qub;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\u000b\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fHÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0014"}, d2 = {"Lcom/newleaf/app/android/victor/bean/AdRemoteConfigList;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "adUnitGroups", "", "Lcom/newleaf/app/android/victor/bean/AdUnitGroupDetail;", "<init>", "(Ljava/util/List;)V", "getAdUnitGroups", "()Ljava/util/List;", "setAdUnitGroups", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AdRemoteConfigList extends BaseBean {

    @Nullable
    private List<AdUnitGroupDetail> adUnitGroups;

    public /* synthetic */ AdRemoteConfigList(List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AdRemoteConfigList copy$default(AdRemoteConfigList adRemoteConfigList, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = adRemoteConfigList.adUnitGroups;
        }
        return adRemoteConfigList.copy(list);
    }

    @Nullable
    public final List<AdUnitGroupDetail> component1() {
        return this.adUnitGroups;
    }

    @NotNull
    public final AdRemoteConfigList copy(@Nullable List<AdUnitGroupDetail> adUnitGroups) {
        return new AdRemoteConfigList(adUnitGroups);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AdRemoteConfigList) && Intrinsics.b(this.adUnitGroups, ((AdRemoteConfigList) other).adUnitGroups);
    }

    @Nullable
    public final List<AdUnitGroupDetail> getAdUnitGroups() {
        return this.adUnitGroups;
    }

    public int hashCode() {
        List<AdUnitGroupDetail> list = this.adUnitGroups;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final void setAdUnitGroups(@Nullable List<AdUnitGroupDetail> list) {
        this.adUnitGroups = list;
    }

    @NotNull
    public String toString() {
        return qub.g("AdRemoteConfigList(adUnitGroups=", ")", this.adUnitGroups);
    }

    public AdRemoteConfigList(@Nullable List<AdUnitGroupDetail> list) {
        this.adUnitGroups = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AdRemoteConfigList() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
