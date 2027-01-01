package com.newleaf.app.android.victor.bean;

import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u001c\b\u0002\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR2\u0010\u0004\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/newleaf/app/android/victor/bean/SubtitleFontsConfig;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "domain", "", "fontList", "Ljava/util/ArrayList;", "Lcom/newleaf/app/android/victor/bean/SubtitleFonts;", "Lkotlin/collections/ArrayList;", "<init>", "(Ljava/lang/String;Ljava/util/ArrayList;)V", "getDomain", "()Ljava/lang/String;", "setDomain", "(Ljava/lang/String;)V", "getFontList", "()Ljava/util/ArrayList;", "setFontList", "(Ljava/util/ArrayList;)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SubtitleFontsConfig extends BaseBean {

    @SerializedName("domain")
    @Nullable
    private String domain;

    @SerializedName("font_list")
    @Nullable
    private ArrayList<SubtitleFonts> fontList;

    public /* synthetic */ SubtitleFontsConfig(String str, ArrayList arrayList, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? null : arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SubtitleFontsConfig copy$default(SubtitleFontsConfig subtitleFontsConfig, String str, ArrayList arrayList, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = subtitleFontsConfig.domain;
        }
        if ((i2 & 2) != 0) {
            arrayList = subtitleFontsConfig.fontList;
        }
        return subtitleFontsConfig.copy(str, arrayList);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDomain() {
        return this.domain;
    }

    @Nullable
    public final ArrayList<SubtitleFonts> component2() {
        return this.fontList;
    }

    @NotNull
    public final SubtitleFontsConfig copy(@Nullable String domain, @Nullable ArrayList<SubtitleFonts> fontList) {
        return new SubtitleFontsConfig(domain, fontList);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubtitleFontsConfig)) {
            return false;
        }
        SubtitleFontsConfig subtitleFontsConfig = (SubtitleFontsConfig) other;
        return Intrinsics.b(this.domain, subtitleFontsConfig.domain) && Intrinsics.b(this.fontList, subtitleFontsConfig.fontList);
    }

    @Nullable
    public final String getDomain() {
        return this.domain;
    }

    @Nullable
    public final ArrayList<SubtitleFonts> getFontList() {
        return this.fontList;
    }

    public int hashCode() {
        String str = this.domain;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ArrayList<SubtitleFonts> arrayList = this.fontList;
        return iHashCode + (arrayList != null ? arrayList.hashCode() : 0);
    }

    public final void setDomain(@Nullable String str) {
        this.domain = str;
    }

    public final void setFontList(@Nullable ArrayList<SubtitleFonts> arrayList) {
        this.fontList = arrayList;
    }

    @NotNull
    public String toString() {
        return "SubtitleFontsConfig(domain=" + this.domain + ", fontList=" + this.fontList + ")";
    }

    public SubtitleFontsConfig(@Nullable String str, @Nullable ArrayList<SubtitleFonts> arrayList) {
        this.domain = str;
        this.fontList = arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SubtitleFontsConfig() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }
}
