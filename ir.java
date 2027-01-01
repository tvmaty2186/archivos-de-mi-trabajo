package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AtomicFile;
import android.util.Log;
import android.widget.ImageView;
import com.crazymaple.eventtracking.apm.EventEnvelope;
import com.crazymaple.eventtracking.apm.EventResult;
import com.crazymaple.eventtracking.apm.IngestStatus;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.protobuf.InvalidProtocolBufferException;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.SplashFragment;
import com.newleaf.app.android.victor.splash.SplashLogoFrameImageView;
import com.newleaf.app.android.victor.splash.a;
import com.unity3d.services.core.di.ServiceProvider;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ir {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public final Object g;

    public ir(go3 go3Var) {
        Object obj = new Object();
        this.d = obj;
        this.e = new TaskCompletionSource();
        this.a = false;
        this.g = new TaskCompletionSource();
        go3Var.a();
        Context context = go3Var.a;
        this.c = go3Var;
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.crashlytics", 0);
        this.b = sharedPreferences;
        Boolean boolValueOf = sharedPreferences.contains("firebase_crashlytics_collection_enabled") ? Boolean.valueOf(sharedPreferences.getBoolean("firebase_crashlytics_collection_enabled", true)) : null;
        this.f = boolValueOf == null ? f(context) : boolValueOf;
        synchronized (obj) {
            try {
                if (h()) {
                    ((TaskCompletionSource) this.e).trySetResult(null);
                    this.a = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(String str) throws IOException {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f;
        File file = (File) this.b;
        d();
        EventResult eventResultL = l(str);
        boolean z = eventResultL != null && xj6.d.a(eventResultL);
        if (!z && !b(str)) {
            t(new File(file, do3.i(str, ".ack")), new byte[]{1});
            linkedHashMap.put(str, Boolean.TRUE);
        }
        linkedHashMap.put(str, Boolean.TRUE);
        p(new File(file, do3.i(str, ".pb")));
        p(new File(file, do3.i(str, ".waiting")));
        if (z) {
            return;
        }
        p(new File(file, do3.i(str, ".receipt")));
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005e, code lost:
    
        if (r1 != false) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(java.lang.String r7) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.d
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r1 = r6.f
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r2 = r1.get(r7)
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r2 = kotlin.jvm.internal.Intrinsics.b(r2, r3)
            r3 = 1
            if (r2 == 0) goto L16
            goto L60
        L16:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r7)
            java.lang.String r4 = ".ack"
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            java.lang.Object r2 = r0.get(r2)
            gr r2 = (defpackage.gr) r2
            if (r2 == 0) goto L32
            java.io.File r2 = r2.a
            goto L33
        L32:
            r2 = 0
        L33:
            r4 = 0
            if (r2 == 0) goto L61
            java.lang.Object r5 = r1.get(r7)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            if (r5 == 0) goto L43
            boolean r1 = r5.booleanValue()
            goto L5e
        L43:
            android.util.AtomicFile r5 = new android.util.AtomicFile     // Catch: java.io.IOException -> L5d
            r5.<init>(r2)     // Catch: java.io.IOException -> L5d
            byte[] r2 = r5.readFully()     // Catch: java.io.IOException -> L5d
            byte[] r5 = new byte[r3]     // Catch: java.io.IOException -> L5d
            r5[r4] = r3     // Catch: java.io.IOException -> L5d
            boolean r2 = java.util.Arrays.equals(r2, r5)     // Catch: java.io.IOException -> L5d
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r2)     // Catch: java.io.IOException -> L5d
            r1.put(r7, r5)     // Catch: java.io.IOException -> L5d
            r1 = r2
            goto L5e
        L5d:
            r1 = r4
        L5e:
            if (r1 == 0) goto L61
        L60:
            return r3
        L61:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r7)
            java.lang.String r2 = ".pb"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            boolean r1 = r0.containsKey(r1)
            if (r1 != 0) goto L9e
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r7)
            java.lang.String r2 = ".waiting"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            boolean r0 = r0.containsKey(r1)
            if (r0 != 0) goto L9e
            com.crazymaple.eventtracking.apm.EventResult r6 = r6.l(r7)
            if (r6 == 0) goto L9e
            cp r7 = defpackage.xj6.d
            boolean r6 = r7.a(r6)
            if (r6 != r3) goto L9e
            goto L9f
        L9e:
            r3 = r4
        L9f:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ir.b(java.lang.String):boolean");
    }

    public void c() throws IOException {
        d();
        long jLongValue = ((Number) ((Function0) this.c).invoke()).longValue() - 604800000;
        Collection collectionValues = ((LinkedHashMap) this.d).values();
        collectionValues.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((gr) obj).c < jLongValue) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList.get(i3);
            i3++;
            arrayList2.add(((gr) obj2).a);
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj3 = arrayList2.get(i2);
            i2++;
            p((File) obj3);
        }
    }

    public void d() throws IOException {
        File file = (File) this.b;
        if (this.a) {
            return;
        }
        if (!file.mkdirs() && !file.isDirectory()) {
            ho3.h("事件队列目录不可用");
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            fileArrListFiles = new File[0];
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (File file2 : fileArrListFiles) {
            String name = file2.getName();
            name.getClass();
            String strB0 = StringsKt.b0(StringsKt.b0(name, ".bak"), ".new");
            Object arrayList = linkedHashMap.get(strB0);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strB0, arrayList);
            }
            ((List) arrayList).add(file2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            LinkedHashMap linkedHashMap2 = (LinkedHashMap) this.d;
            File file3 = new File(file, str);
            List list2 = list;
            Iterator it = list2.iterator();
            long length = 0;
            while (it.hasNext()) {
                length += ((File) it.next()).length();
            }
            Iterator it2 = list2.iterator();
            if (!it2.hasNext()) {
                gha.e();
                return;
            }
            long jLastModified = ((File) it2.next()).lastModified();
            while (it2.hasNext()) {
                long jLastModified2 = ((File) it2.next()).lastModified();
                if (jLastModified < jLastModified2) {
                    jLastModified = jLastModified2;
                }
            }
            linkedHashMap2.put(str, new gr(file3, length, jLastModified));
        }
        this.a = true;
    }

    public void e(int i2) throws IOException {
        int i3;
        Set setKeySet = ((LinkedHashMap) this.d).keySet();
        setKeySet.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = setKeySet.iterator();
        while (true) {
            i3 = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str = (String) next;
            str.getClass();
            if (d.o(str, ".pb", false)) {
                arrayList.add(next);
            }
        }
        ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            String str2 = (String) obj;
            str2.getClass();
            arrayList2.add(StringsKt.b0(str2, ".pb"));
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList2.get(i5);
            i5++;
            if (m((String) obj2, false)) {
                arrayList3.add(obj2);
            }
        }
        for (String str3 : CollectionsKt.i0(arrayList3, new hr(this, i3))) {
            if (s() + ((long) i2) <= ServiceProvider.HTTP_CACHE_DISK_SIZE) {
                return;
            } else {
                a(str3);
            }
        }
    }

    public Boolean f(Context context) {
        Boolean boolValueOf;
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            PackageManager packageManager = context.getPackageManager();
            boolValueOf = (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("firebase_crashlytics_collection_enabled")) ? null : Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("FirebaseCrashlytics", "Could not read data collection permission from manifest", e);
        }
        if (boolValueOf == null) {
            return null;
        }
        return Boolean.valueOf(Boolean.TRUE.equals(boolValueOf));
    }

    public synchronized boolean g(String str) {
        str.getClass();
        d();
        return b(l8c.p(str));
    }

    public synchronized boolean h() {
        boolean zG;
        Boolean bool = (Boolean) this.f;
        if (bool != null) {
            zG = bool.booleanValue();
        } else {
            try {
                zG = ((go3) this.c).g();
            } catch (IllegalStateException unused) {
                zG = false;
            }
        }
        return zG;
    }

    public void i(Throwable th) {
        Object objH;
        Object objM806constructorimpl;
        SplashLogoFrameImageView splashLogoFrameImageView = (SplashLogoFrameImageView) this.g;
        a aVar = (a) this.b;
        boolean z = this.a;
        SplashFragment splashFragment = (SplashFragment) this.d;
        qv7 qv7Var = (qv7) this.e;
        rz7 rz7Var = (rz7) this.f;
        try {
            px8 px8Var = Result.Companion;
            rv.C("SplashScreenManage", th.toString());
            try {
                splashLogoFrameImageView.setImageResource(R.drawable.splash_default_logo);
                objM806constructorimpl = Result.m806constructorimpl(Unit.a);
            } catch (Throwable th2) {
                px8 px8Var2 = Result.Companion;
                objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th2));
            }
            Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objM806constructorimpl);
            if (thM809exceptionOrNullimpl != null) {
                rv.C("SplashScreenManage", "show default logo error: " + thM809exceptionOrNullimpl.getMessage());
            }
            objH = Result.m806constructorimpl(Boolean.valueOf(new Handler(Looper.getMainLooper()).postDelayed(new wr9(aVar, z, splashFragment, qv7Var, rz7Var, 1), 2000L)));
        } catch (Throwable th3) {
            px8 px8Var3 = Result.Companion;
            objH = y02.h(th3);
        }
        boolean z2 = this.a;
        Throwable thM809exceptionOrNullimpl2 = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl2 != null) {
            jl5.t("handle logo animation error failed: ", thM809exceptionOrNullimpl2.getMessage(), "SplashScreenManage");
            a.d(z2, splashFragment, qv7Var, rz7Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00f2  */
    public synchronized ArrayList j(String str, Set set, boolean z) {
        int i2;
        ArrayList arrayList;
        boolean z2;
        try {
            c();
            Collection collectionValues = ((LinkedHashMap) this.d).values();
            collectionValues.getClass();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = collectionValues.iterator();
            while (true) {
                i2 = 0;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                gr grVar = (gr) next;
                String name = grVar.a.getName();
                name.getClass();
                if (d.o(name, ".pb", false) && !((LinkedHashSet) this.g).contains(grVar.a.getName()) && (set == null || set.contains(vm3.m(grVar.a)))) {
                    arrayList2.add(next);
                }
            }
            List listI0 = CollectionsKt.i0(arrayList2, new uo(1));
            ArrayList arrayList3 = new ArrayList(dd1.o(listI0, 10));
            Iterator it2 = listI0.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((gr) it2.next()).a);
            }
            ArrayList arrayList4 = new ArrayList();
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList3.get(i3);
                i3++;
                File file = (File) obj;
                EventEnvelope eventEnvelope = null;
                try {
                    byte[] fully = new AtomicFile(file).readFully();
                    o(file);
                    EventEnvelope from = EventEnvelope.parseFrom(fully);
                    String eventId = from.getEventId();
                    eventId.getClass();
                    if (StringsKt.V(eventId)) {
                        z2 = false;
                    } else {
                        String name2 = file.getName();
                        StringBuilder sb = new StringBuilder();
                        String eventId2 = from.getEventId();
                        eventId2.getClass();
                        sb.append(l8c.p(eventId2));
                        sb.append(".pb");
                        if (Intrinsics.b(name2, sb.toString()) && (str == null || Intrinsics.b(from.getAppId(), str))) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                    if (!z2) {
                        LinkedHashSet linkedHashSet = (LinkedHashSet) this.g;
                        String name3 = file.getName();
                        name3.getClass();
                        linkedHashSet.add(name3);
                    }
                    if (z2) {
                        eventEnvelope = from;
                    }
                } catch (InvalidProtocolBufferException unused) {
                    LinkedHashSet linkedHashSet2 = (LinkedHashSet) this.g;
                    String name4 = file.getName();
                    name4.getClass();
                    linkedHashSet2.add(name4);
                } catch (IOException unused2) {
                    o(file);
                }
                if (eventEnvelope != null) {
                    arrayList4.add(eventEnvelope);
                }
            }
            arrayList = new ArrayList();
            int size2 = arrayList4.size();
            while (i2 < size2) {
                Object obj2 = arrayList4.get(i2);
                i2++;
                String eventId3 = ((EventEnvelope) obj2).getEventId();
                eventId3.getClass();
                if (r(eventId3, z)) {
                    arrayList.add(obj2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public synchronized Set k(boolean z) {
        int i2;
        ArrayList arrayList;
        try {
            c();
            Set setKeySet = ((LinkedHashMap) this.d).keySet();
            setKeySet.getClass();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = setKeySet.iterator();
            while (true) {
                i2 = 0;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String str = (String) next;
                str.getClass();
                if (d.o(str, ".pb", false) && !((LinkedHashSet) this.g).contains(str) && !b(StringsKt.b0(str, ".pb")) && !m(StringsKt.b0(str, ".pb"), z)) {
                    arrayList2.add(next);
                }
            }
            arrayList = new ArrayList(dd1.o(arrayList2, 10));
            int size = arrayList2.size();
            while (i2 < size) {
                Object obj = arrayList2.get(i2);
                i2++;
                String str2 = (String) obj;
                str2.getClass();
                arrayList.add(StringsKt.b0(str2, ".pb"));
            }
        } catch (Throwable th) {
            throw th;
        }
        return CollectionsKt.t0(arrayList);
    }

    public EventResult l(String str) {
        File file;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.e;
        if (linkedHashMap.containsKey(str)) {
            return (EventResult) linkedHashMap.get(str);
        }
        gr grVar = (gr) ((LinkedHashMap) this.d).get(str + ".receipt");
        EventResult eventResult = null;
        if (grVar != null && (file = grVar.a) != null) {
            try {
                EventResult from = EventResult.parseFrom(new AtomicFile(file).readFully());
                String eventId = from.getEventId();
                eventId.getClass();
                if (l8c.p(eventId).equals(str)) {
                    eventResult = from;
                }
            } catch (InvalidProtocolBufferException unused) {
            } catch (IOException unused2) {
            }
            o(file);
            linkedHashMap.put(str, eventResult);
        }
        return eventResult;
    }

    public boolean m(String str, boolean z) {
        EventResult eventResultL = l(str);
        if (eventResultL != null) {
            return z || eventResultL.getStatus() == IngestStatus.INGEST_STATUS_VALIDATED || eventResultL.getStatus() == IngestStatus.INGEST_STATUS_REJECTED;
        }
        return false;
    }

    public synchronized void n(tp tpVar) {
        int i2;
        try {
            d();
            Collection collectionValues = ((LinkedHashMap) this.d).values();
            collectionValues.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator it = collectionValues.iterator();
            while (true) {
                i2 = 0;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String name = ((gr) next).a.getName();
                name.getClass();
                if (d.o(name, ".receipt", false)) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                arrayList2.add(((gr) obj).a);
            }
            int size2 = arrayList2.size();
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                String name2 = ((File) obj2).getName();
                name2.getClass();
                String strB0 = StringsKt.b0(name2, ".receipt");
                if (!((LinkedHashMap) this.d).containsKey(strB0 + ".pb")) {
                    if (!((LinkedHashMap) this.d).containsKey(strB0 + ".waiting")) {
                        continue;
                    }
                }
                EventResult eventResultL = l(strB0);
                if (eventResultL != null) {
                    String eventId = eventResultL.getEventId();
                    eventId.getClass();
                    String strP = l8c.p(eventId);
                    if (!((LinkedHashMap) this.d).containsKey(strP + ".pb")) {
                        if (!((LinkedHashMap) this.d).containsKey(strP + ".waiting")) {
                            continue;
                        }
                    }
                    if (tpVar.a(eventResultL)) {
                        String eventId2 = eventResultL.getEventId();
                        eventId2.getClass();
                        synchronized (this) {
                            a(l8c.p(eventId2));
                        }
                    } else {
                        continue;
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public void o(File file) {
        long j;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.d;
        List listI = cd1.i(file, new File(v10.e(file, new StringBuilder(), ".bak")), new File(v10.e(file, new StringBuilder(), ".new")));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listI) {
            if (((File) obj).exists()) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            linkedHashMap.remove(file.getName());
            return;
        }
        String name = file.getName();
        int size = arrayList.size();
        int i2 = 0;
        long length = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            length += ((File) obj2).length();
        }
        gr grVar = (gr) linkedHashMap.get(file.getName());
        if (grVar != null) {
            j = grVar.c;
        } else {
            Iterator it = arrayList.iterator();
            if (!it.hasNext()) {
                gha.e();
                return;
            }
            long jLastModified = ((File) it.next()).lastModified();
            while (it.hasNext()) {
                long jLastModified2 = ((File) it.next()).lastModified();
                if (jLastModified < jLastModified2) {
                    jLastModified = jLastModified2;
                }
            }
            j = jLastModified;
        }
        linkedHashMap.put(name, new gr(file, length, j));
    }

    public void p(File file) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f;
        new AtomicFile(file).delete();
        new File(v10.e(file, new StringBuilder(), ".new")).delete();
        o(file);
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) this.d;
        if (linkedHashMap2.containsKey(file.getName())) {
            return;
        }
        ((LinkedHashSet) this.g).remove(file.getName());
        String name = file.getName();
        name.getClass();
        if (d.o(name, ".receipt", false)) {
            String name2 = file.getName();
            name2.getClass();
            String strB0 = StringsKt.b0(name2, ".receipt");
            ((LinkedHashMap) this.e).remove(strB0);
            if (!linkedHashMap2.containsKey(strB0.concat(".ack"))) {
                linkedHashMap.remove(strB0);
            }
        }
        if (js1.w(file, ".ack", false)) {
            String name3 = file.getName();
            name3.getClass();
            linkedHashMap.remove(StringsKt.b0(name3, ".ack"));
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00ff A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:23:0x00cc, B:25:0x00d8, B:31:0x00ef, B:33:0x00ff, B:35:0x0117, B:38:0x011e, B:37:0x011b, B:39:0x012d), top: B:47:0x00cc }] */
    /* JADX WARN: Code duplicated, block: B:35:0x0117 A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:23:0x00cc, B:25:0x00d8, B:31:0x00ef, B:33:0x00ff, B:35:0x0117, B:38:0x011e, B:37:0x011b, B:39:0x012d), top: B:47:0x00cc }] */
    /* JADX WARN: Code duplicated, block: B:37:0x011b A[Catch: all -> 0x00e6, TryCatch #0 {all -> 0x00e6, blocks: (B:23:0x00cc, B:25:0x00d8, B:31:0x00ef, B:33:0x00ff, B:35:0x0117, B:38:0x011e, B:37:0x011b, B:39:0x012d), top: B:47:0x00cc }] */
    public synchronized void q(Function1 function1) {
        int i2;
        gr grVar;
        gr grVar2;
        long j;
        try {
            c();
            Collection collectionValues = ((LinkedHashMap) this.d).values();
            collectionValues.getClass();
            ArrayList arrayList = new ArrayList();
            Iterator it = collectionValues.iterator();
            while (true) {
                i2 = 0;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                String name = ((gr) next).a.getName();
                name.getClass();
                if (d.o(name, ".waiting", false)) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                arrayList2.add(((gr) obj).a);
            }
            int size2 = arrayList2.size();
            while (i2 < size2) {
                Object obj2 = arrayList2.get(i2);
                i2++;
                File file = (File) obj2;
                try {
                    px8 px8Var = Result.Companion;
                    byte[] fully = new AtomicFile(file).readFully();
                    EventEnvelope from = EventEnvelope.parseFrom(fully);
                    File file2 = (File) this.b;
                    StringBuilder sb = new StringBuilder();
                    String eventId = from.getEventId();
                    eventId.getClass();
                    sb.append(l8c.p(eventId));
                    sb.append(".pb");
                    File file3 = new File(file2, sb.toString());
                    if (!file3.exists()) {
                        if (!new File(file3.getPath() + ".bak").exists()) {
                            try {
                                if (((Boolean) function1.invoke(from)).booleanValue()) {
                                    fully.getClass();
                                    t(file3, fully);
                                    file3.setLastModified(file.lastModified());
                                }
                            } catch (Throwable th) {
                                th = th;
                                px8 px8Var2 = Result.Companion;
                                Result.m806constructorimpl(new Result.Failure(th));
                            }
                        }
                        grVar = (gr) ((LinkedHashMap) this.d).get(file3.getName());
                        if (grVar != null) {
                            LinkedHashMap linkedHashMap = (LinkedHashMap) this.d;
                            String name2 = file3.getName();
                            grVar2 = (gr) ((LinkedHashMap) this.d).get(file.getName());
                            if (grVar2 != null) {
                                j = grVar2.c;
                            } else {
                                j = grVar.c;
                            }
                            long j2 = j;
                            File file4 = grVar.a;
                            long j3 = grVar.b;
                            file4.getClass();
                            linkedHashMap.put(name2, new gr(file4, j3, j2));
                        }
                        p(file);
                        Result.m806constructorimpl(Unit.a);
                    }
                    grVar = (gr) ((LinkedHashMap) this.d).get(file3.getName());
                    if (grVar != null) {
                        LinkedHashMap linkedHashMap2 = (LinkedHashMap) this.d;
                        String name3 = file3.getName();
                        grVar2 = (gr) ((LinkedHashMap) this.d).get(file.getName());
                        if (grVar2 != null) {
                            j = grVar2.c;
                        } else {
                            j = grVar.c;
                        }
                        long j4 = j;
                        File file5 = grVar.a;
                        long j5 = grVar.b;
                        file5.getClass();
                        linkedHashMap2.put(name3, new gr(file5, j5, j4));
                    }
                    p(file);
                    Result.m806constructorimpl(Unit.a);
                } catch (Throwable th2) {
                    th = th2;
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public synchronized boolean r(String str, boolean z) {
        str.getClass();
        d();
        return (b(l8c.p(str)) || m(l8c.p(str), z)) ? false : true;
    }

    public long s() {
        Collection collectionValues = ((LinkedHashMap) this.d).values();
        collectionValues.getClass();
        Iterator it = collectionValues.iterator();
        long j = 0;
        while (it.hasNext()) {
            j += ((gr) it.next()).b;
        }
        return j;
    }

    public void t(File file, byte[] bArr) throws IOException {
        d();
        bArr.getClass();
        AtomicFile atomicFile = new AtomicFile(file);
        FileOutputStream fileOutputStreamStartWrite = atomicFile.startWrite();
        try {
            fileOutputStreamStartWrite.write(bArr);
            atomicFile.finishWrite(fileOutputStreamStartWrite);
            ((LinkedHashMap) this.d).put(file.getName(), new gr(file, bArr.length, ((Number) ((Function0) this.c).invoke()).longValue()));
        } catch (Throwable th) {
            atomicFile.failWrite(fileOutputStreamStartWrite);
            throw th;
        }
    }

    public ir(File file, Function0 function0) {
        this.b = file;
        this.c = function0;
        this.d = new LinkedHashMap();
        this.g = new LinkedHashSet();
        this.e = new LinkedHashMap();
        this.f = new LinkedHashMap();
        System.currentTimeMillis();
        SystemClock.elapsedRealtime();
    }

    public ir(a aVar, ImageView imageView, boolean z, SplashFragment splashFragment, qv7 qv7Var, rz7 rz7Var, SplashLogoFrameImageView splashLogoFrameImageView) {
        this.b = aVar;
        this.c = imageView;
        this.a = z;
        this.d = splashFragment;
        this.e = qv7Var;
        this.f = rz7Var;
        this.g = splashLogoFrameImageView;
    }
}
