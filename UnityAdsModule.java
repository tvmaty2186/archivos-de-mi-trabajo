package com.unity3d.services.core.di;

import android.content.Context;
import androidx.datastore.core.b;
import com.unity3d.ads.core.data.datasource.AndroidByteStringDataSource;
import com.unity3d.ads.core.data.datasource.ByteStringDataSource;
import com.unity3d.ads.core.data.model.ByteStringSerializer;
import com.unity3d.ads.core.data.model.WebViewConfigurationStoreSerializer;
import com.unity3d.ads.core.data.repository.DiagnosticEventRepository;
import com.unity3d.ads.core.extensions.ContextExtensionsKt;
import com.unity3d.services.UnityAdsConstants;
import com.unity3d.services.core.device.Storage;
import com.unity3d.services.core.device.StorageManager;
import com.unity3d.services.core.domain.ISDKDispatchers;
import com.unity3d.services.core.domain.SDKDispatchers;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.JsonStorage;
import com.unity3d.services.core.properties.ClientProperties;
import defpackage.abc;
import defpackage.b46;
import defpackage.h22;
import defpackage.ib;
import defpackage.isa;
import defpackage.j2b;
import defpackage.l7a;
import defpackage.ns1;
import defpackage.ow2;
import defpackage.p12;
import defpackage.pa2;
import defpackage.ps1;
import defpackage.rv;
import defpackage.ss1;
import defpackage.u82;
import defpackage.ws1;
import defpackage.xh5;
import defpackage.yh5;
import gatewayprotocol.v1.AdOperationsConfigurationKt;
import gatewayprotocol.v1.DiagnosticEventsConfigurationKt;
import gatewayprotocol.v1.FeatureFlagsKt;
import gatewayprotocol.v1.NativeConfigurationKt;
import gatewayprotocol.v1.NativeConfigurationOuterClass;
import gatewayprotocol.v1.RequestPolicyKt;
import gatewayprotocol.v1.RequestRetryPolicyKt;
import gatewayprotocol.v1.RequestTimeoutPolicyKt;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.a;
import kotlinx.coroutines.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\tJ\r\u0010\u000b\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\tJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J%\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0016J%\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0018\u0010\u0016J%\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0019\u0010\u0016J%\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u0016J%\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u001b\u0010\u0016J%\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u001c\u0010\u0016J%\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u001d\u0010\u0016J%\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u001e\u0010\u0016J%\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u001f\u0010\u0016J\u0015\u0010\"\u001a\u00020\u00122\u0006\u0010!\u001a\u00020 ¢\u0006\u0004\b\"\u0010#J#\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u0007¢\u0006\u0004\b(\u0010)J#\u0010*\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u0007¢\u0006\u0004\b*\u0010)J#\u0010+\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u0007¢\u0006\u0004\b+\u0010)J#\u0010,\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u0007¢\u0006\u0004\b,\u0010)J1\u0010/\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u00072\f\u0010.\u001a\b\u0012\u0004\u0012\u00020'0-¢\u0006\u0004\b/\u00100J#\u00101\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u0007¢\u0006\u0004\b1\u0010)J#\u00103\u001a\b\u0012\u0004\u0012\u0002020&2\u0006\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u0007¢\u0006\u0004\b3\u0010)J\r\u00105\u001a\u000204¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u000204¢\u0006\u0004\b7\u00106J\r\u00108\u001a\u000204¢\u0006\u0004\b8\u00106J\r\u0010:\u001a\u000209¢\u0006\u0004\b:\u0010;J\u001b\u0010>\u001a\u00020=2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020'0&¢\u0006\u0004\b>\u0010?J\u001b\u0010*\u001a\u00020=2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020'0&¢\u0006\u0004\b*\u0010?J\u001b\u0010@\u001a\u00020=2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020'0&¢\u0006\u0004\b@\u0010?J\u001b\u0010A\u001a\u00020=2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020'0&¢\u0006\u0004\bA\u0010?J\u001b\u0010+\u001a\u00020=2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020'0&¢\u0006\u0004\b+\u0010?J\u001b\u0010,\u001a\u00020=2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020'0&¢\u0006\u0004\b,\u0010?J\u001b\u0010/\u001a\u00020=2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020'0&¢\u0006\u0004\b/\u0010?J\u001b\u00101\u001a\u00020=2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020'0&¢\u0006\u0004\b1\u0010?J\u0017\u0010D\u001a\u0002042\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bD\u0010EJ\u001d\u0010F\u001a\u00020=2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020'0&H\u0002¢\u0006\u0004\bF\u0010?J-\u0010I\u001a\b\u0012\u0004\u0012\u00020'0&2\u0006\u0010$\u001a\u00020\u00042\u0006\u0010%\u001a\u00020\u00072\u0006\u0010H\u001a\u00020GH\u0002¢\u0006\u0004\bI\u0010JJ\u000f\u0010L\u001a\u00020KH\u0002¢\u0006\u0004\bL\u0010MJ\u000f\u0010O\u001a\u00020NH\u0002¢\u0006\u0004\bO\u0010PJ\u000f\u0010R\u001a\u00020QH\u0002¢\u0006\u0004\bR\u0010SJ\u000f\u0010U\u001a\u00020TH\u0002¢\u0006\u0004\bU\u0010V¨\u0006W"}, d2 = {"Lcom/unity3d/services/core/di/UnityAdsModule;", "", "<init>", "()V", "Landroid/content/Context;", "androidContext", "()Landroid/content/Context;", "Lns1;", "mainDispatcher", "()Lns1;", "defaultDispatcher", "ioDispatcher", "Lcom/unity3d/services/core/domain/ISDKDispatchers;", "sdkDispatchers", "()Lcom/unity3d/services/core/domain/ISDKDispatchers;", "dispatchers", "Lps1;", "errorHandler", "Lxh5;", "parentJob", "Lws1;", "initCoroutineScope", "(Lcom/unity3d/services/core/domain/ISDKDispatchers;Lps1;Lxh5;)Lws1;", "loadCoroutineScope", "showCoroutineScope", "transactionCoroutineScope", "ilrdCoroutineScope", "lifecycleCoroutineScope", "getTokenCoroutineScope", "offerwallSignalsCoroutineScope", "coherenceCoroutineScope", "omidCoroutineScope", "Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;", "diagnosticEventRepository", "publicApiJob", "(Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;)Lxh5;", "context", "dispatcher", "Lh22;", "Lcom/unity3d/ads/datastore/ByteStringStoreOuterClass$ByteStringStore;", "gatewayDataStore", "(Landroid/content/Context;Lns1;)Lh22;", "privacyDataStore", "privacyFsmDataStore", "nativeConfigurationDataStore", "Lp12;", "fetchGLInfo", "glInfoDataStore", "(Landroid/content/Context;Lns1;Lp12;)Lh22;", "iapTransactionDataStore", "Lcom/unity3d/ads/datastore/WebviewConfigurationStore$WebViewConfigurationStore;", "webViewConfigurationDataStore", "Lcom/unity3d/services/core/misc/JsonStorage;", "publicJsonStorage", "()Lcom/unity3d/services/core/misc/JsonStorage;", "privateJsonStorage", "memoryJsonStorage", "Lgatewayprotocol/v1/NativeConfigurationOuterClass$NativeConfiguration;", "defaultNativeConfiguration", "()Lgatewayprotocol/v1/NativeConfigurationOuterClass$NativeConfiguration;", "dataStore", "Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;", "gatewayCacheDataStore", "(Lh22;)Lcom/unity3d/ads/core/data/datasource/ByteStringDataSource;", "idfiDataStore", "auidDataStore", "Lcom/unity3d/services/core/device/StorageManager$StorageType;", "storageType", "provideJsonStorage", "(Lcom/unity3d/services/core/device/StorageManager$StorageType;)Lcom/unity3d/services/core/misc/JsonStorage;", "provideByteStringDataSource", "", "dataStoreFile", "provideByteStringDataStore", "(Landroid/content/Context;Lns1;Ljava/lang/String;)Lh22;", "Lgatewayprotocol/v1/NativeConfigurationOuterClass$AdOperationsConfiguration;", "getDefaultAdOperations", "()Lgatewayprotocol/v1/NativeConfigurationOuterClass$AdOperationsConfiguration;", "Lgatewayprotocol/v1/NativeConfigurationOuterClass$RequestPolicy;", "getDefaultRequestPolicy", "()Lgatewayprotocol/v1/NativeConfigurationOuterClass$RequestPolicy;", "Lgatewayprotocol/v1/NativeConfigurationOuterClass$RequestRetryPolicy;", "getDefaultRequestRetryPolicy", "()Lgatewayprotocol/v1/NativeConfigurationOuterClass$RequestRetryPolicy;", "Lgatewayprotocol/v1/NativeConfigurationOuterClass$RequestTimeoutPolicy;", "getDefaultRequestTimeoutPolicy", "()Lgatewayprotocol/v1/NativeConfigurationOuterClass$RequestTimeoutPolicy;", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UnityAdsModule {
    private final NativeConfigurationOuterClass.AdOperationsConfiguration getDefaultAdOperations() {
        AdOperationsConfigurationKt.Dsl.Companion companion = AdOperationsConfigurationKt.Dsl.INSTANCE;
        NativeConfigurationOuterClass.AdOperationsConfiguration.Builder builderNewBuilder = NativeConfigurationOuterClass.AdOperationsConfiguration.newBuilder();
        builderNewBuilder.getClass();
        AdOperationsConfigurationKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setLoadTimeoutMs(30000);
        dsl_create.setShowTimeoutMs(10000);
        dsl_create.setGetTokenTimeoutMs(UnityAdsConstants.AdOperations.GET_TOKEN_TIMEOUT_MS);
        return dsl_create._build();
    }

    private final NativeConfigurationOuterClass.RequestPolicy getDefaultRequestPolicy() {
        RequestPolicyKt.Dsl.Companion companion = RequestPolicyKt.Dsl.INSTANCE;
        NativeConfigurationOuterClass.RequestPolicy.Builder builderNewBuilder = NativeConfigurationOuterClass.RequestPolicy.newBuilder();
        builderNewBuilder.getClass();
        RequestPolicyKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setRetryPolicy(getDefaultRequestRetryPolicy());
        dsl_create.setTimeoutPolicy(getDefaultRequestTimeoutPolicy());
        return dsl_create._build();
    }

    private final NativeConfigurationOuterClass.RequestRetryPolicy getDefaultRequestRetryPolicy() {
        RequestRetryPolicyKt.Dsl.Companion companion = RequestRetryPolicyKt.Dsl.INSTANCE;
        NativeConfigurationOuterClass.RequestRetryPolicy.Builder builderNewBuilder = NativeConfigurationOuterClass.RequestRetryPolicy.newBuilder();
        builderNewBuilder.getClass();
        RequestRetryPolicyKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setMaxDuration(UnityAdsConstants.RequestPolicy.RETRY_MAX_DURATION);
        dsl_create.setRetryWaitBase(500);
        dsl_create.setRetryJitterPct(0.1f);
        dsl_create.setShouldStoreLocally(false);
        dsl_create.setRetryMaxInterval(2500);
        dsl_create.setRetryScalingFactor(2.0f);
        return dsl_create._build();
    }

    private final NativeConfigurationOuterClass.RequestTimeoutPolicy getDefaultRequestTimeoutPolicy() {
        RequestTimeoutPolicyKt.Dsl.Companion companion = RequestTimeoutPolicyKt.Dsl.INSTANCE;
        NativeConfigurationOuterClass.RequestTimeoutPolicy.Builder builderNewBuilder = NativeConfigurationOuterClass.RequestTimeoutPolicy.newBuilder();
        builderNewBuilder.getClass();
        RequestTimeoutPolicyKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setConnectTimeoutMs(30000);
        dsl_create.setReadTimeoutMs(30000);
        dsl_create.setWriteTimeoutMs(30000);
        dsl_create.setOverallTimeoutMs(30000);
        return dsl_create._build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File glInfoDataStore$lambda$2(Context context) {
        return ContextExtensionsKt.unityAdsDataStoreFile(context, ServiceProvider.DATA_STORE_GL_INFO);
    }

    private final ByteStringDataSource provideByteStringDataSource(h22 dataStore) {
        return new AndroidByteStringDataSource(dataStore);
    }

    private final h22 provideByteStringDataStore(Context context, ns1 dispatcher, String dataStoreFile) {
        return b.b(new ByteStringSerializer(), null, null, abc.b(dispatcher.plus(rv.b())), new isa(context, dataStoreFile, 0), 4);
    }

    private final JsonStorage provideJsonStorage(StorageManager.StorageType storageType) {
        if (!StorageManager.init(ClientProperties.getApplicationContext())) {
            j2b.h("StorageManager failed to initialize");
            return null;
        }
        Storage storage = StorageManager.getStorage(storageType);
        storage.getClass();
        return storage;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit publicApiJob$lambda$1$lambda$0(DiagnosticEventRepository diagnosticEventRepository, Throwable th) {
        try {
            diagnosticEventRepository.flush();
        } catch (Throwable th2) {
            DeviceLog.error("Failed to flush diagnostic events", th2);
        }
        return Unit.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final File webViewConfigurationDataStore$lambda$3(Context context) {
        return ContextExtensionsKt.unityAdsDataStoreFile(context, ServiceProvider.DATA_STORE_WEBVIEW_CONFIG);
    }

    @NotNull
    public final Context androidContext() {
        Context applicationContext = ClientProperties.getApplicationContext();
        applicationContext.getClass();
        return applicationContext;
    }

    @NotNull
    public final ByteStringDataSource auidDataStore(@NotNull h22 dataStore) {
        dataStore.getClass();
        return provideByteStringDataSource(dataStore);
    }

    @NotNull
    public final ws1 coherenceCoroutineScope(@NotNull ISDKDispatchers dispatchers, @NotNull ps1 errorHandler, @NotNull xh5 parentJob) {
        dispatchers.getClass();
        errorHandler.getClass();
        parentJob.getClass();
        return abc.b(parentJob.plus(dispatchers.getIo()).plus(new ss1(ServiceProvider.NAMED_COHERENCE_SCOPE)).plus(errorHandler));
    }

    @NotNull
    public final ns1 defaultDispatcher() {
        return ow2.a;
    }

    @NotNull
    public final NativeConfigurationOuterClass.NativeConfiguration defaultNativeConfiguration() {
        NativeConfigurationKt.Dsl.Companion companion = NativeConfigurationKt.Dsl.INSTANCE;
        NativeConfigurationOuterClass.NativeConfiguration.Builder builderNewBuilder = NativeConfigurationOuterClass.NativeConfiguration.newBuilder();
        builderNewBuilder.getClass();
        NativeConfigurationKt.Dsl dsl_create = companion._create(builderNewBuilder);
        dsl_create.setAdOperations(getDefaultAdOperations());
        dsl_create.setInitPolicy(getDefaultRequestPolicy());
        dsl_create.setAdPolicy(getDefaultRequestPolicy());
        dsl_create.setOtherPolicy(getDefaultRequestPolicy());
        dsl_create.setOperativeEventPolicy(getDefaultRequestPolicy());
        DiagnosticEventsConfigurationKt.Dsl.Companion companion2 = DiagnosticEventsConfigurationKt.Dsl.INSTANCE;
        NativeConfigurationOuterClass.DiagnosticEventsConfiguration.Builder builderNewBuilder2 = NativeConfigurationOuterClass.DiagnosticEventsConfiguration.newBuilder();
        builderNewBuilder2.getClass();
        DiagnosticEventsConfigurationKt.Dsl dsl_create2 = companion2._create(builderNewBuilder2);
        dsl_create2.setEnabled(true);
        dsl_create2.setMaxBatchSize(10);
        dsl_create2.setMaxBatchIntervalMs(30000);
        dsl_create2.setTtmEnabled(false);
        dsl_create.setDiagnosticEvents(dsl_create2._build());
        FeatureFlagsKt.Dsl.Companion companion3 = FeatureFlagsKt.Dsl.INSTANCE;
        NativeConfigurationOuterClass.FeatureFlags.Builder builderNewBuilder3 = NativeConfigurationOuterClass.FeatureFlags.newBuilder();
        builderNewBuilder3.getClass();
        FeatureFlagsKt.Dsl dsl_create3 = companion3._create(builderNewBuilder3);
        dsl_create3.setBoldSdkNextSessionEnabled(true);
        dsl_create.setFeatureFlags(dsl_create3._build());
        dsl_create.setMaxExtrasSizeKb(4);
        return dsl_create._build();
    }

    @NotNull
    public final ByteStringDataSource gatewayCacheDataStore(@NotNull h22 dataStore) {
        dataStore.getClass();
        return provideByteStringDataSource(dataStore);
    }

    @NotNull
    public final h22 gatewayDataStore(@NotNull Context context, @NotNull ns1 dispatcher) {
        context.getClass();
        dispatcher.getClass();
        return provideByteStringDataStore(context, dispatcher, ServiceProvider.DATA_STORE_GATEWAY_CACHE);
    }

    @NotNull
    public final ws1 getTokenCoroutineScope(@NotNull ISDKDispatchers dispatchers, @NotNull ps1 errorHandler, @NotNull xh5 parentJob) {
        dispatchers.getClass();
        errorHandler.getClass();
        parentJob.getClass();
        return abc.b(parentJob.plus(dispatchers.getDefault()).plus(new ss1(ServiceProvider.NAMED_GET_TOKEN_SCOPE)).plus(errorHandler));
    }

    @NotNull
    public final h22 glInfoDataStore(@NotNull Context context, @NotNull ns1 dispatcher, @NotNull p12 fetchGLInfo) {
        context.getClass();
        dispatcher.getClass();
        fetchGLInfo.getClass();
        return b.b(new ByteStringSerializer(), null, a.b(fetchGLInfo), abc.b(dispatcher.plus(rv.b())), new ib(context, 17), 2);
    }

    @NotNull
    public final h22 iapTransactionDataStore(@NotNull Context context, @NotNull ns1 dispatcher) {
        context.getClass();
        dispatcher.getClass();
        return provideByteStringDataStore(context, dispatcher, ServiceProvider.DATA_STORE_IAP_TRANSACTION);
    }

    @NotNull
    public final ByteStringDataSource idfiDataStore(@NotNull h22 dataStore) {
        dataStore.getClass();
        return provideByteStringDataSource(dataStore);
    }

    @NotNull
    public final ws1 ilrdCoroutineScope(@NotNull ISDKDispatchers dispatchers, @NotNull ps1 errorHandler, @NotNull xh5 parentJob) {
        dispatchers.getClass();
        errorHandler.getClass();
        parentJob.getClass();
        return abc.b(parentJob.plus(dispatchers.getDefault()).plus(new ss1(ServiceProvider.NAMED_ILRD_SCOPE)).plus(errorHandler));
    }

    @NotNull
    public final ws1 initCoroutineScope(@NotNull ISDKDispatchers dispatchers, @NotNull ps1 errorHandler, @NotNull xh5 parentJob) {
        dispatchers.getClass();
        errorHandler.getClass();
        parentJob.getClass();
        return abc.b(parentJob.plus(dispatchers.getDefault()).plus(new ss1(ServiceProvider.NAMED_INIT_SCOPE)).plus(errorHandler));
    }

    @NotNull
    public final ns1 ioDispatcher() {
        pa2 pa2Var = ow2.a;
        return u82.b;
    }

    @NotNull
    public final ws1 lifecycleCoroutineScope(@NotNull ISDKDispatchers dispatchers, @NotNull ps1 errorHandler, @NotNull xh5 parentJob) {
        dispatchers.getClass();
        errorHandler.getClass();
        parentJob.getClass();
        return abc.b(parentJob.plus(dispatchers.getDefault()).plus(new ss1(ServiceProvider.NAMED_LIFECYCLE_SCOPE)).plus(errorHandler));
    }

    @NotNull
    public final ws1 loadCoroutineScope(@NotNull ISDKDispatchers dispatchers, @NotNull ps1 errorHandler, @NotNull xh5 parentJob) {
        dispatchers.getClass();
        errorHandler.getClass();
        parentJob.getClass();
        return abc.b(parentJob.plus(dispatchers.getDefault()).plus(new ss1(ServiceProvider.NAMED_LOAD_SCOPE)).plus(errorHandler));
    }

    @NotNull
    public final ns1 mainDispatcher() {
        pa2 pa2Var = ow2.a;
        return b46.a;
    }

    @NotNull
    public final JsonStorage memoryJsonStorage() {
        return provideJsonStorage(StorageManager.StorageType.MEMORY);
    }

    @NotNull
    public final h22 nativeConfigurationDataStore(@NotNull Context context, @NotNull ns1 dispatcher) {
        context.getClass();
        dispatcher.getClass();
        return provideByteStringDataStore(context, dispatcher, ServiceProvider.DATA_STORE_NATIVE_CONFIG);
    }

    @NotNull
    public final ws1 offerwallSignalsCoroutineScope(@NotNull ISDKDispatchers dispatchers, @NotNull ps1 errorHandler, @NotNull xh5 parentJob) {
        dispatchers.getClass();
        errorHandler.getClass();
        parentJob.getClass();
        return abc.b(parentJob.plus(dispatchers.getDefault()).plus(new ss1(ServiceProvider.NAMED_OFFERWALL_SCOPE)).plus(errorHandler));
    }

    @NotNull
    public final ws1 omidCoroutineScope(@NotNull ISDKDispatchers dispatchers, @NotNull ps1 errorHandler, @NotNull xh5 parentJob) {
        dispatchers.getClass();
        errorHandler.getClass();
        parentJob.getClass();
        return abc.b(parentJob.plus(dispatchers.getDefault()).plus(new ss1(ServiceProvider.NAMED_OMID_SCOPE)).plus(errorHandler));
    }

    @NotNull
    public final h22 privacyDataStore(@NotNull Context context, @NotNull ns1 dispatcher) {
        context.getClass();
        dispatcher.getClass();
        return provideByteStringDataStore(context, dispatcher, ServiceProvider.DATA_STORE_PRIVACY);
    }

    @NotNull
    public final h22 privacyFsmDataStore(@NotNull Context context, @NotNull ns1 dispatcher) {
        context.getClass();
        dispatcher.getClass();
        return provideByteStringDataStore(context, dispatcher, ServiceProvider.DATA_STORE_PRIVACY_FSM);
    }

    @NotNull
    public final JsonStorage privateJsonStorage() {
        return provideJsonStorage(StorageManager.StorageType.PRIVATE);
    }

    @NotNull
    public final xh5 publicApiJob(@NotNull DiagnosticEventRepository diagnosticEventRepository) {
        diagnosticEventRepository.getClass();
        yh5 yh5VarA = c.a();
        yh5VarA.r(new l7a(diagnosticEventRepository, 4));
        return yh5VarA;
    }

    @NotNull
    public final JsonStorage publicJsonStorage() {
        return provideJsonStorage(StorageManager.StorageType.PUBLIC);
    }

    @NotNull
    public final ISDKDispatchers sdkDispatchers() {
        return new SDKDispatchers();
    }

    @NotNull
    public final ws1 showCoroutineScope(@NotNull ISDKDispatchers dispatchers, @NotNull ps1 errorHandler, @NotNull xh5 parentJob) {
        dispatchers.getClass();
        errorHandler.getClass();
        parentJob.getClass();
        return abc.b(parentJob.plus(dispatchers.getDefault()).plus(new ss1(ServiceProvider.NAMED_SHOW_SCOPE)).plus(errorHandler));
    }

    @NotNull
    public final ws1 transactionCoroutineScope(@NotNull ISDKDispatchers dispatchers, @NotNull ps1 errorHandler, @NotNull xh5 parentJob) {
        dispatchers.getClass();
        errorHandler.getClass();
        parentJob.getClass();
        return abc.b(parentJob.plus(dispatchers.getDefault()).plus(new ss1(ServiceProvider.NAMED_TRANSACTION_SCOPE)).plus(errorHandler));
    }

    @NotNull
    public final h22 webViewConfigurationDataStore(@NotNull Context context, @NotNull ns1 dispatcher) {
        context.getClass();
        dispatcher.getClass();
        return b.b(new WebViewConfigurationStoreSerializer(), null, null, abc.b(dispatcher.plus(rv.b())), new ib(context, 18), 4);
    }

    @NotNull
    public final ByteStringDataSource iapTransactionDataStore(@NotNull h22 dataStore) {
        dataStore.getClass();
        return provideByteStringDataSource(dataStore);
    }

    @NotNull
    public final ByteStringDataSource nativeConfigurationDataStore(@NotNull h22 dataStore) {
        dataStore.getClass();
        return provideByteStringDataSource(dataStore);
    }

    @NotNull
    public final ByteStringDataSource privacyDataStore(@NotNull h22 dataStore) {
        dataStore.getClass();
        return provideByteStringDataSource(dataStore);
    }

    @NotNull
    public final ByteStringDataSource privacyFsmDataStore(@NotNull h22 dataStore) {
        dataStore.getClass();
        return provideByteStringDataSource(dataStore);
    }

    @NotNull
    public final ByteStringDataSource glInfoDataStore(@NotNull h22 dataStore) {
        dataStore.getClass();
        return provideByteStringDataSource(dataStore);
    }
}
