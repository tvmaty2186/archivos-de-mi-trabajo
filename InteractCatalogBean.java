package com.newleaf.app.android.victor.interackPlayer.bean;

import androidx.core.app.NotificationCompat;
import com.crazymaple.eventtracking.internal.db.DynamicRoomEventStore;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.nn4;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b4\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0012J\u000f\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0016\u0010\u0012J\u0011\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001a\u0010\bJ\u001a\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001d\u0010\bJ\u0010\u0010\u001e\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0012J\u001a\u0010!\u001a\u00020\t2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010#\u001a\u0004\b$\u0010\b\"\u0004\b%\u0010\u0006R\u001a\u0010&\u001a\u00020\u00038\u0006X\u0086D¢\u0006\f\n\u0004\b&\u0010#\u001a\u0004\b'\u0010\bR\u001a\u0010(\u001a\u00020\u00038\u0006X\u0086D¢\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b)\u0010\bR\u001a\u0010*\u001a\u00020\u00038\u0006X\u0086D¢\u0006\f\n\u0004\b*\u0010#\u001a\u0004\b+\u0010\bR\"\u0010,\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010#\u001a\u0004\b-\u0010\b\"\u0004\b.\u0010\u0006R\u001a\u0010/\u001a\u00020\u00108\u0006X\u0086D¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u0010\u0012R\"\u00102\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b2\u00100\u001a\u0004\b2\u0010\u0012\"\u0004\b3\u00104R\"\u00105\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00100\u001a\u0004\b6\u0010\u0012\"\u0004\b7\u00104R\"\u00108\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b8\u0010#\u001a\u0004\b9\u0010\b\"\u0004\b:\u0010\u0006R\"\u0010;\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b;\u0010#\u001a\u0004\b<\u0010\b\"\u0004\b=\u0010\u0006R\"\u0010>\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b>\u0010\u000b\"\u0004\b@\u0010\u000fR\"\u0010A\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bA\u00100\u001a\u0004\bB\u0010\u0012\"\u0004\bC\u00104R\"\u0010D\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bD\u00100\u001a\u0004\bE\u0010\u0012\"\u0004\bF\u00104R$\u0010G\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010\u0019\"\u0004\bJ\u0010KR\"\u0010L\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bL\u00100\u001a\u0004\bM\u0010\u0012\"\u0004\bN\u00104R\u001a\u0010O\u001a\u00020\u00108\u0006X\u0086D¢\u0006\f\n\u0004\bO\u00100\u001a\u0004\bP\u0010\u0012R\u001a\u0010Q\u001a\u00020\u00108\u0006X\u0086D¢\u0006\f\n\u0004\bQ\u00100\u001a\u0004\bR\u0010\u0012¨\u0006S"}, d2 = {"Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractCatalogBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "Lnn4;", "", "chapter_id", "<init>", "(Ljava/lang/String;)V", "getChapterId", "()Ljava/lang/String;", "", "isPlaying", "()Z", "value", "", "setPlaying", "(Z)V", "", "getSerialNumber", "()I", "getVideoType", "isLock", "vipFree", "vipSneakPeek", "Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractChapterProgress;", "getIProgress", "()Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractChapterProgress;", "component1", "copy", "(Ljava/lang/String;)Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractCatalogBean;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getChapter_id", "setChapter_id", DynamicRoomEventStore.ID_COLUMN, "get_id", "book_id", "getBook_id", "t_book_id", "getT_book_id", "chapter_name", "getChapter_name", "setChapter_name", "clip_count", "I", "getClip_count", "is_lock", "set_lock", "(I)V", NotificationCompat.CATEGORY_STATUS, "getStatus", "setStatus", "video_id", "getVideo_id", "setVideo_id", "video_pic", "getVideo_pic", "setVideo_pic", "is_Playing", "Z", "set_Playing", "serial_number", "getSerial_number", "setSerial_number", "vip_free", "getVip_free", "setVip_free", "progress", "Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractChapterProgress;", "getProgress", "setProgress", "(Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractChapterProgress;)V", "video_type", "getVideo_type", "setVideo_type", "screen_mode", "getScreen_mode", "like_count", "getLike_count", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InteractCatalogBean extends BaseBean implements nn4 {

    @NotNull
    private final String _id;

    @NotNull
    private final String book_id;

    @NotNull
    private String chapter_id;

    @NotNull
    private String chapter_name;
    private final int clip_count;
    private boolean is_Playing;
    private int is_lock;
    private final int like_count;

    @Nullable
    private InteractChapterProgress progress;
    private final int screen_mode;
    private int serial_number;
    private int status;

    @NotNull
    private final String t_book_id;

    @NotNull
    private String video_id;

    @NotNull
    private String video_pic;
    private int video_type;
    private int vip_free;

    public InteractCatalogBean(@NotNull String str) {
        str.getClass();
        this.chapter_id = str;
        this._id = "";
        this.book_id = "";
        this.t_book_id = "";
        this.chapter_name = "";
        this.status = 1;
        this.video_id = "";
        this.video_pic = "";
        this.serial_number = 1;
        this.video_type = 1;
    }

    public static /* synthetic */ InteractCatalogBean copy$default(InteractCatalogBean interactCatalogBean, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = interactCatalogBean.chapter_id;
        }
        return interactCatalogBean.copy(str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChapter_id() {
        return this.chapter_id;
    }

    @NotNull
    public final InteractCatalogBean copy(@NotNull String chapter_id) {
        chapter_id.getClass();
        return new InteractCatalogBean(chapter_id);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof InteractCatalogBean) && Intrinsics.b(this.chapter_id, ((InteractCatalogBean) other).chapter_id);
    }

    @NotNull
    public final String getBook_id() {
        return this.book_id;
    }

    @Override // defpackage.nn4
    @NotNull
    public String getChapterId() {
        return this.chapter_id;
    }

    @NotNull
    public final String getChapter_id() {
        return this.chapter_id;
    }

    @NotNull
    public final String getChapter_name() {
        return this.chapter_name;
    }

    public final int getClip_count() {
        return this.clip_count;
    }

    @Nullable
    /* JADX INFO: renamed from: getIProgress, reason: from getter */
    public InteractChapterProgress getProgress() {
        return this.progress;
    }

    public final int getLike_count() {
        return this.like_count;
    }

    @Nullable
    public final InteractChapterProgress getProgress() {
        return this.progress;
    }

    public final int getScreen_mode() {
        return this.screen_mode;
    }

    @Override // defpackage.nn4
    /* JADX INFO: renamed from: getSerialNumber, reason: from getter */
    public int getSerial_number() {
        return this.serial_number;
    }

    public final int getSerial_number() {
        return this.serial_number;
    }

    public final int getStatus() {
        return this.status;
    }

    @NotNull
    public final String getT_book_id() {
        return this.t_book_id;
    }

    @Override // defpackage.nn4
    public int getVideoType() {
        int i2 = this.video_type;
        if (i2 < 1) {
            return 1;
        }
        return i2;
    }

    @NotNull
    public final String getVideo_id() {
        return this.video_id;
    }

    @NotNull
    public final String getVideo_pic() {
        return this.video_pic;
    }

    public final int getVideo_type() {
        return this.video_type;
    }

    public final int getVip_free() {
        return this.vip_free;
    }

    @NotNull
    public final String get_id() {
        return this._id;
    }

    public int hashCode() {
        return this.chapter_id.hashCode();
    }

    @Override // defpackage.nn4
    public /* bridge */ boolean isDurationCardFree() {
        return false;
    }

    @Override // defpackage.nn4
    /* JADX INFO: renamed from: isLock, reason: from getter */
    public int getIs_lock() {
        return this.is_lock;
    }

    @Override // defpackage.nn4
    /* JADX INFO: renamed from: isPlaying, reason: from getter */
    public boolean getIs_Playing() {
        return this.is_Playing;
    }

    @Override // defpackage.nn4
    public /* bridge */ boolean isRecentUpdate() {
        return false;
    }

    @Override // defpackage.nn4
    public /* bridge */ boolean isWatched() {
        return false;
    }

    public final boolean is_Playing() {
        return this.is_Playing;
    }

    public final int is_lock() {
        return this.is_lock;
    }

    public final void setChapter_id(@NotNull String str) {
        str.getClass();
        this.chapter_id = str;
    }

    public final void setChapter_name(@NotNull String str) {
        str.getClass();
        this.chapter_name = str;
    }

    @Override // defpackage.nn4
    public void setPlaying(boolean value) {
        this.is_Playing = value;
    }

    public final void setProgress(@Nullable InteractChapterProgress interactChapterProgress) {
        this.progress = interactChapterProgress;
    }

    public final void setSerial_number(int i2) {
        this.serial_number = i2;
    }

    public final void setStatus(int i2) {
        this.status = i2;
    }

    public final void setVideo_id(@NotNull String str) {
        str.getClass();
        this.video_id = str;
    }

    public final void setVideo_pic(@NotNull String str) {
        str.getClass();
        this.video_pic = str;
    }

    public final void setVideo_type(int i2) {
        this.video_type = i2;
    }

    public final void setVip_free(int i2) {
        this.vip_free = i2;
    }

    public final void set_Playing(boolean z) {
        this.is_Playing = z;
    }

    public final void set_lock(int i2) {
        this.is_lock = i2;
    }

    @NotNull
    public String toString() {
        return yz0.h("InteractCatalogBean(chapter_id=", this.chapter_id, ")");
    }

    @Override // defpackage.nn4
    public int vipFree() {
        return this.vip_free;
    }

    @Override // defpackage.nn4
    public int vipSneakPeek() {
        return 0;
    }
}
