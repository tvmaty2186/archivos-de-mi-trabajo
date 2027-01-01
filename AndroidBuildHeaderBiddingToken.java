package com.unity3d.ads.core.domain;

import com.unity3d.ads.TokenConfiguration;
import com.unity3d.ads.core.configuration.MediationTraitsMetadataReader;
import com.unity3d.ads.core.data.manager.OfferwallManager;
import com.unity3d.ads.core.data.repository.CampaignRepository;
import com.unity3d.ads.core.data.repository.DeviceInfoRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.data.repository.TcfRepository;
import com.unity3d.ads.core.domain.coherence.CoherenceLibraryManager;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.abc;
import defpackage.ws1;
import gatewayprotocol.v1.HeaderBiddingTokenOuterClass;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0000\u0018\u00002\u00020\u0001B\u009f\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J\"\u0010/\u001a\u00020.2\u0006\u0010+\u001a\u00020*2\b\u0010-\u001a\u0004\u0018\u00010,H\u0096B¢\u0006\u0004\b/\u00100R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00102R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00103R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00104R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00105R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00106R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00107R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u00108R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u00109R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010:R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010;R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010<R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010=R\u0014\u0010\u001d\u001a\u00020\u001c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010>R\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010?R\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010@R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010AR\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010BR\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010C¨\u0006D"}, d2 = {"Lcom/unity3d/ads/core/domain/AndroidBuildHeaderBiddingToken;", "Lcom/unity3d/ads/core/domain/BuildHeaderBiddingToken;", "Lcom/unity3d/ads/core/domain/GetByteStringId;", "generateId", "Lcom/unity3d/ads/core/domain/GetClientInfo;", "getClientInfo", "Lcom/unity3d/ads/core/domain/GetSharedDataTimestamps;", "getTimestamps", "Lcom/unity3d/ads/core/domain/GetLimitedSessionToken;", "getLimitedSessionToken", "Lcom/unity3d/ads/core/domain/GetInitializationData;", "getInitializationData", "Lcom/unity3d/ads/core/domain/GetInitializationState;", "getInitializationState", "Lcom/unity3d/ads/core/domain/AwaitInitialization;", "awaitInitialization", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "deviceInfoRepository", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "sessionRepository", "Lcom/unity3d/ads/core/data/repository/CampaignRepository;", "campaignRepository", "Lcom/unity3d/ads/core/data/repository/TcfRepository;", "tcfRepository", "Lcom/unity3d/ads/core/domain/AndroidTestDataInfo;", "testDataInfo", "Lcom/unity3d/ads/core/data/manager/OfferwallManager;", "offerwallManager", "Lcom/unity3d/ads/core/domain/MediationInfoConverter;", "mediationInfoConverter", "Lcom/unity3d/ads/core/configuration/MediationTraitsMetadataReader;", "mediationTraitsMetadataReader", "Lcom/unity3d/ads/core/domain/WarmNonInitSignals;", "warmNonInitSignals", "Lcom/unity3d/ads/core/domain/ShouldUseFastInit;", "shouldUseFastInit", "Lws1;", "deviceInfoScope", "Lcom/unity3d/ads/core/domain/coherence/CoherenceLibraryManager;", "coherenceLibraryManager", "<init>", "(Lcom/unity3d/ads/core/domain/GetByteStringId;Lcom/unity3d/ads/core/domain/GetClientInfo;Lcom/unity3d/ads/core/domain/GetSharedDataTimestamps;Lcom/unity3d/ads/core/domain/GetLimitedSessionToken;Lcom/unity3d/ads/core/domain/GetInitializationData;Lcom/unity3d/ads/core/domain/GetInitializationState;Lcom/unity3d/ads/core/domain/AwaitInitialization;Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;Lcom/unity3d/ads/core/data/repository/SessionRepository;Lcom/unity3d/ads/core/data/repository/CampaignRepository;Lcom/unity3d/ads/core/data/repository/TcfRepository;Lcom/unity3d/ads/core/domain/AndroidTestDataInfo;Lcom/unity3d/ads/core/data/manager/OfferwallManager;Lcom/unity3d/ads/core/domain/MediationInfoConverter;Lcom/unity3d/ads/core/configuration/MediationTraitsMetadataReader;Lcom/unity3d/ads/core/domain/WarmNonInitSignals;Lcom/unity3d/ads/core/domain/ShouldUseFastInit;Lws1;Lcom/unity3d/ads/core/domain/coherence/CoherenceLibraryManager;)V", "", "tokenNumber", "Lcom/unity3d/ads/TokenConfiguration;", "tokenConfiguration", "Lgatewayprotocol/v1/HeaderBiddingTokenOuterClass$HeaderBiddingToken;", "invoke", "(ILcom/unity3d/ads/TokenConfiguration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/unity3d/ads/core/domain/GetByteStringId;", "Lcom/unity3d/ads/core/domain/GetClientInfo;", "Lcom/unity3d/ads/core/domain/GetSharedDataTimestamps;", "Lcom/unity3d/ads/core/domain/GetLimitedSessionToken;", "Lcom/unity3d/ads/core/domain/GetInitializationData;", "Lcom/unity3d/ads/core/domain/GetInitializationState;", "Lcom/unity3d/ads/core/domain/AwaitInitialization;", "Lcom/unity3d/ads/core/data/repository/DeviceInfoRepository;", "Lcom/unity3d/ads/core/data/repository/SessionRepository;", "Lcom/unity3d/ads/core/data/repository/CampaignRepository;", "Lcom/unity3d/ads/core/data/repository/TcfRepository;", "Lcom/unity3d/ads/core/domain/AndroidTestDataInfo;", "Lcom/unity3d/ads/core/data/manager/OfferwallManager;", "Lcom/unity3d/ads/core/domain/MediationInfoConverter;", "Lcom/unity3d/ads/core/configuration/MediationTraitsMetadataReader;", "Lcom/unity3d/ads/core/domain/WarmNonInitSignals;", "Lcom/unity3d/ads/core/domain/ShouldUseFastInit;", "Lws1;", "Lcom/unity3d/ads/core/domain/coherence/CoherenceLibraryManager;", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidBuildHeaderBiddingToken implements BuildHeaderBiddingToken {

    @NotNull
    private final AwaitInitialization awaitInitialization;

    @NotNull
    private final CampaignRepository campaignRepository;

    @NotNull
    private final CoherenceLibraryManager coherenceLibraryManager;

    @NotNull
    private final DeviceInfoRepository deviceInfoRepository;

    @NotNull
    private final ws1 deviceInfoScope;

    @NotNull
    private final GetByteStringId generateId;

    @NotNull
    private final GetClientInfo getClientInfo;

    @NotNull
    private final GetInitializationData getInitializationData;

    @NotNull
    private final GetInitializationState getInitializationState;

    @NotNull
    private final GetLimitedSessionToken getLimitedSessionToken;

    @NotNull
    private final GetSharedDataTimestamps getTimestamps;

    @NotNull
    private final MediationInfoConverter mediationInfoConverter;

    @NotNull
    private final MediationTraitsMetadataReader mediationTraitsMetadataReader;

    @NotNull
    private final OfferwallManager offerwallManager;

    @NotNull
    private final SessionRepository sessionRepository;

    @NotNull
    private final ShouldUseFastInit shouldUseFastInit;

    @NotNull
    private final TcfRepository tcfRepository;

    @NotNull
    private final AndroidTestDataInfo testDataInfo;

    @NotNull
    private final WarmNonInitSignals warmNonInitSignals;

    /* JADX INFO: renamed from: com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Lgatewayprotocol/v1/HeaderBiddingTokenOuterClass$HeaderBiddingToken;", "<anonymous>", "(Lws1;)Lgatewayprotocol/v1/HeaderBiddingTokenOuterClass$HeaderBiddingToken;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken$invoke$2", f = "AndroidBuildHeaderBiddingToken.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 5, 5, 6, 6, 7, 8}, l = {93, 101, 101, 102, 105, 115, Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, 120, 120}, m = "invokeSuspend", n = {"currentTokenCounters", "pendingClientInfo", "pendingDynamicDeviceInfo", "pendingStaticDeviceInfo", "$this$invokeSuspend_u24lambda_u2412", "startTime", "tokenTimeoutMs", "pendingDynamicDeviceInfo", "pendingStaticDeviceInfo", "$this$invokeSuspend_u24lambda_u2412", "startTime", "tokenTimeoutMs", "pendingDynamicDeviceInfo", "pendingStaticDeviceInfo", "$this$invokeSuspend_u24lambda_u2412", "startTime", "tokenTimeoutMs", "pendingStaticDeviceInfo", "$this$invokeSuspend_u24lambda_u2412", "startTime", "tokenTimeoutMs", "pendingStaticDeviceInfo", "$this$invokeSuspend_u24lambda_u2412", "pendingStaticDeviceInfo", "$this$invokeSuspend_u24lambda_u2412", "pendingStaticDeviceInfo", "$this$invokeSuspend_u24lambda_u2412", "$this$invokeSuspend_u24lambda_u2412", "$this$invokeSuspend_u24lambda_u2412"}, s = {"L$0", "L$1", "L$2", "L$3", "L$6", "J$0", "I$0", "L$0", "L$1", "L$4", "J$0", "I$0", "L$0", "L$1", "L$4", "J$0", "I$0", "L$0", "L$3", "J$0", "I$0", "L$0", "L$3", "L$0", "L$3", "L$0", "L$3", "L$2", "L$2"})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super HeaderBiddingTokenOuterClass.HeaderBiddingToken>, Object> {
        final /* synthetic */ TokenConfiguration $tokenConfiguration;
        final /* synthetic */ int $tokenNumber;
        int I$0;
        long J$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i2, TokenConfiguration tokenConfiguration, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$tokenNumber = i2;
            this.$tokenConfiguration = tokenConfiguration;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = AndroidBuildHeaderBiddingToken.this.new AnonymousClass2(this.$tokenNumber, this.$tokenConfiguration, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super HeaderBiddingTokenOuterClass.HeaderBiddingToken> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:107:0x043c  */
        /* JADX WARN: Code duplicated, block: B:110:0x0456  */
        /* JADX WARN: Code duplicated, block: B:113:0x0462  */
        /* JADX WARN: Code duplicated, block: B:116:0x0477  */
        /* JADX WARN: Code duplicated, block: B:120:0x047f  */
        /* JADX WARN: Code duplicated, block: B:121:0x0482  */
        /* JADX WARN: Code duplicated, block: B:125:0x049d  */
        /* JADX WARN: Code duplicated, block: B:128:0x04ad  */
        /* JADX WARN: Code duplicated, block: B:130:0x04ba  */
        /* JADX WARN: Code duplicated, block: B:134:0x04de  */
        /* JADX WARN: Code duplicated, block: B:139:0x04fa  */
        /* JADX WARN: Code duplicated, block: B:54:0x02ad  */
        /* JADX WARN: Code duplicated, block: B:57:0x02bc  */
        /* JADX WARN: Code duplicated, block: B:60:0x02ec  */
        /* JADX WARN: Code duplicated, block: B:63:0x030b  */
        /* JADX WARN: Code duplicated, block: B:66:0x0312  */
        /* JADX WARN: Code duplicated, block: B:67:0x0317  */
        /* JADX WARN: Code duplicated, block: B:69:0x031e  */
        /* JADX WARN: Code duplicated, block: B:76:0x0351  */
        /* JADX WARN: Code duplicated, block: B:79:0x036c  */
        /* JADX WARN: Code duplicated, block: B:83:0x037a  */
        /* JADX WARN: Code duplicated, block: B:84:0x037b A[PHI: r2 r3 r7 r9 r10 r11 r12
          0x037b: PHI (r2v15 int) = (r2v12 int), (r2v18 int) binds: [B:83:0x037a, B:81:0x036f] A[DONT_GENERATE, DONT_INLINE]
          0x037b: PHI (r3v13 gatewayprotocol.v1.HeaderBiddingTokenKt$Dsl) = (r3v8 gatewayprotocol.v1.HeaderBiddingTokenKt$Dsl), (r3v21 gatewayprotocol.v1.HeaderBiddingTokenKt$Dsl) binds: [B:83:0x037a, B:81:0x036f] A[DONT_GENERATE, DONT_INLINE]
          0x037b: PHI (r7v9 long) = (r7v6 long), (r7v20 long) binds: [B:83:0x037a, B:81:0x036f] A[DONT_GENERATE, DONT_INLINE]
          0x037b: PHI (r9v29 gatewayprotocol.v1.HeaderBiddingTokenKt$Dsl) = (r9v23 gatewayprotocol.v1.HeaderBiddingTokenKt$Dsl), (r9v31 gatewayprotocol.v1.HeaderBiddingTokenKt$Dsl) binds: [B:83:0x037a, B:81:0x036f] A[DONT_GENERATE, DONT_INLINE]
          0x037b: PHI (r10v35 gatewayprotocol.v1.HeaderBiddingTokenKt$Dsl) = (r10v31 gatewayprotocol.v1.HeaderBiddingTokenKt$Dsl), (r10v37 gatewayprotocol.v1.HeaderBiddingTokenKt$Dsl) binds: [B:83:0x037a, B:81:0x036f] A[DONT_GENERATE, DONT_INLINE]
          0x037b: PHI (r11v21 com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken) = 
          (r11v17 com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken)
          (r11v23 com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken)
         binds: [B:83:0x037a, B:81:0x036f] A[DONT_GENERATE, DONT_INLINE]
          0x037b: PHI (r12v47 mc2) = (r12v43 mc2), (r12v49 mc2) binds: [B:83:0x037a, B:81:0x036f] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:87:0x0395  */
        /* JADX WARN: Code duplicated, block: B:97:0x0404  */
        /* JADX WARN: Code duplicated, block: B:99:0x040e  */
        /* JADX WARN: Code restructure failed: missing block: B:71:0x0342, code lost:
        
            if (r4 == r1) goto L124;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r9v44, types: [mc2] */
        /* JADX WARN: Type inference failed for: r9v47 */
        /* JADX WARN: Type inference failed for: r9v48 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r18) {
            /*
                Method dump skipped, instruction units count: 1326
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public AndroidBuildHeaderBiddingToken(@NotNull GetByteStringId getByteStringId, @NotNull GetClientInfo getClientInfo, @NotNull GetSharedDataTimestamps getSharedDataTimestamps, @NotNull GetLimitedSessionToken getLimitedSessionToken, @NotNull GetInitializationData getInitializationData, @NotNull GetInitializationState getInitializationState, @NotNull AwaitInitialization awaitInitialization, @NotNull DeviceInfoRepository deviceInfoRepository, @NotNull SessionRepository sessionRepository, @NotNull CampaignRepository campaignRepository, @NotNull TcfRepository tcfRepository, @NotNull AndroidTestDataInfo androidTestDataInfo, @NotNull OfferwallManager offerwallManager, @NotNull MediationInfoConverter mediationInfoConverter, @NotNull MediationTraitsMetadataReader mediationTraitsMetadataReader, @NotNull WarmNonInitSignals warmNonInitSignals, @NotNull ShouldUseFastInit shouldUseFastInit, @NotNull ws1 ws1Var, @NotNull CoherenceLibraryManager coherenceLibraryManager) {
        getByteStringId.getClass();
        getClientInfo.getClass();
        getSharedDataTimestamps.getClass();
        getLimitedSessionToken.getClass();
        getInitializationData.getClass();
        getInitializationState.getClass();
        awaitInitialization.getClass();
        deviceInfoRepository.getClass();
        sessionRepository.getClass();
        campaignRepository.getClass();
        tcfRepository.getClass();
        androidTestDataInfo.getClass();
        offerwallManager.getClass();
        mediationInfoConverter.getClass();
        mediationTraitsMetadataReader.getClass();
        warmNonInitSignals.getClass();
        shouldUseFastInit.getClass();
        ws1Var.getClass();
        coherenceLibraryManager.getClass();
        this.generateId = getByteStringId;
        this.getClientInfo = getClientInfo;
        this.getTimestamps = getSharedDataTimestamps;
        this.getLimitedSessionToken = getLimitedSessionToken;
        this.getInitializationData = getInitializationData;
        this.getInitializationState = getInitializationState;
        this.awaitInitialization = awaitInitialization;
        this.deviceInfoRepository = deviceInfoRepository;
        this.sessionRepository = sessionRepository;
        this.campaignRepository = campaignRepository;
        this.tcfRepository = tcfRepository;
        this.testDataInfo = androidTestDataInfo;
        this.offerwallManager = offerwallManager;
        this.mediationInfoConverter = mediationInfoConverter;
        this.mediationTraitsMetadataReader = mediationTraitsMetadataReader;
        this.warmNonInitSignals = warmNonInitSignals;
        this.shouldUseFastInit = shouldUseFastInit;
        this.deviceInfoScope = ws1Var;
        this.coherenceLibraryManager = coherenceLibraryManager;
    }

    @Override // com.unity3d.ads.core.domain.BuildHeaderBiddingToken
    @Nullable
    public Object invoke(int i2, @Nullable TokenConfiguration tokenConfiguration, @NotNull Continuation<? super HeaderBiddingTokenOuterClass.HeaderBiddingToken> continuation) {
        return abc.v(new AnonymousClass2(i2, tokenConfiguration, null), continuation);
    }
}
