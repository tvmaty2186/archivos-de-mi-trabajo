package com.newleaf.app.android.victor.dialog.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.do3;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BW\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0006HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0006HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0006HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003Jm\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0014\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0083\u0004J\n\u0010+\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010,\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006-"}, d2 = {"Lcom/newleaf/app/android/victor/dialog/bean/SusConfig;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "activity_id", "", "activity_url", "float_height", "", "float_url", "float_width", CampaignEx.JSON_KEY_IMAGE_URL, "max_close_count", "md5", "show_close", "version", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;ILjava/lang/String;ILjava/lang/String;)V", "getActivity_id", "()Ljava/lang/String;", "getActivity_url", "getFloat_height", "()I", "getFloat_url", "getFloat_width", "getImage_url", "getMax_close_count", "getMd5", "getShow_close", "getVersion", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SusConfig extends BaseBean {

    @NotNull
    private final String activity_id;

    @NotNull
    private final String activity_url;
    private final int float_height;

    @NotNull
    private final String float_url;
    private final int float_width;

    @NotNull
    private final String image_url;
    private final int max_close_count;

    @NotNull
    private final String md5;
    private final int show_close;

    @NotNull
    private final String version;

    public SusConfig(@NotNull String str, @NotNull String str2, int i2, @NotNull String str3, int i3, @NotNull String str4, int i4, @NotNull String str5, int i5, @NotNull String str6) {
        do3.r(str, str2, str3, str4, str5);
        str6.getClass();
        this.activity_id = str;
        this.activity_url = str2;
        this.float_height = i2;
        this.float_url = str3;
        this.float_width = i3;
        this.image_url = str4;
        this.max_close_count = i4;
        this.md5 = str5;
        this.show_close = i5;
        this.version = str6;
    }

    public static /* synthetic */ SusConfig copy$default(SusConfig susConfig, String str, String str2, int i2, String str3, int i3, String str4, int i4, String str5, int i5, String str6, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = susConfig.activity_id;
        }
        if ((i6 & 2) != 0) {
            str2 = susConfig.activity_url;
        }
        if ((i6 & 4) != 0) {
            i2 = susConfig.float_height;
        }
        if ((i6 & 8) != 0) {
            str3 = susConfig.float_url;
        }
        if ((i6 & 16) != 0) {
            i3 = susConfig.float_width;
        }
        if ((i6 & 32) != 0) {
            str4 = susConfig.image_url;
        }
        if ((i6 & 64) != 0) {
            i4 = susConfig.max_close_count;
        }
        if ((i6 & 128) != 0) {
            str5 = susConfig.md5;
        }
        if ((i6 & 256) != 0) {
            i5 = susConfig.show_close;
        }
        if ((i6 & 512) != 0) {
            str6 = susConfig.version;
        }
        int i7 = i5;
        String str7 = str6;
        int i8 = i4;
        String str8 = str5;
        int i9 = i3;
        String str9 = str4;
        return susConfig.copy(str, str2, i2, str3, i9, str9, i8, str8, i7, str7);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getActivity_id() {
        return this.activity_id;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getVersion() {
        return this.version;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getActivity_url() {
        return this.activity_url;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getFloat_height() {
        return this.float_height;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getFloat_url() {
        return this.float_url;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getFloat_width() {
        return this.float_width;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getImage_url() {
        return this.image_url;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getMax_close_count() {
        return this.max_close_count;
    }

    @NotNull
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getMd5() {
        return this.md5;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getShow_close() {
        return this.show_close;
    }

    @NotNull
    public final SusConfig copy(@NotNull String activity_id, @NotNull String activity_url, int float_height, @NotNull String float_url, int float_width, @NotNull String image_url, int max_close_count, @NotNull String md5, int show_close, @NotNull String version) {
        do3.r(activity_id, activity_url, float_url, image_url, md5);
        version.getClass();
        return new SusConfig(activity_id, activity_url, float_height, float_url, float_width, image_url, max_close_count, md5, show_close, version);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SusConfig)) {
            return false;
        }
        SusConfig susConfig = (SusConfig) other;
        return Intrinsics.b(this.activity_id, susConfig.activity_id) && Intrinsics.b(this.activity_url, susConfig.activity_url) && this.float_height == susConfig.float_height && Intrinsics.b(this.float_url, susConfig.float_url) && this.float_width == susConfig.float_width && Intrinsics.b(this.image_url, susConfig.image_url) && this.max_close_count == susConfig.max_close_count && Intrinsics.b(this.md5, susConfig.md5) && this.show_close == susConfig.show_close && Intrinsics.b(this.version, susConfig.version);
    }

    @NotNull
    public final String getActivity_id() {
        return this.activity_id;
    }

    @NotNull
    public final String getActivity_url() {
        return this.activity_url;
    }

    public final int getFloat_height() {
        return this.float_height;
    }

    @NotNull
    public final String getFloat_url() {
        return this.float_url;
    }

    public final int getFloat_width() {
        return this.float_width;
    }

    @NotNull
    public final String getImage_url() {
        return this.image_url;
    }

    public final int getMax_close_count() {
        return this.max_close_count;
    }

    @NotNull
    public final String getMd5() {
        return this.md5;
    }

    public final int getShow_close() {
        return this.show_close;
    }

    @NotNull
    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return this.version.hashCode() + ij6.d(this.show_close, y02.d(ij6.d(this.max_close_count, y02.d(ij6.d(this.float_width, y02.d(ij6.d(this.float_height, y02.d(this.activity_id.hashCode() * 31, 31, this.activity_url), 31), 31, this.float_url), 31), 31, this.image_url), 31), 31, this.md5), 31);
    }

    @NotNull
    public String toString() {
        String str = this.activity_id;
        String str2 = this.activity_url;
        int i2 = this.float_height;
        String str3 = this.float_url;
        int i3 = this.float_width;
        String str4 = this.image_url;
        int i4 = this.max_close_count;
        String str5 = this.md5;
        int i5 = this.show_close;
        String str6 = this.version;
        StringBuilder sbO = dv9.o("SusConfig(activity_id=", str, ", activity_url=", str2, ", float_height=");
        y02.p(i2, ", float_url=", str3, ", float_width=", sbO);
        y02.p(i3, ", image_url=", str4, ", max_close_count=", sbO);
        y02.p(i4, ", md5=", str5, ", show_close=", sbO);
        sbO.append(i5);
        sbO.append(", version=");
        sbO.append(str6);
        sbO.append(")");
        return sbO.toString();
    }
}
