package com.newleaf.app.android.victor.database;

import defpackage.do3;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.qub;
import defpackage.y02;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0080\b\u0018\u00002\u00020\u0001BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006$"}, d2 = {"Lcom/newleaf/app/android/victor/database/SlowRoomQueryReport;", "", "tableName", "", "methodName", "daoMethod", "durationMs", "", "threadName", "result", "exceptionType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getTableName", "()Ljava/lang/String;", "getMethodName", "getDaoMethod", "getDurationMs", "()J", "getThreadName", "getResult", "getExceptionType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class SlowRoomQueryReport {

    @NotNull
    private final String daoMethod;
    private final long durationMs;

    @Nullable
    private final String exceptionType;

    @NotNull
    private final String methodName;

    @NotNull
    private final String result;

    @NotNull
    private final String tableName;

    @NotNull
    private final String threadName;

    public SlowRoomQueryReport(@NotNull String str, @NotNull String str2, @NotNull String str3, long j, @NotNull String str4, @NotNull String str5, @Nullable String str6) {
        do3.r(str, str2, str3, str4, str5);
        this.tableName = str;
        this.methodName = str2;
        this.daoMethod = str3;
        this.durationMs = j;
        this.threadName = str4;
        this.result = str5;
        this.exceptionType = str6;
    }

    public static /* synthetic */ SlowRoomQueryReport copy$default(SlowRoomQueryReport slowRoomQueryReport, String str, String str2, String str3, long j, String str4, String str5, String str6, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = slowRoomQueryReport.tableName;
        }
        if ((i2 & 2) != 0) {
            str2 = slowRoomQueryReport.methodName;
        }
        if ((i2 & 4) != 0) {
            str3 = slowRoomQueryReport.daoMethod;
        }
        if ((i2 & 8) != 0) {
            j = slowRoomQueryReport.durationMs;
        }
        if ((i2 & 16) != 0) {
            str4 = slowRoomQueryReport.threadName;
        }
        if ((i2 & 32) != 0) {
            str5 = slowRoomQueryReport.result;
        }
        if ((i2 & 64) != 0) {
            str6 = slowRoomQueryReport.exceptionType;
        }
        String str7 = str6;
        String str8 = str4;
        long j2 = j;
        String str9 = str3;
        return slowRoomQueryReport.copy(str, str2, str9, j2, str8, str5, str7);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getTableName() {
        return this.tableName;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMethodName() {
        return this.methodName;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDaoMethod() {
        return this.daoMethod;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getDurationMs() {
        return this.durationMs;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getThreadName() {
        return this.threadName;
    }

    @NotNull
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getResult() {
        return this.result;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getExceptionType() {
        return this.exceptionType;
    }

    @NotNull
    public final SlowRoomQueryReport copy(@NotNull String tableName, @NotNull String methodName, @NotNull String daoMethod, long durationMs, @NotNull String threadName, @NotNull String result, @Nullable String exceptionType) {
        tableName.getClass();
        methodName.getClass();
        daoMethod.getClass();
        threadName.getClass();
        result.getClass();
        return new SlowRoomQueryReport(tableName, methodName, daoMethod, durationMs, threadName, result, exceptionType);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SlowRoomQueryReport)) {
            return false;
        }
        SlowRoomQueryReport slowRoomQueryReport = (SlowRoomQueryReport) other;
        return Intrinsics.b(this.tableName, slowRoomQueryReport.tableName) && Intrinsics.b(this.methodName, slowRoomQueryReport.methodName) && Intrinsics.b(this.daoMethod, slowRoomQueryReport.daoMethod) && this.durationMs == slowRoomQueryReport.durationMs && Intrinsics.b(this.threadName, slowRoomQueryReport.threadName) && Intrinsics.b(this.result, slowRoomQueryReport.result) && Intrinsics.b(this.exceptionType, slowRoomQueryReport.exceptionType);
    }

    @NotNull
    public final String getDaoMethod() {
        return this.daoMethod;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    @Nullable
    public final String getExceptionType() {
        return this.exceptionType;
    }

    @NotNull
    public final String getMethodName() {
        return this.methodName;
    }

    @NotNull
    public final String getResult() {
        return this.result;
    }

    @NotNull
    public final String getTableName() {
        return this.tableName;
    }

    @NotNull
    public final String getThreadName() {
        return this.threadName;
    }

    public int hashCode() {
        int iD = y02.d(y02.d(y02.c(y02.d(y02.d(this.tableName.hashCode() * 31, 31, this.methodName), 31, this.daoMethod), 31, this.durationMs), 31, this.threadName), 31, this.result);
        String str = this.exceptionType;
        return iD + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        String str = this.tableName;
        String str2 = this.methodName;
        String str3 = this.daoMethod;
        long j = this.durationMs;
        String str4 = this.threadName;
        String str5 = this.result;
        String str6 = this.exceptionType;
        StringBuilder sbO = dv9.o("SlowRoomQueryReport(tableName=", str, ", methodName=", str2, ", daoMethod=");
        qub.y(sbO, str3, ", durationMs=", j);
        dv9.x(sbO, ", threadName=", str4, ", result=", str5);
        return ij6.q(sbO, ", exceptionType=", str6, ")");
    }
}
