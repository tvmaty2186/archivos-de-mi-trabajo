package com.crazymaple.im.model;

import com.crazymaple.im.internal.protocol.Protocol;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006B\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\t\u001a\u00020\u0003J\u0010\u0010\n\u001a\u00020\u000b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u0003J\u0006\u0010\r\u001a\u00020\u000eR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/crazymaple/im/model/StreamPosition;", "", "offset", "", "epoch", "", "(JLjava/lang/String;)V", "()V", "getEpoch", "getOffset", "setEpoch", "", "setOffset", "toProto", "Lcom/crazymaple/im/internal/protocol/Protocol$StreamPosition;", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class StreamPosition {

    @Nullable
    private String epoch;
    private long offset;

    public StreamPosition(long j, @Nullable String str) {
        this();
        this.offset = j;
        this.epoch = str;
    }

    @Nullable
    public final String getEpoch() {
        return this.epoch;
    }

    public final long getOffset() {
        return this.offset;
    }

    public final void setEpoch(@Nullable String epoch) {
        this.epoch = epoch;
    }

    public final void setOffset(long offset) {
        this.offset = offset;
    }

    @NotNull
    public final Protocol.StreamPosition toProto() {
        Protocol.StreamPosition.Builder builderNewBuilder = Protocol.StreamPosition.newBuilder();
        String str = this.epoch;
        if (str == null) {
            str = "";
        }
        Protocol.StreamPosition streamPositionBuild = builderNewBuilder.setEpoch(str).setOffset(this.offset).build();
        streamPositionBuild.getClass();
        return streamPositionBuild;
    }

    public StreamPosition() {
    }
}
