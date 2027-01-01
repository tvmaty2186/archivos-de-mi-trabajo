package com.newleaf.app.android.victor.bean;

import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/newleaf/app/android/victor/bean/SdkTypeResponseBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "startAdSwitch", "Lcom/newleaf/app/android/victor/bean/StartAdSwitch;", "<init>", "(Lcom/newleaf/app/android/victor/bean/StartAdSwitch;)V", "getStartAdSwitch", "()Lcom/newleaf/app/android/victor/bean/StartAdSwitch;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SdkTypeResponseBean extends BaseBean {

    @SerializedName("start_ad_switch")
    @Nullable
    private final StartAdSwitch startAdSwitch;

    public /* synthetic */ SdkTypeResponseBean(StartAdSwitch startAdSwitch, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? null : startAdSwitch);
    }

    public static /* synthetic */ SdkTypeResponseBean copy$default(SdkTypeResponseBean sdkTypeResponseBean, StartAdSwitch startAdSwitch, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            startAdSwitch = sdkTypeResponseBean.startAdSwitch;
        }
        return sdkTypeResponseBean.copy(startAdSwitch);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final StartAdSwitch getStartAdSwitch() {
        return this.startAdSwitch;
    }

    @NotNull
    public final SdkTypeResponseBean copy(@Nullable StartAdSwitch startAdSwitch) {
        return new SdkTypeResponseBean(startAdSwitch);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SdkTypeResponseBean) && Intrinsics.b(this.startAdSwitch, ((SdkTypeResponseBean) other).startAdSwitch);
    }

    @Nullable
    public final StartAdSwitch getStartAdSwitch() {
        return this.startAdSwitch;
    }

    public int hashCode() {
        StartAdSwitch startAdSwitch = this.startAdSwitch;
        if (startAdSwitch == null) {
            return 0;
        }
        return startAdSwitch.hashCode();
    }

    @NotNull
    public String toString() {
        return "SdkTypeResponseBean(startAdSwitch=" + this.startAdSwitch + ")";
    }

    public SdkTypeResponseBean(@Nullable StartAdSwitch startAdSwitch) {
        this.startAdSwitch = startAdSwitch;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SdkTypeResponseBean() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
