package com.newleaf.app.android.victor.hall.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.jl5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u001a\u001a\u00020\u001bHÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/newleaf/app/android/victor/hall/bean/ContinueWatchCardInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "matchedWatchContinueAbtest", "", "filteDay", "cardShowSecond", "continueBook", "Lcom/newleaf/app/android/victor/hall/bean/ContinueWatchBookInfo;", "<init>", "(IIILcom/newleaf/app/android/victor/hall/bean/ContinueWatchBookInfo;)V", "getMatchedWatchContinueAbtest", "()I", "getFilteDay", "getCardShowSecond", "getContinueBook", "()Lcom/newleaf/app/android/victor/hall/bean/ContinueWatchBookInfo;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ContinueWatchCardInfo extends BaseBean {

    @SerializedName("card_show_second")
    private final int cardShowSecond;

    @SerializedName("continue_book")
    @Nullable
    private final ContinueWatchBookInfo continueBook;

    @SerializedName("filte_day")
    private final int filteDay;

    @SerializedName("matched_watch_continue_abtest")
    private final int matchedWatchContinueAbtest;

    public ContinueWatchCardInfo(int i2, int i3, int i4, @Nullable ContinueWatchBookInfo continueWatchBookInfo) {
        this.matchedWatchContinueAbtest = i2;
        this.filteDay = i3;
        this.cardShowSecond = i4;
        this.continueBook = continueWatchBookInfo;
    }

    public static /* synthetic */ ContinueWatchCardInfo copy$default(ContinueWatchCardInfo continueWatchCardInfo, int i2, int i3, int i4, ContinueWatchBookInfo continueWatchBookInfo, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i2 = continueWatchCardInfo.matchedWatchContinueAbtest;
        }
        if ((i5 & 2) != 0) {
            i3 = continueWatchCardInfo.filteDay;
        }
        if ((i5 & 4) != 0) {
            i4 = continueWatchCardInfo.cardShowSecond;
        }
        if ((i5 & 8) != 0) {
            continueWatchBookInfo = continueWatchCardInfo.continueBook;
        }
        return continueWatchCardInfo.copy(i2, i3, i4, continueWatchBookInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMatchedWatchContinueAbtest() {
        return this.matchedWatchContinueAbtest;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getFilteDay() {
        return this.filteDay;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getCardShowSecond() {
        return this.cardShowSecond;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ContinueWatchBookInfo getContinueBook() {
        return this.continueBook;
    }

    @NotNull
    public final ContinueWatchCardInfo copy(int matchedWatchContinueAbtest, int filteDay, int cardShowSecond, @Nullable ContinueWatchBookInfo continueBook) {
        return new ContinueWatchCardInfo(matchedWatchContinueAbtest, filteDay, cardShowSecond, continueBook);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContinueWatchCardInfo)) {
            return false;
        }
        ContinueWatchCardInfo continueWatchCardInfo = (ContinueWatchCardInfo) other;
        return this.matchedWatchContinueAbtest == continueWatchCardInfo.matchedWatchContinueAbtest && this.filteDay == continueWatchCardInfo.filteDay && this.cardShowSecond == continueWatchCardInfo.cardShowSecond && Intrinsics.b(this.continueBook, continueWatchCardInfo.continueBook);
    }

    public final int getCardShowSecond() {
        return this.cardShowSecond;
    }

    @Nullable
    public final ContinueWatchBookInfo getContinueBook() {
        return this.continueBook;
    }

    public final int getFilteDay() {
        return this.filteDay;
    }

    public final int getMatchedWatchContinueAbtest() {
        return this.matchedWatchContinueAbtest;
    }

    public int hashCode() {
        int iD = ij6.d(this.cardShowSecond, ij6.d(this.filteDay, Integer.hashCode(this.matchedWatchContinueAbtest) * 31, 31), 31);
        ContinueWatchBookInfo continueWatchBookInfo = this.continueBook;
        return iD + (continueWatchBookInfo == null ? 0 : continueWatchBookInfo.hashCode());
    }

    @NotNull
    public String toString() {
        int i2 = this.matchedWatchContinueAbtest;
        int i3 = this.filteDay;
        int i4 = this.cardShowSecond;
        ContinueWatchBookInfo continueWatchBookInfo = this.continueBook;
        StringBuilder sbM = jl5.m(i2, i3, "ContinueWatchCardInfo(matchedWatchContinueAbtest=", ", filteDay=", ", cardShowSecond=");
        sbM.append(i4);
        sbM.append(", continueBook=");
        sbM.append(continueWatchBookInfo);
        sbM.append(")");
        return sbM.toString();
    }
}
