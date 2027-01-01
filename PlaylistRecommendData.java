package com.newleaf.app.android.victor.player.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.y02;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0006HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/PlaylistRecommendData;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "playListId", "", "currentBookId", "isFinished", "", "books", "", "Lcom/newleaf/app/android/victor/player/bean/PlaylistRecommendBook;", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/util/List;)V", "getPlayListId", "()Ljava/lang/String;", "getCurrentBookId", "()I", "getBooks", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlaylistRecommendData extends BaseBean {

    @NotNull
    private final List<PlaylistRecommendBook> books;

    @SerializedName("current_book_id")
    @NotNull
    private final String currentBookId;

    @SerializedName("is_finished")
    private final int isFinished;

    @SerializedName("playlist_id")
    @NotNull
    private final String playListId;

    public /* synthetic */ PlaylistRecommendData(String str, String str2, int i2, List list, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? "" : str, (i3 & 2) != 0 ? "" : str2, (i3 & 4) != 0 ? 0 : i2, (i3 & 8) != 0 ? new ArrayList() : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PlaylistRecommendData copy$default(PlaylistRecommendData playlistRecommendData, String str, String str2, int i2, List list, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = playlistRecommendData.playListId;
        }
        if ((i3 & 2) != 0) {
            str2 = playlistRecommendData.currentBookId;
        }
        if ((i3 & 4) != 0) {
            i2 = playlistRecommendData.isFinished;
        }
        if ((i3 & 8) != 0) {
            list = playlistRecommendData.books;
        }
        return playlistRecommendData.copy(str, str2, i2, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlayListId() {
        return this.playListId;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCurrentBookId() {
        return this.currentBookId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getIsFinished() {
        return this.isFinished;
    }

    @NotNull
    public final List<PlaylistRecommendBook> component4() {
        return this.books;
    }

    @NotNull
    public final PlaylistRecommendData copy(@NotNull String playListId, @NotNull String currentBookId, int isFinished, @NotNull List<PlaylistRecommendBook> books) {
        playListId.getClass();
        currentBookId.getClass();
        books.getClass();
        return new PlaylistRecommendData(playListId, currentBookId, isFinished, books);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaylistRecommendData)) {
            return false;
        }
        PlaylistRecommendData playlistRecommendData = (PlaylistRecommendData) other;
        return Intrinsics.b(this.playListId, playlistRecommendData.playListId) && Intrinsics.b(this.currentBookId, playlistRecommendData.currentBookId) && this.isFinished == playlistRecommendData.isFinished && Intrinsics.b(this.books, playlistRecommendData.books);
    }

    @NotNull
    public final List<PlaylistRecommendBook> getBooks() {
        return this.books;
    }

    @NotNull
    public final String getCurrentBookId() {
        return this.currentBookId;
    }

    @NotNull
    public final String getPlayListId() {
        return this.playListId;
    }

    public int hashCode() {
        return this.books.hashCode() + ij6.d(this.isFinished, y02.d(this.playListId.hashCode() * 31, 31, this.currentBookId), 31);
    }

    public final int isFinished() {
        return this.isFinished;
    }

    @NotNull
    public String toString() {
        String str = this.playListId;
        String str2 = this.currentBookId;
        int i2 = this.isFinished;
        List<PlaylistRecommendBook> list = this.books;
        StringBuilder sbO = dv9.o("PlaylistRecommendData(playListId=", str, ", currentBookId=", str2, ", isFinished=");
        sbO.append(i2);
        sbO.append(", books=");
        sbO.append(list);
        sbO.append(")");
        return sbO.toString();
    }

    public PlaylistRecommendData(@NotNull String str, @NotNull String str2, int i2, @NotNull List<PlaylistRecommendBook> list) {
        str.getClass();
        str2.getClass();
        list.getClass();
        this.playListId = str;
        this.currentBookId = str2;
        this.isFinished = i2;
        this.books = list;
    }

    public PlaylistRecommendData() {
        this(null, null, 0, null, 15, null);
    }
}
