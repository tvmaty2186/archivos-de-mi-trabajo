package com.newleaf.app.android.victor.cmsrn.bundle;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0082\b\u0018\u00002\u00020\u0001R&\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/newleaf/app/android/victor/cmsrn/bundle/h;", "", "", "", "a", "Ljava/util/Map;", "()Ljava/util/Map;", "hashSum", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
final /* data */ class h {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("hashSum")
    @NotNull
    private final Map<String, String> hashSum = kotlin.collections.b.d();

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Map getHashSum() {
        return this.hashSum;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof h) && Intrinsics.b(this.hashSum, ((h) obj).hashSum);
    }

    public final int hashCode() {
        return this.hashSum.hashCode();
    }

    public final String toString() {
        return "BundleMeta(hashSum=" + this.hashSum + ")";
    }
}
