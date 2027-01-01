package com.newleaf.app.android.victor.bean;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.gson.annotations.SerializedName;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.do3;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import defpackage.qub;
import defpackage.v10;
import defpackage.y02;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010 \n\u0002\b>\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B¥\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0014\u0012\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0003HÆ\u0003J\t\u0010E\u001a\u00020\u0006HÆ\u0003J\t\u0010F\u001a\u00020\bHÆ\u0003J\t\u0010G\u001a\u00020\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0006HÆ\u0003J\t\u0010J\u001a\u00020\u0006HÆ\u0003J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0006HÆ\u0003J\t\u0010N\u001a\u00020\u0006HÆ\u0003J\t\u0010O\u001a\u00020\u0012HÆ\u0003J\t\u0010P\u001a\u00020\u0014HÆ\u0003J\u0011\u0010Q\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0016HÆ\u0003J§\u0001\u0010R\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\u0010\b\u0002\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0016HÆ\u0001J\u0014\u0010S\u001a\u00020\u00122\b\u0010T\u001a\u0004\u0018\u00010UHÖ\u0083\u0004J\n\u0010V\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010W\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001cR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001a\"\u0004\b(\u0010\u001cR\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001a\"\u0004\b*\u0010\u001cR\u001a\u0010\u000b\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010 \"\u0004\b,\u0010\"R\u001a\u0010\f\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010 \"\u0004\b.\u0010\"R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001a\"\u0004\b0\u0010\u001cR\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001a\"\u0004\b2\u0010\u001cR\u001a\u0010\u000f\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010 \"\u0004\b4\u0010\"R\u001a\u0010\u0010\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010 \"\u0004\b6\u0010\"R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001e\u0010\u0013\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\"\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010@\"\u0004\bA\u0010B¨\u0006X"}, d2 = {"Lcom/newleaf/app/android/victor/bean/StartPlay;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "book_id", "", "chapter_id", "adult_content_remind", "", "duration", "", "play_info", "video_pic", "chapter_index", "episode_index", "clip_id", "sum_clip_id", "video_type", "screen_mode", "need_show_pre_roll", "", "aspectRatio", "", "vtt_lang", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;IJLjava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;IIZFLjava/util/List;)V", "getBook_id", "()Ljava/lang/String;", "setBook_id", "(Ljava/lang/String;)V", "getChapter_id", "setChapter_id", "getAdult_content_remind", "()I", "setAdult_content_remind", "(I)V", "getDuration", "()J", "setDuration", "(J)V", "getPlay_info", "setPlay_info", "getVideo_pic", "setVideo_pic", "getChapter_index", "setChapter_index", "getEpisode_index", "setEpisode_index", "getClip_id", "setClip_id", "getSum_clip_id", "setSum_clip_id", "getVideo_type", "setVideo_type", "getScreen_mode", "setScreen_mode", "getNeed_show_pre_roll", "()Z", "setNeed_show_pre_roll", "(Z)V", "getAspectRatio", "()F", "setAspectRatio", "(F)V", "getVtt_lang", "()Ljava/util/List;", "setVtt_lang", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "copy", "equals", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class StartPlay extends BaseBean {
    private int adult_content_remind;

    @SerializedName("aspect_ratio")
    private float aspectRatio;

    @NotNull
    private String book_id;

    @NotNull
    private String chapter_id;
    private int chapter_index;

    @NotNull
    private String clip_id;
    private long duration;
    private int episode_index;
    private boolean need_show_pre_roll;

    @NotNull
    private String play_info;
    private int screen_mode;

    @NotNull
    private String sum_clip_id;

    @NotNull
    private String video_pic;
    private int video_type;

    @Nullable
    private List<String> vtt_lang;

    public /* synthetic */ StartPlay(String str, String str2, int i2, long j, String str3, String str4, int i3, int i4, String str5, String str6, int i5, int i6, boolean z, float f, List list, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? "" : str, (i7 & 2) != 0 ? "" : str2, (i7 & 4) != 0 ? 0 : i2, (i7 & 8) != 0 ? 0L : j, (i7 & 16) != 0 ? "" : str3, (i7 & 32) != 0 ? "" : str4, (i7 & 64) != 0 ? 0 : i3, (i7 & 128) != 0 ? 0 : i4, (i7 & 256) != 0 ? "" : str5, (i7 & 512) == 0 ? str6 : "", (i7 & 1024) != 0 ? 1 : i5, (i7 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? 0 : i6, (i7 & 4096) == 0 ? z : false, (i7 & 8192) != 0 ? 1.78f : f, (i7 & 16384) != 0 ? null : list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBook_id() {
        return this.book_id;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getSum_clip_id() {
        return this.sum_clip_id;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getVideo_type() {
        return this.video_type;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getScreen_mode() {
        return this.screen_mode;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getNeed_show_pre_roll() {
        return this.need_show_pre_roll;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final float getAspectRatio() {
        return this.aspectRatio;
    }

    @Nullable
    public final List<String> component15() {
        return this.vtt_lang;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getChapter_id() {
        return this.chapter_id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getAdult_content_remind() {
        return this.adult_content_remind;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getDuration() {
        return this.duration;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPlay_info() {
        return this.play_info;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVideo_pic() {
        return this.video_pic;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getChapter_index() {
        return this.chapter_index;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getEpisode_index() {
        return this.episode_index;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getClip_id() {
        return this.clip_id;
    }

    @NotNull
    public final StartPlay copy(@NotNull String book_id, @NotNull String chapter_id, int adult_content_remind, long duration, @NotNull String play_info, @NotNull String video_pic, int chapter_index, int episode_index, @NotNull String clip_id, @NotNull String sum_clip_id, int video_type, int screen_mode, boolean need_show_pre_roll, float aspectRatio, @Nullable List<String> vtt_lang) {
        do3.r(book_id, chapter_id, play_info, video_pic, clip_id);
        sum_clip_id.getClass();
        return new StartPlay(book_id, chapter_id, adult_content_remind, duration, play_info, video_pic, chapter_index, episode_index, clip_id, sum_clip_id, video_type, screen_mode, need_show_pre_roll, aspectRatio, vtt_lang);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StartPlay)) {
            return false;
        }
        StartPlay startPlay = (StartPlay) other;
        return Intrinsics.b(this.book_id, startPlay.book_id) && Intrinsics.b(this.chapter_id, startPlay.chapter_id) && this.adult_content_remind == startPlay.adult_content_remind && this.duration == startPlay.duration && Intrinsics.b(this.play_info, startPlay.play_info) && Intrinsics.b(this.video_pic, startPlay.video_pic) && this.chapter_index == startPlay.chapter_index && this.episode_index == startPlay.episode_index && Intrinsics.b(this.clip_id, startPlay.clip_id) && Intrinsics.b(this.sum_clip_id, startPlay.sum_clip_id) && this.video_type == startPlay.video_type && this.screen_mode == startPlay.screen_mode && this.need_show_pre_roll == startPlay.need_show_pre_roll && Float.compare(this.aspectRatio, startPlay.aspectRatio) == 0 && Intrinsics.b(this.vtt_lang, startPlay.vtt_lang);
    }

    public final int getAdult_content_remind() {
        return this.adult_content_remind;
    }

    public final float getAspectRatio() {
        return this.aspectRatio;
    }

    @NotNull
    public final String getBook_id() {
        return this.book_id;
    }

    @NotNull
    public final String getChapter_id() {
        return this.chapter_id;
    }

    public final int getChapter_index() {
        return this.chapter_index;
    }

    @NotNull
    public final String getClip_id() {
        return this.clip_id;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final int getEpisode_index() {
        return this.episode_index;
    }

    public final boolean getNeed_show_pre_roll() {
        return this.need_show_pre_roll;
    }

    @NotNull
    public final String getPlay_info() {
        return this.play_info;
    }

    public final int getScreen_mode() {
        return this.screen_mode;
    }

    @NotNull
    public final String getSum_clip_id() {
        return this.sum_clip_id;
    }

    @NotNull
    public final String getVideo_pic() {
        return this.video_pic;
    }

    public final int getVideo_type() {
        return this.video_type;
    }

    @Nullable
    public final List<String> getVtt_lang() {
        return this.vtt_lang;
    }

    public int hashCode() {
        int iA = js1.a(this.aspectRatio, qub.a(ij6.d(this.screen_mode, ij6.d(this.video_type, y02.d(y02.d(ij6.d(this.episode_index, ij6.d(this.chapter_index, y02.d(y02.d(y02.c(ij6.d(this.adult_content_remind, y02.d(this.book_id.hashCode() * 31, 31, this.chapter_id), 31), 31, this.duration), 31, this.play_info), 31, this.video_pic), 31), 31), 31, this.clip_id), 31, this.sum_clip_id), 31), 31), 31, this.need_show_pre_roll), 31);
        List<String> list = this.vtt_lang;
        return iA + (list == null ? 0 : list.hashCode());
    }

    public final void setAdult_content_remind(int i2) {
        this.adult_content_remind = i2;
    }

    public final void setAspectRatio(float f) {
        this.aspectRatio = f;
    }

    public final void setBook_id(@NotNull String str) {
        str.getClass();
        this.book_id = str;
    }

    public final void setChapter_id(@NotNull String str) {
        str.getClass();
        this.chapter_id = str;
    }

    public final void setChapter_index(int i2) {
        this.chapter_index = i2;
    }

    public final void setClip_id(@NotNull String str) {
        str.getClass();
        this.clip_id = str;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setEpisode_index(int i2) {
        this.episode_index = i2;
    }

    public final void setNeed_show_pre_roll(boolean z) {
        this.need_show_pre_roll = z;
    }

    public final void setPlay_info(@NotNull String str) {
        str.getClass();
        this.play_info = str;
    }

    public final void setScreen_mode(int i2) {
        this.screen_mode = i2;
    }

    public final void setSum_clip_id(@NotNull String str) {
        str.getClass();
        this.sum_clip_id = str;
    }

    public final void setVideo_pic(@NotNull String str) {
        str.getClass();
        this.video_pic = str;
    }

    public final void setVideo_type(int i2) {
        this.video_type = i2;
    }

    public final void setVtt_lang(@Nullable List<String> list) {
        this.vtt_lang = list;
    }

    @NotNull
    public String toString() {
        String str = this.book_id;
        String str2 = this.chapter_id;
        int i2 = this.adult_content_remind;
        long j = this.duration;
        String str3 = this.play_info;
        String str4 = this.video_pic;
        int i3 = this.chapter_index;
        int i4 = this.episode_index;
        String str5 = this.clip_id;
        String str6 = this.sum_clip_id;
        int i5 = this.video_type;
        int i6 = this.screen_mode;
        boolean z = this.need_show_pre_roll;
        float f = this.aspectRatio;
        List<String> list = this.vtt_lang;
        StringBuilder sbO = dv9.o("StartPlay(book_id=", str, ", chapter_id=", str2, ", adult_content_remind=");
        sbO.append(i2);
        sbO.append(", duration=");
        sbO.append(j);
        dv9.x(sbO, ", play_info=", str3, ", video_pic=", str4);
        v10.p(i3, i4, ", chapter_index=", ", episode_index=", sbO);
        dv9.x(sbO, ", clip_id=", str5, ", sum_clip_id=", str6);
        v10.p(i5, i6, ", video_type=", ", screen_mode=", sbO);
        sbO.append(", need_show_pre_roll=");
        sbO.append(z);
        sbO.append(", aspectRatio=");
        sbO.append(f);
        sbO.append(", vtt_lang=");
        sbO.append(list);
        sbO.append(")");
        return sbO.toString();
    }

    public StartPlay(@NotNull String str, @NotNull String str2, int i2, long j, @NotNull String str3, @NotNull String str4, int i3, int i4, @NotNull String str5, @NotNull String str6, int i5, int i6, boolean z, float f, @Nullable List<String> list) {
        do3.r(str, str2, str3, str4, str5);
        str6.getClass();
        this.book_id = str;
        this.chapter_id = str2;
        this.adult_content_remind = i2;
        this.duration = j;
        this.play_info = str3;
        this.video_pic = str4;
        this.chapter_index = i3;
        this.episode_index = i4;
        this.clip_id = str5;
        this.sum_clip_id = str6;
        this.video_type = i5;
        this.screen_mode = i6;
        this.need_show_pre_roll = z;
        this.aspectRatio = f;
        this.vtt_lang = list;
    }

    public StartPlay() {
        this(null, null, 0, 0L, null, null, 0, 0, null, null, 0, 0, false, 0.0f, null, 32767, null);
    }
}
