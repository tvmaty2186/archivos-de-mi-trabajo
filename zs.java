package defpackage;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.AtomicFile;
import com.crazymaple.apm.transport.c;
import com.newleaf.app.android.victor.VictorApplication;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import java.util.WeakHashMap;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class zs {
    public static final xj6 n = new xj6(12);
    public static final LinkedHashMap o = new LinkedHashMap();
    public final VictorApplication a;
    public final iq b;
    public final Function0 c;
    public final File d;
    public final File e;
    public final File f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final File f4763h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f4764i;
    public final cs5 j;
    public final long k;
    public final long l;
    public final Object m;

    public zs(VictorApplication victorApplication, String str, iq iqVar, Function0 function0) {
        this.a = victorApplication;
        this.b = iqVar;
        this.c = function0;
        File noBackupFilesDir = victorApplication.getNoBackupFilesDir();
        StringBuilder sb = new StringBuilder("apm-stability/");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        sb.append(UUID.nameUUIDFromBytes(bytes));
        File file = new File(noBackupFilesDir, sb.toString());
        this.d = file;
        File file2 = new File(file, "runs");
        this.e = file2;
        this.f = new File(file, "starts");
        String str2 = us.f4315i;
        this.g = str2;
        this.f4763h = new File(file2, do3.i(str2, ".json"));
        WeakHashMap weakHashMap = cs5.f2568i;
        this.j = l8c.t(victorApplication);
        this.k = System.currentTimeMillis();
        this.l = SystemClock.elapsedRealtime();
        this.m = new Object();
        xs xsVar = new xs(new File(file2, do3.i(str2, ".crash")), 0);
        if (Intrinsics.b(Looper.myLooper(), Looper.getMainLooper())) {
            xsVar.run();
        } else {
            new Handler(Looper.getMainLooper()).post(xsVar);
        }
        b();
    }

    public final void a(List list) {
        Object objH;
        list.getClass();
        List list2 = list;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            String str = (String) obj;
            if (!Intrinsics.b(str, this.g) && new Regex("[a-zA-Z0-9-]{1,128}").matches(str)) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            String str2 = (String) obj2;
            for (File file : cd1.i(this.e, this.f)) {
                new AtomicFile(new File(file, do3.i(str2, ".json"))).delete();
                new File(file, do3.i(str2, ".crash")).delete();
            }
        }
        File file2 = new File(this.d, "session.json");
        try {
            px8 px8Var = Result.Companion;
            byte[] fully = new AtomicFile(file2).readFully();
            fully.getClass();
            objH = Result.m806constructorimpl(new JSONObject(new String(fully, Charsets.UTF_8)).optString("launch_id"));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = null;
        }
        if (CollectionsKt.H(list2, (String) objH)) {
            new AtomicFile(file2).delete();
        }
    }

    public final void b() {
        synchronized (this.m) {
            try {
                if (!this.f4764i) {
                    try {
                        if (!this.e.mkdirs() && !this.e.isDirectory()) {
                            throw new IllegalStateException("Startup journal directory unavailable");
                        }
                        JSONObject jSONObjectPut = new JSONObject().put("launch_id", this.g).put("start_wall_ms", this.k).put("pid", Process.myPid()).put("process_name", this.a.getApplicationInfo().processName).put("os_version", Build.VERSION.RELEASE).put("in_fg", this.j.g.a).put("boot_count", Settings.Global.getInt(this.a.getContentResolver(), "boot_count", -1)).put("early_startup", true).put("lag_monitor_active", false);
                        try {
                            fr frVar = (fr) this.c.invoke();
                            if (frVar != null) {
                                jSONObjectPut.put("app_version", frVar.b).put("build_id", frVar.n);
                                ki1.T(jSONObjectPut, frVar);
                            }
                        } catch (Exception unused) {
                        }
                        Regex regex = c.n;
                        File file = this.f4763h;
                        String string = jSONObjectPut.toString();
                        string.getClass();
                        xj6.v(file, string);
                    } catch (Exception unused2) {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
