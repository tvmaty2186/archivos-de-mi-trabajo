package com.google.firebase.crashlytics.internal.common;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.Base64;
import android.util.JsonReader;
import android.util.Log;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import defpackage.a70;
import defpackage.bu1;
import defpackage.bv1;
import defpackage.c70;
import defpackage.ce8;
import defpackage.cv1;
import defpackage.cw0;
import defpackage.d70;
import defpackage.dv1;
import defpackage.e80;
import defpackage.em3;
import defpackage.eu1;
import defpackage.ev1;
import defpackage.f94;
import defpackage.fu1;
import defpackage.fv1;
import defpackage.fx6;
import defpackage.gf8;
import defpackage.gv1;
import defpackage.h70;
import defpackage.hv1;
import defpackage.i70;
import defpackage.ir;
import defpackage.iu1;
import defpackage.j2b;
import defpackage.j70;
import defpackage.k70;
import defpackage.ki1;
import defpackage.l70;
import defpackage.lv;
import defpackage.m91;
import defpackage.mna;
import defpackage.n70;
import defpackage.o80;
import defpackage.ol4;
import defpackage.ou1;
import defpackage.oz8;
import defpackage.p70;
import defpackage.pm5;
import defpackage.py5;
import defpackage.pz;
import defpackage.q70;
import defpackage.q80;
import defpackage.r70;
import defpackage.rj6;
import defpackage.rt0;
import defpackage.ru1;
import defpackage.s90;
import defpackage.t90;
import defpackage.tt1;
import defpackage.tu1;
import defpackage.u90;
import defpackage.uo3;
import defpackage.ur4;
import defpackage.ut1;
import defpackage.v90;
import defpackage.vy5;
import defpackage.wt1;
import defpackage.x72;
import defpackage.xl3;
import defpackage.y70;
import defpackage.yj;
import defpackage.z60;
import defpackage.zu1;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicMarkableReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final tt1 s = new tt1(1);
    public final Context a;
    public final ir b;
    public final py5 c;
    public final em3 d;
    public final com.google.firebase.crashlytics.internal.concurrency.a e;
    public final ur4 f;
    public final em3 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final lv f1092h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final py5 f1093i;
    public final bu1 j;
    public final yj k;
    public final ut1 l;
    public final em3 m;
    public hv1 n;
    public final TaskCompletionSource o = new TaskCompletionSource();
    public final TaskCompletionSource p = new TaskCompletionSource();
    public final TaskCompletionSource q = new TaskCompletionSource();
    public final AtomicBoolean r = new AtomicBoolean(false);

    public a(Context context, ur4 ur4Var, ir irVar, em3 em3Var, py5 py5Var, lv lvVar, em3 em3Var2, py5 py5Var2, em3 em3Var3, bu1 bu1Var, yj yjVar, ut1 ut1Var, com.google.firebase.crashlytics.internal.concurrency.a aVar) {
        this.a = context;
        this.f = ur4Var;
        this.b = irVar;
        this.g = em3Var;
        this.c = py5Var;
        this.f1092h = lvVar;
        this.d = em3Var2;
        this.f1093i = py5Var2;
        this.j = bu1Var;
        this.k = yjVar;
        this.l = ut1Var;
        this.m = em3Var3;
        this.e = aVar;
    }

    public static Task a(a aVar) {
        Task taskCall;
        aVar.getClass();
        ArrayList arrayList = new ArrayList();
        for (File file : em3.k(((File) aVar.g.c).listFiles(s))) {
            try {
                long j = Long.parseLong(file.getName().substring(3));
                try {
                    Class.forName("com.google.firebase.crash.FirebaseCrash");
                    taskCall = Tasks.forResult(null);
                } catch (ClassNotFoundException unused) {
                    taskCall = Tasks.call(new ScheduledThreadPoolExecutor(1), new wt1(aVar, j));
                }
                arrayList.add(taskCall);
            } catch (NumberFormatException unused2) {
                file.getName();
            }
            file.delete();
        }
        return Tasks.whenAll(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:127:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:171:0x060f  */
    /* JADX WARN: Code duplicated, block: B:82:0x0325  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r23v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [int] */
    /* JADX WARN: Type inference failed for: r8v14, types: [byte[], java.io.Serializable] */
    public final void b(boolean z, com.google.firebase.crashlytics.internal.settings.a aVar, boolean z2) throws Throwable {
        int i2;
        boolean z3;
        boolean z4;
        String str;
        boolean z5;
        String[] list;
        List listB;
        ApplicationExitInfo next;
        String string;
        d70 d70Var;
        List listUnmodifiableList;
        FileInputStream fileInputStream;
        com.google.firebase.crashlytics.internal.concurrency.a.a();
        ArrayList arrayList = new ArrayList(((gv1) this.m.b).c());
        if (arrayList.size() <= z) {
            return;
        }
        String str2 = (String) arrayList.get(z == true ? 1 : 0);
        FileInputStream fileInputStream2 = null;
        if (z2 && aVar.b().b.b && Build.VERSION.SDK_INT >= 30) {
            List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
            if (historicalProcessExitReasons.size() != 0) {
                py5 py5Var = new py5(this.g, str2);
                em3 em3Var = this.g;
                com.google.firebase.crashlytics.internal.concurrency.a aVar2 = this.e;
                rj6 rj6Var = new rj6(em3Var);
                em3 em3Var2 = new em3(str2, em3Var, aVar2);
                ((pm5) ((AtomicMarkableReference) ((uo3) em3Var2.d).b).getReference()).c(rj6Var.c(str2, false));
                ((pm5) ((AtomicMarkableReference) ((uo3) em3Var2.e).b).getReference()).c(rj6Var.c(str2, true));
                ((AtomicMarkableReference) em3Var2.g).set(rj6Var.d(str2), false);
                oz8 oz8Var = (oz8) em3Var2.f;
                File fileF = em3Var.f(str2, "rollouts-state");
                int i3 = 4;
                if (!fileF.exists() || fileF.length() == 0) {
                    rj6.g(fileF, "The file has a length of zero for session: " + str2);
                    listB = Collections.EMPTY_LIST;
                } else {
                    try {
                        fileInputStream = new FileInputStream(fileF);
                        try {
                            try {
                                listB = rj6.b(ki1.Q(fileInputStream));
                                listB.toString();
                                ki1.i(fileInputStream, "Failed to close rollouts state file.");
                            } catch (Exception unused) {
                                rj6.f(fileF);
                                ki1.i(fileInputStream, "Failed to close rollouts state file.");
                                listB = Collections.EMPTY_LIST;
                            }
                        } catch (Throwable th) {
                            th = th;
                            fileInputStream2 = fileInputStream;
                            ki1.i(fileInputStream2, "Failed to close rollouts state file.");
                            throw th;
                        }
                    } catch (Exception unused2) {
                        fileInputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        ki1.i(fileInputStream2, "Failed to close rollouts state file.");
                        throw th;
                    }
                }
                List list2 = listB;
                synchronized (oz8Var) {
                    ((ArrayList) oz8Var.b).clear();
                    int size = list2.size();
                    int i4 = oz8Var.a;
                    if (size > i4) {
                        ((ArrayList) oz8Var.b).addAll(list2.subList(0, i4));
                    } else {
                        ((ArrayList) oz8Var.b).addAll(list2);
                    }
                }
                em3 em3Var3 = this.m;
                gv1 gv1Var = (gv1) em3Var3.b;
                long jLastModified = gv1Var.b.f(str2, "start-time").lastModified();
                Iterator<ApplicationExitInfo> it = historicalProcessExitReasons.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        i2 = i3;
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (next.getTimestamp() < jLastModified) {
                        next = null;
                        i2 = i3;
                        break;
                    } else {
                        i2 = i3;
                        if (next.getReason() == 6) {
                            break;
                        } else {
                            i3 = i2;
                        }
                    }
                }
                if (next != null) {
                    ev1 ev1Var = (ev1) em3Var3.a;
                    try {
                        InputStream traceInputStream = next.getTraceInputStream();
                        if (traceInputStream != null) {
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            byte[] bArr = new byte[8192];
                            while (true) {
                                int i5 = traceInputStream.read(bArr);
                                if (i5 == -1) {
                                    break;
                                } else {
                                    byteArrayOutputStream.write(bArr, 0, i5);
                                }
                                string = null;
                            }
                            string = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                        } else {
                            string = null;
                        }
                    } catch (IOException e) {
                        next.toString();
                        e.toString();
                    }
                    c70 c70VarA = fu1.a();
                    c70VarA.c(next.getImportance());
                    c70VarA.e(next.getProcessName());
                    c70VarA.g(next.getReason());
                    c70VarA.i(next.getTimestamp());
                    c70VarA.d(next.getPid());
                    c70VarA.f(next.getPss());
                    c70VarA.h(next.getRss());
                    c70VarA.j(string);
                    d70 d70VarA = c70VarA.a();
                    int i6 = ev1Var.a.getResources().getConfiguration().orientation;
                    p70 p70VarA = zu1.a();
                    p70VarA.g("anr");
                    p70VarA.f(d70VarA.i());
                    lv lvVar = ev1Var.c;
                    if (!ev1Var.e.b().b.c || lvVar.c.size() <= 0) {
                        d70Var = d70VarA;
                        listUnmodifiableList = null;
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = lvVar.c;
                        int size2 = arrayList3.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            Object obj = arrayList3.get(i7);
                            i7++;
                            rt0 rt0Var = (rt0) obj;
                            mna mnaVarA = eu1.a();
                            mnaVarA.K(rt0Var.c());
                            mnaVarA.I(rt0Var.a());
                            mnaVarA.J(rt0Var.b());
                            arrayList2.add(mnaVarA.k());
                            d70VarA = d70VarA;
                        }
                        d70Var = d70VarA;
                        listUnmodifiableList = Collections.unmodifiableList(arrayList2);
                    }
                    c70 c70VarA2 = fu1.a();
                    c70VarA2.c(d70Var.c());
                    c70VarA2.e(d70Var.e());
                    c70VarA2.g(d70Var.g());
                    c70VarA2.i(d70Var.i());
                    c70VarA2.d(d70Var.d());
                    c70VarA2.f(d70Var.f());
                    c70VarA2.h(d70Var.h());
                    c70VarA2.j(d70Var.j());
                    c70VarA2.b(listUnmodifiableList);
                    d70 d70VarA2 = c70VarA2.a();
                    boolean z6 = d70VarA2.c() != 100;
                    r70 r70VarA = tu1.a();
                    r70VarA.c(Boolean.valueOf(z6));
                    String strE = d70VarA2.e();
                    int iD = d70VarA2.d();
                    int iC = d70VarA2.c();
                    strE.getClass();
                    e80 e80Var = new e80();
                    e80Var.a = strE;
                    e80Var.b = iD;
                    byte b = (byte) (e80Var.e | 1);
                    e80Var.c = iC;
                    e80Var.d = false;
                    e80Var.e = (byte) (((byte) (b | 2)) | 4);
                    r70VarA.d(e80Var.a());
                    r70VarA.h(i6);
                    x72 x72VarA = ru1.a();
                    x72VarA.i(d70VarA2);
                    y70 y70VarA = ou1.a();
                    y70VarA.d(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                    y70VarA.c(MBridgeConstans.ENDCARD_URL_TYPE_PL);
                    y70VarA.b(0L);
                    x72VarA.l(y70VarA.a());
                    x72VarA.j(ev1Var.a());
                    r70VarA.f(x72VarA.c());
                    p70VarA.b(r70VarA.a());
                    p70VarA.c(ev1Var.b(i6));
                    gv1Var.d(em3.b(em3.a(p70VarA.a(), py5Var, em3Var2, Collections.EMPTY_MAP), em3Var2), str2, true);
                }
            } else {
                i2 = 4;
            }
        } else {
            i2 = 4;
        }
        if (z2 && this.j.d(str2)) {
            em3 em3Var4 = this.g;
            fx6 fx6VarA = this.j.a(str2);
            File fileF2 = fx6VarA.f();
            fu1 fu1VarE = fx6VarA.e();
            if (fileF2 != null) {
                fileF2.exists();
            }
            if (fu1VarE == null) {
                Log.i("FirebaseCrashlytics", "No Tombstones data found for session " + str2, null);
            }
            if ((fileF2 == null || !fileF2.exists()) && fu1VarE == null) {
                z3 = true;
            } else {
                long jLastModified2 = fileF2.lastModified();
                xl3 ce8Var = py5.d;
                if (str2 != null) {
                    ce8Var = new ce8(em3Var4.f(str2, "userlog"));
                }
                File fileE = em3Var4.e(str2);
                if (fileE.isDirectory()) {
                    d(jLastModified2);
                    ?? B = ce8Var.b();
                    File fileF3 = em3Var4.f(str2, "user-data");
                    File fileF4 = em3Var4.f(str2, "keys");
                    File fileF5 = em3Var4.f(str2, "rollouts-state");
                    ArrayList arrayList4 = new ArrayList();
                    arrayList4.add(new cw0("logs_file", "logs", B, 0));
                    arrayList4.add(new cw0("crash_meta_file", TtmlNode.TAG_METADATA, fx6VarA.C(), 1));
                    arrayList4.add(new cw0("session_meta_file", "session", fx6VarA.m(), 1));
                    arrayList4.add(new cw0("app_meta_file", MBridgeConstans.DYNAMIC_VIEW_WX_APP, fx6VarA.h(), 1));
                    arrayList4.add(new cw0("device_meta_file", "device", fx6VarA.a(), 1));
                    arrayList4.add(new cw0("os_meta_file", "os", fx6VarA.k(), 1));
                    File fileF6 = fx6VarA.f();
                    arrayList4.add((fileF6 == null || !fileF6.exists()) ? new cw0("minidump_file", "minidump", new byte[]{0}, 0) : new cw0("minidump_file", "minidump", fileF6, 1));
                    z3 = true;
                    arrayList4.add(new cw0("user_meta_file", "user", fileF3, 1));
                    arrayList4.add(new cw0("keys_file", "keys", fileF4, 1));
                    arrayList4.add(new cw0("rollouts_file", "rollouts", fileF5, 1));
                    f94.F(fileE, arrayList4);
                    em3 em3Var5 = this.m;
                    em3Var5.getClass();
                    ArrayList arrayList5 = new ArrayList();
                    int size3 = arrayList4.size();
                    int i8 = 0;
                    while (i8 < size3) {
                        Object obj2 = arrayList4.get(i8);
                        i8++;
                        i70 i70VarA = ((cw0) obj2).a();
                        if (i70VarA != null) {
                            arrayList5.add(i70VarA);
                        }
                    }
                    gv1 gv1Var2 = (gv1) em3Var5.b;
                    pz pzVarA = iu1.a();
                    pzVarA.i0(Collections.unmodifiableList(arrayList5));
                    h70 h70VarQ = pzVarA.Q();
                    em3 em3Var6 = gv1Var2.b;
                    File fileF7 = em3Var6.f(str2, "report");
                    fileF7.toString();
                    String strA = gv1Var2.d.a(str2);
                    try {
                        fv1 fv1Var = gv1.g;
                        String strE2 = gv1.e(fileF7);
                        fv1Var.getClass();
                        z60 z60VarA = fv1.i(strE2).a();
                        z60VarA.j = null;
                        z60VarA.k = h70VarQ;
                        a70 a70VarA = z60VarA.a();
                        if (fu1VarE != null) {
                            z60 z60VarA2 = a70VarA.a();
                            z60VarA2.l = fu1VarE;
                            a70VarA = z60VarA2.a();
                        }
                        z60 z60VarA3 = a70VarA.a();
                        z60VarA3.g = strA;
                        cv1 cv1Var = a70VarA.k;
                        if (cv1Var != null) {
                            j70 j70VarA = cv1Var.a();
                            j70VarA.c = strA;
                            z60VarA3.j = j70VarA.a();
                        }
                        gv1.f(new File((File) em3Var6.g, str2), fv1.a.c(z60VarA3.a()));
                    } catch (IOException unused3) {
                        Objects.toString(fileF7);
                    }
                    ce8Var.d();
                } else {
                    z3 = true;
                }
            }
        } else {
            z3 = true;
        }
        if (z != 0) {
            z4 = false;
            str = (String) arrayList.get(0);
        } else {
            z4 = false;
            this.l.b(null);
            str = null;
        }
        em3 em3Var7 = this.m;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        gv1 gv1Var3 = (gv1) em3Var7.b;
        em3 em3Var8 = gv1Var3.b;
        em3Var8.c(".com.google.firebase.crashlytics");
        em3Var8.c(".com.google.firebase.crashlytics-ndk");
        if (!((String) em3Var8.a).isEmpty()) {
            em3Var8.c(".com.google.firebase.crashlytics.files.v1");
            final String str3 = ".com.google.firebase.crashlytics.files.v2" + File.pathSeparator;
            File file = (File) em3Var8.b;
            if (file.exists() && (list = file.list(new FilenameFilter() { // from class: dm3
                @Override // java.io.FilenameFilter
                public final boolean accept(File file2, String str4) {
                    return str4.startsWith(str3);
                }
            })) != null) {
                int length = list.length;
                for (?? r6 = z4; r6 < length; r6++) {
                    em3Var8.c(list[r6]);
                }
            }
        }
        NavigableSet<String> navigableSetC = gv1Var3.c();
        if (str != null) {
            navigableSetC.remove(str);
        }
        if (navigableSetC.size() > 8) {
            while (navigableSetC.size() > 8) {
                String str4 = (String) navigableSetC.last();
                em3.j(new File((File) em3Var8.d, str4));
                navigableSetC.remove(str4);
            }
        }
        for (String str5 : navigableSetC) {
            fv1 fv1Var2 = gv1.g;
            tt1 tt1Var = gv1.f2891i;
            File file2 = new File((File) em3Var8.d, str5);
            file2.mkdirs();
            List<File> listK = em3.k(file2.listFiles(tt1Var));
            if (!listK.isEmpty()) {
                Collections.sort(listK);
                ArrayList arrayList6 = new ArrayList();
                boolean z7 = z4;
                for (File file3 : listK) {
                    try {
                        String strE3 = gv1.e(file3);
                        fv1Var2.getClass();
                        try {
                            JsonReader jsonReader = new JsonReader(new StringReader(strE3));
                            try {
                                q70 q70VarE = fv1.e(jsonReader);
                                jsonReader.close();
                                arrayList6.add(q70VarE);
                                if (z7) {
                                    z5 = z3;
                                } else {
                                    String name = file3.getName();
                                    if (name.startsWith(NotificationCompat.CATEGORY_EVENT) && name.endsWith("_")) {
                                        z5 = z3;
                                    } else {
                                        z5 = z4;
                                    }
                                }
                                z7 = z5;
                            } catch (Throwable th3) {
                                try {
                                    jsonReader.close();
                                } catch (Throwable th4) {
                                    th3.addSuppressed(th4);
                                }
                                throw th3;
                            }
                        } catch (IllegalStateException e2) {
                            throw new IOException(e2);
                        }
                    } catch (IOException unused4) {
                        Objects.toString(file3);
                    }
                }
                if (arrayList6.isEmpty()) {
                    continue;
                } else {
                    String strD = new rj6(em3Var8).d(str5);
                    String strA2 = gv1Var3.d.a(str5);
                    File fileF8 = em3Var8.f(str5, "report");
                    try {
                        String strE4 = gv1.e(fileF8);
                        fv1Var2.getClass();
                        a70 a70VarI = fv1.i(strE4);
                        z60 z60VarA4 = a70VarI.a();
                        cv1 cv1Var2 = a70VarI.k;
                        if (cv1Var2 != null) {
                            j70 j70VarA2 = cv1Var2.a();
                            j70VarA2.e = Long.valueOf(jCurrentTimeMillis);
                            j70VarA2.f = z7;
                            j70VarA2.m = (byte) (j70VarA2.m | 2);
                            if (strD != null) {
                                q80 q80VarA = bv1.a();
                                q80VarA.c(strD);
                                j70VarA2.f3374h = q80VarA.a();
                            }
                            z60VarA4.j = j70VarA2.a();
                        }
                        a70 a70VarA2 = z60VarA4.a();
                        z60 z60VarA5 = a70VarA2.a();
                        z60VarA5.g = strA2;
                        cv1 cv1Var3 = a70VarA2.k;
                        if (cv1Var3 != null) {
                            j70 j70VarA3 = cv1Var3.a();
                            j70VarA3.c = strA2;
                            z60VarA5.j = j70VarA3.a();
                        }
                        a70 a70VarA3 = z60VarA5.a();
                        cv1 cv1Var4 = a70VarA3.k;
                        if (cv1Var4 == null) {
                            throw new IllegalStateException("Reports without sessions cannot have events added to them.");
                        }
                        z60 z60VarA6 = a70VarA3.a();
                        j70 j70VarA4 = cv1Var4.a();
                        j70VarA4.k = arrayList6;
                        z60VarA6.j = j70VarA4.a();
                        a70 a70VarA4 = z60VarA6.a();
                        cv1 cv1Var5 = a70VarA4.k;
                        if (cv1Var5 != null) {
                            gv1.f(z7 ? new File((File) em3Var8.f, ((k70) cv1Var5).b) : new File((File) em3Var8.e, ((k70) cv1Var5).b), fv1.a.c(a70VarA4));
                        }
                    } catch (IOException unused5) {
                        Objects.toString(fileF8);
                    }
                }
            }
            em3.j(new File((File) em3Var8.d, str5));
        }
        vy5 vy5Var = gv1Var3.c.b().a;
        ArrayList arrayListB = gv1Var3.b();
        int size4 = arrayListB.size();
        int i9 = i2;
        if (size4 <= i9) {
            return;
        }
        Iterator it2 = arrayListB.subList(i9, size4).iterator();
        while (it2.hasNext()) {
            ((File) it2.next()).delete();
        }
    }

    public final void c(String str, Boolean bool) {
        String str2;
        Integer num;
        Map mapUnmodifiableMap;
        List listUnmodifiableList;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        Locale locale = Locale.US;
        ur4 ur4Var = this.f;
        lv lvVar = this.f1092h;
        t90 t90Var = new t90(ur4Var.c, lvVar.f, lvVar.g, ur4Var.c().a, DeliveryMechanism.determineFrom(lvVar.d).getId(), lvVar.f3601h);
        String str3 = Build.VERSION.RELEASE;
        String str4 = Build.VERSION.CODENAME;
        v90 v90Var = new v90(ki1.A());
        Context context = this.a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        int iOrdinal = CommonUtils$Architecture.getValue().ordinal();
        String str5 = Build.MODEL;
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long jH = ki1.h(context);
        boolean zX = ki1.x();
        int iS = ki1.s();
        String str6 = Build.MANUFACTURER;
        String str7 = Build.PRODUCT;
        this.j.c(str, jCurrentTimeMillis, new s90(t90Var, v90Var, new u90(iOrdinal, iAvailableProcessors, jH, blockCount, zX, iS)));
        if (!bool.booleanValue() || str == null) {
            str2 = str7;
        } else {
            em3 em3Var = this.d;
            synchronized (((String) em3Var.a)) {
                em3Var.a = str;
                pm5 pm5Var = (pm5) ((AtomicMarkableReference) ((uo3) em3Var.d).b).getReference();
                synchronized (pm5Var) {
                    mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(pm5Var.a));
                }
                oz8 oz8Var = (oz8) em3Var.f;
                synchronized (oz8Var) {
                    listUnmodifiableList = Collections.unmodifiableList(new ArrayList((ArrayList) oz8Var.b));
                }
                str2 = str7;
                ((com.google.firebase.crashlytics.internal.concurrency.a) em3Var.c).b.a(new m91(21, str, em3Var, mapUnmodifiableMap, listUnmodifiableList));
            }
        }
        py5 py5Var = this.f1093i;
        ((xl3) py5Var.c).l();
        py5Var.c = py5.d;
        if (str != null) {
            py5Var.c = new ce8(((em3) py5Var.b).f(str, "userlog"));
        }
        this.l.b(str);
        em3 em3Var2 = this.m;
        ev1 ev1Var = (ev1) em3Var2.a;
        Charset charset = dv1.a;
        z60 z60Var = new z60();
        z60Var.a = "19.4.0";
        lv lvVar2 = ev1Var.c;
        String str8 = lvVar2.a;
        if (str8 == null) {
            j2b.o("Null gmpAppId");
            return;
        }
        z60Var.b = str8;
        ur4 ur4Var2 = ev1Var.b;
        String str9 = ur4Var2.c().a;
        if (str9 == null) {
            j2b.o("Null installationUuid");
            return;
        }
        z60Var.d = str9;
        z60Var.e = ur4Var2.c().b;
        z60Var.f = ur4Var2.c().c;
        String str10 = lvVar2.f;
        if (str10 == null) {
            j2b.o("Null buildVersion");
            return;
        }
        z60Var.f4697h = str10;
        String str11 = lvVar2.g;
        if (str11 == null) {
            j2b.o("Null displayVersion");
            return;
        }
        z60Var.f4698i = str11;
        z60Var.c = 4;
        z60Var.m = (byte) (z60Var.m | 1);
        j70 j70Var = new j70();
        j70Var.f = false;
        byte b = (byte) (j70Var.m | 2);
        j70Var.d = jCurrentTimeMillis;
        j70Var.m = (byte) (b | 1);
        if (str == null) {
            j2b.o("Null identifier");
            return;
        }
        j70Var.b = str;
        String str12 = ev1.g;
        if (str12 == null) {
            j2b.o("Null generator");
            return;
        }
        j70Var.a = str12;
        String str13 = ur4Var2.c;
        if (str13 == null) {
            j2b.o("Null identifier");
            return;
        }
        String str14 = ur4Var2.c().a;
        py5 py5Var2 = lvVar2.f3601h;
        j70Var.g = new l70(str13, str10, str11, str14, (String) py5Var2.A().b, (String) py5Var2.A().c);
        o80 o80Var = new o80();
        o80Var.a = 3;
        o80Var.e = (byte) (o80Var.e | 1);
        if (str3 == null) {
            j2b.o("Null version");
            return;
        }
        o80Var.b = str3;
        if (str4 == null) {
            j2b.o("Null buildVersion");
            return;
        }
        o80Var.c = str4;
        o80Var.d = ki1.A();
        o80Var.e = (byte) (o80Var.e | 2);
        j70Var.f3375i = o80Var.a();
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        String str15 = Build.CPU_ABI;
        int iIntValue = 7;
        if (!TextUtils.isEmpty(str15) && (num = (Integer) ev1.f.get(str15.toLowerCase(locale))) != null) {
            iIntValue = num.intValue();
        }
        int iAvailableProcessors2 = Runtime.getRuntime().availableProcessors();
        long jH2 = ki1.h(ev1Var.a);
        long blockCount2 = ((long) statFs2.getBlockCount()) * ((long) statFs2.getBlockSize());
        boolean zX2 = ki1.x();
        int iS2 = ki1.s();
        n70 n70Var = new n70();
        n70Var.a = iIntValue;
        byte b2 = (byte) (n70Var.j | 1);
        n70Var.j = b2;
        if (str5 == null) {
            j2b.o("Null model");
            return;
        }
        n70Var.b = str5;
        n70Var.c = iAvailableProcessors2;
        n70Var.d = jH2;
        n70Var.e = blockCount2;
        n70Var.f = zX2;
        n70Var.g = iS2;
        n70Var.j = (byte) (((byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16)) | 32);
        if (str6 == null) {
            j2b.o("Null manufacturer");
            return;
        }
        n70Var.f3709h = str6;
        String str16 = str2;
        if (str16 == null) {
            j2b.o("Null modelClass");
            return;
        }
        n70Var.f3710i = str16;
        j70Var.j = n70Var.a();
        j70Var.l = 3;
        j70Var.m = (byte) (j70Var.m | 4);
        z60Var.j = j70Var.a();
        a70 a70VarA = z60Var.a();
        em3 em3Var3 = ((gv1) em3Var2.b).b;
        cv1 cv1Var = a70VarA.k;
        if (cv1Var == null) {
            return;
        }
        String str17 = ((k70) cv1Var).b;
        try {
            gv1.g.getClass();
            gv1.f(em3Var3.f(str17, "report"), fv1.a.c(a70VarA));
            File fileF = em3Var3.f(str17, "start-time");
            long j = ((k70) cv1Var).d;
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(fileF), gv1.e);
            try {
                outputStreamWriter.write("");
                fileF.setLastModified(j * 1000);
                outputStreamWriter.close();
            } catch (Throwable th) {
                try {
                    outputStreamWriter.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (IOException unused) {
        }
    }

    public final void d(long j) {
        try {
            em3 em3Var = this.g;
            String str = ".ae" + j;
            em3Var.getClass();
            if (new File((File) em3Var.c, str).createNewFile()) {
            } else {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException unused) {
        }
    }

    public final String e() {
        NavigableSet navigableSetC = ((gv1) this.m.b).c();
        if (navigableSetC.isEmpty()) {
            return null;
        }
        return (String) navigableSetC.first();
    }

    public final void f() {
        InputStream resourceAsStream;
        String strEncodeToString;
        try {
            ClassLoader classLoader = a.class.getClassLoader();
            if (classLoader != null) {
                resourceAsStream = classLoader.getResourceAsStream("META-INF/version-control-info.textproto");
                if (resourceAsStream == null) {
                    Log.i("FirebaseCrashlytics", "No version control information found", null);
                    resourceAsStream = null;
                }
            }
            resourceAsStream = null;
            if (resourceAsStream == null) {
                strEncodeToString = null;
            } else {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[1024];
                while (true) {
                    int i2 = resourceAsStream.read(bArr);
                    if (i2 == -1) {
                        break;
                    } else {
                        byteArrayOutputStream.write(bArr, 0, i2);
                    }
                }
                strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
            }
            if (strEncodeToString != null) {
                try {
                    ((uo3) this.d.e).d("com.crashlytics.version-control-info", strEncodeToString);
                } catch (IllegalArgumentException e) {
                    Context context = this.a;
                    if (context != null) {
                        if ((context.getApplicationInfo().flags & 2) != 0) {
                            throw e;
                        }
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                }
                Log.i("FirebaseCrashlytics", "Saved version control info", null);
            }
        } catch (IOException unused) {
        }
    }

    public final void g(Task task) {
        Task task2;
        Task taskM;
        TaskCompletionSource taskCompletionSource = this.o;
        em3 em3Var = ((gv1) this.m.b).b;
        if (em3.k(((File) em3Var.e).listFiles()).isEmpty() && em3.k(((File) em3Var.f).listFiles()).isEmpty() && em3.k(((File) em3Var.g).listFiles()).isEmpty()) {
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        ir irVar = this.b;
        if (irVar.h()) {
            taskCompletionSource.trySetResult(Boolean.FALSE);
            taskM = Tasks.forResult(Boolean.TRUE);
        } else {
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (irVar.d) {
                task2 = ((TaskCompletionSource) irVar.e).getTask();
            }
            taskM = gf8.M(task2.onSuccessTask(new ol4(6)), this.p.getTask());
        }
        taskM.onSuccessTask(this.e.a, new pz(this, task, false));
    }
}
