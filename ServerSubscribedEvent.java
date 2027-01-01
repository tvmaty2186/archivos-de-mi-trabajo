package com.crazymaple.im.event;

import com.appsflyer.AppsFlyerProperties;
import com.crazymaple.im.model.StreamPosition;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\t\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rJ\u0006\u0010\u000f\u001a\u00020\u0003J\u0006\u0010\u0010\u001a\u00020\fJ\u0006\u0010\u0011\u001a\u00020\u0005J\u0006\u0010\u0012\u001a\u00020\u0005J\u0006\u0010\u0013\u001a\u00020\u0005J\b\u0010\u0014\u001a\u0004\u0018\u00010\nJ\u0006\u0010\u0004\u001a\u00020\u0005R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u0012\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000e¨\u0006\u0015"}, d2 = {"Lcom/crazymaple/im/event/ServerSubscribedEvent;", "", AppsFlyerProperties.CHANNEL, "", "wasRecovering", "", "recovered", "positioned", "recoverable", "streamPosition", "Lcom/crazymaple/im/model/StreamPosition;", "data", "", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/crazymaple/im/model/StreamPosition;[B)V", "Ljava/lang/Boolean;", "getChannel", "getData", "getPositioned", "getRecoverable", "getRecovered", "getStreamPosition", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ServerSubscribedEvent {

    @Nullable
    private final String channel;

    @Nullable
    private final byte[] data;

    @Nullable
    private final Boolean positioned;

    @Nullable
    private final Boolean recoverable;

    @Nullable
    private final Boolean recovered;

    @Nullable
    private final StreamPosition streamPosition;

    @Nullable
    private final Boolean wasRecovering;

    public ServerSubscribedEvent(@Nullable String str, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable StreamPosition streamPosition, @Nullable byte[] bArr) {
        this.channel = str;
        this.wasRecovering = bool;
        this.recovered = bool2;
        this.positioned = bool3;
        this.recoverable = bool4;
        this.streamPosition = streamPosition;
        this.data = bArr;
    }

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

    public final boolean getPositioned() {
        Boolean bool = this.positioned;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean getRecoverable() {
        Boolean bool = this.recoverable;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean getRecovered() {
        Boolean bool = this.recovered;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Nullable
    public final StreamPosition getStreamPosition() {
        return this.streamPosition;
    }

    public final boolean wasRecovering() {
        Boolean bool = this.wasRecovering;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
