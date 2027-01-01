package com.newleaf.app.android.victor.profile.myprops;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.qub;
import defpackage.v10;
import defpackage.wa8;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u0000 42\u00020\u0001:\u00015BQ\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0010J\u0010\u0010\u0016\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0018\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0010J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0010Jh\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0010J\u0010\u0010\u001d\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0012J\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eHÖ\u0003¢\u0006\u0004\b!\u0010\"R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0010\"\u0004\b%\u0010&R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u0012\"\u0004\b)\u0010*R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010'\u001a\u0004\b+\u0010\u0012\"\u0004\b,\u0010*R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010'\u001a\u0004\b-\u0010\u0012\"\u0004\b.\u0010*R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010#\u001a\u0004\b/\u0010\u0010R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00100\u001a\u0004\b1\u0010\u0017R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010#\u001a\u0004\b2\u0010\u0010R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010#\u001a\u0004\b3\u0010\u0010¨\u00066"}, d2 = {"Lcom/newleaf/app/android/victor/profile/myprops/PropsDetail;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "", "typeName", "", "type", "num", "expireTime", "vote_id", "", "updateAt", RewardPlus.ICON, "small_icon", "<init>", "(Ljava/lang/String;IIILjava/lang/String;JLjava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()I", "component3", "component4", "component5", "component6", "()J", "component7", "component8", "copy", "(Ljava/lang/String;IIILjava/lang/String;JLjava/lang/String;Ljava/lang/String;)Lcom/newleaf/app/android/victor/profile/myprops/PropsDetail;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTypeName", "setTypeName", "(Ljava/lang/String;)V", "I", "getType", "setType", "(I)V", "getNum", "setNum", "getExpireTime", "setExpireTime", "getVote_id", "J", "getUpdateAt", "getIcon", "getSmall_icon", "Companion", "wa8", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PropsDetail extends BaseBean {

    @NotNull
    public static final wa8 Companion = new wa8();
    public static final int TYPE_INTERACT = 1;
    public static final int TYPE_VOTE = 3;

    @SerializedName("expire_time")
    private int expireTime;

    @Nullable
    private final String icon;
    private int num;

    @Nullable
    private final String small_icon;
    private int type;

    @SerializedName("type_name")
    @Nullable
    private String typeName;
    private final long updateAt;

    @Nullable
    private final String vote_id;

    public PropsDetail(@Nullable String str, int i2, int i3, int i4, @Nullable String str2, long j, @Nullable String str3, @Nullable String str4) {
        this.typeName = str;
        this.type = i2;
        this.num = i3;
        this.expireTime = i4;
        this.vote_id = str2;
        this.updateAt = j;
        this.icon = str3;
        this.small_icon = str4;
    }

    public static /* synthetic */ PropsDetail copy$default(PropsDetail propsDetail, String str, int i2, int i3, int i4, String str2, long j, String str3, String str4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            str = propsDetail.typeName;
        }
        if ((i5 & 2) != 0) {
            i2 = propsDetail.type;
        }
        if ((i5 & 4) != 0) {
            i3 = propsDetail.num;
        }
        if ((i5 & 8) != 0) {
            i4 = propsDetail.expireTime;
        }
        if ((i5 & 16) != 0) {
            str2 = propsDetail.vote_id;
        }
        if ((i5 & 32) != 0) {
            j = propsDetail.updateAt;
        }
        if ((i5 & 64) != 0) {
            str3 = propsDetail.icon;
        }
        if ((i5 & 128) != 0) {
            str4 = propsDetail.small_icon;
        }
        long j2 = j;
        int i6 = i4;
        String str5 = str2;
        int i7 = i3;
        return propsDetail.copy(str, i2, i7, i6, str5, j2, str3, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTypeName() {
        return this.typeName;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getNum() {
        return this.num;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getExpireTime() {
        return this.expireTime;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVote_id() {
        return this.vote_id;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getUpdateAt() {
        return this.updateAt;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getSmall_icon() {
        return this.small_icon;
    }

    @NotNull
    public final PropsDetail copy(@Nullable String typeName, int type, int num, int expireTime, @Nullable String vote_id, long updateAt, @Nullable String icon, @Nullable String small_icon) {
        return new PropsDetail(typeName, type, num, expireTime, vote_id, updateAt, icon, small_icon);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropsDetail)) {
            return false;
        }
        PropsDetail propsDetail = (PropsDetail) other;
        return Intrinsics.b(this.typeName, propsDetail.typeName) && this.type == propsDetail.type && this.num == propsDetail.num && this.expireTime == propsDetail.expireTime && Intrinsics.b(this.vote_id, propsDetail.vote_id) && this.updateAt == propsDetail.updateAt && Intrinsics.b(this.icon, propsDetail.icon) && Intrinsics.b(this.small_icon, propsDetail.small_icon);
    }

    public final int getExpireTime() {
        return this.expireTime;
    }

    @Nullable
    public final String getIcon() {
        return this.icon;
    }

    public final int getNum() {
        return this.num;
    }

    @Nullable
    public final String getSmall_icon() {
        return this.small_icon;
    }

    public final int getType() {
        return this.type;
    }

    @Nullable
    public final String getTypeName() {
        return this.typeName;
    }

    public final long getUpdateAt() {
        return this.updateAt;
    }

    @Nullable
    public final String getVote_id() {
        return this.vote_id;
    }

    public int hashCode() {
        String str = this.typeName;
        int iD = ij6.d(this.expireTime, ij6.d(this.num, ij6.d(this.type, (str == null ? 0 : str.hashCode()) * 31, 31), 31), 31);
        String str2 = this.vote_id;
        int iC = y02.c((iD + (str2 == null ? 0 : str2.hashCode())) * 31, 31, this.updateAt);
        String str3 = this.icon;
        int iHashCode = (iC + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.small_icon;
        return iHashCode + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setExpireTime(int i2) {
        this.expireTime = i2;
    }

    public final void setNum(int i2) {
        this.num = i2;
    }

    public final void setType(int i2) {
        this.type = i2;
    }

    public final void setTypeName(@Nullable String str) {
        this.typeName = str;
    }

    @NotNull
    public String toString() {
        String str = this.typeName;
        int i2 = this.type;
        int i3 = this.num;
        int i4 = this.expireTime;
        String str2 = this.vote_id;
        long j = this.updateAt;
        String str3 = this.icon;
        String str4 = this.small_icon;
        StringBuilder sbL = v10.l(i2, "PropsDetail(typeName=", str, ", type=", ", num=");
        dv9.r(i3, i4, ", expireTime=", ", vote_id=", sbL);
        qub.y(sbL, str2, ", updateAt=", j);
        dv9.x(sbL, ", icon=", str3, ", small_icon=", str4);
        sbL.append(")");
        return sbL.toString();
    }

    public /* synthetic */ PropsDetail(String str, int i2, int i3, int i4, String str2, long j, String str3, String str4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? "" : str, i2, i3, i4, str2, j, str3, str4);
    }
}
