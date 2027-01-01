package defpackage;

import com.applovin.impl.m5;
import com.applovin.impl.sdk.p;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.bytedance.sdk.openadsdk.core.rmy;
import com.facebook.internal.FetchedAppSettingsManager$FetchAppSettingState;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.same.image.b;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.i;
import com.mbridge.msdk.video.bt.component.a;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Pair;
import kotlin.Result;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class qub {
    public static /* synthetic */ boolean A(AtomicReference atomicReference, FetchedAppSettingsManager$FetchAppSettingState fetchedAppSettingsManager$FetchAppSettingState, FetchedAppSettingsManager$FetchAppSettingState fetchedAppSettingsManager$FetchAppSettingState2) {
        while (!atomicReference.compareAndSet(fetchedAppSettingsManager$FetchAppSettingState, fetchedAppSettingsManager$FetchAppSettingState2)) {
            if (atomicReference.get() != fetchedAppSettingsManager$FetchAppSettingState) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean B(AtomicReferenceArray atomicReferenceArray, int i2, c8a c8aVar) {
        while (!atomicReferenceArray.compareAndSet(i2, c8aVar, null)) {
            if (atomicReferenceArray.get(i2) != c8aVar) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean C(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, bvb bvbVar, c8a c8aVar) {
        while (!atomicReferenceFieldUpdater.compareAndSet(bvbVar, c8aVar, null)) {
            if (atomicReferenceFieldUpdater.get(bvbVar) != c8aVar) {
                return false;
            }
        }
        return true;
    }

    public static void D(String str, String str2, String str3) {
        str.getClass();
        str2.getClass();
        str3.getClass();
    }

    public static int a(int i2, int i3, boolean z) {
        return (Boolean.hashCode(z) + i2) * i3;
    }

    public static b b() {
        return b.a(c.n().d());
    }

    public static g c(i iVar) {
        return iVar.f(c.n().b());
    }

    public static Object d(Exception exc) {
        return Result.m806constructorimpl(new Result.Failure(exc));
    }

    public static String e(int i2, String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        return sb.toString();
    }

    public static String f(String str, Number number) {
        return number.getClass().getName().concat(str);
    }

    public static String g(String str, String str2, List list) {
        return str + list + str2;
    }

    public static String h(String str, Map map) {
        return String.valueOf(map.get(com.mbridge.msdk.config.component.common.util.c.c(str)));
    }

    public static String i(StringBuilder sb, Integer num, char c) {
        sb.append(num);
        sb.append(c);
        return sb.toString();
    }

    public static /* synthetic */ String j(CharSequence[] charSequenceArr) {
        StringBuilder sb = new StringBuilder();
        if (charSequenceArr.length > 0) {
            sb.append(charSequenceArr[0]);
            for (int i2 = 1; i2 < charSequenceArr.length; i2++) {
                sb.append((CharSequence) ",");
                sb.append(charSequenceArr[i2]);
            }
        }
        return sb.toString();
    }

    public static StringBuilder k(Throwable th, a aVar, Object obj, String str) {
        aVar.a(obj, th.getMessage());
        return new StringBuilder(str);
    }

    public static HashMap l(String str, String str2) {
        HashMap map = new HashMap();
        map.put(str, str2);
        return map;
    }

    public static HashSet m(HashMap map, String str, w6a w6aVar, int i2) {
        map.put(str, w6aVar);
        return new HashSet(i2);
    }

    public static Map n(String str, String str2) {
        return t76.c(new Pair(str, str2));
    }

    public static JSONArray o(String str, JSONObject jSONObject) {
        return JsonUtils.getJSONArray(jSONObject, str, new JSONArray());
    }

    public static JSONObject p(m5 m5Var, String str) {
        return m5Var.a(str, new JSONObject());
    }

    public static void q(int i2, rmy.AnonymousClass1 anonymousClass1, String str, int i3, String str2) {
        anonymousClass1.put(Integer.valueOf(i2), str);
        anonymousClass1.put(Integer.valueOf(i3), str2);
    }

    public static void r(JoeLogger.Log log, LogTag[] logTagArr, Exception exc) {
        log.withTag(logTagArr);
        log.withError(exc);
        log.log();
    }

    public static void s(Exception exc, StringBuilder sb, String str) {
        sb.append(exc.getMessage());
        q0.b(str, sb.toString());
    }

    public static void t(Exception exc, StringBuilder sb, String str, Exception exc2) {
        sb.append(exc.getMessage());
        q0.b(str, sb.toString(), exc2);
    }

    public static void u(String str, String str2, p pVar, String str3) {
        pVar.a(str3, str + str2);
    }

    public static void v(String str, String str2, String str3) {
        q0.a(str3, str + str2);
    }

    public static void w(StringBuilder sb, long j, String str, String str2) {
        sb.append(j);
        sb.append(str);
        sb.append(str2);
    }

    public static void x(StringBuilder sb, String str, p pVar, String str2) {
        sb.append(str);
        pVar.a(str2, sb.toString());
    }

    public static void y(StringBuilder sb, String str, String str2, long j) {
        sb.append(str);
        sb.append(str2);
        sb.append(j);
    }

    public static void z(StringBuilder sb, Throwable th, String str) {
        sb.append(th.getMessage());
        q0.a(str, sb.toString());
    }
}
