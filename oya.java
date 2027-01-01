package defpackage;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.text.TextUtils;
import android.view.animation.AccelerateInterpolator;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.crazymaple.common.base.AppConfig;
import com.facebook.j0;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.uimanager.LengthPercentageType;
import com.google.android.gms.internal.measurement.zznu;
import com.google.android.gms.internal.measurement.zzot;
import com.google.android.gms.internal.measurement.zzoy;
import com.google.android.gms.internal.measurement.zzpl;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.DefaultOggSeeker;
import com.newleaf.app.android.victor.paylib.iap.a;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class oya implements uu0, xp1, x35, vn, wj3, PurchasesUpdatedListener, wy6, i8c, ycc {
    public static final oya b = new oya(0);
    public static final oya c = new oya(1);
    public static final oya d = new oya(2);
    public final /* synthetic */ int a;

    public /* synthetic */ oya(int i2) {
        this.a = i2;
    }

    public static final void e(JSONArray jSONArray, Thread thread, StackTraceElement[] stackTraceElementArr, boolean z) throws JSONException {
        JSONObject jSONObjectPut = new JSONObject().put("id", thread.getId());
        String name = thread.getName();
        name.getClass();
        jSONArray.put(jSONObjectPut.put("name", ez9.K(256, name)).put("type", "android").put("state", thread.getState().name()).put("errorReportingThread", z).put("stacktrace", ki1.N(stackTraceElementArr)));
    }

    public static JSONArray f(Thread thread, StackTraceElement[] stackTraceElementArr) throws JSONException {
        Iterable<Thread> iterableV;
        StackTraceElement[] stackTrace;
        thread.getClass();
        stackTraceElementArr.getClass();
        long jNanoTime = System.nanoTime() / 1000000;
        JSONArray jSONArray = new JSONArray();
        HashSet hashSet = new HashSet(32);
        hashSet.add(Long.valueOf(thread.getId()));
        e(jSONArray, thread, stackTraceElementArr, true);
        try {
            ThreadGroup threadGroup = Thread.currentThread().getThreadGroup();
            while (threadGroup != null) {
                ThreadGroup parent = threadGroup.getParent();
                if (parent == null) {
                    break;
                }
                threadGroup = parent;
            }
            Thread[] threadArr = new Thread[32];
            if (threadGroup != null) {
                threadGroup.enumerate(threadArr, true);
            }
            iterableV = oz.v(threadArr);
        } catch (Exception unused) {
            iterableV = EmptyList.INSTANCE;
        }
        for (Thread thread2 : iterableV) {
            if (jSONArray.length() >= 32) {
                break;
            }
            if (hashSet.add(Long.valueOf(thread2.getId()))) {
                if ((System.nanoTime() / 1000000) - jNanoTime >= 100) {
                    break;
                }
                try {
                    stackTrace = thread2.getStackTrace();
                } catch (Exception unused2) {
                    stackTrace = new StackTraceElement[0];
                }
                e(jSONArray, thread2, stackTrace, false);
            }
        }
        return jSONArray;
    }

    public static int i(int i2) {
        switch (i2) {
            case 5:
                return 80000;
            case 6:
            case 18:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return DefaultOggSeeker.MATCH_BYTE_RANGE;
            case 11:
                return 16000;
            case 12:
                return 7000;
            case 13:
            default:
                gx8.c();
                return 0;
            case 14:
                return 3062500;
            case 15:
                return 8000;
            case 16:
                return 256000;
            case 17:
                return 336000;
        }
    }

    public static final File k() {
        if (st1.a.contains(oya.class)) {
            return null;
        }
        try {
            File file = new File(j0.a().getFilesDir(), "facebook_ml/");
            if (file.exists() || file.mkdirs()) {
                return file;
            }
            return null;
        } catch (Throwable th) {
            st1.a(oya.class, th);
            return null;
        }
    }

    public static void m(int i2, String str) {
        rv.C("RSIMLoginHelper_IM_LOG", "login IM failed code=" + i2 + ", desc=" + str);
    }

    public static void n(WritableMap writableMap, String str, JsonElement jsonElement) {
        if (jsonElement == null || jsonElement.isJsonNull()) {
            writableMap.putNull(str);
            return;
        }
        if (jsonElement.isJsonObject()) {
            writableMap.putMap(str, s(jsonElement.getAsJsonObject()));
            return;
        }
        if (jsonElement.isJsonArray()) {
            JsonArray asJsonArray = jsonElement.getAsJsonArray();
            asJsonArray.getClass();
            writableMap.putArray(str, r(asJsonArray));
        } else if (jsonElement.isJsonPrimitive()) {
            JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
            asJsonPrimitive.getClass();
            if (asJsonPrimitive.isBoolean()) {
                writableMap.putBoolean(str, asJsonPrimitive.getAsBoolean());
            } else if (asJsonPrimitive.isNumber()) {
                writableMap.putDouble(str, asJsonPrimitive.getAsDouble());
            } else if (asJsonPrimitive.isString()) {
                writableMap.putString(str, asJsonPrimitive.getAsString());
            }
        }
    }

    public static vq5 p(Dynamic dynamic, boolean z) {
        dynamic.getClass();
        int i2 = uq5.$EnumSwitchMapping$0[dynamic.getType().ordinal()];
        if (i2 == 1) {
            double dAsDouble = dynamic.asDouble();
            if (dAsDouble >= 0.0d || z) {
                return new vq5((float) dAsDouble, LengthPercentageType.POINT);
            }
        } else {
            if (i2 != 2) {
                xi3.o("ReactNative", "Unsupported type for radius property: " + dynamic.getType());
                return null;
            }
            String strAsString = dynamic.asString();
            if (strAsString == null || !d.o(strAsString, "%", false)) {
                xi3.o("ReactNative", "Invalid string value: " + strAsString);
                return null;
            }
            try {
                float f = Float.parseFloat(strAsString.substring(0, strAsString.length() - 1));
                if (f >= 0.0f || z) {
                    return new vq5(f, LengthPercentageType.PERCENT);
                }
            } catch (NumberFormatException unused) {
                xi3.o("ReactNative", "Invalid percentage format: ".concat(strAsString));
                return null;
            }
        }
        return null;
    }

    public static WritableArray r(JsonArray jsonArray) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        for (JsonElement jsonElement : jsonArray) {
            if (jsonElement == null || jsonElement.isJsonNull()) {
                writableArrayCreateArray.pushNull();
            } else if (jsonElement.isJsonObject()) {
                writableArrayCreateArray.pushMap(s(jsonElement.getAsJsonObject()));
            } else if (jsonElement.isJsonArray()) {
                JsonArray asJsonArray = jsonElement.getAsJsonArray();
                asJsonArray.getClass();
                writableArrayCreateArray.pushArray(r(asJsonArray));
            } else if (jsonElement.isJsonPrimitive()) {
                JsonPrimitive asJsonPrimitive = jsonElement.getAsJsonPrimitive();
                asJsonPrimitive.getClass();
                if (asJsonPrimitive.isBoolean()) {
                    writableArrayCreateArray.pushBoolean(asJsonPrimitive.getAsBoolean());
                } else if (asJsonPrimitive.isNumber()) {
                    writableArrayCreateArray.pushDouble(asJsonPrimitive.getAsDouble());
                } else if (asJsonPrimitive.isString()) {
                    writableArrayCreateArray.pushString(asJsonPrimitive.getAsString());
                }
            }
        }
        return writableArrayCreateArray;
    }

    public static WritableMap s(JsonObject jsonObject) {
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
                n(writableMapCreateMap, str, jsonElement);
            }
        }
        return writableMapCreateMap;
    }

    @Override // defpackage.uu0
    public Class a() {
        return ByteBuffer.class;
    }

    @Override // defpackage.i8c
    public Object b(IBinder iBinder) {
        int i2 = s4c.a;
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.play.core.integrity.protocol.IExpressIntegrityService");
        return iInterfaceQueryLocalInterface instanceof x4c ? (x4c) iInterfaceQueryLocalInterface : new m4c(iBinder, "com.google.android.play.core.integrity.protocol.IExpressIntegrityService");
    }

    @Override // defpackage.uu0
    public Object d(byte[] bArr) {
        return ByteBuffer.wrap(bArr);
    }

    @Override // defpackage.xp1
    public long g(long j, long j2) {
        if (mm9.d(j) <= mm9.d(j2) && mm9.b(j) <= mm9.b(j2)) {
            return bxb.a(1.0f, 1.0f);
        }
        float fMin = Math.min(mm9.d(j2) / mm9.d(j), mm9.b(j2) / mm9.b(j));
        return bxb.a(fMin, fMin);
    }

    public wg h() {
        wg wgVar;
        wg wgVar2 = wg.d;
        if (wgVar2 != null) {
            return wgVar2;
        }
        synchronized (this) {
            wgVar = wg.d;
            if (wgVar == null) {
                Context applicationContext = AppConfig.INSTANCE.getApplication().getApplicationContext();
                applicationContext.getClass();
                wgVar = new wg(applicationContext);
                wg.d = wgVar;
            }
        }
        return wgVar;
    }

    public int j(int i2) {
        return i2 == 7 ? 6 : 3;
    }

    public String l(String str) {
        if (st1.a.contains(this)) {
            return null;
        }
        try {
            str.getClass();
            int length = str.length() - 1;
            int i2 = 0;
            boolean z = false;
            while (i2 <= length) {
                boolean z2 = Intrinsics.c(str.charAt(!z ? i2 : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    }
                    length--;
                } else if (z2) {
                    i2++;
                } else {
                    z = true;
                }
            }
            String strJoin = TextUtils.join(" ", (String[]) new Regex("\\s+").split(str.subSequence(i2, length + 1).toString(), 0).toArray(new String[0]));
            strJoin.getClass();
            return strJoin;
        } catch (Throwable th) {
            st1.a(this, th);
            return null;
        }
    }

    public JsonElement o(ReadableArray readableArray, int i2) {
        switch (nw6.$EnumSwitchMapping$0[readableArray.getType(i2).ordinal()]) {
            case 1:
                JsonNull jsonNull = JsonNull.INSTANCE;
                jsonNull.getClass();
                return jsonNull;
            case 2:
                return new JsonPrimitive(Boolean.valueOf(readableArray.getBoolean(i2)));
            case 3:
                return new JsonPrimitive(Double.valueOf(readableArray.getDouble(i2)));
            case 4:
                return new JsonPrimitive(readableArray.getString(i2));
            case 5:
                JsonObject jsonObjectQ = q(readableArray.getMap(i2));
                return jsonObjectQ == null ? new JsonObject() : jsonObjectQ;
            case 6:
                ReadableArray array = readableArray.getArray(i2);
                JsonArray jsonArray = new JsonArray();
                if (array != null) {
                    int size = array.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        jsonArray.add(o(array, i3));
                    }
                }
                return jsonArray;
            default:
                l2c.g();
                return null;
        }
    }

    @Override // com.android.billingclient.api.PurchasesUpdatedListener
    public void onPurchasesUpdated(BillingResult billingResult, List list) {
        billingResult.getClass();
        int responseCode = billingResult.getResponseCode();
        String debugMessage = billingResult.getDebugMessage();
        debugMessage.getClass();
        Purchase purchase = (list == null || list.size() <= 0) ? null : (Purchase) list.get(0);
        if (responseCode == 0) {
            if (purchase == null) {
                BillingClient billingClient = a.a;
                a.i(52, purchase, "pay success not find purchase data");
                return;
            }
            zy5 zy5Var = zy5.a;
            zy5Var.f("cms_pay", "pay su Billing Point sku:" + ((Object) purchase.getProducts().get(0)));
            purchase.getAccountIdentifiers();
            zy5Var.f("cms_pay", "OnPaySuccess:" + a.j(purchase) + "====error_code:100===reason:Purchase success");
            opb.e().g("OnPaySuccessV2", new b17(100, purchase, "Purchase success"));
            return;
        }
        if (responseCode != 1) {
            if (responseCode != 7) {
                zy5.a.f("cms_pay", jl5.f(responseCode, "Payment other error code :", ",info:", debugMessage));
                BillingClient billingClient2 = a.a;
                a.i(responseCode, purchase, debugMessage);
                return;
            } else {
                BillingClient billingClient3 = a.a;
                a.i(responseCode, purchase, "Item Already Owned");
                zy5.a.f("cms_pay", "Payment error: Billing point already exists");
                return;
            }
        }
        zy5 zy5Var2 = zy5.a;
        zy5Var2.f("cms_pay", "dis pay");
        zy5Var2.f("cms_pay", "onPayCanceled:" + a.j(purchase) + "====error_code:101===reason:User canceled");
        opb.e().g("OnPayCanceledV2", new b17(101, purchase, "User canceled"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.google.gson.JsonObject] */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.google.gson.JsonNull, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v2, types: [com.google.gson.JsonPrimitive] */
    /* JADX WARN: Type inference failed for: r5v3, types: [com.google.gson.JsonPrimitive] */
    /* JADX WARN: Type inference failed for: r5v4, types: [com.google.gson.JsonPrimitive] */
    /* JADX WARN: Type inference failed for: r5v5, types: [com.google.gson.JsonObject] */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.google.gson.JsonObject] */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.google.gson.JsonElement] */
    /* JADX WARN: Type inference failed for: r5v8, types: [com.google.gson.JsonArray] */
    public JsonObject q(ReadableMap readableMap) {
        ?? jsonPrimitive;
        if (readableMap == null) {
            return null;
        }
        ?? jsonObject = new JsonObject();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            switch (nw6.$EnumSwitchMapping$0[readableMap.getType(strNextKey).ordinal()]) {
                case 1:
                    jsonPrimitive = JsonNull.INSTANCE;
                    jsonPrimitive.getClass();
                    break;
                case 2:
                    jsonPrimitive = new JsonPrimitive(Boolean.valueOf(readableMap.getBoolean(strNextKey)));
                    break;
                case 3:
                    jsonPrimitive = new JsonPrimitive(Double.valueOf(readableMap.getDouble(strNextKey)));
                    break;
                case 4:
                    jsonPrimitive = new JsonPrimitive(readableMap.getString(strNextKey));
                    break;
                case 5:
                    jsonPrimitive = q(readableMap.getMap(strNextKey));
                    if (jsonPrimitive == 0) {
                        jsonPrimitive = new JsonObject();
                    }
                    break;
                case 6:
                    ReadableArray array = readableMap.getArray(strNextKey);
                    jsonPrimitive = new JsonArray();
                    if (array != null) {
                        int size = array.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            jsonPrimitive.add(o(array, i2));
                        }
                    }
                    break;
                default:
                    l2c.g();
                    return null;
            }
            jsonObject.add(strNextKey, jsonPrimitive);
        }
        return jsonObject;
    }

    public int[] t(String str) {
        if (st1.a.contains(this)) {
            return null;
        }
        try {
            str.getClass();
            int[] iArr = new int[128];
            String strL = l(str);
            Charset charsetForName = Charset.forName(C.UTF8_NAME);
            charsetForName.getClass();
            byte[] bytes = strL.getBytes(charsetForName);
            bytes.getClass();
            for (int i2 = 0; i2 < 128; i2++) {
                if (i2 < bytes.length) {
                    iArr[i2] = bytes[i2] & 255;
                } else {
                    iArr[i2] = 0;
                }
            }
            return iArr;
        } catch (Throwable th) {
            st1.a(this, th);
            return null;
        }
    }

    @Override // defpackage.vn
    public TimeInterpolator x() {
        return new AccelerateInterpolator();
    }

    @Override // defpackage.ycc
    public Object zza() {
        switch (this.a) {
            case 19:
                return Boolean.valueOf(zzoy.zzh());
            case 20:
                return Long.valueOf(zznu.zzal());
            case 21:
                return Long.valueOf(zzot.zzd());
            case 22:
                return Long.valueOf(zznu.zzai());
            default:
                return Boolean.valueOf(zzpl.zze());
        }
    }

    @Override // defpackage.wj3
    public void c(Object obj) {
    }
}
