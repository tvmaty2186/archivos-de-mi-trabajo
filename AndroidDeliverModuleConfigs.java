package com.unity3d.ads.core.domain;

import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.protobuf.ByteString;
import com.tiktok.open.sdk.auth.constants.Keys;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.UnityAdsInitModuleListener;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.extensions.ExceptionExtensionsKt;
import com.unity3d.ads.core.extensions.ProtobufExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import defpackage.bn6;
import defpackage.js1;
import defpackage.ki1;
import defpackage.ns1;
import defpackage.px8;
import defpackage.rv;
import defpackage.ws1;
import defpackage.xca;
import defpackage.y02;
import defpackage.yca;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.InitializationResponseOuterClass;
import gatewayprotocol.v1.ModuleOuterClass;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.builders.MapBuilder;
import kotlin.text.d;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u001b\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J3\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001a2\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u001d2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u0016H\u0002¢\u0006\u0004\b!\u0010\"JC\u0010)\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u00162\n\b\u0002\u0010'\u001a\u0004\u0018\u00010&2\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00162\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b)\u0010*J\u0018\u0010+\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u001aH\u0096\u0002¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u0016H\u0016¢\u0006\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010/R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00100R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00101R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00102R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00103R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00104R \u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0012058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u00068"}, d2 = {"Lcom/unity3d/ads/core/domain/AndroidDeliverModuleConfigs;", "Lcom/unity3d/ads/core/domain/DeliverModuleConfigs;", "Lcom/unity3d/ads/core/domain/GetInitModuleListeners;", "getInitModuleListeners", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "Lws1;", Keys.WebAuth.QUERY_SCOPE, "Lns1;", "ioDispatcher", "Lcom/unity3d/ads/core/domain/GetIsModulesInitEnabled;", "getIsModulesInitEnabled", "<init>", "(Lcom/unity3d/ads/core/domain/GetInitModuleListeners;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lws1;Lns1;Lcom/unity3d/ads/core/domain/GetIsModulesInitEnabled;)V", "Lcom/unity3d/ads/UnityAdsInitModuleListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lkotlinx/coroutines/sync/Mutex;", "lockFor", "(Lcom/unity3d/ads/UnityAdsInitModuleListener;)Lkotlinx/coroutines/sync/Mutex;", "", "", "", "sessionExtras", "()Ljava/util/Map;", "Lgatewayprotocol/v1/InitializationResponseOuterClass$InitializationResponse;", "initResponse", "extraData", "", "deliver", "(Lcom/unity3d/ads/UnityAdsInitModuleListener;Lgatewayprotocol/v1/InitializationResponseOuterClass$InitializationResponse;Ljava/util/Map;)V", "reason", "fail", "(Lcom/unity3d/ads/UnityAdsInitModuleListener;Ljava/lang/String;)V", "Lgatewayprotocol/v1/DiagnosticEventRequestOuterClass$DiagnosticEventType;", NotificationCompat.CATEGORY_EVENT, "moduleName", "", "value", "reasonDebug", "sendModuleDiagnostic", "(Lgatewayprotocol/v1/DiagnosticEventRequestOuterClass$DiagnosticEventType;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)V", "invoke", "(Lgatewayprotocol/v1/InitializationResponseOuterClass$InitializationResponse;)V", "notifyFailure", "(Ljava/lang/String;)V", "Lcom/unity3d/ads/core/domain/GetInitModuleListeners;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "Lws1;", "Lns1;", "Lcom/unity3d/ads/core/domain/GetIsModulesInitEnabled;", "Ljava/util/concurrent/ConcurrentHashMap;", "listenerLocks", "Ljava/util/concurrent/ConcurrentHashMap;", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidDeliverModuleConfigs implements DeliverModuleConfigs {

    @NotNull
    private final GetInitModuleListeners getInitModuleListeners;

    @NotNull
    private final GetIsModulesInitEnabled getIsModulesInitEnabled;

    @NotNull
    private final ns1 ioDispatcher;

    @NotNull
    private final ConcurrentHashMap<UnityAdsInitModuleListener, Mutex> listenerLocks;

    @NotNull
    private final ws1 scope;

    @NotNull
    private final SendDiagnosticEvent sendDiagnosticEvent;

    @NotNull
    private final SessionRepository sessionRepository;

    public AndroidDeliverModuleConfigs(@NotNull GetInitModuleListeners getInitModuleListeners, @NotNull SessionRepository sessionRepository, @NotNull SendDiagnosticEvent sendDiagnosticEvent, @NotNull ws1 ws1Var, @NotNull ns1 ns1Var, @NotNull GetIsModulesInitEnabled getIsModulesInitEnabled) {
        getInitModuleListeners.getClass();
        sessionRepository.getClass();
        sendDiagnosticEvent.getClass();
        ws1Var.getClass();
        ns1Var.getClass();
        getIsModulesInitEnabled.getClass();
        this.getInitModuleListeners = getInitModuleListeners;
        this.sessionRepository = sessionRepository;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.scope = ws1Var;
        this.ioDispatcher = ns1Var;
        this.getIsModulesInitEnabled = getIsModulesInitEnabled;
        this.listenerLocks = new ConcurrentHashMap<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void deliver(UnityAdsInitModuleListener listener, InitializationResponseOuterClass.InitializationResponse initResponse, Map<String, ? extends Object> extraData) {
        String strModuleName;
        Throwable th;
        boolean z;
        Object next;
        yca.a.getClass();
        bn6.a.getClass();
        long jB = bn6.b();
        try {
            strModuleName = listener.moduleName();
            try {
                sendModuleDiagnostic$default(this, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_STARTED, strModuleName, null, null, null, 28, null);
                List<ModuleOuterClass.Module> modulesList = initResponse.getModulesList();
                modulesList.getClass();
                Iterator<T> it = modulesList.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!d.q(((ModuleOuterClass.Module) next).getName(), strModuleName, true));
                ModuleOuterClass.Module module = (ModuleOuterClass.Module) next;
                ByteString config = module != null ? module.getConfig() : null;
                try {
                    if (config != null && !config.isEmpty()) {
                        byte[] byteArray = config.toByteArray();
                        byteArray.getClass();
                        listener.onSuccess(byteArray, extraData);
                        sendModuleDiagnostic$default(this, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_SUCCESS, strModuleName, Double.valueOf(TimeExtensionsKt.elapsedMillis(new xca(jB))), null, null, 24, null);
                        return;
                    }
                    String str = "no config for " + strModuleName;
                    listener.onFailure(str, 2);
                    sendModuleDiagnostic(DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_FAILURE, strModuleName, Double.valueOf(TimeExtensionsKt.elapsedMillis(new xca(jB))), "no_config", str);
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    z = true;
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
                z = false;
            }
        } catch (Throwable th4) {
            th = th4;
            strModuleName = "";
        }
        String str2 = strModuleName;
        String message = th.getMessage();
        if (message == null) {
            message = "module init failed";
        }
        if (!z) {
            try {
                px8 px8Var = Result.Companion;
                listener.onFailure(message, 3);
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th5) {
                px8 px8Var2 = Result.Companion;
                js1.u(th5);
            }
        }
        sendModuleDiagnostic(DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_FAILURE, str2, Double.valueOf(TimeExtensionsKt.elapsedMillis(new xca(jB))), "uncaught_exception", ExceptionExtensionsKt.getShortenedStackTrace$default(th, 0, 1, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fail(UnityAdsInitModuleListener listener, String reason) {
        Object objH;
        try {
            px8 px8Var = Result.Companion;
            listener.onFailure(reason, 1);
            Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
        try {
            objH = Result.m806constructorimpl(listener.moduleName());
        } catch (Throwable th2) {
            px8 px8Var3 = Result.Companion;
            objH = y02.h(th2);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = "unknown";
        }
        sendModuleDiagnostic$default(this, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_FAILURE, (String) objH, null, "failed", reason, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Mutex lockFor(UnityAdsInitModuleListener listener) {
        Mutex mutexPutIfAbsent;
        ConcurrentHashMap<UnityAdsInitModuleListener, Mutex> concurrentHashMap = this.listenerLocks;
        Mutex mutexA = concurrentHashMap.get(listener);
        if (mutexA == null && (mutexPutIfAbsent = concurrentHashMap.putIfAbsent(listener, (mutexA = rv.a()))) != null) {
            mutexA = mutexPutIfAbsent;
        }
        return mutexA;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void sendModuleDiagnostic(DiagnosticEventRequestOuterClass.DiagnosticEventType event, String moduleName, Double value, String reason, String reasonDebug) {
        SendDiagnosticEvent sendDiagnosticEvent = this.sendDiagnosticEvent;
        MapBuilder mapBuilder = new MapBuilder();
        mapBuilder.put("module_name", moduleName);
        if (reason != null) {
        }
        if (reasonDebug != null) {
            mapBuilder.put("reason_debug", reasonDebug);
        }
        Unit unit = Unit.a;
        SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEvent, event, value, mapBuilder.build(), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
    }

    public static /* synthetic */ void sendModuleDiagnostic$default(AndroidDeliverModuleConfigs androidDeliverModuleConfigs, DiagnosticEventRequestOuterClass.DiagnosticEventType diagnosticEventType, String str, Double d, String str2, String str3, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            d = null;
        }
        if ((i2 & 8) != 0) {
            str2 = null;
        }
        if ((i2 & 16) != 0) {
            str3 = null;
        }
        androidDeliverModuleConfigs.sendModuleDiagnostic(diagnosticEventType, str, d, str2, str3);
    }

    private final Map<String, Object> sessionExtras() {
        Object objH;
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(kotlin.collections.b.h(new Pair("sessionId", ProtobufExtensionsKt.toUUID(this.sessionRepository.getSessionId()).toString()), new Pair("sessionToken", this.sessionRepository.getSessionToken().toByteArray())));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Map mapD = kotlin.collections.b.d();
        if (Result.m812isFailureimpl(objH)) {
            objH = mapD;
        }
        return (Map) objH;
    }

    @Override // com.unity3d.ads.core.domain.DeliverModuleConfigs
    public void invoke(@NotNull InitializationResponseOuterClass.InitializationResponse initResponse) {
        initResponse.getClass();
        if (this.getIsModulesInitEnabled.invoke()) {
            List<UnityAdsInitModuleListener> listInvoke = this.getInitModuleListeners.invoke();
            if (listInvoke.isEmpty()) {
                return;
            }
            Map<String, Object> mapSessionExtras = sessionExtras();
            Iterator<T> it = listInvoke.iterator();
            while (it.hasNext()) {
                AndroidDeliverModuleConfigs androidDeliverModuleConfigs = this;
                InitializationResponseOuterClass.InitializationResponse initializationResponse = initResponse;
                ki1.C(this.scope, this.ioDispatcher, null, new AndroidDeliverModuleConfigs$invoke$1$1(androidDeliverModuleConfigs, (UnityAdsInitModuleListener) it.next(), initializationResponse, mapSessionExtras, null), 2);
                this = androidDeliverModuleConfigs;
                initResponse = initializationResponse;
            }
        }
    }

    @Override // com.unity3d.ads.core.domain.DeliverModuleConfigs
    public void notifyFailure(@NotNull String reason) {
        reason.getClass();
        if (this.getIsModulesInitEnabled.invoke()) {
            List<UnityAdsInitModuleListener> listInvoke = this.getInitModuleListeners.invoke();
            if (listInvoke.isEmpty()) {
                return;
            }
            Iterator<T> it = listInvoke.iterator();
            while (it.hasNext()) {
                ki1.C(this.scope, this.ioDispatcher, null, new AndroidDeliverModuleConfigs$notifyFailure$1$1(this, (UnityAdsInitModuleListener) it.next(), reason, null), 2);
            }
        }
    }
}
