package com.crazymaple.apm.transport;

import android.os.SystemClock;
import android.util.AtomicFile;
import androidx.core.app.NotificationCompat;
import defpackage.a1;
import defpackage.as;
import defpackage.cb;
import defpackage.cd1;
import defpackage.db;
import defpackage.dd1;
import defpackage.do3;
import defpackage.dv9;
import defpackage.e05;
import defpackage.ir;
import defpackage.it8;
import defpackage.j2b;
import defpackage.jg8;
import defpackage.js1;
import defpackage.jx2;
import defpackage.l;
import defpackage.l8c;
import defpackage.m;
import defpackage.oz;
import defpackage.px8;
import defpackage.tb9;
import defpackage.te6;
import defpackage.ti1;
import defpackage.uo;
import defpackage.vm3;
import defpackage.xj6;
import defpackage.y02;
import defpackage.zg0;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final Regex n = new Regex("[a-zA-Z0-9-]{1,128}");
    public static final List o = cd1.i("samples", "all_threads", "merged_stacks", "resource_samples", "profiling_trace_base64", "crash_evidence", "anr_evidence", "main_looper", "culprit_stack");
    public final File a;
    public final int b;
    public final long c;
    public final boolean d;
    public final ir e;
    public final LinkedHashMap f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f744h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final LinkedHashMap f745i;
    public final long j;
    public final long k;
    public volatile db l;
    public volatile String m;

    public c(File file, File file2, int i2) {
        int i3 = (i2 & 2) != 0 ? 50 : Integer.MAX_VALUE;
        long j = (i2 & 4) != 0 ? 67108864L : Long.MAX_VALUE;
        boolean z = (i2 & 8) != 0;
        file2 = (i2 & 16) != 0 ? new File(file, "events") : file2;
        this.a = file;
        this.b = i3;
        this.c = j;
        this.d = z;
        this.e = new ir(file2, new ApmReportStore$events$1(this));
        this.f = new LinkedHashMap();
        this.f745i = new LinkedHashMap();
        this.j = System.currentTimeMillis();
        this.k = SystemClock.elapsedRealtime();
    }

    public final long a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("attachment_refs");
        if (jSONObjectOptJSONObject == null) {
            return 0L;
        }
        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
        itKeys.getClass();
        Iterator it = new jx2(kotlin.sequences.a.j(tb9.c(itKeys), new as(jSONObjectOptJSONObject, 0)), new it8(15), 0).iterator();
        long length = 0;
        while (true) {
            a1 a1Var = (a1) it;
            if (!a1Var.hasNext()) {
                return length;
            }
            String str = (String) a1Var.next();
            if (Intrinsics.b(str, new File(str).getName())) {
                str.getClass();
                if (d.o(str, ".data", false)) {
                    length += new File(this.a, str).length();
                }
            }
            zg0.p("Failed requirement.");
            return 0L;
        }
    }

    public final void b() throws Throwable {
        d();
        long jElapsedRealtime = ((SystemClock.elapsedRealtime() + this.j) - this.k) - 604800000;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : this.f.entrySet()) {
            if (((JSONObject) entry.getValue()).optLong("created_at_ms") < jElapsedRealtime) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        Iterator it = CollectionsKt.q0(linkedHashMap.keySet()).iterator();
        while (it.hasNext()) {
            i(new File(this.a, do3.i((String) it.next(), ".json")));
        }
    }

    public final void c(String str) {
        long jK0 = CollectionsKt.k0(this.f745i.values());
        Set setEntrySet = this.f.entrySet();
        setEntrySet.getClass();
        for (Object obj : CollectionsKt.i0(setEntrySet, ti1.a(new cb(16), new cb(17)))) {
            obj.getClass();
            Map.Entry entry = (Map.Entry) obj;
            if (jK0 <= this.c && this.f.size() <= this.b) {
                return;
            }
            if (!Intrinsics.b(entry.getKey(), str) && !Intrinsics.b(entry.getKey(), this.m)) {
                Long l = (Long) this.f745i.get(entry.getKey());
                jK0 -= l != null ? l.longValue() : 0L;
                i(new File(this.a, dv9.l(new StringBuilder(), (String) entry.getKey(), ".json")));
            }
        }
    }

    public final void d() throws Throwable {
        JSONObject jSONObjectOptJSONObject;
        Object objH;
        LinkedHashMap linkedHashMap = this.f745i;
        if (this.g) {
            return;
        }
        File file = this.a;
        if (!file.mkdirs() && !file.isDirectory()) {
            j2b.h("Check failed.");
            return;
        }
        File[] fileArrListFiles = file.listFiles(new l(4));
        int i2 = 0;
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList(fileArrListFiles.length);
        for (File file2 : fileArrListFiles) {
            if (js1.w(file2, ".bak", false)) {
                String name = file2.getName();
                name.getClass();
                file2 = new File(file, StringsKt.b0(name, ".bak"));
            }
            arrayList.add(file2);
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            if (hashSet.add(((File) obj).getName())) {
                arrayList2.add(obj);
            }
        }
        int size2 = arrayList2.size();
        int i4 = 0;
        while (true) {
            LinkedHashMap linkedHashMap2 = this.f;
            if (i4 >= size2) {
                this.g = true;
                this.f744h = true;
                for (Map.Entry entry : kotlin.collections.b.p(linkedHashMap2).entrySet()) {
                    String str = (String) entry.getKey();
                    JSONObject jSONObject = (JSONObject) entry.getValue();
                    try {
                        linkedHashMap.put(str, Long.valueOf(l(str, jSONObject)));
                        List list = o;
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    String str2 = (String) it.next();
                                    if (jSONObject.has(str2) && ((jSONObjectOptJSONObject = jSONObject.optJSONObject(str2)) == null || !jSONObjectOptJSONObject.optBoolean("attachment_summary"))) {
                                    }
                                }
                                n(str, jSONObject);
                            }
                        }
                        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("android_exit_evidence");
                        if (jSONObjectOptJSONObject2 == null || !jSONObjectOptJSONObject2.has("trace_base64")) {
                            linkedHashMap.put(str, Long.valueOf(l(str, jSONObject)));
                        } else {
                            n(str, jSONObject);
                        }
                    } catch (Exception unused) {
                    }
                }
                this.f744h = false;
                if (this.d) {
                    e(new File(file, "lag"));
                    if (Intrinsics.b(file.getName(), "reports")) {
                        e(new File(file.getParentFile(), "associations"));
                    }
                }
                c(null);
                long jElapsedRealtime = ((SystemClock.elapsedRealtime() + this.j) - this.k) - 604800000;
                File[] fileArrListFiles2 = file.listFiles();
                if (fileArrListFiles2 == null) {
                    fileArrListFiles2 = new File[0];
                }
                ArrayList arrayList3 = new ArrayList();
                for (File file3 : fileArrListFiles2) {
                    if (file3.isFile() && file3.lastModified() < jElapsedRealtime && !oz.Q(new String[]{"json", "bak"}).contains(vm3.l(file3))) {
                        arrayList3.add(file3);
                    }
                }
                int size3 = arrayList3.size();
                while (i2 < size3) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    ((File) obj2).delete();
                }
                return;
            }
            Object obj3 = arrayList2.get(i4);
            i4++;
            File file4 = (File) obj3;
            try {
                px8 px8Var = Result.Companion;
                FileInputStream fileInputStreamOpenRead = new AtomicFile(file4).openRead();
                try {
                    fileInputStreamOpenRead.getClass();
                    byte[] bArrI = te6.I(fileInputStreamOpenRead);
                    fileInputStreamOpenRead.close();
                    if (bArrI == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    objH = Result.m806constructorimpl(new JSONObject(new String(bArrI, Charsets.UTF_8)));
                    JSONObject jSONObject2 = (JSONObject) (Result.m812isFailureimpl(objH) ? null : objH);
                    if (jSONObject2 != null) {
                        if (!jSONObject2.has("created_at_ms")) {
                            jSONObject2.put("created_at_ms", file4.lastModified());
                        }
                        linkedHashMap2.put(vm3.m(file4), jSONObject2);
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        l8c.b(fileInputStreamOpenRead, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th3);
            }
        }
    }

    public final void e(File file) {
        LinkedHashMap linkedHashMap = this.f;
        if (file.isDirectory()) {
            c cVar = new c(file, null, 16);
            for (Pair pair : cVar.h()) {
                File file2 = (File) pair.component1();
                JSONObject jSONObject = (JSONObject) pair.component2();
                try {
                    String string = jSONObject.getString("id");
                    string.getClass();
                    if (n.matches(string)) {
                        if (Intrinsics.b(file2.getName(), string + ".json")) {
                            if (!linkedHashMap.containsKey(string)) {
                                this.f744h = true;
                                try {
                                    n(string, cVar.g(jSONObject));
                                    this.f744h = false;
                                } catch (Throwable th) {
                                    this.f744h = false;
                                    throw th;
                                }
                            }
                            Object obj = linkedHashMap.get(string);
                            if (obj == null) {
                                throw new IllegalArgumentException("Required value was null.");
                            }
                            g((JSONObject) obj);
                            cVar.i(file2);
                        }
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                } catch (Exception unused) {
                    continue;
                }
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
            if (fileArrListFiles.length == 0) {
                file.delete();
            }
        }
    }

    public final synchronized void f(String str) {
        this.m = str;
    }

    public final synchronized JSONObject g(JSONObject jSONObject) {
        try {
            d();
            JSONObject jSONObject2 = (JSONObject) this.f.get(jSONObject.optString("id"));
            if (jSONObject2 != null) {
                jSONObject = jSONObject2;
            }
            JSONObject jSONObject3 = new JSONObject(jSONObject.toString());
            Iterator it = cd1.i("timeline_base64", "timeline_status", "timeline_attachment").iterator();
            while (it.hasNext()) {
                jSONObject3.remove((String) it.next());
            }
            JSONArray jSONArrayOptJSONArray = jSONObject3.optJSONArray("attachment_policy");
            if (jSONArrayOptJSONArray != null) {
                IntRange intRangeJ = jg8.j(0, jSONArrayOptJSONArray.length());
                ArrayList arrayList = new ArrayList();
                e05 it2 = intRangeJ.iterator();
                while (it2.c) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(it2.nextInt());
                    if (jSONObjectOptJSONObject != null) {
                        arrayList.add(jSONObjectOptJSONObject);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    if (!Intrinsics.b(((JSONObject) obj).optString("name"), "timeline")) {
                        arrayList2.add(obj);
                    }
                }
                jSONObject3.put("attachment_policy", new JSONArray((Collection) arrayList2));
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject3.optJSONObject("attachment_refs");
            if (jSONObjectOptJSONObject2 == null) {
                return jSONObject3;
            }
            Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
            itKeys.getClass();
            while (true) {
                if (!itKeys.hasNext()) {
                    jSONObject3.remove("attachment_refs");
                    return jSONObject3;
                }
                String next = itKeys.next();
                if (!Intrinsics.b(next, "timeline_base64")) {
                    String string = jSONObjectOptJSONObject2.getString(next);
                    if (Intrinsics.b(string, new File(string).getName())) {
                        string.getClass();
                        if (d.o(string, ".data", false)) {
                            byte[] fully = new AtomicFile(new File(this.a, string)).readFully();
                            fully.getClass();
                            Object obj2 = new JSONObject(new String(fully, Charsets.UTF_8)).get("value");
                            if (Intrinsics.b(next, "exit_trace_base64")) {
                                JSONObject jSONObjectOptJSONObject3 = jSONObject3.optJSONObject("android_exit_evidence");
                                if (jSONObjectOptJSONObject3 != null) {
                                    jSONObjectOptJSONObject3.put("trace_base64", obj2);
                                }
                            } else {
                                jSONObject3.put(next, obj2);
                            }
                        }
                    }
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized List h() {
        ArrayList arrayList;
        try {
            b();
            Set setEntrySet = this.f.entrySet();
            setEntrySet.getClass();
            List<Map.Entry> listI0 = CollectionsKt.i0(setEntrySet, new uo(3));
            arrayList = new ArrayList(dd1.o(listI0, 10));
            for (Map.Entry entry : listI0) {
                arrayList.add(new Pair(new File(this.a, ((String) entry.getKey()) + ".json"), new JSONObject(((JSONObject) entry.getValue()).toString())));
            }
        } catch (Throwable th) {
            throw th;
        }
        return CollectionsKt.i0(arrayList, new uo(4));
    }

    public final synchronized void i(File file) {
        Unit unit;
        try {
            file.getClass();
            d();
            String strM = vm3.m(file);
            this.f.remove(strM);
            this.f745i.remove(strM);
            try {
                px8 px8Var = Result.Companion;
                db dbVar = this.l;
                if (dbVar != null) {
                    dbVar.invoke();
                    unit = Unit.a;
                } else {
                    unit = null;
                }
                Result.m806constructorimpl(unit);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                Result.m806constructorimpl(new Result.Failure(th));
            }
            new AtomicFile(file).delete();
            new File(this.a, strM.concat(".zip")).delete();
            File[] fileArrListFiles = this.a.listFiles(new m(strM, 1));
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
            for (File file2 : fileArrListFiles) {
                file2.delete();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized void j(String str, JSONObject jSONObject) {
        long jElapsedRealtime;
        try {
            str.getClass();
            jSONObject.getClass();
            if (!n.matches(str)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            b();
            if (!jSONObject.has("created_at_ms")) {
                JSONObject jSONObject2 = (JSONObject) this.f.get(str);
                if (jSONObject2 != null) {
                    jElapsedRealtime = jSONObject2.optLong("created_at_ms");
                } else {
                    jElapsedRealtime = (SystemClock.elapsedRealtime() + this.j) - this.k;
                }
                jSONObject.put("created_at_ms", jElapsedRealtime);
            }
            n(str, jSONObject);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void k(String str, JSONObject jSONObject) {
        str.getClass();
        if (!n.matches(str)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        d();
        if (!new File(this.a, str.concat(".json")).exists() && !new File(this.a, str.concat(".json.bak")).exists()) {
            j(str, jSONObject);
        }
    }

    public final long l(String str, JSONObject jSONObject) {
        return a(jSONObject) + new File(this.a, do3.i(str, ".json")).length();
    }

    public final synchronized void m(String str, Function1 function1) {
        str.getClass();
        if (!n.matches(str)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        d();
        JSONObject jSONObject = (JSONObject) this.f.get(str);
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
        function1.invoke(jSONObject2);
        n(str, jSONObject2);
    }

    /* JADX WARN: Code duplicated, block: B:108:0x026c  */
    /* JADX WARN: Code duplicated, block: B:110:0x0273 A[LOOP:1: B:109:0x0271->B:110:0x0273, LOOP_END] */
    public final void n(final String str, JSONObject jSONObject) throws Throwable {
        int i2;
        int i3;
        int size;
        int i4;
        int i5;
        Unit unit;
        Object objRemove;
        Iterator it;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
        JSONObject jSONObject3 = (JSONObject) this.f.get(str);
        String string = (jSONObject3 == null || (jSONObjectOptJSONObject3 = jSONObject3.optJSONObject("attachment_refs")) == null) ? null : jSONObjectOptJSONObject3.toString();
        JSONObject jSONObjectOptJSONObject4 = jSONObject2.optJSONObject("attachment_refs");
        if (jSONObjectOptJSONObject4 == null) {
            jSONObjectOptJSONObject4 = new JSONObject();
        }
        ArrayList arrayList = new ArrayList();
        try {
            Iterator it2 = o.iterator();
            while (it2.hasNext()) {
                try {
                    String str2 = (String) it2.next();
                    Object objOpt = jSONObject2.opt(str2);
                    if (objOpt == null || (jSONObjectOptJSONObject4.has(str2) && (objOpt instanceof JSONObject) && ((JSONObject) objOpt).optBoolean("attachment_summary"))) {
                        it = it2;
                    } else {
                        String string2 = new JSONObject().put("value", objOpt).toString();
                        string2.getClass();
                        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                        byte[] bytes = string2.getBytes(Charsets.UTF_8);
                        bytes.getClass();
                        byte[] bArrDigest = messageDigest.digest(bytes);
                        bArrDigest.getClass();
                        it = it2;
                        String str3 = str + '-' + oz.E(bArrDigest, "", new cb(18), 30) + ".data";
                        if (!new File(this.a, str3).exists()) {
                            File file = new File(this.a, str3);
                            arrayList.add(file);
                            xj6.v(file, string2);
                        }
                        jSONObjectOptJSONObject4.put(str2, str3);
                        jSONObject2.remove(str2);
                        if (Intrinsics.b(str2, "crash_evidence") || Intrinsics.b(str2, "anr_evidence")) {
                            JSONObject jSONObject4 = objOpt instanceof JSONObject ? (JSONObject) objOpt : null;
                            jSONObject2.put(str2, new JSONObject().put("attachment_summary", true).put("occurred_at_ms", jSONObject4 != null ? jSONObject4.optLong("occurred_at_ms") : 0L).put(NotificationCompat.CATEGORY_EVENT, new JSONObject().put("device", new JSONObject().put("time", (jSONObject4 == null || (jSONObjectOptJSONObject = jSONObject4.optJSONObject(NotificationCompat.CATEGORY_EVENT)) == null || (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("device")) == null) ? null : jSONObjectOptJSONObject2.optString("time")))));
                        }
                    }
                    it2 = it;
                } catch (Throwable th) {
                    th = th;
                    i2 = 0;
                    i3 = 0;
                }
            }
            JSONObject jSONObjectOptJSONObject5 = jSONObject2.optJSONObject("android_exit_evidence");
            if (jSONObjectOptJSONObject5 != null && (objRemove = jSONObjectOptJSONObject5.remove("trace_base64")) != null) {
                String string3 = new JSONObject().put("value", objRemove).toString();
                string3.getClass();
                String str4 = str + "-exit-" + UUID.randomUUID() + ".data";
                arrayList.add(new File(this.a, str4));
                xj6.v(new File(this.a, str4), string3);
                jSONObjectOptJSONObject4.put("exit_trace_base64", str4);
            }
            jSONObject2.put("attachment_refs", jSONObjectOptJSONObject4);
            String string4 = jSONObject2.toString();
            string4.getClass();
            byte[] bytes2 = string4.getBytes(Charsets.UTF_8);
            bytes2.getClass();
            long length = ((long) bytes2.length) + a(jSONObject2);
            if (length <= this.c) {
                xj6.v(new File(this.a, str + ".json"), string4);
                try {
                    this.f.put(str, jSONObject2);
                    this.f745i.put(str, Long.valueOf(length));
                    if (!this.f744h) {
                        try {
                            c(str);
                        } catch (Throwable th2) {
                            th = th2;
                            i2 = 0;
                            i3 = 1;
                        }
                    }
                    try {
                        px8 px8Var = Result.Companion;
                        db dbVar = this.l;
                        if (dbVar != null) {
                            dbVar.invoke();
                            unit = Unit.a;
                        } else {
                            unit = null;
                        }
                        Result.m806constructorimpl(unit);
                    } catch (Throwable th3) {
                        px8 px8Var2 = Result.Companion;
                        Result.m806constructorimpl(new Result.Failure(th3));
                    }
                    if (Intrinsics.b(string, jSONObjectOptJSONObject4.toString())) {
                        return;
                    }
                    Iterator<String> itKeys = jSONObjectOptJSONObject4.keys();
                    itKeys.getClass();
                    i5 = 1;
                    try {
                        final Set setO = kotlin.sequences.a.o(kotlin.sequences.a.j(tb9.c(itKeys), new as(jSONObjectOptJSONObject4, 1)));
                        File[] fileArrListFiles = this.a.listFiles(new FileFilter() { // from class: bs
                            @Override // java.io.FileFilter
                            public final boolean accept(File file2) {
                                String name = file2.getName();
                                name.getClass();
                                if (d.y(name, str + '-', false) && vm3.l(file2).equals("data")) {
                                    if (!setO.contains(file2.getName())) {
                                        return true;
                                    }
                                }
                                return false;
                            }
                        });
                        if (fileArrListFiles == null) {
                            i2 = 0;
                            try {
                                fileArrListFiles = new File[0];
                            } catch (Throwable th4) {
                                th = th4;
                            }
                        } else {
                            i2 = 0;
                        }
                        int length2 = fileArrListFiles.length;
                        for (int i6 = i2; i6 < length2; i6++) {
                            fileArrListFiles[i6].delete();
                        }
                        return;
                    } catch (Throwable th5) {
                        th = th5;
                        i2 = 0;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    i2 = 0;
                    i5 = 1;
                }
                i3 = i5;
                if (i3 == 0) {
                    size = arrayList.size();
                    i4 = i2;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        new AtomicFile((File) obj).delete();
                    }
                }
                throw th;
            }
            i2 = 0;
            try {
                throw new IllegalArgumentException("Diagnostic report exceeds store byte budget");
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Throwable th8) {
            th = th8;
            i2 = 0;
        }
        i3 = i2;
        if (i3 == 0) {
            size = arrayList.size();
            i4 = i2;
            while (i4 < size) {
                Object obj2 = arrayList.get(i4);
                i4++;
                new AtomicFile((File) obj2).delete();
            }
        }
        throw th;
    }
}
