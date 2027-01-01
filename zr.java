package defpackage;

import android.util.AtomicFile;
import android.util.Log;
import com.crazymaple.apm.transport.c;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.a;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class zr {
    public final File a;

    public zr(em3 em3Var) {
        this.a = new File((File) em3Var.c, "com.crashlytics.settings.json");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00b3 A[Catch: all -> 0x00c8, TryCatch #0 {all -> 0x00c8, blocks: (B:3:0x0002, B:5:0x0019, B:6:0x001b, B:10:0x0027, B:11:0x003f, B:13:0x0050, B:15:0x0063, B:16:0x0067, B:17:0x0077, B:19:0x007d, B:21:0x0085, B:23:0x008b, B:25:0x00b3, B:27:0x00bd, B:28:0x00c1, B:29:0x00c2), top: B:34:0x0002 }] */
    public void a() {
        File file = this.a;
        try {
            px8 px8Var = Result.Companion;
            long jCurrentTimeMillis = System.currentTimeMillis() - 604800000;
            File[] fileArrListFiles = file.listFiles(new l(3));
            int i2 = 0;
            if (fileArrListFiles == null) {
                fileArrListFiles = new File[0];
            }
            ArrayList arrayList = new ArrayList(fileArrListFiles.length);
            for (File file2 : fileArrListFiles) {
                String name = file2.getName();
                name.getClass();
                arrayList.add(new File(file, StringsKt.b0(name, ".bak")));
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
            for (Object obj2 : CollectionsKt.i0(arrayList2, new uo(2))) {
                int i4 = i2 + 1;
                if (i2 < 0) {
                    cd1.n();
                    throw null;
                }
                File file3 = (File) obj2;
                if (i2 < 20) {
                    if (Math.max(file3.lastModified(), new File(file3.getPath() + ".bak").lastModified()) < jCurrentTimeMillis) {
                        new AtomicFile(file3).delete();
                    }
                } else {
                    new AtomicFile(file3).delete();
                }
                i2 = i4;
            }
            Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }

    public xn5 b() {
        Object objH;
        int iIntValue;
        Integer intOrNull;
        try {
            px8 px8Var = Result.Companion;
            byte[] fully = new AtomicFile(this.a).readFully();
            fully.getClass();
            Map mapQ = b.q(a.k(StringsKt.Y(new String(fully, Charsets.UTF_8)), new c35(8)));
            boolean zB = Intrinsics.b(mapQ.get("crashed"), "true");
            boolean zB2 = Intrinsics.b(mapQ.get("crashedDuringLaunch"), "true");
            String str = (String) mapQ.get("consecutiveLaunchCrashes");
            if (str == null || (intOrNull = StringsKt.toIntOrNull(str)) == null || (iIntValue = intOrNull.intValue()) < 0) {
                iIntValue = 0;
            }
            objH = Result.m806constructorimpl(new xn5(iIntValue, zB, zB2));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        xn5 xn5Var = new xn5(0, false, false);
        if (Result.m812isFailureimpl(objH)) {
            objH = xn5Var;
        }
        return (xn5) objH;
    }

    public JSONObject c() throws Throwable {
        FileInputStream fileInputStream;
        JSONObject jSONObject;
        FileInputStream fileInputStream2 = null;
        try {
            File file = this.a;
            if (file.exists()) {
                fileInputStream = new FileInputStream(file);
                try {
                    try {
                        jSONObject = new JSONObject(ki1.Q(fileInputStream));
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e) {
                        e = e;
                        Log.e("FirebaseCrashlytics", "Failed to fetch cached settings", e);
                        ki1.i(fileInputStream, "Error while closing settings cache file.");
                        return null;
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream2 = fileInputStream;
                    ki1.i(fileInputStream2, "Error while closing settings cache file.");
                    throw th;
                }
            } else {
                jSONObject = null;
            }
            ki1.i(fileInputStream2, "Error while closing settings cache file.");
            return jSONObject;
        } catch (Exception e2) {
            e = e2;
            fileInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            ki1.i(fileInputStream2, "Error while closing settings cache file.");
            throw th;
        }
    }

    public void d(String str, String str2) {
        File file = this.a;
        str2.getClass();
        try {
            px8 px8Var = Result.Companion;
            if (!file.mkdirs() && !file.isDirectory()) {
                throw new IllegalStateException("Check failed.");
            }
            String strK = ez9.K(65536, str2);
            Charset charset = Charsets.UTF_8;
            byte[] bytes = strK.getBytes(charset);
            bytes.getClass();
            byte[] bArrCopyOf = Arrays.copyOf(bytes, Math.min(bytes.length, 65536));
            byte[] bArrDigest = MessageDigest.getInstance("SHA-256").digest(bArrCopyOf);
            bArrDigest.getClass();
            File file2 = new File(file, oz.E(bArrDigest, "", new cb(15), 30).concat(".bad"));
            if (!file2.exists()) {
                Regex regex = c.n;
                String string = new JSONObject().put("kind", str).put("truncated", str2.length() > 65536 || bytes.length > bArrCopyOf.length).put("data", new String(bArrCopyOf, charset)).toString();
                string.getClass();
                xj6.v(file2, string);
            }
            a();
            Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }

    public void e(xn5 xn5Var) throws IOException {
        File file = this.a;
        File parentFile = file.getParentFile();
        parentFile.getClass();
        if (!parentFile.mkdirs()) {
            File parentFile2 = file.getParentFile();
            parentFile2.getClass();
            if (!parentFile2.isDirectory()) {
                j2b.h("Check failed.");
                return;
            }
        }
        StringBuilder sb = new StringBuilder("consecutiveLaunchCrashes=");
        sb.append(xn5Var.c);
        sb.append("\ncrashed=");
        sb.append(xn5Var.a);
        sb.append("\ncrashedDuringLaunch=");
        String strK = v10.k(sb, xn5Var.b, '\n');
        AtomicFile atomicFile = new AtomicFile(file);
        FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
        try {
            byte[] bytes = strK.getBytes(Charsets.UTF_8);
            bytes.getClass();
            fileOutputStreamStartWrite.write(bytes);
            atomicFile.finishWrite(fileOutputStreamStartWrite);
        } catch (Throwable th) {
            atomicFile.failWrite(fileOutputStreamStartWrite);
            throw th;
        }
    }

    public /* synthetic */ zr(File file) {
        this.a = file;
    }
}
