package com.newleaf.app.android.victor.common.vote;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.js1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003JC\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0014\u0010\u0019\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/newleaf/app/android/victor/common/vote/VoteExpiredPopup;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "title", "", "subtitle", "confirm_btn_text", "next_vote_id", "isRankingPage", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getConfirm_btn_text", "getNext_vote_id", "()Z", "setRankingPage", "(Z)V", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "", "hashCode", "", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VoteExpiredPopup extends BaseBean {

    @Nullable
    private final String confirm_btn_text;
    private boolean isRankingPage;

    @Nullable
    private final String next_vote_id;

    @Nullable
    private final String subtitle;

    @Nullable
    private final String title;

    public VoteExpiredPopup(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, boolean z) {
        this.title = str;
        this.subtitle = str2;
        this.confirm_btn_text = str3;
        this.next_vote_id = str4;
        this.isRankingPage = z;
    }

    public static /* synthetic */ VoteExpiredPopup copy$default(VoteExpiredPopup voteExpiredPopup, String str, String str2, String str3, String str4, boolean z, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = voteExpiredPopup.title;
        }
        if ((i2 & 2) != 0) {
            str2 = voteExpiredPopup.subtitle;
        }
        if ((i2 & 4) != 0) {
            str3 = voteExpiredPopup.confirm_btn_text;
        }
        if ((i2 & 8) != 0) {
            str4 = voteExpiredPopup.next_vote_id;
        }
        if ((i2 & 16) != 0) {
            z = voteExpiredPopup.isRankingPage;
        }
        boolean z2 = z;
        String str5 = str3;
        return voteExpiredPopup.copy(str, str2, str5, str4, z2);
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
    public final String getConfirm_btn_text() {
        return this.confirm_btn_text;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getNext_vote_id() {
        return this.next_vote_id;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getIsRankingPage() {
        return this.isRankingPage;
    }

    @NotNull
    public final VoteExpiredPopup copy(@Nullable String title, @Nullable String subtitle, @Nullable String confirm_btn_text, @Nullable String next_vote_id, boolean isRankingPage) {
        return new VoteExpiredPopup(title, subtitle, confirm_btn_text, next_vote_id, isRankingPage);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoteExpiredPopup)) {
            return false;
        }
        VoteExpiredPopup voteExpiredPopup = (VoteExpiredPopup) other;
        return Intrinsics.b(this.title, voteExpiredPopup.title) && Intrinsics.b(this.subtitle, voteExpiredPopup.subtitle) && Intrinsics.b(this.confirm_btn_text, voteExpiredPopup.confirm_btn_text) && Intrinsics.b(this.next_vote_id, voteExpiredPopup.next_vote_id) && this.isRankingPage == voteExpiredPopup.isRankingPage;
    }

    @Nullable
    public final String getConfirm_btn_text() {
        return this.confirm_btn_text;
    }

    @Nullable
    public final String getNext_vote_id() {
        return this.next_vote_id;
    }

    @Nullable
    public final String getSubtitle() {
        return this.subtitle;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.confirm_btn_text;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.next_vote_id;
        return Boolean.hashCode(this.isRankingPage) + ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31);
    }

    public final boolean isRankingPage() {
        return this.isRankingPage;
    }

    public final void setRankingPage(boolean z) {
        this.isRankingPage = z;
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.confirm_btn_text;
        String str4 = this.next_vote_id;
        boolean z = this.isRankingPage;
        StringBuilder sbO = dv9.o("VoteExpiredPopup(title=", str, ", subtitle=", str2, ", confirm_btn_text=");
        dv9.x(sbO, str3, ", next_vote_id=", str4, ", isRankingPage=");
        return js1.l(sbO, z, ")");
    }
}
