package com.newleaf.app.android.victor.cmsrn.bridge.network;

import androidx.core.app.NotificationCompat;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.BaseJavaModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableMap;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.cmsrn.spec.NativeCmsNetworkModuleSpec;
import com.newleaf.app.android.victor.util.c;
import com.tapjoy.TJKeyValueStorageKt;
import defpackage.dd1;
import defpackage.l2c;
import defpackage.ow6;
import defpackage.oya;
import defpackage.pw6;
import defpackage.qw6;
import defpackage.sw6;
import defpackage.t76;
import defpackage.tw6;
import defpackage.uw6;
import defpackage.vw6;
import defpackage.ws1;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001cB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u0004\u0018\u00010\u000e*\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0012\u001a\u0004\u0018\u00010\r*\u0004\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0016\u001a\u00020\u00192\b\u0010\u0016\u001a\u0004\u0018\u00010\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0016\u0010\u001a¨\u0006\u001d"}, d2 = {"Lcom/newleaf/app/android/victor/cmsrn/bridge/network/NativeNetworkModule;", "Lcom/newleaf/app/android/victor/cmsrn/spec/NativeCmsNetworkModuleSpec;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "", NotificationCompat.CATEGORY_STATUS, "Lcom/google/gson/JsonObject;", "response", "Lcom/facebook/react/bridge/WritableMap;", "createResponse", "(ILcom/google/gson/JsonObject;)Lcom/facebook/react/bridge/WritableMap;", "Lcom/facebook/react/bridge/ReadableMap;", "", TJKeyValueStorageKt.KEY, "readString", "(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)Ljava/lang/String;", "readMap", "(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;", "getName", "()Ljava/lang/String;", "request", "Lcom/facebook/react/bridge/Promise;", BaseJavaModule.METHOD_TYPE_PROMISE, "", "(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V", "Companion", "ow6", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NativeNetworkModule extends NativeCmsNetworkModuleSpec {

    @NotNull
    public static final ow6 Companion = new ow6();

    @NotNull
    private static final String ERROR_HTTP_PREFIX = "HTTP_";

    @NotNull
    private static final String ERROR_INVALID_RESPONSE = "INVALID_RESPONSE";

    @NotNull
    private static final String ERROR_NETWORK = "NETWORK_ERROR";

    @NotNull
    private static final String KEY_METHOD = "method";

    @NotNull
    private static final String KEY_PARAMS = "params";

    @NotNull
    private static final String KEY_PATH = "path";
    private static final int STATUS_SUCCESS = 0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.cmsrn.bridge.network.NativeNetworkModule$request$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.bridge.network.NativeNetworkModule$request$1", f = "NativeNetworkModule.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, l = {42, 46}, m = "invokeSuspend", n = {"$this$ioLaunch", "$this$invokeSuspend_u24lambda_u240", "request", "url", "baseUrl", "$i$a$-runCatching-NativeNetworkModule$request$1$1", "$this$ioLaunch", "$this$invokeSuspend_u24lambda_u240", "request", "url", "baseUrl", "$i$a$-runCatching-NativeNetworkModule$request$1$1"}, nl = {45, 40}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $method;
        final /* synthetic */ uw6 $parsed;
        final /* synthetic */ Promise $targetPromise;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        final /* synthetic */ NativeNetworkModule this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(uw6 uw6Var, String str, Promise promise, NativeNetworkModule nativeNetworkModule, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$parsed = uw6Var;
            this.$method = str;
            this.$targetPromise = promise;
            this.this$0 = nativeNetworkModule;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$parsed, this.$method, this.$targetPromise, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:30:0x00ee, code lost:
        
            if (r10 == r1) goto L31;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                Method dump skipped, instruction units count: 356
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.cmsrn.bridge.network.NativeNetworkModule.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeNetworkModule(@NotNull ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        reactApplicationContext.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WritableMap createResponse(int status, JsonObject response) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putInt(NotificationCompat.CATEGORY_STATUS, status);
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        if (response != null) {
            Set<Map.Entry<String, JsonElement>> setEntrySet = response.entrySet();
            setEntrySet.getClass();
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                entry.getClass();
                String str = (String) entry.getKey();
                JsonElement jsonElement = (JsonElement) entry.getValue();
                str.getClass();
                oya.n(writableMapCreateMap2, str, jsonElement);
            }
        }
        writableMapCreateMap.putMap("response", writableMapCreateMap2);
        return writableMapCreateMap;
    }

    private final ReadableMap readMap(ReadableMap readableMap, String str) {
        if (readableMap != null && readableMap.hasKey(str) && readableMap.getType(str) == ReadableType.Map) {
            return readableMap.getMap(str);
        }
        return null;
    }

    private final String readString(ReadableMap readableMap, String str) {
        if (readableMap != null && readableMap.hasKey(str) && readableMap.getType(str) == ReadableType.String) {
            return readableMap.getString(str);
        }
        return null;
    }

    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsNetworkModuleSpec, com.facebook.react.bridge.NativeModule
    @NotNull
    public String getName() {
        return NativeCmsNetworkModuleSpec.NAME;
    }

    /* JADX WARN: Code duplicated, block: B:85:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:87:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:91:0x01fc  */
    @Override // com.newleaf.app.android.victor.cmsrn.spec.NativeCmsNetworkModuleSpec
    public void request(@Nullable ReadableMap request, @Nullable Promise promise) {
        String upperCase;
        sw6 sw6Var;
        uw6 uw6Var;
        tw6 tw6Var;
        Object string;
        String string2;
        if (promise == null) {
            return;
        }
        String string3 = readString(request, "method");
        String string4 = readString(request, "path");
        JsonObject jsonObjectQ = oya.d.q(readMap(request, "params"));
        Regex regex = vw6.a;
        if (string3 == null || (string2 = StringsKt.x0(string3).toString()) == null) {
            upperCase = null;
        } else {
            upperCase = string2.toUpperCase(Locale.ROOT);
            upperCase.getClass();
        }
        if (upperCase == null) {
            upperCase = "";
        }
        String string5 = string4 != null ? StringsKt.x0(string4).toString() : null;
        String str = string5 != null ? string5 : "";
        if (upperCase.length() == 0 || str.length() == 0) {
            sw6Var = new sw6("ERR_INVALID_PARAMS", "missing required params");
        } else if (!upperCase.equals("GET") && !upperCase.equals("POST")) {
            sw6Var = new sw6("INVALID_METHOD", "Unsupported method: ".concat(upperCase));
        } else {
            if (!d.y(str, "//", false) && !vw6.a.containsMatchIn(str)) {
                String strA0 = StringsKt.a0(str, "/");
                if (jsonObjectQ == null) {
                    jsonObjectQ = new JsonObject();
                }
                if (upperCase.equals("GET")) {
                    Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObjectQ.entrySet();
                    setEntrySet.getClass();
                    Set<Map.Entry<String, JsonElement>> set = setEntrySet;
                    int iB = t76.b(dd1.o(set, 10));
                    LinkedHashMap linkedHashMap = new LinkedHashMap(iB >= 16 ? iB : 16);
                    Iterator<T> it = set.iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        entry.getClass();
                        String str2 = (String) entry.getKey();
                        JsonElement jsonElement = (JsonElement) entry.getValue();
                        Pair pair = new Pair(str2, jsonElement.isJsonPrimitive() ? jsonElement.getAsString() : jsonElement.toString());
                        linkedHashMap.put(pair.getFirst(), pair.getSecond());
                    }
                    tw6Var = new tw6(new pw6(strA0, linkedHashMap));
                } else if (upperCase.equals("POST")) {
                    Set<Map.Entry<String, JsonElement>> setEntrySet2 = jsonObjectQ.entrySet();
                    setEntrySet2.getClass();
                    Set<Map.Entry<String, JsonElement>> set2 = setEntrySet2;
                    int iB2 = t76.b(dd1.o(set2, 10));
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(iB2 >= 16 ? iB2 : 16);
                    Iterator<T> it2 = set2.iterator();
                    while (it2.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) it2.next();
                        entry2.getClass();
                        String str3 = (String) entry2.getKey();
                        JsonElement jsonElement2 = (JsonElement) entry2.getValue();
                        if (jsonElement2.isJsonPrimitive()) {
                            JsonPrimitive asJsonPrimitive = jsonElement2.getAsJsonPrimitive();
                            asJsonPrimitive.getClass();
                            if (asJsonPrimitive.isBoolean()) {
                                string = Boolean.valueOf(asJsonPrimitive.getAsBoolean());
                            } else if (asJsonPrimitive.isNumber()) {
                                double asDouble = asJsonPrimitive.getAsDouble();
                                if (Math.abs(asDouble) > Double.MAX_VALUE || asDouble % 1.0d != 0.0d) {
                                    string = asJsonPrimitive.getAsNumber();
                                    string.getClass();
                                } else {
                                    string = Long.valueOf((long) asDouble);
                                }
                            } else {
                                string = asJsonPrimitive.getAsString();
                            }
                            string.getClass();
                        } else {
                            string = jsonElement2.toString();
                            string.getClass();
                        }
                        Pair pair2 = new Pair(str3, string);
                        linkedHashMap2.put(pair2.getFirst(), pair2.getSecond());
                    }
                    tw6Var = new tw6(new qw6(strA0, linkedHashMap2));
                } else {
                    sw6Var = new sw6("INVALID_METHOD", "Unsupported method: ".concat(upperCase));
                }
                uw6Var = tw6Var;
                if (uw6Var instanceof sw6) {
                    sw6 sw6Var2 = (sw6) uw6Var;
                    promise.reject(sw6Var2.a, sw6Var2.b);
                } else if (uw6Var instanceof tw6) {
                    l2c.g();
                } else {
                    Lazy lazy = c.a;
                    c.a(new AnonymousClass1(uw6Var, string3, promise, this, null));
                }
            }
            sw6Var = new sw6("ABSOLUTE_URL_UNSUPPORTED", "CmsNetworkModule only supports host app API paths. Use RouterModule/openUrl for external URLs.");
        }
        uw6Var = sw6Var;
        if (uw6Var instanceof sw6) {
            sw6 sw6Var3 = (sw6) uw6Var;
            promise.reject(sw6Var3.a, sw6Var3.b);
        } else if (uw6Var instanceof tw6) {
            l2c.g();
        } else {
            Lazy lazy2 = c.a;
            c.a(new AnonymousClass1(uw6Var, string3, promise, this, null));
        }
    }
}
