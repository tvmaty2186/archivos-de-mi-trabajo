package com.newleaf.app.android.victor.webReward;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.bean.StartPlay;
import defpackage.ij6;
import defpackage.v10;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003JM\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0083\u0004J\n\u0010!\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\"\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006#"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/JumpPlayerParams;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "bookId", "", "bookType", "", "chapterId", "shelfId", "start_play", "Lcom/newleaf/app/android/victor/bean/StartPlay;", "scene", "<init>", "(Ljava/lang/String;ILjava/lang/String;ILcom/newleaf/app/android/victor/bean/StartPlay;Ljava/lang/String;)V", "getBookId", "()Ljava/lang/String;", "getBookType", "()I", "getChapterId", "getShelfId", "getStart_play", "()Lcom/newleaf/app/android/victor/bean/StartPlay;", "getScene", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class JumpPlayerParams extends BaseBean {

    @Nullable
    private final String bookId;
    private final int bookType;

    @Nullable
    private final String chapterId;

    @Nullable
    private final String scene;
    private final int shelfId;

    @Nullable
    private final StartPlay start_play;

    public JumpPlayerParams(@Nullable String str, int i2, @Nullable String str2, int i3, @Nullable StartPlay startPlay, @Nullable String str3) {
        this.bookId = str;
        this.bookType = i2;
        this.chapterId = str2;
        this.shelfId = i3;
        this.start_play = startPlay;
        this.scene = str3;
    }

    public static /* synthetic */ JumpPlayerParams copy$default(JumpPlayerParams jumpPlayerParams, String str, int i2, String str2, int i3, StartPlay startPlay, String str3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = jumpPlayerParams.bookId;
        }
        if ((i4 & 2) != 0) {
            i2 = jumpPlayerParams.bookType;
        }
        if ((i4 & 4) != 0) {
            str2 = jumpPlayerParams.chapterId;
        }
        if ((i4 & 8) != 0) {
            i3 = jumpPlayerParams.shelfId;
        }
        if ((i4 & 16) != 0) {
            startPlay = jumpPlayerParams.start_play;
        }
        if ((i4 & 32) != 0) {
            str3 = jumpPlayerParams.scene;
        }
        StartPlay startPlay2 = startPlay;
        String str4 = str3;
        return jumpPlayerParams.copy(str, i2, str2, i3, startPlay2, str4);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBookId() {
        return this.bookId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getBookType() {
        return this.bookType;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getChapterId() {
        return this.chapterId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getShelfId() {
        return this.shelfId;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getScene() {
        return this.scene;
    }

    @NotNull
    public final JumpPlayerParams copy(@Nullable String bookId, int bookType, @Nullable String chapterId, int shelfId, @Nullable StartPlay start_play, @Nullable String scene) {
        return new JumpPlayerParams(bookId, bookType, chapterId, shelfId, start_play, scene);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JumpPlayerParams)) {
            return false;
        }
        JumpPlayerParams jumpPlayerParams = (JumpPlayerParams) other;
        return Intrinsics.b(this.bookId, jumpPlayerParams.bookId) && this.bookType == jumpPlayerParams.bookType && Intrinsics.b(this.chapterId, jumpPlayerParams.chapterId) && this.shelfId == jumpPlayerParams.shelfId && Intrinsics.b(this.start_play, jumpPlayerParams.start_play) && Intrinsics.b(this.scene, jumpPlayerParams.scene);
    }

    @Nullable
    public final String getBookId() {
        return this.bookId;
    }

    public final int getBookType() {
        return this.bookType;
    }

    @Nullable
    public final String getChapterId() {
        return this.chapterId;
    }

    @Nullable
    public final String getScene() {
        return this.scene;
    }

    public final int getShelfId() {
        return this.shelfId;
    }

    @Nullable
    public final StartPlay getStart_play() {
        return this.start_play;
    }

    public int hashCode() {
        String str = this.bookId;
        int iD = ij6.d(this.bookType, (str == null ? 0 : str.hashCode()) * 31, 31);
        String str2 = this.chapterId;
        int iD2 = ij6.d(this.shelfId, (iD + (str2 == null ? 0 : str2.hashCode())) * 31, 31);
        StartPlay startPlay = this.start_play;
        int iHashCode = (iD2 + (startPlay == null ? 0 : startPlay.hashCode())) * 31;
        String str3 = this.scene;
        return iHashCode + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.bookId;
        int i2 = this.bookType;
        String str2 = this.chapterId;
        int i3 = this.shelfId;
        StartPlay startPlay = this.start_play;
        String str3 = this.scene;
        StringBuilder sbL = v10.l(i2, "JumpPlayerParams(bookId=", str, ", bookType=", ", chapterId=");
        yz0.l(i3, str2, ", shelfId=", ", start_play=", sbL);
        sbL.append(startPlay);
        sbL.append(", scene=");
        sbL.append(str3);
        sbL.append(")");
        return sbL.toString();
    }
}
