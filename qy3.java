package defpackage;

import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteTransactionListener;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import com.crazymaple.common.base.AppConfig;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.newleaf.app.android.victor.database.ForyouCacheRepository;
import com.newleaf.app.android.victor.database.HistoryRepository;
import com.newleaf.app.android.victor.util.GsonUtil$DefaultDoubleDeserializer;
import com.newleaf.app.android.victor.util.GsonUtil$DefaultIntegerDeserializer;
import com.newleaf.app.android.victor.util.GsonUtil$DefaultLongDeserializer;
import com.newleaf.app.android.victor.view.HorizontalScrollTabView;
import com.newleaf.app.android.victor.webReward.GutKeyValueParams;
import com.newleaf.app.android.victor.webReward.PutKeyValueParams;
import com.tapjoy.TJKeyValueStorageKt;
import com.unity3d.ads.BuildConfig;
import com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt;
import defpackage.oc4;
import io.ktor.client.plugins.cache.storage.HttpCacheStorage;
import io.ktor.client.plugins.cache.storage.UnlimitedCacheStorage;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.util.AttributesJvmKt;
import io.ktor.util.date.GMTDate;
import io.ktor.util.date.Month;
import io.ktor.util.date.WeekDay;
import java.io.File;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class qy3 implements Function0 {
    public final /* synthetic */ int a;

    public /* synthetic */ qy3(int i2) {
        this.a = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        Class<?> returnType;
        final int i2 = 1;
        switch (this.a) {
            case 0:
                return ForyouCacheRepository.dbThreadPool_delegate$lambda$0();
            case 1:
                try {
                    Method declaredMethod = SQLiteDatabase.class.getDeclaredMethod("getThreadSession", null);
                    declaredMethod.setAccessible(true);
                    return declaredMethod;
                } catch (Throwable unused) {
                    return null;
                }
            case 2:
                try {
                    String[] strArr = l34.b;
                    Method method = (Method) l34.d.getValue();
                    if (method == null || (returnType = method.getReturnType()) == null) {
                        return null;
                    }
                    Class cls = Integer.TYPE;
                    return returnType.getDeclaredMethod("beginTransaction", cls, SQLiteTransactionListener.class, cls, CancellationSignal.class);
                } catch (Throwable unused2) {
                    return null;
                }
            case 3:
                GMTDate.Companion companion = GMTDate.INSTANCE;
                WeekDay[] weekDayArrValues = WeekDay.values();
                weekDayArrValues.getClass();
                return new zq1("io.ktor.util.date.WeekDay", weekDayArrValues);
            case 4:
                GMTDate.Companion companion2 = GMTDate.INSTANCE;
                Month[] monthArrValues = Month.values();
                monthArrValues.getClass();
                return new zq1("io.ktor.util.date.Month", monthArrValues);
            case 5:
                Map map = y94.a;
                return Boolean.TRUE;
            case 6:
                final int i3 = 0;
                return new GsonBuilder().registerTypeAdapter(new nc4().getType(), new JsonDeserializer<Map<String, ? extends Object>>() { // from class: com.newleaf.app.android.victor.webReward.GsonCompatUtil$gson$2$2
                    @Override // com.google.gson.JsonDeserializer
                    public final Map<String, ? extends Object> deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
                        jsonElement.getClass();
                        type.getClass();
                        jsonDeserializationContext.getClass();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        Set<Map.Entry<String, JsonElement>> setEntrySet = jsonElement.getAsJsonObject().entrySet();
                        setEntrySet.getClass();
                        Iterator<T> it = setEntrySet.iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            Object key = entry.getKey();
                            Lazy lazy = oc4.a;
                            linkedHashMap.put(key, oc4.a((JsonElement) entry.getValue()));
                        }
                        return linkedHashMap;
                    }
                }).registerTypeAdapter(PutKeyValueParams.class, new JsonDeserializer() { // from class: mc4
                    @Override // com.google.gson.JsonDeserializer
                    public final Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
                        switch (i3) {
                            case 0:
                                JsonObject asJsonObject = jsonElement.getAsJsonObject();
                                return new PutKeyValueParams(asJsonObject.has(TJKeyValueStorageKt.KEY) ? asJsonObject.get(TJKeyValueStorageKt.KEY).getAsString() : null, oc4.a(asJsonObject.get("value")));
                            default:
                                JsonObject asJsonObject2 = jsonElement.getAsJsonObject();
                                return new GutKeyValueParams(asJsonObject2.has(TJKeyValueStorageKt.KEY) ? asJsonObject2.get(TJKeyValueStorageKt.KEY).getAsString() : null, oc4.a(asJsonObject2.get(BuildConfig.FLAVOR)));
                        }
                    }
                }).registerTypeAdapter(GutKeyValueParams.class, new JsonDeserializer() { // from class: mc4
                    @Override // com.google.gson.JsonDeserializer
                    public final Object deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
                        switch (i2) {
                            case 0:
                                JsonObject asJsonObject = jsonElement.getAsJsonObject();
                                return new PutKeyValueParams(asJsonObject.has(TJKeyValueStorageKt.KEY) ? asJsonObject.get(TJKeyValueStorageKt.KEY).getAsString() : null, oc4.a(asJsonObject.get("value")));
                            default:
                                JsonObject asJsonObject2 = jsonElement.getAsJsonObject();
                                return new GutKeyValueParams(asJsonObject2.has(TJKeyValueStorageKt.KEY) ? asJsonObject2.get(TJKeyValueStorageKt.KEY).getAsString() : null, oc4.a(asJsonObject2.get(BuildConfig.FLAVOR)));
                        }
                    }
                }).registerTypeAdapter(Integer.class, new GsonUtil$DefaultIntegerDeserializer()).registerTypeAdapter(Double.TYPE, new GsonUtil$DefaultDoubleDeserializer()).registerTypeAdapter(Long.TYPE, new GsonUtil$DefaultLongDeserializer()).disableHtmlEscaping().create();
            case 7:
                return Integer.valueOf(goa.e(8.0f));
            case 8:
                return Integer.valueOf(goa.e(5.0f));
            case 9:
                return Integer.valueOf(goa.e(16.0f));
            case 10:
                return Integer.valueOf(goa.e(12.0f));
            case 11:
                return new Handler(Looper.getMainLooper());
            case 12:
                File cacheDir = AppConfig.INSTANCE.getApplication().getCacheDir();
                File file = cacheDir == null ? null : new File(cacheDir, "rs_lru_disk_file");
                if (file == null) {
                    return null;
                }
                if (file.isDirectory() || file.mkdirs()) {
                    return new dw2(file, 104857600L);
                }
                return null;
            case 13:
                ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 2, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(2), new bza("rs-lru-disk-file-", 10), new ThreadPoolExecutor.DiscardOldestPolicy());
                threadPoolExecutor.allowCoreThreadTimeOut(true);
                return threadPoolExecutor;
            case 14:
                return CommonAdViewerExposedFunctionsKt.writeStorage();
            case 15:
                return CommonAdViewerExposedFunctionsKt.readStorage();
            case 16:
                return CommonAdViewerExposedFunctionsKt.showOfferwallAd();
            case 17:
                return CommonAdViewerExposedFunctionsKt.deleteStorage();
            case 18:
                return CommonAdViewerExposedFunctionsKt.clearStorage();
            case 19:
                return CommonAdViewerExposedFunctionsKt.getKeysStorage();
            case 20:
                return CommonAdViewerExposedFunctionsKt.getStorage();
            case 21:
                return CommonAdViewerExposedFunctionsKt.setStorage();
            case 22:
                return HistoryRepository.instance_delegate$lambda$0();
            case 23:
                int i4 = HorizontalScrollTabView.j;
                return new ql9(0, 0, z69.a(8.0f), 0, z69.a(16.0f), z69.a(16.0f), null, 75);
            case 24:
                HttpCacheStorage.Companion companion3 = HttpCacheStorage.a;
                return new UnlimitedCacheStorage();
            case 25:
                return AttributesJvmKt.a();
            case 26:
                return new ArrayList();
            case 27:
                return new ArrayList();
            case 28:
                int i5 = HttpRequestBuilder.g;
                return new LinkedHashMap();
            default:
                return new kl3();
        }
    }
}
