package com.newleaf.app.android.victor.player.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.js1;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\nHÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003Jo\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0014\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0083\u0004J\n\u0010+\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010,\u001a\u00020\nHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011¨\u0006-"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/AdChapterFreeConfig;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "display_position", "", "ad_type", "replace_ad_type", "max_exposure", "watch_ad", "unlock_chapters", "max_free_chapter_id", "", "show_skip_btn_sec", "skip_wait_sec", "daily_limit", "<init>", "(IIIIIILjava/lang/String;III)V", "getDisplay_position", "()I", "getAd_type", "getReplace_ad_type", "getMax_exposure", "getWatch_ad", "getUnlock_chapters", "getMax_free_chapter_id", "()Ljava/lang/String;", "getShow_skip_btn_sec", "getSkip_wait_sec", "getDaily_limit", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class AdChapterFreeConfig extends BaseBean {
    private final int ad_type;
    private final int daily_limit;
    private final int display_position;
    private final int max_exposure;

    @Nullable
    private final String max_free_chapter_id;
    private final int replace_ad_type;
    private final int show_skip_btn_sec;
    private final int skip_wait_sec;
    private final int unlock_chapters;
    private final int watch_ad;

    public /* synthetic */ AdChapterFreeConfig(int i2, int i3, int i4, int i5, int i6, int i7, String str, int i8, int i9, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i2, i3, i4, i5, i6, i7, str, i8, i9, (i11 & 512) != 0 ? 0 : i10);
    }

    public static /* synthetic */ AdChapterFreeConfig copy$default(AdChapterFreeConfig adChapterFreeConfig, int i2, int i3, int i4, int i5, int i6, int i7, String str, int i8, int i9, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i2 = adChapterFreeConfig.display_position;
        }
        if ((i11 & 2) != 0) {
            i3 = adChapterFreeConfig.ad_type;
        }
        if ((i11 & 4) != 0) {
            i4 = adChapterFreeConfig.replace_ad_type;
        }
        if ((i11 & 8) != 0) {
            i5 = adChapterFreeConfig.max_exposure;
        }
        if ((i11 & 16) != 0) {
            i6 = adChapterFreeConfig.watch_ad;
        }
        if ((i11 & 32) != 0) {
            i7 = adChapterFreeConfig.unlock_chapters;
        }
        if ((i11 & 64) != 0) {
            str = adChapterFreeConfig.max_free_chapter_id;
        }
        if ((i11 & 128) != 0) {
            i8 = adChapterFreeConfig.show_skip_btn_sec;
        }
        if ((i11 & 256) != 0) {
            i9 = adChapterFreeConfig.skip_wait_sec;
        }
        if ((i11 & 512) != 0) {
            i10 = adChapterFreeConfig.daily_limit;
        }
        int i12 = i9;
        int i13 = i10;
        String str2 = str;
        int i14 = i8;
        int i15 = i6;
        int i16 = i7;
        return adChapterFreeConfig.copy(i2, i3, i4, i5, i15, i16, str2, i14, i12, i13);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getDisplay_position() {
        return this.display_position;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getDaily_limit() {
        return this.daily_limit;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getAd_type() {
        return this.ad_type;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getReplace_ad_type() {
        return this.replace_ad_type;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getMax_exposure() {
        return this.max_exposure;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getWatch_ad() {
        return this.watch_ad;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getUnlock_chapters() {
        return this.unlock_chapters;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getMax_free_chapter_id() {
        return this.max_free_chapter_id;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getShow_skip_btn_sec() {
        return this.show_skip_btn_sec;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getSkip_wait_sec() {
        return this.skip_wait_sec;
    }

    @NotNull
    public final AdChapterFreeConfig copy(int display_position, int ad_type, int replace_ad_type, int max_exposure, int watch_ad, int unlock_chapters, @Nullable String max_free_chapter_id, int show_skip_btn_sec, int skip_wait_sec, int daily_limit) {
        return new AdChapterFreeConfig(display_position, ad_type, replace_ad_type, max_exposure, watch_ad, unlock_chapters, max_free_chapter_id, show_skip_btn_sec, skip_wait_sec, daily_limit);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdChapterFreeConfig)) {
            return false;
        }
        AdChapterFreeConfig adChapterFreeConfig = (AdChapterFreeConfig) other;
        return this.display_position == adChapterFreeConfig.display_position && this.ad_type == adChapterFreeConfig.ad_type && this.replace_ad_type == adChapterFreeConfig.replace_ad_type && this.max_exposure == adChapterFreeConfig.max_exposure && this.watch_ad == adChapterFreeConfig.watch_ad && this.unlock_chapters == adChapterFreeConfig.unlock_chapters && Intrinsics.b(this.max_free_chapter_id, adChapterFreeConfig.max_free_chapter_id) && this.show_skip_btn_sec == adChapterFreeConfig.show_skip_btn_sec && this.skip_wait_sec == adChapterFreeConfig.skip_wait_sec && this.daily_limit == adChapterFreeConfig.daily_limit;
    }

    public final int getAd_type() {
        return this.ad_type;
    }

    public final int getDaily_limit() {
        return this.daily_limit;
    }

    public final int getDisplay_position() {
        return this.display_position;
    }

    public final int getMax_exposure() {
        return this.max_exposure;
    }

    @Nullable
    public final String getMax_free_chapter_id() {
        return this.max_free_chapter_id;
    }

    public final int getReplace_ad_type() {
        return this.replace_ad_type;
    }

    public final int getShow_skip_btn_sec() {
        return this.show_skip_btn_sec;
    }

    public final int getSkip_wait_sec() {
        return this.skip_wait_sec;
    }

    public final int getUnlock_chapters() {
        return this.unlock_chapters;
    }

    public final int getWatch_ad() {
        return this.watch_ad;
    }

    public int hashCode() {
        int iD = ij6.d(this.unlock_chapters, ij6.d(this.watch_ad, ij6.d(this.max_exposure, ij6.d(this.replace_ad_type, ij6.d(this.ad_type, Integer.hashCode(this.display_position) * 31, 31), 31), 31), 31), 31);
        String str = this.max_free_chapter_id;
        return Integer.hashCode(this.daily_limit) + ij6.d(this.skip_wait_sec, ij6.d(this.show_skip_btn_sec, (iD + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
    }

    @NotNull
    public String toString() {
        int i2 = this.display_position;
        int i3 = this.ad_type;
        int i4 = this.replace_ad_type;
        int i5 = this.max_exposure;
        int i6 = this.watch_ad;
        int i7 = this.unlock_chapters;
        String str = this.max_free_chapter_id;
        int i8 = this.show_skip_btn_sec;
        int i9 = this.skip_wait_sec;
        int i10 = this.daily_limit;
        StringBuilder sbM = jl5.m(i2, i3, "AdChapterFreeConfig(display_position=", ", ad_type=", ", replace_ad_type=");
        dv9.r(i4, i5, ", max_exposure=", ", watch_ad=", sbM);
        dv9.r(i6, i7, ", unlock_chapters=", ", max_free_chapter_id=", sbM);
        yz0.l(i8, str, ", show_skip_btn_sec=", ", skip_wait_sec=", sbM);
        return js1.h(i9, i10, ", daily_limit=", ")", sbM);
    }

    public AdChapterFreeConfig(int i2, int i3, int i4, int i5, int i6, int i7, @Nullable String str, int i8, int i9, int i10) {
        this.display_position = i2;
        this.ad_type = i3;
        this.replace_ad_type = i4;
        this.max_exposure = i5;
        this.watch_ad = i6;
        this.unlock_chapters = i7;
        this.max_free_chapter_id = str;
        this.show_skip_btn_sec = i8;
        this.skip_wait_sec = i9;
        this.daily_limit = i10;
    }
}
