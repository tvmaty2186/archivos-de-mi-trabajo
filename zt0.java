package defpackage;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\n\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R\u001a\u0010\f\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0004\u001a\u0004\b\u000b\u0010\u0006R\u001a\u0010\u0011\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\u00020\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u0014"}, d2 = {"Lzt0;", "", "", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/String;", "name", "b", "f", "version", "c", "jsMd5", "", "J", "getInstalledAt", "()J", "installedAt", "e", TJAdUnitConstants.String.SIZE, MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class zt0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("name")
    @NotNull
    private final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("version")
    @NotNull
    private final String version;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("jsMd5")
    @NotNull
    private final String jsMd5;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("installedAt")
    private final long installedAt;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @SerializedName(TJAdUnitConstants.String.SIZE)
    private final long size;

    public zt0(long j, long j2, String str, String str2, String str3) {
        str2.getClass();
        this.name = str;
        this.version = str2;
        this.jsMd5 = str3;
        this.installedAt = j;
        this.size = j2;
    }

    public static zt0 b(zt0 zt0Var, long j) {
        String str = zt0Var.name;
        String str2 = zt0Var.version;
        String str3 = zt0Var.jsMd5;
        long j2 = zt0Var.installedAt;
        str.getClass();
        str2.getClass();
        str3.getClass();
        return new zt0(j2, j, str, str2, str3);
    }

    public final Pair a() {
        Regex regex = au0.d;
        return n39.z(this.name);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getJsMd5() {
        return this.jsMd5;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zt0)) {
            return false;
        }
        zt0 zt0Var = (zt0) obj;
        return Intrinsics.b(this.name, zt0Var.name) && Intrinsics.b(this.version, zt0Var.version) && Intrinsics.b(this.jsMd5, zt0Var.jsMd5) && this.installedAt == zt0Var.installedAt && this.size == zt0Var.size;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    public final au0 g() {
        Regex regex = au0.d;
        Pair pairZ = n39.z(this.name);
        if (pairZ != null) {
            return new au0((String) pairZ.component1(), (String) pairZ.component2(), this.version);
        }
        return null;
    }

    public final int hashCode() {
        return Long.hashCode(this.size) + y02.c(y02.d(y02.d(this.name.hashCode() * 31, 31, this.version), 31, this.jsMd5), 31, this.installedAt);
    }

    public final String toString() {
        String str = this.name;
        String str2 = this.version;
        String str3 = this.jsMd5;
        long j = this.installedAt;
        long j2 = this.size;
        StringBuilder sbO = dv9.o("BundleEntry(name=", str, ", version=", str2, ", jsMd5=");
        qub.y(sbO, str3, ", installedAt=", j);
        return do3.l(sbO, j2, ", size=", ")");
    }
}
