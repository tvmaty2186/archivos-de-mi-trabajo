package com.newleaf.app.android.victor.marketing.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ>\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u001cHÖ\u0081\u0004J\n\u0010\u001d\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u001e"}, d2 = {"Lcom/newleaf/app/android/victor/marketing/bean/LotteryFloatingInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "drawId", "", "floatUrl", "floatWidth", "", "floatHeight", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;)V", "getDrawId", "()Ljava/lang/String;", "getFloatUrl", "getFloatWidth", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getFloatHeight", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Float;)Lcom/newleaf/app/android/victor/marketing/bean/LotteryFloatingInfo;", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class LotteryFloatingInfo extends BaseBean {

    @SerializedName("draw_id")
    @Nullable
    private final String drawId;

    @SerializedName("float_height")
    @Nullable
    private final Float floatHeight;

    @SerializedName("float_url")
    @Nullable
    private final String floatUrl;

    @SerializedName("float_width")
    @Nullable
    private final Float floatWidth;

    public /* synthetic */ LotteryFloatingInfo(String str, String str2, Float f, Float f2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i2 & 4) != 0 ? null : f, (i2 & 8) != 0 ? null : f2);
    }

    public static /* synthetic */ LotteryFloatingInfo copy$default(LotteryFloatingInfo lotteryFloatingInfo, String str, String str2, Float f, Float f2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = lotteryFloatingInfo.drawId;
        }
        if ((i2 & 2) != 0) {
            str2 = lotteryFloatingInfo.floatUrl;
        }
        if ((i2 & 4) != 0) {
            f = lotteryFloatingInfo.floatWidth;
        }
        if ((i2 & 8) != 0) {
            f2 = lotteryFloatingInfo.floatHeight;
        }
        return lotteryFloatingInfo.copy(str, str2, f, f2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDrawId() {
        return this.drawId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFloatUrl() {
        return this.floatUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Float getFloatWidth() {
        return this.floatWidth;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Float getFloatHeight() {
        return this.floatHeight;
    }

    @NotNull
    public final LotteryFloatingInfo copy(@Nullable String drawId, @Nullable String floatUrl, @Nullable Float floatWidth, @Nullable Float floatHeight) {
        return new LotteryFloatingInfo(drawId, floatUrl, floatWidth, floatHeight);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LotteryFloatingInfo)) {
            return false;
        }
        LotteryFloatingInfo lotteryFloatingInfo = (LotteryFloatingInfo) other;
        return Intrinsics.b(this.drawId, lotteryFloatingInfo.drawId) && Intrinsics.b(this.floatUrl, lotteryFloatingInfo.floatUrl) && Intrinsics.b(this.floatWidth, lotteryFloatingInfo.floatWidth) && Intrinsics.b(this.floatHeight, lotteryFloatingInfo.floatHeight);
    }

    @Nullable
    public final String getDrawId() {
        return this.drawId;
    }

    @Nullable
    public final Float getFloatHeight() {
        return this.floatHeight;
    }

    @Nullable
    public final String getFloatUrl() {
        return this.floatUrl;
    }

    @Nullable
    public final Float getFloatWidth() {
        return this.floatWidth;
    }

    public int hashCode() {
        String str = this.drawId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.floatUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f = this.floatWidth;
        int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.floatHeight;
        return iHashCode3 + (f2 != null ? f2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.drawId;
        String str2 = this.floatUrl;
        Float f = this.floatWidth;
        Float f2 = this.floatHeight;
        StringBuilder sbO = dv9.o("LotteryFloatingInfo(drawId=", str, ", floatUrl=", str2, ", floatWidth=");
        sbO.append(f);
        sbO.append(", floatHeight=");
        sbO.append(f2);
        sbO.append(")");
        return sbO.toString();
    }

    public LotteryFloatingInfo(@Nullable String str, @Nullable String str2, @Nullable Float f, @Nullable Float f2) {
        this.drawId = str;
        this.floatUrl = str2;
        this.floatWidth = f;
        this.floatHeight = f2;
    }
}
