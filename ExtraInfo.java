package com.newleaf.app.android.victor.notification;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0005HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/newleaf/app/android/victor/notification/ExtraInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "isSign", "", "extra", "", "<init>", "(ILjava/lang/String;)V", "()I", "setSign", "(I)V", "getExtra", "()Ljava/lang/String;", "setExtra", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ExtraInfo extends BaseBean {

    @SerializedName("extra")
    @Nullable
    private String extra;

    @SerializedName("is_sign")
    private int isSign;

    public /* synthetic */ ExtraInfo(int i2, String str, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, (i3 & 2) != 0 ? null : str);
    }

    public static /* synthetic */ ExtraInfo copy$default(ExtraInfo extraInfo, int i2, String str, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i2 = extraInfo.isSign;
        }
        if ((i3 & 2) != 0) {
            str = extraInfo.extra;
        }
        return extraInfo.copy(i2, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getIsSign() {
        return this.isSign;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getExtra() {
        return this.extra;
    }

    @NotNull
    public final ExtraInfo copy(int isSign, @Nullable String extra) {
        return new ExtraInfo(isSign, extra);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExtraInfo)) {
            return false;
        }
        ExtraInfo extraInfo = (ExtraInfo) other;
        return this.isSign == extraInfo.isSign && Intrinsics.b(this.extra, extraInfo.extra);
    }

    @Nullable
    public final String getExtra() {
        return this.extra;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.isSign) * 31;
        String str = this.extra;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final int isSign() {
        return this.isSign;
    }

    public final void setExtra(@Nullable String str) {
        this.extra = str;
    }

    public final void setSign(int i2) {
        this.isSign = i2;
    }

    @NotNull
    public String toString() {
        return "ExtraInfo(isSign=" + this.isSign + ", extra=" + this.extra + ")";
    }

    public ExtraInfo(int i2, @Nullable String str) {
        this.isSign = i2;
        this.extra = str;
    }
}
