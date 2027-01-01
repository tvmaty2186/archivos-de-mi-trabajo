package com.newleaf.app.android.victor.bean;

import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.qub;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\tHÆ\u0003JM\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020\tHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!"}, d2 = {"Lcom/newleaf/app/android/victor/bean/OpeningAnimConfig;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "animationVersion", "", "jsonUrl", "jsonMd5", "audioUrl", "audioMd5", "dailyMaxCount", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getAnimationVersion", "()Ljava/lang/String;", "getJsonUrl", "getJsonMd5", "getAudioUrl", "getAudioMd5", "getDailyMaxCount", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class OpeningAnimConfig extends BaseBean {

    @SerializedName("animation_version")
    @NotNull
    private final String animationVersion;

    @SerializedName("audio_md5")
    @Nullable
    private final String audioMd5;

    @SerializedName("audio_url")
    @Nullable
    private final String audioUrl;

    @SerializedName("daily_max_count")
    private final int dailyMaxCount;

    @SerializedName("json_md5")
    @Nullable
    private final String jsonMd5;

    @SerializedName("json_url")
    @Nullable
    private final String jsonUrl;

    public /* synthetic */ OpeningAnimConfig(String str, String str2, String str3, String str4, String str5, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? "" : str3, (i3 & 8) != 0 ? "" : str4, (i3 & 16) != 0 ? "" : str5, (i3 & 32) != 0 ? 0 : i2);
    }

    public static /* synthetic */ OpeningAnimConfig copy$default(OpeningAnimConfig openingAnimConfig, String str, String str2, String str3, String str4, String str5, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = openingAnimConfig.animationVersion;
        }
        if ((i3 & 2) != 0) {
            str2 = openingAnimConfig.jsonUrl;
        }
        if ((i3 & 4) != 0) {
            str3 = openingAnimConfig.jsonMd5;
        }
        if ((i3 & 8) != 0) {
            str4 = openingAnimConfig.audioUrl;
        }
        if ((i3 & 16) != 0) {
            str5 = openingAnimConfig.audioMd5;
        }
        if ((i3 & 32) != 0) {
            i2 = openingAnimConfig.dailyMaxCount;
        }
        String str6 = str5;
        int i4 = i2;
        return openingAnimConfig.copy(str, str2, str3, str4, str6, i4);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAnimationVersion() {
        return this.animationVersion;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getJsonUrl() {
        return this.jsonUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getJsonMd5() {
        return this.jsonMd5;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAudioUrl() {
        return this.audioUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getAudioMd5() {
        return this.audioMd5;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getDailyMaxCount() {
        return this.dailyMaxCount;
    }

    @NotNull
    public final OpeningAnimConfig copy(@NotNull String animationVersion, @Nullable String jsonUrl, @Nullable String jsonMd5, @Nullable String audioUrl, @Nullable String audioMd5, int dailyMaxCount) {
        animationVersion.getClass();
        return new OpeningAnimConfig(animationVersion, jsonUrl, jsonMd5, audioUrl, audioMd5, dailyMaxCount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OpeningAnimConfig)) {
            return false;
        }
        OpeningAnimConfig openingAnimConfig = (OpeningAnimConfig) other;
        return Intrinsics.b(this.animationVersion, openingAnimConfig.animationVersion) && Intrinsics.b(this.jsonUrl, openingAnimConfig.jsonUrl) && Intrinsics.b(this.jsonMd5, openingAnimConfig.jsonMd5) && Intrinsics.b(this.audioUrl, openingAnimConfig.audioUrl) && Intrinsics.b(this.audioMd5, openingAnimConfig.audioMd5) && this.dailyMaxCount == openingAnimConfig.dailyMaxCount;
    }

    @NotNull
    public final String getAnimationVersion() {
        return this.animationVersion;
    }

    @Nullable
    public final String getAudioMd5() {
        return this.audioMd5;
    }

    @Nullable
    public final String getAudioUrl() {
        return this.audioUrl;
    }

    public final int getDailyMaxCount() {
        return this.dailyMaxCount;
    }

    @Nullable
    public final String getJsonMd5() {
        return this.jsonMd5;
    }

    @Nullable
    public final String getJsonUrl() {
        return this.jsonUrl;
    }

    public int hashCode() {
        int iHashCode = this.animationVersion.hashCode() * 31;
        String str = this.jsonUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.jsonMd5;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.audioUrl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.audioMd5;
        return Integer.hashCode(this.dailyMaxCount) + ((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        String str = this.animationVersion;
        String str2 = this.jsonUrl;
        String str3 = this.jsonMd5;
        String str4 = this.audioUrl;
        String str5 = this.audioMd5;
        int i2 = this.dailyMaxCount;
        StringBuilder sbO = dv9.o("OpeningAnimConfig(animationVersion=", str, ", jsonUrl=", str2, ", jsonMd5=");
        dv9.x(sbO, str3, ", audioUrl=", str4, ", audioMd5=");
        return qub.e(i2, str5, ", dailyMaxCount=", ")", sbO);
    }

    public OpeningAnimConfig(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, int i2) {
        str.getClass();
        this.animationVersion = str;
        this.jsonUrl = str2;
        this.jsonMd5 = str3;
        this.audioUrl = str4;
        this.audioMd5 = str5;
        this.dailyMaxCount = i2;
    }

    public OpeningAnimConfig() {
        this(null, null, null, null, null, 0, 63, null);
    }
}
