package com.newleaf.app.android.victor.common.vote;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.StartPlay;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B_\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\rHÆ\u0003Js\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\n\u001a\u00020\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0014\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0083\u0004J\n\u0010*\u001a\u00020\u000bHÖ\u0081\u0004J\n\u0010+\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006,"}, d2 = {"Lcom/newleaf/app/android/victor/common/vote/PreviousWinsTopBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "title", "", "subtitle", "book_pic", "book_title", CampaignEx.JSON_KEY_DESC, "watch_btn_text", "book_id", "book_type", "", "start_play", "Lcom/newleaf/app/android/victor/bean/StartPlay;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILcom/newleaf/app/android/victor/bean/StartPlay;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getBook_pic", "getBook_title", "getDesc", "getWatch_btn_text", "getBook_id", "getBook_type", "()I", "getStart_play", "()Lcom/newleaf/app/android/victor/bean/StartPlay;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PreviousWinsTopBean extends BaseBean {

    @Nullable
    private final String book_id;

    @Nullable
    private final String book_pic;

    @Nullable
    private final String book_title;
    private final int book_type;

    @Nullable
    private final String desc;

    @Nullable
    private final StartPlay start_play;

    @Nullable
    private final String subtitle;

    @Nullable
    private final String title;

    @Nullable
    private final String watch_btn_text;

    public PreviousWinsTopBean(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, int i2, @Nullable StartPlay startPlay) {
        this.title = str;
        this.subtitle = str2;
        this.book_pic = str3;
        this.book_title = str4;
        this.desc = str5;
        this.watch_btn_text = str6;
        this.book_id = str7;
        this.book_type = i2;
        this.start_play = startPlay;
    }

    public static /* synthetic */ PreviousWinsTopBean copy$default(PreviousWinsTopBean previousWinsTopBean, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i2, StartPlay startPlay, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = previousWinsTopBean.title;
        }
        if ((i3 & 2) != 0) {
            str2 = previousWinsTopBean.subtitle;
        }
        if ((i3 & 4) != 0) {
            str3 = previousWinsTopBean.book_pic;
        }
        if ((i3 & 8) != 0) {
            str4 = previousWinsTopBean.book_title;
        }
        if ((i3 & 16) != 0) {
            str5 = previousWinsTopBean.desc;
        }
        if ((i3 & 32) != 0) {
            str6 = previousWinsTopBean.watch_btn_text;
        }
        if ((i3 & 64) != 0) {
            str7 = previousWinsTopBean.book_id;
        }
        if ((i3 & 128) != 0) {
            i2 = previousWinsTopBean.book_type;
        }
        if ((i3 & 256) != 0) {
            startPlay = previousWinsTopBean.start_play;
        }
        int i4 = i2;
        StartPlay startPlay2 = startPlay;
        String str8 = str6;
        String str9 = str7;
        String str10 = str5;
        String str11 = str3;
        return previousWinsTopBean.copy(str, str2, str11, str4, str10, str8, str9, i4, startPlay2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBook_pic() {
        return this.book_pic;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBook_title() {
        return this.book_title;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getWatch_btn_text() {
        return this.watch_btn_text;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBook_id() {
        return this.book_id;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getBook_type() {
        return this.book_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    @NotNull
    public final PreviousWinsTopBean copy(@Nullable String title, @Nullable String subtitle, @Nullable String book_pic, @Nullable String book_title, @Nullable String desc, @Nullable String watch_btn_text, @Nullable String book_id, int book_type, @Nullable StartPlay start_play) {
        return new PreviousWinsTopBean(title, subtitle, book_pic, book_title, desc, watch_btn_text, book_id, book_type, start_play);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreviousWinsTopBean)) {
            return false;
        }
        PreviousWinsTopBean previousWinsTopBean = (PreviousWinsTopBean) other;
        return Intrinsics.b(this.title, previousWinsTopBean.title) && Intrinsics.b(this.subtitle, previousWinsTopBean.subtitle) && Intrinsics.b(this.book_pic, previousWinsTopBean.book_pic) && Intrinsics.b(this.book_title, previousWinsTopBean.book_title) && Intrinsics.b(this.desc, previousWinsTopBean.desc) && Intrinsics.b(this.watch_btn_text, previousWinsTopBean.watch_btn_text) && Intrinsics.b(this.book_id, previousWinsTopBean.book_id) && this.book_type == previousWinsTopBean.book_type && Intrinsics.b(this.start_play, previousWinsTopBean.start_play);
    }

    @Nullable
    public final String getBook_id() {
        return this.book_id;
    }

    @Nullable
    public final String getBook_pic() {
        return this.book_pic;
    }

    @Nullable
    public final String getBook_title() {
        return this.book_title;
    }

    public final int getBook_type() {
        return this.book_type;
    }

    @Nullable
    public final String getDesc() {
        return this.desc;
    }

    @Nullable
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getWatch_btn_text() {
        return this.watch_btn_text;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.book_pic;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.book_title;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.desc;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.watch_btn_text;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.book_id;
        int iD = ij6.d(this.book_type, (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31, 31);
        StartPlay startPlay = this.start_play;
        return iD + (startPlay != null ? startPlay.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.book_pic;
        String str4 = this.book_title;
        String str5 = this.desc;
        String str6 = this.watch_btn_text;
        String str7 = this.book_id;
        int i2 = this.book_type;
        StartPlay startPlay = this.start_play;
        StringBuilder sbO = dv9.o("PreviousWinsTopBean(title=", str, ", subtitle=", str2, ", book_pic=");
        dv9.x(sbO, str3, ", book_title=", str4, ", desc=");
        dv9.x(sbO, str5, ", watch_btn_text=", str6, ", book_id=");
        yz0.l(i2, str7, ", book_type=", ", start_play=", sbO);
        sbO.append(startPlay);
        sbO.append(")");
        return sbO.toString();
    }
}
