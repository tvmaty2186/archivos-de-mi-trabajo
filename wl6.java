package defpackage;

import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.appevents.ml.ModelManager$Task;
import com.facebook.g;
import com.facebook.internal.FeatureManager$Feature;
import com.facebook.internal.w;
import com.facebook.j0;
import com.facebook.q0;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class wl6 {
    public static final wl6 a = new wl6();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final List c = cd1.i("other", "fb_mobile_complete_registration", "fb_mobile_add_to_cart", "fb_mobile_purchase", "fb_mobile_initiated_checkout");
    public static final List d = cd1.i("none", "address", "health");

    public static final File d(ModelManager$Task modelManager$Task) {
        if (!st1.a.contains(wl6.class)) {
            try {
                modelManager$Task.getClass();
                ul6 ul6Var = (ul6) b.get(modelManager$Task.toUseCase());
                if (ul6Var != null) {
                    return ul6Var.f;
                }
            } catch (Throwable th) {
                st1.a(wl6.class, th);
                return null;
            }
        }
        return null;
    }

    public static final String[] f(ModelManager$Task modelManager$Task, float[][] fArr, String[] strArr) {
        ll6 ll6Var;
        if (!st1.a.contains(wl6.class)) {
            try {
                modelManager$Task.getClass();
                ul6 ul6Var = (ul6) b.get(modelManager$Task.toUseCase());
                if (ul6Var != null && (ll6Var = ul6Var.g) != null) {
                    float[] fArr2 = ul6Var.e;
                    int length = strArr.length;
                    int length2 = fArr[0].length;
                    k36 k36Var = new k36(new int[]{length, length2});
                    for (int i2 = 0; i2 < length; i2++) {
                        System.arraycopy(fArr[i2], 0, k36Var.c, i2 * length2, length2);
                    }
                    k36 k36VarA = ll6Var.a(k36Var, strArr, modelManager$Task.toKey());
                    if (k36VarA != null && fArr2 != null && k36VarA.c.length != 0 && fArr2.length != 0) {
                        int i3 = vl6.$EnumSwitchMapping$0[modelManager$Task.ordinal()];
                        wl6 wl6Var = a;
                        if (i3 == 1) {
                            return wl6Var.h(k36VarA, fArr2);
                        }
                        if (i3 == 2) {
                            return wl6Var.g(k36VarA, fArr2);
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                }
            } catch (Throwable th) {
                st1.a(wl6.class, th);
                return null;
            }
        }
        return null;
    }

    public final void a(JSONObject jSONObject) {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                try {
                    ul6 ul6VarI = f6c.i(jSONObject.getJSONObject(itKeys.next()));
                    if (ul6VarI != null) {
                        b.put(ul6VarI.a, ul6VarI);
                    }
                } catch (JSONException unused) {
                    return;
                }
            }
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0082 A[Catch: all -> 0x008f, TryCatch #2 {all -> 0x008f, blocks: (B:5:0x000a, B:6:0x001d, B:8:0x0023, B:10:0x0042, B:12:0x0052, B:24:0x0082, B:23:0x007e, B:27:0x0091, B:29:0x009d, B:31:0x00ad, B:34:0x00bf, B:36:0x00c5, B:15:0x005b, B:19:0x006d), top: B:42:0x000a, inners: #1 }] */
    public final void b() {
        Locale locale;
        if (st1.a.contains(this)) {
            return;
        }
        try {
            ArrayList arrayList = new ArrayList();
            int iMax = 0;
            String str = null;
            for (Map.Entry entry : b.entrySet()) {
                String str2 = (String) entry.getKey();
                ul6 ul6Var = (ul6) entry.getValue();
                if (Intrinsics.b(str2, ModelManager$Task.MTML_APP_EVENT_PREDICTION.toUseCase())) {
                    str = ul6Var.b;
                    iMax = Math.max(iMax, ul6Var.d);
                    if (w.b(FeatureManager$Feature.SuggestedEvents) && !st1.a.contains(this)) {
                        try {
                            try {
                                locale = j0.a().getResources().getConfiguration().locale;
                            } catch (Exception unused) {
                                locale = null;
                            }
                            if (locale != null) {
                                String language = locale.getLanguage();
                                language.getClass();
                                if (StringsKt.M(language, "en", false)) {
                                    ul6Var.f4302h = new s(22);
                                    arrayList.add(ul6Var);
                                }
                            } else {
                                ul6Var.f4302h = new s(22);
                                arrayList.add(ul6Var);
                            }
                        } catch (Throwable th) {
                            st1.a(this, th);
                        }
                    }
                }
                if (Intrinsics.b(str2, ModelManager$Task.MTML_INTEGRITY_DETECT.toUseCase())) {
                    str = ul6Var.b;
                    iMax = Math.max(iMax, ul6Var.d);
                    if (w.b(FeatureManager$Feature.IntelligentIntegrity)) {
                        ul6Var.f4302h = new s(23);
                        arrayList.add(ul6Var);
                    }
                }
            }
            if (str == null || iMax <= 0 || arrayList.isEmpty()) {
                return;
            }
            f6c.k(new ul6("MTML", str, null, iMax, null), arrayList);
        } catch (Throwable th2) {
            st1.a(this, th2);
        }
    }

    public final JSONObject c() {
        if (!st1.a.contains(this)) {
            try {
                Bundle bundle = new Bundle();
                bundle.putString("fields", TextUtils.join(",", new String[]{"use_case", "version_id", "asset_uri", "rules_uri", "thresholds"}));
                String str = q0.j;
                q0 q0VarR = g.r(null, "app/model_asset", null);
                q0VarR.d = bundle;
                JSONObject jSONObject = q0VarR.c().b;
                if (jSONObject != null) {
                    return e(jSONObject);
                }
            } catch (Throwable th) {
                st1.a(this, th);
                return null;
            }
        }
        return null;
    }

    public final JSONObject e(JSONObject jSONObject) {
        if (st1.a.contains(this)) {
            return null;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONArray jSONArray = jSONObject.getJSONArray("data");
                int length = jSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i2);
                    JSONObject jSONObject4 = new JSONObject();
                    jSONObject4.put("version_id", jSONObject3.getString("version_id"));
                    jSONObject4.put("use_case", jSONObject3.getString("use_case"));
                    jSONObject4.put("thresholds", jSONObject3.getJSONArray("thresholds"));
                    jSONObject4.put("asset_uri", jSONObject3.getString("asset_uri"));
                    if (jSONObject3.has("rules_uri")) {
                        jSONObject4.put("rules_uri", jSONObject3.getString("rules_uri"));
                    }
                    jSONObject2.put(jSONObject3.getString("use_case"), jSONObject4);
                }
                return jSONObject2;
            } catch (JSONException unused) {
                return new JSONObject();
            }
        } catch (Throwable th) {
            st1.a(this, th);
            return null;
        }
    }

    public final String[] g(k36 k36Var, float[] fArr) {
        if (!st1.a.contains(this)) {
            try {
                int[] iArr = k36Var.a;
                int i2 = iArr[0];
                int i3 = iArr[1];
                float[] fArr2 = k36Var.c;
                if (i3 == fArr.length) {
                    IntRange intRangeJ = jg8.j(0, i2);
                    ArrayList arrayList = new ArrayList(dd1.o(intRangeJ, 10));
                    e05 it = intRangeJ.iterator();
                    while (it.c) {
                        int iNextInt = it.nextInt();
                        Object obj = "none";
                        int length = fArr.length;
                        int i4 = 0;
                        int i5 = 0;
                        while (i4 < length) {
                            int i6 = i5 + 1;
                            if (fArr2[(iNextInt * i3) + i5] >= fArr[i4]) {
                                obj = d.get(i5);
                            }
                            i4++;
                            i5 = i6;
                        }
                        arrayList.add((String) obj);
                    }
                    return (String[]) arrayList.toArray(new String[0]);
                }
            } catch (Throwable th) {
                st1.a(this, th);
                return null;
            }
        }
        return null;
    }

    public final String[] h(k36 k36Var, float[] fArr) {
        if (!st1.a.contains(this)) {
            try {
                int[] iArr = k36Var.a;
                int i2 = iArr[0];
                int i3 = iArr[1];
                float[] fArr2 = k36Var.c;
                if (i3 == fArr.length) {
                    IntRange intRangeJ = jg8.j(0, i2);
                    ArrayList arrayList = new ArrayList(dd1.o(intRangeJ, 10));
                    e05 it = intRangeJ.iterator();
                    while (it.c) {
                        int iNextInt = it.nextInt();
                        Object obj = "other";
                        int length = fArr.length;
                        int i4 = 0;
                        int i5 = 0;
                        while (i4 < length) {
                            int i6 = i5 + 1;
                            if (fArr2[(iNextInt * i3) + i5] >= fArr[i4]) {
                                obj = c.get(i5);
                            }
                            i4++;
                            i5 = i6;
                        }
                        arrayList.add((String) obj);
                    }
                    return (String[]) arrayList.toArray(new String[0]);
                }
            } catch (Throwable th) {
                st1.a(this, th);
                return null;
            }
        }
        return null;
    }
}
