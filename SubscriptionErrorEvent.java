package com.crazymaple.im.subscription;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0001R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/crazymaple/im/subscription/SubscriptionErrorEvent;", "", "error", "(Ljava/lang/Throwable;)V", "getError", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SubscriptionErrorEvent extends Throwable {

    @Nullable
    private final Throwable error;

    public SubscriptionErrorEvent(@Nullable Throwable th) {
        super(th);
        this.error = th;
    }

    @NotNull
    public final Throwable getError() {
        Throwable th = this.error;
        return th == null ? new Throwable("") : th;
    }
}
