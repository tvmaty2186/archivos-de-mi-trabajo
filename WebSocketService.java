package com.crazymaple.im.service;

import com.appsflyer.AppsFlyerProperties;
import com.cms.ad.sdk.api.Const;
import com.crazymaple.im.ack.CmImPublicationAck;
import com.crazymaple.im.callback.CompletionCallback;
import com.crazymaple.im.callback.ResultCallback;
import com.crazymaple.im.client.ClientLogger;
import com.crazymaple.im.client.Options;
import com.crazymaple.im.core.ConnectStatus;
import com.crazymaple.im.core.IMMessage;
import com.crazymaple.im.core.IMMessageType;
import com.crazymaple.im.exception.DuplicateSubscriptionException;
import com.crazymaple.im.model.HistoryOptions;
import com.crazymaple.im.model.HistoryResult;
import com.crazymaple.im.model.PresenceStatsResult;
import com.crazymaple.im.subscription.SubscriptionEventListener;
import com.crazymaple.im.subscription.SubscriptionOptions;
import com.crazymaple.im.tracking.f;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.unity3d.services.core.di.ServiceProvider;
import defpackage.do3;
import defpackage.y02;
import defpackage.zo;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 Z2\u00020\u0001:\u0002Z[B-\b\u0000\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ=\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u001c\b\u0002\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000fj\u0004\u0018\u0001`\u0012¢\u0006\u0004\b\u0014\u0010\u0015JG\u0010\u0019\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u000b2\u001c\b\u0002\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000fj\u0004\u0018\u0001`\u0012H\u0000¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0011¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\u0011¢\u0006\u0004\b\u001c\u0010\u001bJ\r\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\u0010¢\u0006\u0004\b \u0010!J)\u0010%\u001a\u00020\u00112\u001a\u0010$\u001a\u0016\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000fj\u0004\u0018\u0001`#¢\u0006\u0004\b%\u0010&J)\u0010)\u001a\u00020\u00112\u001a\u0010(\u001a\u0016\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000fj\u0004\u0018\u0001`'¢\u0006\u0004\b)\u0010&J)\u0010*\u001a\u00020\u00112\u001a\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000fj\u0004\u0018\u0001`\u0012¢\u0006\u0004\b*\u0010&J/\u0010/\u001a\u00020\u00112 \u0010.\u001a\u001c\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0011\u0018\u00010+j\u0004\u0018\u0001`-¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\u0011¢\u0006\u0004\b1\u0010\u001bJ!\u00105\u001a\u00020\u00112\u0010\u00102\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006H\u0000¢\u0006\u0004\b3\u00104J!\u00109\u001a\u00020\u00112\u0006\u00106\u001a\u00020\u000b2\n\b\u0002\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b9\u0010:J!\u00109\u001a\u00020\u00112\u0006\u0010;\u001a\u00020\"2\n\b\u0002\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b9\u0010<J)\u0010@\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u000b2\u0006\u0010?\u001a\u00020>2\n\b\u0002\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\b@\u0010AJ!\u0010C\u001a\u00020\u00112\u0006\u0010B\u001a\u00020\u000b2\n\b\u0002\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\bC\u0010:J\u0015\u0010D\u001a\u00020\u00112\u0006\u0010?\u001a\u00020>¢\u0006\u0004\bD\u0010EJ+\u0010I\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020F2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010G¢\u0006\u0004\bI\u0010JJ\u0015\u0010K\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u000b¢\u0006\u0004\bK\u0010LJ\u0015\u0010M\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u000b¢\u0006\u0004\bM\u0010LJ)\u0010N\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u000b2\u0006\u0010?\u001a\u00020>2\n\b\u0002\u00108\u001a\u0004\u0018\u000107¢\u0006\u0004\bN\u0010AJ#\u0010Q\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u000b2\f\u00108\u001a\b\u0012\u0004\u0012\u00020P0O¢\u0006\u0004\bQ\u0010RJ+\u0010U\u001a\u00020\u00112\u0006\u0010=\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020S2\f\u00108\u001a\b\u0012\u0004\u0012\u00020T0O¢\u0006\u0004\bU\u0010VJ\r\u0010W\u001a\u00020\u0011¢\u0006\u0004\bW\u0010\u001bJ\u0019\u0010Y\u001a\u00020\u00112\n\b\u0002\u0010X\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\bY\u0010L¨\u0006\\"}, d2 = {"Lcom/crazymaple/im/service/WebSocketService;", "", "Lcom/crazymaple/im/service/ManagedClientFactory;", "clientFactory", "Ljava/util/concurrent/ScheduledExecutorService;", "scheduler", "Lkotlin/Function0;", "", "currentTimeMillis", "<init>", "(Lcom/crazymaple/im/service/ManagedClientFactory;Ljava/util/concurrent/ScheduledExecutorService;Lkotlin/jvm/functions/Function0;)V", "", "webSocketHost", "Lcom/crazymaple/im/client/Options;", "options", "Lkotlin/Function1;", "Lcom/crazymaple/im/core/ConnectStatus;", "", "Lcom/crazymaple/im/service/OnConnectStatus;", "onConnectStatus", "connectWebSocket", "(Ljava/lang/String;Lcom/crazymaple/im/client/Options;Lkotlin/jvm/functions/Function1;)V", "trigger", "connectWebSocketWithTrigger$module_im_release", "(Ljava/lang/String;Lcom/crazymaple/im/client/Options;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "connectWebSocketWithTrigger", "reconnect", "()V", "onNetworkAvailable", "", "isSocketConnect", "()Z", "currentStatus", "()Lcom/crazymaple/im/core/ConnectStatus;", "Lcom/crazymaple/im/core/IMMessage;", "Lcom/crazymaple/im/service/OnReceiveMsg;", "onReceiveMsg", "setReceiveMsgEvent", "(Lkotlin/jvm/functions/Function1;)V", "Lcom/crazymaple/im/service/OnRawReceiveMsg;", "onRawReceiveMsg", "setRawReceiveMsgEvent", "setConnectStatusEvent", "Lkotlin/Function2;", "", "Lcom/crazymaple/im/service/OnDisconnectEvent;", "onDisconnectEvent", "setDisconnectEvent", "(Lkotlin/jvm/functions/Function2;)V", "clearListeners", "provider", "setServerTimeProvider$module_im_release", "(Lkotlin/jvm/functions/Function0;)V", "setServerTimeProvider", "text", "Lcom/crazymaple/im/callback/CompletionCallback;", "cb", "sendMessage", "(Ljava/lang/String;Lcom/crazymaple/im/callback/CompletionCallback;)V", "message", "(Lcom/crazymaple/im/core/IMMessage;Lcom/crazymaple/im/callback/CompletionCallback;)V", AppsFlyerProperties.CHANNEL, "", "data", "publish", "(Ljava/lang/String;[BLcom/crazymaple/im/callback/CompletionCallback;)V", BidResponsed.KEY_TOKEN, "refreshConnectionToken", "updateConnectionData", "([B)V", "Lcom/crazymaple/im/subscription/SubscriptionOptions;", "Lcom/crazymaple/im/subscription/SubscriptionEventListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "subscribe", "(Ljava/lang/String;Lcom/crazymaple/im/subscription/SubscriptionOptions;Lcom/crazymaple/im/subscription/SubscriptionEventListener;)V", "unsubscribe", "(Ljava/lang/String;)V", "removeSubscription", "publishFromSubscription", "Lcom/crazymaple/im/callback/ResultCallback;", "Lcom/crazymaple/im/model/PresenceStatsResult;", "presenceStats", "(Ljava/lang/String;Lcom/crazymaple/im/callback/ResultCallback;)V", "Lcom/crazymaple/im/model/HistoryOptions;", "Lcom/crazymaple/im/model/HistoryResult;", "history", "(Ljava/lang/String;Lcom/crazymaple/im/model/HistoryOptions;Lcom/crazymaple/im/callback/ResultCallback;)V", "cancel", "reason", "close", "Companion", "PendingMessage", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class WebSocketService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public final ManagedClientFactory a;
    public final ScheduledExecutorService b;
    public final Function0 c;
    public final ConcurrentLinkedQueue d;
    public final ConcurrentHashMap e;
    public ManagedClient f;
    public String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Options f784h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Function1 f785i;
    public Function1 j;
    public Function1 k;
    public Function2 l;
    public volatile Function0 m;
    public ConnectStatus n;
    public long o;

    /* JADX INFO: renamed from: com.crazymaple.im.service.WebSocketService$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(0, System.class, "currentTimeMillis", "currentTimeMillis()J", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Long invoke() {
            return Long.valueOf(System.currentTimeMillis());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/crazymaple/im/service/WebSocketService$Companion;", "", "", "SEND_MESSAGE_TIMEOUT_MS", "J", "UNKNOWN_E2E_MS", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ConnectStatus.values().length];
            try {
                iArr[ConnectStatus.DISCONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ConnectStatus.FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ConnectStatus.CONNECTING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ConnectStatus.CONNECTED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ConnectStatus.CLOSED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public WebSocketService(@NotNull ManagedClientFactory managedClientFactory, @NotNull ScheduledExecutorService scheduledExecutorService, @NotNull Function0<Long> function0) {
        managedClientFactory.getClass();
        scheduledExecutorService.getClass();
        function0.getClass();
        this.a = managedClientFactory;
        this.b = scheduledExecutorService;
        this.c = function0;
        this.d = new ConcurrentLinkedQueue();
        this.e = new ConcurrentHashMap();
        this.f784h = new Options();
        this.n = ConnectStatus.DISCONNECTED;
    }

    public static final void access$dispatchReceivedMessage(WebSocketService webSocketService, IMMessage iMMessage, Long l, long j) {
        String string;
        webSocketService.getClass();
        String str = null;
        if (iMMessage.getNeedAck() == 1 && iMMessage.getType() != IMMessageType.ACK) {
            String msgId = iMMessage.getMsgId();
            final String string2 = msgId != null ? StringsKt.x0(msgId).toString() : null;
            if (string2 == null) {
                string2 = "";
            }
            if (string2.length() == 0) {
                ClientLogger.d("CMS_IM_LOG", "skip auto ACK: msg_id is empty");
            } else {
                byte[] bytes = CmImPublicationAck.buildAckPayload(string2, do3.d(), webSocketService.a()).getBytes(Charsets.UTF_8);
                bytes.getClass();
                String channel = iMMessage.getChannel();
                String string3 = channel != null ? StringsKt.x0(channel).toString() : null;
                if (string3 == null || string3.length() == 0) {
                    ManagedClient managedClient = webSocketService.f;
                    if (managedClient == null || !webSocketService.isSocketConnect()) {
                        ClientLogger.d("CMS_IM_LOG", "send auto ACK failed: IM client is not connected, msg_id=".concat(string2));
                    } else {
                        final String str2 = "direct";
                        managedClient.send(bytes, new CompletionCallback() { // from class: com.crazymaple.im.service.WebSocketService$createAckCallback$1
                            @Override // com.crazymaple.im.callback.CompletionCallback
                            public void onFail(@NotNull Throwable error) {
                                error.getClass();
                                ClientLogger.d("CMS_IM_LOG", "send auto ACK failed: msg_id=" + string2 + ", route=" + str2 + ", error=" + error.getMessage());
                            }

                            @Override // com.crazymaple.im.callback.CompletionCallback
                            public void onSuccess() {
                                ClientLogger.d("CMS_IM_LOG", "send auto ACK success: msg_id=" + string2 + ", route=" + str2);
                            }
                        });
                    }
                } else {
                    final String strConcat = "channel=".concat(string3);
                    webSocketService.publish(string3, bytes, new CompletionCallback() { // from class: com.crazymaple.im.service.WebSocketService$createAckCallback$1
                        @Override // com.crazymaple.im.callback.CompletionCallback
                        public void onFail(@NotNull Throwable error) {
                            error.getClass();
                            ClientLogger.d("CMS_IM_LOG", "send auto ACK failed: msg_id=" + string2 + ", route=" + strConcat + ", error=" + error.getMessage());
                        }

                        @Override // com.crazymaple.im.callback.CompletionCallback
                        public void onSuccess() {
                            ClientLogger.d("CMS_IM_LOG", "send auto ACK success: msg_id=" + string2 + ", route=" + strConcat);
                        }
                    });
                }
            }
        }
        Long tsMs = iMMessage.getTsMs();
        long jLongValue = 0;
        if (l != null && tsMs != null && tsMs.longValue() > 0) {
            long jLongValue2 = l.longValue() - tsMs.longValue();
            Long lValueOf = Long.valueOf(jLongValue2);
            if (jLongValue2 < 0) {
                lValueOf = null;
            }
            if (lValueOf != null) {
                jLongValue = lValueOf.longValue();
            }
        }
        ClientLogger.d("CMS_IM_LOG", "received_by_client timestamps: localReceivedAtMs=" + j + ", correctedServerTimeMs=" + l + ", messageTimestampMs=" + tsMs + ", e2eMs=" + jLongValue);
        AtomicBoolean atomicBoolean = f.a;
        String msgId2 = iMMessage.getMsgId();
        Long lValueOf2 = Long.valueOf(jLongValue);
        String value = iMMessage.getType().getValue();
        value.getClass();
        if (f.a.get()) {
            Map mapH = b.h(new Pair("msg_type", value), new Pair("e2e_ms", lValueOf2));
            if (msgId2 != null && (string = StringsKt.x0(msgId2).toString()) != null && string.length() > 0) {
                str = string;
            }
            f.e("im_downlink", "received_by_client", str, mapH);
        }
        Function1 function1 = webSocketService.f785i;
        if (function1 != null) {
            function1.invoke(iMMessage);
        }
    }

    public static final void access$flushPendingMessages(WebSocketService webSocketService) {
        ConcurrentLinkedQueue concurrentLinkedQueue = webSocketService.d;
        while (!concurrentLinkedQueue.isEmpty() && webSocketService.isSocketConnect()) {
            PendingMessage pendingMessage = (PendingMessage) concurrentLinkedQueue.poll();
            if (pendingMessage != null) {
                ScheduledFuture<?> timeoutTask = pendingMessage.getTimeoutTask();
                if (timeoutTask != null) {
                    timeoutTask.cancel(false);
                }
                ManagedClient managedClient = webSocketService.f;
                if (managedClient != null) {
                    managedClient.publish(pendingMessage.getChannel(), pendingMessage.getData(), webSocketService.a(), pendingMessage.getMessageId(), pendingMessage.getMessageType(), new WebSocketService$completionToPublishCallback$1(pendingMessage.getCallback()));
                }
            }
        }
    }

    public static final boolean access$isCurrentGeneration(WebSocketService webSocketService, long j) {
        return j == webSocketService.o;
    }

    public static void c(Exception exc) {
        AtomicBoolean atomicBoolean = f.a;
        f.a(null, ServiceProvider.NAMED_SDK, exc.getMessage());
    }

    public static /* synthetic */ void close$default(WebSocketService webSocketService, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = null;
        }
        webSocketService.close(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void connectWebSocket$default(WebSocketService webSocketService, String str, Options options, Function1 function1, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            options = new Options();
        }
        if ((i2 & 4) != 0) {
            function1 = null;
        }
        webSocketService.connectWebSocket(str, options, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void connectWebSocketWithTrigger$module_im_release$default(WebSocketService webSocketService, String str, Options options, String str2, Function1 function1, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            options = new Options();
        }
        if ((i2 & 8) != 0) {
            function1 = null;
        }
        webSocketService.connectWebSocketWithTrigger$module_im_release(str, options, str2, function1);
    }

    public static /* synthetic */ void publish$default(WebSocketService webSocketService, String str, byte[] bArr, CompletionCallback completionCallback, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            completionCallback = null;
        }
        webSocketService.publish(str, bArr, completionCallback);
    }

    public static /* synthetic */ void publishFromSubscription$default(WebSocketService webSocketService, String str, byte[] bArr, CompletionCallback completionCallback, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            completionCallback = null;
        }
        webSocketService.publishFromSubscription(str, bArr, completionCallback);
    }

    public static /* synthetic */ void refreshConnectionToken$default(WebSocketService webSocketService, String str, CompletionCallback completionCallback, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            completionCallback = null;
        }
        webSocketService.refreshConnectionToken(str, completionCallback);
    }

    public static /* synthetic */ void sendMessage$default(WebSocketService webSocketService, String str, CompletionCallback completionCallback, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            completionCallback = null;
        }
        webSocketService.sendMessage(str, completionCallback);
    }

    public static /* synthetic */ void subscribe$default(WebSocketService webSocketService, String str, SubscriptionOptions subscriptionOptions, SubscriptionEventListener subscriptionEventListener, int i2, Object obj) throws DuplicateSubscriptionException, IOException {
        if ((i2 & 2) != 0) {
            subscriptionOptions = new SubscriptionOptions();
        }
        if ((i2 & 4) != 0) {
            subscriptionEventListener = null;
        }
        webSocketService.subscribe(str, subscriptionOptions, subscriptionEventListener);
    }

    public final long a() {
        Function0 function0 = this.m;
        Long l = function0 != null ? (Long) function0.invoke() : null;
        if (l != null) {
            Long l2 = l.longValue() > 0 ? l : null;
            if (l2 != null) {
                return l2.longValue();
            }
        }
        return ((Number) this.c.invoke()).longValue();
    }

    public final void b(ConnectStatus connectStatus) {
        if (this.n == connectStatus) {
            return;
        }
        this.n = connectStatus;
        Function1 function1 = this.k;
        if (function1 != null) {
            function1.invoke(connectStatus);
        }
    }

    public final synchronized void cancel() {
        try {
            this.o++;
            ManagedClient managedClient = this.f;
            if (managedClient != null) {
                managedClient.close(0L);
            }
            this.f = null;
            this.e.clear();
            for (PendingMessage pendingMessage : this.d) {
                ScheduledFuture<?> timeoutTask = pendingMessage.getTimeoutTask();
                if (timeoutTask != null) {
                    timeoutTask.cancel(false);
                }
                CompletionCallback callback = pendingMessage.getCallback();
                if (callback != null) {
                    callback.onFail(new IOException("WebSocket is closed"));
                }
            }
            this.d.clear();
            b(ConnectStatus.CLOSED);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void clearListeners() {
        this.f785i = null;
        this.j = null;
        this.k = null;
        this.l = null;
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ((PendingMessage) it.next()).setCallback(null);
        }
    }

    public final synchronized void close(@Nullable String reason) {
        try {
            this.o++;
            ManagedClient managedClient = this.f;
            if (managedClient != null) {
                managedClient.closeGracefully(reason, 0L);
            }
            this.f = null;
            this.e.clear();
            for (PendingMessage pendingMessage : this.d) {
                ScheduledFuture<?> timeoutTask = pendingMessage.getTimeoutTask();
                if (timeoutTask != null) {
                    timeoutTask.cancel(false);
                }
                CompletionCallback callback = pendingMessage.getCallback();
                if (callback != null) {
                    callback.onFail(new IOException("WebSocket is closed"));
                }
            }
            this.d.clear();
            b(ConnectStatus.CLOSED);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void connectWebSocket(@NotNull String webSocketHost, @NotNull Options options, @Nullable Function1<? super ConnectStatus, Unit> onConnectStatus) {
        webSocketHost.getClass();
        options.getClass();
        connectWebSocketWithTrigger$module_im_release(webSocketHost, options, "cold_start", onConnectStatus);
    }

    public final synchronized void connectWebSocketWithTrigger$module_im_release(@NotNull String webSocketHost, @NotNull Options options, @NotNull String trigger, @Nullable Function1<? super ConnectStatus, Unit> onConnectStatus) {
        ConnectStatus connectStatus;
        try {
            webSocketHost.getClass();
            options.getClass();
            trigger.getClass();
            String str = this.g;
            Options options2 = this.f784h;
            this.g = webSocketHost;
            this.f784h = options;
            if (onConnectStatus != null) {
                this.k = onConnectStatus;
            }
            ManagedClient managedClient = this.f;
            boolean z = Intrinsics.b(str, webSocketHost) && options2 == options;
            if (managedClient != null && z && (connectStatus = this.n) != ConnectStatus.CLOSED) {
                int i2 = WhenMappings.$EnumSwitchMapping$0[connectStatus.ordinal()];
                if (i2 == 3 || i2 == 4) {
                    b(this.n);
                }
                ConnectStatus connectStatus2 = this.n;
                if (connectStatus2 == ConnectStatus.CONNECTING || connectStatus2 == ConnectStatus.CONNECTED) {
                    return;
                }
            }
            b(ConnectStatus.CONNECTING);
            this.e.clear();
            final long j = this.o + 1;
            this.o = j;
            ManagedClient managedClient2 = this.f;
            if (managedClient2 != null) {
                managedClient2.close(0L);
            }
            ManagedClient managedClientCreate = this.a.create(webSocketHost, options, new ManagedClientListener() { // from class: com.crazymaple.im.service.WebSocketService$createManagedClientListener$1
                @Override // com.crazymaple.im.service.ManagedClientListener
                public void onConnected() {
                    long j2 = j;
                    WebSocketService webSocketService = this.a;
                    if (WebSocketService.access$isCurrentGeneration(webSocketService, j2)) {
                        webSocketService.b(ConnectStatus.CONNECTED);
                        WebSocketService.access$flushPendingMessages(webSocketService);
                    }
                }

                @Override // com.crazymaple.im.service.ManagedClientListener
                public void onConnecting() {
                    long j2 = j;
                    WebSocketService webSocketService = this.a;
                    if (WebSocketService.access$isCurrentGeneration(webSocketService, j2)) {
                        webSocketService.b(ConnectStatus.CONNECTING);
                    }
                }

                @Override // com.crazymaple.im.service.ManagedClientListener
                public void onDisconnected(int code, @NotNull String reason) {
                    reason.getClass();
                    long j2 = j;
                    WebSocketService webSocketService = this.a;
                    if (WebSocketService.access$isCurrentGeneration(webSocketService, j2)) {
                        webSocketService.b(ConnectStatus.DISCONNECTED);
                        Function2 function2 = webSocketService.l;
                        if (function2 != null) {
                            function2.invoke(Integer.valueOf(code), reason);
                        }
                    }
                }

                @Override // com.crazymaple.im.service.ManagedClientListener
                public void onError(@Nullable Throwable error) {
                    long j2 = j;
                    WebSocketService webSocketService = this.a;
                    if (WebSocketService.access$isCurrentGeneration(webSocketService, j2) && !webSocketService.isSocketConnect()) {
                        webSocketService.b(ConnectStatus.FAILED);
                    }
                }

                @Override // com.crazymaple.im.service.ManagedClientListener
                public void onPublication(@NotNull String channel, @NotNull byte[] data) {
                    channel.getClass();
                    data.getClass();
                    long j2 = j;
                    WebSocketService webSocketService = this.a;
                    if (WebSocketService.access$isCurrentGeneration(webSocketService, j2)) {
                        Function0 function0 = webSocketService.m;
                        Long l = function0 != null ? (Long) function0.invoke() : null;
                        long jLongValue = ((Number) webSocketService.c.invoke()).longValue();
                        String str2 = new String(data, Charsets.UTF_8);
                        ClientLogger.d("CMS_IM_LOG", "onPublication() text = ".concat(str2));
                        Function1 function1 = webSocketService.j;
                        if (function1 != null) {
                            function1.invoke(str2);
                        }
                        WebSocketService.access$dispatchReceivedMessage(webSocketService, IMMessage.INSTANCE.fromPayload(channel, data), l, jLongValue);
                    }
                }

                @Override // com.crazymaple.im.service.ManagedClientListener
                public void onRawMessage(@NotNull byte[] data) {
                    data.getClass();
                    long j2 = j;
                    WebSocketService webSocketService = this.a;
                    if (WebSocketService.access$isCurrentGeneration(webSocketService, j2)) {
                        Function0 function0 = webSocketService.m;
                        Long l = function0 != null ? (Long) function0.invoke() : null;
                        long jLongValue = ((Number) webSocketService.c.invoke()).longValue();
                        String str2 = new String(data, Charsets.UTF_8);
                        ClientLogger.d("CMS_IM_LOG", "onRawMessage() text = ".concat(str2));
                        Function1 function1 = webSocketService.j;
                        if (function1 != null) {
                            function1.invoke(str2);
                        }
                        WebSocketService.access$dispatchReceivedMessage(webSocketService, IMMessage.INSTANCE.fromPayload(null, data), l, jLongValue);
                    }
                }
            });
            this.f = managedClientCreate;
            if (managedClientCreate != null) {
                managedClientCreate.connect(trigger);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @NotNull
    /* JADX INFO: renamed from: currentStatus, reason: from getter */
    public final ConnectStatus getN() {
        return this.n;
    }

    public final void history(@NotNull String channel, @NotNull HistoryOptions options, @NotNull ResultCallback<HistoryResult> cb) {
        channel.getClass();
        options.getClass();
        cb.getClass();
        ManagedSubscription managedSubscription = (ManagedSubscription) this.e.get(StringsKt.x0(channel).toString());
        if (managedSubscription != null) {
            managedSubscription.history(options, cb);
            return;
        }
        IOException iOException = new IOException("subscription is not created");
        c(iOException);
        cb.onFail(iOException);
    }

    public final boolean isSocketConnect() {
        return this.n == ConnectStatus.CONNECTED;
    }

    public final void onNetworkAvailable() {
        ManagedClient managedClient = this.f;
        if (managedClient != null) {
            managedClient.onNetworkAvailable();
        }
    }

    public final void presenceStats(@NotNull String channel, @NotNull ResultCallback<PresenceStatsResult> cb) {
        channel.getClass();
        cb.getClass();
        ManagedSubscription managedSubscription = (ManagedSubscription) this.e.get(StringsKt.x0(channel).toString());
        if (managedSubscription != null) {
            managedSubscription.presenceStats(cb);
            return;
        }
        IOException iOException = new IOException("subscription is not created");
        c(iOException);
        cb.onFail(iOException);
    }

    public final void publish(@NotNull String channel, @NotNull byte[] data, @Nullable final CompletionCallback cb) {
        channel.getClass();
        data.getClass();
        IMMessage iMMessageFromPayload = IMMessage.INSTANCE.fromPayload(channel, data);
        String msgId = iMMessageFromPayload.getMsgId();
        String value = iMMessageFromPayload.getType().getValue();
        ManagedClient managedClient = this.f;
        if (managedClient != null && isSocketConnect()) {
            managedClient.publish(channel, data, a(), msgId, value, new WebSocketService$completionToPublishCallback$1(cb));
            return;
        }
        final PendingMessage pendingMessage = new PendingMessage(channel, data, msgId, value, cb, null, 32, null);
        pendingMessage.setTimeoutTask(this.b.schedule(new Runnable() { // from class: com.crazymaple.im.service.a
            @Override // java.lang.Runnable
            public final void run() {
                WebSocketService.Companion companion = WebSocketService.INSTANCE;
                if (this.a.d.remove(pendingMessage)) {
                    IOException iOException = new IOException("WebSocket is not connected");
                    WebSocketService.c(iOException);
                    CompletionCallback completionCallback = cb;
                    if (completionCallback != null) {
                        completionCallback.onFail(iOException);
                    }
                }
            }
        }, Const.REPORT_TIME_INTERVAL, TimeUnit.MILLISECONDS));
        this.d.add(pendingMessage);
    }

    public final void publishFromSubscription(@NotNull String channel, @NotNull byte[] data, @Nullable CompletionCallback cb) {
        channel.getClass();
        data.getClass();
        ManagedSubscription managedSubscription = (ManagedSubscription) this.e.get(StringsKt.x0(channel).toString());
        if (managedSubscription != null) {
            managedSubscription.publish(data, new WebSocketService$completionToPublishCallback$1(cb));
            return;
        }
        IOException iOException = new IOException("subscription is not created");
        c(iOException);
        if (cb != null) {
            cb.onFail(iOException);
        }
    }

    public final void reconnect() {
        String str = this.g;
        if (str == null) {
            return;
        }
        connectWebSocketWithTrigger$module_im_release$default(this, str, this.f784h, "reconnect", null, 8, null);
    }

    public final void refreshConnectionToken(@NotNull String token, @Nullable CompletionCallback cb) {
        token.getClass();
        ManagedClient managedClient = this.f;
        if (managedClient == null || !isSocketConnect()) {
            IOException iOException = new IOException("WebSocket is not connected");
            c(iOException);
            if (cb != null) {
                cb.onFail(iOException);
                return;
            }
            return;
        }
        if (token.length() != 0) {
            managedClient.refreshConnectionToken(token, cb);
            return;
        }
        IOException iOException2 = new IOException("connection token is empty");
        c(iOException2);
        if (cb != null) {
            cb.onFail(iOException2);
        }
    }

    public final void removeSubscription(@NotNull String channel) {
        ManagedClient managedClient;
        channel.getClass();
        ManagedSubscription managedSubscription = (ManagedSubscription) this.e.remove(StringsKt.x0(channel).toString());
        if (managedSubscription == null || (managedClient = this.f) == null) {
            return;
        }
        managedClient.removeSubscription(managedSubscription);
    }

    public final void sendMessage(@NotNull IMMessage message, @Nullable CompletionCallback cb) {
        message.getClass();
        String channel = message.getChannel();
        String string = channel != null ? StringsKt.x0(channel).toString() : null;
        if (string != null && string.length() != 0) {
            publish(string, message.toByteArray(), cb);
            return;
        }
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException("message channel is empty");
        c(illegalArgumentException);
        if (cb != null) {
            cb.onFail(illegalArgumentException);
        }
    }

    public final void setConnectStatusEvent(@Nullable Function1<? super ConnectStatus, Unit> onConnectStatus) {
        this.k = onConnectStatus;
    }

    public final void setDisconnectEvent(@Nullable Function2<? super Integer, ? super String, Unit> onDisconnectEvent) {
        this.l = onDisconnectEvent;
    }

    public final void setRawReceiveMsgEvent(@Nullable Function1<? super String, Unit> onRawReceiveMsg) {
        this.j = onRawReceiveMsg;
    }

    public final void setReceiveMsgEvent(@Nullable Function1<? super IMMessage, Unit> onReceiveMsg) {
        this.f785i = onReceiveMsg;
    }

    public final void setServerTimeProvider$module_im_release(@Nullable Function0<Long> provider) {
        this.m = provider;
    }

    public final void subscribe(@NotNull String channel, @NotNull SubscriptionOptions options, @Nullable SubscriptionEventListener listener) throws DuplicateSubscriptionException, IOException {
        channel.getClass();
        options.getClass();
        String string = StringsKt.x0(channel).toString();
        if (string.length() == 0) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("subscription channel is empty");
            c(illegalArgumentException);
            throw illegalArgumentException;
        }
        ConcurrentHashMap concurrentHashMap = this.e;
        if (concurrentHashMap.containsKey(string)) {
            return;
        }
        ManagedClient managedClient = this.f;
        if (managedClient == null) {
            IOException iOException = new IOException("WebSocket client is not created");
            c(iOException);
            throw iOException;
        }
        ManagedSubscription managedSubscriptionNewSubscription = managedClient.newSubscription(string, options, listener);
        concurrentHashMap.put(string, managedSubscriptionNewSubscription);
        managedSubscriptionNewSubscription.subscribe();
    }

    public final void unsubscribe(@NotNull String channel) {
        channel.getClass();
        ManagedSubscription managedSubscription = (ManagedSubscription) this.e.get(StringsKt.x0(channel).toString());
        if (managedSubscription != null) {
            managedSubscription.unsubscribe();
        }
    }

    public final void updateConnectionData(@NotNull byte[] data) {
        data.getClass();
        ManagedClient managedClient = this.f;
        if (managedClient != null) {
            managedClient.updateConnectionData(data);
        }
    }

    public static /* synthetic */ void sendMessage$default(WebSocketService webSocketService, IMMessage iMMessage, CompletionCallback completionCallback, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            completionCallback = null;
        }
        webSocketService.sendMessage(iMMessage, completionCallback);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0082\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0010\u0010\u0013\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u0012\u0010\u0014\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010\u0016\u001a\b\u0012\u0002\b\u0003\u0018\u00010\nHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017JV\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u000fJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b)\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010#\u001a\u0004\b+\u0010\u000fR$\u0010\t\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u00100R(\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u0010\u0017\"\u0004\b4\u00105¨\u00066"}, d2 = {"Lcom/crazymaple/im/service/WebSocketService$PendingMessage;", "", "", AppsFlyerProperties.CHANNEL, "", "data", "messageId", "messageType", "Lcom/crazymaple/im/callback/CompletionCallback;", "callback", "Ljava/util/concurrent/ScheduledFuture;", "timeoutTask", "<init>", "(Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Lcom/crazymaple/im/callback/CompletionCallback;Ljava/util/concurrent/ScheduledFuture;)V", "component1", "()Ljava/lang/String;", "component2", "()[B", "component3", "component4", "component5", "()Lcom/crazymaple/im/callback/CompletionCallback;", "component6", "()Ljava/util/concurrent/ScheduledFuture;", "copy", "(Ljava/lang/String;[BLjava/lang/String;Ljava/lang/String;Lcom/crazymaple/im/callback/CompletionCallback;Ljava/util/concurrent/ScheduledFuture;)Lcom/crazymaple/im/service/WebSocketService$PendingMessage;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getChannel", "b", "[B", "getData", "c", "getMessageId", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getMessageType", "e", "Lcom/crazymaple/im/callback/CompletionCallback;", "getCallback", "setCallback", "(Lcom/crazymaple/im/callback/CompletionCallback;)V", "f", "Ljava/util/concurrent/ScheduledFuture;", "getTimeoutTask", "setTimeoutTask", "(Ljava/util/concurrent/ScheduledFuture;)V", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class PendingMessage {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String channel;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final byte[] data;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final String messageId;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final String messageType;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public CompletionCallback callback;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public ScheduledFuture timeoutTask;

        public PendingMessage(@NotNull String str, @NotNull byte[] bArr, @Nullable String str2, @NotNull String str3, @Nullable CompletionCallback completionCallback, @Nullable ScheduledFuture<?> scheduledFuture) {
            str.getClass();
            bArr.getClass();
            str3.getClass();
            this.channel = str;
            this.data = bArr;
            this.messageId = str2;
            this.messageType = str3;
            this.callback = completionCallback;
            this.timeoutTask = scheduledFuture;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PendingMessage copy$default(PendingMessage pendingMessage, String str, byte[] bArr, String str2, String str3, CompletionCallback completionCallback, ScheduledFuture scheduledFuture, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = pendingMessage.channel;
            }
            if ((i2 & 2) != 0) {
                bArr = pendingMessage.data;
            }
            if ((i2 & 4) != 0) {
                str2 = pendingMessage.messageId;
            }
            if ((i2 & 8) != 0) {
                str3 = pendingMessage.messageType;
            }
            if ((i2 & 16) != 0) {
                completionCallback = pendingMessage.callback;
            }
            if ((i2 & 32) != 0) {
                scheduledFuture = pendingMessage.timeoutTask;
            }
            CompletionCallback completionCallback2 = completionCallback;
            ScheduledFuture scheduledFuture2 = scheduledFuture;
            return pendingMessage.copy(str, bArr, str2, str3, completionCallback2, scheduledFuture2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getChannel() {
            return this.channel;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final byte[] getData() {
            return this.data;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getMessageId() {
            return this.messageId;
        }

        @NotNull
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getMessageType() {
            return this.messageType;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final CompletionCallback getCallback() {
            return this.callback;
        }

        @Nullable
        public final ScheduledFuture<?> component6() {
            return this.timeoutTask;
        }

        @NotNull
        public final PendingMessage copy(@NotNull String channel, @NotNull byte[] data, @Nullable String messageId, @NotNull String messageType, @Nullable CompletionCallback callback, @Nullable ScheduledFuture<?> timeoutTask) {
            channel.getClass();
            data.getClass();
            messageType.getClass();
            return new PendingMessage(channel, data, messageId, messageType, callback, timeoutTask);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PendingMessage)) {
                return false;
            }
            PendingMessage pendingMessage = (PendingMessage) other;
            return Intrinsics.b(this.channel, pendingMessage.channel) && Intrinsics.b(this.data, pendingMessage.data) && Intrinsics.b(this.messageId, pendingMessage.messageId) && Intrinsics.b(this.messageType, pendingMessage.messageType) && Intrinsics.b(this.callback, pendingMessage.callback) && Intrinsics.b(this.timeoutTask, pendingMessage.timeoutTask);
        }

        @Nullable
        public final CompletionCallback getCallback() {
            return this.callback;
        }

        @NotNull
        public final String getChannel() {
            return this.channel;
        }

        @NotNull
        public final byte[] getData() {
            return this.data;
        }

        @Nullable
        public final String getMessageId() {
            return this.messageId;
        }

        @NotNull
        public final String getMessageType() {
            return this.messageType;
        }

        @Nullable
        public final ScheduledFuture<?> getTimeoutTask() {
            return this.timeoutTask;
        }

        public int hashCode() {
            int iHashCode = (Arrays.hashCode(this.data) + (this.channel.hashCode() * 31)) * 31;
            String str = this.messageId;
            int iD = y02.d((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.messageType);
            CompletionCallback completionCallback = this.callback;
            int iHashCode2 = (iD + (completionCallback == null ? 0 : completionCallback.hashCode())) * 31;
            ScheduledFuture scheduledFuture = this.timeoutTask;
            return iHashCode2 + (scheduledFuture != null ? scheduledFuture.hashCode() : 0);
        }

        public final void setCallback(@Nullable CompletionCallback completionCallback) {
            this.callback = completionCallback;
        }

        public final void setTimeoutTask(@Nullable ScheduledFuture<?> scheduledFuture) {
            this.timeoutTask = scheduledFuture;
        }

        @NotNull
        public String toString() {
            return "PendingMessage(channel=" + this.channel + ", data=" + Arrays.toString(this.data) + ", messageId=" + this.messageId + ", messageType=" + this.messageType + ", callback=" + this.callback + ", timeoutTask=" + this.timeoutTask + ')';
        }

        public /* synthetic */ PendingMessage(String str, byte[] bArr, String str2, String str3, CompletionCallback completionCallback, ScheduledFuture scheduledFuture, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, bArr, str2, str3, completionCallback, (i2 & 32) != 0 ? null : scheduledFuture);
        }
    }

    public WebSocketService() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ WebSocketService(ManagedClientFactory managedClientFactory, ScheduledExecutorService scheduledExecutorService, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        managedClientFactory = (i2 & 1) != 0 ? new DefaultManagedClientFactory() : managedClientFactory;
        if ((i2 & 2) != 0) {
            scheduledExecutorService = Executors.newSingleThreadScheduledExecutor(new zo(11));
            scheduledExecutorService.getClass();
        }
        this(managedClientFactory, scheduledExecutorService, (i2 & 4) != 0 ? AnonymousClass2.INSTANCE : function0);
    }

    public final void sendMessage(@NotNull String text, @Nullable CompletionCallback cb) {
        text.getClass();
        sendMessage(new IMMessage(null, null, null, null, null, null, text, null, null, null, 959, null), cb);
    }
}
