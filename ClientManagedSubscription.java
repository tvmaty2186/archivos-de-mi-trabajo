package com.crazymaple.im.service;

import com.appsflyer.AppsFlyerProperties;
import com.crazymaple.im.callback.ResultCallback;
import com.crazymaple.im.model.HistoryOptions;
import com.crazymaple.im.model.HistoryResult;
import com.crazymaple.im.model.PresenceStatsResult;
import com.crazymaple.im.model.PublishResult;
import com.crazymaple.im.subscription.Subscription;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\bJ%\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00110\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00160\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u001d8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/crazymaple/im/service/ClientManagedSubscription;", "Lcom/crazymaple/im/service/ManagedSubscription;", "Lcom/crazymaple/im/subscription/Subscription;", "subscription", "<init>", "(Lcom/crazymaple/im/subscription/Subscription;)V", "", "subscribe", "()V", "unsubscribe", "", "data", "Lcom/crazymaple/im/callback/ResultCallback;", "Lcom/crazymaple/im/model/PublishResult;", "cb", "publish", "([BLcom/crazymaple/im/callback/ResultCallback;)V", "Lcom/crazymaple/im/model/PresenceStatsResult;", "presenceStats", "(Lcom/crazymaple/im/callback/ResultCallback;)V", "Lcom/crazymaple/im/model/HistoryOptions;", "options", "Lcom/crazymaple/im/model/HistoryResult;", "history", "(Lcom/crazymaple/im/model/HistoryOptions;Lcom/crazymaple/im/callback/ResultCallback;)V", "a", "Lcom/crazymaple/im/subscription/Subscription;", "getSubscription", "()Lcom/crazymaple/im/subscription/Subscription;", "", "getChannel", "()Ljava/lang/String;", AppsFlyerProperties.CHANNEL, "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
final class ClientManagedSubscription implements ManagedSubscription {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Subscription subscription;

    public ClientManagedSubscription(@NotNull Subscription subscription) {
        subscription.getClass();
        this.subscription = subscription;
    }

    @Override // com.crazymaple.im.service.ManagedSubscription
    @NotNull
    public String getChannel() {
        return this.subscription.getB();
    }

    @NotNull
    public final Subscription getSubscription() {
        return this.subscription;
    }

    @Override // com.crazymaple.im.service.ManagedSubscription
    public void history(@NotNull HistoryOptions options, @NotNull ResultCallback<HistoryResult> cb) {
        options.getClass();
        cb.getClass();
        this.subscription.history(options, cb);
    }

    @Override // com.crazymaple.im.service.ManagedSubscription
    public void presenceStats(@NotNull ResultCallback<PresenceStatsResult> cb) {
        cb.getClass();
        this.subscription.presenceStats(cb);
    }

    @Override // com.crazymaple.im.service.ManagedSubscription
    public void publish(@NotNull byte[] data, @NotNull ResultCallback<PublishResult> cb) {
        data.getClass();
        cb.getClass();
        this.subscription.publish(data, cb);
    }

    @Override // com.crazymaple.im.service.ManagedSubscription
    public void subscribe() {
        this.subscription.subscribe();
    }

    @Override // com.crazymaple.im.service.ManagedSubscription
    public void unsubscribe() {
        this.subscription.unsubscribe();
    }
}
