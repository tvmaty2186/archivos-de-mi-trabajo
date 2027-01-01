package com.crazymaple.im.event;

import com.crazymaple.im.model.StreamPosition;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\t\u0018\u00002\u00020\u0001BA\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u0006\u0010\r\u001a\u00020\nJ\r\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000fJ\r\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000fJ\r\u0010\u0011\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000fJ\b\u0010\u0012\u001a\u0004\u0018\u00010\bJ\r\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000fR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\fR\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f¨\u0006\u0013"}, d2 = {"Lcom/crazymaple/im/event/SubscribedEvent;", "", "wasRecovering", "", "recovered", "positioned", "recoverable", "streamPosition", "Lcom/crazymaple/im/model/StreamPosition;", "data", "", "(Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lcom/crazymaple/im/model/StreamPosition;[B)V", "Ljava/lang/Boolean;", "getData", "getPositioned", "()Ljava/lang/Boolean;", "getRecoverable", "getRecovered", "getStreamPosition", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SubscribedEvent {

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

    public SubscribedEvent(@Nullable Boolean bool, @Nullable Boolean bool2, @Nullable Boolean bool3, @Nullable Boolean bool4, @Nullable StreamPosition streamPosition, @Nullable byte[] bArr) {
        this.wasRecovering = bool;
        this.recovered = bool2;
        this.positioned = bool3;
        this.recoverable = bool4;
        this.streamPosition = streamPosition;
        this.data = bArr;
    }

    @NotNull
    public final byte[] getData() {
        byte[] bArr = this.data;
        return bArr == null ? new byte[0] : bArr;
    }

    @Nullable
    public final Boolean getPositioned() {
        Boolean bool = this.positioned;
        return bool == null ? Boolean.FALSE : bool;
    }

    @Nullable
    public final Boolean getRecoverable() {
        Boolean bool = this.recoverable;
        return bool == null ? Boolean.FALSE : bool;
    }

    @Nullable
    public final Boolean getRecovered() {
        Boolean bool = this.recovered;
        return bool == null ? Boolean.FALSE : bool;
    }

    @Nullable
    public final StreamPosition getStreamPosition() {
        return this.streamPosition;
    }

    @Nullable
    public final Boolean wasRecovering() {
        Boolean bool = this.wasRecovering;
        return bool == null ? Boolean.FALSE : bool;
    }
}
