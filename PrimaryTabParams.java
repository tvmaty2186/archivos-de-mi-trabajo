package com.newleaf.app.android.victor.webReward;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.v10;
import defpackage.ya6;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002B3\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0004HÆ\u0003J7\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0006\u0010\u0016\u001a\u00020\u0006J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0004HÖ\u0081\u0004J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0006R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\f¨\u0006\""}, d2 = {"Lcom/newleaf/app/android/victor/webReward/PrimaryTabParams;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "Landroid/os/Parcelable;", "tabName", "", "homeFirstTableId", "", "homeSecondTableId", "myListTableName", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getTabName", "()Ljava/lang/String;", "getHomeFirstTableId", "()I", "getHomeSecondTableId", "getMyListTableName", "component1", "component2", "component3", "component4", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PrimaryTabParams extends BaseBean implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<PrimaryTabParams> CREATOR = new ya6(29);
    private final int homeFirstTableId;

    @Nullable
    private final String homeSecondTableId;

    @Nullable
    private final String myListTableName;

    @Nullable
    private final String tabName;

    public /* synthetic */ PrimaryTabParams(String str, int i2, String str2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? -1 : i2, (i3 & 4) != 0 ? "" : str2, (i3 & 8) != 0 ? "" : str3);
    }

    public static /* synthetic */ PrimaryTabParams copy$default(PrimaryTabParams primaryTabParams, String str, int i2, String str2, String str3, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = primaryTabParams.tabName;
        }
        if ((i3 & 2) != 0) {
            i2 = primaryTabParams.homeFirstTableId;
        }
        if ((i3 & 4) != 0) {
            str2 = primaryTabParams.homeSecondTableId;
        }
        if ((i3 & 8) != 0) {
            str3 = primaryTabParams.myListTableName;
        }
        return primaryTabParams.copy(str, i2, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTabName() {
        return this.tabName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getHomeFirstTableId() {
        return this.homeFirstTableId;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getHomeSecondTableId() {
        return this.homeSecondTableId;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getMyListTableName() {
        return this.myListTableName;
    }

    @NotNull
    public final PrimaryTabParams copy(@Nullable String tabName, int homeFirstTableId, @Nullable String homeSecondTableId, @Nullable String myListTableName) {
        return new PrimaryTabParams(tabName, homeFirstTableId, homeSecondTableId, myListTableName);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PrimaryTabParams)) {
            return false;
        }
        PrimaryTabParams primaryTabParams = (PrimaryTabParams) other;
        return Intrinsics.b(this.tabName, primaryTabParams.tabName) && this.homeFirstTableId == primaryTabParams.homeFirstTableId && Intrinsics.b(this.homeSecondTableId, primaryTabParams.homeSecondTableId) && Intrinsics.b(this.myListTableName, primaryTabParams.myListTableName);
    }

    public final int getHomeFirstTableId() {
        return this.homeFirstTableId;
    }

    @Nullable
    public final String getHomeSecondTableId() {
        return this.homeSecondTableId;
    }

    @Nullable
    public final String getMyListTableName() {
        return this.myListTableName;
    }

    @Nullable
    public final String getTabName() {
        return this.tabName;
    }

    public int hashCode() {
        String str = this.tabName;
        int iD = ij6.d(this.homeFirstTableId, (str == null ? 0 : str.hashCode()) * 31, 31);
        String str2 = this.homeSecondTableId;
        int iHashCode = (iD + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.myListTableName;
        return iHashCode + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.tabName;
        int i2 = this.homeFirstTableId;
        return v10.j(v10.l(i2, "PrimaryTabParams(tabName=", str, ", homeFirstTableId=", ", homeSecondTableId="), this.homeSecondTableId, ", myListTableName=", this.myListTableName, ")");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.tabName);
        dest.writeInt(this.homeFirstTableId);
        dest.writeString(this.homeSecondTableId);
        dest.writeString(this.myListTableName);
    }

    public PrimaryTabParams(@Nullable String str, int i2, @Nullable String str2, @Nullable String str3) {
        this.tabName = str;
        this.homeFirstTableId = i2;
        this.homeSecondTableId = str2;
        this.myListTableName = str3;
    }
}
