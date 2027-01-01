package com.unity3d.ads.core.data.datasource;

import com.google.protobuf.ByteString;
import com.google.protobuf.kotlin.ByteStringsKt;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.UnityAdsInitModuleListener;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.GetInitModuleListeners;
import com.unity3d.ads.core.domain.GetIsModulesInitEnabled;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.ExceptionExtensionsKt;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import defpackage.bn6;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ns1;
import defpackage.px8;
import defpackage.t76;
import defpackage.ws1;
import defpackage.xca;
import defpackage.y02;
import defpackage.yca;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;
import gatewayprotocol.v1.ModuleInitParamsKt;
import gatewayprotocol.v1.ModuleInitParamsOuterClass;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.EmptyList;
import kotlin.collections.builders.ListBuilder;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0096B¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0015¨\u0006\u0016"}, d2 = {"Lcom/unity3d/ads/core/data/datasource/AndroidModuleInitParamsDataSource;", "Lcom/unity3d/ads/core/data/datasource/ModuleInitParamsDataSource;", "Lcom/unity3d/ads/core/domain/GetInitModuleListeners;", "getInitModuleListeners", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "sendDiagnosticEvent", "Lns1;", "ioDispatcher", "Lcom/unity3d/ads/core/domain/GetIsModulesInitEnabled;", "getIsModulesInitEnabled", "<init>", "(Lcom/unity3d/ads/core/domain/GetInitModuleListeners;Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;Lns1;Lcom/unity3d/ads/core/domain/GetIsModulesInitEnabled;)V", "", "Lgatewayprotocol/v1/ModuleInitParamsOuterClass$ModuleInitParams;", "collectInitParams", "()Ljava/util/List;", "invoke", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/unity3d/ads/core/domain/GetInitModuleListeners;", "Lcom/unity3d/ads/core/domain/SendDiagnosticEvent;", "Lns1;", "Lcom/unity3d/ads/core/domain/GetIsModulesInitEnabled;", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AndroidModuleInitParamsDataSource implements ModuleInitParamsDataSource {

    @NotNull
    private final GetInitModuleListeners getInitModuleListeners;

    @NotNull
    private final GetIsModulesInitEnabled getIsModulesInitEnabled;

    @NotNull
    private final ns1 ioDispatcher;

    @NotNull
    private final SendDiagnosticEvent sendDiagnosticEvent;

    /* JADX INFO: renamed from: com.unity3d.ads.core.data.datasource.AndroidModuleInitParamsDataSource$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lws1;", "", "Lgatewayprotocol/v1/ModuleInitParamsOuterClass$ModuleInitParams;", "<anonymous>", "(Lws1;)Ljava/util/List;"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.ads.core.data.datasource.AndroidModuleInitParamsDataSource$invoke$2", f = "AndroidModuleInitParamsDataSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super List<? extends ModuleInitParamsOuterClass.ModuleInitParams>>, Object> {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidModuleInitParamsDataSource.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super List<ModuleInitParamsOuterClass.ModuleInitParams>> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                b.b(obj);
                return AndroidModuleInitParamsDataSource.this.collectInitParams();
            }
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public AndroidModuleInitParamsDataSource(@NotNull GetInitModuleListeners getInitModuleListeners, @NotNull SendDiagnosticEvent sendDiagnosticEvent, @NotNull ns1 ns1Var, @NotNull GetIsModulesInitEnabled getIsModulesInitEnabled) {
        getInitModuleListeners.getClass();
        sendDiagnosticEvent.getClass();
        ns1Var.getClass();
        getIsModulesInitEnabled.getClass();
        this.getInitModuleListeners = getInitModuleListeners;
        this.sendDiagnosticEvent = sendDiagnosticEvent;
        this.ioDispatcher = ns1Var;
        this.getIsModulesInitEnabled = getIsModulesInitEnabled;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<ModuleInitParamsOuterClass.ModuleInitParams> collectInitParams() {
        Object objH;
        Object objH2;
        ListBuilder listBuilderA = kotlin.collections.a.a();
        Map<String, ? extends Object> mapD = kotlin.collections.b.d();
        for (UnityAdsInitModuleListener unityAdsInitModuleListener : this.getInitModuleListeners.invoke()) {
            yca.a.getClass();
            bn6.a.getClass();
            long jB = bn6.b();
            try {
                px8 px8Var = Result.Companion;
                String strModuleName = unityAdsInitModuleListener.moduleName();
                SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_PARAMS_STARTED, (Double) null, t76.c(new Pair("module_name", strModuleName)), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 250, (Object) null);
                byte[] bArrInitParams = unityAdsInitModuleListener.initParams(mapD);
                if (bArrInitParams != null) {
                    ModuleInitParamsKt.Dsl.Companion companion = ModuleInitParamsKt.Dsl.INSTANCE;
                    ModuleInitParamsOuterClass.ModuleInitParams.Builder builderNewBuilder = ModuleInitParamsOuterClass.ModuleInitParams.newBuilder();
                    builderNewBuilder.getClass();
                    ModuleInitParamsKt.Dsl dsl_create = companion._create(builderNewBuilder);
                    dsl_create.setName(strModuleName);
                    dsl_create.setParams(ByteStringsKt.toByteString(bArrInitParams));
                    dsl_create.setClassName(unityAdsInitModuleListener.getClass().getName());
                    listBuilderA.add(dsl_create._build());
                }
                SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_PARAMS_SUCCESS_TIME, Double.valueOf(TimeExtensionsKt.elapsedMillis(new xca(jB))), t76.c(new Pair("module_name", strModuleName)), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
                objH = Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
            if (thM809exceptionOrNullimpl != null) {
                try {
                    objH2 = Result.m806constructorimpl(unityAdsInitModuleListener.moduleName());
                } catch (Throwable th2) {
                    px8 px8Var3 = Result.Companion;
                    objH2 = y02.h(th2);
                }
                if (Result.m812isFailureimpl(objH2)) {
                    objH2 = "";
                }
                SendDiagnosticEvent.DefaultImpls.invoke$default(this.sendDiagnosticEvent, DiagnosticEventRequestOuterClass.DiagnosticEventType.DIAGNOSTIC_EVENT_TYPE_NATIVE_MODULE_INIT_PARAMS_FAILURE_TIME, Double.valueOf(TimeExtensionsKt.elapsedMillis(new xca(jB))), kotlin.collections.b.h(new Pair("module_name", (String) objH2), new Pair("reason", "uncaught_exception"), new Pair("reason_debug", ExceptionExtensionsKt.getShortenedStackTrace$default(thM809exceptionOrNullimpl, 0, 1, null))), (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 248, (Object) null);
            }
        }
        return listBuilderA.build();
    }

    @Override // com.unity3d.ads.core.data.datasource.ModuleInitParamsDataSource
    @Nullable
    public Object invoke(@NotNull Continuation<? super List<ModuleInitParamsOuterClass.ModuleInitParams>> continuation) {
        return !this.getIsModulesInitEnabled.invoke() ? EmptyList.INSTANCE : ki1.S(this.ioDispatcher, new AnonymousClass2(null), continuation);
    }
}
