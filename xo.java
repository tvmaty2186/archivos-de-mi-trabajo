package defpackage;

import com.crazymaple.apm.crash.internal.engine.AnrPlugin;
import com.facebook.react.bridge.DynamicFromMap;
import com.facebook.react.bridge.ReadableMap;
import com.newleaf.app.android.victor.download.c;
import com.newleaf.app.android.victor.download.d;
import com.unity3d.services.core.network.domain.CleanupDirectory;
import io.ktor.http.HttpMethod;
import io.ktor.http.cio.ConnectionOptions;
import io.ktor.http.cio.HttpParserKt;
import io.ktor.http.cio.internals.AsciiCharTree;
import io.ktor.http.cio.internals.CharsKt;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.CombinedContext;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.e;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class xo implements Function2 {
    public final /* synthetic */ int a;

    public /* synthetic */ xo(Ref$ObjectRef ref$ObjectRef, boolean z) {
        this.a = 17;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                return AnrPlugin._init_$lambda$2((Thread) obj, (StackTraceElement[]) obj2);
            case 1:
                return AnrPlugin._init_$lambda$4((Runnable) obj, ((Long) obj2).longValue());
            case 2:
                vr vrVar = (vr) obj;
                String str = (String) obj2;
                vrVar.getClass();
                str.getClass();
                return vr.a(vrVar, str, null, null, null, null, null, null, 126);
            case 3:
                rea.j((String) obj2);
                return Unit.a;
            case 4:
                CharSequence charSequence = (CharSequence) obj;
                int iIntValue = ((Integer) obj2).intValue();
                charSequence.getClass();
                return Character.valueOf(charSequence.charAt(iIntValue));
            case 5:
                gz2 gz2Var = (gz2) obj;
                gz2Var.getClass();
                d.b(gz2Var, (oy2) obj2);
                return Unit.a;
            case 6:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                boolean zBooleanValue = bool.booleanValue();
                str2.getClass();
                Lazy lazy = d.a;
                zy5 zy5Var = zy5.a;
                zy5Var.f("CMSRN-FileDownloader", "setAutoRetry id=" + str2 + " enabled=" + zBooleanValue);
                c cVarC = d.c();
                cVarC.getClass();
                zy5Var.f("CMSRN-DownloadController", "setAutoRetry id=" + str2 + " enabled=" + zBooleanValue);
                cVarC.d.put(str2, bool);
                return Unit.a;
            case 7:
                String str3 = (String) obj;
                Map map = (Map) obj2;
                str3.getClass();
                map.getClass();
                f6c.M(str3, map);
                return Unit.a;
            case 8:
                String str4 = (String) obj;
                Map map2 = (Map) obj2;
                str4.getClass();
                map2.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : map2.entrySet()) {
                    String str5 = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value != null) {
                        linkedHashMap.put(str5, value);
                    }
                }
                lt8.a.I("m_custom_log", str4, linkedHashMap);
                return Unit.a;
            case 9:
                String str6 = (String) obj;
                Map map3 = (Map) obj2;
                str6.getClass();
                map3.getClass();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry2 : map3.entrySet()) {
                    String str7 = (String) entry2.getKey();
                    Object value2 = entry2.getValue();
                    if (value2 != null) {
                        linkedHashMap2.put(str7, value2);
                    }
                }
                lt8.a.I("m_custom_log", str6, linkedHashMap2);
                return Unit.a;
            case 10:
                HttpMethod httpMethod = (HttpMethod) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                AsciiCharTree asciiCharTree = CharsKt.a;
                httpMethod.getClass();
                return Character.valueOf(httpMethod.a.charAt(iIntValue2));
            case 11:
                return CleanupDirectory.invoke$lambda$3((Pair) obj, (File) obj2);
            case 12:
                return CombinedContext.toString$lambda$0((String) obj, (CoroutineContext.Element) obj2);
            case 13:
                rea.j((String) obj2);
                return Unit.a;
            case 14:
                Pair pair = (Pair) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                int i2 = ConnectionOptions.e;
                pair.getClass();
                return Character.valueOf(((String) pair.getFirst()).charAt(iIntValue3));
            case 15:
                return e.plus$lambda$0((CoroutineContext) obj, (CoroutineContext.Element) obj2);
            case 16:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                return bool2;
            case 17:
                return ((CoroutineContext) obj).plus((CoroutineContext.Element) obj2);
            case 18:
                return ((CoroutineContext) obj).plus((CoroutineContext.Element) obj2);
            case 19:
                return DynamicFromMap.asMap$lambda$6((ReadableMap) obj, (String) obj2);
            case 20:
                return Integer.valueOf(DynamicFromMap.asInt$lambda$3((ReadableMap) obj, (String) obj2));
            case 21:
                return Boolean.valueOf(DynamicFromMap.asBoolean$lambda$1((ReadableMap) obj, (String) obj2));
            case 22:
                return DynamicFromMap.asString$lambda$4((ReadableMap) obj, (String) obj2);
            case 23:
                return DynamicFromMap._get_type_$lambda$7((ReadableMap) obj, (String) obj2);
            case 24:
                return DynamicFromMap.asArray$lambda$5((ReadableMap) obj, (String) obj2);
            case 25:
                return Boolean.valueOf(DynamicFromMap._get_isNull_$lambda$0((ReadableMap) obj, (String) obj2));
            case 26:
                return Double.valueOf(DynamicFromMap.asDouble$lambda$2((ReadableMap) obj, (String) obj2));
            case 27:
                return Boolean.valueOf(Intrinsics.b(obj, obj2));
            case 28:
                char cCharValue = ((Character) obj).charValue();
                ((Integer) obj2).intValue();
                Set set = HttpParserKt.a;
                return Boolean.valueOf(cCharValue == ' ');
            default:
                char cCharValue2 = ((Character) obj).charValue();
                ((Integer) obj2).intValue();
                Set set2 = HttpParserKt.a;
                return Boolean.valueOf(cCharValue2 == ' ');
        }
    }

    public /* synthetic */ xo(int i2) {
        this.a = i2;
    }
}
