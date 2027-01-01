package com.crazymaple.im.subscription;

import androidx.core.app.NotificationCompat;
import com.crazymaple.im.event.JoinEvent;
import com.crazymaple.im.event.LeaveEvent;
import com.crazymaple.im.event.PublicationEvent;
import com.crazymaple.im.event.SubscribedEvent;
import com.crazymaple.im.event.SubscribingEvent;
import com.crazymaple.im.event.UnsubscribedEvent;
import com.facebook.AuthenticationTokenClaims;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u001c\u0010\t\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\nH\u0016J\u001c\u0010\u000b\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\fH\u0016J\u001c\u0010\r\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u000eH\u0016J\u001c\u0010\u000f\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0010H\u0016J\u001c\u0010\u0011\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0012H\u0016J\u001c\u0010\u0013\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0014H\u0016¨\u0006\u0015"}, d2 = {"Lcom/crazymaple/im/subscription/SubscriptionEventListener;", "", "()V", "onError", "", AuthenticationTokenClaims.JSON_KEY_SUB, "Lcom/crazymaple/im/subscription/Subscription;", NotificationCompat.CATEGORY_EVENT, "Lcom/crazymaple/im/subscription/SubscriptionErrorEvent;", "onJoin", "Lcom/crazymaple/im/event/JoinEvent;", "onLeave", "Lcom/crazymaple/im/event/LeaveEvent;", "onPublication", "Lcom/crazymaple/im/event/PublicationEvent;", "onSubscribed", "Lcom/crazymaple/im/event/SubscribedEvent;", "onSubscribing", "Lcom/crazymaple/im/event/SubscribingEvent;", "onUnsubscribed", "Lcom/crazymaple/im/event/UnsubscribedEvent;", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class SubscriptionEventListener {
    public void onError(@Nullable Subscription sub, @Nullable SubscriptionErrorEvent event) {
    }

    public void onJoin(@Nullable Subscription sub, @Nullable JoinEvent event) {
    }

    public void onLeave(@Nullable Subscription sub, @Nullable LeaveEvent event) {
    }

    public void onPublication(@Nullable Subscription sub, @Nullable PublicationEvent event) {
    }

    public void onSubscribed(@Nullable Subscription sub, @Nullable SubscribedEvent event) {
    }

    public void onSubscribing(@Nullable Subscription sub, @Nullable SubscribingEvent event) {
    }

    public void onUnsubscribed(@Nullable Subscription sub, @Nullable UnsubscribedEvent event) {
    }
}
