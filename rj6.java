package defpackage;

import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class rj6 {
    public static final Charset b = Charset.forName(C.UTF8_NAME);
    public final em3 a;

    public rj6(em3 em3Var) {
        this.a = em3Var;
    }

    public static HashMap a(String str) {
        JSONObject jSONObject = new JSONObject(str);
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = null;
            if (!jSONObject.isNull(next)) {
                strOptString = jSONObject.optString(next, null);
            }
            map.put(next, strOptString);
        }
        return map;
    }

    public static ArrayList b(String str) throws JSONException {
        JSONArray jSONArray = new JSONObject(str).getJSONArray("rolloutsState");
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                arrayList.add(nz8.a(jSONArray.getString(i2)));
            } catch (Exception unused) {
            }
        }
        return arrayList;
    }

    public static String e(List list) {
        HashMap map = new HashMap();
        JSONArray jSONArray = new JSONArray();
        for (int i2 = 0; i2 < list.size(); i2++) {
            try {
                jSONArray.put(new JSONObject(nz8.a.c(list.get(i2))));
            } catch (JSONException unused) {
            }
        }
        map.put("rolloutsState", jSONArray);
        return new JSONObject(map).toString();
    }

    public static void f(File file) {
        if (file.exists() && file.delete()) {
            Log.i("FirebaseCrashlytics", "Deleted corrupt file: " + file.getAbsolutePath(), null);
        }
    }

    public static void g(File file, String str) {
        if (file.exists() && file.delete()) {
            Log.i("FirebaseCrashlytics", do3.j("Deleted corrupt file: ", file.getAbsolutePath(), "\nReason: ", str), null);
        }
    }

    public final Map c(String str, boolean z) throws Throwable {
        em3 em3Var = this.a;
        File fileF = z ? em3Var.f(str, "internal-keys") : em3Var.f(str, "keys");
        if (!fileF.exists() || fileF.length() == 0) {
            g(fileF, "The file has a length of zero for session: " + str);
            return Collections.EMPTY_MAP;
        }
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(fileF);
                try {
                    HashMap mapA = a(ki1.Q(fileInputStream2));
                    ki1.i(fileInputStream2, "Failed to close user metadata file.");
                    return mapA;
                } catch (Exception unused) {
                    fileInputStream = fileInputStream2;
                    f(fileF);
                    ki1.i(fileInputStream, "Failed to close user metadata file.");
                    return Collections.EMPTY_MAP;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    ki1.i(fileInputStream, "Failed to close user metadata file.");
                    throw th;
                }
            } catch (Exception unused2) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v2, types: [int] */
    public final String d(String str) {
        FileInputStream fileInputStream;
        File fileF = this.a.f(str, "user-data");
        ?? r1 = 0;
        if (fileF.exists()) {
            ?? r7 = (fileF.length() > 0L ? 1 : (fileF.length() == 0L ? 0 : -1));
            try {
                if (r7 != 0) {
                    try {
                        fileInputStream = new FileInputStream(fileF);
                        try {
                            JSONObject jSONObject = new JSONObject(ki1.Q(fileInputStream));
                            String strOptString = jSONObject.isNull("userId") ? null : jSONObject.optString("userId", null);
                            ki1.i(fileInputStream, "Failed to close user metadata file.");
                            return strOptString;
                        } catch (Exception unused) {
                            f(fileF);
                            ki1.i(fileInputStream, "Failed to close user metadata file.");
                            return null;
                        }
                    } catch (Exception unused2) {
                        fileInputStream = null;
                    } catch (Throwable th) {
                        th = th;
                        ki1.i(r1, "Failed to close user metadata file.");
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                r1 = r7;
            }
        }
        f(fileF);
        return null;
    }

    public final void h(String str, Map map, boolean z) throws Throwable {
        em3 em3Var = this.a;
        File fileF = z ? em3Var.f(str, "internal-keys") : em3Var.f(str, "keys");
        BufferedWriter bufferedWriter = null;
        try {
            try {
                String string = new JSONObject(map).toString();
                BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileF), b));
                try {
                    bufferedWriter2.write(string);
                    bufferedWriter2.flush();
                    ki1.i(bufferedWriter2, "Failed to close key/value metadata file.");
                } catch (Exception unused) {
                    bufferedWriter = bufferedWriter2;
                    f(fileF);
                    ki1.i(bufferedWriter, "Failed to close key/value metadata file.");
                } catch (Throwable th) {
                    th = th;
                    bufferedWriter = bufferedWriter2;
                    ki1.i(bufferedWriter, "Failed to close key/value metadata file.");
                    throw th;
                }
            } catch (Exception unused2) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void i(String str, String str2) throws Throwable {
        File fileF = this.a.f(str, "user-data");
        BufferedWriter bufferedWriter = null;
        try {
            qj6 qj6Var = new qj6();
            qj6Var.put("userId", str2);
            String string = qj6Var.toString();
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(fileF), b));
            try {
                bufferedWriter2.write(string);
                bufferedWriter2.flush();
                ki1.i(bufferedWriter2, "Failed to close user metadata file.");
            } catch (Exception unused) {
                bufferedWriter = bufferedWriter2;
                ki1.i(bufferedWriter, "Failed to close user metadata file.");
            } catch (Throwable th) {
                th = th;
                bufferedWriter = bufferedWriter2;
                ki1.i(bufferedWriter, "Failed to close user metadata file.");
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
