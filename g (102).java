package com.newleaf.app.android.victor.cmsrn.bundle;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.zt0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u0003\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/newleaf/app/android/victor/cmsrn/bundle/g;", "", "", "a", "I", "b", "()I", "schemaVersion", "", "Lzt0;", "Ljava/util/List;", "()Ljava/util/List;", "bundles", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
final /* data */ class g {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("schemaVersion")
    private final int schemaVersion;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("bundles")
    @NotNull
    private final List<zt0> bundles;

    public g(ArrayList arrayList, int i2) {
        List<zt0> list = (i2 & 2) != 0 ? EmptyList.INSTANCE : arrayList;
        list.getClass();
        this.schemaVersion = 1;
        this.bundles = list;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getBundles() {
        return this.bundles;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getSchemaVersion() {
        return this.schemaVersion;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.schemaVersion == gVar.schemaVersion && Intrinsics.b(this.bundles, gVar.bundles);
    }

    public final int hashCode() {
        return this.bundles.hashCode() + (Integer.hashCode(this.schemaVersion) * 31);
    }

    public final String toString() {
        return "BundleIndexFile(schemaVersion=" + this.schemaVersion + ", bundles=" + this.bundles + ")";
    }

    public g() {
        this(null, 3);
    }
}
