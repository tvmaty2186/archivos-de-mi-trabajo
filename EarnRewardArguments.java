package com.newleaf.app.android.victor.rewards.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.ec7;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\t\u001a\u00020\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\nR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0010"}, d2 = {"Lcom/newleaf/app/android/victor/rewards/bean/EarnRewardArguments;", "Landroid/os/Parcelable;", "showGuide", "", "<init>", "(Ljava/lang/String;)V", "getShowGuide", "()Ljava/lang/String;", "setShowGuide", "describeContents", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class EarnRewardArguments implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<EarnRewardArguments> CREATOR = new ec7(21);

    @Nullable
    private String showGuide;

    public /* synthetic */ EarnRewardArguments(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Nullable
    public final String getShowGuide() {
        return this.showGuide;
    }

    public final void setShowGuide(@Nullable String str) {
        this.showGuide = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeString(this.showGuide);
    }

    public EarnRewardArguments(@Nullable String str) {
        this.showGuide = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EarnRewardArguments() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
