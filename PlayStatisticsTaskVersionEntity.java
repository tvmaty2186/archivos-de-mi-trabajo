package com.newleaf.app.android.victor.database;

import defpackage.k5c;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/newleaf/app/android/victor/database/PlayStatisticsTaskVersionEntity;", "", "taskId", "", "taskIndex", "", "<init>", "(Ljava/lang/String;I)V", "getTaskId", "()Ljava/lang/String;", "getTaskIndex", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlayStatisticsTaskVersionEntity {

    @NotNull
    private final String taskId;
    private final int taskIndex;

    public PlayStatisticsTaskVersionEntity(@NotNull String str, int i2) {
        str.getClass();
        this.taskId = str;
        this.taskIndex = i2;
    }

    public static /* synthetic */ PlayStatisticsTaskVersionEntity copy$default(PlayStatisticsTaskVersionEntity playStatisticsTaskVersionEntity, String str, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = playStatisticsTaskVersionEntity.taskId;
        }
        if ((i3 & 2) != 0) {
            i2 = playStatisticsTaskVersionEntity.taskIndex;
        }
        return playStatisticsTaskVersionEntity.copy(str, i2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTaskIndex() {
        return this.taskIndex;
    }

    @NotNull
    public final PlayStatisticsTaskVersionEntity copy(@NotNull String taskId, int taskIndex) {
        taskId.getClass();
        return new PlayStatisticsTaskVersionEntity(taskId, taskIndex);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayStatisticsTaskVersionEntity)) {
            return false;
        }
        PlayStatisticsTaskVersionEntity playStatisticsTaskVersionEntity = (PlayStatisticsTaskVersionEntity) other;
        return Intrinsics.b(this.taskId, playStatisticsTaskVersionEntity.taskId) && this.taskIndex == playStatisticsTaskVersionEntity.taskIndex;
    }

    @NotNull
    public final String getTaskId() {
        return this.taskId;
    }

    public final int getTaskIndex() {
        return this.taskIndex;
    }

    public int hashCode() {
        return Integer.hashCode(this.taskIndex) + (this.taskId.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return k5c.h(this.taskIndex, "PlayStatisticsTaskVersionEntity(taskId=", this.taskId, ", taskIndex=", ")");
    }
}
