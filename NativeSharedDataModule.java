package com.newleaf.app.android.victor.cmsrn.bridge.shareddata;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsSharedDataModuleSpec;
import com.tapjoy.TJKeyValueStorageKt;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.d0;
import defpackage.js1;
import defpackage.mj9;
import defpackage.nj9;
import defpackage.ob1;
import defpackage.oj9;
import defpackage.px8;
import defpackage.qb1;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0014\u0010\f\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0014\u0010\r\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0014\u0010\u000e\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\u0011\u001a\u00020\u00102\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\u0012\u001a\u00020\u00102\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\u0013\u001a\u00020\u00102\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\u0014\u001a\u00020\u00102\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0014\u0010\u0015\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0012\u0010\u0016\u001a\u00020\u00102\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\b\u0010\u0017\u001a\u00020\u0010H\u0016J\u0012\u0010\u0018\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\"\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J\u0010\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\tH\u0002J\b\u0010\u001f\u001a\u00020\tH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/newleaf/app/android/victor/cmsrn/bridge/shareddata/NativeSharedDataModule;", "Lcom/newleaf/app/android/victor/cmsrn/spec/NativeCmsSharedDataModuleSpec;", "reactContext", "Lcom/facebook/react/bridge/ReactApplicationContext;", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "runtimeId", "", "getString", "Lcom/facebook/react/bridge/WritableMap;", "request", "Lcom/facebook/react/bridge/ReadableMap;", "getNumber", "getBoolean", "getObject", "setString", "", "setNumber", "setBoolean", "setObject", "remove", "subscribe", "unsubscribe", "invalidate", "readSnapshot", "writeValue", TJKeyValueStorageKt.KEY, "value", "", "emitChangedEvent", HandleInvocationsFromAdViewer.KEY_PAYLOAD, "missingSnapshot", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NativeSharedDataModule extends NativeCmsSharedDataModuleSpec {

    @NotNull
    private final String runtimeId;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeSharedDataModule(@NotNull ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        reactApplicationContext.getClass();
        this.runtimeId = "rt-" + UUID.randomUUID();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void emitChangedEvent(WritableMap payload) {
        try {
            px8 px8Var = Result.Companion;
            emitOnChanged(payload);
            Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }

    private final WritableMap missingSnapshot() {
        return qb1.k(null);
    }

    private final WritableMap readSnapshot(ReadableMap request) {
        AtomicLong atomicLong = qb1.a;
        Pair pairD = qb1.d(request, getReactApplicationContext());
        if (pairD == null) {
            return missingSnapshot();
        }
        String str = (String) pairD.component1();
        nj9 nj9Var = (nj9) pairD.component2();
        nj9Var.getClass();
        str.getClass();
        return qb1.k((mj9) qb1.c.get(qb1.c(nj9Var, str)));
    }

    private final void writeValue(String key, ReadableMap request, Object value) {
        mj9 mj9Var;
        AtomicLong atomicLong = qb1.a;
        nj9 nj9VarE = qb1.e(request, getReactApplicationContext());
        key.getClass();
        synchronized (qb1.b) {
            mj9Var = new mj9(qb1.a.incrementAndGet(), System.currentTimeMillis(), qb1.a(value), "js");
            qb1.c.put(qb1.c(nj9VarE, key), mj9Var);
        }
        qb1.b(nj9VarE, key, false, mj9Var);
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsSharedDataModuleSpec
    @Nullable
    public WritableMap getBoolean(@Nullable ReadableMap request) {
        return readSnapshot(request);
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsSharedDataModuleSpec
    @Nullable
    public WritableMap getNumber(@Nullable ReadableMap request) {
        return readSnapshot(request);
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsSharedDataModuleSpec
    @Nullable
    public WritableMap getObject(@Nullable ReadableMap request) {
        return readSnapshot(request);
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsSharedDataModuleSpec
    @Nullable
    public WritableMap getString(@Nullable ReadableMap request) {
        return readSnapshot(request);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        AtomicLong atomicLong = qb1.a;
        String str = this.runtimeId;
        str.getClass();
        qb1.d.entrySet().removeIf(new ob1(0, new d0(str, 3)));
        super.invalidate();
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsSharedDataModuleSpec
    public void remove(@Nullable ReadableMap request) {
        boolean z;
        AtomicLong atomicLong = qb1.a;
        Pair pairD = qb1.d(request, getReactApplicationContext());
        if (pairD == null) {
            return;
        }
        String str = (String) pairD.component1();
        nj9 nj9Var = (nj9) pairD.component2();
        nj9Var.getClass();
        str.getClass();
        synchronized (qb1.b) {
            z = qb1.c.remove(qb1.c(nj9Var, str)) != null;
        }
        if (z) {
            qb1.b(nj9Var, str, true, new mj9(qb1.a.incrementAndGet(), System.currentTimeMillis(), null, "js"));
        }
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsSharedDataModuleSpec
    public void setBoolean(@Nullable ReadableMap request) {
        String string;
        if (request == null || (string = request.getString(TJKeyValueStorageKt.KEY)) == null) {
            return;
        }
        if (StringsKt.V(string)) {
            string = null;
        }
        if (string != null && request.hasKey("value")) {
            writeValue(string, request, Boolean.valueOf(request.getBoolean("value")));
        }
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsSharedDataModuleSpec
    public void setNumber(@Nullable ReadableMap request) {
        String string;
        if (request == null || (string = request.getString(TJKeyValueStorageKt.KEY)) == null) {
            return;
        }
        if (StringsKt.V(string)) {
            string = null;
        }
        if (string != null && request.hasKey("value")) {
            writeValue(string, request, Double.valueOf(request.getDouble("value")));
        }
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsSharedDataModuleSpec
    public void setObject(@Nullable ReadableMap request) {
        String string;
        ReadableMap map;
        if (request == null || (string = request.getString(TJKeyValueStorageKt.KEY)) == null) {
            return;
        }
        if (StringsKt.V(string)) {
            string = null;
        }
        if (string == null || (map = request.getMap("value")) == null) {
            return;
        }
        writeValue(string, request, qb1.i(map));
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsSharedDataModuleSpec
    public void setString(@Nullable ReadableMap request) {
        String string;
        String string2;
        if (request == null || (string = request.getString(TJKeyValueStorageKt.KEY)) == null) {
            return;
        }
        if (StringsKt.V(string)) {
            string = null;
        }
        if (string == null || (string2 = request.getString("value")) == null) {
            return;
        }
        writeValue(string, request, string2);
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsSharedDataModuleSpec
    @Nullable
    public WritableMap subscribe(@Nullable ReadableMap request) {
        AtomicLong atomicLong = qb1.a;
        Pair pairD = qb1.d(request, getReactApplicationContext());
        if (pairD == null) {
            return null;
        }
        String str = (String) pairD.component1();
        nj9 nj9Var = (nj9) pairD.component2();
        String str2 = this.runtimeId;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this);
        str2.getClass();
        nj9Var.getClass();
        String str3 = "sub-" + UUID.randomUUID();
        qb1.d.put(str3, new oj9(str3, str2, qb1.j(nj9Var), str, anonymousClass1));
        Pair pair = new Pair(str3, str != null ? (mj9) qb1.c.get(qb1.c(nj9Var, str)) : null);
        String str4 = (String) pair.component1();
        mj9 mj9Var = (mj9) pair.component2();
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("subscriptionId", str4);
        writableMapCreateMap.putMap("snapshot", qb1.k(mj9Var));
        return writableMapCreateMap;
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsSharedDataModuleSpec
    public void unsubscribe(@Nullable ReadableMap request) {
        String string;
        if (request == null || (string = request.getString("subscriptionId")) == null) {
            return;
        }
        if (StringsKt.V(string)) {
            string = null;
        }
        if (string == null) {
            return;
        }
        AtomicLong atomicLong = qb1.a;
        qb1.d.remove(string);
    }

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.cmsrn.bridge.shareddata.NativeSharedDataModule$subscribe$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = 48)
    public static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<WritableMap, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, NativeSharedDataModule.class, "emitChangedEvent", "emitChangedEvent(Lcom/facebook/react/bridge/WritableMap;)V", 0);
        }

        public final void invoke(WritableMap writableMap) {
            writableMap.getClass();
            ((NativeSharedDataModule) this.receiver).emitChangedEvent(writableMap);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((WritableMap) obj);
            return Unit.a;
        }
    }
}
