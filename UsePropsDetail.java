package com.newleaf.app.android.victor.profile.myprops;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.qub;
import defpackage.v10;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b%\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0005HÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\u0005HÆ\u0003J\t\u0010*\u001a\u00020\u0005HÆ\u0003J\t\u0010+\u001a\u00020\u0005HÆ\u0003J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\fHÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jg\u0010/\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u00100\u001a\u00020\f2\b\u00101\u001a\u0004\u0018\u000102HÖ\u0083\u0004J\n\u00103\u001a\u00020\u0005HÖ\u0081\u0004J\n\u00104\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001e\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R\u001e\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010\u0017R\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\"\"\u0004\b#\u0010$R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0011¨\u00065"}, d2 = {"Lcom/newleaf/app/android/victor/profile/myprops/UsePropsDetail;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "title", "", "num", "", "propsType", "expiredAt", "flowType", "usedAt", "addTime", "isExpired", "", RewardPlus.ICON, "<init>", "(Ljava/lang/String;IIIIIIZLjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getNum", "()I", "setNum", "(I)V", "getPropsType", "setPropsType", "getExpiredAt", "setExpiredAt", "getFlowType", "setFlowType", "getUsedAt", "setUsedAt", "getAddTime", "setAddTime", "()Z", "setExpired", "(Z)V", "getIcon", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class UsePropsDetail extends BaseBean {
    private int addTime;
    private int expiredAt;

    @SerializedName("flow_type")
    private int flowType;

    @Nullable
    private final String icon;
    private boolean isExpired;
    private int num;

    @SerializedName("props_type")
    private int propsType;

    @Nullable
    private String title;
    private int usedAt;

    public UsePropsDetail(@Nullable String str, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, @Nullable String str2) {
        this.title = str;
        this.num = i2;
        this.propsType = i3;
        this.expiredAt = i4;
        this.flowType = i5;
        this.usedAt = i6;
        this.addTime = i7;
        this.isExpired = z;
        this.icon = str2;
    }

    public static /* synthetic */ UsePropsDetail copy$default(UsePropsDetail usePropsDetail, String str, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, String str2, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            str = usePropsDetail.title;
        }
        if ((i8 & 2) != 0) {
            i2 = usePropsDetail.num;
        }
        if ((i8 & 4) != 0) {
            i3 = usePropsDetail.propsType;
        }
        if ((i8 & 8) != 0) {
            i4 = usePropsDetail.expiredAt;
        }
        if ((i8 & 16) != 0) {
            i5 = usePropsDetail.flowType;
        }
        if ((i8 & 32) != 0) {
            i6 = usePropsDetail.usedAt;
        }
        if ((i8 & 64) != 0) {
            i7 = usePropsDetail.addTime;
        }
        if ((i8 & 128) != 0) {
            z = usePropsDetail.isExpired;
        }
        if ((i8 & 256) != 0) {
            str2 = usePropsDetail.icon;
        }
        boolean z2 = z;
        String str3 = str2;
        int i9 = i6;
        int i10 = i7;
        int i11 = i5;
        int i12 = i3;
        return usePropsDetail.copy(str, i2, i12, i4, i11, i9, i10, z2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getNum() {
        return this.num;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPropsType() {
        return this.propsType;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getExpiredAt() {
        return this.expiredAt;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getFlowType() {
        return this.flowType;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getUsedAt() {
        return this.usedAt;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getAddTime() {
        return this.addTime;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getIsExpired() {
        return this.isExpired;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    @NotNull
    public final UsePropsDetail copy(@Nullable String title, int num, int propsType, int expiredAt, int flowType, int usedAt, int addTime, boolean isExpired, @Nullable String icon) {
        return new UsePropsDetail(title, num, propsType, expiredAt, flowType, usedAt, addTime, isExpired, icon);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UsePropsDetail)) {
            return false;
        }
        UsePropsDetail usePropsDetail = (UsePropsDetail) other;
        return Intrinsics.b(this.title, usePropsDetail.title) && this.num == usePropsDetail.num && this.propsType == usePropsDetail.propsType && this.expiredAt == usePropsDetail.expiredAt && this.flowType == usePropsDetail.flowType && this.usedAt == usePropsDetail.usedAt && this.addTime == usePropsDetail.addTime && this.isExpired == usePropsDetail.isExpired && Intrinsics.b(this.icon, usePropsDetail.icon);
    }

    public final int getAddTime() {
        return this.addTime;
    }

    public final int getExpiredAt() {
        return this.expiredAt;
    }

    public final int getFlowType() {
        return this.flowType;
    }

    @Nullable
    public final String getIcon() {
        return this.icon;
    }

    public final int getNum() {
        return this.num;
    }

    public final int getPropsType() {
        return this.propsType;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public final int getUsedAt() {
        return this.usedAt;
    }

    public int hashCode() {
        String str = this.title;
        int iA = qub.a(ij6.d(this.addTime, ij6.d(this.usedAt, ij6.d(this.flowType, ij6.d(this.expiredAt, ij6.d(this.propsType, ij6.d(this.num, (str == null ? 0 : str.hashCode()) * 31, 31), 31), 31), 31), 31), 31), 31, this.isExpired);
        String str2 = this.icon;
        return iA + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean isExpired() {
        return this.isExpired;
    }

    public final void setAddTime(int i2) {
        this.addTime = i2;
    }

    public final void setExpired(boolean z) {
        this.isExpired = z;
    }

    public final void setExpiredAt(int i2) {
        this.expiredAt = i2;
    }

    public final void setFlowType(int i2) {
        this.flowType = i2;
    }

    public final void setNum(int i2) {
        this.num = i2;
    }

    public final void setPropsType(int i2) {
        this.propsType = i2;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    public final void setUsedAt(int i2) {
        this.usedAt = i2;
    }

    @NotNull
    public String toString() {
        String str = this.title;
        int i2 = this.num;
        int i3 = this.propsType;
        int i4 = this.expiredAt;
        int i5 = this.flowType;
        int i6 = this.usedAt;
        int i7 = this.addTime;
        boolean z = this.isExpired;
        String str2 = this.icon;
        StringBuilder sbL = v10.l(i2, "UsePropsDetail(title=", str, ", num=", ", propsType=");
        dv9.r(i3, i4, ", expiredAt=", ", flowType=", sbL);
        dv9.r(i5, i6, ", usedAt=", ", addTime=", sbL);
        sbL.append(i7);
        sbL.append(", isExpired=");
        sbL.append(z);
        sbL.append(", icon=");
        return dv9.l(sbL, str2, ")");
    }

    public /* synthetic */ UsePropsDetail(String str, int i2, int i3, int i4, int i5, int i6, int i7, boolean z, String str2, int i8, DefaultConstructorMarker defaultConstructorMarker) {
        this((i8 & 1) != 0 ? "" : str, i2, i3, i4, i5, i6, i7, z, str2);
    }
}
