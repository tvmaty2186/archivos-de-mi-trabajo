package com.crazymaple.im.client;

import com.appsflyer.AppsFlyerProperties;
import com.crazymaple.im.callback.CompletionCallback;
import com.crazymaple.im.callback.ResultCallback;
import com.crazymaple.im.callback.TokenCallback;
import com.crazymaple.im.core.IMMessage;
import com.crazymaple.im.event.ConnectedEvent;
import com.crazymaple.im.event.ConnectingEvent;
import com.crazymaple.im.event.ConnectionTokenEvent;
import com.crazymaple.im.event.DisconnectedEvent;
import com.crazymaple.im.event.ErrorEvent;
import com.crazymaple.im.event.EventListener;
import com.crazymaple.im.event.JoinEvent;
import com.crazymaple.im.event.LeaveEvent;
import com.crazymaple.im.event.MessageEvent;
import com.crazymaple.im.event.PongEvent;
import com.crazymaple.im.event.ServerJoinEvent;
import com.crazymaple.im.event.ServerLeaveEvent;
import com.crazymaple.im.event.ServerPublicationEvent;
import com.crazymaple.im.event.ServerSubscribedEvent;
import com.crazymaple.im.event.ServerSubscribingEvent;
import com.crazymaple.im.event.ServerUnsubscribedEvent;
import com.crazymaple.im.exception.ConfigurationError;
import com.crazymaple.im.exception.DuplicateSubscriptionException;
import com.crazymaple.im.exception.ReplyError;
import com.crazymaple.im.exception.UnclassifiedError;
import com.crazymaple.im.internal.protocol.Protocol;
import com.crazymaple.im.model.HistoryOptions;
import com.crazymaple.im.model.HistoryResult;
import com.crazymaple.im.model.PresenceResult;
import com.crazymaple.im.model.PresenceStatsResult;
import com.crazymaple.im.model.PublishResult;
import com.crazymaple.im.model.RPCResult;
import com.crazymaple.im.model.StreamPosition;
import com.crazymaple.im.subscription.ServerSubscription;
import com.crazymaple.im.subscription.Subscription;
import com.crazymaple.im.subscription.SubscriptionEventListener;
import com.crazymaple.im.subscription.SubscriptionOptions;
import com.crazymaple.im.subscription.SubscriptionState;
import com.crazymaple.im.token.ConnectionTokenGetter;
import com.crazymaple.im.tracking.f;
import com.facebook.AuthenticationTokenClaims;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.protobuf.ByteString;
import com.google.protobuf.GeneratedMessageLite;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.tapjoy.TJAdUnitConstants;
import com.unity3d.services.core.di.ServiceProvider;
import defpackage.be;
import defpackage.do3;
import defpackage.i91;
import defpackage.ij6;
import defpackage.im0;
import defpackage.j91;
import defpackage.js1;
import defpackage.jx2;
import defpackage.k91;
import defpackage.l91;
import defpackage.lt5;
import defpackage.m91;
import defpackage.n91;
import defpackage.p91;
import defpackage.q91;
import defpackage.r91;
import defpackage.t76;
import defpackage.wb0;
import defpackage.yz0;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000È\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 t2\u00020\u0001:\u0002tuB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u0019\u001a\u00020\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0014¢\u0006\u0004\b\u001e\u0010\u001aJ\u0017\u0010 \u001a\u00020\u00142\b\u0010\u001f\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b \u0010\u001dJ\u0017\u0010#\u001a\u00020\u00142\b\u0010\"\u001a\u0004\u0018\u00010!¢\u0006\u0004\b#\u0010$J\u0015\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b(\u0010)J\u001f\u0010+\u001a\u00020'2\b\u0010*\u001a\u0004\u0018\u00010\u00022\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b+\u0010,J3\u00101\u001a\u00020\u00142\u0006\u0010.\u001a\u00020-2\b\u0010*\u001a\u0004\u0018\u00010\u00022\u0006\u0010/\u001a\u00020'2\n\b\u0002\u00100\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b1\u00102J\u000f\u00104\u001a\u00020\u0014H\u0000¢\u0006\u0004\b3\u0010\u001aJ\u001d\u00109\u001a\u00020\u00142\u0006\u00106\u001a\u0002052\u0006\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:J\u0015\u0010<\u001a\u00020\u00142\u0006\u0010;\u001a\u00020\u0002¢\u0006\u0004\b<\u0010\u001dJ%\u0010?\u001a\u00020\u00142\u0006\u00106\u001a\u0002052\u0006\u0010=\u001a\u00020%2\u0006\u0010>\u001a\u00020%¢\u0006\u0004\b?\u0010@J'\u0010D\u001a\u0002052\u0006\u0010;\u001a\u00020\u00022\u0006\u0010B\u001a\u00020A2\b\u0010\u0007\u001a\u0004\u0018\u00010C¢\u0006\u0004\bD\u0010EJ\u001f\u0010D\u001a\u0002052\u0006\u0010;\u001a\u00020\u00022\b\u0010\u0007\u001a\u0004\u0018\u00010C¢\u0006\u0004\bD\u0010FJ\u0017\u0010G\u001a\u0004\u0018\u0001052\u0006\u0010;\u001a\u00020\u0002¢\u0006\u0004\bG\u0010HJ\u0015\u0010I\u001a\u00020\u00142\u0006\u00106\u001a\u000205¢\u0006\u0004\bI\u0010JJ\u001f\u0010M\u001a\u00020\u00142\u0006\u0010\u001f\u001a\u00020\u00022\b\u0010L\u001a\u0004\u0018\u00010K¢\u0006\u0004\bM\u0010NJ\u001d\u0010Q\u001a\u00020\u00142\u0006\u0010;\u001a\u00020\u00022\u0006\u0010P\u001a\u00020O¢\u0006\u0004\bQ\u0010RJ%\u0010Q\u001a\u00020\u00142\u0006\u0010;\u001a\u00020\u00022\u0006\u0010P\u001a\u00020O2\u0006\u0010S\u001a\u00020%¢\u0006\u0004\bQ\u0010TJ\u001d\u0010U\u001a\u00020\u00142\u0006\u0010\"\u001a\u00020!2\u0006\u0010L\u001a\u00020K¢\u0006\u0004\bU\u0010VJ\u0015\u0010Z\u001a\u00020Y2\u0006\u0010X\u001a\u00020W¢\u0006\u0004\bZ\u0010[J+\u0010_\u001a\u00020\u00142\u0006\u0010\\\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020^0]¢\u0006\u0004\b_\u0010`J+\u0010b\u001a\u00020\u00142\u0006\u0010;\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020a0]¢\u0006\u0004\bb\u0010`JG\u0010b\u001a\u00020\u00142\u0006\u0010;\u001a\u00020\u00022\u0006\u0010\"\u001a\u00020!2\u0006\u0010c\u001a\u00020%2\b\u0010d\u001a\u0004\u0018\u00010\u00022\u0006\u0010e\u001a\u00020\u00022\f\u0010L\u001a\b\u0012\u0004\u0012\u00020a0]H\u0000¢\u0006\u0004\bf\u0010gJ+\u0010j\u001a\u00020\u00142\u0006\u0010;\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020h2\f\u0010L\u001a\b\u0012\u0004\u0012\u00020i0]¢\u0006\u0004\bj\u0010kJ#\u0010m\u001a\u00020\u00142\u0006\u0010;\u001a\u00020\u00022\f\u0010L\u001a\b\u0012\u0004\u0012\u00020l0]¢\u0006\u0004\bm\u0010nJ#\u0010p\u001a\u00020\u00142\u0006\u0010;\u001a\u00020\u00022\f\u0010L\u001a\b\u0012\u0004\u0012\u00020o0]¢\u0006\u0004\bp\u0010nJ+\u0010r\u001a\u00020\u00142\u0006\u0010;\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u00022\f\u0010L\u001a\b\u0012\u0004\u0012\u00020q0]¢\u0006\u0004\br\u0010s¨\u0006v"}, d2 = {"Lcom/crazymaple/im/client/Client;", "", "", "endpoint", "Lcom/crazymaple/im/client/Options;", "opts", "Lcom/crazymaple/im/event/EventListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Ljava/lang/String;Lcom/crazymaple/im/client/Options;Lcom/crazymaple/im/event/EventListener;)V", "getOpts", "()Lcom/crazymaple/im/client/Options;", "Ljava/util/concurrent/ExecutorService;", "getExecutor", "()Ljava/util/concurrent/ExecutorService;", "Ljava/util/concurrent/ScheduledExecutorService;", "getScheduler", "()Ljava/util/concurrent/ScheduledExecutorService;", "Lcom/crazymaple/im/client/ClientState;", "state", "", "setState", "(Lcom/crazymaple/im/client/ClientState;)V", "getState", "()Lcom/crazymaple/im/client/ClientState;", "connect", "()V", "trigger", "connect$module_im_release", "(Ljava/lang/String;)V", "disconnect", BidResponsed.KEY_TOKEN, "setToken", "", "data", "updateConnectData", "([B)V", "", "awaitMilliseconds", "", "close", "(J)Z", "reason", "closeGracefully", "(Ljava/lang/String;J)Z", "", "code", "shouldReconnect", "closeReason", "processDisconnect", "(ILjava/lang/String;ZLjava/lang/String;)V", "onNetworkAvailable$module_im_release", "onNetworkAvailable", "Lcom/crazymaple/im/subscription/Subscription;", AuthenticationTokenClaims.JSON_KEY_SUB, "Lcom/crazymaple/im/internal/protocol/Protocol$SubscribeRequest;", "req", "sendSubscribe", "(Lcom/crazymaple/im/subscription/Subscription;Lcom/crazymaple/im/internal/protocol/Protocol$SubscribeRequest;)V", AppsFlyerProperties.CHANNEL, "sendUnsubscribe", "oldId", "newId", "updateSubscriptionPushId", "(Lcom/crazymaple/im/subscription/Subscription;JJ)V", "Lcom/crazymaple/im/subscription/SubscriptionOptions;", "options", "Lcom/crazymaple/im/subscription/SubscriptionEventListener;", "newSubscription", "(Ljava/lang/String;Lcom/crazymaple/im/subscription/SubscriptionOptions;Lcom/crazymaple/im/subscription/SubscriptionEventListener;)Lcom/crazymaple/im/subscription/Subscription;", "(Ljava/lang/String;Lcom/crazymaple/im/subscription/SubscriptionEventListener;)Lcom/crazymaple/im/subscription/Subscription;", "getSubscription", "(Ljava/lang/String;)Lcom/crazymaple/im/subscription/Subscription;", "removeSubscription", "(Lcom/crazymaple/im/subscription/Subscription;)V", "Lcom/crazymaple/im/callback/CompletionCallback;", "cb", "refreshConnectionToken", "(Ljava/lang/String;Lcom/crazymaple/im/callback/CompletionCallback;)V", "Lcom/crazymaple/im/internal/protocol/Protocol$Publication;", "pub", "handlePub", "(Ljava/lang/String;Lcom/crazymaple/im/internal/protocol/Protocol$Publication;)V", "id", "(Ljava/lang/String;Lcom/crazymaple/im/internal/protocol/Protocol$Publication;J)V", "send", "([BLcom/crazymaple/im/callback/CompletionCallback;)V", "Lcom/crazymaple/im/internal/protocol/Protocol$Reply;", "reply", "Lcom/crazymaple/im/exception/ReplyError;", "getReplyError", "(Lcom/crazymaple/im/internal/protocol/Protocol$Reply;)Lcom/crazymaple/im/exception/ReplyError;", TJAdUnitConstants.String.METHOD, "Lcom/crazymaple/im/callback/ResultCallback;", "Lcom/crazymaple/im/model/RPCResult;", "rpc", "(Ljava/lang/String;[BLcom/crazymaple/im/callback/ResultCallback;)V", "Lcom/crazymaple/im/model/PublishResult;", "publish", "sendMs", "messageId", "messageType", "publish$module_im_release", "(Ljava/lang/String;[BJLjava/lang/String;Ljava/lang/String;Lcom/crazymaple/im/callback/ResultCallback;)V", "Lcom/crazymaple/im/model/HistoryOptions;", "Lcom/crazymaple/im/model/HistoryResult;", "history", "(Ljava/lang/String;Lcom/crazymaple/im/model/HistoryOptions;Lcom/crazymaple/im/callback/ResultCallback;)V", "Lcom/crazymaple/im/model/PresenceResult;", "presence", "(Ljava/lang/String;Lcom/crazymaple/im/callback/ResultCallback;)V", "Lcom/crazymaple/im/model/PresenceStatsResult;", "presenceStats", "Lcom/crazymaple/im/internal/protocol/Protocol$SubRefreshResult;", "subRefreshSynchronized", "(Ljava/lang/String;Ljava/lang/String;Lcom/crazymaple/im/callback/ResultCallback;)V", "Companion", "PublishMetrics", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class Client {
    public static final int CONNECTING_CONNECT_CALLED = 0;
    public static final int CONNECTING_NO_PING = 2;
    public static final int CONNECTING_SUBSCRIBE_TIMEOUT = 3;
    public static final int CONNECTING_TRANSPORT_CLOSED = 1;
    public static final int CONNECTING_UNSUBSCRIBE_ERROR = 4;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int DISCONNECTED_BAD_PROTOCOL = 2;
    public static final int DISCONNECTED_DISCONNECT_CALLED = 0;
    public static final int DISCONNECTED_MESSAGE_SIZE_LIMIT = 3;
    public static final int DISCONNECTED_STALE = 3502;
    public static final int DISCONNECTED_STATE_INVALIDATED = 3014;
    public static final int DISCONNECTED_UNAUTHORIZED = 1;
    public static final int ERROR_CODE_UNRECOVERABLE_POSITION = 112;
    public static final int SUBSCRIBING_SUBSCRIBE_CALLED = 0;
    public static final int SUBSCRIBING_TRANSPORT_CLOSED = 1;
    public static final long SUBSCRIPTION_FLAG_CHANNEL_COMPACTION = 1;
    public static final long SUBSCRIPTION_FLAG_REJECT_UNRECOVERED = 2;
    public static final int UNSUBSCRIBED_CLIENT_CLOSED = 2;
    public static final int UNSUBSCRIBED_STATE_INVALIDATED = 2502;
    public static final int UNSUBSCRIBED_UNAUTHORIZED = 1;
    public static final int UNSUBSCRIBED_UNSUBSCRIBE_CALLED = 0;
    public int A;
    public long B;
    public boolean C;
    public long D;
    public final String a;
    public final Options b;
    public WebSocketTransport c;
    public String d;
    public ByteString e;
    public final ConcurrentHashMap f;
    public final ConcurrentHashMap g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ConcurrentHashMap f765h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ConcurrentHashMap f766i;
    public volatile ClientState j;
    public final EventListener k;
    public final ConcurrentHashMap l;
    public final ConcurrentHashMap m;
    public final ConcurrentHashMap n;
    public final wb0 o;
    public final ExecutorService p;
    public final ScheduledExecutorService q;
    public int r;
    public boolean s;
    public ScheduledFuture t;
    public ScheduledFuture u;
    public ScheduledFuture v;
    public int w;
    public int x;
    public boolean y;
    public int z;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u0004R\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0004R\u0014\u0010\f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u0004R\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u0004R\u0014\u0010\u000e\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u0004R\u0014\u0010\u000f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0004R\u0014\u0010\u0010\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0004R\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0004R\u0014\u0010\u0012\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0004R\u0014\u0010\u0013\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0004R\u0014\u0010\u0015\u001a\u00020\u00148\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u00148\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0004R\u0014\u0010\u0019\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0004R\u0014\u0010\u001a\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0004R\u0014\u0010\u001b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0004¨\u0006\u001c"}, d2 = {"Lcom/crazymaple/im/client/Client$Companion;", "", "", "CONNECTING_CONNECT_CALLED", "I", "CONNECTING_NO_PING", "CONNECTING_SUBSCRIBE_TIMEOUT", "CONNECTING_TRANSPORT_CLOSED", "CONNECTING_UNSUBSCRIBE_ERROR", "DISCONNECTED_BAD_PROTOCOL", "DISCONNECTED_DISCONNECT_CALLED", "DISCONNECTED_MESSAGE_SIZE_LIMIT", "DISCONNECTED_STALE", "DISCONNECTED_STATE_INVALIDATED", "DISCONNECTED_UNAUTHORIZED", "ERROR_CODE_UNRECOVERABLE_POSITION", "MESSAGE_SIZE_LIMIT_EXCEEDED_STATUS", "NORMAL_CLOSURE_STATUS", "SUBSCRIBING_SUBSCRIBE_CALLED", "SUBSCRIBING_TRANSPORT_CLOSED", "", "SUBSCRIPTION_FLAG_CHANNEL_COMPACTION", "J", "SUBSCRIPTION_FLAG_REJECT_UNRECOVERED", "UNSUBSCRIBED_CLIENT_CLOSED", "UNSUBSCRIBED_STATE_INVALIDATED", "UNSUBSCRIBED_UNAUTHORIZED", "UNSUBSCRIBED_UNSUBSCRIBE_CALLED", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ0\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0010\u0010\fJ\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\f¨\u0006 "}, d2 = {"Lcom/crazymaple/im/client/Client$PublishMetrics;", "", "", "sendMs", "", "messageId", "messageType", "<init>", "(JLjava/lang/String;Ljava/lang/String;)V", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "copy", "(JLjava/lang/String;Ljava/lang/String;)Lcom/crazymaple/im/client/Client$PublishMetrics;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "getSendMs", "b", "Ljava/lang/String;", "getMessageId", "c", "getMessageType", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class PublishMetrics {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final long sendMs;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String messageId;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final String messageType;

        public PublishMetrics(long j, @Nullable String str, @NotNull String str2) {
            str2.getClass();
            this.sendMs = j;
            this.messageId = str;
            this.messageType = str2;
        }

        public static /* synthetic */ PublishMetrics copy$default(PublishMetrics publishMetrics, long j, String str, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                j = publishMetrics.sendMs;
            }
            if ((i2 & 2) != 0) {
                str = publishMetrics.messageId;
            }
            if ((i2 & 4) != 0) {
                str2 = publishMetrics.messageType;
            }
            return publishMetrics.copy(j, str, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final long getSendMs() {
            return this.sendMs;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getMessageType() {
            return this.messageType;
        }

        @NotNull
        public final PublishMetrics copy(long sendMs, @Nullable String messageId, @NotNull String messageType) {
            messageType.getClass();
            return new PublishMetrics(sendMs, messageId, messageType);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PublishMetrics)) {
                return false;
            }
            PublishMetrics publishMetrics = (PublishMetrics) other;
            return this.sendMs == publishMetrics.sendMs && Intrinsics.b(this.messageId, publishMetrics.messageId) && Intrinsics.b(this.messageType, publishMetrics.messageType);
        }

        @Nullable
        public final String getMessageId() {
            return this.messageId;
        }

        @NotNull
        public final String getMessageType() {
            return this.messageType;
        }

        public final long getSendMs() {
            return this.sendMs;
        }

        public int hashCode() {
            int iHashCode = Long.hashCode(this.sendMs) * 31;
            String str = this.messageId;
            return this.messageType.hashCode() + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
        }

        @NotNull
        public String toString() {
            StringBuilder sb = new StringBuilder("PublishMetrics(sendMs=");
            sb.append(this.sendMs);
            sb.append(", messageId=");
            sb.append(this.messageId);
            sb.append(", messageType=");
            return ij6.i(')', this.messageType, sb);
        }
    }

    public Client(@NotNull String str, @NotNull Options options, @Nullable EventListener eventListener) {
        str.getClass();
        options.getClass();
        this.a = str;
        this.b = options;
        this.d = options.getA();
        byte[] data = options.getF();
        this.e = data != null ? ByteString.copyFrom(data) : null;
        this.f = new ConcurrentHashMap();
        this.g = new ConcurrentHashMap();
        this.f765h = new ConcurrentHashMap();
        this.f766i = new ConcurrentHashMap();
        this.j = ClientState.DISCONNECTED;
        this.k = eventListener == null ? new Client$listener$1() : eventListener;
        this.l = new ConcurrentHashMap();
        this.m = new ConcurrentHashMap();
        this.n = new ConcurrentHashMap();
        this.o = new wb0();
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        executorServiceNewSingleThreadExecutor.getClass();
        this.p = executorServiceNewSingleThreadExecutor;
        ScheduledExecutorService scheduledExecutorServiceNewScheduledThreadPool = Executors.newScheduledThreadPool(1);
        scheduledExecutorServiceNewScheduledThreadPool.getClass();
        this.q = scheduledExecutorServiceNewScheduledThreadPool;
        this.C = true;
    }

    public static final void access$dispatchTransportEvent(Client client, String str, WebSocketTransport webSocketTransport, Function0 function0) {
        client.getClass();
        try {
            client.p.submit(new m91(client, webSocketTransport, function0, str, 0));
        } catch (RejectedExecutionException unused) {
        }
    }

    public static final void access$failUnauthorized(Client client) {
        client.getClass();
        processDisconnect$default(client, 1, "unauthorized", false, null, 8, null);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0113  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void access$handleConnectReply(Client client, Protocol.Reply reply) {
        java8.util.concurrent.a aVar;
        long jNanoTime;
        if (client.getJ() != ClientState.CONNECTING) {
            return;
        }
        byte[] bArr = null;
        if (reply.getError().getCode() != 0) {
            f("connect reply error code=" + reply.getError().getCode() + ", message=" + reply.getError().getMessage() + ", temporary=" + reply.getError().getTemporary());
            client.k.onError(client, new ErrorEvent(new ReplyError(reply.getError().getCode(), reply.getError().getMessage(), reply.getError().getTemporary()), null, 2, null));
            client.j(Integer.valueOf(reply.getError().getCode()), reply.getError().getMessage());
            if (reply.getError().getCode() == 109) {
                client.y = true;
                WebSocketTransport webSocketTransport = client.c;
                if (webSocketTransport != null) {
                    webSocketTransport.close(1000, "");
                    return;
                }
                return;
            }
            if (!reply.getError().getTemporary()) {
                processDisconnect$default(client, reply.getError().getCode(), reply.getError().getMessage(), false, null, 8, null);
                return;
            }
            WebSocketTransport webSocketTransport2 = client.c;
            if (webSocketTransport2 != null) {
                webSocketTransport2.close(1000, "");
                return;
            }
            return;
        }
        Protocol.ConnectResult connect = reply.getConnect();
        ConnectedEvent connectedEvent = new ConnectedEvent();
        connectedEvent.setClient(connect.getClient());
        connectedEvent.setData(connect.getData().toByteArray());
        client.setState(ClientState.CONNECTED);
        long j = 0;
        if (!client.C) {
            AtomicBoolean atomicBoolean = f.a;
            long j2 = client.B;
            if (j2 <= 0) {
                jNanoTime = 0;
            } else {
                jNanoTime = (System.nanoTime() - j2) / 1000000;
                if (jNanoTime < 0) {
                    jNanoTime = 0;
                }
            }
            f.f("conn_established", kotlin.collections.b.l(f.b(jNanoTime, "connect_ms"), new Pair("attempt_no", Integer.valueOf(client.A))));
            client.C = true;
        }
        client.D = System.nanoTime();
        client.k.onConnected(client, connectedEvent);
        client.r = connect.getPing() * 1000;
        client.s = connect.getPong();
        synchronized (client.l) {
            try {
                Iterator it = client.l.values().iterator();
                while (it.hasNext()) {
                    ((Subscription) it.next()).resubscribeIfNecessary();
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        Map<String, Protocol.SubscribeResult> subsMap = connect.getSubsMap();
        subsMap.getClass();
        for (Map.Entry<String, Protocol.SubscribeResult> entry : subsMap.entrySet()) {
            String key = entry.getKey();
            Protocol.SubscribeResult value = entry.getValue();
            ServerSubscription serverSubscription = (ServerSubscription) client.n.get(key);
            if (serverSubscription == null) {
                serverSubscription = new ServerSubscription(Boolean.valueOf(value.getRecoverable()), value.getOffset(), value.getEpoch());
                ConcurrentHashMap concurrentHashMap = client.n;
                key.getClass();
                concurrentHashMap.put(key, serverSubscription);
            }
            serverSubscription.setRecoverable(Boolean.valueOf(value.getRecoverable()));
            serverSubscription.setLastEpoch(value.getEpoch());
            ByteString data = value.getData();
            client.k.onSubscribed(client, new ServerSubscribedEvent(key, Boolean.valueOf(value.getWasRecovering()), Boolean.valueOf(value.getRecovered()), Boolean.valueOf(value.getPositioned()), Boolean.valueOf(value.getRecoverable()), (value.getPositioned() || value.getRecoverable()) ? new StreamPosition(value.getOffset(), value.getEpoch()) : bArr, data != null ? data.toByteArray() : bArr));
            if (value.getPublicationsCount() > 0) {
                for (Protocol.Publication publication : value.getPublicationsList()) {
                    ServerPublicationEvent serverPublicationEvent = new ServerPublicationEvent();
                    serverPublicationEvent.setChannel(key);
                    serverPublicationEvent.setData(publication.getData().toByteArray());
                    serverPublicationEvent.setTags(publication.getTagsMap());
                    serverPublicationEvent.setInfo(ClientInfo.INSTANCE.fromProtocolClientInfo(publication.getInfo()));
                    serverPublicationEvent.setOffset(publication.getOffset());
                    if (publication.getOffset() > j) {
                        serverSubscription.setLastOffset(publication.getOffset());
                    }
                    client.k.onPublication(client, serverPublicationEvent);
                }
            } else {
                serverSubscription.setLastOffset(value.getOffset());
            }
            j = j;
            bArr = null;
        }
        Iterator it2 = client.n.entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it2.next();
            if (!connect.getSubsMap().containsKey(entry2.getKey())) {
                l(null, (String) entry2.getKey(), "subscription missing from connect result");
                client.k.onUnsubscribed(client, new ServerUnsubscribedEvent((String) entry2.getKey()));
                it2.remove();
            }
        }
        client.w = 0;
        client.x = 0;
        client.A = 0;
        for (Protocol.Command command : client.g.values()) {
            if (!client.n(command) && (aVar = (java8.util.concurrent.a) client.f.get(Integer.valueOf(command.getId()))) != null) {
                aVar.c(new IOException());
            }
        }
        client.g.clear();
        for (Protocol.Command command2 : client.f765h.values()) {
            java8.util.concurrent.a aVar2 = (java8.util.concurrent.a) client.f.get(Integer.valueOf(command2.getId()));
            if (client.n(command2)) {
                if (aVar2 != null) {
                    aVar2.b(null);
                }
            } else if (aVar2 != null) {
                aVar2.c(new IOException());
            }
        }
        client.f765h.clear();
        client.t = client.q.schedule(new i91(client, 3), client.b.getK() + client.r, TimeUnit.MILLISECONDS);
        if (connect.getExpires()) {
            client.u = client.q.schedule(new i91(client, 4), connect.getTtl(), TimeUnit.SECONDS);
        }
    }

    public static final void access$handleConnectionOpen(final Client client) {
        Options options = client.b;
        if (client.getJ() != ClientState.CONNECTING) {
            return;
        }
        ConnectionTokenGetter tokenGetter = options.getB();
        if (!client.y && (!Intrinsics.b(client.d, "") || tokenGetter == null || !options.getC())) {
            client.o();
        } else if (tokenGetter == null) {
            client.k.onError(client, new ErrorEvent(new ConfigurationError(new Exception("tokenGetter function should be provided in Client options to handle token refresh, see Options.setTokenGetter")), null, 2, null));
            processDisconnect$default(client, 1, "unauthorized", false, null, 8, null);
        } else {
            final WebSocketTransport webSocketTransport = client.c;
            tokenGetter.getConnectionToken(new ConnectionTokenEvent(), new TokenCallback() { // from class: com.crazymaple.im.client.Client$handleConnectionOpen$1
                @Override // com.crazymaple.im.callback.TokenCallback
                public void onFail(@NotNull Throwable error) {
                    error.getClass();
                    Client client2 = this.a;
                    client2.p.submit(new r91(client2, webSocketTransport, error, 0));
                }

                @Override // com.crazymaple.im.callback.TokenCallback
                public void onSuccess(@NotNull String token) {
                    token.getClass();
                    Client client2 = this.a;
                    client2.p.submit(new q91(client2, webSocketTransport, token, 0));
                }
            });
        }
    }

    public static final void access$handleSubscribeReply(Client client, String str, Protocol.Reply reply) throws Exception {
        Subscription subscription = (Subscription) client.l.get(str);
        if (subscription != null) {
            if (reply.getError().getCode() != 0) {
                subscription.subscribeError(new ReplyError(reply.getError().getCode(), reply.getError().getMessage(), reply.getError().getTemporary()));
                return;
            }
            Protocol.SubscribeResult subscribe = reply.getSubscribe();
            subscribe.getClass();
            subscription.moveToSubscribed(subscribe);
        }
    }

    public static final void access$handleTransportClosed(Client client, int i2, String str) {
        int i3;
        String str2;
        boolean z;
        Client client2;
        client.getClass();
        boolean z2 = 3500 > i2 || i2 >= 5000 || (4000 <= i2 && i2 < 4500);
        if (i2 >= 3000) {
            i3 = i2;
            str2 = str;
            z = z2;
        } else if (i2 == 1009) {
            str2 = "message size limit exceeded";
            i3 = 3;
            z = false;
        } else {
            z = z2;
            i3 = 1;
            str2 = "transport closed";
        }
        StringBuilder sbM = js1.m(i2, "transport onClosed originalCode=", ", originalReason=");
        if (str == null) {
            str = "";
        }
        yz0.l(i3, str, ", disconnectCode=", ", disconnectReason=", sbM);
        sbM.append(str2 != null ? str2 : "");
        sbM.append(", reconnect=");
        sbM.append(z);
        f(sbM.toString());
        if (client.getJ() != ClientState.DISCONNECTED) {
            client2 = client;
            processDisconnect$default(client2, i3, str2, z, null, 8, null);
        } else {
            client2 = client;
        }
        if (client2.getJ() == ClientState.CONNECTING) {
            client2.m(client2.w);
        }
    }

    public static final void access$handleTransportFailure(Client client, Throwable th, Integer num) {
        String string;
        ClientState j = client.getJ();
        int iIntValue = num != null ? num.intValue() : 1;
        String message = th.getMessage();
        if (message == null) {
            message = "transport closed";
        }
        String str = message;
        StringBuilder sb = new StringBuilder("transport onFailure error=");
        sb.append(th.getClass().getName());
        sb.append(": ");
        String message2 = th.getMessage();
        String str2 = "";
        if (message2 == null) {
            message2 = "";
        }
        sb.append(message2);
        sb.append(", httpCode=");
        if (num != null && (string = num.toString()) != null) {
            str2 = string;
        }
        sb.append(str2);
        sb.append(", reconnect=true");
        f(sb.toString());
        client.k.onError(client, new ErrorEvent(th, num));
        ClientState clientState = ClientState.CONNECTED;
        if (j == clientState) {
            AtomicBoolean atomicBoolean = f.a;
            f.a(num, ServiceProvider.NAMED_SDK, str);
        }
        client.h(iIntValue, str, null, true, j != clientState);
        if (client.getJ() == ClientState.CONNECTING) {
            client.m(client.w);
        }
    }

    public static final void access$processTransportMessage(Client client, byte[] bArr) throws Exception {
        EventListener eventListener = client.k;
        ConcurrentHashMap concurrentHashMap = client.n;
        if (client.getJ() == ClientState.CONNECTING || client.getJ() == ClientState.CONNECTED) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            while (byteArrayInputStream.available() > 0) {
                try {
                    Protocol.Reply delimitedFrom = Protocol.Reply.parseDelimitedFrom(byteArrayInputStream);
                    delimitedFrom.getClass();
                    g("消息接收", delimitedFrom, "ping");
                    if (delimitedFrom.getId() > 0) {
                        java8.util.concurrent.a aVar = (java8.util.concurrent.a) client.f.get(Integer.valueOf(delimitedFrom.getId()));
                        if (aVar != null) {
                            aVar.b(delimitedFrom);
                        }
                    } else if (delimitedFrom.hasPush()) {
                        Protocol.Push push = delimitedFrom.getPush();
                        push.getClass();
                        String channel = push.getChannel();
                        long id = push.getId();
                        if (push.hasPub()) {
                            channel.getClass();
                            Protocol.Publication pub = push.getPub();
                            pub.getClass();
                            client.handlePub(channel, pub, id);
                        } else if (push.hasSubscribe()) {
                            channel.getClass();
                            Protocol.Subscribe subscribe = push.getSubscribe();
                            subscribe.getClass();
                            ServerSubscription serverSubscription = new ServerSubscription(Boolean.valueOf(subscribe.getRecoverable()), subscribe.getOffset(), subscribe.getEpoch());
                            concurrentHashMap.put(channel, serverSubscription);
                            serverSubscription.setRecoverable(Boolean.valueOf(subscribe.getRecoverable()));
                            serverSubscription.setLastEpoch(subscribe.getEpoch());
                            serverSubscription.setLastOffset(subscribe.getOffset());
                            ByteString data = subscribe.getData();
                            byte[] byteArray = data != null ? data.toByteArray() : null;
                            Boolean bool = Boolean.FALSE;
                            eventListener.onSubscribed(client, new ServerSubscribedEvent(channel, bool, bool, Boolean.valueOf(subscribe.getPositioned()), Boolean.valueOf(subscribe.getRecoverable()), (subscribe.getPositioned() || subscribe.getRecoverable()) ? new StreamPosition(subscribe.getOffset(), subscribe.getEpoch()) : null, byteArray));
                        } else if (push.hasJoin()) {
                            channel.getClass();
                            Protocol.Join join = push.getJoin();
                            join.getClass();
                            ClientInfo clientInfoFromProtocolClientInfo = ClientInfo.INSTANCE.fromProtocolClientInfo(join.getInfo());
                            Subscription subscriptionE = client.e(id, channel);
                            if (subscriptionE != null) {
                                JoinEvent joinEvent = new JoinEvent();
                                joinEvent.setInfo(clientInfoFromProtocolClientInfo);
                                subscriptionE.getC().onJoin(subscriptionE, joinEvent);
                            } else if (id <= 0 && ((ServerSubscription) concurrentHashMap.get(channel)) != null) {
                                eventListener.onJoin(client, new ServerJoinEvent(channel, clientInfoFromProtocolClientInfo));
                            }
                        } else if (push.hasLeave()) {
                            channel.getClass();
                            Protocol.Leave leave = push.getLeave();
                            leave.getClass();
                            LeaveEvent leaveEvent = new LeaveEvent();
                            ClientInfo clientInfoFromProtocolClientInfo2 = ClientInfo.INSTANCE.fromProtocolClientInfo(leave.getInfo());
                            Subscription subscriptionE2 = client.e(id, channel);
                            if (subscriptionE2 != null) {
                                leaveEvent.setInfo(clientInfoFromProtocolClientInfo2);
                                subscriptionE2.getC().onLeave(subscriptionE2, leaveEvent);
                            } else if (id <= 0 && ((ServerSubscription) concurrentHashMap.get(channel)) != null) {
                                eventListener.onLeave(client, new ServerLeaveEvent(channel, clientInfoFromProtocolClientInfo2));
                            }
                        } else {
                            boolean z = false;
                            if (push.hasUnsubscribe()) {
                                channel.getClass();
                                Protocol.Unsubscribe unsubscribe = push.getUnsubscribe();
                                unsubscribe.getClass();
                                Subscription subscription = (Subscription) client.l.get(channel);
                                if (subscription != null) {
                                    l(Integer.valueOf(unsubscribe.getCode()), channel, unsubscribe.getReason());
                                    if (unsubscribe.getCode() < 2500) {
                                        subscription.moveToUnsubscribed(false, unsubscribe.getCode(), unsubscribe.getReason());
                                    } else {
                                        if (unsubscribe.getCode() == 2502) {
                                            subscription.invalidateState();
                                        }
                                        subscription.moveToSubscribing(unsubscribe.getCode(), unsubscribe.getReason());
                                        subscription.resubscribeIfNecessary();
                                    }
                                } else if (((ServerSubscription) concurrentHashMap.get(channel)) != null) {
                                    l(Integer.valueOf(unsubscribe.getCode()), channel, unsubscribe.getReason());
                                    concurrentHashMap.remove(channel);
                                    eventListener.onUnsubscribed(client, new ServerUnsubscribedEvent(channel));
                                }
                            } else if (push.hasMessage()) {
                                Protocol.Message message = push.getMessage();
                                message.getClass();
                                MessageEvent messageEvent = new MessageEvent();
                                messageEvent.setData(message.getData().toByteArray());
                                eventListener.onMessage(client, messageEvent);
                            } else if (push.hasDisconnect()) {
                                Protocol.Disconnect disconnect = push.getDisconnect();
                                disconnect.getClass();
                                int code = disconnect.getCode();
                                if (3500 > code || code >= 5000 || (4000 <= code && code < 4500)) {
                                    z = true;
                                }
                                StringBuilder sbM = js1.m(code, "server disconnect code=", ", reason=");
                                sbM.append(disconnect.getReason());
                                sbM.append(", reconnect=");
                                sbM.append(z);
                                f(sbM.toString());
                                if (client.getJ() != ClientState.DISCONNECTED) {
                                    processDisconnect$default(client, code, disconnect.getReason(), z, null, 8, null);
                                }
                            }
                        }
                    } else {
                        ScheduledFuture scheduledFuture = client.t;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(true);
                        }
                        client.t = client.q.schedule(new i91(client, 3), client.b.getK() + client.r, TimeUnit.MILLISECONDS);
                        if (client.s) {
                            Protocol.Command commandBuild = Protocol.Command.newBuilder().build();
                            commandBuild.getClass();
                            boolean zN = client.n(commandBuild);
                            eventListener.onPong(client, new PongEvent(zN, zN ? null : new IOException("failed to send pong")));
                        }
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                    eventListener.onError(client, new ErrorEvent(new UnclassifiedError(e), null, 2, null));
                    processDisconnect$default(client, 2, "bad protocol (proto)", false, null, 8, null);
                    return;
                }
            }
        }
    }

    public static final void access$sendRefresh(Client client) {
        ConnectionTokenGetter tokenGetter = client.b.getB();
        if (tokenGetter == null) {
            return;
        }
        client.p.submit(new im0(7, client, tokenGetter));
    }

    public static void f(String str) {
        ClientLogger.d("CMS_IM_LOG", str);
    }

    public static void g(String str, GeneratedMessageLite generatedMessageLite, String str2) {
        lt5 lt5VarY = StringsKt.Y(generatedMessageLite.toString());
        Client$logProtocolMessage$content$1 client$logProtocolMessage$content$1 = new Function1<String, Boolean>() { // from class: com.crazymaple.im.client.Client$logProtocolMessage$content$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull String str3) {
                str3.getClass();
                return Boolean.valueOf(kotlin.text.d.y(str3, "# ", false));
            }
        };
        client$logProtocolMessage$content$1.getClass();
        String string = StringsKt.z0(kotlin.sequences.a.i("\n", new jx2(lt5VarY, (Function1) client$logProtocolMessage$content$1))).toString();
        if (string.length() == 0) {
            f(str + ": " + str2);
            return;
        }
        f(str + ": " + string);
    }

    public static void l(Integer num, String str, String str2) {
        StringBuilder sbO = js1.o("server unsubscribed channel=", str, ", reason=");
        if (str2 == null) {
            str2 = "";
        }
        sbO.append(str2);
        String string = sbO.toString();
        AtomicBoolean atomicBoolean = f.a;
        f.a(num, ServiceProvider.NAMED_SDK, string);
    }

    public static /* synthetic */ void processDisconnect$default(Client client, int i2, String str, boolean z, String str2, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            str2 = null;
        }
        client.processDisconnect(i2, str, z, str2);
    }

    public final void a(Protocol.Command command) {
        this.f.remove(Integer.valueOf(command.getId()));
        this.g.remove(Integer.valueOf(command.getId()));
        this.f765h.remove(Integer.valueOf(command.getId()));
        this.f766i.remove(Integer.valueOf(command.getId()));
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [T, com.crazymaple.im.client.WebSocketTransport] */
    public final void b(String str) {
        this.A++;
        this.B = System.nanoTime();
        this.C = false;
        AtomicBoolean atomicBoolean = f.a;
        str.getClass();
        if (StringsKt.V(str)) {
            str = "unknown";
        }
        f.f("conn_attempt", t76.c(new Pair("trigger", str)));
        WebSocketTransport webSocketTransport = this.c;
        if (webSocketTransport != null) {
            webSocketTransport.cancel();
        }
        WebSocketTransport webSocketTransport2 = this.c;
        if (webSocketTransport2 != null) {
            webSocketTransport2.shutdown();
        }
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ?? webSocketTransport3 = new WebSocketTransport(this.a, this.b, new WebSocketTransportListener() { // from class: com.crazymaple.im.client.Client$connectTransport$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.crazymaple.im.client.WebSocketTransportListener
            public void onClosed(final int code, @NotNull final String reason) {
                reason.getClass();
                T t = ref$ObjectRef.element;
                if (t == 0) {
                    Intrinsics.h("nextTransport");
                    throw null;
                }
                final Client client = this.a;
                Client.access$dispatchTransportEvent(client, "closed", (WebSocketTransport) t, new Function0<Unit>() { // from class: com.crazymaple.im.client.Client$connectTransport$1$onClosed$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m343invoke() {
                        Client.access$handleTransportClosed(client, code, reason);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m343invoke();
                        return Unit.a;
                    }
                });
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.crazymaple.im.client.WebSocketTransportListener
            public void onFailure(@NotNull final Throwable error, @Nullable final Integer httpCode) {
                error.getClass();
                T t = ref$ObjectRef.element;
                if (t == 0) {
                    Intrinsics.h("nextTransport");
                    throw null;
                }
                final Client client = this.a;
                Client.access$dispatchTransportEvent(client, "failure", (WebSocketTransport) t, new Function0<Unit>() { // from class: com.crazymaple.im.client.Client$connectTransport$1$onFailure$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m344invoke() {
                        Client.access$handleTransportFailure(client, error, httpCode);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m344invoke();
                        return Unit.a;
                    }
                });
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.crazymaple.im.client.WebSocketTransportListener
            public void onMessage(@NotNull final byte[] data) {
                data.getClass();
                T t = ref$ObjectRef.element;
                if (t == 0) {
                    Intrinsics.h("nextTransport");
                    throw null;
                }
                final Client client = this.a;
                Client.access$dispatchTransportEvent(client, "message", (WebSocketTransport) t, new Function0<Unit>() { // from class: com.crazymaple.im.client.Client$connectTransport$1$onMessage$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m345invoke() throws Exception {
                        Client.access$processTransportMessage(client, data);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() throws Exception {
                        m345invoke();
                        return Unit.a;
                    }
                });
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // com.crazymaple.im.client.WebSocketTransportListener
            public void onOpen() {
                T t = ref$ObjectRef.element;
                if (t == 0) {
                    Intrinsics.h("nextTransport");
                    throw null;
                }
                final Client client = this.a;
                Client.access$dispatchTransportEvent(client, "open", (WebSocketTransport) t, new Function0<Unit>() { // from class: com.crazymaple.im.client.Client$connectTransport$1$onOpen$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m346invoke();
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m346invoke() {
                        Client.access$handleConnectionOpen(client);
                    }
                });
            }
        });
        ref$ObjectRef.element = webSocketTransport3;
        this.c = webSocketTransport3;
        try {
            webSocketTransport3.connect();
        } catch (Throwable th) {
            StringBuilder sb = new StringBuilder("transport connect exception error=");
            sb.append(th.getClass().getName());
            sb.append(": ");
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            sb.append(message);
            f(sb.toString());
            this.k.onError(this, new ErrorEvent(new UnclassifiedError(th), null, 2, null));
            processDisconnect$default(this, 2, "bad protocol (transport)", false, null, 8, null);
        }
    }

    public final void c(Protocol.Command command, java8.util.concurrent.a aVar) {
        this.f.put(Integer.valueOf(command.getId()), aVar);
        if (getJ() != ClientState.CONNECTED) {
            this.g.put(Integer.valueOf(command.getId()), command);
        } else {
            if (n(command)) {
                return;
            }
            aVar.c(new IOException());
        }
    }

    public final boolean close(long awaitMilliseconds) throws InterruptedException {
        ExecutorService executorService = this.p;
        try {
            executorService.submit(new i91(this, 0));
        } catch (RejectedExecutionException unused) {
        }
        if (awaitMilliseconds > 0) {
            return executorService.awaitTermination(awaitMilliseconds, TimeUnit.MILLISECONDS);
        }
        return false;
    }

    public final boolean closeGracefully(@Nullable String reason, long awaitMilliseconds) throws InterruptedException {
        ExecutorService executorService = this.p;
        try {
            executorService.submit(new l91(this, 1, reason));
        } catch (RejectedExecutionException unused) {
        }
        if (awaitMilliseconds > 0) {
            return executorService.awaitTermination(awaitMilliseconds, TimeUnit.MILLISECONDS);
        }
        return false;
    }

    public final void connect() {
        connect$module_im_release("cold_start");
    }

    public final void connect$module_im_release(@NotNull String trigger) {
        trigger.getClass();
        this.p.submit(new l91(this, 2, trigger));
    }

    public final int d() {
        int i2 = this.z + 1;
        this.z = i2;
        return i2;
    }

    public final void disconnect() {
        this.p.submit(new i91(this, 7));
    }

    public final Subscription e(long j, String str) {
        return (Subscription) (j > 0 ? this.m.get(Long.valueOf(j)) : this.l.get(str));
    }

    @NotNull
    /* JADX INFO: renamed from: getExecutor, reason: from getter */
    public final ExecutorService getP() {
        return this.p;
    }

    @NotNull
    /* JADX INFO: renamed from: getOpts, reason: from getter */
    public final Options getB() {
        return this.b;
    }

    @NotNull
    public final ReplyError getReplyError(@NotNull Protocol.Reply reply) {
        reply.getClass();
        return new ReplyError(reply.getError().getCode(), reply.getError().getMessage(), reply.getError().getTemporary());
    }

    @NotNull
    /* JADX INFO: renamed from: getScheduler, reason: from getter */
    public final ScheduledExecutorService getQ() {
        return this.q;
    }

    @NotNull
    /* JADX INFO: renamed from: getState, reason: from getter */
    public final ClientState getJ() {
        return this.j;
    }

    @Nullable
    public final Subscription getSubscription(@NotNull String channel) {
        Subscription subscription;
        channel.getClass();
        synchronized (this.l) {
            subscription = (Subscription) this.l.get(channel);
        }
        return subscription;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006c  */
    public final void h(int i2, String str, String str2, boolean z, boolean z2) {
        long jNanoTime;
        boolean z3;
        if (getJ() == ClientState.DISCONNECTED || getJ() == ClientState.CLOSED) {
            return;
        }
        if (i2 == 3014) {
            this.d = "";
            this.y = true;
            Iterator it = this.l.values().iterator();
            while (it.hasNext()) {
                ((Subscription) it.next()).invalidateState();
            }
        }
        ClientState j = getJ();
        if (z2 && j == ClientState.CONNECTING) {
            j(Integer.valueOf(i2), str);
        } else if (j == ClientState.CONNECTED) {
            if (z2) {
                AtomicBoolean atomicBoolean = f.a;
                Integer numValueOf = Integer.valueOf(i2);
                long j2 = this.D;
                if (j2 <= 0) {
                    jNanoTime = 0;
                } else {
                    jNanoTime = (System.nanoTime() - j2) / 1000000;
                    if (jNanoTime < 0) {
                        jNanoTime = 0;
                    }
                }
                if (i2 != 0) {
                    f.e("im_connect", "conn_closed", null, kotlin.collections.b.k(f.c(numValueOf, str), f.b(jNanoTime, "online_ms")));
                }
            }
            this.D = 0L;
        }
        ScheduledFuture scheduledFuture = this.t;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        this.t = null;
        ScheduledFuture scheduledFuture2 = this.u;
        if (scheduledFuture2 != null) {
            scheduledFuture2.cancel(true);
        }
        this.u = null;
        ScheduledFuture scheduledFuture3 = this.v;
        if (scheduledFuture3 != null) {
            scheduledFuture3.cancel(true);
        }
        this.v = null;
        if (z) {
            ClientState clientState = ClientState.CONNECTING;
            z3 = j != clientState;
            setState(clientState);
        } else {
            ClientState clientState2 = ClientState.DISCONNECTED;
            z3 = j != clientState2;
            setState(clientState2);
        }
        this.m.clear();
        synchronized (this.l) {
            try {
                for (Subscription subscription : this.l.values()) {
                    if (subscription.getF786h() != SubscriptionState.UNSUBSCRIBED) {
                        subscription.moveToSubscribing(1, "transport closed");
                    }
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        Iterator it2 = this.f.values().iterator();
        while (it2.hasNext()) {
            ((java8.util.concurrent.a) it2.next()).c(new IOException());
        }
        if (j == ClientState.CONNECTED) {
            Iterator it3 = this.n.keySet().iterator();
            while (it3.hasNext()) {
                this.k.onSubscribing(this, new ServerSubscribingEvent((String) it3.next()));
            }
        }
        if (z3) {
            EventListener eventListener = this.k;
            if (z) {
                eventListener.onConnecting(this, new ConnectingEvent(i2, str));
            } else {
                eventListener.onDisconnected(this, new DisconnectedEvent(i2, str));
            }
        }
        WebSocketTransport webSocketTransport = this.c;
        if (webSocketTransport != null) {
            webSocketTransport.close(1000, str2);
        }
    }

    public final void handlePub(@NotNull String channel, @NotNull Protocol.Publication pub, long id) throws Exception {
        ServerSubscription serverSubscription;
        channel.getClass();
        pub.getClass();
        ClientInfo clientInfoFromProtocolClientInfo = ClientInfo.INSTANCE.fromProtocolClientInfo(pub.getInfo());
        Subscription subscriptionE = e(id, channel);
        if (subscriptionE != null) {
            subscriptionE.handlePublication(pub);
            return;
        }
        if (id <= 0 && (serverSubscription = (ServerSubscription) this.n.get(channel)) != null) {
            ServerPublicationEvent serverPublicationEvent = new ServerPublicationEvent();
            serverPublicationEvent.setChannel(channel);
            serverPublicationEvent.setData(pub.getData().toByteArray());
            serverPublicationEvent.setInfo(clientInfoFromProtocolClientInfo);
            serverPublicationEvent.setOffset(pub.getOffset());
            serverPublicationEvent.setTags(pub.getTagsMap());
            if (pub.getOffset() > 0) {
                serverSubscription.setLastOffset(pub.getOffset());
            }
            this.k.onPublication(this, serverPublicationEvent);
        }
    }

    public final void history(@NotNull String channel, @NotNull HistoryOptions opts, @NotNull ResultCallback<HistoryResult> cb) {
        channel.getClass();
        opts.getClass();
        cb.getClass();
        this.p.submit(new a(this, channel, opts, cb, 0));
    }

    public final void i(String str, final ResultCallback resultCallback) {
        final Protocol.Command commandBuild = Protocol.Command.newBuilder().setId(d()).setRefresh(Protocol.RefreshRequest.newBuilder().setToken(str).build()).build();
        java8.util.concurrent.a aVar = new java8.util.concurrent.a();
        int i2 = 0;
        java8.util.concurrent.a aVarK = aVar.k(new j91(i2, new Function1<Protocol.Reply, Unit>() { // from class: com.crazymaple.im.client.Client$refreshSynchronized$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(Protocol.Reply reply) {
                Client client = this.this$0;
                Protocol.Command command = commandBuild;
                command.getClass();
                client.a(command);
                int code = reply.getError().getCode();
                ResultCallback<Protocol.RefreshResult> resultCallback2 = resultCallback;
                if (code != 0) {
                    resultCallback2.onFail(this.this$0.getReplyError(reply));
                    return;
                }
                Protocol.RefreshResult refresh = reply.getRefresh();
                refresh.getClass();
                resultCallback2.onSuccess(refresh);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Protocol.Reply) obj);
                return Unit.a;
            }
        }));
        aVarK.g(this.b.getF771h());
        aVarK.e(new k91(this, commandBuild, resultCallback, i2));
        commandBuild.getClass();
        c(commandBuild, aVar);
    }

    public final void j(Integer num, String str) {
        if (this.C) {
            return;
        }
        this.C = true;
        if (num.intValue() == 0) {
            return;
        }
        AtomicBoolean atomicBoolean = f.a;
        int i2 = this.A - 1;
        if (i2 < 0) {
            i2 = 0;
        }
        f.e("im_connect", "conn_failed", null, kotlin.collections.b.l(f.c(num, str), new Pair("retry_no", Integer.valueOf(i2))));
    }

    public final void k(String str, Throwable th, Integer num) {
        if (getJ() != ClientState.CONNECTED) {
            return;
        }
        StringBuilder sbS = ij6.s(kotlin.text.d.q(str, "ack", true) ? "ACK" : "publish", " failed: ");
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        sbS.append(message);
        String string = sbS.toString();
        AtomicBoolean atomicBoolean = f.a;
        f.a(num, ServiceProvider.NAMED_SDK, string);
    }

    public final void m(int i2) {
        if (getJ() != ClientState.CONNECTING) {
            return;
        }
        i91 i91Var = new i91(this, 1);
        Options options = this.b;
        int minReconnectDelay = options.getF772i();
        int maxReconnectDelay = options.getJ();
        this.o.getClass();
        this.v = this.q.schedule(i91Var, wb0.a(i2, minReconnectDelay, maxReconnectDelay), TimeUnit.MILLISECONDS);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0060  */
    public final boolean n(Protocol.Command command) {
        String strD;
        String string;
        g("消息发送", command, "pong");
        byte[] bArrSerializeProtocolCommand$default = ClientKt.serializeProtocolCommand$default(command, null, 2, null);
        boolean z = false;
        if (bArrSerializeProtocolCommand$default == null) {
            return false;
        }
        WebSocketTransport webSocketTransport = this.c;
        if (webSocketTransport != null && webSocketTransport.send(bArrSerializeProtocolCommand$default)) {
            z = true;
        }
        PublishMetrics publishMetrics = (PublishMetrics) this.f766i.remove(Integer.valueOf(command.getId()));
        if (publishMetrics != null && z) {
            AtomicBoolean atomicBoolean = f.a;
            String messageId = publishMetrics.getMessageId();
            String messageType = publishMetrics.getMessageType();
            long sendMs = publishMetrics.getSendMs();
            messageType.getClass();
            if (f.a.get()) {
                if (messageId == null || (string = StringsKt.x0(messageId).toString()) == null) {
                    strD = do3.d();
                } else {
                    strD = string.length() > 0 ? string : null;
                    if (strD == null) {
                        strD = do3.d();
                    }
                }
                f.e("im_uplink", "sent_by_client", strD, kotlin.collections.b.h(new Pair("send_ms", Long.valueOf(sendMs)), new Pair("msg_type", messageType)));
            }
        }
        return z;
    }

    @NotNull
    public final Subscription newSubscription(@NotNull String channel, @NotNull SubscriptionOptions options, @Nullable SubscriptionEventListener listener) throws DuplicateSubscriptionException {
        Subscription subscription;
        channel.getClass();
        options.getClass();
        synchronized (this.l) {
            try {
                if (this.l.get(channel) != null) {
                    throw new DuplicateSubscriptionException();
                }
                if (listener == null) {
                    listener = new Client$newSubscription$1$sub$1();
                }
                subscription = new Subscription(this, channel, listener, options);
                this.l.put(channel, subscription);
            } catch (Throwable th) {
                throw th;
            }
        }
        return subscription;
    }

    public final void o() {
        Protocol.ConnectRequest.Builder builderNewBuilder = Protocol.ConnectRequest.newBuilder();
        if (this.d.length() > 0) {
            builderNewBuilder.setToken(this.d);
        }
        Options options = this.b;
        if (options.getD().length() > 0) {
            builderNewBuilder.setName(options.getD());
        }
        if (options.getE().length() > 0) {
            builderNewBuilder.setVersion(options.getE());
        }
        ByteString byteString = this.e;
        if (byteString != null) {
            builderNewBuilder.setData(byteString);
        }
        ConcurrentHashMap concurrentHashMap = this.n;
        if (!concurrentHashMap.isEmpty()) {
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                String str = (String) entry.getKey();
                ServerSubscription serverSubscription = (ServerSubscription) entry.getValue();
                Protocol.SubscribeRequest.Builder builderNewBuilder2 = Protocol.SubscribeRequest.newBuilder();
                if (serverSubscription.getC()) {
                    String b = serverSubscription.getB();
                    if (b == null) {
                        b = "";
                    }
                    builderNewBuilder2.setEpoch(b);
                    builderNewBuilder2.setOffset(serverSubscription.getA());
                    builderNewBuilder2.setRecover(true);
                }
                builderNewBuilder.putSubs(str, builderNewBuilder2.build());
            }
        }
        final Protocol.Command commandBuild = Protocol.Command.newBuilder().setId(d()).setConnect(builderNewBuilder.build()).build();
        java8.util.concurrent.a aVar = new java8.util.concurrent.a();
        this.f.put(Integer.valueOf(commandBuild.getId()), aVar);
        java8.util.concurrent.a aVarK = aVar.k(new j91(10, new Function1<Protocol.Reply, Unit>() { // from class: com.crazymaple.im.client.Client$sendConnect$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(Protocol.Reply reply) {
                this.this$0.f.remove(Integer.valueOf(commandBuild.getId()));
                try {
                    Client client = this.this$0;
                    reply.getClass();
                    Client.access$handleConnectReply(client, reply);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Protocol.Reply) obj);
                return Unit.a;
            }
        }));
        aVarK.g(options.getF771h());
        aVarK.e(new n91(this, commandBuild, 2));
        n(commandBuild);
    }

    public final void onNetworkAvailable$module_im_release() {
        this.p.submit(new i91(this, 2));
    }

    public final void presence(@NotNull String channel, @NotNull ResultCallback<PresenceResult> cb) {
        channel.getClass();
        cb.getClass();
        this.p.submit(new d(this, channel, cb, 0));
    }

    public final void presenceStats(@NotNull String channel, @NotNull ResultCallback<PresenceStatsResult> cb) {
        channel.getClass();
        cb.getClass();
        this.p.submit(new d(this, channel, cb, 1));
    }

    public final void processDisconnect(int code, @Nullable String reason, boolean shouldReconnect, @Nullable String closeReason) {
        h(code, reason, closeReason, shouldReconnect, true);
    }

    public final void publish(@NotNull String channel, @NotNull byte[] data, @NotNull ResultCallback<PublishResult> cb) {
        channel.getClass();
        data.getClass();
        cb.getClass();
        IMMessage iMMessageFromPayload = IMMessage.INSTANCE.fromPayload(channel, data);
        publish$module_im_release(channel, data, System.currentTimeMillis(), iMMessageFromPayload.getMsgId(), iMMessageFromPayload.getType().getValue(), cb);
    }

    public final void publish$module_im_release(@NotNull final String channel, @NotNull final byte[] data, final long sendMs, @Nullable final String messageId, @NotNull final String messageType, @NotNull final ResultCallback<PublishResult> cb) {
        channel.getClass();
        data.getClass();
        messageType.getClass();
        cb.getClass();
        this.p.submit(new Runnable() { // from class: com.crazymaple.im.client.b
            @Override // java.lang.Runnable
            public final void run() {
                Client.Companion companion = Client.INSTANCE;
                String str = channel;
                str.getClass();
                byte[] bArr = data;
                bArr.getClass();
                final String str2 = messageType;
                str2.getClass();
                final ResultCallback resultCallback = cb;
                resultCallback.getClass();
                Protocol.PublishRequest publishRequestBuild = Protocol.PublishRequest.newBuilder().setChannel(str).setData(ByteString.copyFrom(bArr)).build();
                Protocol.Command.Builder builderNewBuilder = Protocol.Command.newBuilder();
                final Client client = this.a;
                final Protocol.Command commandBuild = builderNewBuilder.setId(client.d()).setPublish(publishRequestBuild).build();
                client.f766i.put(Integer.valueOf(commandBuild.getId()), new Client.PublishMetrics(sendMs, messageId, str2));
                java8.util.concurrent.a aVar = new java8.util.concurrent.a();
                java8.util.concurrent.a aVarK = aVar.k(new j91(7, new Function1<Protocol.Reply, Unit>() { // from class: com.crazymaple.im.client.Client$publishSynchronized$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final void invoke(Protocol.Reply reply) {
                        Client client2 = client;
                        Protocol.Command command = commandBuild;
                        command.getClass();
                        client2.a(command);
                        if (ClientKt.isPublishReplySuccess(reply.getError().getCode())) {
                            resultCallback.onSuccess(new PublishResult());
                            return;
                        }
                        ReplyError replyError = client.getReplyError(reply);
                        client.k(str2, replyError, Integer.valueOf(replyError.getCode()));
                        resultCallback.onFail(replyError);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Protocol.Reply) obj);
                        return Unit.a;
                    }
                }));
                aVarK.g(client.b.getF771h());
                aVarK.e(new p91(client, commandBuild, str2, resultCallback));
                client.c(commandBuild, aVar);
            }
        });
    }

    public final void refreshConnectionToken(@NotNull String token, @Nullable CompletionCallback cb) {
        token.getClass();
        this.p.submit(new be(this, 11, cb, token));
    }

    public final void removeSubscription(@NotNull Subscription sub) {
        sub.getClass();
        synchronized (this.l) {
            sub.unsubscribe();
        }
    }

    public final void rpc(@NotNull String method, @NotNull byte[] data, @NotNull ResultCallback<RPCResult> cb) {
        method.getClass();
        data.getClass();
        cb.getClass();
        this.p.submit(new a(this, method, data, cb, 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void send(@NotNull byte[] data, @NotNull CompletionCallback cb) {
        data.getClass();
        cb.getClass();
        this.p.submit(new d(this, data, cb, 2));
    }

    public final void sendSubscribe(@NotNull Subscription sub, @NotNull Protocol.SubscribeRequest req) {
        sub.getClass();
        req.getClass();
        if (getJ() != ClientState.CONNECTED) {
            return;
        }
        final String b = sub.getB();
        final Protocol.Command commandBuild = Protocol.Command.newBuilder().setId(d()).setSubscribe(req).build();
        java8.util.concurrent.a aVar = new java8.util.concurrent.a();
        this.f.put(Integer.valueOf(commandBuild.getId()), aVar);
        java8.util.concurrent.a aVarK = aVar.k(new j91(1, new Function1<Protocol.Reply, Unit>() { // from class: com.crazymaple.im.client.Client$sendSubscribeSynchronized$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(Protocol.Reply reply) {
                if (this.this$0.getJ() != ClientState.CONNECTED) {
                    return;
                }
                try {
                    Client client = this.this$0;
                    String str = b;
                    reply.getClass();
                    Client.access$handleSubscribeReply(client, str, reply);
                } catch (Exception e) {
                    e.printStackTrace();
                }
                this.this$0.f.remove(Integer.valueOf(commandBuild.getId()));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Protocol.Reply) obj);
                return Unit.a;
            }
        }));
        aVarK.g(this.b.getF771h());
        aVarK.e(new n91(this, commandBuild, 0));
        n(commandBuild);
    }

    public final void sendUnsubscribe(@NotNull final String channel) {
        channel.getClass();
        this.p.submit(new Runnable() { // from class: com.crazymaple.im.client.c
            @Override // java.lang.Runnable
            public final void run() {
                Client.Companion companion = Client.INSTANCE;
                String str = channel;
                str.getClass();
                final Client client = this.a;
                if (client.getJ() != ClientState.CONNECTED) {
                    return;
                }
                final Protocol.Command commandBuild = Protocol.Command.newBuilder().setId(client.d()).setUnsubscribe(Protocol.UnsubscribeRequest.newBuilder().setChannel(str).build()).build();
                java8.util.concurrent.a aVar = new java8.util.concurrent.a();
                client.f.put(Integer.valueOf(commandBuild.getId()), aVar);
                java8.util.concurrent.a aVarK = aVar.k(new j91(8, new Function1<Protocol.Reply, Unit>() { // from class: com.crazymaple.im.client.Client$sendUnsubscribeSynchronized$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    public final void invoke(Protocol.Reply reply) {
                        client.f.remove(Integer.valueOf(commandBuild.getId()));
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((Protocol.Reply) obj);
                        return Unit.a;
                    }
                }));
                aVarK.g(client.b.getF771h());
                aVarK.e(new n91(client, commandBuild, 1));
                client.n(commandBuild);
            }
        });
    }

    public final void setState(@NotNull ClientState state) {
        state.getClass();
        this.j = state;
    }

    public final void setToken(@Nullable String token) {
        this.p.submit(new l91(this, 0, token));
    }

    public final void subRefreshSynchronized(@NotNull String channel, @NotNull String token, @NotNull final ResultCallback<Protocol.SubRefreshResult> cb) {
        channel.getClass();
        token.getClass();
        cb.getClass();
        final Protocol.Command commandBuild = Protocol.Command.newBuilder().setId(d()).setSubRefresh(Protocol.SubRefreshRequest.newBuilder().setToken(token).setChannel(channel).build()).build();
        java8.util.concurrent.a aVar = new java8.util.concurrent.a();
        java8.util.concurrent.a aVarK = aVar.k(new j91(2, new Function1<Protocol.Reply, Unit>() { // from class: com.crazymaple.im.client.Client.subRefreshSynchronized.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public final void invoke(Protocol.Reply reply) {
                Client client = Client.this;
                Protocol.Command command = commandBuild;
                command.getClass();
                client.a(command);
                int code = reply.getError().getCode();
                ResultCallback<Protocol.SubRefreshResult> resultCallback = cb;
                if (code != 0) {
                    resultCallback.onFail(Client.this.getReplyError(reply));
                    return;
                }
                Protocol.SubRefreshResult subRefresh = reply.getSubRefresh();
                subRefresh.getClass();
                resultCallback.onSuccess(subRefresh);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Protocol.Reply) obj);
                return Unit.a;
            }
        }));
        aVarK.g(this.b.getF771h());
        aVarK.e(new k91(this, commandBuild, cb, 1));
        commandBuild.getClass();
        c(commandBuild, aVar);
    }

    public final void updateConnectData(@Nullable byte[] data) {
        this.p.submit(new im0(9, this, data));
    }

    public final void updateSubscriptionPushId(@NotNull Subscription sub, long oldId, long newId) {
        sub.getClass();
        ConcurrentHashMap concurrentHashMap = this.m;
        if (oldId > 0) {
            concurrentHashMap.remove(Long.valueOf(oldId), sub);
        }
        if (newId > 0) {
            concurrentHashMap.put(Long.valueOf(newId), sub);
        }
    }

    @NotNull
    public final Subscription newSubscription(@NotNull String channel, @Nullable SubscriptionEventListener listener) throws DuplicateSubscriptionException {
        channel.getClass();
        return newSubscription(channel, new SubscriptionOptions(), listener);
    }

    public final void handlePub(@NotNull String channel, @NotNull Protocol.Publication pub) throws Exception {
        channel.getClass();
        pub.getClass();
        handlePub(channel, pub, 0L);
    }
}
