package com.crazymaple.im.event;

import com.appsflyer.AppsFlyerProperties;
import com.crazymaple.im.client.ClientInfo;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\r\u001a\u00020\u0004J\u0006\u0010\u000e\u001a\u00020\u0006J\b\u0010\u000f\u001a\u0004\u0018\u00010\bJ\u0006\u0010\u0010\u001a\u00020\nJ\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\fJ\u0010\u0010\u0012\u001a\u00020\u00132\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u0014\u001a\u00020\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0015\u001a\u00020\u00132\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\u000e\u0010\u0016\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\nJ\u001c\u0010\u0017\u001a\u00020\u00132\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\fR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/crazymaple/im/event/ServerPublicationEvent;", "", "()V", AppsFlyerProperties.CHANNEL, "", "data", "", "info", "Lcom/crazymaple/im/client/ClientInfo;", "offset", "", "tags", "", "getChannel", "getData", "getInfo", "getOffset", "getTags", "setChannel", "", "setData", "setInfo", "setOffset", "setTags", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ServerPublicationEvent {

    @Nullable
    private String channel;

    @Nullable
    private byte[] data;

    @Nullable
    private ClientInfo info;
    private long offset;

    @Nullable
    private Map<String, String> tags;

    @NotNull
    public final String getChannel() {
        String str = this.channel;
        return str == null ? "" : str;
    }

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

    public final void setChannel(@Nullable String channel) {
        this.channel = channel;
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
