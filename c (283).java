package com.crazymaple.apm.crash;

import defpackage.e05;
import defpackage.jg8;
import defpackage.jm;
import defpackage.l8c;
import defpackage.nw4;
import defpackage.px8;
import defpackage.rt1;
import defpackage.sm3;
import defpackage.uo;
import defpackage.vm3;
import defpackage.yl3;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.d;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final Regex f = new Regex("([0-9]{13})_[0-9a-f]{32}_c_[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}_(?:startupcrash|not-jvm)\\.json");
    public final List a;
    public final rt1 b;
    public final Function2 c;
    public final Function0 d;
    public final List e;

    public c(List list, rt1 rt1Var, Function2 function2, ArrayList arrayList) {
        NativeReportImporter$2 nativeReportImporter$2 = NativeReportImporter$2.INSTANCE;
        list.getClass();
        nativeReportImporter$2.getClass();
        this.a = list;
        this.b = rt1Var;
        this.c = function2;
        this.d = nativeReportImporter$2;
        this.e = arrayList;
    }

    public static Long b(File file, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        Long lW0;
        if (!jSONObject.has("occurred_at_ms") && (((jSONObjectOptJSONObject = jSONObject.optJSONObject("device")) == null || !jSONObjectOptJSONObject.has("time") || jSONObjectOptJSONObject.isNull("time")) && (jSONArrayOptJSONArray = jSONObject.optJSONArray("exceptions")) != null)) {
            Iterable iterableJ = jg8.j(0, jSONArrayOptJSONArray.length());
            if (!(iterableJ instanceof Collection) || !((Collection) iterableJ).isEmpty()) {
                e05 it = iterableJ.iterator();
                while (it.c) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(it.nextInt());
                    if (Intrinsics.b(jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optString("errorClass") : null, "java.lang.OutOfMemoryError")) {
                        String name = file.getName();
                        name.getClass();
                        MatchResult matchResultMatchEntire = f.matchEntire(name);
                        if (matchResultMatchEntire == null || (lW0 = StringsKt.w0((String) matchResultMatchEntire.c().get(1))) == null) {
                            break;
                            break;
                        }
                        long jLongValue = lW0.longValue();
                        if (jLongValue <= 0 || jLongValue % 1000 != 0) {
                            break;
                        }
                        return lW0;
                    }
                }
            }
        }
        return null;
    }

    public static void c(File file, File file2) throws IOException {
        if (file.exists()) {
            File canonicalFile = file.getCanonicalFile();
            File absoluteFile = file.getAbsoluteFile();
            absoluteFile.getClass();
            yl3 yl3VarC = sm3.c(absoluteFile);
            File fileA = yl3VarC.a();
            ArrayList arrayListN = vm3.n(yl3VarC.b());
            String str = File.separator;
            str.getClass();
            if (Intrinsics.b(canonicalFile, vm3.p(fileA, CollectionsKt.U(arrayListN, str, null, null, null, 62)))) {
                if (!Intrinsics.b(file.getCanonicalFile(), file2)) {
                    String canonicalPath = file.getCanonicalPath();
                    canonicalPath.getClass();
                    if (!d.y(canonicalPath, file2.getPath() + str, false)) {
                        return;
                    }
                }
                if (file.isDirectory()) {
                    File[] fileArrListFiles = file.listFiles();
                    if (fileArrListFiles == null) {
                        fileArrListFiles = new File[0];
                    }
                    for (File file3 : fileArrListFiles) {
                        file3.getClass();
                        c(file3, file2);
                    }
                }
                file.delete();
            }
        }
    }

    public final synchronized void a() {
        long jB;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObject;
        try {
            for (File file : this.e) {
                try {
                    px8 px8Var = Result.Companion;
                    File canonicalFile = file.getCanonicalFile();
                    canonicalFile.getClass();
                    c(file, canonicalFile);
                    Result.m806constructorimpl(Unit.a);
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    Result.m806constructorimpl(new Result.Failure(th));
                }
            }
            for (File file2 : this.a) {
                File[] fileArrListFiles = file2.listFiles();
                if (fileArrListFiles == null) {
                    fileArrListFiles = new File[0];
                }
                ArrayList arrayList = new ArrayList();
                for (File file3 : fileArrListFiles) {
                    if (file3.isFile()) {
                        String name = file3.getName();
                        name.getClass();
                        if (d.o(name, ".static_data.json", false) && ((Number) this.d.invoke()).longValue() - file3.lastModified() > 604800000) {
                            arrayList.add(file3);
                        }
                    }
                }
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    ((File) obj).delete();
                }
                File[] fileArrListFiles2 = file2.listFiles();
                if (fileArrListFiles2 == null) {
                    fileArrListFiles2 = new File[0];
                }
                ArrayList arrayList2 = new ArrayList();
                for (File file4 : fileArrListFiles2) {
                    if (file4.isFile()) {
                        String name2 = file4.getName();
                        name2.getClass();
                        if (d.o(name2, ".json", false)) {
                            String name3 = file4.getName();
                            name3.getClass();
                            if (!d.o(name3, ".static_data.json", false)) {
                                arrayList2.add(file4);
                            }
                        }
                    }
                }
                for (File file5 : CollectionsKt.i0(arrayList2, new uo(10))) {
                    try {
                        long length = file5.length();
                        if (1 > length || length >= 8388609) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        FileInputStream fileInputStream = new FileInputStream(file5);
                        try {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            byte[] bArr = new byte[8192];
                            while (true) {
                                int i3 = fileInputStream.read(bArr);
                                if (i3 < 0) {
                                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                                    byteArray.getClass();
                                    fileInputStream.close();
                                    JSONObject jSONObject2 = new JSONObject(new String(byteArray, Charsets.UTF_8));
                                    JSONArray jSONArrayOptJSONArray = jSONObject2.optJSONArray("events");
                                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 1) {
                                        throw new IllegalArgumentException("Failed requirement.");
                                    }
                                    if (jSONArrayOptJSONArray != null && (jSONObject = jSONArrayOptJSONArray.getJSONObject(0)) != null) {
                                        jSONObject2 = jSONObject;
                                    }
                                    Long lB = b(file5, jSONObject2);
                                    if (lB != null) {
                                        jB = lB.longValue();
                                    } else {
                                        jm jmVar = nw4.a;
                                        jB = nw4.b(jSONObject2);
                                    }
                                    if (((Number) this.d.invoke()).longValue() - jB > 604800000) {
                                        file5.delete();
                                        break;
                                    }
                                    JSONObject jSONObjectOptJSONObject2 = jSONObject2.optJSONObject("metaData");
                                    Object objOpt = (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("cms_apm")) == null) ? null : jSONObjectOptJSONObject.opt("launch_id");
                                    String str = objOpt instanceof String ? (String) objOpt : null;
                                    if (str == null || StringsKt.V(str)) {
                                        str = null;
                                    }
                                    if (str == null && ((str = (String) this.c.invoke(Long.valueOf(jB), jSONObject2)) == null || StringsKt.V(str))) {
                                        str = null;
                                    }
                                    if (str == null) {
                                        throw new IllegalArgumentException("No reliable historical launch identity");
                                    }
                                    this.b.a(jSONObject2, str, lB, lB != null ? "native_filename" : null);
                                    if (file5.delete() || !file5.exists()) {
                                        break;
                                        break;
                                    }
                                    throw new IllegalStateException("Check failed.");
                                }
                                if (byteArrayOutputStream.size() + i3 > 8388608) {
                                    throw new IllegalArgumentException("Failed requirement.");
                                }
                                byteArrayOutputStream.write(bArr, 0, i3);
                            }
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                l8c.b(fileInputStream, th2);
                                throw th3;
                            }
                        }
                    } catch (Exception unused) {
                        if (((Number) this.d.invoke()).longValue() - file5.lastModified() > 604800000) {
                            file5.delete();
                        }
                    }
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }
}
