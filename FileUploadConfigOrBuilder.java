package com.crazymaple.eventtracking.apm;

import com.google.protobuf.ByteString;
import com.google.protobuf.MessageLiteOrBuilder;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public interface FileUploadConfigOrBuilder extends MessageLiteOrBuilder {
    String getCompressionTypes(int i2);

    ByteString getCompressionTypesBytes(int i2);

    int getCompressionTypesCount();

    List<String> getCompressionTypesList();

    boolean getEnabled();

    long getMaxFileBytes();

    String getUploadPath();

    ByteString getUploadPathBytes();
}
