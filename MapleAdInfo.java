package com.newleaf.app.android.victor.ad.mapleAd;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.do3;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.v10;
import defpackage.y02;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\"\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\b\u0012\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\bHÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003J\t\u0010*\u001a\u00020\rHÆ\u0003J\t\u0010+\u001a\u00020\bHÆ\u0003J\t\u0010,\u001a\u00020\bHÆ\u0003J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\u0081\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\b2\b\b\u0002\u0010\u0010\u001a\u00020\u0003HÆ\u0001J\u0014\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u000102HÖ\u0083\u0004J\n\u00103\u001a\u00020\bHÖ\u0081\u0004J\n\u00104\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0011\u0010\u000f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0014¨\u00065"}, d2 = {"Lcom/newleaf/app/android/victor/ad/mapleAd/MapleAdInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "title", "", "content", "landing_page", "ad_id", "duration", "", "video_pic", "play_url", "count_down", "expired_at", "", "jump_type", "ad_position", "chapter_id", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IJIILjava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "getContent", "getLanding_page", "getAd_id", "getDuration", "()I", "getVideo_pic", "getPlay_url", "getCount_down", "getExpired_at", "()J", "getJump_type", "getAd_position", "getChapter_id", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MapleAdInfo extends BaseBean {

    @NotNull
    private final String ad_id;
    private final int ad_position;

    @NotNull
    private final String chapter_id;

    @NotNull
    private final String content;
    private final int count_down;
    private final int duration;
    private final long expired_at;
    private final int jump_type;

    @NotNull
    private final String landing_page;

    @NotNull
    private final String play_url;

    @NotNull
    private final String title;

    @NotNull
    private final String video_pic;

    public MapleAdInfo(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i2, @NotNull String str5, @NotNull String str6, int i3, long j, int i4, int i5, @NotNull String str7) {
        do3.r(str, str2, str3, str4, str5);
        str6.getClass();
        str7.getClass();
        this.title = str;
        this.content = str2;
        this.landing_page = str3;
        this.ad_id = str4;
        this.duration = i2;
        this.video_pic = str5;
        this.play_url = str6;
        this.count_down = i3;
        this.expired_at = j;
        this.jump_type = i4;
        this.ad_position = i5;
        this.chapter_id = str7;
    }

    public static /* synthetic */ MapleAdInfo copy$default(MapleAdInfo mapleAdInfo, String str, String str2, String str3, String str4, int i2, String str5, String str6, int i3, long j, int i4, int i5, String str7, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            str = mapleAdInfo.title;
        }
        return mapleAdInfo.copy(str, (i6 & 2) != 0 ? mapleAdInfo.content : str2, (i6 & 4) != 0 ? mapleAdInfo.landing_page : str3, (i6 & 8) != 0 ? mapleAdInfo.ad_id : str4, (i6 & 16) != 0 ? mapleAdInfo.duration : i2, (i6 & 32) != 0 ? mapleAdInfo.video_pic : str5, (i6 & 64) != 0 ? mapleAdInfo.play_url : str6, (i6 & 128) != 0 ? mapleAdInfo.count_down : i3, (i6 & 256) != 0 ? mapleAdInfo.expired_at : j, (i6 & 512) != 0 ? mapleAdInfo.jump_type : i4, (i6 & 1024) != 0 ? mapleAdInfo.ad_position : i5, (i6 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? mapleAdInfo.chapter_id : str7);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getJump_type() {
        return this.jump_type;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getAd_position() {
        return this.ad_position;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getChapter_id() {
        return this.chapter_id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContent() {
        return this.content;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLanding_page() {
        return this.landing_page;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getAd_id() {
        return this.ad_id;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getDuration() {
        return this.duration;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVideo_pic() {
        return this.video_pic;
    }

    @NotNull
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getPlay_url() {
        return this.play_url;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getCount_down() {
        return this.count_down;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final long getExpired_at() {
        return this.expired_at;
    }

    @NotNull
    public final MapleAdInfo copy(@NotNull String title, @NotNull String content, @NotNull String landing_page, @NotNull String ad_id, int duration, @NotNull String video_pic, @NotNull String play_url, int count_down, long expired_at, int jump_type, int ad_position, @NotNull String chapter_id) {
        do3.r(title, content, landing_page, ad_id, video_pic);
        play_url.getClass();
        chapter_id.getClass();
        return new MapleAdInfo(title, content, landing_page, ad_id, duration, video_pic, play_url, count_down, expired_at, jump_type, ad_position, chapter_id);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MapleAdInfo)) {
            return false;
        }
        MapleAdInfo mapleAdInfo = (MapleAdInfo) other;
        return Intrinsics.b(this.title, mapleAdInfo.title) && Intrinsics.b(this.content, mapleAdInfo.content) && Intrinsics.b(this.landing_page, mapleAdInfo.landing_page) && Intrinsics.b(this.ad_id, mapleAdInfo.ad_id) && this.duration == mapleAdInfo.duration && Intrinsics.b(this.video_pic, mapleAdInfo.video_pic) && Intrinsics.b(this.play_url, mapleAdInfo.play_url) && this.count_down == mapleAdInfo.count_down && this.expired_at == mapleAdInfo.expired_at && this.jump_type == mapleAdInfo.jump_type && this.ad_position == mapleAdInfo.ad_position && Intrinsics.b(this.chapter_id, mapleAdInfo.chapter_id);
    }

    @NotNull
    public final String getAd_id() {
        return this.ad_id;
    }

    public final int getAd_position() {
        return this.ad_position;
    }

    @NotNull
    public final String getChapter_id() {
        return this.chapter_id;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    public final int getCount_down() {
        return this.count_down;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final long getExpired_at() {
        return this.expired_at;
    }

    public final int getJump_type() {
        return this.jump_type;
    }

    @NotNull
    public final String getLanding_page() {
        return this.landing_page;
    }

    @NotNull
    public final String getPlay_url() {
        return this.play_url;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final String getVideo_pic() {
        return this.video_pic;
    }

    public int hashCode() {
        return this.chapter_id.hashCode() + ij6.d(this.ad_position, ij6.d(this.jump_type, y02.c(ij6.d(this.count_down, y02.d(y02.d(ij6.d(this.duration, y02.d(y02.d(y02.d(this.title.hashCode() * 31, 31, this.content), 31, this.landing_page), 31, this.ad_id), 31), 31, this.video_pic), 31, this.play_url), 31), 31, this.expired_at), 31), 31);
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.content;
        String str3 = this.landing_page;
        String str4 = this.ad_id;
        int i2 = this.duration;
        String str5 = this.video_pic;
        String str6 = this.play_url;
        int i3 = this.count_down;
        long j = this.expired_at;
        int i4 = this.jump_type;
        int i5 = this.ad_position;
        String str7 = this.chapter_id;
        StringBuilder sbO = dv9.o("MapleAdInfo(title=", str, ", content=", str2, ", landing_page=");
        dv9.x(sbO, str3, ", ad_id=", str4, ", duration=");
        y02.p(i2, ", video_pic=", str5, ", play_url=", sbO);
        yz0.l(i3, str6, ", count_down=", ", expired_at=", sbO);
        yz0.r(sbO, j, ", jump_type=", i4);
        v10.r(i5, ", ad_position=", ", chapter_id=", str7, sbO);
        sbO.append(")");
        return sbO.toString();
    }
}
