package com.newleaf.app.android.victor.common.vote;

import android.os.Parcel;
import android.os.Parcelable;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.ec7;
import defpackage.ij6;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b(\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u007f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0011\u0010\u0012J\u0006\u0010/\u001a\u00020\bJ\u0016\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010\u001aR\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0014\"\u0004\b$\u0010\u0016R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0014\"\u0004\b%\u0010\u0016R\u001a\u0010\f\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001e\"\u0004\b'\u0010 R\u001a\u0010\r\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001e\"\u0004\b)\u0010 R\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0014\"\u0004\b*\u0010\u0016R\u001a\u0010\u000f\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0018\"\u0004\b,\u0010\u001aR\u001a\u0010\u0010\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001e\"\u0004\b.\u0010 ¨\u00065"}, d2 = {"Lcom/newleaf/app/android/victor/common/vote/Arguments;", "Landroid/os/Parcelable;", "showViewFullRank", "", "bookId", "", "chapId", "chapOrderId", "", "voteId", "coverClickable", "isFromPlayer", "needVotePage", "pageType", "isHall", "appEntry", "selectTab", "<init>", "(ZLjava/lang/String;Ljava/lang/String;ILjava/lang/String;ZZIIZLjava/lang/String;I)V", "getShowViewFullRank", "()Z", "setShowViewFullRank", "(Z)V", "getBookId", "()Ljava/lang/String;", "setBookId", "(Ljava/lang/String;)V", "getChapId", "setChapId", "getChapOrderId", "()I", "setChapOrderId", "(I)V", "getVoteId", "setVoteId", "getCoverClickable", "setCoverClickable", "setFromPlayer", "getNeedVotePage", "setNeedVotePage", "getPageType", "setPageType", "setHall", "getAppEntry", "setAppEntry", "getSelectTab", "setSelectTab", "describeContents", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class Arguments implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<Arguments> CREATOR = new ec7(5);

    @NotNull
    private String appEntry;

    @NotNull
    private String bookId;

    @NotNull
    private String chapId;
    private int chapOrderId;
    private boolean coverClickable;
    private boolean isFromPlayer;
    private boolean isHall;
    private int needVotePage;
    private int pageType;
    private int selectTab;
    private boolean showViewFullRank;

    @NotNull
    private String voteId;

    public /* synthetic */ Arguments(boolean z, String str, String str2, int i2, String str3, boolean z2, boolean z3, int i3, int i4, boolean z4, String str4, int i5, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? true : z, (i6 & 2) != 0 ? "" : str, (i6 & 4) != 0 ? "" : str2, (i6 & 8) != 0 ? -1 : i2, (i6 & 16) != 0 ? "" : str3, (i6 & 32) != 0 ? false : z2, (i6 & 64) != 0 ? false : z3, (i6 & 128) != 0 ? 0 : i3, (i6 & 256) == 0 ? i4 : 1, (i6 & 512) != 0 ? false : z4, (i6 & 1024) == 0 ? str4 : "", (i6 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? 0 : i5);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @NotNull
    public final String getAppEntry() {
        return this.appEntry;
    }

    @NotNull
    public final String getBookId() {
        return this.bookId;
    }

    @NotNull
    public final String getChapId() {
        return this.chapId;
    }

    public final int getChapOrderId() {
        return this.chapOrderId;
    }

    public final boolean getCoverClickable() {
        return this.coverClickable;
    }

    public final int getNeedVotePage() {
        return this.needVotePage;
    }

    public final int getPageType() {
        return this.pageType;
    }

    public final int getSelectTab() {
        return this.selectTab;
    }

    public final boolean getShowViewFullRank() {
        return this.showViewFullRank;
    }

    @NotNull
    public final String getVoteId() {
        return this.voteId;
    }

    /* JADX INFO: renamed from: isFromPlayer, reason: from getter */
    public final boolean getIsFromPlayer() {
        return this.isFromPlayer;
    }

    /* JADX INFO: renamed from: isHall, reason: from getter */
    public final boolean getIsHall() {
        return this.isHall;
    }

    public final void setAppEntry(@NotNull String str) {
        str.getClass();
        this.appEntry = str;
    }

    public final void setBookId(@NotNull String str) {
        str.getClass();
        this.bookId = str;
    }

    public final void setChapId(@NotNull String str) {
        str.getClass();
        this.chapId = str;
    }

    public final void setChapOrderId(int i2) {
        this.chapOrderId = i2;
    }

    public final void setCoverClickable(boolean z) {
        this.coverClickable = z;
    }

    public final void setFromPlayer(boolean z) {
        this.isFromPlayer = z;
    }

    public final void setHall(boolean z) {
        this.isHall = z;
    }

    public final void setNeedVotePage(int i2) {
        this.needVotePage = i2;
    }

    public final void setPageType(int i2) {
        this.pageType = i2;
    }

    public final void setSelectTab(int i2) {
        this.selectTab = i2;
    }

    public final void setShowViewFullRank(boolean z) {
        this.showViewFullRank = z;
    }

    public final void setVoteId(@NotNull String str) {
        str.getClass();
        this.voteId = str;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        dest.getClass();
        dest.writeInt(this.showViewFullRank ? 1 : 0);
        dest.writeString(this.bookId);
        dest.writeString(this.chapId);
        dest.writeInt(this.chapOrderId);
        dest.writeString(this.voteId);
        dest.writeInt(this.coverClickable ? 1 : 0);
        dest.writeInt(this.isFromPlayer ? 1 : 0);
        dest.writeInt(this.needVotePage);
        dest.writeInt(this.pageType);
        dest.writeInt(this.isHall ? 1 : 0);
        dest.writeString(this.appEntry);
        dest.writeInt(this.selectTab);
    }

    public Arguments(boolean z, @NotNull String str, @NotNull String str2, int i2, @NotNull String str3, boolean z2, boolean z3, int i3, int i4, boolean z4, @NotNull String str4, int i5) {
        ij6.w(str, str2, str3, str4);
        this.showViewFullRank = z;
        this.bookId = str;
        this.chapId = str2;
        this.chapOrderId = i2;
        this.voteId = str3;
        this.coverClickable = z2;
        this.isFromPlayer = z3;
        this.needVotePage = i3;
        this.pageType = i4;
        this.isHall = z4;
        this.appEntry = str4;
        this.selectTab = i5;
    }

    public Arguments() {
        this(false, null, null, 0, null, false, false, 0, 0, false, null, 0, 4095, null);
    }
}
