package com.unity3d.services.ads.offerwall;

import com.tapjoy.TJPlacementListener;
import com.tiktok.open.sdk.auth.constants.Keys;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.ads.core.domain.offerwall.OfferwallEventData;
import com.unity3d.services.ads.offerwall.OfferwallAdapterBridge;
import com.unity3d.services.core.log.DeviceLog;
import defpackage.e94;
import defpackage.en8;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.px8;
import defpackage.rj9;
import defpackage.tc7;
import defpackage.wr6;
import defpackage.ws1;
import defpackage.y02;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.a;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.flow.b0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 42\u00020\u0001:\u00014B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u001aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001dR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u001d\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001f0\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R4\u0010)\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00010'j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0001`(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R!\u00100\u001a\b\u0012\u0002\b\u0003\u0018\u00010+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u001b\u00103\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u0010-\u001a\u0004\b2\u0010\u0012¨\u00065"}, d2 = {"Lcom/unity3d/services/ads/offerwall/OfferwallAdapterBridge;", "", "Lws1;", Keys.WebAuth.QUERY_SCOPE, "", "tapjoyClassName", "<init>", "(Lws1;Ljava/lang/String;)V", "Ljava/lang/reflect/InvocationHandler;", "tapjoyPlacementListener", "()Ljava/lang/reflect/InvocationHandler;", "placementObj", "getPlacementName", "(Ljava/lang/Object;)Ljava/lang/String;", HandleInvocationsFromAdViewer.KEY_PLACEMENT_NAME, "getPlacement", "(Ljava/lang/String;)Ljava/lang/Object;", "getVersion", "()Ljava/lang/String;", "", "isConnected", "()Z", "isAdReady", "(Ljava/lang/String;)Z", "", "loadAd", "(Ljava/lang/String;)V", "showAd", "Lws1;", "Ljava/lang/String;", "Lwr6;", "Lcom/unity3d/ads/core/domain/offerwall/OfferwallEventData;", "_offerwallEventFlow", "Lwr6;", "Lrj9;", "offerwallEventFlow", "Lrj9;", "getOfferwallEventFlow", "()Lrj9;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "placementsMap", "Ljava/util/HashMap;", "Ljava/lang/Class;", "tapjoyClass$delegate", "Lkotlin/Lazy;", "getTapjoyClass", "()Ljava/lang/Class;", "tapjoyClass", "cachedVersion$delegate", "getCachedVersion", "cachedVersion", "Companion", "unity-ads_defaultRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class OfferwallAdapterBridge {

    @NotNull
    private static final String TAPJOY_CLASS_NAME = "com.tapjoy.Tapjoy";

    @NotNull
    private static final String UNKNOWN_VERSION = "0.0.0";

    @NotNull
    private final wr6 _offerwallEventFlow;

    /* JADX INFO: renamed from: cachedVersion$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy cachedVersion;

    @NotNull
    private final rj9 offerwallEventFlow;

    @NotNull
    private final HashMap<String, Object> placementsMap;

    @NotNull
    private final ws1 scope;

    /* JADX INFO: renamed from: tapjoyClass$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy tapjoyClass;

    @NotNull
    private final String tapjoyClassName;

    /* JADX INFO: renamed from: com.unity3d.services.ads.offerwall.OfferwallAdapterBridge$showAd$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.unity3d.services.ads.offerwall.OfferwallAdapterBridge$showAd$1", f = "OfferwallAdapterBridge.kt", i = {}, l = {59}, m = "invokeSuspend", n = {}, s = {})
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $placementName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$placementName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return OfferwallAdapterBridge.this.new AnonymousClass1(this.$placementName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                b.b(obj);
                wr6 wr6Var = OfferwallAdapterBridge.this._offerwallEventFlow;
                OfferwallEventData offerwallEventData = new OfferwallEventData(OfferwallEvent.SHOW_FAILED, this.$placementName, null, null, 12, null);
                this.label = 1;
                if (wr6Var.emit(offerwallEventData, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
            }
            return Unit.a;
        }
    }

    public OfferwallAdapterBridge(@NotNull ws1 ws1Var, @NotNull String str) {
        ws1Var.getClass();
        str.getClass();
        this.scope = ws1Var;
        this.tapjoyClassName = str;
        final int i2 = 0;
        b0 b0VarD = e94.d(0, 0, null, 7);
        this._offerwallEventFlow = b0VarD;
        this.offerwallEventFlow = new en8(b0VarD);
        this.placementsMap = new HashMap<>();
        this.tapjoyClass = a.b(new Function0(this) { // from class: sc7
            public final /* synthetic */ OfferwallAdapterBridge b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                OfferwallAdapterBridge offerwallAdapterBridge = this.b;
                switch (i3) {
                    case 0:
                        return OfferwallAdapterBridge.tapjoyClass_delegate$lambda$1(offerwallAdapterBridge);
                    default:
                        return OfferwallAdapterBridge.cachedVersion_delegate$lambda$3(offerwallAdapterBridge);
                }
            }
        });
        final int i3 = 1;
        this.cachedVersion = a.b(new Function0(this) { // from class: sc7
            public final /* synthetic */ OfferwallAdapterBridge b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                OfferwallAdapterBridge offerwallAdapterBridge = this.b;
                switch (i4) {
                    case 0:
                        return OfferwallAdapterBridge.tapjoyClass_delegate$lambda$1(offerwallAdapterBridge);
                    default:
                        return OfferwallAdapterBridge.cachedVersion_delegate$lambda$3(offerwallAdapterBridge);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String cachedVersion_delegate$lambda$3(OfferwallAdapterBridge offerwallAdapterBridge) {
        Object objH;
        Method declaredMethod;
        try {
            px8 px8Var = Result.Companion;
            Class<?> tapjoyClass = offerwallAdapterBridge.getTapjoyClass();
            objH = Result.m806constructorimpl((String) ((tapjoyClass == null || (declaredMethod = tapjoyClass.getDeclaredMethod("getVersion", null)) == null) ? null : declaredMethod.invoke(null, null)));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        String str = (String) (Result.m812isFailureimpl(objH) ? null : objH);
        return str == null ? UNKNOWN_VERSION : str;
    }

    private final String getCachedVersion() {
        return (String) this.cachedVersion.getValue();
    }

    private final Object getPlacement(String placementName) {
        return Class.forName(this.tapjoyClassName).getDeclaredMethod("getPlacement", String.class, TJPlacementListener.class).invoke(null, placementName, Proxy.newProxyInstance(TJPlacementListener.class.getClassLoader(), new Class[]{TJPlacementListener.class}, tapjoyPlacementListener()));
    }

    private final String getPlacementName(Object placementObj) {
        return (String) placementObj.getClass().getDeclaredMethod("getName", null).invoke(placementObj, null);
    }

    private final Class<?> getTapjoyClass() {
        return (Class) this.tapjoyClass.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Class tapjoyClass_delegate$lambda$1(OfferwallAdapterBridge offerwallAdapterBridge) {
        Object objH;
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(Class.forName(offerwallAdapterBridge.tapjoyClassName));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = null;
        }
        return (Class) objH;
    }

    private final InvocationHandler tapjoyPlacementListener() {
        return new tc7(this, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Object tapjoyPlacementListener$lambda$5(OfferwallAdapterBridge offerwallAdapterBridge, Object obj, Method method, Object[] objArr) {
        String name = method.getName();
        if (name != null) {
            switch (name.hashCode()) {
                case -1508301783:
                    if (name.equals("onContentReady")) {
                        Object obj2 = objArr[0];
                        obj2.getClass();
                        String placementName = offerwallAdapterBridge.getPlacementName(obj2);
                        DeviceLog.debug("Placement content ready: " + placementName);
                        ki1.C(offerwallAdapterBridge.scope, null, null, new OfferwallAdapterBridge$tapjoyPlacementListener$1$3(offerwallAdapterBridge, placementName, null), 3);
                    }
                    break;
                case -1482787952:
                    if (name.equals("onContentDismiss")) {
                        Object obj3 = objArr[0];
                        obj3.getClass();
                        String placementName2 = offerwallAdapterBridge.getPlacementName(obj3);
                        DeviceLog.debug("Placement content dismissed: " + placementName2);
                        ki1.C(offerwallAdapterBridge.scope, null, null, new OfferwallAdapterBridge$tapjoyPlacementListener$1$5(offerwallAdapterBridge, placementName2, null), 3);
                        return null;
                    }
                    break;
                case 89925559:
                    if (name.equals("onContentShow")) {
                        Object obj4 = objArr[0];
                        obj4.getClass();
                        String placementName3 = offerwallAdapterBridge.getPlacementName(obj4);
                        DeviceLog.debug("Placement content shown: " + placementName3);
                        ki1.C(offerwallAdapterBridge.scope, null, null, new OfferwallAdapterBridge$tapjoyPlacementListener$1$4(offerwallAdapterBridge, placementName3, null), 3);
                        return null;
                    }
                    break;
                case 1356881459:
                    if (name.equals("onRequestSuccess")) {
                        Object obj5 = objArr[0];
                        obj5.getClass();
                        String placementName4 = offerwallAdapterBridge.getPlacementName(obj5);
                        Boolean bool = (Boolean) obj5.getClass().getDeclaredMethod("isContentAvailable", null).invoke(obj5, null);
                        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                        DeviceLog.debug("Placement request succeeded: " + placementName4 + " - isContentAvailable: " + zBooleanValue);
                        ki1.C(offerwallAdapterBridge.scope, null, null, new OfferwallAdapterBridge$tapjoyPlacementListener$1$1(zBooleanValue, offerwallAdapterBridge, placementName4, null), 3);
                        return null;
                    }
                    break;
                case 2137477050:
                    if (name.equals("onRequestFailure")) {
                        Object obj6 = objArr[0];
                        obj6.getClass();
                        String placementName5 = offerwallAdapterBridge.getPlacementName(obj6);
                        offerwallAdapterBridge.placementsMap.remove(placementName5 == null ? "" : placementName5);
                        Object obj7 = objArr[1];
                        DeviceLog.error("Placement request failed: " + placementName5 + " - errorCode: " + ((Integer) obj7.getClass().getField("code").get(obj7)) + ", errorMessage: " + ((String) obj7.getClass().getField("message").get(obj7)));
                        ki1.C(offerwallAdapterBridge.scope, null, null, new OfferwallAdapterBridge$tapjoyPlacementListener$1$2(offerwallAdapterBridge, placementName5, null), 3);
                        return null;
                    }
                    break;
            }
        }
        return null;
    }

    @NotNull
    public final rj9 getOfferwallEventFlow() {
        return this.offerwallEventFlow;
    }

    @NotNull
    public final String getVersion() {
        return getCachedVersion();
    }

    public final boolean isAdReady(@NotNull String placementName) {
        placementName.getClass();
        Object placement = getPlacement(placementName);
        Method declaredMethod = placement != null ? placement.getClass().getDeclaredMethod("isContentReady", null) : null;
        Boolean bool = (Boolean) (declaredMethod != null ? declaredMethod.invoke(placement, null) : null);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final boolean isConnected() {
        Object objH;
        Method declaredMethod;
        try {
            px8 px8Var = Result.Companion;
            Class<?> tapjoyClass = getTapjoyClass();
            objH = Result.m806constructorimpl((Boolean) ((tapjoyClass == null || (declaredMethod = tapjoyClass.getDeclaredMethod("isConnected", null)) == null) ? null : declaredMethod.invoke(null, null)));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Boolean bool = (Boolean) (Result.m812isFailureimpl(objH) ? null : objH);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final void loadAd(@NotNull String placementName) throws IllegalAccessException, InvocationTargetException {
        placementName.getClass();
        Object placement = getPlacement(placementName);
        this.placementsMap.put(placementName, placement);
        Method declaredMethod = placement != null ? placement.getClass().getDeclaredMethod("requestContent", null) : null;
        if (declaredMethod != null) {
            declaredMethod.invoke(placement, null);
        }
    }

    public final void showAd(@NotNull String placementName) throws IllegalAccessException, InvocationTargetException {
        placementName.getClass();
        Object obj = this.placementsMap.get(placementName);
        Method declaredMethod = obj != null ? obj.getClass().getDeclaredMethod("isContentAvailable", null) : null;
        Boolean bool = (Boolean) (declaredMethod != null ? declaredMethod.invoke(obj, null) : null);
        if (bool != null ? bool.booleanValue() : false) {
            Method declaredMethod2 = obj != null ? obj.getClass().getDeclaredMethod("showContent", null) : null;
            if (declaredMethod2 != null) {
                declaredMethod2.invoke(obj, null);
            }
        } else {
            ki1.C(this.scope, null, null, new AnonymousClass1(placementName, null), 3);
        }
        this.placementsMap.remove(placementName);
    }

    public /* synthetic */ OfferwallAdapterBridge(ws1 ws1Var, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(ws1Var, (i2 & 2) != 0 ? TAPJOY_CLASS_NAME : str);
    }
}
