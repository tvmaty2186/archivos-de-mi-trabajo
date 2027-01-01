package com.newleaf.app.android.victor.cmsrn.manifest;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import defpackage.dv9;
import defpackage.jl5;
import defpackage.v10;
import defpackage.y02;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0004R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007R \u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0005\u001a\u0004\b\u000b\u0010\u0007R\u001a\u0010\u0011\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0014\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0013\u0010\u0010¨\u0006\u0015"}, d2 = {"Lcom/newleaf/app/android/victor/cmsrn/manifest/a;", "", "", "", "a", "Ljava/util/List;", "getBundleNames", "()Ljava/util/List;", "bundleNames", "Lcom/newleaf/app/android/victor/cmsrn/manifest/a$a;", "b", "getBundleList", "bundleList", "c", "Ljava/lang/String;", "getCmsrnVersion", "()Ljava/lang/String;", "cmsrnVersion", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getAppId", "appId", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class a {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @SerializedName("bundleNames")
    @NotNull
    private final List<String> bundleNames;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @SerializedName("bundleList")
    @NotNull
    private final List<C0371a> bundleList;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @SerializedName("cmsrnVersion")
    @NotNull
    private final String cmsrnVersion;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @SerializedName("appId")
    @NotNull
    private final String appId;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.cmsrn.manifest.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/newleaf/app/android/victor/cmsrn/manifest/a$a;", "", "", "a", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "name", "b", "getVersion", "version", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final /* data */ class C0371a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        @SerializedName("name")
        @NotNull
        private final String name;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        @SerializedName("version")
        @Nullable
        private final String version;

        public C0371a(String str, String str2) {
            str.getClass();
            this.name = str;
            this.version = str2;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0371a)) {
                return false;
            }
            C0371a c0371a = (C0371a) obj;
            return Intrinsics.b(this.name, c0371a.name) && Intrinsics.b(this.version, c0371a.version);
        }

        public final int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            String str = this.version;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public final String toString() {
            return jl5.i("Item(name=", this.name, ", version=", this.version, ")");
        }
    }

    public a(String str, List list, List list2) {
        list.getClass();
        list2.getClass();
        str.getClass();
        this.bundleNames = list;
        this.bundleList = list2;
        this.cmsrnVersion = "1.0.0";
        this.appId = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Intrinsics.b(this.bundleNames, aVar.bundleNames) && Intrinsics.b(this.bundleList, aVar.bundleList) && Intrinsics.b(this.cmsrnVersion, aVar.cmsrnVersion) && Intrinsics.b(this.appId, aVar.appId);
    }

    public final int hashCode() {
        return this.appId.hashCode() + y02.d(dv9.a(this.bundleNames.hashCode() * 31, 31, this.bundleList), 31, this.cmsrnVersion);
    }

    public final String toString() {
        List<String> list = this.bundleNames;
        List<C0371a> list2 = this.bundleList;
        String str = this.cmsrnVersion;
        String str2 = this.appId;
        StringBuilder sb = new StringBuilder("BundleListReq(bundleNames=");
        sb.append(list);
        sb.append(", bundleList=");
        sb.append(list2);
        sb.append(", cmsrnVersion=");
        return v10.j(sb, str, ", appId=", str2, ")");
    }
}
