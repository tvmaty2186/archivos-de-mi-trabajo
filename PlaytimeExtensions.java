package io.adjoe.sdk;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import defpackage.ij6;
import io.adjoe.core.net.ff;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u0000 +2\u00020\u0001:\u0002,+B;\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0011J\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0011J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011JL\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0011J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010!\u001a\u0004\b&\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010!\u001a\u0004\b(\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010!\u001a\u0004\b*\u0010\u0011¨\u0006-"}, d2 = {"Lio/adjoe/sdk/PlaytimeExtensions;", "", "", "subId1", "subId2", "subId3", "subId4", "subId5", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lio/adjoe/sdk/PlaytimeExtensions$Builder;", "buildUpon", "()Lio/adjoe/sdk/PlaytimeExtensions$Builder;", "Lorg/json/JSONObject;", "toJson", "()Lorg/json/JSONObject;", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lio/adjoe/sdk/PlaytimeExtensions;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getSubId1", "b", "getSubId2", "c", "getSubId3", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getSubId4", "e", "getSubId5", "Companion", "Builder", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class PlaytimeExtensions {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();
    public static final PlaytimeExtensions f = new Builder().build();

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String subId1;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String subId2;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String subId3;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String subId4;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String subId5;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\t\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\u0007J\u0017\u0010\r\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u0007J\u0017\u0010\u000f\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000f\u0010\u0007J\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lio/adjoe/sdk/PlaytimeExtensions$Builder;", "", "<init>", "()V", "", "subId1", "setSubId1", "(Ljava/lang/String;)Lio/adjoe/sdk/PlaytimeExtensions$Builder;", "subId2", "setSubId2", "subId3", "setSubId3", "subId4", "setSubId4", "subId5", "setSubId5", "Lio/adjoe/sdk/PlaytimeExtensions;", "build", "()Lio/adjoe/sdk/PlaytimeExtensions;", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder {
        public String a;
        public String b;
        public String c;
        public String d;
        public String e;

        @NotNull
        public final PlaytimeExtensions build() {
            return new PlaytimeExtensions(this.a, this.b, this.c, this.d, this.e);
        }

        @NotNull
        public final Builder setSubId1(@Nullable String subId1) {
            this.a = subId1;
            return this;
        }

        @NotNull
        public final Builder setSubId2(@Nullable String subId2) {
            this.b = subId2;
            return this;
        }

        @NotNull
        public final Builder setSubId3(@Nullable String subId3) {
            this.c = subId3;
            return this;
        }

        @NotNull
        public final Builder setSubId4(@Nullable String subId4) {
            this.d = subId4;
            return this;
        }

        @NotNull
        public final Builder setSubId5(@Nullable String subId5) {
            this.e = subId5;
            return this;
        }
    }

    public PlaytimeExtensions(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5) {
        this.subId1 = str;
        this.subId2 = str2;
        this.subId3 = str3;
        this.subId4 = str4;
        this.subId5 = str5;
    }

    public static PlaytimeExtensions copy$default(PlaytimeExtensions playtimeExtensions, String str, String str2, String str3, String str4, String str5, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = playtimeExtensions.subId1;
        }
        if ((i2 & 2) != 0) {
            str2 = playtimeExtensions.subId2;
        }
        if ((i2 & 4) != 0) {
            str3 = playtimeExtensions.subId3;
        }
        if ((i2 & 8) != 0) {
            str4 = playtimeExtensions.subId4;
        }
        if ((i2 & 16) != 0) {
            str5 = playtimeExtensions.subId5;
        }
        String str6 = str5;
        playtimeExtensions.getClass();
        String str7 = str3;
        return new PlaytimeExtensions(str, str2, str7, str4, str6);
    }

    @Nullable
    public static final PlaytimeExtensions fromJson(@Nullable String str) {
        return INSTANCE.fromJson(str);
    }

    @NotNull
    public final Builder buildUpon() {
        Builder builder = new Builder();
        builder.a = this.subId1;
        builder.b = this.subId2;
        builder.c = this.subId3;
        builder.d = this.subId4;
        builder.e = this.subId5;
        return builder;
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSubId1() {
        return this.subId1;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubId2() {
        return this.subId2;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubId3() {
        return this.subId3;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSubId4() {
        return this.subId4;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSubId5() {
        return this.subId5;
    }

    @NotNull
    public final PlaytimeExtensions copy(@Nullable String subId1, @Nullable String subId2, @Nullable String subId3, @Nullable String subId4, @Nullable String subId5) {
        return new PlaytimeExtensions(subId1, subId2, subId3, subId4, subId5);
    }

    public final boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaytimeExtensions)) {
            return false;
        }
        PlaytimeExtensions playtimeExtensions = (PlaytimeExtensions) other;
        return Intrinsics.b(this.subId1, playtimeExtensions.subId1) && Intrinsics.b(this.subId2, playtimeExtensions.subId2) && Intrinsics.b(this.subId3, playtimeExtensions.subId3) && Intrinsics.b(this.subId4, playtimeExtensions.subId4) && Intrinsics.b(this.subId5, playtimeExtensions.subId5);
    }

    @Nullable
    public final String getSubId1() {
        return this.subId1;
    }

    @Nullable
    public final String getSubId2() {
        return this.subId2;
    }

    @Nullable
    public final String getSubId3() {
        return this.subId3;
    }

    @Nullable
    public final String getSubId4() {
        return this.subId4;
    }

    @Nullable
    public final String getSubId5() {
        return this.subId5;
    }

    public final int hashCode() {
        String str = this.subId1;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subId2;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subId3;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.subId4;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.subId5;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    @NotNull
    public final JSONObject toJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (!TextUtils.isEmpty(this.subId1)) {
            jSONObject.put("SubID1", this.subId1);
        }
        if (!TextUtils.isEmpty(this.subId2)) {
            jSONObject.put("SubID2", this.subId2);
        }
        if (!TextUtils.isEmpty(this.subId3)) {
            jSONObject.put("SubID3", this.subId3);
        }
        if (!TextUtils.isEmpty(this.subId4)) {
            jSONObject.put("SubID4", this.subId4);
        }
        if (!TextUtils.isEmpty(this.subId5)) {
            jSONObject.put("SubID5", this.subId5);
        }
        return jSONObject;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("PlaytimeExtensions(subId1=");
        sb.append(this.subId1);
        sb.append(", subId2=");
        sb.append(this.subId2);
        sb.append(", subId3=");
        sb.append(this.subId3);
        sb.append(", subId4=");
        sb.append(this.subId4);
        sb.append(", subId5=");
        return ij6.i(')', this.subId5, sb);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\r\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\bH\u0007R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lio/adjoe/sdk/PlaytimeExtensions$Companion;", "", "()V", "EMPTY", "Lio/adjoe/sdk/PlaytimeExtensions;", "getEMPTY", "()Lio/adjoe/sdk/PlaytimeExtensions;", "SUB_ID_1", "", "SUB_ID_2", "SUB_ID_3", "SUB_ID_4", "SUB_ID_5", "fromJson", "json", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @Nullable
        public final PlaytimeExtensions fromJson(@Nullable String json) {
            if (json == null) {
                return PlaytimeExtensions.f;
            }
            try {
                JSONObject jSONObject = new JSONObject(json);
                return new PlaytimeExtensions(ff.a(jSONObject.optString("SubID1")), ff.a(jSONObject.optString("SubID2")), ff.a(jSONObject.optString("SubID3")), ff.a(jSONObject.optString("SubID4")), ff.a(jSONObject.optString("SubID5")));
            } catch (Exception unused) {
                return PlaytimeExtensions.f;
            }
        }

        @NotNull
        public final PlaytimeExtensions getEMPTY() {
            return PlaytimeExtensions.f;
        }

        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }
}
