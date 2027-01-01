package com.crazymaple.im.exception;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0006\u0010\f\u001a\u00020\u0003J\u0006\u0010\r\u001a\u00020\u0007J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0002\u001a\u00020\u0003J\u0010\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\u000e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/crazymaple/im/exception/ReplyError;", "", "code", "", "message", "", "temporary", "", "(ILjava/lang/String;Z)V", "getMessage", "()Ljava/lang/String;", "replyMessage", "getCode", "isTemporary", "setCode", "", "setMessage", "setTemporary", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ReplyError extends Throwable {
    private int code;

    @Nullable
    private String replyMessage;
    private boolean temporary;

    public ReplyError(int i2, @Nullable String str, boolean z) {
        this.code = i2;
        this.temporary = z;
        this.replyMessage = str;
    }

    public final int getCode() {
        return this.code;
    }

    @Override // java.lang.Throwable
    @Nullable
    public String getMessage() {
        return this.replyMessage;
    }

    /* JADX INFO: renamed from: isTemporary, reason: from getter */
    public final boolean getTemporary() {
        return this.temporary;
    }

    public final void setCode(int code) {
        this.code = code;
    }

    public final void setMessage(@Nullable String message) {
        this.replyMessage = message;
    }

    public final void setTemporary(boolean temporary) {
        this.temporary = temporary;
    }
}
