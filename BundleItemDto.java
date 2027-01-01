package com.newleaf.app.android.victor.cmsrn.manifest;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dd1;
import defpackage.do3;
import defpackage.dv9;
import defpackage.v10;
import defpackage.y02;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0012\u001a\u00020\u0013J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JE\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\""}, d2 = {"Lcom/newleaf/app/android/victor/cmsrn/manifest/BundleItemDto;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "name", "", "version", "url", "jsMd5", "zipMd5", "tags", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "getVersion", "getUrl", "getJsMd5", "getZipMd5", "getTags", "toEntry", "Lcom/newleaf/app/android/victor/cmsrn/manifest/ManifestEntry;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BundleItemDto extends BaseBean {

    @SerializedName("jsMd5")
    @NotNull
    private final String jsMd5;

    @SerializedName("name")
    @NotNull
    private final String name;

    @SerializedName("tags")
    @NotNull
    private final String tags;

    @SerializedName("url")
    @NotNull
    private final String url;

    @SerializedName("version")
    @NotNull
    private final String version;

    @SerializedName("zipMd5")
    @NotNull
    private final String zipMd5;

    public /* synthetic */ BundleItemDto(String str, String str2, String str3, String str4, String str5, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3, (i2 & 8) != 0 ? "" : str4, (i2 & 16) != 0 ? "" : str5, (i2 & 32) != 0 ? "" : str6);
    }

    public static /* synthetic */ BundleItemDto copy$default(BundleItemDto bundleItemDto, String str, String str2, String str3, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = bundleItemDto.name;
        }
        if ((i2 & 2) != 0) {
            str2 = bundleItemDto.version;
        }
        if ((i2 & 4) != 0) {
            str3 = bundleItemDto.url;
        }
        if ((i2 & 8) != 0) {
            str4 = bundleItemDto.jsMd5;
        }
        if ((i2 & 16) != 0) {
            str5 = bundleItemDto.zipMd5;
        }
        if ((i2 & 32) != 0) {
            str6 = bundleItemDto.tags;
        }
        String str7 = str5;
        String str8 = str6;
        return bundleItemDto.copy(str, str2, str3, str4, str7, str8);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getJsMd5() {
        return this.jsMd5;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getZipMd5() {
        return this.zipMd5;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getTags() {
        return this.tags;
    }

    @NotNull
    public final BundleItemDto copy(@NotNull String name, @NotNull String version, @NotNull String url, @NotNull String jsMd5, @NotNull String zipMd5, @NotNull String tags) {
        do3.r(name, version, url, jsMd5, zipMd5);
        tags.getClass();
        return new BundleItemDto(name, version, url, jsMd5, zipMd5, tags);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BundleItemDto)) {
            return false;
        }
        BundleItemDto bundleItemDto = (BundleItemDto) other;
        return Intrinsics.b(this.name, bundleItemDto.name) && Intrinsics.b(this.version, bundleItemDto.version) && Intrinsics.b(this.url, bundleItemDto.url) && Intrinsics.b(this.jsMd5, bundleItemDto.jsMd5) && Intrinsics.b(this.zipMd5, bundleItemDto.zipMd5) && Intrinsics.b(this.tags, bundleItemDto.tags);
    }

    @NotNull
    public final String getJsMd5() {
        return this.jsMd5;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getTags() {
        return this.tags;
    }

    @NotNull
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    @NotNull
    public final String getZipMd5() {
        return this.zipMd5;
    }

    public int hashCode() {
        return this.tags.hashCode() + y02.d(y02.d(y02.d(y02.d(this.name.hashCode() * 31, 31, this.version), 31, this.url), 31, this.jsMd5), 31, this.zipMd5);
    }

    @NotNull
    public final ManifestEntry toEntry() {
        String str = this.name;
        String str2 = this.version;
        String str3 = this.url;
        String str4 = this.jsMd5;
        String str5 = this.zipMd5;
        int i2 = 0;
        List listD0 = StringsKt.d0(this.tags, new char[]{';'}, 6);
        ArrayList arrayList = new ArrayList(dd1.o(listD0, 10));
        Iterator it = listD0.iterator();
        while (it.hasNext()) {
            arrayList.add(StringsKt.x0((String) it.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return new ManifestEntry(str, str2, str3, str4, str5, arrayList2);
    }

    @NotNull
    public String toString() {
        String str = this.name;
        String str2 = this.version;
        String str3 = this.url;
        String str4 = this.jsMd5;
        String str5 = this.zipMd5;
        String str6 = this.tags;
        StringBuilder sbO = dv9.o("BundleItemDto(name=", str, ", version=", str2, ", url=");
        dv9.x(sbO, str3, ", jsMd5=", str4, ", zipMd5=");
        return v10.j(sbO, str5, ", tags=", str6, ")");
    }

    public BundleItemDto(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6) {
        do3.r(str, str2, str3, str4, str5);
        str6.getClass();
        this.name = str;
        this.version = str2;
        this.url = str3;
        this.jsMd5 = str4;
        this.zipMd5 = str5;
        this.tags = str6;
    }

    public BundleItemDto() {
        this(null, null, null, null, null, null, 63, null);
    }
}
