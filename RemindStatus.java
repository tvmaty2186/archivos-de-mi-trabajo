package com.newleaf.app.android.victor.hall.foryou.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/newleaf/app/android/victor/hall/foryou/bean/RemindStatus;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "isReminded", "", "couponsStatus", "", "<init>", "(ZI)V", "()Z", "getCouponsStatus", "()I", "component1", "component2", "copy", "equals", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RemindStatus extends BaseBean {
    private final int couponsStatus;
    private final boolean isReminded;

    public /* synthetic */ RemindStatus(boolean z, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? false : z, (i3 & 2) != 0 ? 0 : i2);
    }

    public static /* synthetic */ RemindStatus copy$default(RemindStatus remindStatus, boolean z, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = remindStatus.isReminded;
        }
        if ((i3 & 2) != 0) {
            i2 = remindStatus.couponsStatus;
        }
        return remindStatus.copy(z, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsReminded() {
        return this.isReminded;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCouponsStatus() {
        return this.couponsStatus;
    }

    @NotNull
    public final RemindStatus copy(boolean isReminded, int couponsStatus) {
        return new RemindStatus(isReminded, couponsStatus);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemindStatus)) {
            return false;
        }
        RemindStatus remindStatus = (RemindStatus) other;
        return this.isReminded == remindStatus.isReminded && this.couponsStatus == remindStatus.couponsStatus;
    }

    public final int getCouponsStatus() {
        return this.couponsStatus;
    }

    public int hashCode() {
        return Integer.hashCode(this.couponsStatus) + (Boolean.hashCode(this.isReminded) * 31);
    }

    public final boolean isReminded() {
        return this.isReminded;
    }

    @NotNull
    public String toString() {
        return "RemindStatus(isReminded=" + this.isReminded + ", couponsStatus=" + this.couponsStatus + ")";
    }

    public RemindStatus(boolean z, int i2) {
        this.isReminded = z;
        this.couponsStatus = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RemindStatus() {
        this(false, 0 == true ? 1 : 0, 3, null);
    }
}
