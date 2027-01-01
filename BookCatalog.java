package com.crazymaple.reelshort.common.bean;

import androidx.core.app.NotificationCompat;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.js1;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b2\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bw\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0007\u0012\u0006\u0010\u0010\u001a\u00020\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0007HÆ\u0003J\t\u0010/\u001a\u00020\u0007HÆ\u0003J\t\u00100\u001a\u00020\u0007HÆ\u0003J\t\u00101\u001a\u00020\u0007HÆ\u0003J\t\u00102\u001a\u00020\u0007HÆ\u0003J\t\u00103\u001a\u00020\u0007HÆ\u0003J\t\u00104\u001a\u00020\u0007HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0007HÆ\u0003J\t\u00107\u001a\u00020\u0007HÆ\u0003J\u0093\u0001\u00108\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00072\b\b\u0002\u0010\u0010\u001a\u00020\u0007HÆ\u0001J\u0014\u00109\u001a\u00020:2\b\u0010;\u001a\u0004\u0018\u00010<HÖ\u0083\u0004J\n\u0010=\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010>\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0014\"\u0004\b\u0016\u0010\u0017R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001e\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001a\"\u0004\b\u001c\u0010\u001dR\u001e\u0010\t\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001dR\u001e\u0010\n\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001a\"\u0004\b!\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0016\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u0016\u0010\r\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001aR \u0010\u000e\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0014\"\u0004\b&\u0010\u0017R\u001e\u0010\u000f\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u001a\"\u0004\b(\u0010\u001dR\u001e\u0010\u0010\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001a\"\u0004\b*\u0010\u001d¨\u0006?"}, d2 = {"Lcom/crazymaple/reelshort/common/bean/BookCatalog;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "chapterId", "", "chapterName", "coverPic", NotificationCompat.CATEGORY_STATUS, "", "lockStatus", "originalUnlockCoins", "unlockCoins", "sequence", "publishTime", "volumeId", "volumeName", "readStatus", "limitedStatus", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIIIILjava/lang/String;II)V", "getChapterId", "()Ljava/lang/String;", "getChapterName", "setChapterName", "(Ljava/lang/String;)V", "getCoverPic", "getStatus", "()I", "getLockStatus", "setLockStatus", "(I)V", "getOriginalUnlockCoins", "setOriginalUnlockCoins", "getUnlockCoins", "setUnlockCoins", "getSequence", "getPublishTime", "getVolumeId", "getVolumeName", "setVolumeName", "getReadStatus", "setReadStatus", "getLimitedStatus", "setLimitedStatus", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class BookCatalog extends BaseBean {

    @SerializedName("chapter_id")
    @Nullable
    private final String chapterId;

    @SerializedName("chapter_name")
    @Nullable
    private String chapterName;

    @SerializedName("cover_pic")
    @Nullable
    private final String coverPic;

    @SerializedName("limited_status")
    private int limitedStatus;

    @SerializedName("lock_status")
    private int lockStatus;

    @SerializedName("original_unlock_coins")
    private int originalUnlockCoins;

    @SerializedName("publish_time")
    private final int publishTime;

    @SerializedName("read_status")
    private int readStatus;
    private final int sequence;
    private final int status;

    @SerializedName("unlock_coins")
    private int unlockCoins;

    @SerializedName("volume_id")
    private final int volumeId;

    @SerializedName("volume_name")
    @Nullable
    private String volumeName;

    public BookCatalog(@Nullable String str, @Nullable String str2, @Nullable String str3, int i2, int i3, int i4, int i5, int i6, int i7, int i8, @Nullable String str4, int i9, int i10) {
        this.chapterId = str;
        this.chapterName = str2;
        this.coverPic = str3;
        this.status = i2;
        this.lockStatus = i3;
        this.originalUnlockCoins = i4;
        this.unlockCoins = i5;
        this.sequence = i6;
        this.publishTime = i7;
        this.volumeId = i8;
        this.volumeName = str4;
        this.readStatus = i9;
        this.limitedStatus = i10;
    }

    public static /* synthetic */ BookCatalog copy$default(BookCatalog bookCatalog, String str, String str2, String str3, int i2, int i3, int i4, int i5, int i6, int i7, int i8, String str4, int i9, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = bookCatalog.chapterId;
        }
        return bookCatalog.copy(str, (i11 & 2) != 0 ? bookCatalog.chapterName : str2, (i11 & 4) != 0 ? bookCatalog.coverPic : str3, (i11 & 8) != 0 ? bookCatalog.status : i2, (i11 & 16) != 0 ? bookCatalog.lockStatus : i3, (i11 & 32) != 0 ? bookCatalog.originalUnlockCoins : i4, (i11 & 64) != 0 ? bookCatalog.unlockCoins : i5, (i11 & 128) != 0 ? bookCatalog.sequence : i6, (i11 & 256) != 0 ? bookCatalog.publishTime : i7, (i11 & 512) != 0 ? bookCatalog.volumeId : i8, (i11 & 1024) != 0 ? bookCatalog.volumeName : str4, (i11 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? bookCatalog.readStatus : i9, (i11 & 4096) != 0 ? bookCatalog.limitedStatus : i10);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChapterId() {
        return this.chapterId;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getVolumeId() {
        return this.volumeId;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getVolumeName() {
        return this.volumeName;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getReadStatus() {
        return this.readStatus;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final int getLimitedStatus() {
        return this.limitedStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getChapterName() {
        return this.chapterName;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getCoverPic() {
        return this.coverPic;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getLockStatus() {
        return this.lockStatus;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getOriginalUnlockCoins() {
        return this.originalUnlockCoins;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getUnlockCoins() {
        return this.unlockCoins;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getSequence() {
        return this.sequence;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getPublishTime() {
        return this.publishTime;
    }

    @NotNull
    public final BookCatalog copy(@Nullable String chapterId, @Nullable String chapterName, @Nullable String coverPic, int status, int lockStatus, int originalUnlockCoins, int unlockCoins, int sequence, int publishTime, int volumeId, @Nullable String volumeName, int readStatus, int limitedStatus) {
        return new BookCatalog(chapterId, chapterName, coverPic, status, lockStatus, originalUnlockCoins, unlockCoins, sequence, publishTime, volumeId, volumeName, readStatus, limitedStatus);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookCatalog)) {
            return false;
        }
        BookCatalog bookCatalog = (BookCatalog) other;
        return Intrinsics.b(this.chapterId, bookCatalog.chapterId) && Intrinsics.b(this.chapterName, bookCatalog.chapterName) && Intrinsics.b(this.coverPic, bookCatalog.coverPic) && this.status == bookCatalog.status && this.lockStatus == bookCatalog.lockStatus && this.originalUnlockCoins == bookCatalog.originalUnlockCoins && this.unlockCoins == bookCatalog.unlockCoins && this.sequence == bookCatalog.sequence && this.publishTime == bookCatalog.publishTime && this.volumeId == bookCatalog.volumeId && Intrinsics.b(this.volumeName, bookCatalog.volumeName) && this.readStatus == bookCatalog.readStatus && this.limitedStatus == bookCatalog.limitedStatus;
    }

    @Nullable
    public final String getChapterId() {
        return this.chapterId;
    }

    @Nullable
    public final String getChapterName() {
        return this.chapterName;
    }

    @Nullable
    public final String getCoverPic() {
        return this.coverPic;
    }

    public final int getLimitedStatus() {
        return this.limitedStatus;
    }

    public final int getLockStatus() {
        return this.lockStatus;
    }

    public final int getOriginalUnlockCoins() {
        return this.originalUnlockCoins;
    }

    public final int getPublishTime() {
        return this.publishTime;
    }

    public final int getReadStatus() {
        return this.readStatus;
    }

    public final int getSequence() {
        return this.sequence;
    }

    public final int getStatus() {
        return this.status;
    }

    public final int getUnlockCoins() {
        return this.unlockCoins;
    }

    public final int getVolumeId() {
        return this.volumeId;
    }

    @Nullable
    public final String getVolumeName() {
        return this.volumeName;
    }

    public int hashCode() {
        String str = this.chapterId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.chapterName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.coverPic;
        int iD = ij6.d(this.volumeId, ij6.d(this.publishTime, ij6.d(this.sequence, ij6.d(this.unlockCoins, ij6.d(this.originalUnlockCoins, ij6.d(this.lockStatus, ij6.d(this.status, (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31, 31), 31), 31), 31), 31), 31), 31);
        String str4 = this.volumeName;
        return Integer.hashCode(this.limitedStatus) + ij6.d(this.readStatus, (iD + (str4 != null ? str4.hashCode() : 0)) * 31, 31);
    }

    public final void setChapterName(@Nullable String str) {
        this.chapterName = str;
    }

    public final void setLimitedStatus(int i2) {
        this.limitedStatus = i2;
    }

    public final void setLockStatus(int i2) {
        this.lockStatus = i2;
    }

    public final void setOriginalUnlockCoins(int i2) {
        this.originalUnlockCoins = i2;
    }

    public final void setReadStatus(int i2) {
        this.readStatus = i2;
    }

    public final void setUnlockCoins(int i2) {
        this.unlockCoins = i2;
    }

    public final void setVolumeName(@Nullable String str) {
        this.volumeName = str;
    }

    @NotNull
    public String toString() {
        String str = this.chapterId;
        String str2 = this.chapterName;
        String str3 = this.coverPic;
        int i2 = this.status;
        int i3 = this.lockStatus;
        int i4 = this.originalUnlockCoins;
        int i5 = this.unlockCoins;
        int i6 = this.sequence;
        int i7 = this.publishTime;
        int i8 = this.volumeId;
        String str4 = this.volumeName;
        int i9 = this.readStatus;
        int i10 = this.limitedStatus;
        StringBuilder sbO = dv9.o("BookCatalog(chapterId=", str, ", chapterName=", str2, ", coverPic=");
        yz0.l(i2, str3, ", status=", ", lockStatus=", sbO);
        dv9.r(i3, i4, ", originalUnlockCoins=", ", unlockCoins=", sbO);
        dv9.r(i5, i6, ", sequence=", ", publishTime=", sbO);
        dv9.r(i7, i8, ", volumeId=", ", volumeName=", sbO);
        yz0.l(i9, str4, ", readStatus=", ", limitedStatus=", sbO);
        return js1.k(sbO, ")", i10);
    }
}
