package com.newleaf.app.android.victor.bean;

import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.dv9;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u0003HÖ\u0081\u0004R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/bean/SubtitleFonts;", "Lcom/newleaf/app/android/victor/base/BaseBean;", Keys.WebAuth.QUERY_LANGUAGE, "", "name", TJAdUnitConstants.String.SIZE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLang", "()Ljava/lang/String;", "setLang", "(Ljava/lang/String;)V", "getName", "setName", "getSize", "setSize", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SubtitleFonts extends BaseBean {

    @SerializedName(Keys.WebAuth.QUERY_LANGUAGE)
    @Nullable
    private String lang;

    @SerializedName("name")
    @Nullable
    private String name;

    @SerializedName(TJAdUnitConstants.String.SIZE)
    @Nullable
    private String size;

    public /* synthetic */ SubtitleFonts(String str, String str2, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? "" : str3);
    }

    public static /* synthetic */ SubtitleFonts copy$default(SubtitleFonts subtitleFonts, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = subtitleFonts.lang;
        }
        if ((i2 & 2) != 0) {
            str2 = subtitleFonts.name;
        }
        if ((i2 & 4) != 0) {
            str3 = subtitleFonts.size;
        }
        return subtitleFonts.copy(str, str2, str3);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLang() {
        return this.lang;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSize() {
        return this.size;
    }

    @NotNull
    public final SubtitleFonts copy(@Nullable String lang, @Nullable String name, @Nullable String size) {
        return new SubtitleFonts(lang, name, size);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubtitleFonts)) {
            return false;
        }
        SubtitleFonts subtitleFonts = (SubtitleFonts) other;
        return Intrinsics.b(this.lang, subtitleFonts.lang) && Intrinsics.b(this.name, subtitleFonts.name) && Intrinsics.b(this.size, subtitleFonts.size);
    }

    @Nullable
    public final String getLang() {
        return this.lang;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getSize() {
        return this.size;
    }

    public int hashCode() {
        String str = this.lang;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.size;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setLang(@Nullable String str) {
        this.lang = str;
    }

    public final void setName(@Nullable String str) {
        this.name = str;
    }

    public final void setSize(@Nullable String str) {
        this.size = str;
    }

    @NotNull
    public String toString() {
        String str = this.lang;
        String str2 = this.name;
        return dv9.l(dv9.o("SubtitleFonts(lang=", str, ", name=", str2, ", size="), this.size, ")");
    }

    public SubtitleFonts(@Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.lang = str;
        this.name = str2;
        this.size = str3;
    }

    public SubtitleFonts() {
        this(null, null, null, 7, null);
    }
}
