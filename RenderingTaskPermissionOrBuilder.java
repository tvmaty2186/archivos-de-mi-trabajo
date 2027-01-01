package io.bidmachine.protobuf.rendering;

import com.explorestack.protobuf.MessageLite;
import com.explorestack.protobuf.MessageOrBuilder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public interface RenderingTaskPermissionOrBuilder extends MessageOrBuilder {
    @Override // com.explorestack.protobuf.MessageOrBuilder
    /* JADX INFO: renamed from: getDefaultInstanceForType */
    /* synthetic */ MessageLite mo387getDefaultInstanceForType();

    RenderingTaskPermission.PayloadOneofCase getPayloadOneofCase();

    RenderingTaskPermission.Request getRequest();

    RenderingTaskPermission.RequestOrBuilder getRequestOrBuilder();

    RenderingTaskPermission.Response getResponse();

    RenderingTaskPermission.ResponseOrBuilder getResponseOrBuilder();

    boolean hasRequest();

    boolean hasResponse();

    @Override // com.explorestack.protobuf.MessageOrBuilder
    /* synthetic */ boolean isInitialized();
}
