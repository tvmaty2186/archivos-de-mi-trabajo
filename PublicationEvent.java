package com.crazymaple.im.event;

import com.crazymaple.im.client.ClientInfo;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\f\u001a\u00020\u0004J\b\u0010\r\u001a\u0004\u0018\u00010\u0006J\u0006\u0010\u000e\u001a\u00020\bJ\u0014\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nJ\u0010\u0010\u0010\u001a\u00020\u00112\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0012\u001a\u00020\u00112\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u000e\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\bJ\u001c\u0010\u0014\u001a\u00020\u00112\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/crazymaple/im/event/PublicationEvent;", "", "()V", "data", "", "info", "Lcom/crazymaple/im/client/ClientInfo;", "offset", "", "tags", "", "", "getData", "getInfo", "getOffset", "getTags", "setData", "", "setInfo", "setOffset", "setTags", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PublicationEvent {

    @Nullable
    private byte[] data;

    @Nullable
    private ClientInfo info;
    private long offset;

    @Nullable
    private Map<String, String> tags;

    @NotNull
    public final byte[] getData() {
        byte[] bArr = this.data;
        return bArr == null ? new byte[0] : bArr;
    }

    @Nullable
    public final ClientInfo getInfo() {
        return this.info;
    }

    public final long getOffset() {
        return this.offset;
    }

    @Nullable
    public final Map<String, String> getTags() {
        return this.tags;
    }

    public final void setData(@Nullable byte[] data) {
        this.data = data;
    }

    public final void setInfo(@Nullable ClientInfo info) {
        this.info = info;
    }

    public final void setOffset(long offset) {
        this.offset = offset;
    }

    public final void setTags(@Nullable Map<String, String> tags) {
        this.tags = tags;
    }
}
