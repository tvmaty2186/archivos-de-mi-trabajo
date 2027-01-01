package com.crazymaple.im.model;

import com.crazymaple.im.internal.protocol.Protocol;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0005\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/crazymaple/im/model/FilterNode;", "", "node", "Lcom/crazymaple/im/internal/protocol/Protocol$FilterNode;", "(Lcom/crazymaple/im/internal/protocol/Protocol$FilterNode;)V", "getProtoNode", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class FilterNode {

    @NotNull
    private final Protocol.FilterNode node;

    public FilterNode(@NotNull Protocol.FilterNode filterNode) {
        filterNode.getClass();
        this.node = filterNode;
    }

    @NotNull
    /* JADX INFO: renamed from: getProtoNode, reason: from getter */
    public final Protocol.FilterNode getNode() {
        return this.node;
    }
}
