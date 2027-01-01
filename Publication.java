package com.crazymaple.im.model;

import com.crazymaple.im.client.ClientInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\u0004J\b\u0010\n\u001a\u0004\u0018\u00010\u0006J\u0006\u0010\u000b\u001a\u00020\bJ\u0010\u0010\f\u001a\u00020\r2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u000e\u001a\u00020\r2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u000e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\bR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/crazymaple/im/model/Publication;", "", "()V", "data", "", "info", "Lcom/crazymaple/im/client/ClientInfo;", "offset", "", "getData", "getInfo", "getOffset", "setData", "", "setInfo", "setOffset", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Publication {

    @Nullable
    private byte[] data;

    @Nullable
    private ClientInfo info;
    private long offset;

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

    public final void setData(@Nullable byte[] data) {
        this.data = data;
    }

    public final void setInfo(@Nullable ClientInfo info) {
        this.info = info;
    }

    public final void setOffset(long offset) {
        this.offset = offset;
    }
}
