package com.newleaf.app.android.victor.database;

import defpackage.do3;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.y02;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003JO\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0003HÖ\u0081\u0004R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/newleaf/app/android/victor/database/PlayStatisticsWatchRecordEntity;", "", "id", "", "userId", "taskId", "taskIndex", "", "bookId", "chapterId", "validWatchTime", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;J)V", "getId", "()Ljava/lang/String;", "getUserId", "getTaskId", "getTaskIndex", "()I", "getBookId", "getChapterId", "getValidWatchTime", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class PlayStatisticsWatchRecordEntity {

    @NotNull
    private final String bookId;

    @NotNull
    private final String chapterId;

    @NotNull
    private final String id;

    @NotNull
    private final String taskId;
    private final int taskIndex;

    @NotNull
    private final String userId;
    private final long validWatchTime;

    public PlayStatisticsWatchRecordEntity(@NotNull String str, @NotNull String str2, @NotNull String str3, int i2, @NotNull String str4, @NotNull String str5, long j) {
        do3.r(str, str2, str3, str4, str5);
        this.id = str;
        this.userId = str2;
        this.taskId = str3;
        this.taskIndex = i2;
        this.bookId = str4;
        this.chapterId = str5;
        this.validWatchTime = j;
    }

    public static /* synthetic */ PlayStatisticsWatchRecordEntity copy$default(PlayStatisticsWatchRecordEntity playStatisticsWatchRecordEntity, String str, String str2, String str3, int i2, String str4, String str5, long j, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = playStatisticsWatchRecordEntity.id;
        }
        if ((i3 & 2) != 0) {
            str2 = playStatisticsWatchRecordEntity.userId;
        }
        if ((i3 & 4) != 0) {
            str3 = playStatisticsWatchRecordEntity.taskId;
        }
        if ((i3 & 8) != 0) {
            i2 = playStatisticsWatchRecordEntity.taskIndex;
        }
        if ((i3 & 16) != 0) {
            str4 = playStatisticsWatchRecordEntity.bookId;
        }
        if ((i3 & 32) != 0) {
            str5 = playStatisticsWatchRecordEntity.chapterId;
        }
        if ((i3 & 64) != 0) {
            j = playStatisticsWatchRecordEntity.validWatchTime;
        }
        long j2 = j;
        String str6 = str4;
        String str7 = str5;
        return playStatisticsWatchRecordEntity.copy(str, str2, str3, i2, str6, str7, j2);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getUserId() {
        return this.userId;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTaskId() {
        return this.taskId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getTaskIndex() {
        return this.taskIndex;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getBookId() {
        return this.bookId;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getChapterId() {
        return this.chapterId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final long getValidWatchTime() {
        return this.validWatchTime;
    }

    @NotNull
    public final PlayStatisticsWatchRecordEntity copy(@NotNull String id, @NotNull String userId, @NotNull String taskId, int taskIndex, @NotNull String bookId, @NotNull String chapterId, long validWatchTime) {
        id.getClass();
        userId.getClass();
        taskId.getClass();
        bookId.getClass();
        chapterId.getClass();
        return new PlayStatisticsWatchRecordEntity(id, userId, taskId, taskIndex, bookId, chapterId, validWatchTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayStatisticsWatchRecordEntity)) {
            return false;
        }
        PlayStatisticsWatchRecordEntity playStatisticsWatchRecordEntity = (PlayStatisticsWatchRecordEntity) other;
        return Intrinsics.b(this.id, playStatisticsWatchRecordEntity.id) && Intrinsics.b(this.userId, playStatisticsWatchRecordEntity.userId) && Intrinsics.b(this.taskId, playStatisticsWatchRecordEntity.taskId) && this.taskIndex == playStatisticsWatchRecordEntity.taskIndex && Intrinsics.b(this.bookId, playStatisticsWatchRecordEntity.bookId) && Intrinsics.b(this.chapterId, playStatisticsWatchRecordEntity.chapterId) && this.validWatchTime == playStatisticsWatchRecordEntity.validWatchTime;
    }

    @NotNull
    public final String getBookId() {
        return this.bookId;
    }

    @NotNull
    public final String getChapterId() {
        return this.chapterId;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getTaskId() {
        return this.taskId;
    }

    public final int getTaskIndex() {
        return this.taskIndex;
    }

    @NotNull
    public final String getUserId() {
        return this.userId;
    }

    public final long getValidWatchTime() {
        return this.validWatchTime;
    }

    public int hashCode() {
        return Long.hashCode(this.validWatchTime) + y02.d(y02.d(ij6.d(this.taskIndex, y02.d(y02.d(this.id.hashCode() * 31, 31, this.userId), 31, this.taskId), 31), 31, this.bookId), 31, this.chapterId);
    }

    @NotNull
    public String toString() {
        String str = this.id;
        String str2 = this.userId;
        String str3 = this.taskId;
        int i2 = this.taskIndex;
        String str4 = this.bookId;
        String str5 = this.chapterId;
        long j = this.validWatchTime;
        StringBuilder sbO = dv9.o("PlayStatisticsWatchRecordEntity(id=", str, ", userId=", str2, ", taskId=");
        yz0.l(i2, str3, ", taskIndex=", ", bookId=", sbO);
        dv9.x(sbO, str4, ", chapterId=", str5, ", validWatchTime=");
        return jl5.g(j, ")", sbO);
    }
}
