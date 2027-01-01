package com.crazymaple.eventtracking.apm;

import com.google.protobuf.MessageLiteOrBuilder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public interface StabilityConfigOrBuilder extends MessageLiteOrBuilder {
    boolean getAnrEnabled();

    boolean getCrashEnabled();

    boolean getCrashReportEnabled();

    int getDailyReportLimit();

    int getDupStackLimit24H();

    int getFreezeMs();

    boolean getLagMonitorEnabled();

    int getLagNotifyMs();

    int getLagReportMs();

    int getSampleIntervalMs();

    boolean hasAnrEnabled();

    boolean hasCrashEnabled();

    boolean hasCrashReportEnabled();

    boolean hasDailyReportLimit();

    boolean hasDupStackLimit24H();

    boolean hasFreezeMs();

    boolean hasLagMonitorEnabled();

    boolean hasLagNotifyMs();

    boolean hasLagReportMs();

    boolean hasSampleIntervalMs();
}
