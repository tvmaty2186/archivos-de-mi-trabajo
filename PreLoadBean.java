package com.newleaf.app.android.victor.player.bean;

import com.google.gson.reflect.TypeToken;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.PlayInfo;
import com.newleaf.app.android.victor.util.SBUtil;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.qc4;
import defpackage.v10;
import defpackage.xz8;
import defpackage.y02;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\u000bJ\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\u0011\u0010(\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bHÆ\u0003JW\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bHÆ\u0001J\u0014\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0083\u0004J\n\u0010.\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010/\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u00060"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/PreLoadBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "chapter_id", "", "serial_number", "", "duration", "play_info", "video_id", "video_pic", "vtt_lang", "", "<init>", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getChapter_id", "()Ljava/lang/String;", "getSerial_number", "()I", "getDuration", "getPlay_info", "getVideo_id", "getVideo_pic", "getVtt_lang", "()Ljava/util/List;", "setVtt_lang", "(Ljava/util/List;)V", "recommendRequestInfo", "Lcom/newleaf/app/android/victor/player/bean/RecommendRequestInfo;", "getRecommendRequestInfo", "()Lcom/newleaf/app/android/victor/player/bean/RecommendRequestInfo;", "setRecommendRequestInfo", "(Lcom/newleaf/app/android/victor/player/bean/RecommendRequestInfo;)V", "getDecodeInfo", "Lcom/newleaf/app/android/victor/bean/PlayInfo;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PreLoadBean extends BaseBean {

    @NotNull
    private final String chapter_id;
    private final int duration;

    @NotNull
    private final String play_info;

    @Nullable
    private RecommendRequestInfo recommendRequestInfo;
    private final int serial_number;

    @NotNull
    private final String video_id;

    @NotNull
    private final String video_pic;

    @Nullable
    private List<String> vtt_lang;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/newleaf/app/android/victor/player/bean/PreLoadBean$a", "Lcom/google/gson/reflect/TypeToken;", "", "Lcom/newleaf/app/android/victor/bean/PlayInfo;", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class a extends TypeToken<List<? extends PlayInfo>> {
    }

    public PreLoadBean(@NotNull String str, int i2, int i3, @NotNull String str2, @NotNull String str3, @NotNull String str4, @Nullable List<String> list) {
        ij6.w(str, str2, str3, str4);
        this.chapter_id = str;
        this.serial_number = i2;
        this.duration = i3;
        this.play_info = str2;
        this.video_id = str3;
        this.video_pic = str4;
        this.vtt_lang = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PreLoadBean copy$default(PreLoadBean preLoadBean, String str, int i2, int i3, String str2, String str3, String str4, List list, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = preLoadBean.chapter_id;
        }
        if ((i4 & 2) != 0) {
            i2 = preLoadBean.serial_number;
        }
        if ((i4 & 4) != 0) {
            i3 = preLoadBean.duration;
        }
        if ((i4 & 8) != 0) {
            str2 = preLoadBean.play_info;
        }
        if ((i4 & 16) != 0) {
            str3 = preLoadBean.video_id;
        }
        if ((i4 & 32) != 0) {
            str4 = preLoadBean.video_pic;
        }
        if ((i4 & 64) != 0) {
            list = preLoadBean.vtt_lang;
        }
        String str5 = str4;
        List list2 = list;
        String str6 = str3;
        int i5 = i3;
        return preLoadBean.copy(str, i2, i5, str2, str6, str5, list2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChapter_id() {
        return this.chapter_id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSerial_number() {
        return this.serial_number;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDuration() {
        return this.duration;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getPlay_info() {
        return this.play_info;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVideo_id() {
        return this.video_id;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getVideo_pic() {
        return this.video_pic;
    }

    @Nullable
    public final List<String> component7() {
        return this.vtt_lang;
    }

    @NotNull
    public final PreLoadBean copy(@NotNull String chapter_id, int serial_number, int duration, @NotNull String play_info, @NotNull String video_id, @NotNull String video_pic, @Nullable List<String> vtt_lang) {
        chapter_id.getClass();
        play_info.getClass();
        video_id.getClass();
        video_pic.getClass();
        return new PreLoadBean(chapter_id, serial_number, duration, play_info, video_id, video_pic, vtt_lang);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreLoadBean)) {
            return false;
        }
        PreLoadBean preLoadBean = (PreLoadBean) other;
        return Intrinsics.b(this.chapter_id, preLoadBean.chapter_id) && this.serial_number == preLoadBean.serial_number && this.duration == preLoadBean.duration && Intrinsics.b(this.play_info, preLoadBean.play_info) && Intrinsics.b(this.video_id, preLoadBean.video_id) && Intrinsics.b(this.video_pic, preLoadBean.video_pic) && Intrinsics.b(this.vtt_lang, preLoadBean.vtt_lang);
    }

    @NotNull
    public final String getChapter_id() {
        return this.chapter_id;
    }

    @Nullable
    public final List<PlayInfo> getDecodeInfo() {
        try {
            return (List) qc4.a.fromJson(xz8.z(SBUtil.PRIVATE_KEY_VERSION, this.play_info), new a().getType());
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final int getDuration() {
        return this.duration;
    }

    @NotNull
    public final String getPlay_info() {
        return this.play_info;
    }

    @Nullable
    public final RecommendRequestInfo getRecommendRequestInfo() {
        return this.recommendRequestInfo;
    }

    public final int getSerial_number() {
        return this.serial_number;
    }

    @NotNull
    public final String getVideo_id() {
        return this.video_id;
    }

    @NotNull
    public final String getVideo_pic() {
        return this.video_pic;
    }

    @Nullable
    public final List<String> getVtt_lang() {
        return this.vtt_lang;
    }

    public int hashCode() {
        int iD = y02.d(y02.d(y02.d(ij6.d(this.duration, ij6.d(this.serial_number, this.chapter_id.hashCode() * 31, 31), 31), 31, this.play_info), 31, this.video_id), 31, this.video_pic);
        List<String> list = this.vtt_lang;
        return iD + (list == null ? 0 : list.hashCode());
    }

    public final void setRecommendRequestInfo(@Nullable RecommendRequestInfo recommendRequestInfo) {
        this.recommendRequestInfo = recommendRequestInfo;
    }

    public final void setVtt_lang(@Nullable List<String> list) {
        this.vtt_lang = list;
    }

    @NotNull
    public String toString() {
        String str = this.chapter_id;
        int i2 = this.serial_number;
        int i3 = this.duration;
        String str2 = this.play_info;
        String str3 = this.video_id;
        String str4 = this.video_pic;
        List<String> list = this.vtt_lang;
        StringBuilder sbL = v10.l(i2, "PreLoadBean(chapter_id=", str, ", serial_number=", ", duration=");
        y02.p(i3, ", play_info=", str2, ", video_id=", sbL);
        dv9.x(sbL, str3, ", video_pic=", str4, ", vtt_lang=");
        return dv9.m(sbL, list, ")");
    }

    public /* synthetic */ PreLoadBean(String str, int i2, int i3, String str2, String str3, String str4, List list, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i2, i3, str2, str3, str4, (i4 & 64) != 0 ? null : list);
    }
}
