package com.crazymaple.im.event;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\b\u001a\u00020\u0003J\r\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\nR\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/crazymaple/im/event/ErrorEvent;", "", "error", "", "httpResponseCode", "", "(Ljava/lang/Throwable;Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getError", "getHttpResponseCode", "()Ljava/lang/Integer;", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ErrorEvent {

    @Nullable
    private final Throwable error;

    @Nullable
    private final Integer httpResponseCode;

    public /* synthetic */ ErrorEvent(Throwable th, Integer num, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(th, (i2 & 2) != 0 ? null : num);
    }

    @NotNull
    public final Throwable getError() {
        Throwable th = this.error;
        return th == null ? new Throwable("") : th;
    }

    @Nullable
    public final Integer getHttpResponseCode() {
        return this.httpResponseCode;
    }

    public ErrorEvent(@Nullable Throwable th, @Nullable Integer num) {
        this.error = th;
        this.httpResponseCode = num;
    }
}
