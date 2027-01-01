package com.newleaf.app.android.victor.interackPlayer.bean;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.ij6;
import defpackage.js1;
import defpackage.v10;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0083\u0004J\n\u0010\u001a\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u001b\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u000e\"\u0004\b\u0011\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/newleaf/app/android/victor/interackPlayer/bean/InteractChapterProgress;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "clip_id", "", "second_progress", "", "is_finish", "<init>", "(Ljava/lang/String;II)V", "getClip_id", "()Ljava/lang/String;", "setClip_id", "(Ljava/lang/String;)V", "getSecond_progress", "()I", "setSecond_progress", "(I)V", "set_finish", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class InteractChapterProgress extends BaseBean {

    @NotNull
    private String clip_id;
    private int is_finish;
    private int second_progress;

    public InteractChapterProgress(@NotNull String str, int i2, int i3) {
        str.getClass();
        this.clip_id = str;
        this.second_progress = i2;
        this.is_finish = i3;
    }

    public static /* synthetic */ InteractChapterProgress copy$default(InteractChapterProgress interactChapterProgress, String str, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            str = interactChapterProgress.clip_id;
        }
        if ((i4 & 2) != 0) {
            i2 = interactChapterProgress.second_progress;
        }
        if ((i4 & 4) != 0) {
            i3 = interactChapterProgress.is_finish;
        }
        return interactChapterProgress.copy(str, i2, i3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getClip_id() {
        return this.clip_id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSecond_progress() {
        return this.second_progress;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getIs_finish() {
        return this.is_finish;
    }

    @NotNull
    public final InteractChapterProgress copy(@NotNull String clip_id, int second_progress, int is_finish) {
        clip_id.getClass();
        return new InteractChapterProgress(clip_id, second_progress, is_finish);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InteractChapterProgress)) {
            return false;
        }
        InteractChapterProgress interactChapterProgress = (InteractChapterProgress) other;
        return Intrinsics.b(this.clip_id, interactChapterProgress.clip_id) && this.second_progress == interactChapterProgress.second_progress && this.is_finish == interactChapterProgress.is_finish;
    }

    @NotNull
    public final String getClip_id() {
        return this.clip_id;
    }

    public final int getSecond_progress() {
        return this.second_progress;
    }

    public int hashCode() {
        return Integer.hashCode(this.is_finish) + ij6.d(this.second_progress, this.clip_id.hashCode() * 31, 31);
    }

    public final int is_finish() {
        return this.is_finish;
    }

    public final void setClip_id(@NotNull String str) {
        str.getClass();
        this.clip_id = str;
    }

    public final void setSecond_progress(int i2) {
        this.second_progress = i2;
    }

    public final void set_finish(int i2) {
        this.is_finish = i2;
    }

    @NotNull
    public String toString() {
        String str = this.clip_id;
        int i2 = this.second_progress;
        return js1.k(v10.l(i2, "InteractChapterProgress(clip_id=", str, ", second_progress=", ", is_finish="), ")", this.is_finish);
    }
}
