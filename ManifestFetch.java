package com.newleaf.app.android.victor.cmsrn.manifest;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\"\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u001b\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006HÆ\u0003J5\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u001a\b\u0002\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0007HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR#\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\b0\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/newleaf/app/android/victor/cmsrn/manifest/ManifestFetch;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "entries", "", "Lcom/newleaf/app/android/victor/cmsrn/manifest/ManifestEntry;", "toDelete", "", "", "", "<init>", "(Ljava/util/List;Ljava/util/Map;)V", "getEntries", "()Ljava/util/List;", "getToDelete", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ManifestFetch extends BaseBean {

    @NotNull
    private final List<ManifestEntry> entries;

    @NotNull
    private final Map<String, Set<String>> toDelete;

    /* JADX WARN: Multi-variable type inference failed */
    public ManifestFetch(@NotNull List<ManifestEntry> list, @NotNull Map<String, ? extends Set<String>> map) {
        list.getClass();
        map.getClass();
        this.entries = list;
        this.toDelete = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ManifestFetch copy$default(ManifestFetch manifestFetch, List list, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = manifestFetch.entries;
        }
        if ((i2 & 2) != 0) {
            map = manifestFetch.toDelete;
        }
        return manifestFetch.copy(list, map);
    }

    @NotNull
    public final List<ManifestEntry> component1() {
        return this.entries;
    }

    @NotNull
    public final Map<String, Set<String>> component2() {
        return this.toDelete;
    }

    @NotNull
    public final ManifestFetch copy(@NotNull List<ManifestEntry> entries, @NotNull Map<String, ? extends Set<String>> toDelete) {
        entries.getClass();
        toDelete.getClass();
        return new ManifestFetch(entries, toDelete);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManifestFetch)) {
            return false;
        }
        ManifestFetch manifestFetch = (ManifestFetch) other;
        return Intrinsics.b(this.entries, manifestFetch.entries) && Intrinsics.b(this.toDelete, manifestFetch.toDelete);
    }

    @NotNull
    public final List<ManifestEntry> getEntries() {
        return this.entries;
    }

    @NotNull
    public final Map<String, Set<String>> getToDelete() {
        return this.toDelete;
    }

    public int hashCode() {
        return this.toDelete.hashCode() + (this.entries.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "ManifestFetch(entries=" + this.entries + ", toDelete=" + this.toDelete + ")";
    }

    public /* synthetic */ ManifestFetch(List list, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i2 & 2) != 0 ? kotlin.collections.b.d() : map);
    }
}
