package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.PersistableBundle;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Log;
import android.util.TypedValue;
import androidx.startup.StartupException;
import androidx.work.impl.WorkDatabase_Impl;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig$Flag;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.newleaf.app.android.victor.R;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.File;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.zip.Adler32;
import javax.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class jw implements zj, yj, tj3, lvb {
    public static volatile jw e;
    public static final Object f = new Object();
    public static final tt1 g = new tt1(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final u f3438h = new u(9);
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;

    public jw() {
        this.a = 8;
        b4a b4aVar = new b4a();
        xj6 xj6Var = new xj6(10);
        this.c = new HashSet();
        this.b = b4aVar;
        this.d = xj6Var;
    }

    public static jw k(Context context) {
        if (e == null) {
            synchronized (f) {
                try {
                    if (e == null) {
                        e = new jw(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return e;
    }

    public static void o(String str, Object... objArr) {
        String.format(Locale.US, str, objArr);
    }

    public static jw p(Context context, AttributeSet attributeSet, int[] iArr) {
        return new jw(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static jw q(Context context, AttributeSet attributeSet, int[] iArr, int i2) {
        return new jw(context, context.obtainStyledAttributes(attributeSet, iArr, i2, 0));
    }

    @Override // defpackage.zj
    public void a(Bundle bundle, String str) {
        CountDownLatch countDownLatch = (CountDownLatch) this.d;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }

    public y90 c() {
        String strConcat = ((String) this.b) == null ? " backendName" : "";
        if (((Priority) this.d) == null) {
            strConcat = strConcat.concat(" priority");
        }
        if (strConcat.isEmpty()) {
            return new y90((String) this.b, (byte[]) this.c, (Priority) this.d);
        }
        j2b.h("Missing required properties:".concat(strConcat));
        return null;
    }

    public void d(Bundle bundle) {
        HashSet hashSet = (HashSet) this.c;
        String string = ((Context) this.d).getString(R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (xx4.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    f((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e2) {
                throw new StartupException(e2);
            }
        }
    }

    @Override // defpackage.yj
    public void e(Bundle bundle) {
        synchronized (this.c) {
            Objects.toString(bundle);
            this.d = new CountDownLatch(1);
            ((aa4) this.b).e(bundle);
            try {
                ((CountDownLatch) this.d).await(500L, TimeUnit.MILLISECONDS);
            } catch (InterruptedException unused) {
                Log.e("FirebaseCrashlytics", "Interrupted while awaiting app exception callback from Analytics listener.", null);
            }
            this.d = null;
        }
    }

    public Object f(Class cls, HashSet hashSet) {
        Object objCreate;
        HashMap map = (HashMap) this.b;
        if (rv.V()) {
            try {
                Trace.beginSection(rv.r0(cls.getSimpleName()));
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (map.containsKey(cls)) {
            objCreate = map.get(cls);
        } else {
            hashSet.add(cls);
            try {
                xx4 xx4Var = (xx4) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listDependencies = xx4Var.dependencies();
                if (!listDependencies.isEmpty()) {
                    for (Class cls2 : listDependencies) {
                        if (!map.containsKey(cls2)) {
                            f(cls2, hashSet);
                        }
                    }
                }
                objCreate = xx4Var.create((Context) this.d);
                hashSet.remove(cls);
                map.put(cls, objCreate);
            } catch (Throwable th2) {
                throw new StartupException(th2);
            }
        }
        Trace.endSection();
        return objCreate;
    }

    public ColorStateList g(int i2) {
        int resourceId;
        ColorStateList colorStateListO;
        TypedArray typedArray = (TypedArray) this.b;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (colorStateListO = jx6.o((Context) this.d, resourceId)) == null) ? typedArray.getColorStateList(i2) : colorStateListO;
    }

    @Override // javax.inject.Provider
    public Object get() {
        int i2 = 6;
        switch (this.a) {
            case 9:
                return new jw((Context) ((Provider) this.b).get(), (m29) ((Provider) this.c).get(), (p90) ((xj6) this.d).get(), i2);
            default:
                return new eka(new a4a(i2), new b4a(), (qa2) ((kc1) this.b).get(), (lwa) ((wk1) this.c).get(), (pq) ((pq) this.d).get());
        }
    }

    public Drawable h(int i2) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.b;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0) ? typedArray.getDrawable(i2) : jx6.p((Context) this.d, resourceId);
    }

    public Drawable i(int i2) {
        int resourceId;
        Drawable drawableD;
        if (!((TypedArray) this.b).hasValue(i2) || (resourceId = ((TypedArray) this.b).getResourceId(i2, 0)) == 0) {
            return null;
        }
        gu guVarA = gu.a();
        Context context = (Context) this.d;
        synchronized (guVarA) {
            drawableD = guVarA.a.d(context, resourceId, true);
        }
        return drawableD;
    }

    public Typeface j(int i2, int i3, vu vuVar) {
        int resourceId = ((TypedArray) this.b).getResourceId(i2, 0);
        if (resourceId == 0) {
            return null;
        }
        if (((TypedValue) this.c) == null) {
            this.c = new TypedValue();
        }
        return cx8.c((Context) this.d, resourceId, (TypedValue) this.c, i3, vuVar);
    }

    public ArrayList l(String str) {
        e09 e09VarA = e09.a(1, "SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?");
        e09VarA.t(1, str);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.b;
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor cursorQuery = workDatabase_Impl.query(e09VarA, (CancellationSignal) null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(cursorQuery.getString(0));
            }
            cursorQuery.close();
            e09VarA.release();
            return arrayList;
        } catch (Throwable th) {
            cursorQuery.close();
            e09VarA.release();
            throw th;
        }
    }

    public File m(Context context) {
        ((b4a) this.b).getClass();
        return new File(context.getDir("lib", 0), System.mapLibraryName("mmkv"));
    }

    public Object n(Class cls) {
        Object objF;
        synchronized (f) {
            try {
                objF = ((HashMap) this.b).get(cls);
                if (objF == null) {
                    objF = f(cls, new HashSet());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return objF;
    }

    public void r() {
        ((TypedArray) this.b).recycle();
    }

    public void s(y90 y90Var, int i2, boolean z) {
        p90 p90Var = (p90) this.c;
        Context context = (Context) this.d;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName(C.UTF8_NAME)));
        adler32.update(y90Var.a.getBytes(Charset.forName(C.UTF8_NAME)));
        adler32.update(ByteBuffer.allocate(4).putInt(w68.a(y90Var.c)).array());
        byte[] bArr = y90Var.b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z) {
            for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
                int i3 = jobInfo.getExtras().getInt("attemptNumber");
                if (jobInfo.getId() == value) {
                    if (i3 < i2) {
                        break;
                    }
                    r32.g(y90Var, "JobInfoScheduler", "Upload for context %s is already scheduled. Returning...");
                    return;
                }
            }
        }
        SQLiteDatabase sQLiteDatabaseD = ((m29) this.b).d();
        String str = y90Var.a;
        Priority priority = y90Var.c;
        Cursor cursorRawQuery = sQLiteDatabaseD.rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(w68.a(priority))});
        try {
            Cursor cursor = cursorRawQuery;
            Long lValueOf = cursor.moveToNext() ? Long.valueOf(cursor.getLong(0)) : 0L;
            cursorRawQuery.close();
            long jLongValue = lValueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(p90Var.a(priority, jLongValue, i2));
            Set set = ((q90) p90Var.b.get(priority)).c;
            if (set.contains(SchedulerConfig$Flag.NETWORK_UNMETERED)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(SchedulerConfig$Flag.DEVICE_CHARGING)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(SchedulerConfig$Flag.DEVICE_IDLE)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i2);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, w68.a(priority));
            byte[] bArr2 = y90Var.b;
            if (bArr2 != null) {
                persistableBundle.putString(HandleInvocationsFromAdViewer.KEY_EXTRAS, Base64.encodeToString(bArr2, 0));
            }
            builder.setExtras(persistableBundle);
            Object[] objArr = {y90Var, Integer.valueOf(value), Long.valueOf(p90Var.a(priority, jLongValue, i2)), lValueOf, Integer.valueOf(i2)};
            if (Log.isLoggable(r32.w("JobInfoScheduler"), 3)) {
                String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr);
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    public void t(String str) {
        if (str != null) {
            this.b = str;
        } else {
            j2b.o("Null backendName");
        }
    }

    public /* synthetic */ jw(Context context, Object obj, Object obj2, int i2) {
        this.a = i2;
        this.d = context;
        this.b = obj;
        this.c = obj2;
    }

    public /* synthetic */ jw(Object obj, int i2, Object obj2, Object obj3) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public jw(WorkDatabase_Impl workDatabase_Impl) {
        this.a = 12;
        this.b = workDatabase_Impl;
        this.c = new df2(workDatabase_Impl, 2);
        this.d = new mvb(workDatabase_Impl, 0);
    }

    public /* synthetic */ jw(int i2) {
        this.a = i2;
    }

    public jw(aa4 aa4Var) {
        this.a = 3;
        this.c = new Object();
        this.b = aa4Var;
    }

    public jw(em3 em3Var) {
        this.a = 1;
        this.c = null;
        this.d = null;
        this.b = em3Var;
    }

    public jw(Context context, TypedArray typedArray) {
        this.a = 10;
        this.d = context;
        this.b = typedArray;
    }

    public jw(Context context) {
        this.a = 0;
        this.d = context.getApplicationContext();
        this.c = new HashSet();
        this.b = new HashMap();
    }
}
