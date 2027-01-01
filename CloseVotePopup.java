package com.newleaf.app.android.victor.common.vote;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.qub;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003JO\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\tHÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\rR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/newleaf/app/android/victor/common/vote/CloseVotePopup;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "vote_id", "", "title", "subtitle", "remind_btn_text", "close_btn_text", "remind_status", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getVote_id", "()Ljava/lang/String;", "setVote_id", "(Ljava/lang/String;)V", "getTitle", "getSubtitle", "getRemind_btn_text", "getClose_btn_text", "getRemind_status", "()I", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CloseVotePopup extends BaseBean {

    @Nullable
    private final String close_btn_text;

    @Nullable
    private final String remind_btn_text;
    private final int remind_status;

    @Nullable
    private final String subtitle;

    @Nullable
    private final String title;

    @Nullable
    private String vote_id;

    public CloseVotePopup(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, int i2) {
        this.vote_id = str;
        this.title = str2;
        this.subtitle = str3;
        this.remind_btn_text = str4;
        this.close_btn_text = str5;
        this.remind_status = i2;
    }

    public static /* synthetic */ CloseVotePopup copy$default(CloseVotePopup closeVotePopup, String str, String str2, String str3, String str4, String str5, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = closeVotePopup.vote_id;
        }
        if ((i3 & 2) != 0) {
            str2 = closeVotePopup.title;
        }
        if ((i3 & 4) != 0) {
            str3 = closeVotePopup.subtitle;
        }
        if ((i3 & 8) != 0) {
            str4 = closeVotePopup.remind_btn_text;
        }
        if ((i3 & 16) != 0) {
            str5 = closeVotePopup.close_btn_text;
        }
        if ((i3 & 32) != 0) {
            i2 = closeVotePopup.remind_status;
        }
        String str6 = str5;
        int i4 = i2;
        return closeVotePopup.copy(str, str2, str3, str4, str6, i4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVote_id() {
        return this.vote_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getRemind_btn_text() {
        return this.remind_btn_text;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getClose_btn_text() {
        return this.close_btn_text;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getRemind_status() {
        return this.remind_status;
    }

    @NotNull
    public final CloseVotePopup copy(@Nullable String vote_id, @Nullable String title, @Nullable String subtitle, @Nullable String remind_btn_text, @Nullable String close_btn_text, int remind_status) {
        return new CloseVotePopup(vote_id, title, subtitle, remind_btn_text, close_btn_text, remind_status);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CloseVotePopup)) {
            return false;
        }
        CloseVotePopup closeVotePopup = (CloseVotePopup) other;
        return Intrinsics.b(this.vote_id, closeVotePopup.vote_id) && Intrinsics.b(this.title, closeVotePopup.title) && Intrinsics.b(this.subtitle, closeVotePopup.subtitle) && Intrinsics.b(this.remind_btn_text, closeVotePopup.remind_btn_text) && Intrinsics.b(this.close_btn_text, closeVotePopup.close_btn_text) && this.remind_status == closeVotePopup.remind_status;
    }

    @Nullable
    public final String getClose_btn_text() {
        return this.close_btn_text;
    }

    @Nullable
    public final String getRemind_btn_text() {
        return this.remind_btn_text;
    }

    public final int getRemind_status() {
        return this.remind_status;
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
    public final String getVote_id() {
        return this.vote_id;
    }

    public int hashCode() {
        String str = this.vote_id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.subtitle;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.remind_btn_text;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.close_btn_text;
        return Integer.hashCode(this.remind_status) + ((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31);
    }

    public final void setVote_id(@Nullable String str) {
        this.vote_id = str;
    }

    @NotNull
    public String toString() {
        String str = this.vote_id;
        String str2 = this.title;
        String str3 = this.subtitle;
        String str4 = this.remind_btn_text;
        String str5 = this.close_btn_text;
        int i2 = this.remind_status;
        StringBuilder sbO = dv9.o("CloseVotePopup(vote_id=", str, ", title=", str2, ", subtitle=");
        dv9.x(sbO, str3, ", remind_btn_text=", str4, ", close_btn_text=");
        return qub.e(i2, str5, ", remind_status=", ")", sbO);
    }
}
