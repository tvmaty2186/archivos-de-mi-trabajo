package com.newleaf.app.android.victor.bean;

import com.google.gson.reflect.TypeToken;
import com.newleaf.app.android.victor.base.BaseBean;
import com.newleaf.app.android.victor.util.SBUtil;
import defpackage.dv9;
import defpackage.qc4;
import defpackage.xz8;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0010\u001a\u00020\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J)\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0083\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/newleaf/app/android/victor/bean/Preload;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "chapter_id", "", "play_info", "video_pic", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getChapter_id", "()Ljava/lang/String;", "setChapter_id", "(Ljava/lang/String;)V", "getPlay_info", "setPlay_info", "getVideo_pic", "setVideo_pic", "getPreloadUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class Preload extends BaseBean {

    @NotNull
    private String chapter_id;

    @Nullable
    private String play_info;

    @NotNull
    private String video_pic;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001¨\u0006\u0004"}, d2 = {"com/newleaf/app/android/victor/bean/Preload$a", "Lcom/google/gson/reflect/TypeToken;", "", "Lcom/newleaf/app/android/victor/bean/PlayInfo;", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
    public static final class a extends TypeToken<List<? extends PlayInfo>> {
    }

    public Preload(@NotNull String str, @Nullable String str2, @NotNull String str3) {
        str.getClass();
        str3.getClass();
        this.chapter_id = str;
        this.play_info = str2;
        this.video_pic = str3;
    }

    public static /* synthetic */ Preload copy$default(Preload preload, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = preload.chapter_id;
        }
        if ((i2 & 2) != 0) {
            str2 = preload.play_info;
        }
        if ((i2 & 4) != 0) {
            str3 = preload.video_pic;
        }
        return preload.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChapter_id() {
        return this.chapter_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPlay_info() {
        return this.play_info;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVideo_pic() {
        return this.video_pic;
    }

    @NotNull
    public final Preload copy(@NotNull String chapter_id, @Nullable String play_info, @NotNull String video_pic) {
        chapter_id.getClass();
        video_pic.getClass();
        return new Preload(chapter_id, play_info, video_pic);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Preload)) {
            return false;
        }
        Preload preload = (Preload) other;
        return Intrinsics.b(this.chapter_id, preload.chapter_id) && Intrinsics.b(this.play_info, preload.play_info) && Intrinsics.b(this.video_pic, preload.video_pic);
    }

    @NotNull
    public final String getChapter_id() {
        return this.chapter_id;
    }

    @Nullable
    public final String getPlay_info() {
        return this.play_info;
    }

    @NotNull
    public final String getPreloadUrl() {
        try {
            String playURL = ((PlayInfo) ((List) qc4.a.fromJson(xz8.z(SBUtil.PRIVATE_KEY_VERSION, this.play_info), new a().getType())).get(0)).getPlayURL();
            return playURL == null ? "" : playURL;
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    @NotNull
    public final String getVideo_pic() {
        return this.video_pic;
    }

    public int hashCode() {
        int iHashCode = this.chapter_id.hashCode() * 31;
        String str = this.play_info;
        return this.video_pic.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final void setChapter_id(@NotNull String str) {
        str.getClass();
        this.chapter_id = str;
    }

    public final void setPlay_info(@Nullable String str) {
        this.play_info = str;
    }

    public final void setVideo_pic(@NotNull String str) {
        str.getClass();
        this.video_pic = str;
    }

    @NotNull
    public String toString() {
        String str = this.chapter_id;
        String str2 = this.play_info;
        return dv9.l(dv9.o("Preload(chapter_id=", str, ", play_info=", str2, ", video_pic="), this.video_pic, ")");
    }
}
