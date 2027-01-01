package defpackage;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import j$.util.Base64;
import java.io.BufferedWriter;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class lv1 {
    public static final Charset d = Charset.forName(C.UTF8_NAME);
    public final Context a;
    public final xv6 b;
    public final em3 c;

    public lv1(Context context, xv6 xv6Var, em3 em3Var) {
        this.a = context;
        this.b = xv6Var;
        this.c = em3Var;
    }

    public static String a(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i2 = inputStream.read(bArr);
            if (i2 == -1) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream2);
                    try {
                        gZIPOutputStream.write(byteArray);
                        gZIPOutputStream.finish();
                        String strEncodeToString = Base64.getEncoder().encodeToString(byteArrayOutputStream2.toByteArray());
                        gZIPOutputStream.close();
                        byteArrayOutputStream2.close();
                        return strEncodeToString;
                    } catch (Throwable th) {
                        try {
                            gZIPOutputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                    throw th3;
                }
            }
            byteArrayOutputStream.write(bArr, 0, i2);
        }
    }

    public static File c(File file, String str) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return null;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.getName().endsWith(str)) {
                return file2;
            }
        }
        return null;
    }

    public static void f(em3 em3Var, String str, String str2, String str3) throws Throwable {
        File file = new File(em3Var.e(str), str3);
        BufferedWriter bufferedWriter = null;
        try {
            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(file), d));
            try {
                bufferedWriter2.write(str2);
                ki1.i(bufferedWriter2, "Failed to close " + file);
            } catch (IOException unused) {
                bufferedWriter = bufferedWriter2;
                ki1.i(bufferedWriter, "Failed to close " + file);
            } catch (Throwable th) {
                th = th;
                bufferedWriter = bufferedWriter2;
                ki1.i(bufferedWriter, "Failed to close " + file);
                throw th;
            }
        } catch (IOException unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final gf9 b(String str) {
        em3 em3Var = this.c;
        File fileE = em3Var.e(str);
        File file = new File(fileE, "pending");
        file.getAbsolutePath();
        File fileC = c(file, ".dmp");
        if (fileC != null) {
            fileC.exists();
        }
        gf9 gf9Var = new gf9();
        if (fileE.exists() && file.exists()) {
            File fileC2 = c(file, ".dmp");
            d70 d70VarA = null;
            String strA = null;
            d70VarA = null;
            if (Build.VERSION.SDK_INT >= 31) {
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                long jLastModified = em3Var.f(str, "start-time").lastModified();
                ArrayList arrayList = new ArrayList();
                Iterator<ApplicationExitInfo> it = historicalProcessExitReasons.iterator();
                while (it.hasNext()) {
                    ApplicationExitInfo applicationExitInfoD = ho3.d(it.next());
                    if (applicationExitInfoD.getReason() == 5 && applicationExitInfoD.getTimestamp() >= jLastModified) {
                        arrayList.add(applicationExitInfoD);
                    }
                }
                if (!arrayList.isEmpty()) {
                    ApplicationExitInfo applicationExitInfoD2 = ho3.d(arrayList.get(0));
                    c70 c70VarA = fu1.a();
                    c70VarA.c(applicationExitInfoD2.getImportance());
                    c70VarA.e(applicationExitInfoD2.getProcessName());
                    c70VarA.g(applicationExitInfoD2.getReason());
                    c70VarA.i(applicationExitInfoD2.getTimestamp());
                    c70VarA.d(applicationExitInfoD2.getPid());
                    c70VarA.f(applicationExitInfoD2.getPss());
                    c70VarA.h(applicationExitInfoD2.getRss());
                    try {
                        strA = a(applicationExitInfoD2.getTraceInputStream());
                    } catch (IOException unused) {
                    }
                    c70VarA.j(strA);
                    d70VarA = c70VarA.a();
                }
            }
            gf9Var.a = new ee6(19, fileC2, d70VarA);
            gf9Var.b = c(fileE, ".device_info");
            gf9Var.c = new File(fileE, "session.json");
            gf9Var.d = new File(fileE, "app.json");
            gf9Var.e = new File(fileE, "device.json");
            gf9Var.f = new File(fileE, "os.json");
        }
        gf9 gf9Var2 = new gf9();
        gf9Var2.a = gf9Var.a;
        gf9Var2.b = gf9Var.b;
        gf9Var2.c = gf9Var.c;
        gf9Var2.d = gf9Var.d;
        gf9Var2.e = gf9Var.e;
        gf9Var2.f = gf9Var.f;
        return gf9Var2;
    }

    public final void d(String str, t90 t90Var) throws Throwable {
        String str2 = t90Var.a;
        String str3 = t90Var.b;
        String str4 = t90Var.c;
        String str5 = t90Var.d;
        int i2 = t90Var.e;
        py5 py5Var = t90Var.f;
        String str6 = (String) py5Var.A().b;
        String str7 = (String) py5Var.A().c;
        HashMap mapM = k5c.m("app_identifier", str2, "version_code", str3);
        mapM.put("version_name", str4);
        mapM.put("install_uuid", str5);
        mapM.put("delivery_mechanism", Integer.valueOf(i2));
        if (str6 == null) {
            str6 = "";
        }
        mapM.put("development_platform", str6);
        if (str7 == null) {
            str7 = "";
        }
        mapM.put("development_platform_version", str7);
        f(this.c, str, new JSONObject(mapM).toString(), "app.json");
    }

    public final void e(String str, u90 u90Var) throws Throwable {
        int i2 = u90Var.a;
        String str2 = Build.MODEL;
        int i3 = u90Var.b;
        long j = u90Var.c;
        long j2 = u90Var.d;
        boolean z = u90Var.e;
        int i4 = u90Var.f;
        String str3 = Build.MANUFACTURER;
        String str4 = Build.PRODUCT;
        HashMap map = new HashMap();
        map.put("arch", Integer.valueOf(i2));
        map.put("build_model", str2);
        map.put("available_processors", Integer.valueOf(i3));
        map.put("total_ram", Long.valueOf(j));
        map.put("disk_space", Long.valueOf(j2));
        map.put("is_emulator", Boolean.valueOf(z));
        map.put("state", Integer.valueOf(i4));
        map.put("build_manufacturer", str3);
        map.put("build_product", str4);
        f(this.c, str, new JSONObject(map).toString(), "device.json");
    }

    public final void g(String str, v90 v90Var) throws Throwable {
        String str2 = Build.VERSION.RELEASE;
        String str3 = Build.VERSION.CODENAME;
        boolean z = v90Var.a;
        HashMap mapM = k5c.m("version", str2, "build_version", str3);
        mapM.put("is_rooted", Boolean.valueOf(z));
        f(this.c, str, new JSONObject(mapM).toString(), "os.json");
    }
}
