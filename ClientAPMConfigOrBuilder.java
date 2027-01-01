package com.crazymaple.eventtracking.apm;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public interface ClientAPMConfigOrBuilder extends MessageLiteOrBuilder {
    String getConfigVersion();

    ByteString getConfigVersionBytes();

    boolean getEnabled();

    FileUploadConfig getFileUpload();

    long getMaxBatchBytes();

    int getMaxBatchEvents();

    int getRefreshIntervalSeconds();

    int getReportIntervalSeconds();

    SamplingRule getSamplingRules(int i2);

    int getSamplingRulesCount();

    List<SamplingRule> getSamplingRulesList();

    String getSamplingSalt();

    ByteString getSamplingSaltBytes();

    StabilityConfig getStabilityConfig();

    boolean hasFileUpload();

    boolean hasStabilityConfig();
}
