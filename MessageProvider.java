package com.crazymaple.im.core;

import com.appsflyer.AppsFlyerProperties;
import com.crazymaple.eventtracking.EventTrackingClient;
import com.crazymaple.im.callback.CompletionCallback;
import com.crazymaple.im.callback.ResultCallback;
import com.crazymaple.im.client.ClientLogger;
import com.crazymaple.im.client.Options;
import com.crazymaple.im.config.CmImConfig;
import com.crazymaple.im.exception.DuplicateSubscriptionException;
import com.crazymaple.im.model.HistoryOptions;
import com.crazymaple.im.model.HistoryResult;
import com.crazymaple.im.model.PresenceStatsResult;
import com.crazymaple.im.subscription.SubscriptionEventListener;
import com.crazymaple.im.subscription.SubscriptionOptions;
import com.crazymaple.im.token.CmImTokens;
import com.crazymaple.im.tracking.e;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import defpackage.ff2;
import defpackage.hj6;
import defpackage.js1;
import defpackage.oc;
import defpackage.px8;
import defpackage.s20;
import defpackage.y02;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 i2\u00020\u0001:\u0002ijJ\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0002H\u0000¢\u0006\u0004\b\u0003\u0010\u0004J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J/\u0010\u000b\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u000b\u0010\u0015J)\u0010\u0018\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0007¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001a\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u0016H\u0007¢\u0006\u0004\b\u001a\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\n¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001d\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u001d\u0010\u001cJ#\u0010!\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b!\u0010\"J\u0015\u0010!\u001a\u00020\n2\u0006\u0010#\u001a\u00020\u0006¢\u0006\u0004\b!\u0010$J!\u0010!\u001a\u00020\n2\u0006\u0010%\u001a\u00020\u001f2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&¢\u0006\u0004\b!\u0010(J+\u0010,\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b,\u0010-J+\u0010,\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b,\u0010.J-\u00102\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020/2\n\b\u0002\u00101\u001a\u0004\u0018\u000100H\u0007¢\u0006\u0004\b2\u00103J\u0015\u00104\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u0006¢\u0006\u0004\b4\u0010$J\u0015\u00105\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u0006¢\u0006\u0004\b5\u0010$J+\u00106\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b6\u0010-J+\u00106\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b6\u0010.J#\u00108\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002070\u0016¢\u0006\u0004\b8\u00109J+\u0010<\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020:2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020;0\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010@\u001a\u00020\n2\b\u0010?\u001a\u0004\u0018\u00010>¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\n2\b\u00101\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bB\u0010CJ\u001f\u0010B\u001a\u00020\n2\u0006\u0010D\u001a\u00020\u00062\b\u00101\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bB\u0010EJ\u001f\u0010G\u001a\u00020\n2\u0006\u0010F\u001a\u00020\u00062\b\u00101\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bG\u0010EJ\u001f\u0010H\u001a\u00020\n2\u0006\u0010F\u001a\u00020\u00062\b\u00101\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bH\u0010EJ\u0017\u0010I\u001a\u00020\n2\b\u00101\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bI\u0010CJ\u001f\u0010I\u001a\u00020\n2\u0006\u0010D\u001a\u00020\u00062\b\u00101\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bI\u0010EJ\u001f\u0010J\u001a\u00020\n2\u0006\u0010F\u001a\u00020\u00062\b\u00101\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bJ\u0010EJ\u001f\u0010K\u001a\u00020\n2\u0006\u0010F\u001a\u00020\u00062\b\u00101\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bK\u0010EJ\r\u0010L\u001a\u00020\n¢\u0006\u0004\bL\u0010\u001eJ\u0015\u0010L\u001a\u00020\n2\u0006\u0010D\u001a\u00020\u0006¢\u0006\u0004\bL\u0010$J\r\u0010M\u001a\u00020\n¢\u0006\u0004\bM\u0010\u001eJ\u000f\u0010N\u001a\u00020\nH\u0007¢\u0006\u0004\bN\u0010\u001eJ\r\u0010O\u001a\u00020\n¢\u0006\u0004\bO\u0010\u001eJ\u000f\u0010P\u001a\u00020\nH\u0016¢\u0006\u0004\bP\u0010\u001eJ\u000f\u0010Q\u001a\u00020\nH\u0016¢\u0006\u0004\bQ\u0010\u001eJ\r\u0010R\u001a\u00020\n¢\u0006\u0004\bR\u0010\u001eJ\r\u0010S\u001a\u00020\n¢\u0006\u0004\bS\u0010\u001eJ\r\u0010T\u001a\u00020\u000f¢\u0006\u0004\bT\u0010UJ\r\u0010W\u001a\u00020V¢\u0006\u0004\bW\u0010XJ\u0017\u0010Z\u001a\u00020\n2\u0006\u0010Y\u001a\u00020\rH\u0016¢\u0006\u0004\bZ\u0010\u001cJ\u0017\u0010[\u001a\u00020\n2\u0006\u0010Y\u001a\u00020\rH\u0016¢\u0006\u0004\b[\u0010\u001cJ\u001f\u0010^\u001a\u00020\n2\u0006\u0010\\\u001a\u00020\u00062\u0006\u0010]\u001a\u00020\u0006H\u0016¢\u0006\u0004\b^\u0010_J\u001f\u0010`\u001a\u00020\n2\u0006\u0010\\\u001a\u00020\u00062\u0006\u0010]\u001a\u00020\u0006H\u0016¢\u0006\u0004\b`\u0010_J\u0017\u0010b\u001a\u00020\n2\u0006\u0010a\u001a\u00020VH\u0016¢\u0006\u0004\bb\u0010cJ\u001f\u0010g\u001a\u00020\n2\u0006\u0010e\u001a\u00020d2\u0006\u0010f\u001a\u00020\u0006H\u0016¢\u0006\u0004\bg\u0010h¨\u0006k"}, d2 = {"Lcom/crazymaple/im/core/MessageProvider;", "Lcom/crazymaple/im/core/MsgReceiveListener;", "", "estimatedServerNowMillis$module_im_release", "()Ljava/lang/Long;", "estimatedServerNowMillis", "", "webSocketHost", "Lcom/crazymaple/im/client/Options;", "options", "", "connect", "(Ljava/lang/String;Lcom/crazymaple/im/client/Options;)V", "", "context", "", "loggingEnabled", "initialize", "(Ljava/lang/Object;Z)V", "Lcom/crazymaple/im/callback/CompletionCallback;", "cb", "(Ljava/lang/Object;Lcom/crazymaple/im/client/Options;Lcom/crazymaple/im/callback/CompletionCallback;)V", "Lcom/crazymaple/im/callback/ResultCallback;", "Lcom/crazymaple/im/token/CmImTokens;", "requestUserToken", "(Ljava/lang/Object;Lcom/crazymaple/im/callback/ResultCallback;)V", "refreshToken", "clearToken", "(Ljava/lang/Object;)V", "disconnect", "()V", "Lcom/crazymaple/im/core/IMMessage;", "message", "sendMessage", "(Lcom/crazymaple/im/core/IMMessage;Lcom/crazymaple/im/callback/CompletionCallback;)V", "text", "(Ljava/lang/String;)V", "imMessage", "Lcom/crazymaple/im/core/SendResult;", "sendResult", "(Lcom/crazymaple/im/core/IMMessage;Lcom/crazymaple/im/core/SendResult;)V", AppsFlyerProperties.CHANNEL, "", "data", "publish", "(Ljava/lang/String;[BLcom/crazymaple/im/callback/CompletionCallback;)V", "(Ljava/lang/String;Ljava/lang/String;Lcom/crazymaple/im/callback/CompletionCallback;)V", "Lcom/crazymaple/im/subscription/SubscriptionOptions;", "Lcom/crazymaple/im/subscription/SubscriptionEventListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "subscribe", "(Ljava/lang/String;Lcom/crazymaple/im/subscription/SubscriptionOptions;Lcom/crazymaple/im/subscription/SubscriptionEventListener;)V", "unsubscribe", "removeSubscription", "publishFromSubscription", "Lcom/crazymaple/im/model/PresenceStatsResult;", "presenceStats", "(Ljava/lang/String;Lcom/crazymaple/im/callback/ResultCallback;)V", "Lcom/crazymaple/im/model/HistoryOptions;", "Lcom/crazymaple/im/model/HistoryResult;", "history", "(Ljava/lang/String;Lcom/crazymaple/im/model/HistoryOptions;Lcom/crazymaple/im/callback/ResultCallback;)V", "Lcom/crazymaple/im/core/CallbackDispatcher;", "dispatcher", "setCallbackDispatcher", "(Lcom/crazymaple/im/core/CallbackDispatcher;)V", "addReceiveListener", "(Lcom/crazymaple/im/core/MsgReceiveListener;)V", "scopeKey", "(Ljava/lang/String;Lcom/crazymaple/im/core/MsgReceiveListener;)V", "conversationId", "addSingleChatListener", "addGroupChatListener", "removeReceiveListener", "removeSingleChatListener", "removeGroupChatListener", "clearReceiveListeners", "clearScopedReceiveListeners", "startCheckIMState", "stopCheckIMState", "onAppForeground", "onAppBackground", "onNetworkAvailable", "onScreenOn", "isIMConnectSuccess", "()Z", "Lcom/crazymaple/im/core/ConnectStatus;", "currentStatus", "()Lcom/crazymaple/im/core/ConnectStatus;", "messageInfo", "onReceiveMessage", "onReceiveNotificationMessage", "requestId", "messageId", "onReceiveACK", "(Ljava/lang/String;Ljava/lang/String;)V", "onReceiveNotificationACK", "connectStatus", "onConnectStatus", "(Lcom/crazymaple/im/core/ConnectStatus;)V", "", "code", "reason", "onDisconnected", "(ILjava/lang/String;)V", "Companion", "SingletonHolder", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MessageProvider implements MsgReceiveListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public final MessengerDelegate a;
    public final ScheduledExecutorService b;
    public final CmImTokenManager c;
    public final Function2 d;
    public final CopyOnWriteArraySet e;
    public final ConcurrentHashMap f;
    public final AtomicBoolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicBoolean f780h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f781i;
    public final AtomicInteger j;
    public final AtomicLong k;
    public ScheduledFuture l;
    public ScheduledFuture m;
    public ScheduledFuture n;
    public ConnectStatus o;
    public Object p;
    public String q;
    public Options r;
    public String s;
    public String t;
    public volatile boolean u;
    public volatile Object v;
    public volatile boolean w;
    public volatile CallbackDispatcher x;

    /* JADX INFO: renamed from: com.crazymaple.im.core.MessageProvider$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function0<Long> {
        public AnonymousClass3(Object obj) {
            super(0, obj, CmImTokenManager.class, "estimatedServerNowMillis", "estimatedServerNowMillis$module_im_release()Ljava/lang/Long;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        @Nullable
        public final Long invoke() {
            return ((CmImTokenManager) this.receiver).estimatedServerNowMillis$module_im_release();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0011\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\nR\u0014\u0010\u0013\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\nR\u0014\u0010\u0014\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/crazymaple/im/core/MessageProvider$Companion;", "", "Lcom/crazymaple/im/core/MessageProvider;", "get", "()Lcom/crazymaple/im/core/MessageProvider;", "", "APP_BACKGROUND_CLOSE_REASON", "Ljava/lang/String;", "", "BUSINESS_TOKEN_ERROR_CODE_MAX", "I", "BUSINESS_TOKEN_ERROR_CODE_MIN", "BUSINESS_TOKEN_RETRY_ATTEMPTS", "", "BUSINESS_TOKEN_RETRY_DELAY_SECONDS", "J", "BUSINESS_TOKEN_STABLE_CONNECTED_SECONDS", "CHECK_IM_STATE_INTERVAL_MS", "DEFAULT_CONNECT_TIMEOUT_MS", "DISCONNECTED_ACCESS_TOKEN_EXPIRED", "EVENT_CHECK_DEBOUNCE_MS", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        @NotNull
        public final MessageProvider get() {
            return SingletonHolder.INSTANCE.getHolder();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/crazymaple/im/core/MessageProvider$SingletonHolder;", "", "Lcom/crazymaple/im/core/MessageProvider;", "a", "Lcom/crazymaple/im/core/MessageProvider;", "getHolder", "()Lcom/crazymaple/im/core/MessageProvider;", "holder", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class SingletonHolder {

        @NotNull
        public static final SingletonHolder INSTANCE = new SingletonHolder();

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public static final MessageProvider holder = new MessageProvider();

        @NotNull
        public final MessageProvider getHolder() {
            return holder;
        }
    }

    public MessageProvider() {
        MessengerDelegate messengerDelegate = new MessengerDelegate();
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor();
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.getClass();
        CmImTokenManager cmImTokenManager = new CmImTokenManager(null, null, null, null, null, null, null, 127, null);
        AnonymousClass1 anonymousClass1 = AnonymousClass1.INSTANCE;
        this.a = messengerDelegate;
        this.b = scheduledExecutorServiceNewSingleThreadScheduledExecutor;
        this.c = cmImTokenManager;
        this.d = anonymousClass1;
        this.e = new CopyOnWriteArraySet();
        this.f = new ConcurrentHashMap();
        this.g = new AtomicBoolean(false);
        this.f780h = new AtomicBoolean(false);
        this.f781i = new Object();
        this.j = new AtomicInteger(0);
        this.k = new AtomicLong(0L);
        this.o = ConnectStatus.DISCONNECTED;
        this.u = true;
        this.x = new MainThreadCallbackDispatcher();
        messengerDelegate.setServerTimeProvider(new AnonymousClass3(cmImTokenManager));
        messengerDelegate.setReceiveListener(this);
        cmImTokenManager.setTokenUpdateListener(new Function1<CmImTokens, Unit>() { // from class: com.crazymaple.im.core.MessageProvider.4
            public final void invoke(@NotNull CmImTokens cmImTokens) {
                cmImTokens.getClass();
                MessageProvider.access$updateBusinessTokenData(MessageProvider.this, cmImTokens.accessToken);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((CmImTokens) obj);
                return Unit.a;
            }
        });
    }

    public static final String access$resolveWebSocketHost(MessageProvider messageProvider, CmImTokens cmImTokens, String str) {
        messageProvider.getClass();
        String str2 = cmImTokens.endpoint;
        if (StringsKt.V(str2)) {
            str2 = null;
        }
        return str2 == null ? str : str2;
    }

    public static final void access$updateBusinessTokenData(MessageProvider messageProvider, String str) {
        if (!messageProvider.u || StringsKt.V(str)) {
            return;
        }
        String strConnectDataJson = CmImConfig.connectDataJson(str);
        Charset charset = StandardCharsets.UTF_8;
        charset.getClass();
        byte[] bytes = strConnectDataJson.getBytes(charset);
        bytes.getClass();
        Options options = messageProvider.r;
        if (options != null) {
            options.setData(bytes);
        }
        messageProvider.a.updateConnectionData(bytes);
        ClientLogger.d("CMS_IM_LOG", "updateBusinessTokenData() latest access token applied to current connection data");
    }

    public static /* synthetic */ void connect$default(MessageProvider messageProvider, Object obj, Options options, CompletionCallback completionCallback, int i2, Object obj2) {
        if ((i2 & 2) != 0) {
            options = new Options();
        }
        if ((i2 & 4) != 0) {
            completionCallback = null;
        }
        messageProvider.connect(obj, options, completionCallback);
    }

    public static void e(MessageProvider messageProvider, Object obj) {
        Object objH;
        boolean z = messageProvider.w;
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(messageProvider.d.invoke(obj, Boolean.valueOf(z)));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = null;
        }
        if (objH == null) {
            return;
        }
        messageProvider.v = objH;
    }

    @NotNull
    public static final MessageProvider get() {
        return INSTANCE.get();
    }

    public static /* synthetic */ void initialize$default(MessageProvider messageProvider, Object obj, boolean z, int i2, Object obj2) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        messageProvider.initialize(obj, z);
    }

    public static /* synthetic */ void publish$default(MessageProvider messageProvider, String str, byte[] bArr, CompletionCallback completionCallback, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            completionCallback = null;
        }
        messageProvider.publish(str, bArr, completionCallback);
    }

    public static /* synthetic */ void publishFromSubscription$default(MessageProvider messageProvider, String str, byte[] bArr, CompletionCallback completionCallback, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            completionCallback = null;
        }
        messageProvider.publishFromSubscription(str, bArr, completionCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void refreshToken$default(MessageProvider messageProvider, Object obj, ResultCallback resultCallback, int i2, Object obj2) {
        if ((i2 & 2) != 0) {
            resultCallback = null;
        }
        messageProvider.refreshToken(obj, resultCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void requestUserToken$default(MessageProvider messageProvider, Object obj, ResultCallback resultCallback, int i2, Object obj2) {
        if ((i2 & 2) != 0) {
            resultCallback = null;
        }
        messageProvider.requestUserToken(obj, resultCallback);
    }

    public static /* synthetic */ void sendMessage$default(MessageProvider messageProvider, IMMessage iMMessage, CompletionCallback completionCallback, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            completionCallback = null;
        }
        messageProvider.sendMessage(iMMessage, completionCallback);
    }

    public static /* synthetic */ void subscribe$default(MessageProvider messageProvider, String str, SubscriptionOptions subscriptionOptions, SubscriptionEventListener subscriptionEventListener, int i2, Object obj) throws DuplicateSubscriptionException {
        if ((i2 & 2) != 0) {
            subscriptionOptions = new SubscriptionOptions();
        }
        if ((i2 & 4) != 0) {
            subscriptionEventListener = null;
        }
        messageProvider.subscribe(str, subscriptionOptions, subscriptionEventListener);
    }

    public final boolean a(final String str) {
        ConnectStatus connectStatus;
        if (this.u && this.f780h.get() && (connectStatus = this.o) != ConnectStatus.CONNECTED && connectStatus != ConnectStatus.CONNECTING) {
            this.k.set(System.currentTimeMillis());
            if (this.u) {
                Object obj = this.p;
                final String str2 = this.q;
                final Options options = this.r;
                if (obj != null && str2 != null && options != null) {
                    this.c.ensureReconnectTokens(obj, new ResultCallback<CmImTokens>() { // from class: com.crazymaple.im.core.MessageProvider$reconnectWithValidTokenOrCheck$1
                        @Override // com.crazymaple.im.callback.ResultCallback
                        public void onFail(@NotNull Throwable error) {
                            error.getClass();
                            ClientLogger.d("CMS_IM_LOG", "reconnectWithValidTokenOrCheck() onFail = " + error.getMessage());
                            MessageProvider.Companion companion = MessageProvider.INSTANCE;
                            this.a.g(1);
                        }

                        @Override // com.crazymaple.im.callback.ResultCallback
                        public void onSuccess(@NotNull CmImTokens result) {
                            result.getClass();
                            String str3 = str2;
                            MessageProvider messageProvider = this.a;
                            messageProvider.c(MessageProvider.access$resolveWebSocketHost(messageProvider, result, str3), options, result.accessToken, str);
                        }
                    });
                    return true;
                }
                b();
            }
        }
        return false;
    }

    public final void addGroupChatListener(@NotNull String conversationId, @Nullable MsgReceiveListener listener) {
        conversationId.getClass();
        addReceiveListener(IMMessage.INSTANCE.groupRouteKey(conversationId), listener);
    }

    public final void addReceiveListener(@NotNull String scopeKey, @Nullable final MsgReceiveListener listener) {
        Object objPutIfAbsent;
        scopeKey.getClass();
        if (listener == null) {
            return;
        }
        String string = StringsKt.x0(scopeKey).toString();
        if (string.length() == 0) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.f;
        Object copyOnWriteArraySet = concurrentHashMap.get(string);
        if (copyOnWriteArraySet == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(string, (copyOnWriteArraySet = new CopyOnWriteArraySet()))) != null) {
            copyOnWriteArraySet = objPutIfAbsent;
        }
        ((CopyOnWriteArraySet) copyOnWriteArraySet).add(listener);
        d(new Function0<Unit>() { // from class: com.crazymaple.im.core.MessageProvider.addReceiveListener.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m352invoke() {
                listener.onConnectStatus(this.o);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m352invoke();
                return Unit.a;
            }
        });
    }

    public final void addSingleChatListener(@NotNull String conversationId, @Nullable MsgReceiveListener listener) {
        conversationId.getClass();
        addReceiveListener(IMMessage.INSTANCE.singleRouteKey(conversationId), listener);
    }

    public final void b() {
        synchronized (this.f781i) {
            if (this.u) {
                this.a.checkIMState();
            }
        }
    }

    public final void c(String str, Options options, String str2, String str3) {
        if (!this.u) {
            ClientLogger.d("CMS_IM_LOG", "connectWithToken skipped while app is background");
            return;
        }
        ConnectStatus connectStatus = this.o;
        if ((connectStatus == ConnectStatus.CONNECTING || connectStatus == ConnectStatus.CONNECTED) && Intrinsics.b(this.s, str) && Intrinsics.b(this.t, str2)) {
            ClientLogger.d("CMS_IM_LOG", "connectWithToken skipped same active connection host=" + str);
            return;
        }
        Options options2 = new Options();
        options2.setTokenGetter(options.getB());
        options2.setUseTokenGetterForInitialConnect(options.getC());
        options2.setName(options.getD());
        options2.setVersion(options.getE());
        options2.setData(options.getF());
        options2.setHeaders(options.getHeaders());
        options2.setTimeout(options.getF771h());
        options2.setMinReconnectDelay(options.getF772i());
        options2.setMaxReconnectDelay(options.getJ());
        options2.setMaxServerPingDelay(options.getK());
        options2.setOkHttpClient(options.getL());
        options2.setProxy(options.getM());
        options2.setProxyCredentials(options.getN(), options.getO());
        options2.setDns(options.getP());
        options2.setSSLSocketFactory(options.getQ(), options.getR());
        options2.setToken("");
        options2.setTokenGetter(null);
        options2.setUseTokenGetterForInitialConnect(false);
        String strConnectDataJson = CmImConfig.connectDataJson(str2);
        Charset charset = StandardCharsets.UTF_8;
        charset.getClass();
        byte[] bytes = strConnectDataJson.getBytes(charset);
        bytes.getClass();
        options2.setData(bytes);
        synchronized (this.f781i) {
            if (this.u) {
                this.q = str;
                this.r = options2;
                this.s = str;
                this.t = str2;
                this.a.connect(str, options2, str3);
                Unit unit = Unit.a;
            }
        }
    }

    public final void clearReceiveListeners(@NotNull String scopeKey) {
        scopeKey.getClass();
        this.f.remove(StringsKt.x0(scopeKey).toString());
    }

    public final void clearScopedReceiveListeners() {
        this.f.clear();
    }

    public final void clearToken(@NotNull Object context) {
        context.getClass();
        this.c.clear(context);
    }

    public final synchronized void connect(@Nullable Object context, @NotNull final Options options, @Nullable CompletionCallback cb) {
        options.getClass();
        final MessageProvider$dispatchCompletionCallback$1 messageProvider$dispatchCompletionCallback$1 = cb == null ? null : new MessageProvider$dispatchCompletionCallback$1(this, cb);
        if (context == null) {
            if (messageProvider$dispatchCompletionCallback$1 != null) {
                messageProvider$dispatchCompletionCallback$1.onFail(new IOException("context is required to load cached websocket host"));
            }
            return;
        }
        if (!this.u) {
            if (messageProvider$dispatchCompletionCallback$1 != null) {
                messageProvider$dispatchCompletionCallback$1.onFail(new IOException("app is background"));
            }
            return;
        }
        e(this, context);
        this.f780h.set(true);
        this.g.set(true);
        h();
        this.p = context;
        this.q = null;
        this.r = options;
        this.c.ensureInitialConnectTokens(context, new ResultCallback<CmImTokens>() { // from class: com.crazymaple.im.core.MessageProvider.connect.2
            @Override // com.crazymaple.im.callback.ResultCallback
            public void onFail(@NotNull Throwable error) {
                error.getClass();
                CompletionCallback completionCallback = messageProvider$dispatchCompletionCallback$1;
                if (completionCallback != null) {
                    completionCallback.onFail(error);
                }
            }

            @Override // com.crazymaple.im.callback.ResultCallback
            public void onSuccess(@NotNull CmImTokens result) {
                result.getClass();
                String str = result.endpoint;
                boolean zV = StringsKt.V(str);
                CompletionCallback completionCallback = messageProvider$dispatchCompletionCallback$1;
                if (zV) {
                    if (completionCallback != null) {
                        completionCallback.onFail(new IOException("missing websocket host in cached token endpoint"));
                    }
                } else {
                    this.c(str, options, result.accessToken, "cold_start");
                    if (completionCallback != null) {
                        completionCallback.onSuccess();
                    }
                }
            }
        });
    }

    @NotNull
    /* JADX INFO: renamed from: currentStatus, reason: from getter */
    public final ConnectStatus getO() {
        return this.o;
    }

    public final void d(Function0 function0) {
        try {
            this.x.dispatch(new oc(24, function0));
        } catch (Throwable th) {
            ClientLogger.d("CMS_IM_LOG", "callback dispatcher failed: " + th.getMessage());
        }
    }

    public final synchronized void disconnect() {
        stopCheckIMState();
        this.f780h.set(false);
        this.k.set(0L);
        h();
        this.p = null;
        this.s = null;
        this.t = null;
        this.c.stopAutoRefresh();
        this.a.disconnect();
        this.o = ConnectStatus.DISCONNECTED;
    }

    @Nullable
    public final Long estimatedServerNowMillis$module_im_release() {
        return this.c.estimatedServerNowMillis$module_im_release();
    }

    public final void f() {
        ScheduledFuture scheduledFuture = this.n;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.n = null;
        AtomicInteger atomicInteger = this.j;
        int i2 = atomicInteger.get() + 1;
        if (i2 > 4) {
            ClientLogger.d("CMS_IM_LOG", "business token reconnect stopped after consecutiveDisconnects=" + i2);
            onConnectStatus(ConnectStatus.FAILED);
            return;
        }
        if (i2 == 1) {
            atomicInteger.set(i2);
            g(i2);
            return;
        }
        ScheduledFuture scheduledFuture2 = this.m;
        if (scheduledFuture2 == null || scheduledFuture2.isDone() || scheduledFuture2.isCancelled()) {
            this.m = this.b.schedule(new s20(this, i2, 15), 5L, TimeUnit.SECONDS);
        } else {
            ClientLogger.d("CMS_IM_LOG", "business token reconnect already scheduled, skip duplicate attempt=" + i2);
        }
    }

    public final void g(final int i2) {
        if (!this.u) {
            ClientLogger.d("CMS_IM_LOG", "requestUserTokenAndReconnectWithRetry skipped while app is background");
            return;
        }
        Object obj = this.p;
        final String str = this.q;
        final Options options = this.r;
        if (obj == null || str == null || options == null) {
            b();
            return;
        }
        ClientLogger.d("CMS_IM_LOG", "requestUserToken before source=MessageProvider.requestUserTokenAndReconnectWithRetry attempt=" + i2 + ", host=" + str);
        this.c.requestUserToken(obj, new ResultCallback<CmImTokens>() { // from class: com.crazymaple.im.core.MessageProvider$requestUserTokenAndReconnectWithRetry$1
            @Override // com.crazymaple.im.callback.ResultCallback
            public void onFail(@NotNull Throwable error) {
                error.getClass();
                ClientLogger.d("CMS_IM_LOG", "requestUserTokenAndReconnectWithRetry() attempt=" + i2 + " onFail = " + error.getMessage());
                this.a.onConnectStatus(ConnectStatus.FAILED);
            }

            @Override // com.crazymaple.im.callback.ResultCallback
            public void onSuccess(@NotNull CmImTokens result) {
                result.getClass();
                String str2 = str;
                MessageProvider messageProvider = this.a;
                messageProvider.c(MessageProvider.access$resolveWebSocketHost(messageProvider, result, str2), options, result.accessToken, "reconnect");
            }
        });
    }

    public final void h() {
        this.j.set(0);
        ScheduledFuture scheduledFuture = this.m;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.m = null;
        ScheduledFuture scheduledFuture2 = this.n;
        if (scheduledFuture2 != null) {
            scheduledFuture2.cancel(false);
        }
        this.n = null;
    }

    public final void history(@NotNull String channel, @NotNull HistoryOptions options, @NotNull ResultCallback<HistoryResult> cb) {
        channel.getClass();
        options.getClass();
        cb.getClass();
        this.a.history(channel, options, new MessageProvider$dispatchResultCallback$1(cb, this));
    }

    public final LinkedHashSet i() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.addAll(this.e);
        Collection collectionValues = this.f.values();
        collectionValues.getClass();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            linkedHashSet.addAll((CopyOnWriteArraySet) it.next());
        }
        return linkedHashSet;
    }

    public final void initialize(@NotNull Object obj) {
        obj.getClass();
        initialize$default(this, obj, false, 2, null);
    }

    public final boolean isIMConnectSuccess() {
        return this.a.isIMConnectSuccess();
    }

    @Override // com.crazymaple.im.core.MsgReceiveListener
    public void onAppBackground() {
        try {
            this.c.onAppBackground(new Function0<Unit>() { // from class: com.crazymaple.im.core.MessageProvider.onAppBackground.1
                {
                    super(0);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m364invoke() {
                    MessageProvider.this.u = false;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m364invoke();
                    return Unit.a;
                }
            });
            h();
            synchronized (this.f781i) {
                this.a.close("app background");
                this.o = ConnectStatus.CLOSED;
                Unit unit = Unit.a;
            }
            e.g();
            for (final MsgReceiveListener msgReceiveListener : i()) {
                d(new Function0<Unit>() { // from class: com.crazymaple.im.core.MessageProvider$onAppBackground$3$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m365invoke();
                        return Unit.a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m365invoke() {
                        msgReceiveListener.onAppBackground();
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.crazymaple.im.core.MsgReceiveListener
    public void onAppForeground() {
        EventTrackingClient eventTrackingClient;
        Unit unit;
        Object obj;
        this.u = true;
        e.f.set(true);
        synchronized (e.a) {
            eventTrackingClient = e.c;
            unit = null;
            if (eventTrackingClient == null) {
                eventTrackingClient = null;
            }
        }
        try {
            px8 px8Var = Result.Companion;
            if (eventTrackingClient != null) {
                eventTrackingClient.resumeAutoFlush();
                unit = Unit.a;
            }
            Result.m806constructorimpl(unit);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
        Object obj2 = this.p;
        if (obj2 != null) {
            this.c.logForegroundTokenState(obj2);
        }
        this.c.onAppForegroundStarted();
        if (!a("foreground") && (obj = this.p) != null) {
            this.c.onAppForeground(obj);
        }
        for (final MsgReceiveListener msgReceiveListener : i()) {
            d(new Function0<Unit>() { // from class: com.crazymaple.im.core.MessageProvider$onAppForeground$3$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m366invoke();
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m366invoke() {
                    msgReceiveListener.onAppForeground();
                }
            });
        }
    }

    @Override // com.crazymaple.im.core.MsgReceiveListener
    public void onConnectStatus(@NotNull final ConnectStatus connectStatus) {
        connectStatus.getClass();
        if (!this.u && (connectStatus == ConnectStatus.CONNECTING || connectStatus == ConnectStatus.CONNECTED)) {
            ClientLogger.d("CMS_IM_LOG", "onConnectStatus skipped late background status=" + connectStatus);
            return;
        }
        this.o = connectStatus;
        if (connectStatus == ConnectStatus.CONNECTED) {
            ScheduledFuture scheduledFuture = this.n;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            this.n = null;
            this.n = this.b.schedule(new hj6(this, 0), 5L, TimeUnit.SECONDS);
        }
        for (final MsgReceiveListener msgReceiveListener : i()) {
            d(new Function0<Unit>() { // from class: com.crazymaple.im.core.MessageProvider$onConnectStatus$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m367invoke() {
                    msgReceiveListener.onConnectStatus(connectStatus);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m367invoke();
                    return Unit.a;
                }
            });
        }
    }

    @Override // com.crazymaple.im.core.MsgReceiveListener
    public void onDisconnected(int code, @NotNull String reason) {
        Object obj;
        reason.getClass();
        if (!this.u) {
            if ((code == 3500 || code == 3502 || (4500 <= code && code < 4601)) && (obj = this.p) != null) {
                this.c.invalidateCachedTokens(obj);
            }
            ClientLogger.d("CMS_IM_LOG", "onDisconnected reconnect skipped while app is background code=" + code);
            return;
        }
        if (code == 3500) {
            ClientLogger.d("CMS_IM_LOG", "onDisconnected code=3500, refresh access token then reconnect. reason=".concat(reason));
            Object obj2 = this.p;
            final String str = this.q;
            final Options options = this.r;
            if (obj2 == null || str == null || options == null) {
                b();
                return;
            } else {
                this.c.refreshToken(obj2, new ResultCallback<CmImTokens>() { // from class: com.crazymaple.im.core.MessageProvider$reconnectWithRefreshedAccessToken$1
                    @Override // com.crazymaple.im.callback.ResultCallback
                    public void onFail(@NotNull Throwable error) {
                        error.getClass();
                        ClientLogger.d("CMS_IM_LOG", "reconnectWithRefreshedAccessToken() onFail = " + error.getMessage());
                        this.a.onConnectStatus(ConnectStatus.FAILED);
                    }

                    @Override // com.crazymaple.im.callback.ResultCallback
                    public void onSuccess(@NotNull CmImTokens result) {
                        result.getClass();
                        String str2 = str;
                        MessageProvider messageProvider = this.a;
                        messageProvider.c(MessageProvider.access$resolveWebSocketHost(messageProvider, result, str2), options, result.accessToken, "reconnect");
                    }
                });
                return;
            }
        }
        if (code == 3502) {
            ClientLogger.d("CMS_IM_LOG", "onDisconnected code=" + code + ", request user token then reconnect. reason=" + reason);
            f();
            return;
        }
        if (4500 > code || code >= 4601) {
            return;
        }
        ClientLogger.d("CMS_IM_LOG", "onDisconnected code=" + code + ", request user token then reconnect. reason=" + reason);
        Object obj3 = this.p;
        if (obj3 != null) {
            this.c.invalidateCachedTokens(obj3);
        }
        f();
    }

    public final void onNetworkAvailable() {
        if (!this.u) {
            ClientLogger.d("CMS_IM_LOG", "onNetworkAvailable skipped while app is background");
            return;
        }
        this.c.onNetworkAvailable();
        this.a.onNetworkAvailable();
        a("reconnect");
    }

    @Override // com.crazymaple.im.core.MsgReceiveListener
    public void onReceiveACK(@NotNull final String requestId, @NotNull final String messageId) {
        requestId.getClass();
        messageId.getClass();
        for (final MsgReceiveListener msgReceiveListener : this.e) {
            d(new Function0<Unit>() { // from class: com.crazymaple.im.core.MessageProvider$onReceiveACK$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m368invoke() {
                    msgReceiveListener.onReceiveACK(requestId, messageId);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m368invoke();
                    return Unit.a;
                }
            });
        }
    }

    @Override // com.crazymaple.im.core.MsgReceiveListener
    public void onReceiveMessage(@NotNull final Object messageInfo) {
        messageInfo.getClass();
        IMMessage iMMessage = messageInfo instanceof IMMessage ? (IMMessage) messageInfo : null;
        CopyOnWriteArraySet<MsgReceiveListener> copyOnWriteArraySet = this.e;
        if (iMMessage == null) {
            for (final MsgReceiveListener msgReceiveListener : copyOnWriteArraySet) {
                d(new Function0<Unit>() { // from class: com.crazymaple.im.core.MessageProvider$dispatchGlobalMessage$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m359invoke() {
                        msgReceiveListener.onReceiveMessage(messageInfo);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m359invoke();
                        return Unit.a;
                    }
                });
            }
            return;
        }
        String strRouteKey = iMMessage.routeKey();
        if (iMMessage.getType() == IMMessageType.NOTIFICATION) {
            for (final MsgReceiveListener msgReceiveListener2 : i()) {
                d(new Function0<Unit>() { // from class: com.crazymaple.im.core.MessageProvider$dispatchAllNotificationMessage$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m356invoke() {
                        msgReceiveListener2.onReceiveNotificationMessage(messageInfo);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m356invoke();
                        return Unit.a;
                    }
                });
            }
            return;
        }
        IMMessageType type = iMMessage.getType();
        IMMessageType iMMessageType = IMMessageType.ACK;
        ConcurrentHashMap concurrentHashMap = this.f;
        if (type != iMMessageType) {
            if (Intrinsics.b(strRouteKey, IMMessage.ROUTE_GLOBAL)) {
                for (final MsgReceiveListener msgReceiveListener3 : copyOnWriteArraySet) {
                    d(new Function0<Unit>() { // from class: com.crazymaple.im.core.MessageProvider$dispatchGlobalMessage$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m359invoke() {
                            msgReceiveListener3.onReceiveMessage(messageInfo);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m359invoke();
                            return Unit.a;
                        }
                    });
                }
                return;
            }
            CopyOnWriteArraySet<MsgReceiveListener> copyOnWriteArraySet2 = (CopyOnWriteArraySet) concurrentHashMap.get(strRouteKey);
            if (copyOnWriteArraySet2 != null) {
                for (final MsgReceiveListener msgReceiveListener4 : copyOnWriteArraySet2) {
                    d(new Function0<Unit>() { // from class: com.crazymaple.im.core.MessageProvider$onReceiveMessage$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                        public final void m369invoke() {
                            msgReceiveListener4.onReceiveMessage(messageInfo);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Object invoke() {
                            m369invoke();
                            return Unit.a;
                        }
                    });
                }
                return;
            }
            return;
        }
        final String requestId = iMMessage.getRequestId();
        if (requestId == null) {
            requestId = "";
        }
        final String msg_id = iMMessage.getMsg_id();
        if (msg_id == null) {
            msg_id = "";
        }
        if (StringsKt.V(requestId)) {
            return;
        }
        String conversationId = iMMessage.getConversationId();
        String str = conversationId != null ? conversationId : "";
        if (StringsKt.V(str)) {
            for (final MsgReceiveListener msgReceiveListener5 : copyOnWriteArraySet) {
                d(new Function0<Unit>() { // from class: com.crazymaple.im.core.MessageProvider$dispatchAckMessage$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m353invoke() {
                        msgReceiveListener5.onReceiveNotificationACK(requestId, msg_id);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m353invoke();
                        return Unit.a;
                    }
                });
            }
            return;
        }
        CopyOnWriteArraySet<MsgReceiveListener> copyOnWriteArraySet3 = (CopyOnWriteArraySet) concurrentHashMap.get(IMMessage.INSTANCE.singleRouteKey(str));
        if (copyOnWriteArraySet3 != null) {
            for (final MsgReceiveListener msgReceiveListener6 : copyOnWriteArraySet3) {
                d(new Function0<Unit>() { // from class: com.crazymaple.im.core.MessageProvider$dispatchAckMessage$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m354invoke() {
                        msgReceiveListener6.onReceiveACK(requestId, msg_id);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m354invoke();
                        return Unit.a;
                    }
                });
            }
        }
    }

    @Override // com.crazymaple.im.core.MsgReceiveListener
    public void onReceiveNotificationACK(@NotNull final String requestId, @NotNull final String messageId) {
        requestId.getClass();
        messageId.getClass();
        for (final MsgReceiveListener msgReceiveListener : this.e) {
            d(new Function0<Unit>() { // from class: com.crazymaple.im.core.MessageProvider$onReceiveNotificationACK$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m370invoke() {
                    msgReceiveListener.onReceiveNotificationACK(requestId, messageId);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m370invoke();
                    return Unit.a;
                }
            });
        }
    }

    @Override // com.crazymaple.im.core.MsgReceiveListener
    public void onReceiveNotificationMessage(@NotNull final Object messageInfo) {
        messageInfo.getClass();
        for (final MsgReceiveListener msgReceiveListener : i()) {
            d(new Function0<Unit>() { // from class: com.crazymaple.im.core.MessageProvider$onReceiveNotificationMessage$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m371invoke() {
                    msgReceiveListener.onReceiveNotificationMessage(messageInfo);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m371invoke();
                    return Unit.a;
                }
            });
        }
    }

    public final void onScreenOn() {
        if (this.u) {
            a("reconnect");
        } else {
            ClientLogger.d("CMS_IM_LOG", "onScreenOn skipped while app is background");
        }
    }

    public final void presenceStats(@NotNull String channel, @NotNull ResultCallback<PresenceStatsResult> cb) {
        channel.getClass();
        cb.getClass();
        this.a.presenceStats(channel, new MessageProvider$dispatchResultCallback$1(cb, this));
    }

    public final void publish(@NotNull String channel, @NotNull String text, @Nullable CompletionCallback cb) {
        channel.getClass();
        text.getClass();
        Charset charset = StandardCharsets.UTF_8;
        charset.getClass();
        byte[] bytes = text.getBytes(charset);
        bytes.getClass();
        publish(channel, bytes, cb);
    }

    public final void publishFromSubscription(@NotNull String channel, @NotNull String text, @Nullable CompletionCallback cb) {
        channel.getClass();
        text.getClass();
        Charset charset = StandardCharsets.UTF_8;
        charset.getClass();
        byte[] bytes = text.getBytes(charset);
        bytes.getClass();
        publishFromSubscription(channel, bytes, cb);
    }

    public final void refreshToken(@NotNull Object context, @Nullable ResultCallback<CmImTokens> cb) {
        context.getClass();
        e(this, context);
        this.c.refreshToken(context, new MessageProvider$tokenCallback$1(cb, this));
    }

    public final void removeGroupChatListener(@NotNull String conversationId, @Nullable MsgReceiveListener listener) {
        conversationId.getClass();
        removeReceiveListener(IMMessage.INSTANCE.groupRouteKey(conversationId), listener);
    }

    public final void removeReceiveListener(@Nullable MsgReceiveListener listener) {
        if (listener == null) {
            return;
        }
        this.e.remove(listener);
        ConcurrentHashMap concurrentHashMap = this.f;
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            String str = (String) entry.getKey();
            CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) entry.getValue();
            copyOnWriteArraySet.remove(listener);
            if (copyOnWriteArraySet.isEmpty()) {
                concurrentHashMap.remove(str, copyOnWriteArraySet);
            }
        }
    }

    public final void removeSingleChatListener(@NotNull String conversationId, @Nullable MsgReceiveListener listener) {
        conversationId.getClass();
        removeReceiveListener(IMMessage.INSTANCE.singleRouteKey(conversationId), listener);
    }

    public final void removeSubscription(@NotNull String channel) {
        channel.getClass();
        this.a.removeSubscription(channel);
    }

    public final void requestUserToken(@NotNull Object context, @Nullable ResultCallback<CmImTokens> cb) {
        context.getClass();
        this.p = context;
        e(this, context);
        ClientLogger.d("CMS_IM_LOG", "requestUserToken before source=MessageProvider.requestUserToken");
        this.c.requestUserToken(context, new MessageProvider$tokenCallback$1(cb, this));
    }

    public final void sendMessage(@NotNull IMMessage message, @Nullable CompletionCallback cb) {
        message.getClass();
        this.a.sendMessage(message, cb == null ? null : new MessageProvider$dispatchCompletionCallback$1(this, cb));
    }

    public final void setCallbackDispatcher(@Nullable CallbackDispatcher dispatcher) {
        if (dispatcher == null) {
            dispatcher = new MainThreadCallbackDispatcher();
        }
        this.x = dispatcher;
    }

    @ff2
    public final void startCheckIMState() {
        if (this.g.compareAndSet(false, true)) {
            this.l = this.b.scheduleWithFixedDelay(new hj6(this, 1), 0L, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS, TimeUnit.MILLISECONDS);
        }
    }

    public final void stopCheckIMState() {
        this.g.set(false);
        ScheduledFuture scheduledFuture = this.l;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        this.l = null;
    }

    public final void subscribe(@NotNull String str, @NotNull SubscriptionOptions subscriptionOptions) throws DuplicateSubscriptionException {
        str.getClass();
        subscriptionOptions.getClass();
        subscribe$default(this, str, subscriptionOptions, null, 4, null);
    }

    public final void unsubscribe(@NotNull String channel) {
        channel.getClass();
        this.a.unsubscribe(channel);
    }

    public static /* synthetic */ void publish$default(MessageProvider messageProvider, String str, String str2, CompletionCallback completionCallback, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            completionCallback = null;
        }
        messageProvider.publish(str, str2, completionCallback);
    }

    public static /* synthetic */ void publishFromSubscription$default(MessageProvider messageProvider, String str, String str2, CompletionCallback completionCallback, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            completionCallback = null;
        }
        messageProvider.publishFromSubscription(str, str2, completionCallback);
    }

    public static /* synthetic */ void sendMessage$default(MessageProvider messageProvider, IMMessage iMMessage, SendResult sendResult, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            sendResult = null;
        }
        messageProvider.sendMessage(iMMessage, sendResult);
    }

    /* JADX INFO: renamed from: com.crazymaple.im.core.MessageProvider$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function2<Object, Boolean, Object> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(2, MessageProviderKt.class, "initializeCmImTracking", "initializeCmImTracking(Ljava/lang/Object;Z)Ljava/lang/Object;", 1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(obj, ((Boolean) obj2).booleanValue());
        }

        @Nullable
        public final Object invoke(@NotNull Object obj, boolean z) {
            obj.getClass();
            return MessageProviderKt.access$initializeCmImTracking(obj, z);
        }
    }

    /* JADX INFO: renamed from: com.crazymaple.im.core.MessageProvider$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function2<Object, Boolean, Object> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(2, MessageProviderKt.class, "initializeCmImTracking", "initializeCmImTracking(Ljava/lang/Object;Z)Ljava/lang/Object;", 1);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(obj, ((Boolean) obj2).booleanValue());
        }

        @Nullable
        public final Object invoke(@NotNull Object obj, boolean z) {
            obj.getClass();
            return MessageProviderKt.access$initializeCmImTracking(obj, z);
        }
    }

    public final void initialize(@NotNull Object context, boolean loggingEnabled) {
        context.getClass();
        this.w = loggingEnabled;
        e(this, context);
    }

    public final void subscribe(@NotNull String str) throws DuplicateSubscriptionException {
        str.getClass();
        subscribe$default(this, str, null, null, 6, null);
    }

    public final void clearReceiveListeners() {
        this.e.clear();
    }

    public final void refreshToken(@NotNull Object obj) {
        obj.getClass();
        refreshToken$default(this, obj, null, 2, null);
    }

    public final void subscribe(@NotNull String channel, @NotNull SubscriptionOptions options, @Nullable SubscriptionEventListener listener) throws DuplicateSubscriptionException {
        channel.getClass();
        options.getClass();
        this.a.subscribe(channel, options, listener);
    }

    public static /* synthetic */ void connect$default(MessageProvider messageProvider, String str, Options options, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            options = new Options();
        }
        messageProvider.connect(str, options);
    }

    public final void sendMessage(@NotNull String text) {
        text.getClass();
        this.a.sendMessage(text);
    }

    public final void sendMessage(@NotNull IMMessage iMMessage) {
        iMMessage.getClass();
        sendMessage$default(this, iMMessage, (CompletionCallback) null, 2, (Object) null);
    }

    public final void sendMessage(@NotNull IMMessage imMessage, @Nullable final SendResult sendResult) {
        imMessage.getClass();
        this.a.sendMessage(imMessage, sendResult == null ? null : new SendResult() { // from class: com.crazymaple.im.core.MessageProvider$dispatchSendResult$1
            @Override // com.crazymaple.im.core.SendResult
            public void onFailed(@NotNull final String result) {
                result.getClass();
                final SendResult sendResult2 = sendResult;
                this.a.d(new Function0<Unit>() { // from class: com.crazymaple.im.core.MessageProvider$dispatchSendResult$1$onFailed$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m362invoke() {
                        sendResult2.onFailed(result);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m362invoke();
                        return Unit.a;
                    }
                });
            }

            @Override // com.crazymaple.im.core.SendResult
            public void onSuccess(@NotNull final String result) {
                result.getClass();
                final SendResult sendResult2 = sendResult;
                this.a.d(new Function0<Unit>() { // from class: com.crazymaple.im.core.MessageProvider$dispatchSendResult$1$onSuccess$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m363invoke() {
                        sendResult2.onSuccess(result);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m363invoke();
                        return Unit.a;
                    }
                });
            }
        });
    }

    public final void publish(@NotNull String str, @NotNull byte[] bArr) {
        str.getClass();
        bArr.getClass();
        publish$default(this, str, bArr, (CompletionCallback) null, 4, (Object) null);
    }

    public final void publishFromSubscription(@NotNull String str, @NotNull byte[] bArr) {
        str.getClass();
        bArr.getClass();
        publishFromSubscription$default(this, str, bArr, (CompletionCallback) null, 4, (Object) null);
    }

    public final void publish(@NotNull String str, @NotNull String str2) {
        str.getClass();
        str2.getClass();
        publish$default(this, str, str2, (CompletionCallback) null, 4, (Object) null);
    }

    public final void publishFromSubscription(@NotNull String str, @NotNull String str2) {
        str.getClass();
        str2.getClass();
        publishFromSubscription$default(this, str, str2, (CompletionCallback) null, 4, (Object) null);
    }

    public final void publish(@NotNull String channel, @NotNull byte[] data, @Nullable CompletionCallback cb) {
        channel.getClass();
        data.getClass();
        this.a.publish(channel, data, cb == null ? null : new MessageProvider$dispatchCompletionCallback$1(this, cb));
    }

    public final void publishFromSubscription(@NotNull String channel, @NotNull byte[] data, @Nullable CompletionCallback cb) {
        channel.getClass();
        data.getClass();
        this.a.publishFromSubscription(channel, data, cb == null ? null : new MessageProvider$dispatchCompletionCallback$1(this, cb));
    }

    public final void requestUserToken(@NotNull Object obj) {
        obj.getClass();
        requestUserToken$default(this, obj, null, 2, null);
    }

    public final synchronized void disconnect(@Nullable Object context) {
        disconnect();
    }

    public final void addReceiveListener(@Nullable final MsgReceiveListener listener) {
        if (listener == null) {
            return;
        }
        this.e.add(listener);
        d(new Function0<Unit>() { // from class: com.crazymaple.im.core.MessageProvider.addReceiveListener.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m351invoke() {
                listener.onConnectStatus(this.o);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m351invoke();
                return Unit.a;
            }
        });
    }

    public final void removeReceiveListener(@NotNull String scopeKey, @Nullable MsgReceiveListener listener) {
        scopeKey.getClass();
        if (listener == null) {
            return;
        }
        String string = StringsKt.x0(scopeKey).toString();
        ConcurrentHashMap concurrentHashMap = this.f;
        CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) concurrentHashMap.get(string);
        if (copyOnWriteArraySet == null) {
            return;
        }
        copyOnWriteArraySet.remove(listener);
        if (copyOnWriteArraySet.isEmpty()) {
            concurrentHashMap.remove(string, copyOnWriteArraySet);
        }
    }

    public final void connect(@Nullable Object obj, @NotNull Options options) {
        options.getClass();
        connect$default(this, obj, options, null, 4, null);
    }

    public final void connect(@NotNull String str) {
        str.getClass();
        connect$default(this, str, null, 2, null);
    }

    public final synchronized void connect(@NotNull String webSocketHost, @NotNull Options options) {
        webSocketHost.getClass();
        options.getClass();
        if (!this.u) {
            ClientLogger.d("CMS_IM_LOG", "host-only connect skipped while app is background");
            return;
        }
        Object obj = this.v;
        if (obj != null) {
            e(this, obj);
        }
        this.f780h.set(true);
        this.g.set(true);
        h();
        this.q = webSocketHost;
        this.r = options;
        this.s = webSocketHost;
        this.t = null;
        synchronized (this.f781i) {
            if (this.u) {
                this.a.connect(webSocketHost, options);
                Unit unit = Unit.a;
            }
        }
    }

    public final void connect(@Nullable Object obj) {
        connect$default(this, obj, null, null, 6, null);
    }
}
