package com.newleaf.app.android.victor.player.bean;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.js1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0006HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/PlayerPlaylistInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "playlistId", "", "title", "bookCount", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getPlaylistId", "()Ljava/lang/String;", "getTitle", "getBookCount", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlayerPlaylistInfo extends BaseBean {

    @SerializedName("book_count")
    private final int bookCount;

    @SerializedName("playlist_id")
    @Nullable
    private final String playlistId;

    @Nullable
    private final String title;

    public /* synthetic */ PlayerPlaylistInfo(String str, String str2, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : str2, (i3 & 4) != 0 ? 0 : i2);
    }

    public static /* synthetic */ PlayerPlaylistInfo copy$default(PlayerPlaylistInfo playerPlaylistInfo, String str, String str2, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = playerPlaylistInfo.playlistId;
        }
        if ((i3 & 2) != 0) {
            str2 = playerPlaylistInfo.title;
        }
        if ((i3 & 4) != 0) {
            i2 = playerPlaylistInfo.bookCount;
        }
        return playerPlaylistInfo.copy(str, str2, i2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlaylistId() {
        return this.playlistId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getBookCount() {
        return this.bookCount;
    }

    @NotNull
    public final PlayerPlaylistInfo copy(@Nullable String playlistId, @Nullable String title, int bookCount) {
        return new PlayerPlaylistInfo(playlistId, title, bookCount);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayerPlaylistInfo)) {
            return false;
        }
        PlayerPlaylistInfo playerPlaylistInfo = (PlayerPlaylistInfo) other;
        return Intrinsics.b(this.playlistId, playerPlaylistInfo.playlistId) && Intrinsics.b(this.title, playerPlaylistInfo.title) && this.bookCount == playerPlaylistInfo.bookCount;
    }

    public final int getBookCount() {
        return this.bookCount;
    }

    @Nullable
    public final String getPlaylistId() {
        return this.playlistId;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.playlistId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        return Integer.hashCode(this.bookCount) + ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31);
    }

    @NotNull
    public String toString() {
        String str = this.playlistId;
        String str2 = this.title;
        return js1.k(dv9.o("PlayerPlaylistInfo(playlistId=", str, ", title=", str2, ", bookCount="), ")", this.bookCount);
    }

    public PlayerPlaylistInfo(@Nullable String str, @Nullable String str2, int i2) {
        this.playlistId = str;
        this.title = str2;
        this.bookCount = i2;
    }

    public PlayerPlaylistInfo() {
        this(null, null, 0, 7, null);
    }
}
