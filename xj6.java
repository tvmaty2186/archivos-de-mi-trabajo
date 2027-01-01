package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import android.util.AtomicFile;
import android.view.View;
import com.crazymaple.apm.transport.c;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig$Flag;
import com.google.android.gms.cloudmessaging.CloudMessage;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.VictorApplication;
import com.newleaf.app.android.victor.manager.k;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import kotlin.Result;
import kotlin.coroutines.g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.a;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.d;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RealCall;
import org.json.JSONObject;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class xj6 implements sk1, g, Continuation, y30, yv0, pg9, u2a, tg8, mc3, tj3 {
    public static boolean c;
    public static volatile int m;
    public static ep n;
    public final /* synthetic */ int a;
    public static final xj6 b = new xj6(0);
    public static final cp d = new cp(18);
    public static final cp e = new cp(19);
    public static final xj6 f = new xj6(2);
    public static final xj6 g = new xj6(3);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ xj6 f4567h = new xj6(4);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final xj6 f4568i = new xj6(5);
    public static final tg7 j = new tg7(1);
    public static final tg7 k = new tg7(0);
    public static final xj6 l = new xj6(7);
    public static final xj6 o = new xj6(8);
    public static final /* synthetic */ xj6 p = new xj6(9);

    public /* synthetic */ xj6(int i2) {
        this.a = i2;
    }

    public static final boolean d() {
        boolean z = MainActivity.P;
        return ((Boolean) MainActivity.R.getValue()).booleanValue();
    }

    public static String e(String str, int i2, String str2, int i3, int i4, boolean z) {
        int i5 = (i4 & 1) != 0 ? 0 : i2;
        int length = (i4 & 2) != 0 ? str.length() : i3;
        boolean z2 = (i4 & 8) != 0 ? false : z;
        boolean z3 = (i4 & 16) == 0;
        boolean z4 = (i4 & 32) == 0;
        boolean z5 = (i4 & 64) == 0;
        str.getClass();
        int iCharCount = i5;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            int i6 = 128;
            int i7 = 32;
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z5) || StringsKt.N(str2, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z2 || (z3 && !n(str, iCharCount, length)))) || (iCodePointAt == 43 && z4)))) {
                bt0 bt0Var = new bt0();
                bt0Var.B0(i5, iCharCount, str);
                bt0 bt0Var2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z2 || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 == 43 && z4) {
                            bt0Var.C0(z2 ? Marker.ANY_NON_NULL_MARKER : "%2B");
                        } else if (iCodePointAt2 < i7 || iCodePointAt2 == 127 || ((iCodePointAt2 >= i6 && !z5) || StringsKt.N(str2, (char) iCodePointAt2) || (iCodePointAt2 == 37 && (!z2 || (z3 && !n(str, iCharCount, length)))))) {
                            if (bt0Var2 == null) {
                                bt0Var2 = new bt0();
                            }
                            bt0Var2.D0(iCodePointAt2);
                            while (!bt0Var2.exhausted()) {
                                byte b2 = bt0Var2.readByte();
                                bt0Var.m0(37);
                                char[] cArr = vm4.k;
                                bt0Var.m0(cArr[((b2 & 255) >> 4) & 15]);
                                bt0Var.m0(cArr[b2 & 15]);
                            }
                        } else {
                            bt0Var.D0(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i6 = 128;
                    i7 = 32;
                }
                return bt0Var.readUtf8();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i5, length);
    }

    public static void f(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static ng9 h(a4a a4aVar) {
        return new ng9(System.currentTimeMillis() + 3600000, new vy5(8), new lg9(true, false, false), 10.0d, 1.2d, 60);
    }

    public static pz i(Context context, String[] strArr, String str) {
        String[] strArrS = s(context);
        int length = strArrS.length;
        int i2 = 0;
        while (true) {
            ZipFile zipFile = null;
            if (i2 >= length) {
                return null;
            }
            String str2 = strArrS[i2];
            int i3 = 0;
            while (true) {
                int i4 = i3 + 1;
                if (i3 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), 1);
                    break;
                } catch (IOException unused) {
                    i3 = i4;
                }
            }
            if (zipFile != null) {
                int i5 = 0;
                while (true) {
                    int i6 = i5 + 1;
                    if (i5 < 5) {
                        for (String str3 : strArr) {
                            StringBuilder sb = new StringBuilder("lib");
                            char c2 = File.separatorChar;
                            sb.append(c2);
                            sb.append(str3);
                            sb.append(c2);
                            sb.append(str);
                            String string = sb.toString();
                            jw.o("Looking for %s in APK %s...", string, str2);
                            ZipEntry entry = zipFile.getEntry(string);
                            if (entry != null) {
                                return new pz(zipFile, entry);
                            }
                        }
                        i5 = i6;
                    } else {
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                        }
                    }
                }
            }
            i2++;
        }
    }

    public static Bundle k(xb3 xb3Var, View view, View view2) {
        Bundle bundle = new Bundle();
        if (xb3Var != null) {
            for (uk7 uk7Var : xb3Var.b()) {
                if (uk7Var.d() != null && uk7Var.d().length() > 0) {
                    bundle.putString(uk7Var.a(), uk7Var.d());
                } else if (uk7Var.b().size() > 0) {
                    int i2 = 0;
                    ArrayList arrayListO = Intrinsics.b(uk7Var.c(), "relative") ? ki1.o(view2, uk7Var.b(), 0, -1, view2.getClass().getSimpleName()) : ki1.o(view, uk7Var.b(), 0, -1, view.getClass().getSimpleName());
                    int size = arrayListO.size();
                    while (i2 < size) {
                        Object obj = arrayListO.get(i2);
                        i2++;
                        ic1 ic1Var = (ic1) obj;
                        if (ic1Var.a() != null) {
                            String strJ = m9b.j(ic1Var.a());
                            if (strJ.length() > 0) {
                                bundle.putString(uk7Var.a(), strJ);
                                break;
                            }
                        }
                    }
                }
            }
        }
        return bundle;
    }

    public static String[] l(Context context, String str) {
        StringBuilder sb = new StringBuilder("lib");
        char c2 = File.separatorChar;
        sb.append(c2);
        sb.append("([^\\");
        sb.append(c2);
        sb.append("]*)");
        sb.append(c2);
        sb.append(str);
        Pattern patternCompile = Pattern.compile(sb.toString());
        HashSet hashSet = new HashSet();
        for (String str2 : s(context)) {
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = new ZipFile(new File(str2), 1).entries();
                while (enumerationEntries.hasMoreElements()) {
                    Matcher matcher = patternCompile.matcher(enumerationEntries.nextElement().getName());
                    if (matcher.matches()) {
                        hashSet.add(matcher.group(1));
                    }
                }
            } catch (IOException unused) {
            }
        }
        return (String[]) hashSet.toArray(new String[hashSet.size()]);
    }

    public static boolean m(JSONObject jSONObject) {
        jSONObject.getClass();
        if (Intrinsics.b(jSONObject.optString("incident_type"), "lag")) {
            return true;
        }
        return (jSONObject.optBoolean("crash") || jSONObject.optBoolean("session_summary") || !jSONObject.has("fingerprint")) ? false : true;
    }

    public static boolean n(String str, int i2, int i3) {
        int i4 = i2 + 2;
        return i4 < i3 && str.charAt(i2) == '%' && Util.parseHexDigit(str.charAt(i2 + 1)) != -1 && Util.parseHexDigit(str.charAt(i4)) != -1;
    }

    public static void o(Context context, Function1 function1) {
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) MainActivity.class);
        Bundle bundle = new Bundle();
        function1.invoke(bundle);
        intent.putExtras(bundle);
        intent.addFlags(67108864);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    public static String p(int i2, int i3, int i4, String str) {
        int i5;
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = str.length();
        }
        boolean z = (i4 & 4) == 0;
        str.getClass();
        int iCharCount = i2;
        while (iCharCount < i3) {
            char cCharAt = str.charAt(iCharCount);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                bt0 bt0Var = new bt0();
                bt0Var.B0(i2, iCharCount, str);
                while (iCharCount < i3) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt == 37 && (i5 = iCharCount + 2) < i3) {
                        int hexDigit = Util.parseHexDigit(str.charAt(iCharCount + 1));
                        int hexDigit2 = Util.parseHexDigit(str.charAt(i5));
                        if (hexDigit == -1 || hexDigit2 == -1) {
                            bt0Var.D0(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        } else {
                            bt0Var.m0((hexDigit << 4) + hexDigit2);
                            iCharCount = Character.charCount(iCodePointAt) + i5;
                        }
                    } else if (iCodePointAt == 43 && z) {
                        bt0Var.m0(32);
                        iCharCount++;
                    } else {
                        bt0Var.D0(iCodePointAt);
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }
                return bt0Var.readUtf8();
            }
            iCharCount++;
        }
        return str.substring(i2, i3);
    }

    public static void r(File file) {
        long j2;
        Iterator it;
        ArrayList arrayList;
        Object objH;
        long j3;
        Iterator it2;
        ArrayList arrayList2;
        long jLastModified;
        Regex regex = c.n;
        long jCurrentTimeMillis = System.currentTimeMillis() - 604800000;
        Iterator it3 = cd1.i("reports", "reports/lag", "associations", "runs", "starts", "anr-traces", "anr-windows", "quarantine").iterator();
        while (it3.hasNext()) {
            File file2 = new File(file, (String) it3.next());
            if (file2.isDirectory()) {
                File[] fileArrListFiles = file2.listFiles();
                if (fileArrListFiles == null) {
                    fileArrListFiles = new File[0];
                }
                ArrayList arrayList3 = new ArrayList();
                for (File file3 : fileArrListFiles) {
                    if (file3.isFile()) {
                        arrayList3.add(file3);
                    }
                }
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                ArrayList arrayList4 = new ArrayList();
                int size = arrayList3.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList3.get(i2);
                    i2++;
                    File file4 = (File) obj;
                    if (js1.w(file4, ".json", false) || js1.w(file4, ".json.bak", false)) {
                        arrayList4.add(obj);
                    }
                }
                ArrayList arrayList5 = new ArrayList(dd1.o(arrayList4, 10));
                int size2 = arrayList4.size();
                int i3 = 0;
                while (i3 < size2) {
                    Object obj2 = arrayList4.get(i3);
                    i3++;
                    String name = ((File) obj2).getName();
                    name.getClass();
                    arrayList5.add(new File(file2, StringsKt.b0(name, ".bak")));
                }
                HashSet hashSet = new HashSet();
                ArrayList arrayList6 = new ArrayList();
                int size3 = arrayList5.size();
                int i4 = 0;
                while (i4 < size3) {
                    Object obj3 = arrayList5.get(i4);
                    i4++;
                    if (hashSet.add(((File) obj3).getName())) {
                        arrayList6.add(obj3);
                    }
                }
                int size4 = arrayList6.size();
                int i5 = 0;
                while (i5 < size4) {
                    int i6 = i5 + 1;
                    File file5 = (File) arrayList6.get(i5);
                    File file6 = new File(v10.e(file5, new StringBuilder(), ".bak"));
                    if (!file6.isFile()) {
                        file6 = null;
                    }
                    File file7 = file6 == null ? file5 : file6;
                    Regex regex2 = c.n;
                    try {
                        px8 px8Var = Result.Companion;
                        long length = file7.length();
                        if (1 > length || length >= 1048577) {
                            arrayList = arrayList3;
                            jLastModified = file7.lastModified();
                        } else {
                            arrayList = arrayList3;
                            try {
                                jLastModified = new JSONObject(tm3.e(file7, Charsets.UTF_8)).optLong("created_at_ms", file7.lastModified());
                            } catch (Throwable th) {
                                th = th;
                                px8 px8Var2 = Result.Companion;
                                objH = y02.h(th);
                            }
                        }
                        objH = Result.m806constructorimpl(Long.valueOf(jLastModified));
                    } catch (Throwable th2) {
                        th = th2;
                        arrayList = arrayList3;
                    }
                    Long lValueOf = Long.valueOf(file7.lastModified());
                    if (Result.m812isFailureimpl(objH)) {
                        objH = lValueOf;
                    }
                    if (((Number) objH).longValue() < jCurrentTimeMillis) {
                        new AtomicFile(file5).delete();
                        ArrayList arrayList7 = new ArrayList();
                        int size5 = arrayList.size();
                        int i7 = 0;
                        while (i7 < size5) {
                            ArrayList arrayList8 = arrayList;
                            Object obj4 = arrayList8.get(i7);
                            i7++;
                            File file8 = (File) obj4;
                            long j4 = jCurrentTimeMillis;
                            String name2 = file8.getName();
                            name2.getClass();
                            Iterator it4 = it3;
                            if (d.y(name2, vm3.m(file5).concat("-"), false) || Intrinsics.b(file8.getName(), vm3.m(file5).concat(".crash")) || Intrinsics.b(file8.getName(), vm3.m(file5).concat(".trace")) || Intrinsics.b(file8.getName(), vm3.m(file5).concat(".zip"))) {
                                arrayList7.add(obj4);
                            }
                            arrayList = arrayList8;
                            jCurrentTimeMillis = j4;
                            it3 = it4;
                        }
                        j3 = jCurrentTimeMillis;
                        it2 = it3;
                        arrayList2 = arrayList;
                        int size6 = arrayList7.size();
                        int i8 = 0;
                        while (i8 < size6) {
                            Object obj5 = arrayList7.get(i8);
                            i8++;
                            ((File) obj5).delete();
                        }
                    } else {
                        j3 = jCurrentTimeMillis;
                        it2 = it3;
                        arrayList2 = arrayList;
                        linkedHashSet.add(vm3.m(file5));
                    }
                    i5 = i6;
                    arrayList3 = arrayList2;
                    jCurrentTimeMillis = j3;
                    it3 = it2;
                }
                j2 = jCurrentTimeMillis;
                it = it3;
                ArrayList arrayList9 = arrayList3;
                ArrayList arrayList10 = new ArrayList();
                int size7 = arrayList9.size();
                int i9 = 0;
                while (i9 < size7) {
                    Object obj6 = arrayList9.get(i9);
                    i9++;
                    File file9 = (File) obj6;
                    if (file9.lastModified() < j2 && oz.Q(new String[]{"data", "zip", "bad"}).contains(vm3.l(file9))) {
                        if (!linkedHashSet.isEmpty()) {
                            Iterator it5 = linkedHashSet.iterator();
                            while (true) {
                                if (it5.hasNext()) {
                                    String str = (String) it5.next();
                                    String name3 = file9.getName();
                                    name3.getClass();
                                    if (!d.y(name3, str + '-', false)) {
                                        if (Intrinsics.b(file9.getName(), str + ".zip")) {
                                        }
                                    }
                                }
                            }
                        }
                        arrayList10.add(obj6);
                    }
                }
                int size8 = arrayList10.size();
                int i10 = 0;
                while (i10 < size8) {
                    Object obj7 = arrayList10.get(i10);
                    i10++;
                    ((File) obj7).delete();
                }
            } else {
                j2 = jCurrentTimeMillis;
                it = it3;
            }
            jCurrentTimeMillis = j2;
            it3 = it;
        }
    }

    public static String[] s(Context context) {
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr == null || strArr.length == 0) {
            return new String[]{applicationInfo.sourceDir};
        }
        String[] strArr2 = new String[strArr.length + 1];
        strArr2[0] = applicationInfo.sourceDir;
        System.arraycopy(strArr, 0, strArr2, 1, strArr.length);
        return strArr2;
    }

    public static ArrayList t(String str) {
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 <= str.length()) {
            int iS = StringsKt.S(str, '&', i2, 4);
            if (iS == -1) {
                iS = str.length();
            }
            int iS2 = StringsKt.S(str, '=', i2, 4);
            if (iS2 == -1 || iS2 > iS) {
                arrayList.add(str.substring(i2, iS));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i2, iS2));
                arrayList.add(str.substring(iS2 + 1, iS));
            }
            i2 = iS + 1;
        }
        return arrayList;
    }

    public static void u(List list, StringBuilder sb) {
        list.getClass();
        a aVarI = jg8.i(jg8.j(0, list.size()), 2);
        int i2 = aVarI.a;
        int i3 = aVarI.b;
        int i4 = aVarI.c;
        if ((i4 <= 0 || i2 > i3) && (i4 >= 0 || i3 > i2)) {
            return;
        }
        while (true) {
            String str = (String) list.get(i2);
            String str2 = (String) list.get(i2 + 1);
            if (i2 > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
            if (i2 == i3) {
                return;
            } else {
                i2 += i4;
            }
        }
    }

    public static void v(File file, String str) throws IOException {
        file.getClass();
        str.getClass();
        AtomicFile atomicFile = new AtomicFile(file);
        FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
        try {
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            bytes.getClass();
            fileOutputStreamStartWrite.write(bytes);
            atomicFile.finishWrite(fileOutputStreamStartWrite);
        } catch (Throwable th) {
            atomicFile.failWrite(fileOutputStreamStartWrite);
            throw th;
        }
    }

    @Override // defpackage.mc3
    public nc3 a(RealCall realCall) {
        List listF;
        k.k.getClass();
        g58 g58Var = com.newleaf.app.android.victor.util.g.b;
        if (g58Var != null) {
            return (g58Var.a("network_monitor_switch", false).booleanValue() && (listF = k.f()) != null && listF.contains(realCall.request().a.m().getPath().substring(1))) ? new kf8() : new cy8();
        }
        Intrinsics.h("preferences");
        throw null;
    }

    @Override // defpackage.y30
    public ou8 authenticate(h19 h19Var, fx8 fx8Var) {
        return null;
    }

    @Override // defpackage.u2a
    public v2a b(t2a t2aVar) {
        return new o34(t2aVar.a, t2aVar.b, t2aVar.c, t2aVar.d, t2aVar.e);
    }

    @Override // defpackage.sk1
    public Object c(tr trVar) {
        switch (this.a) {
            case 2:
                Object objC = trVar.c(new xd8(hb0.class, Executor.class));
                objC.getClass();
                return xz8.B((Executor) objC);
            default:
                Object objC2 = trVar.c(new xd8(eo0.class, Executor.class));
                objC2.getClass();
                return xz8.B((Executor) objC2);
        }
    }

    @Override // defpackage.yv0
    public byte[] copyFrom(byte[] bArr, int i2, int i3) {
        byte[] bArr2 = new byte[i3];
        System.arraycopy(bArr, i2, bArr2, 0, i3);
        return bArr2;
    }

    @Override // defpackage.pg9
    public ng9 g(a4a a4aVar, JSONObject jSONObject) {
        return h(a4aVar);
    }

    @Override // javax.inject.Provider
    public Object get() {
        a4a a4aVar = new a4a(6);
        HashMap map = new HashMap();
        Priority priority = Priority.DEFAULT;
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            j2b.o("Null flags");
            return null;
        }
        map.put(priority, new q90(30000L, 86400000L, set));
        Priority priority2 = Priority.HIGHEST;
        if (set == null) {
            j2b.o("Null flags");
            return null;
        }
        map.put(priority2, new q90(1000L, 86400000L, set));
        Priority priority3 = Priority.VERY_LOW;
        if (set == null) {
            j2b.o("Null flags");
            return null;
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(SchedulerConfig$Flag.DEVICE_IDLE)));
        if (setUnmodifiableSet == null) {
            j2b.o("Null flags");
            return null;
        }
        map.put(priority3, new q90(86400000L, 86400000L, setUnmodifiableSet));
        if (map.keySet().size() >= Priority.values().length) {
            new HashMap();
            return new p90(a4aVar, map);
        }
        j2b.h("Not all priorities have been configured");
        return null;
    }

    public synchronized kc1 j() {
        kc1 kc1Var;
        kc1 kc1Var2;
        try {
            kc1Var = null;
            if (st1.a.contains(kc1.class)) {
                kc1Var2 = null;
            } else {
                try {
                    kc1Var2 = kc1.g;
                } catch (Throwable th) {
                    st1.a(kc1.class, th);
                    kc1Var2 = null;
                }
            }
            if (kc1Var2 == null) {
                kc1 kc1Var3 = new kc1();
                if (!st1.a.contains(kc1.class)) {
                    try {
                        kc1.g = kc1Var3;
                    } catch (Throwable th2) {
                        st1.a(kc1.class, th2);
                    }
                }
            }
            if (!st1.a.contains(kc1.class)) {
                try {
                    kc1Var = kc1.g;
                } catch (Throwable th3) {
                    st1.a(kc1.class, th3);
                }
            }
            kc1Var.getClass();
        } catch (Throwable th4) {
            throw th4;
        }
        return kc1Var;
    }

    public synchronized zs q(VictorApplication victorApplication, String str, iq iqVar, Function0 function0) {
        zs zsVar;
        try {
            str.getClass();
            LinkedHashMap linkedHashMap = zs.o;
            zsVar = (zs) linkedHashMap.get(str);
            if (zsVar != null && !zsVar.b.equals(iqVar)) {
                throw new IllegalStateException("APM collection options cannot change within a process");
            }
            if (zsVar == null) {
                zsVar = new zs(victorApplication, str, iqVar, function0);
                linkedHashMap.put(str, zsVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return zsVar;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object then(Task task) {
        Intent intent = (Intent) ((Bundle) task.getResult()).getParcelable("notification_data");
        if (intent != null) {
            return new CloudMessage(intent);
        }
        return null;
    }
}
