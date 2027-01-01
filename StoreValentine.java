package com.newleaf.app.android.victor.profile.store;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/newleaf/app/android/victor/profile/store/StoreValentine;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "activityName", "", "<init>", "(Ljava/lang/String;)V", "getActivityName", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StoreValentine extends BaseBean {

    @Nullable
    private final String activityName;

    public /* synthetic */ StoreValentine(String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str);
    }

    public static /* synthetic */ StoreValentine copy$default(StoreValentine storeValentine, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = storeValentine.activityName;
        }
        return storeValentine.copy(str);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getActivityName() {
        return this.activityName;
    }

    @NotNull
    public final StoreValentine copy(@Nullable String activityName) {
        return new StoreValentine(activityName);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof StoreValentine) && Intrinsics.b(this.activityName, ((StoreValentine) other).activityName);
    }

    @Nullable
    public final String getActivityName() {
        return this.activityName;
    }

    public int hashCode() {
        String str = this.activityName;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public String toString() {
        return yz0.h("StoreValentine(activityName=", this.activityName, ")");
    }

    public StoreValentine(@Nullable String str) {
        this.activityName = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StoreValentine() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
