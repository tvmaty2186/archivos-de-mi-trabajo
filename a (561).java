package com.crazymaple.apm.crash;

import android.util.AtomicFile;
import com.unity3d.services.core.di.ServiceProvider;
import defpackage.cd1;
import defpackage.dd1;
import defpackage.j2b;
import defpackage.jm;
import defpackage.js1;
import defpackage.nw4;
import defpackage.rt1;
import defpackage.uo;
import defpackage.v10;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.UUID;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final File a;
    public final rt1 b;
    public final Function0 c;

    public a(File file, rt1 rt1Var) {
        AnrCandidateStore$1 anrCandidateStore$1 = AnrCandidateStore$1.INSTANCE;
        anrCandidateStore$1.getClass();
        this.a = file;
        this.b = rt1Var;
        this.c = anrCandidateStore$1;
        if (file.mkdirs() || file.isDirectory()) {
            e();
        } else {
            j2b.h("Check failed.");
            throw null;
        }
    }

    public static File a(File file) {
        File file2 = new File(v10.e(file, new StringBuilder(), ".bak"));
        if (!file2.exists()) {
            file2 = null;
        }
        return file2 == null ? file : file2;
    }

    public static String d(JSONObject jSONObject) {
        return jSONObject.getJSONObject("metaData").getJSONObject("cms_apm").getString("launch_id");
    }

    public static JSONObject f(File file) {
        if (!file.exists() && !new File(v10.e(file, new StringBuilder(), ".bak")).exists()) {
            return null;
        }
        try {
            byte[] fully = new AtomicFile(file).readFully();
            fully.getClass();
            JSONObject jSONObject = new JSONObject(new String(fully, Charsets.UTF_8));
            jm jmVar = nw4.a;
            nw4.b(jSONObject);
            String strD = d(jSONObject);
            strD.getClass();
            if (StringsKt.V(strD)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            jSONObject.getJSONObject("metaData").getJSONObject("anr");
            return jSONObject;
        } catch (IllegalArgumentException | JSONException unused) {
            return null;
        }
    }

    public final synchronized void b(JSONObject jSONObject) {
        jSONObject.getClass();
        this.b.a(jSONObject, null, null, null);
        String strD = d(jSONObject);
        strD.getClass();
        File fileC = c(strD);
        File fileA = a(fileC);
        if (fileA.exists()) {
            long jLastModified = fileA.lastModified();
            jm jmVar = nw4.a;
            if (jLastModified == nw4.b(jSONObject)) {
                new AtomicFile(fileC).delete();
            }
        }
    }

    public final File c(String str) {
        StringBuilder sb = new StringBuilder();
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        sb.append(UUID.nameUUIDFromBytes(bytes));
        sb.append(".json");
        return new File(this.a, sb.toString());
    }

    public final void e() {
        File file = this.a;
        File[] fileArrListFiles = file.listFiles();
        int i2 = 0;
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        ArrayList arrayList = new ArrayList();
        for (File file2 : fileArrListFiles) {
            if (js1.w(file2, ".json", false) || js1.w(file2, ".json.bak", false) || js1.w(file2, ".json.new", false)) {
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
            arrayList2.add(new File(file, StringsKt.b0(StringsKt.b0(name, ".bak"), ".new")));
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
        int i5 = 0;
        while (i5 < size3) {
            Object obj3 = arrayList3.get(i5);
            i5++;
            File file3 = (File) obj3;
            new File(v10.e(file3, new StringBuilder(), ".new")).delete();
            File fileA = a(file3);
            if (!fileA.exists() || ((Number) this.c.invoke()).longValue() - fileA.lastModified() > 604800000) {
                new AtomicFile(file3).delete();
            } else {
                arrayList4.add(obj3);
            }
        }
        long length = 0;
        for (Object obj4 : CollectionsKt.i0(arrayList4, new uo(this))) {
            int i6 = i2 + 1;
            if (i2 < 0) {
                cd1.n();
                throw null;
            }
            File file4 = (File) obj4;
            length += a(file4).length();
            if (i2 >= 50 || length > ServiceProvider.HTTP_CACHE_DISK_SIZE) {
                new AtomicFile(file4).delete();
            }
            i2 = i6;
        }
    }
}
