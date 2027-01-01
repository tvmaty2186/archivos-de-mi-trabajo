package com.newleaf.app.android.victor.player.realPlayer;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.dv9;
import defpackage.qub;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\f\u0010\u000bJ\u0010\u0010\r\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ:\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000bJ\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001c\u001a\u0004\b\u001e\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b!\u0010\u000b¨\u0006\""}, d2 = {"com/newleaf/app/android/victor/player/realPlayer/SubtitleManager$FontInfo", "Lcom/newleaf/app/android/victor/base/BaseBean;", "", Keys.WebAuth.QUERY_LANGUAGE, "fontID", "", TJAdUnitConstants.String.SIZE, "downURL", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "()J", "component4", "Lcom/newleaf/app/android/victor/player/realPlayer/SubtitleManager$FontInfo;", "copy", "(Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)Lcom/newleaf/app/android/victor/player/realPlayer/SubtitleManager$FontInfo;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLang", "getFontID", "J", "getSize", "getDownURL", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
final /* data */ class SubtitleManager$FontInfo extends BaseBean {

    @NotNull
    private final String downURL;

    @Nullable
    private final String fontID;

    @NotNull
    private final String lang;
    private final long size;

    public /* synthetic */ SubtitleManager$FontInfo(String str, String str2, long j, String str3, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? "" : str, (i2 & 2) != 0 ? "" : str2, (i2 & 4) != 0 ? 0L : j, (i2 & 8) != 0 ? "" : str3);
    }

    public static /* synthetic */ SubtitleManager$FontInfo copy$default(SubtitleManager$FontInfo subtitleManager$FontInfo, String str, String str2, long j, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = subtitleManager$FontInfo.lang;
        }
        if ((i2 & 2) != 0) {
            str2 = subtitleManager$FontInfo.fontID;
        }
        if ((i2 & 4) != 0) {
            j = subtitleManager$FontInfo.size;
        }
        if ((i2 & 8) != 0) {
            str3 = subtitleManager$FontInfo.downURL;
        }
        String str4 = str3;
        return subtitleManager$FontInfo.copy(str, str2, j, str4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getLang() {
        return this.lang;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getFontID() {
        return this.fontID;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDownURL() {
        return this.downURL;
    }

    @NotNull
    public final SubtitleManager$FontInfo copy(@NotNull String lang, @Nullable String fontID, long size, @NotNull String downURL) {
        lang.getClass();
        downURL.getClass();
        return new SubtitleManager$FontInfo(lang, fontID, size, downURL);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubtitleManager$FontInfo)) {
            return false;
        }
        SubtitleManager$FontInfo subtitleManager$FontInfo = (SubtitleManager$FontInfo) other;
        return Intrinsics.b(this.lang, subtitleManager$FontInfo.lang) && Intrinsics.b(this.fontID, subtitleManager$FontInfo.fontID) && this.size == subtitleManager$FontInfo.size && Intrinsics.b(this.downURL, subtitleManager$FontInfo.downURL);
    }

    @NotNull
    public final String getDownURL() {
        return this.downURL;
    }

    @Nullable
    public final String getFontID() {
        return this.fontID;
    }

    @NotNull
    public final String getLang() {
        return this.lang;
    }

    public final long getSize() {
        return this.size;
    }

    public int hashCode() {
        int iHashCode = this.lang.hashCode() * 31;
        String str = this.fontID;
        return this.downURL.hashCode() + y02.c((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.size);
    }

    @NotNull
    public String toString() {
        String str = this.lang;
        String str2 = this.fontID;
        long j = this.size;
        String str3 = this.downURL;
        StringBuilder sbO = dv9.o("FontInfo(lang=", str, ", fontID=", str2, ", size=");
        qub.w(sbO, j, ", downURL=", str3);
        sbO.append(")");
        return sbO.toString();
    }

    public SubtitleManager$FontInfo(@NotNull String str, @Nullable String str2, long j, @NotNull String str3) {
        str.getClass();
        str3.getClass();
        this.lang = str;
        this.fontID = str2;
        this.size = j;
        this.downURL = str3;
    }

    public SubtitleManager$FontInfo() {
        this(null, null, 0L, null, 15, null);
    }
}
