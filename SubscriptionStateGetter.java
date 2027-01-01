package com.crazymaple.im.subscription;

import androidx.core.app.NotificationCompat;
import com.crazymaple.im.callback.StateCallback;
import com.crazymaple.im.model.StreamPosition;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"Lcom/crazymaple/im/subscription/SubscriptionStateGetter;", "", "()V", "getSubscriptionState", "", NotificationCompat.CATEGORY_EVENT, "Lcom/crazymaple/im/subscription/SubscriptionGetStateEvent;", "cb", "Lcom/crazymaple/im/callback/StateCallback;", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class SubscriptionStateGetter {
    public void getSubscriptionState(@Nullable SubscriptionGetStateEvent event, @NotNull StateCallback cb) {
        cb.getClass();
        cb.onSuccess(new StreamPosition(0L, ""));
    }
}
