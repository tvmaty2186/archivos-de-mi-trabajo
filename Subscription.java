package com.crazymaple.im.subscription;

import androidx.core.app.NotificationCompat;
import com.appsflyer.AppsFlyerProperties;
import com.crazymaple.im.callback.ResultCallback;
import com.crazymaple.im.callback.StateCallback;
import com.crazymaple.im.callback.TokenCallback;
import com.crazymaple.im.client.Client;
import com.crazymaple.im.client.ClientInfo;
import com.crazymaple.im.event.PublicationEvent;
import com.crazymaple.im.event.SubscribedEvent;
import com.crazymaple.im.event.SubscribingEvent;
import com.crazymaple.im.event.UnsubscribedEvent;
import com.crazymaple.im.exception.ReplyError;
import com.crazymaple.im.exception.SubscriptionStateError;
import com.crazymaple.im.exception.SubscriptionSubscribeError;
import com.crazymaple.im.internal.protocol.Protocol;
import com.crazymaple.im.model.FilterNode;
import com.crazymaple.im.model.Fossil;
import com.crazymaple.im.model.HistoryOptions;
import com.crazymaple.im.model.HistoryResult;
import com.crazymaple.im.model.PresenceResult;
import com.crazymaple.im.model.PresenceStatsResult;
import com.crazymaple.im.model.PublishResult;
import com.crazymaple.im.model.StreamPosition;
import com.crazymaple.im.token.SubscriptionTokenEvent;
import com.crazymaple.im.token.SubscriptionTokenGetter;
import com.crazymaple.im.tracking.f;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.protobuf.ByteString;
import com.unity3d.services.core.di.ServiceProvider;
import defpackage.b1a;
import defpackage.d1a;
import defpackage.h8;
import defpackage.wb0;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u001a\u0010\u0014J\r\u0010\u001b\u001a\u00020\u000e¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u001cJ\u001f\u0010!\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b!\u0010\"J'\u0010%\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b%\u0010&J\u0015\u0010)\u001a\u00020\u000e2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0015\u0010-\u001a\u00020\u000e2\u0006\u0010,\u001a\u00020+¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\u00020\u000e2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u0017\u00105\u001a\u00020\u000e2\b\u00104\u001a\u0004\u0018\u000103¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u00020\u000e¢\u0006\u0004\b7\u0010\u001cJ\r\u00109\u001a\u000208¢\u0006\u0004\b9\u0010:J\r\u0010;\u001a\u00020\u000e¢\u0006\u0004\b;\u0010\u001cJ\r\u0010<\u001a\u00020\u000e¢\u0006\u0004\b<\u0010\u001cJ\r\u0010=\u001a\u00020\u000e¢\u0006\u0004\b=\u0010\u001cJ\r\u0010>\u001a\u00020#¢\u0006\u0004\b>\u0010?J#\u0010E\u001a\u00020\u000e2\u0006\u0010A\u001a\u00020@2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020C0B¢\u0006\u0004\bE\u0010FJ#\u0010I\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020G2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020H0B¢\u0006\u0004\bI\u0010JJ\u001b\u0010L\u001a\u00020\u000e2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020K0B¢\u0006\u0004\bL\u0010MJ\u001b\u0010O\u001a\u00020\u000e2\f\u0010D\u001a\b\u0012\u0004\u0012\u00020N0B¢\u0006\u0004\bO\u0010MJ\r\u0010P\u001a\u00020\u000e¢\u0006\u0004\bP\u0010\u001c¨\u0006Q"}, d2 = {"Lcom/crazymaple/im/subscription/Subscription;", "", "Lcom/crazymaple/im/client/Client;", "client", "", AppsFlyerProperties.CHANNEL, "Lcom/crazymaple/im/subscription/SubscriptionEventListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/crazymaple/im/subscription/SubscriptionOptions;", "opts", "<init>", "(Lcom/crazymaple/im/client/Client;Ljava/lang/String;Lcom/crazymaple/im/subscription/SubscriptionEventListener;Lcom/crazymaple/im/subscription/SubscriptionOptions;)V", "Lcom/crazymaple/im/subscription/SubscriptionState;", "state", "", "setState", "(Lcom/crazymaple/im/subscription/SubscriptionState;)V", "getState", "()Lcom/crazymaple/im/subscription/SubscriptionState;", "getChannel", "()Ljava/lang/String;", "getListener", "()Lcom/crazymaple/im/subscription/SubscriptionEventListener;", "", "getOffset", "()J", "getEpoch", "resubscribeIfNecessary", "()V", "sendRefresh", "", "code", "reason", "moveToSubscribing", "(ILjava/lang/String;)V", "", "sendUnsubscribe", "moveToUnsubscribed", "(ZILjava/lang/String;)V", "Lcom/crazymaple/im/internal/protocol/Protocol$Publication;", "pub", "handlePublication", "(Lcom/crazymaple/im/internal/protocol/Protocol$Publication;)V", "Lcom/crazymaple/im/internal/protocol/Protocol$SubscribeResult;", "result", "moveToSubscribed", "(Lcom/crazymaple/im/internal/protocol/Protocol$SubscribeResult;)V", "Lcom/crazymaple/im/exception/ReplyError;", NotificationCompat.CATEGORY_ERROR, "subscribeError", "(Lcom/crazymaple/im/exception/ReplyError;)V", "Lcom/crazymaple/im/model/FilterNode;", "tagsFilter", "setTagsFilter", "(Lcom/crazymaple/im/model/FilterNode;)V", "subscribe", "Lcom/crazymaple/im/internal/protocol/Protocol$SubscribeRequest;", "createSubscribeRequest", "()Lcom/crazymaple/im/internal/protocol/Protocol$SubscribeRequest;", "sendSubscribe", "unsubscribe", "startResubscribing", "getRecover", "()Z", "", "data", "Lcom/crazymaple/im/callback/ResultCallback;", "Lcom/crazymaple/im/model/PublishResult;", "cb", "publish", "([BLcom/crazymaple/im/callback/ResultCallback;)V", "Lcom/crazymaple/im/model/HistoryOptions;", "Lcom/crazymaple/im/model/HistoryResult;", "history", "(Lcom/crazymaple/im/model/HistoryOptions;Lcom/crazymaple/im/callback/ResultCallback;)V", "Lcom/crazymaple/im/model/PresenceResult;", "presence", "(Lcom/crazymaple/im/callback/ResultCallback;)V", "Lcom/crazymaple/im/model/PresenceStatsResult;", "presenceStats", "invalidateState", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Subscription {
    public final Client a;
    public final String b;
    public final SubscriptionEventListener c;
    public final SubscriptionOptions d;
    public boolean e;
    public long f;
    public String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile SubscriptionState f786h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ConcurrentHashMap f787i;
    public final wb0 j;
    public ScheduledFuture k;
    public ScheduledFuture l;
    public int m;
    public String n;
    public final ByteString o;
    public FilterNode p;
    public boolean q;
    public byte[] r;
    public long s;
    public long t;

    public Subscription(@NotNull Client client, @NotNull String str, @NotNull SubscriptionEventListener subscriptionEventListener, @NotNull SubscriptionOptions subscriptionOptions) {
        client.getClass();
        str.getClass();
        subscriptionEventListener.getClass();
        subscriptionOptions.getClass();
        this.a = client;
        this.b = str;
        this.c = subscriptionEventListener;
        this.d = subscriptionOptions;
        this.f786h = SubscriptionState.UNSUBSCRIBED;
        this.f787i = new ConcurrentHashMap();
        this.j = new wb0();
        this.n = subscriptionOptions.getA();
        byte[] data = subscriptionOptions.getB();
        this.o = data != null ? ByteString.copyFrom(data) : null;
        this.p = subscriptionOptions.getF789i();
        StreamPosition since = subscriptionOptions.getK();
        if (since != null) {
            this.f = since.getOffset();
            this.g = since.getEpoch();
            this.e = true;
        }
    }

    public final void a(int i2, String str, boolean z) {
        SubscriptionState f786h = getF786h();
        SubscriptionState subscriptionState = SubscriptionState.UNSUBSCRIBED;
        if (f786h == subscriptionState) {
            return;
        }
        if (getF786h() == SubscriptionState.SUBSCRIBED) {
            ScheduledFuture scheduledFuture = this.k;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            this.k = null;
        } else if (getF786h() == SubscriptionState.SUBSCRIBING) {
            ScheduledFuture scheduledFuture2 = this.l;
            if (scheduledFuture2 != null) {
                scheduledFuture2.cancel(true);
            }
            this.l = null;
        }
        setState(subscriptionState);
        d(0L);
        if (z) {
            this.a.sendUnsubscribe(getB());
        }
        ConcurrentHashMap concurrentHashMap = this.f787i;
        Iterator it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            ((java8.util.concurrent.a) ((Map.Entry) it.next()).getValue()).b(new SubscriptionStateError(getF786h()));
        }
        concurrentHashMap.clear();
        this.c.onUnsubscribed(this, new UnsubscribedEvent(i2, str));
    }

    public final void b() {
        SubscriptionTokenGetter tokenGetter = this.d.getTokenGetter();
        if (!Intrinsics.b(this.n, "") || tokenGetter == null) {
            this.a.sendSubscribe(this, createSubscribeRequest());
            return;
        }
        final long j = this.t + 1;
        this.t = j;
        tokenGetter.getSubscriptionToken(new SubscriptionTokenEvent(this.b), new TokenCallback() { // from class: com.crazymaple.im.subscription.Subscription$continueSubscribe$1
            @Override // com.crazymaple.im.callback.TokenCallback
            public void onFail(@NotNull Throwable error) {
                error.getClass();
                Subscription subscription = this.a;
                subscription.a.getP().submit(new d1a(subscription, j, error, 0));
            }

            @Override // com.crazymaple.im.callback.TokenCallback
            public void onSuccess(@NotNull String token) {
                token.getClass();
                Subscription subscription = this.a;
                subscription.a.getP().submit(new h8(subscription, j, token));
            }
        });
    }

    public final void c() {
        if (getF786h() != SubscriptionState.SUBSCRIBING) {
            return;
        }
        ScheduledExecutorService scheduler = this.a.getQ();
        b1a b1aVar = new b1a(this, 1);
        int i2 = this.m;
        SubscriptionOptions subscriptionOptions = this.d;
        int minResubscribeDelay = subscriptionOptions.getC();
        int maxResubscribeDelay = subscriptionOptions.getD();
        this.j.getClass();
        this.l = scheduler.schedule(b1aVar, wb0.a(i2, minResubscribeDelay, maxResubscribeDelay), TimeUnit.MILLISECONDS);
        this.m++;
    }

    @NotNull
    public final Protocol.SubscribeRequest createSubscribeRequest() {
        boolean e = getE();
        StreamPosition streamPosition = new StreamPosition();
        if (e) {
            streamPosition.setOffset(getF());
            streamPosition.setEpoch(getG());
        }
        Protocol.SubscribeRequest.Builder builderNewBuilder = Protocol.SubscribeRequest.newBuilder();
        builderNewBuilder.setChannel(this.b).setToken(this.n);
        ByteString byteString = this.o;
        if (byteString != null) {
            builderNewBuilder.setData(byteString);
        }
        if (e) {
            Protocol.SubscribeRequest.Builder recover = builderNewBuilder.setRecover(true);
            String epoch = streamPosition.getEpoch();
            if (epoch == null) {
                epoch = "";
            }
            recover.setEpoch(epoch).setOffset(streamPosition.getOffset());
        }
        SubscriptionOptions subscriptionOptions = this.d;
        builderNewBuilder.setPositioned(subscriptionOptions.getE());
        builderNewBuilder.setRecoverable(subscriptionOptions.getF());
        builderNewBuilder.setJoinLeave(subscriptionOptions.getG());
        builderNewBuilder.setDelta(subscriptionOptions.getF788h());
        FilterNode filterNode = this.p;
        if (filterNode != null) {
            builderNewBuilder.setTf(filterNode.getNode());
        }
        builderNewBuilder.setFlag(subscriptionOptions.getJ() != null ? 3L : 1L);
        Protocol.SubscribeRequest subscribeRequestBuild = builderNewBuilder.build();
        subscribeRequestBuild.getClass();
        return subscribeRequestBuild;
    }

    public final void d(long j) {
        if (j == 0 && this.s == 0) {
            return;
        }
        long j2 = this.s;
        this.s = j;
        this.a.updateSubscriptionPushId(this, j2, j);
    }

    @NotNull
    /* JADX INFO: renamed from: getChannel, reason: from getter */
    public final String getB() {
        return this.b;
    }

    @Nullable
    /* JADX INFO: renamed from: getEpoch, reason: from getter */
    public final String getG() {
        return this.g;
    }

    @NotNull
    /* JADX INFO: renamed from: getListener, reason: from getter */
    public final SubscriptionEventListener getC() {
        return this.c;
    }

    /* JADX INFO: renamed from: getOffset, reason: from getter */
    public final long getF() {
        return this.f;
    }

    /* JADX INFO: renamed from: getRecover, reason: from getter */
    public final boolean getE() {
        return this.e;
    }

    @NotNull
    /* JADX INFO: renamed from: getState, reason: from getter */
    public final SubscriptionState getF786h() {
        return this.f786h;
    }

    public final void handlePublication(@NotNull Protocol.Publication pub) throws Exception {
        pub.getClass();
        ClientInfo clientInfoFromProtocolClientInfo = ClientInfo.INSTANCE.fromProtocolClientInfo(pub.getInfo());
        PublicationEvent publicationEvent = new PublicationEvent();
        byte[] byteArray = pub.getData().toByteArray();
        if (this.q) {
            byte[] bArr = this.r;
            if (bArr != null && pub.getDelta()) {
                byteArray.getClass();
                byteArray = Fossil.applyDelta(bArr, byteArray);
            }
            this.r = byteArray;
        }
        publicationEvent.setData(byteArray);
        publicationEvent.setInfo(clientInfoFromProtocolClientInfo);
        publicationEvent.setOffset(pub.getOffset());
        publicationEvent.setTags(pub.getTagsMap());
        if (pub.getOffset() > 0) {
            this.f = pub.getOffset();
        }
        this.c.onPublication(this, publicationEvent);
    }

    public final void history(@NotNull HistoryOptions opts, @NotNull ResultCallback<HistoryResult> cb) {
        opts.getClass();
        cb.getClass();
        this.a.getP().submit(new b(this, opts, cb, 1));
    }

    public final void invalidateState() {
        this.n = "";
        this.f = 0L;
        this.g = "_";
        this.r = null;
        d(0L);
    }

    public final void moveToSubscribed(@NotNull Protocol.SubscribeResult result) throws Exception {
        result.getClass();
        setState(SubscriptionState.SUBSCRIBED);
        if (result.getRecoverable()) {
            this.e = true;
        }
        this.g = result.getEpoch();
        this.q = result.getDelta();
        d(result.getId());
        Boolean boolValueOf = Boolean.valueOf(result.getWasRecovering());
        Boolean boolValueOf2 = Boolean.valueOf(result.getRecovered());
        Boolean boolValueOf3 = Boolean.valueOf(result.getPositioned());
        Boolean boolValueOf4 = Boolean.valueOf(result.getRecoverable());
        StreamPosition streamPosition = (result.getPositioned() || result.getRecoverable()) ? new StreamPosition(result.getOffset(), result.getEpoch()) : null;
        ByteString data = result.getData();
        this.c.onSubscribed(this, new SubscribedEvent(boolValueOf, boolValueOf2, boolValueOf3, boolValueOf4, streamPosition, data != null ? data.toByteArray() : null));
        int publicationsCount = result.getPublicationsCount();
        Client client = this.a;
        if (publicationsCount > 0) {
            for (Protocol.Publication publication : result.getPublicationsList()) {
                publication.getClass();
                client.handlePub(this.b, publication);
            }
        } else {
            this.f = result.getOffset();
        }
        ConcurrentHashMap concurrentHashMap = this.f787i;
        Iterator it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            ((java8.util.concurrent.a) ((Map.Entry) it.next()).getValue()).b(null);
        }
        concurrentHashMap.clear();
        if (result.getExpires()) {
            this.k = client.getQ().schedule(new b1a(this, 2), result.getTtl(), TimeUnit.SECONDS);
        }
    }

    public final void moveToSubscribing(int code, @Nullable String reason) {
        SubscriptionState f786h = getF786h();
        SubscriptionState subscriptionState = SubscriptionState.SUBSCRIBING;
        if (f786h != subscriptionState) {
            setState(subscriptionState);
            this.c.onSubscribing(this, new SubscribingEvent(code, reason));
        } else {
            ScheduledFuture scheduledFuture = this.l;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(true);
            }
            this.l = null;
        }
    }

    public final void moveToUnsubscribed(boolean sendUnsubscribe, int code, @Nullable String reason) {
        if (getF786h() == SubscriptionState.UNSUBSCRIBED) {
            return;
        }
        a(code, reason, sendUnsubscribe);
    }

    public final void presence(@NotNull ResultCallback<PresenceResult> cb) {
        cb.getClass();
        this.a.getP().submit(new a(this, cb, 0));
    }

    public final void presenceStats(@NotNull ResultCallback<PresenceStatsResult> cb) {
        cb.getClass();
        this.a.getP().submit(new a(this, cb, 1));
    }

    public final void publish(@NotNull byte[] data, @NotNull ResultCallback<PublishResult> cb) {
        data.getClass();
        cb.getClass();
        this.a.getP().submit(new b(this, data, cb, 0));
    }

    public final void resubscribeIfNecessary() {
        if (getF786h() != SubscriptionState.SUBSCRIBING) {
            return;
        }
        sendSubscribe();
    }

    public final void sendRefresh() {
        SubscriptionTokenGetter tokenGetter = this.d.getTokenGetter();
        if (tokenGetter == null) {
            return;
        }
        long j = this.t + 1;
        this.t = j;
        this.a.getP().submit(new h8(2, j, tokenGetter, this));
    }

    public final void sendSubscribe() {
        SubscriptionStateGetter stateGetter = this.d.getJ();
        if (stateGetter == null || getE()) {
            b();
            return;
        }
        final long j = this.t + 1;
        this.t = j;
        stateGetter.getSubscriptionState(new SubscriptionGetStateEvent(this.b), new StateCallback() { // from class: com.crazymaple.im.subscription.Subscription.sendSubscribe.1
            @Override // com.crazymaple.im.callback.StateCallback
            public void onFail(@NotNull Throwable error) {
                error.getClass();
                Subscription subscription = Subscription.this;
                subscription.a.getP().submit(new d1a(subscription, j, error, 1));
            }

            @Override // com.crazymaple.im.callback.StateCallback
            public void onSuccess(@NotNull StreamPosition position) {
                position.getClass();
                Subscription subscription = Subscription.this;
                subscription.a.getP().submit(new h8(subscription, j, position));
            }
        });
    }

    public final void setState(@NotNull SubscriptionState state) {
        state.getClass();
        this.f786h = state;
    }

    public final void setTagsFilter(@Nullable FilterNode tagsFilter) {
        if (tagsFilter == null || this.d.getF788h().length() <= 0) {
            this.p = tagsFilter;
            return;
        }
        IllegalStateException illegalStateException = new IllegalStateException("cannot use delta and tags filter together");
        AtomicBoolean atomicBoolean = f.a;
        f.a(null, ServiceProvider.NAMED_SDK, illegalStateException.getMessage());
        throw illegalStateException;
    }

    public final void startResubscribing() {
        this.a.getP().submit(new b1a(this, 0));
    }

    public final void subscribe() {
        this.a.getP().submit(new b1a(this, 4));
    }

    public final void subscribeError(@NotNull ReplyError err) {
        err.getClass();
        if (err.getCode() == 112 && this.d.getJ() != null) {
            this.e = false;
            this.f = 0L;
            this.g = "";
            this.r = null;
            c();
            return;
        }
        this.c.onError(this, new SubscriptionErrorEvent(new SubscriptionSubscribeError(err)));
        if (err.getCode() == 109) {
            this.n = "";
            c();
        } else if (err.getTemporary()) {
            c();
        } else {
            a(err.getCode(), err.getReplyMessage(), false);
        }
    }

    public final void unsubscribe() {
        this.a.getP().submit(new b1a(this, 3));
    }

    public /* synthetic */ Subscription(Client client, String str, SubscriptionEventListener subscriptionEventListener, SubscriptionOptions subscriptionOptions, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(client, str, subscriptionEventListener, (i2 & 8) != 0 ? new SubscriptionOptions() : subscriptionOptions);
    }
}
