package com.newleaf.app.android.victor.cmsrn.manifest;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.a56;
import defpackage.au0;
import defpackage.do3;
import defpackage.dv9;
import defpackage.jx6;
import defpackage.n39;
import defpackage.o1b;
import defpackage.y02;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u0000 .2\u00020\u0001:\u0001/B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\rJ\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\rJ\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\rJ\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\rJ\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\rJ\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJR\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\bHÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\rJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b(\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b)\u0010\rR\u001a\u0010\u0006\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b*\u0010\rR\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010&\u001a\u0004\b+\u0010\rR \u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010,\u001a\u0004\b-\u0010\u001a¨\u00060"}, d2 = {"Lcom/newleaf/app/android/victor/cmsrn/manifest/ManifestEntry;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "", "name", "version", "url", "jsMd5", "zipMd5", "", "tagList", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "invalidCoreReason", "()Ljava/lang/String;", "Lkotlin/Pair;", "bizEntry", "()Lkotlin/Pair;", "Lau0;", "toKey", "()Lau0;", "component1", "component2", "component3", "component4", "component5", "component6", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/newleaf/app/android/victor/cmsrn/manifest/ManifestEntry;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getName", "getVersion", "getUrl", "getJsMd5", "getZipMd5", "Ljava/util/List;", "getTagList", "Companion", "a56", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ManifestEntry extends BaseBean {

    @NotNull
    public static final a56 Companion = new a56();

    @SerializedName("jsMd5")
    @NotNull
    private final String jsMd5;

    @SerializedName("name")
    @NotNull
    private final String name;

    @SerializedName("tagList")
    @NotNull
    private final List<String> tagList;

    @SerializedName("url")
    @NotNull
    private final String url;

    @SerializedName("version")
    @NotNull
    private final String version;

    @SerializedName("zipMd5")
    @NotNull
    private final String zipMd5;

    public ManifestEntry(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull List<String> list) {
        do3.r(str, str2, str3, str4, str5);
        list.getClass();
        this.name = str;
        this.version = str2;
        this.url = str3;
        this.jsMd5 = str4;
        this.zipMd5 = str5;
        this.tagList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ManifestEntry copy$default(ManifestEntry manifestEntry, String str, String str2, String str3, String str4, String str5, List list, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = manifestEntry.name;
        }
        if ((i2 & 2) != 0) {
            str2 = manifestEntry.version;
        }
        if ((i2 & 4) != 0) {
            str3 = manifestEntry.url;
        }
        if ((i2 & 8) != 0) {
            str4 = manifestEntry.jsMd5;
        }
        if ((i2 & 16) != 0) {
            str5 = manifestEntry.zipMd5;
        }
        if ((i2 & 32) != 0) {
            list = manifestEntry.tagList;
        }
        String str6 = str5;
        List list2 = list;
        return manifestEntry.copy(str, str2, str3, str4, str6, list2);
    }

    @Nullable
    public final Pair<String, String> bizEntry() {
        Regex regex = au0.d;
        return n39.z(this.name);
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
    public final List<String> component6() {
        return this.tagList;
    }

    @NotNull
    public final ManifestEntry copy(@NotNull String name, @NotNull String version, @NotNull String url, @NotNull String jsMd5, @NotNull String zipMd5, @NotNull List<String> tagList) {
        do3.r(name, version, url, jsMd5, zipMd5);
        tagList.getClass();
        return new ManifestEntry(name, version, url, jsMd5, zipMd5, tagList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ManifestEntry)) {
            return false;
        }
        ManifestEntry manifestEntry = (ManifestEntry) other;
        return Intrinsics.b(this.name, manifestEntry.name) && Intrinsics.b(this.version, manifestEntry.version) && Intrinsics.b(this.url, manifestEntry.url) && Intrinsics.b(this.jsMd5, manifestEntry.jsMd5) && Intrinsics.b(this.zipMd5, manifestEntry.zipMd5) && Intrinsics.b(this.tagList, manifestEntry.tagList);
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
    public final List<String> getTagList() {
        return this.tagList;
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
        return this.tagList.hashCode() + y02.d(y02.d(y02.d(y02.d(this.name.hashCode() * 31, 31, this.version), 31, this.url), 31, this.jsMd5), 31, this.zipMd5);
    }

    @Nullable
    public final String invalidCoreReason() {
        if (StringsKt.V(this.name) || bizEntry() == null) {
            return "illegal name";
        }
        if (StringsKt.V(this.version)) {
            return "blank version";
        }
        Regex regex = o1b.a;
        String str = this.version;
        str.getClass();
        if (!o1b.a.matches(str)) {
            return "non-canonical version";
        }
        if (jx6.L(this.url) != null) {
            return "unsafe url";
        }
        if (StringsKt.V(this.jsMd5)) {
            return "blank js digest";
        }
        return null;
    }

    @Nullable
    public final au0 toKey() {
        Regex regex = au0.d;
        Pair pairZ = n39.z(this.name);
        if (pairZ != null) {
            return new au0((String) pairZ.component1(), (String) pairZ.component2(), this.version);
        }
        return null;
    }

    @NotNull
    public String toString() {
        String str = this.name;
        String str2 = this.version;
        String str3 = this.url;
        String str4 = this.jsMd5;
        String str5 = this.zipMd5;
        List<String> list = this.tagList;
        StringBuilder sbO = dv9.o("ManifestEntry(name=", str, ", version=", str2, ", url=");
        dv9.x(sbO, str3, ", jsMd5=", str4, ", zipMd5=");
        sbO.append(str5);
        sbO.append(", tagList=");
        sbO.append(list);
        sbO.append(")");
        return sbO.toString();
    }

    public ManifestEntry(String str, String str2, String str3, String str4, String str5, List list, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, str5, (i2 & 32) != 0 ? EmptyList.INSTANCE : list);
    }
}
