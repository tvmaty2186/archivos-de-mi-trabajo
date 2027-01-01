package com.newleaf.app.android.victor.player.bean;

import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractChapterProgress;
import defpackage.js1;
import defpackage.nn4;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0001\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b<\n\u0002\u0010\t\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u0002B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u000f\u0010\u0018\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0018\u0010\u000fJ\u000f\u0010\u0019\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u0015J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u0015J\u000f\u0010\u001a\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001a\u0010\u000fJ\u000f\u0010\u001b\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001b\u0010\u000fJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u001f\u0010\fJ\u0010\u0010 \u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\"\u0010\u0015J.\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007HÆ\u0001¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b%\u0010\fJ\u0010\u0010&\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b&\u0010\u0015J\u001a\u0010)\u001a\u00020\r2\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010+\u001a\u0004\b,\u0010\f\"\u0004\b-\u0010.R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010/\u001a\u0004\b0\u0010!\"\u0004\b1\u00102R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\b\u00103\u001a\u0004\b4\u0010\u0015\"\u0004\b5\u00106R\"\u00107\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b7\u0010+\u001a\u0004\b8\u0010\f\"\u0004\b9\u0010.R\"\u0010:\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b:\u00103\u001a\u0004\b;\u0010\u0015\"\u0004\b<\u00106R\"\u0010=\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u00103\u001a\u0004\b=\u0010\u0015\"\u0004\b>\u00106R\"\u0010?\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u00103\u001a\u0004\b@\u0010\u0015\"\u0004\bA\u00106R\"\u0010B\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bB\u00103\u001a\u0004\bC\u0010\u0015\"\u0004\bD\u00106R\"\u0010E\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bE\u00103\u001a\u0004\bF\u0010\u0015\"\u0004\bG\u00106R\"\u0010H\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010+\u001a\u0004\bI\u0010\f\"\u0004\bJ\u0010.R\"\u0010K\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bK\u0010+\u001a\u0004\bL\u0010\f\"\u0004\bM\u0010.R\"\u0010N\u001a\u00020\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bN\u0010\u000f\"\u0004\bP\u0010\u0013R\"\u0010Q\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u00103\u001a\u0004\bR\u0010\u0015\"\u0004\bS\u00106R\"\u0010T\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u00103\u001a\u0004\bU\u0010\u0015\"\u0004\bV\u00106R\"\u0010W\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u00103\u001a\u0004\bX\u0010\u0015\"\u0004\bY\u00106R\"\u0010Z\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u00103\u001a\u0004\b[\u0010\u0015\"\u0004\b\\\u00106R\"\u0010]\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u00103\u001a\u0004\b]\u0010\u0015\"\u0004\b^\u00106R\"\u0010_\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u00103\u001a\u0004\b_\u0010\u0015\"\u0004\b`\u00106R\"\u0010a\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\ba\u00103\u001a\u0004\bb\u0010\u0015\"\u0004\bc\u00106R\u001a\u0010e\u001a\u00020d8\u0006X\u0086D¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\bg\u0010hR\u001a\u0010i\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\bi\u00103\u001a\u0004\bj\u0010\u0015R\u001a\u0010k\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\bk\u00103\u001a\u0004\bl\u0010\u0015R\u001a\u0010m\u001a\u00020\u00078\u0006X\u0086D¢\u0006\f\n\u0004\bm\u00103\u001a\u0004\bn\u0010\u0015R\"\u0010o\u001a\u00020\r8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bo\u0010O\u001a\u0004\bp\u0010\u000f\"\u0004\bq\u0010\u0013¨\u0006r"}, d2 = {"Lcom/newleaf/app/android/victor/player/bean/CatalogBean;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "Lnn4;", "", "chapter_id", "", "aspectRatio", "", "vipSneakPeek", "<init>", "(Ljava/lang/String;FI)V", "getChapterId", "()Ljava/lang/String;", "", "isPlaying", "()Z", "value", "", "setPlaying", "(Z)V", "getSerialNumber", "()I", "getVideoType", "isLock", "isDurationCardFree", "vipFree", "isWatched", "isRecentUpdate", "", "getIProgress", "()Ljava/lang/Void;", "component1", "component2", "()F", "component3", "copy", "(Ljava/lang/String;FI)Lcom/newleaf/app/android/victor/player/bean/CatalogBean;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getChapter_id", "setChapter_id", "(Ljava/lang/String;)V", "F", "getAspectRatio", "setAspectRatio", "(F)V", "I", "getVipSneakPeek", "setVipSneakPeek", "(I)V", "chapter_name", "getChapter_name", "setChapter_name", "create_time", "getCreate_time", "setCreate_time", "is_lock", "set_lock", "duration_card_free", "getDuration_card_free", "setDuration_card_free", NotificationCompat.CATEGORY_STATUS, "getStatus", "setStatus", "update_time", "getUpdate_time", "setUpdate_time", "video_id", "getVideo_id", "setVideo_id", "video_pic", "getVideo_pic", "setVideo_pic", "is_Playing", "Z", "set_Playing", "video_type", "getVideo_type", "setVideo_type", "serial_number", "getSerial_number", "setSerial_number", "vip_free", "getVip_free", "setVip_free", "vip_early_access", "getVip_early_access", "setVip_early_access", "is_watched", "set_watched", "is_recent_update", "set_recent_update", "previewTimeSec", "getPreviewTimeSec", "setPreviewTimeSec", "", "duration", "J", "getDuration", "()J", "screen_mode", "getScreen_mode", "like_count", "getLike_count", "ad_vip_locked", "getAd_vip_locked", "needShowInterstitialAd", "getNeedShowInterstitialAd", "setNeedShowInterstitialAd", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class CatalogBean extends BaseBean implements nn4 {
    private final int ad_vip_locked;

    @SerializedName("aspect_ratio")
    private float aspectRatio;

    @NotNull
    private String chapter_id;

    @NotNull
    private String chapter_name;
    private int create_time;
    private final long duration;
    private int duration_card_free;
    private boolean is_Playing;
    private int is_lock;
    private int is_recent_update;
    private int is_watched;
    private final int like_count;

    @Expose(deserialize = false, serialize = false)
    private boolean needShowInterstitialAd;

    @SerializedName("trial_sec")
    private int previewTimeSec;
    private final int screen_mode;
    private int serial_number;
    private int status;
    private int update_time;

    @NotNull
    private String video_id;

    @NotNull
    private String video_pic;
    private int video_type;

    @SerializedName("vip_sneak_peek")
    private int vipSneakPeek;
    private int vip_early_access;
    private int vip_free;

    public CatalogBean(@NotNull String str, float f, int i2) {
        str.getClass();
        this.chapter_id = str;
        this.aspectRatio = f;
        this.vipSneakPeek = i2;
        this.chapter_name = "";
        this.status = 1;
        this.video_id = "";
        this.video_pic = "";
        this.video_type = 1;
        this.serial_number = 1;
    }

    public static /* synthetic */ CatalogBean copy$default(CatalogBean catalogBean, String str, float f, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = catalogBean.chapter_id;
        }
        if ((i3 & 2) != 0) {
            f = catalogBean.aspectRatio;
        }
        if ((i3 & 4) != 0) {
            i2 = catalogBean.vipSneakPeek;
        }
        return catalogBean.copy(str, f, i2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChapter_id() {
        return this.chapter_id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final float getAspectRatio() {
        return this.aspectRatio;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getVipSneakPeek() {
        return this.vipSneakPeek;
    }

    @NotNull
    public final CatalogBean copy(@NotNull String chapter_id, float aspectRatio, int vipSneakPeek) {
        chapter_id.getClass();
        return new CatalogBean(chapter_id, aspectRatio, vipSneakPeek);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CatalogBean)) {
            return false;
        }
        CatalogBean catalogBean = (CatalogBean) other;
        return Intrinsics.b(this.chapter_id, catalogBean.chapter_id) && Float.compare(this.aspectRatio, catalogBean.aspectRatio) == 0 && this.vipSneakPeek == catalogBean.vipSneakPeek;
    }

    public final int getAd_vip_locked() {
        return this.ad_vip_locked;
    }

    public final float getAspectRatio() {
        return this.aspectRatio;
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

    public final int getCreate_time() {
        return this.create_time;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final int getDuration_card_free() {
        return this.duration_card_free;
    }

    public /* bridge */ /* synthetic */ InteractChapterProgress getIProgress() {
        return (InteractChapterProgress) m486getIProgress();
    }

    public final int getLike_count() {
        return this.like_count;
    }

    public final boolean getNeedShowInterstitialAd() {
        return this.needShowInterstitialAd;
    }

    public final int getPreviewTimeSec() {
        return this.previewTimeSec;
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

    public final int getUpdate_time() {
        return this.update_time;
    }

    @Override // defpackage.nn4
    /* JADX INFO: renamed from: getVideoType, reason: from getter */
    public int getVideo_type() {
        return this.video_type;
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

    public final int getVipSneakPeek() {
        return this.vipSneakPeek;
    }

    public final int getVip_early_access() {
        return this.vip_early_access;
    }

    public final int getVip_free() {
        return this.vip_free;
    }

    public int hashCode() {
        return Integer.hashCode(this.vipSneakPeek) + js1.a(this.aspectRatio, this.chapter_id.hashCode() * 31, 31);
    }

    @Override // defpackage.nn4
    public boolean isDurationCardFree() {
        return this.is_lock == 0 && this.duration_card_free == 1;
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
    public boolean isRecentUpdate() {
        return this.is_recent_update == 1;
    }

    @Override // defpackage.nn4
    public boolean isWatched() {
        return this.is_watched == 1;
    }

    public final boolean is_Playing() {
        return this.is_Playing;
    }

    public final int is_lock() {
        return this.is_lock;
    }

    /* JADX INFO: renamed from: is_recent_update, reason: from getter */
    public final int getIs_recent_update() {
        return this.is_recent_update;
    }

    /* JADX INFO: renamed from: is_watched, reason: from getter */
    public final int getIs_watched() {
        return this.is_watched;
    }

    public final void setAspectRatio(float f) {
        this.aspectRatio = f;
    }

    public final void setChapter_id(@NotNull String str) {
        str.getClass();
        this.chapter_id = str;
    }

    public final void setChapter_name(@NotNull String str) {
        str.getClass();
        this.chapter_name = str;
    }

    public final void setCreate_time(int i2) {
        this.create_time = i2;
    }

    public final void setDuration_card_free(int i2) {
        this.duration_card_free = i2;
    }

    public final void setNeedShowInterstitialAd(boolean z) {
        this.needShowInterstitialAd = z;
    }

    @Override // defpackage.nn4
    public void setPlaying(boolean value) {
        this.is_Playing = value;
    }

    public final void setPreviewTimeSec(int i2) {
        this.previewTimeSec = i2;
    }

    public final void setSerial_number(int i2) {
        this.serial_number = i2;
    }

    public final void setStatus(int i2) {
        this.status = i2;
    }

    public final void setUpdate_time(int i2) {
        this.update_time = i2;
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

    public final void setVipSneakPeek(int i2) {
        this.vipSneakPeek = i2;
    }

    public final void setVip_early_access(int i2) {
        this.vip_early_access = i2;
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

    public final void set_recent_update(int i2) {
        this.is_recent_update = i2;
    }

    public final void set_watched(int i2) {
        this.is_watched = i2;
    }

    @NotNull
    public String toString() {
        String str = this.chapter_id;
        float f = this.aspectRatio;
        int i2 = this.vipSneakPeek;
        StringBuilder sb = new StringBuilder("CatalogBean(chapter_id=");
        sb.append(str);
        sb.append(", aspectRatio=");
        sb.append(f);
        sb.append(", vipSneakPeek=");
        return js1.k(sb, ")", i2);
    }

    @Override // defpackage.nn4
    public int vipFree() {
        return this.vip_free;
    }

    @Override // defpackage.nn4
    public int vipSneakPeek() {
        return this.vipSneakPeek;
    }

    @Nullable
    /* JADX INFO: renamed from: getIProgress, reason: collision with other method in class */
    public Void m486getIProgress() {
        return null;
    }

    public /* synthetic */ CatalogBean(String str, float f, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i3 & 2) != 0 ? 1.78f : f, (i3 & 4) != 0 ? 1 : i2);
    }
}
