package com.newleaf.app.android.victor.common.vote;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.ActivityInfo;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\nHÆ\u0003JO\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0083\u0004J\n\u0010#\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/newleaf/app/android/victor/common/vote/MyVotes;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "title", "", "subtitle", "get_votes_btn_text", "vote", "", "vip_guide_text", "webInfo", "Lcom/newleaf/app/android/victor/bean/ActivityInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/newleaf/app/android/victor/bean/ActivityInfo;)V", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getGet_votes_btn_text", "getVote", "()I", "getVip_guide_text", "getWebInfo", "()Lcom/newleaf/app/android/victor/bean/ActivityInfo;", "setWebInfo", "(Lcom/newleaf/app/android/victor/bean/ActivityInfo;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class MyVotes extends BaseBean {

    @Nullable
    private final String get_votes_btn_text;

    @Nullable
    private final String subtitle;

    @Nullable
    private final String title;

    @Nullable
    private final String vip_guide_text;
    private final int vote;

    @Nullable
    private ActivityInfo webInfo;

    public MyVotes(@Nullable String str, @Nullable String str2, @Nullable String str3, int i2, @Nullable String str4, @Nullable ActivityInfo activityInfo) {
        this.title = str;
        this.subtitle = str2;
        this.get_votes_btn_text = str3;
        this.vote = i2;
        this.vip_guide_text = str4;
        this.webInfo = activityInfo;
    }

    public static /* synthetic */ MyVotes copy$default(MyVotes myVotes, String str, String str2, String str3, int i2, String str4, ActivityInfo activityInfo, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = myVotes.title;
        }
        if ((i3 & 2) != 0) {
            str2 = myVotes.subtitle;
        }
        if ((i3 & 4) != 0) {
            str3 = myVotes.get_votes_btn_text;
        }
        if ((i3 & 8) != 0) {
            i2 = myVotes.vote;
        }
        if ((i3 & 16) != 0) {
            str4 = myVotes.vip_guide_text;
        }
        if ((i3 & 32) != 0) {
            activityInfo = myVotes.webInfo;
        }
        String str5 = str4;
        ActivityInfo activityInfo2 = activityInfo;
        return myVotes.copy(str, str2, str3, i2, str5, activityInfo2);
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
    public final String getGet_votes_btn_text() {
        return this.get_votes_btn_text;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getVote() {
        return this.vote;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getVip_guide_text() {
        return this.vip_guide_text;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final ActivityInfo getWebInfo() {
        return this.webInfo;
    }

    @NotNull
    public final MyVotes copy(@Nullable String title, @Nullable String subtitle, @Nullable String get_votes_btn_text, int vote, @Nullable String vip_guide_text, @Nullable ActivityInfo webInfo) {
        return new MyVotes(title, subtitle, get_votes_btn_text, vote, vip_guide_text, webInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MyVotes)) {
            return false;
        }
        MyVotes myVotes = (MyVotes) other;
        return Intrinsics.b(this.title, myVotes.title) && Intrinsics.b(this.subtitle, myVotes.subtitle) && Intrinsics.b(this.get_votes_btn_text, myVotes.get_votes_btn_text) && this.vote == myVotes.vote && Intrinsics.b(this.vip_guide_text, myVotes.vip_guide_text) && Intrinsics.b(this.webInfo, myVotes.webInfo);
    }

    @Nullable
    public final String getGet_votes_btn_text() {
        return this.get_votes_btn_text;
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
    public final String getVip_guide_text() {
        return this.vip_guide_text;
    }

    public final int getVote() {
        return this.vote;
    }

    @Nullable
    public final ActivityInfo getWebInfo() {
        return this.webInfo;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.get_votes_btn_text;
        int iD = ij6.d(this.vote, (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31);
        String str4 = this.vip_guide_text;
        int iHashCode3 = (iD + (str4 == null ? 0 : str4.hashCode())) * 31;
        ActivityInfo activityInfo = this.webInfo;
        return iHashCode3 + (activityInfo != null ? activityInfo.hashCode() : 0);
    }

    public final void setWebInfo(@Nullable ActivityInfo activityInfo) {
        this.webInfo = activityInfo;
    }

    @NotNull
    public String toString() {
        String str = this.title;
        String str2 = this.subtitle;
        String str3 = this.get_votes_btn_text;
        int i2 = this.vote;
        String str4 = this.vip_guide_text;
        ActivityInfo activityInfo = this.webInfo;
        StringBuilder sbO = dv9.o("MyVotes(title=", str, ", subtitle=", str2, ", get_votes_btn_text=");
        yz0.l(i2, str3, ", vote=", ", vip_guide_text=", sbO);
        sbO.append(str4);
        sbO.append(", webInfo=");
        sbO.append(activityInfo);
        sbO.append(")");
        return sbO.toString();
    }
}
