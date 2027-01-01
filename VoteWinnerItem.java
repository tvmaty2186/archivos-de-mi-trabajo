package com.newleaf.app.android.victor.common.vote;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.StartPlay;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.yz0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bm\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010'\u001a\u00020\fHÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u0010)\u001a\u00020\fHÆ\u0003J\u0083\u0001\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\fHÆ\u0001J\u0014\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0083\u0004J\n\u0010/\u001a\u00020\fHÖ\u0081\u0004J\n\u00100\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001c¨\u00061"}, d2 = {"Lcom/newleaf/app/android/victor/common/vote/VoteWinnerItem;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "t_book_id", "", "book_title", "book_id", "book_pic", "tag", "", "online_title", "online_subtitle", "online_status", "", "start_play", "Lcom/newleaf/app/android/victor/bean/StartPlay;", "book_type", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;ILcom/newleaf/app/android/victor/bean/StartPlay;I)V", "getT_book_id", "()Ljava/lang/String;", "getBook_title", "getBook_id", "getBook_pic", "getTag", "()Ljava/util/List;", "getOnline_title", "getOnline_subtitle", "getOnline_status", "()I", "getStart_play", "()Lcom/newleaf/app/android/victor/bean/StartPlay;", "getBook_type", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VoteWinnerItem extends BaseBean {

    @Nullable
    private final String book_id;

    @Nullable
    private final String book_pic;

    @Nullable
    private final String book_title;
    private final int book_type;
    private final int online_status;

    @Nullable
    private final String online_subtitle;

    @Nullable
    private final String online_title;

    @Nullable
    private final StartPlay start_play;

    @Nullable
    private final String t_book_id;

    @Nullable
    private final List<String> tag;

    public VoteWinnerItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable List<String> list, @Nullable String str5, @Nullable String str6, int i2, @Nullable StartPlay startPlay, int i3) {
        this.t_book_id = str;
        this.book_title = str2;
        this.book_id = str3;
        this.book_pic = str4;
        this.tag = list;
        this.online_title = str5;
        this.online_subtitle = str6;
        this.online_status = i2;
        this.start_play = startPlay;
        this.book_type = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ VoteWinnerItem copy$default(VoteWinnerItem voteWinnerItem, String str, String str2, String str3, String str4, List list, String str5, String str6, int i2, StartPlay startPlay, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = voteWinnerItem.t_book_id;
        }
        if ((i4 & 2) != 0) {
            str2 = voteWinnerItem.book_title;
        }
        if ((i4 & 4) != 0) {
            str3 = voteWinnerItem.book_id;
        }
        if ((i4 & 8) != 0) {
            str4 = voteWinnerItem.book_pic;
        }
        if ((i4 & 16) != 0) {
            list = voteWinnerItem.tag;
        }
        if ((i4 & 32) != 0) {
            str5 = voteWinnerItem.online_title;
        }
        if ((i4 & 64) != 0) {
            str6 = voteWinnerItem.online_subtitle;
        }
        if ((i4 & 128) != 0) {
            i2 = voteWinnerItem.online_status;
        }
        if ((i4 & 256) != 0) {
            startPlay = voteWinnerItem.start_play;
        }
        if ((i4 & 512) != 0) {
            i3 = voteWinnerItem.book_type;
        }
        StartPlay startPlay2 = startPlay;
        int i5 = i3;
        String str7 = str6;
        int i6 = i2;
        List list2 = list;
        String str8 = str5;
        return voteWinnerItem.copy(str, str2, str3, str4, list2, str8, str7, i6, startPlay2, i5);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getT_book_id() {
        return this.t_book_id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getBook_type() {
        return this.book_type;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBook_title() {
        return this.book_title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBook_id() {
        return this.book_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getBook_pic() {
        return this.book_pic;
    }

    @Nullable
    public final List<String> component5() {
        return this.tag;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getOnline_title() {
        return this.online_title;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getOnline_subtitle() {
        return this.online_subtitle;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getOnline_status() {
        return this.online_status;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    @NotNull
    public final VoteWinnerItem copy(@Nullable String t_book_id, @Nullable String book_title, @Nullable String book_id, @Nullable String book_pic, @Nullable List<String> tag, @Nullable String online_title, @Nullable String online_subtitle, int online_status, @Nullable StartPlay start_play, int book_type) {
        return new VoteWinnerItem(t_book_id, book_title, book_id, book_pic, tag, online_title, online_subtitle, online_status, start_play, book_type);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoteWinnerItem)) {
            return false;
        }
        VoteWinnerItem voteWinnerItem = (VoteWinnerItem) other;
        return Intrinsics.b(this.t_book_id, voteWinnerItem.t_book_id) && Intrinsics.b(this.book_title, voteWinnerItem.book_title) && Intrinsics.b(this.book_id, voteWinnerItem.book_id) && Intrinsics.b(this.book_pic, voteWinnerItem.book_pic) && Intrinsics.b(this.tag, voteWinnerItem.tag) && Intrinsics.b(this.online_title, voteWinnerItem.online_title) && Intrinsics.b(this.online_subtitle, voteWinnerItem.online_subtitle) && this.online_status == voteWinnerItem.online_status && Intrinsics.b(this.start_play, voteWinnerItem.start_play) && this.book_type == voteWinnerItem.book_type;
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

    public final int getOnline_status() {
        return this.online_status;
    }

    @Nullable
    public final String getOnline_subtitle() {
        return this.online_subtitle;
    }

    @Nullable
    public final String getOnline_title() {
        return this.online_title;
    }

    @Nullable
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    @Nullable
    public final String getT_book_id() {
        return this.t_book_id;
    }

    @Nullable
    public final List<String> getTag() {
        return this.tag;
    }

    public int hashCode() {
        String str = this.t_book_id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.book_title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.book_id;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.book_pic;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list = this.tag;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.online_title;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.online_subtitle;
        int iD = ij6.d(this.online_status, (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31, 31);
        StartPlay startPlay = this.start_play;
        return Integer.hashCode(this.book_type) + ((iD + (startPlay != null ? startPlay.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        String str = this.t_book_id;
        String str2 = this.book_title;
        String str3 = this.book_id;
        String str4 = this.book_pic;
        List<String> list = this.tag;
        String str5 = this.online_title;
        String str6 = this.online_subtitle;
        int i2 = this.online_status;
        StartPlay startPlay = this.start_play;
        int i3 = this.book_type;
        StringBuilder sbO = dv9.o("VoteWinnerItem(t_book_id=", str, ", book_title=", str2, ", book_id=");
        dv9.x(sbO, str3, ", book_pic=", str4, ", tag=");
        sbO.append(list);
        sbO.append(", online_title=");
        sbO.append(str5);
        sbO.append(", online_subtitle=");
        yz0.l(i2, str6, ", online_status=", ", start_play=", sbO);
        sbO.append(startPlay);
        sbO.append(", book_type=");
        sbO.append(i3);
        sbO.append(")");
        return sbO.toString();
    }
}
