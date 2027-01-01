package com.newleaf.app.android.victor.cmsrn.bridge.userinfo;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.WritableMap;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsAccountModuleSpec;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.util.c;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.j2b;
import defpackage.lx6;
import defpackage.m55;
import defpackage.oya;
import defpackage.qc4;
import defpackage.rv;
import defpackage.ws1;
import defpackage.xxa;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00102\u00020\u0001:\u0001\u0011B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u0007*\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/newleaf/app/android/victor/cmsrn/bridge/userinfo/NativeUserInfoModule;", "Lcom/newleaf/app/android/victor/cmsrn/spec/NativeCmsAccountModuleSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", "Lcom/facebook/react/bridge/WritableMap;", "toWritableMap", "(Ljava/lang/Object;)Lcom/facebook/react/bridge/WritableMap;", "getUserInfo", "()Lcom/facebook/react/bridge/WritableMap;", "getABValues", "", "updateAccount", "()V", "Companion", "lx6", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NativeUserInfoModule extends NativeCmsAccountModuleSpec {

    @NotNull
    public static final lx6 Companion = new lx6();

    @NotNull
    private static final String KEY_TEST_GROUP = "test_group";

    @NotNull
    private static final String USER_INFO_API = "api/video/user/getUserInfo";

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.cmsrn.bridge.userinfo.NativeUserInfoModule$updateAccount$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/net/exception/ErrException;"}, k = 3, mv = {2, 3, 0}, xi = 48)
    @DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.bridge.userinfo.NativeUserInfoModule$updateAccount$1", f = "NativeUserInfoModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ErrException, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ErrException errException, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(errException, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ErrException errException = (ErrException) this.L$0;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
            rv.B("--NativeUserInfoModule updateAccount exception=" + errException.getMessage() + "--");
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.cmsrn.bridge.userinfo.NativeUserInfoModule$updateAccount$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.bridge.userinfo.NativeUserInfoModule$updateAccount$2", f = "NativeUserInfoModule.kt", i = {1, 1, 1, 1}, l = {51, Sdk.SDKMetric.SDKMetricType.BANNER_SIZE_NEGOTIATED_VALUE}, m = "invokeSuspend", n = {"resp", "$completion$iv", "$i$a$-let-NativeUserInfoModule$updateAccount$2$1", "$i$f$runOnMain"}, nl = {52, 78}, s = {"L$0", "L$1", "I$0", "I$1"}, v = 2)
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:16:0x0068, code lost:
        
            if (defpackage.ki1.S(r1, r4, r7) == r0) goto L17;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L25
                if (r1 == r4) goto L21
                if (r1 != r3) goto L1b
                java.lang.Object r0 = r7.L$1
                com.newleaf.app.android.victor.cmsrn.bridge.userinfo.NativeUserInfoModule$updateAccount$2 r0 = (com.newleaf.app.android.victor.cmsrn.bridge.userinfo.NativeUserInfoModule.AnonymousClass2) r0
                java.lang.Object r7 = r7.L$0
                com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
                kotlin.b.b(r8)
                goto L6b
            L1b:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.j2b.h(r7)
                return r2
            L21:
                kotlin.b.b(r8)
                goto L40
            L25:
                kotlin.b.b(r8)
                n3b r8 = defpackage.qp.c()
                r8.getClass()
                com.newleaf.app.android.victor.manager.l r1 = defpackage.xxa.a
                long r5 = r1.z()
                r7.label = r4
                java.lang.String r1 = "1"
                java.lang.Object r8 = r8.k0(r5, r1, r7)
                if (r8 != r0) goto L40
                goto L6a
            L40:
                com.newleaf.app.android.victor.base.BaseResp r8 = (com.newleaf.app.android.victor.base.BaseResp) r8
                boolean r1 = r8.isResponceOk()
                if (r1 == 0) goto L6b
                pa2 r1 = defpackage.ow2.a
                yg4 r1 = defpackage.b46.a
                com.newleaf.app.android.victor.cmsrn.bridge.userinfo.NativeUserInfoModule$updateAccount$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 r4 = new com.newleaf.app.android.victor.cmsrn.bridge.userinfo.NativeUserInfoModule$updateAccount$2$invokeSuspend$lambda$0$$inlined$runOnMain$1
                r4.<init>(r2, r8)
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
                r7.L$0 = r8
                java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r7.L$1 = r8
                r8 = 0
                r7.I$0 = r8
                r7.I$1 = r8
                r7.label = r3
                java.lang.Object r7 = defpackage.ki1.S(r1, r4, r7)
                if (r7 != r0) goto L6b
            L6a:
                return r0
            L6b:
                kotlin.Unit r7 = kotlin.Unit.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.cmsrn.bridge.userinfo.NativeUserInfoModule.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeUserInfoModule(@NotNull ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        reactApplicationContext.getClass();
    }

    private final WritableMap toWritableMap(Object obj) {
        JsonElement jsonTree = qc4.a.toJsonTree(obj);
        JsonObject jsonObject = jsonTree instanceof JsonObject ? (JsonObject) jsonTree : null;
        WritableMap writableMapCreateMap = Arguments.createMap();
        if (jsonObject != null) {
            Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObject.entrySet();
            setEntrySet.getClass();
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                entry.getClass();
                String str = (String) entry.getKey();
                JsonElement jsonElement = (JsonElement) entry.getValue();
                str.getClass();
                oya.n(writableMapCreateMap, str, jsonElement);
            }
        }
        return writableMapCreateMap;
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsAccountModuleSpec
    @NotNull
    public WritableMap getABValues() {
        JsonObject jsonObject = new JsonObject();
        Gson gson = qc4.a;
        UserInfo userInfoB = xxa.a.B();
        jsonObject.add(KEY_TEST_GROUP, gson.toJsonTree(userInfoB != null ? userInfoB.getTest_group() : null));
        WritableMap writableMapCreateMap = Arguments.createMap();
        Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObject.entrySet();
        setEntrySet.getClass();
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            entry.getClass();
            String str = (String) entry.getKey();
            JsonElement jsonElement = (JsonElement) entry.getValue();
            str.getClass();
            oya.n(writableMapCreateMap, str, jsonElement);
        }
        return writableMapCreateMap;
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsAccountModuleSpec
    @NotNull
    public WritableMap getUserInfo() {
        return toWritableMap(xxa.a.B());
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsAccountModuleSpec
    public void updateAccount() {
        Lazy lazy = c.a;
        c.c(null, USER_INFO_API, new AnonymousClass1(null), new AnonymousClass2(null));
    }
}
