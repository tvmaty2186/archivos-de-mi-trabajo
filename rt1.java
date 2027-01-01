package defpackage;

import android.util.AtomicFile;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.MBridgeConstans;
import com.unity3d.services.core.di.ServiceProvider;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.a;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class rt1 {
    public final File a;
    public final AtomicBoolean b = new AtomicBoolean(false);
    public final ConcurrentHashMap.KeySetView c = ConcurrentHashMap.newKeySet();
    public volatile Function0 d;

    public rt1(File file) {
        this.a = file;
        if (!file.mkdirs() && !file.isDirectory()) {
            j2b.h("Check failed.");
            throw null;
        }
        e(true);
        h();
    }

    public static Object d(Object obj, int i2, vz vzVar) throws JSONException {
        int iD = vzVar.d();
        vzVar.e(iD - 1);
        if (iD <= 0) {
            return null;
        }
        if (obj instanceof String) {
            return vzVar.f(512, (String) obj);
        }
        if (obj instanceof JSONObject) {
            if (i2 >= 3) {
                return "[truncated]";
            }
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = (JSONObject) obj;
            Iterator<String> itKeys = jSONObject2.keys();
            itKeys.getClass();
            for (String str : a.m(tb9.c(itKeys), 16)) {
                str.getClass();
                jSONObject.put(vzVar.f(128, str), d(jSONObject2.opt(str), i2 + 1, vzVar));
            }
            return jSONObject;
        }
        if (!(obj instanceof JSONArray)) {
            return obj;
        }
        if (i2 >= 3) {
            return "[truncated]";
        }
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = (JSONArray) obj;
        int iMin = Math.min(16, jSONArray2.length());
        for (int i3 = 0; i3 < iMin; i3++) {
            jSONArray.put(d(jSONArray2.opt(i3), i2 + 1, vzVar));
        }
        return jSONArray;
    }

    public static JSONObject g(JSONObject jSONObject) throws JSONException {
        int i2;
        JSONObject jSONObjectOptJSONObject;
        jSONObject.getClass();
        vz vzVar = new vz();
        JSONObject jSONObject2 = new JSONObject();
        Iterator it = cd1.i("occurred_at_ms", "unhandled", "severity", "context").iterator();
        while (true) {
            i2 = 0;
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            if (jSONObject.has(str)) {
                jSONObject2.put(str, d(jSONObject.opt(str), 0, vzVar));
            }
        }
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = jSONObject.getJSONArray("exceptions");
        int iMin = Math.min(8, jSONArray2.length());
        int i3 = 0;
        while (i3 < iMin) {
            JSONObject jSONObject3 = jSONArray2.getJSONObject(i3);
            JSONObject jSONObject4 = new JSONObject();
            for (String str2 : cd1.i("errorClass", "message", "type")) {
                if (jSONObject3.has(str2)) {
                    String strOptString = jSONObject3.optString(str2);
                    strOptString.getClass();
                    jSONObject4.put(str2, ez9.K(512, strOptString));
                }
            }
            JSONArray jSONArrayOptJSONArray = jSONObject3.optJSONArray("stacktrace");
            if (jSONArrayOptJSONArray != null) {
                JSONArray jSONArray3 = new JSONArray();
                int iMin2 = Math.min(32, jSONArrayOptJSONArray.length());
                for (int i4 = i2; i4 < iMin2; i4++) {
                    jSONArray3.put(d(jSONArrayOptJSONArray.opt(i4), 2, vzVar));
                }
                jSONObject4.put("stacktrace", jSONArray3);
            }
            jSONArray.put(jSONObject4);
            i3++;
            i2 = 0;
        }
        jSONObject2.put("exceptions", jSONArray);
        JSONObject jSONObject5 = new JSONObject();
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("metaData");
        if (jSONObjectOptJSONObject2 != null) {
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("screen");
            if (jSONObjectOptJSONObject3 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject3.optJSONObject("current")) != null) {
                JSONObject jSONObject6 = new JSONObject();
                JSONObject jSONObject7 = new JSONObject();
                String strOptString2 = jSONObjectOptJSONObject.optString("activity");
                strOptString2.getClass();
                JSONObject jSONObjectPut = jSONObject7.put("activity", ez9.K(1024, strOptString2));
                String strOptString3 = jSONObjectOptJSONObject.optString("fragment");
                strOptString3.getClass();
                jSONObject5.put("screen", jSONObject6.put("current", jSONObjectPut.put("fragment", ez9.K(1024, strOptString3))));
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject2.optJSONObject("cms_apm");
            if (jSONObjectOptJSONObject4 != null) {
                JSONObject jSONObject8 = new JSONObject();
                String strOptString4 = jSONObjectOptJSONObject4.optString(MBridgeConstans.APP_ID);
                strOptString4.getClass();
                JSONObject jSONObjectPut2 = jSONObject8.put(MBridgeConstans.APP_ID, ez9.K(512, strOptString4));
                String strOptString5 = jSONObjectOptJSONObject4.optString("launch_id");
                strOptString5.getClass();
                jSONObject5.put("cms_apm", jSONObjectPut2.put("launch_id", ez9.K(512, strOptString5)));
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObjectOptJSONObject2.optJSONObject("anr");
            if (jSONObjectOptJSONObject5 != null) {
                jSONObject5.put("anr", d(jSONObjectOptJSONObject5, 0, vzVar));
            }
        }
        jSONObject2.put("metaData", jSONObject5);
        for (String str3 : cd1.i(MBridgeConstans.DYNAMIC_VIEW_WX_APP, "device", "user", "severityReason")) {
            JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject(str3);
            if (jSONObjectOptJSONObject6 != null) {
                jSONObject2.put(str3, d(jSONObjectOptJSONObject6, 0, vzVar));
            }
        }
        return jSONObject2;
    }

    public final synchronized void a(JSONObject jSONObject, String str, Long l, String str2) throws Throwable {
        try {
            try {
                jSONObject.getClass();
                e(false);
                b(jSONObject, str, l, str2, false);
                h();
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:128:0x02fc  */
    /* JADX WARN: Code duplicated, block: B:135:0x0223 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x0220 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:? A[LOOP:0: B:91:0x0206->B:137:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x01eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x01e8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:? A[LOOP:1: B:80:0x01d0->B:140:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x0031 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0033  */
    /* JADX WARN: Code duplicated, block: B:39:0x0072  */
    /* JADX WARN: Code duplicated, block: B:79:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:90:0x0202  */
    /* JADX WARN: Code duplicated, block: B:93:0x020a  */
    public final void b(JSONObject jSONObject, String str, Long l, String str2, boolean z) throws JSONException, NoSuchAlgorithmException {
        long jB;
        String strA;
        String strE;
        String str3;
        Unit unit;
        Iterable iterableJ;
        e05 it;
        Iterable iterableJ2;
        e05 it2;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("metaData");
        Object objOpt = (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("cms_apm")) == null) ? null : jSONObjectOptJSONObject.opt("launch_id");
        String str4 = objOpt instanceof String ? (String) objOpt : null;
        if (str4 != null) {
            if (StringsKt.V(str4)) {
                str4 = null;
            }
            if (str4 == null) {
                if (str != null) {
                    zg0.p("Required value was null.");
                    return;
                }
                str4 = str;
            }
        } else {
            if (str != null) {
                zg0.p("Required value was null.");
                return;
            }
            str4 = str;
        }
        if (StringsKt.V(str4)) {
            zg0.p("Failed requirement.");
            return;
        }
        if (l == null) {
            jm jmVar = nw4.a;
            jB = nw4.b(jSONObject);
        } else {
            if (l.longValue() <= 0) {
                zg0.p("Failed requirement.");
                return;
            }
            jB = l.longValue();
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("device");
        if (jSONObjectOptJSONObject3 == null || (strA = jSONObjectOptJSONObject3.optString("time")) == null) {
            jm jmVar2 = nw4.a;
            strA = nw4.a(jB);
        } else {
            if (StringsKt.V(strA)) {
                strA = null;
            }
            if (strA == null) {
                jm jmVar3 = nw4.a;
                strA = nw4.a(jB);
            }
        }
        if (System.currentTimeMillis() - jB > 604800000) {
            return;
        }
        JSONArray jSONArray = jSONObject.getJSONArray("exceptions");
        String strU = CollectionsKt.U(jg8.j(0, jSONArray.length()), "|", null, null, new op0(jSONArray, 22), 30);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        Charset charset = Charsets.UTF_8;
        byte[] bytes = (str4 + '|' + jB + '|' + strU).getBytes(charset);
        bytes.getClass();
        byte[] bArrDigest = messageDigest.digest(bytes);
        bArrDigest.getClass();
        String strE2 = oz.E(bArrDigest, "", new ls1(1), 30);
        if (z) {
            strE = strE2;
        } else {
            MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-256");
            byte[] bytes2 = (str4 + '|' + strA + '|' + strU).getBytes(charset);
            bytes2.getClass();
            byte[] bArrDigest2 = messageDigest2.digest(bytes2);
            bArrDigest2.getClass();
            strE = oz.E(bArrDigest2, "", new ls1(2), 30);
        }
        if (c(strE2)) {
            return;
        }
        if ((!z && c(strE)) || new File(this.a, strE.concat(".json")).exists() || new File(this.a, strE.concat(".json.bak")).exists()) {
            return;
        }
        File file = new File(this.a, strE2.concat(".json"));
        if (file.exists() || new File(this.a, strE2.concat(".json.bak")).exists()) {
            return;
        }
        Iterable iterableJ3 = jg8.j(0, jSONArray.length());
        if (!(iterableJ3 instanceof Collection) || !((Collection) iterableJ3).isEmpty()) {
            e05 it3 = iterableJ3.iterator();
            while (true) {
                if (!it3.c) {
                    iterableJ = jg8.j(0, jSONArray.length());
                    if ((iterableJ instanceof Collection) && ((Collection) iterableJ).isEmpty()) {
                        iterableJ2 = jg8.j(0, jSONArray.length());
                        if (!(iterableJ2 instanceof Collection)) {
                            it2 = iterableJ2.iterator();
                            while (true) {
                                if (!it2.c) {
                                    str3 = "java_crash";
                                    break;
                                } else if (Intrinsics.b(jSONArray.getJSONObject(it2.nextInt()).optString("type"), "c")) {
                                    str3 = "native_crash";
                                    break;
                                }
                            }
                        } else {
                            it2 = iterableJ2.iterator();
                            while (true) {
                                if (!it2.c) {
                                    str3 = "java_crash";
                                    break;
                                } else if (Intrinsics.b(jSONArray.getJSONObject(it2.nextInt()).optString("type"), "c")) {
                                    str3 = "native_crash";
                                    break;
                                }
                            }
                        }
                    } else {
                        it = iterableJ.iterator();
                        while (true) {
                            if (!it.c) {
                                iterableJ2 = jg8.j(0, jSONArray.length());
                                if (!(iterableJ2 instanceof Collection) || !((Collection) iterableJ2).isEmpty()) {
                                    it2 = iterableJ2.iterator();
                                    while (true) {
                                        if (!it2.c) {
                                            str3 = "java_crash";
                                            break;
                                        } else if (Intrinsics.b(jSONArray.getJSONObject(it2.nextInt()).optString("type"), "c")) {
                                            str3 = "native_crash";
                                            break;
                                        }
                                    }
                                } else {
                                    str3 = "java_crash";
                                    break;
                                }
                            } else if (Intrinsics.b(jSONArray.getJSONObject(it.nextInt()).optString("errorClass"), "ANR")) {
                                str3 = "anr";
                            }
                        }
                    }
                } else {
                    String strOptString = jSONArray.getJSONObject(it3.nextInt()).optString("errorClass");
                    strOptString.getClass();
                    if (d.o(strOptString, "OutOfMemoryError", false)) {
                        str3 = "java_oom";
                    }
                }
            }
        } else {
            iterableJ = jg8.j(0, jSONArray.length());
            if (iterableJ instanceof Collection) {
                it = iterableJ.iterator();
                while (true) {
                    if (!it.c) {
                        iterableJ2 = jg8.j(0, jSONArray.length());
                        if (!(iterableJ2 instanceof Collection)) {
                            it2 = iterableJ2.iterator();
                            while (true) {
                                if (!it2.c) {
                                    str3 = "java_crash";
                                    break;
                                } else if (Intrinsics.b(jSONArray.getJSONObject(it2.nextInt()).optString("type"), "c")) {
                                    str3 = "native_crash";
                                    break;
                                }
                            }
                        } else {
                            it2 = iterableJ2.iterator();
                            while (true) {
                                if (!it2.c) {
                                    str3 = "java_crash";
                                    break;
                                } else if (Intrinsics.b(jSONArray.getJSONObject(it2.nextInt()).optString("type"), "c")) {
                                    str3 = "native_crash";
                                    break;
                                }
                            }
                        }
                    } else if (Intrinsics.b(jSONArray.getJSONObject(it.nextInt()).optString("errorClass"), "ANR")) {
                        str3 = "anr";
                    }
                }
            } else {
                it = iterableJ.iterator();
                while (true) {
                    if (!it.c) {
                        iterableJ2 = jg8.j(0, jSONArray.length());
                        if (!(iterableJ2 instanceof Collection)) {
                            it2 = iterableJ2.iterator();
                            while (true) {
                                if (!it2.c) {
                                    str3 = "java_crash";
                                    break;
                                } else if (Intrinsics.b(jSONArray.getJSONObject(it2.nextInt()).optString("type"), "c")) {
                                    str3 = "native_crash";
                                    break;
                                }
                            }
                        } else {
                            it2 = iterableJ2.iterator();
                            while (true) {
                                if (!it2.c) {
                                    str3 = "java_crash";
                                    break;
                                } else if (Intrinsics.b(jSONArray.getJSONObject(it2.nextInt()).optString("type"), "c")) {
                                    str3 = "native_crash";
                                    break;
                                }
                            }
                        }
                    } else if (Intrinsics.b(jSONArray.getJSONObject(it.nextInt()).optString("errorClass"), "ANR")) {
                        str3 = "anr";
                    }
                }
            }
        }
        JSONObject jSONObjectPut = new JSONObject().put("id", strE2).put("launch_id", str4).put("kind", str3).put("source", "apm_crash").put("captured_time", strA).put("occurred_at_ms", jB).put("occurred_at_source", str2 == null ? NotificationCompat.CATEGORY_EVENT : str2).put("received_at_ms", System.currentTimeMillis()).put(NotificationCompat.CATEGORY_EVENT, jSONObject);
        String string = jSONObjectPut.toString();
        string.getClass();
        Charset charset2 = Charsets.UTF_8;
        byte[] bytes3 = string.getBytes(charset2);
        bytes3.getClass();
        if (bytes3.length > 1048576) {
            jSONObjectPut.put(NotificationCompat.CATEGORY_EVENT, g(jSONObject)).put("evidence_truncated", true).put("original_bytes", bytes3.length).put("truncation_reason", "record_budget");
            String string2 = jSONObjectPut.toString();
            string2.getClass();
            bytes3 = string2.getBytes(charset2);
            bytes3.getClass();
        }
        this.c.add(file.getName());
        try {
            AtomicFile atomicFile = new AtomicFile(file);
            FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
            try {
                fileOutputStreamStartWrite.write(bytes3);
                atomicFile.finishWrite(fileOutputStreamStartWrite);
                file.setLastModified(jB);
                this.c.remove(file.getName());
                try {
                    px8 px8Var = Result.Companion;
                    Function0 function0 = this.d;
                    if (function0 != null) {
                        function0.invoke();
                        unit = Unit.a;
                    } else {
                        unit = null;
                    }
                    Result.m806constructorimpl(unit);
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    js1.u(th);
                }
            } catch (Throwable th2) {
                atomicFile.failWrite(fileOutputStreamStartWrite);
                throw th2;
            }
        } catch (Throwable th3) {
            this.c.remove(file.getName());
            throw th3;
        }
    }

    public final boolean c(String str) {
        Object objH;
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(Boolean.valueOf(Arrays.equals(new AtomicFile(new File(this.a, str.concat(".ack"))).readFully(), new byte[]{1})));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m812isFailureimpl(objH)) {
            objH = bool;
        }
        return ((Boolean) objH).booleanValue();
    }

    public final void e(boolean z) {
        long jLastModified;
        Object objH;
        long jCurrentTimeMillis = System.currentTimeMillis() - 604800000;
        File[] fileArrListFiles = this.a.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file : fileArrListFiles) {
            if (!this.c.contains(file.getName())) {
                arrayList.add(file);
            }
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            File file2 = (File) obj;
            if (z && (js1.w(file2, ".json", false) || js1.w(file2, ".json.bak", false))) {
                long jLastModified2 = file2.lastModified();
                try {
                    px8 px8Var = Result.Companion;
                    objH = Result.m806constructorimpl(Long.valueOf(new JSONObject(tm3.e(file2, Charsets.UTF_8)).getLong("occurred_at_ms")));
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th);
                }
                Long lValueOf = Long.valueOf(file2.lastModified());
                if (Result.m812isFailureimpl(objH)) {
                    objH = lValueOf;
                }
                jLastModified = Math.min(jLastModified2, ((Number) objH).longValue());
            } else {
                jLastModified = file2.lastModified();
            }
            if (jLastModified < jCurrentTimeMillis) {
                file2.delete();
            } else if (z && jLastModified != file2.lastModified()) {
                file2.setLastModified(jLastModified);
            }
        }
    }

    public final ArrayList f() {
        File file = this.a;
        File[] fileArrListFiles = file.listFiles();
        int i2 = 0;
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file2 : fileArrListFiles) {
            if (js1.w(file2, ".json", false) || js1.w(file2, ".json.bak", false)) {
                arrayList.add(file2);
            }
        }
        ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            String name = ((File) obj).getName();
            name.getClass();
            arrayList2.add(new File(file, StringsKt.b0(name, ".bak")));
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList2.get(i4);
            i4++;
            if (hashSet.add(((File) obj2).getName())) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size3 = arrayList3.size();
        while (i2 < size3) {
            Object obj3 = arrayList3.get(i2);
            i2++;
            if (!c(vm3.m((File) obj3))) {
                arrayList4.add(obj3);
            }
        }
        return arrayList4;
    }

    public final void h() {
        ArrayList arrayListF = f();
        ArrayList arrayList = new ArrayList();
        int size = arrayListF.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayListF.get(i2);
            i2++;
            if (!this.c.contains(((File) obj).getName())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayListR0 = CollectionsKt.r0(CollectionsKt.i0(arrayList, new uo(9)));
        int size2 = arrayListR0.size();
        long length = 0;
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayListR0.get(i3);
            i3++;
            length += ((File) obj2).length();
        }
        while (true) {
            if (arrayListR0.size() <= 50 && length <= ServiceProvider.HTTP_CACHE_DISK_SIZE) {
                return;
            }
            File file = (File) arrayListR0.remove(0);
            length -= file.length();
            new AtomicFile(file).delete();
        }
    }
}
