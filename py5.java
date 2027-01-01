package defpackage;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.database.Cursor;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import androidx.work.impl.WorkDatabase_Impl;
import com.google.android.datatransport.cct.CctBackendFactory;
import com.google.android.datatransport.runtime.backends.TransportBackendDiscovery;
import com.google.android.gms.cloudmessaging.zzd;
import com.google.firebase.installations.local.PersistedInstallation$RegistrationStatus;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.tapjoy.TJAdUnitConstants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import javax.inject.Provider;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class py5 implements cf2, tj3, ut9, q48, x2a, xub, zzb {
    public static final fi4 d = new fi4(23);
    public static volatile Application e;
    public final /* synthetic */ int a;
    public Object b;
    public Object c;

    public py5(int i2) {
        this.a = i2;
        switch (i2) {
            case 19:
                this.b = new Object();
                this.c = new ArrayList();
                break;
            case 20:
            default:
                this.b = new AtomicInteger();
                this.c = new AtomicInteger();
                break;
            case 21:
                this.b = new AtomicLong();
                this.c = new AtomicReference(null);
                break;
        }
    }

    public static void b(Activity activity) {
        cp3 cp3Var;
        py5 py5Var = fg0.a;
        WeakReference weakReference = (WeakReference) py5Var.b;
        if (weakReference != null) {
            if (weakReference.get() == activity) {
                return;
            } else {
                ((WeakReference) py5Var.b).clear();
            }
        }
        boolean z = ((WeakReference) py5Var.b) == null;
        py5Var.b = new WeakReference(activity);
        if (!z || (cp3Var = (cp3) py5Var.c) == null) {
            return;
        }
        cp3Var.setValue(Boolean.TRUE);
        ((cp3) py5Var.c).b();
        py5Var.c = null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0040 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static py5 c(Context context) {
        FileChannel channel;
        FileLock fileLockLock;
        try {
            channel = new RandomAccessFile(new File(context.getFilesDir(), "generatefid.lock"), "rw").getChannel();
            try {
                fileLockLock = channel.lock();
                try {
                    return new py5(5, channel, fileLockLock);
                } catch (IOException e2) {
                    e = e2;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
                    if (fileLockLock != null) {
                        try {
                            fileLockLock.release();
                        } catch (IOException unused) {
                        }
                    }
                    if (channel != null) {
                        try {
                            channel.close();
                        } catch (IOException unused2) {
                        }
                    }
                    return null;
                } catch (Error e3) {
                    e = e3;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    if (channel != null) {
                        channel.close();
                    }
                    return null;
                } catch (OverlappingFileLockException e4) {
                    e = e4;
                    Log.e("CrossProcessLock", "encountered error while creating and acquiring the lock, ignoring", e);
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    if (channel != null) {
                        channel.close();
                    }
                    return null;
                }
            } catch (IOException | Error | OverlappingFileLockException e5) {
                e = e5;
                fileLockLock = null;
            }
        } catch (IOException | Error | OverlappingFileLockException e6) {
            e = e6;
            channel = null;
            fileLockLock = null;
        }
    }

    public py5 A() {
        if (((py5) this.c) == null) {
            this.c = new py5(this);
        }
        return (py5) this.c;
    }

    public void B(m90 m90Var) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", m90Var.a);
            jSONObject.put("Status", m90Var.b.ordinal());
            jSONObject.put("AuthToken", m90Var.c);
            jSONObject.put("RefreshToken", m90Var.d);
            jSONObject.put("TokenCreationEpochInSecs", m90Var.f);
            jSONObject.put("ExpiresInSecs", m90Var.e);
            jSONObject.put("FisError", m90Var.g);
            go3 go3Var = (go3) this.c;
            go3Var.a();
            File fileCreateTempFile = File.createTempFile("PersistedInstallation", "tmp", go3Var.a.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes(C.UTF8_NAME));
            fileOutputStream.close();
            if (fileCreateTempFile.renameTo(x())) {
            } else {
                throw new IOException("unable to rename the tmpfile to PersistedInstallation");
            }
        } catch (IOException | JSONException unused) {
        }
    }

    public void C(p48 p48Var) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.b;
        workDatabase_Impl.assertNotSuspendingTransaction();
        workDatabase_Impl.beginTransaction();
        try {
            ((r48) this.c).e(p48Var);
            workDatabase_Impl.setTransactionSuccessful();
        } finally {
            workDatabase_Impl.endTransaction();
        }
    }

    public void D(int i2, Bundle bundle) {
        Locale locale = Locale.US;
        bundle.toString();
        String string = bundle.getString("name");
        if (string != null) {
            Bundle bundle2 = bundle.getBundle(TJAdUnitConstants.String.BEACON_PARAMS);
            if (bundle2 == null) {
                bundle2 = new Bundle();
            }
            zj zjVar = "clx".equals(bundle2.getString("_o")) ? (jw) this.b : (aa4) this.c;
            if (zjVar == null) {
                return;
            }
            zjVar.a(bundle2, string);
        }
    }

    public void E(qu9 qu9Var) {
        synchronized (this.b) {
            ((ArrayList) this.c).add(qu9Var);
        }
    }

    public boolean F(boolean z, ib ibVar) {
        AtomicReference atomicReference = (AtomicReference) this.c;
        long jIncrementAndGet = z ? ((AtomicLong) this.b).incrementAndGet() : 0L;
        boolean zBooleanValue = ((Boolean) ibVar.invoke()).booleanValue();
        if (z) {
            ikb ikbVar = new ikb(jIncrementAndGet, zBooleanValue);
            ikb ikbVar2 = (ikb) atomicReference.get();
            while (true) {
                if (ikbVar2 != null && ikbVar2.a > jIncrementAndGet) {
                    return ikbVar2.b;
                }
                if (!dv9.B(atomicReference, ikbVar2, ikbVar)) {
                    ikbVar2 = (ikb) atomicReference.get();
                }
            }
        }
        return zBooleanValue;
    }

    public m90 G() {
        JSONObject jSONObject;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[16384];
        try {
            FileInputStream fileInputStream = new FileInputStream(x());
            while (true) {
                try {
                    int i2 = fileInputStream.read(bArr, 0, 16384);
                    if (i2 < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, i2);
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            jSONObject = new JSONObject(byteArrayOutputStream.toString());
            fileInputStream.close();
        } catch (IOException | JSONException unused) {
            jSONObject = new JSONObject();
        }
        String strOptString = jSONObject.optString("Fid", null);
        PersistedInstallation$RegistrationStatus persistedInstallation$RegistrationStatus = PersistedInstallation$RegistrationStatus.ATTEMPT_MIGRATION;
        int iOptInt = jSONObject.optInt("Status", persistedInstallation$RegistrationStatus.ordinal());
        String strOptString2 = jSONObject.optString("AuthToken", null);
        String strOptString3 = jSONObject.optString("RefreshToken", null);
        long jOptLong = jSONObject.optLong("TokenCreationEpochInSecs", 0L);
        long jOptLong2 = jSONObject.optLong("ExpiresInSecs", 0L);
        String strOptString4 = jSONObject.optString("FisError", null);
        int i3 = m90.f3624h;
        wk1 wk1Var = new wk1();
        wk1Var.f = 0L;
        wk1Var.m(persistedInstallation$RegistrationStatus);
        wk1Var.e = 0L;
        wk1Var.a = strOptString;
        wk1Var.m(PersistedInstallation$RegistrationStatus.values()[iOptInt]);
        wk1Var.c = strOptString2;
        wk1Var.d = strOptString3;
        wk1Var.f = Long.valueOf(jOptLong);
        wk1Var.e = Long.valueOf(jOptLong2);
        wk1Var.g = strOptString4;
        return wk1Var.h();
    }

    public void H() {
        try {
            ((FileLock) this.c).release();
            ((FileChannel) this.b).close();
        } catch (IOException e2) {
            Log.e("CrossProcessLock", "encountered error while releasing, ignoring", e2);
        }
    }

    public mu9 I(tub tubVar) {
        mu9 mu9Var;
        synchronized (this.c) {
            mu9Var = (mu9) ((vz8) this.b).a.remove(tubVar);
        }
        return mu9Var;
    }

    public List J(String str) {
        List listB;
        str.getClass();
        synchronized (this.c) {
            listB = ((vz8) this.b).b(str);
        }
        return listB;
    }

    public void K(mu9 mu9Var, rl7 rl7Var) {
        mu9Var.getClass();
        ((e8a) this.c).a(new shb(this, 1, mu9Var, rl7Var));
    }

    public void L(mu9 mu9Var, int i2) {
        mu9Var.getClass();
        ((e8a) this.c).a(new yq0((w78) this.b, mu9Var, false, i2));
    }

    public mu9 M(tub tubVar) {
        mu9 mu9VarC;
        synchronized (this.c) {
            mu9VarC = ((vz8) this.b).c(tubVar);
        }
        return mu9VarC;
    }

    @Override // defpackage.i1c
    public Object a() {
        return new qzb(((xz1) this.b).a, (s6c) ((xzb) this.c).a(), new b4a());
    }

    @Override // defpackage.x2a
    public String d() {
        return (String) this.b;
    }

    public boolean e(tub tubVar) {
        boolean zContainsKey;
        synchronized (this.c) {
            zContainsKey = ((vz8) this.b).a.containsKey(tubVar);
        }
        return zContainsKey;
    }

    public void f() {
        String str = (String) this.c;
        try {
            em3 em3Var = (em3) this.b;
            em3Var.getClass();
            new File((File) em3Var.c, str).createNewFile();
        } catch (IOException e2) {
            Log.e("FirebaseCrashlytics", "Error creating marker: ".concat(str), e2);
        }
    }

    public void g(Fragment fragment, boolean z) {
        fragment.getClass();
        Fragment fragment2 = ((w) this.b).y;
        if (fragment2 != null) {
            w parentFragmentManager = fragment2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.o.g(fragment, true);
        }
        for (i04 i04Var : (CopyOnWriteArrayList) this.c) {
            if (!z || i04Var.b) {
                i04Var.a.getClass();
            }
        }
    }

    @Override // javax.inject.Provider
    public Object get() {
        switch (this.a) {
            case 11:
                return new wj6((Context) ((aa4) this.b).b, (jw) ((aa4) this.c).get());
            default:
                a4a a4aVar = new a4a(6);
                b4a b4aVar = new b4a();
                Object obj = ((Provider) this.b).get();
                Provider provider = (Provider) this.c;
                return new m29(a4aVar, b4aVar, x80.f, (r69) obj, provider);
        }
    }

    @Override // defpackage.x2a
    public void h(w2a w2aVar) {
        abc.l(w2aVar, (Object[]) this.c);
    }

    public void i(Fragment fragment, boolean z) {
        fragment.getClass();
        w wVar = (w) this.b;
        FragmentActivity fragmentActivity = wVar.w.b;
        Fragment fragment2 = wVar.y;
        if (fragment2 != null) {
            w parentFragmentManager = fragment2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.o.i(fragment, true);
        }
        for (i04 i04Var : (CopyOnWriteArrayList) this.c) {
            if (!z || i04Var.b) {
                i04Var.a.getClass();
            }
        }
    }

    public void j(Fragment fragment, boolean z) {
        fragment.getClass();
        Fragment fragment2 = ((w) this.b).y;
        if (fragment2 != null) {
            w parentFragmentManager = fragment2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.o.j(fragment, true);
        }
        for (i04 i04Var : (CopyOnWriteArrayList) this.c) {
            if (!z || i04Var.b) {
                i04Var.a.getClass();
            }
        }
    }

    public void k(Fragment fragment, boolean z) {
        fragment.getClass();
        Fragment fragment2 = ((w) this.b).y;
        if (fragment2 != null) {
            w parentFragmentManager = fragment2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.o.k(fragment, true);
        }
        for (i04 i04Var : (CopyOnWriteArrayList) this.c) {
            if (!z || i04Var.b) {
                i04Var.a.getClass();
            }
        }
    }

    public void l(Fragment fragment, boolean z) {
        fragment.getClass();
        Fragment fragment2 = ((w) this.b).y;
        if (fragment2 != null) {
            w parentFragmentManager = fragment2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.o.l(fragment, true);
        }
        for (i04 i04Var : (CopyOnWriteArrayList) this.c) {
            if (!z || i04Var.b) {
                i04Var.a.getClass();
            }
        }
    }

    public void m(Fragment fragment, boolean z) {
        fragment.getClass();
        w wVar = (w) this.b;
        Fragment fragment2 = wVar.y;
        if (fragment2 != null) {
            w parentFragmentManager = fragment2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.o.m(fragment, true);
        }
        for (i04 i04Var : (CopyOnWriteArrayList) this.c) {
            if (!z || i04Var.b) {
                i04Var.a.a(wVar, fragment);
            }
        }
    }

    public void n(Fragment fragment, boolean z) {
        fragment.getClass();
        w wVar = (w) this.b;
        FragmentActivity fragmentActivity = wVar.w.b;
        Fragment fragment2 = wVar.y;
        if (fragment2 != null) {
            w parentFragmentManager = fragment2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.o.n(fragment, true);
        }
        for (i04 i04Var : (CopyOnWriteArrayList) this.c) {
            if (!z || i04Var.b) {
                i04Var.a.getClass();
            }
        }
    }

    public void o(Fragment fragment, boolean z) {
        fragment.getClass();
        Fragment fragment2 = ((w) this.b).y;
        if (fragment2 != null) {
            w parentFragmentManager = fragment2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.o.o(fragment, true);
        }
        for (i04 i04Var : (CopyOnWriteArrayList) this.c) {
            if (!z || i04Var.b) {
                i04Var.a.getClass();
            }
        }
    }

    @Override // defpackage.ut9
    public StackTraceElement[] p(StackTraceElement[] stackTraceElementArr) {
        if (stackTraceElementArr.length <= 1024) {
            return stackTraceElementArr;
        }
        ut9[] ut9VarArr = (ut9[]) this.b;
        StackTraceElement[] stackTraceElementArrP = stackTraceElementArr;
        for (int i2 = 0; i2 < 1; i2++) {
            ut9 ut9Var = ut9VarArr[i2];
            if (stackTraceElementArrP.length <= 1024) {
                break;
            }
            stackTraceElementArrP = ut9Var.p(stackTraceElementArr);
        }
        return stackTraceElementArrP.length > 1024 ? ((fi4) this.c).p(stackTraceElementArrP) : stackTraceElementArrP;
    }

    public void q(Fragment fragment, boolean z) {
        fragment.getClass();
        w wVar = (w) this.b;
        Fragment fragment2 = wVar.y;
        if (fragment2 != null) {
            w parentFragmentManager = fragment2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.o.q(fragment, true);
        }
        for (i04 i04Var : (CopyOnWriteArrayList) this.c) {
            if (!z || i04Var.b) {
                i04Var.a.b(wVar, fragment);
            }
        }
    }

    public void r(Fragment fragment, Bundle bundle, boolean z) {
        fragment.getClass();
        Fragment fragment2 = ((w) this.b).y;
        if (fragment2 != null) {
            w parentFragmentManager = fragment2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.o.r(fragment, bundle, true);
        }
        for (i04 i04Var : (CopyOnWriteArrayList) this.c) {
            if (!z || i04Var.b) {
                i04Var.a.getClass();
            }
        }
    }

    public void s(Fragment fragment, boolean z) {
        fragment.getClass();
        w wVar = (w) this.b;
        Fragment fragment2 = wVar.y;
        if (fragment2 != null) {
            w parentFragmentManager = fragment2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.o.s(fragment, true);
        }
        for (i04 i04Var : (CopyOnWriteArrayList) this.c) {
            if (!z || i04Var.b) {
                i04Var.a.c(wVar, fragment);
            }
        }
    }

    public void t(Fragment fragment, boolean z) {
        fragment.getClass();
        Fragment fragment2 = ((w) this.b).y;
        if (fragment2 != null) {
            w parentFragmentManager = fragment2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.o.t(fragment, true);
        }
        for (i04 i04Var : (CopyOnWriteArrayList) this.c) {
            if (!z || i04Var.b) {
                i04Var.a.getClass();
            }
        }
    }

    public void u(Fragment fragment, View view, Bundle bundle, boolean z) {
        fragment.getClass();
        view.getClass();
        w wVar = (w) this.b;
        Fragment fragment2 = wVar.y;
        if (fragment2 != null) {
            w parentFragmentManager = fragment2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.o.u(fragment, view, bundle, true);
        }
        for (i04 i04Var : (CopyOnWriteArrayList) this.c) {
            if (!z || i04Var.b) {
                i04Var.a.d(wVar, fragment, view);
            }
        }
    }

    public void v(Fragment fragment, boolean z) {
        fragment.getClass();
        w wVar = (w) this.b;
        Fragment fragment2 = wVar.y;
        if (fragment2 != null) {
            w parentFragmentManager = fragment2.getParentFragmentManager();
            parentFragmentManager.getClass();
            parentFragmentManager.o.v(fragment, true);
        }
        for (i04 i04Var : (CopyOnWriteArrayList) this.c) {
            if (!z || i04Var.b) {
                i04Var.a.e(wVar, fragment);
            }
        }
    }

    public CctBackendFactory w(String str) {
        Bundle bundle;
        Map map;
        ServiceInfo serviceInfo;
        if (((Map) this.c) == null) {
            Context context = (Context) this.b;
            try {
                PackageManager packageManager = context.getPackageManager();
                bundle = (packageManager == null || (serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) TransportBackendDiscovery.class), 128)) == null) ? null : serviceInfo.metaData;
            } catch (PackageManager.NameNotFoundException unused) {
            }
            if (bundle == null) {
                map = Collections.EMPTY_MAP;
            } else {
                HashMap map2 = new HashMap();
                for (String str2 : bundle.keySet()) {
                    Object obj = bundle.get(str2);
                    if ((obj instanceof String) && str2.startsWith("backend:")) {
                        for (String str3 : ((String) obj).split(",", -1)) {
                            String strTrim = str3.trim();
                            if (!strTrim.isEmpty()) {
                                map2.put(strTrim, str2.substring(8));
                            }
                        }
                    }
                }
                map = map2;
            }
            this.c = map;
        }
        String str4 = (String) ((Map) this.c).get(str);
        if (str4 == null) {
            return null;
        }
        try {
            return (CctBackendFactory) Class.forName(str4).asSubclass(CctBackendFactory.class).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException unused2) {
            StringBuilder sb = new StringBuilder("Class ");
            sb.append(str4);
            sb.append(" is not found.");
            return null;
        } catch (IllegalAccessException unused3) {
            StringBuilder sb2 = new StringBuilder("Could not instantiate ");
            sb2.append(str4);
            sb2.append(".");
            return null;
        } catch (InstantiationException unused4) {
            StringBuilder sb3 = new StringBuilder("Could not instantiate ");
            sb3.append(str4);
            sb3.append(".");
            return null;
        } catch (NoSuchMethodException unused5) {
            "Could not instantiate ".concat(str4);
            return null;
        } catch (InvocationTargetException unused6) {
            "Could not instantiate ".concat(str4);
            return null;
        }
    }

    public File x() {
        if (((File) this.b) == null) {
            synchronized (this) {
                try {
                    if (((File) this.b) == null) {
                        go3 go3Var = (go3) this.c;
                        go3Var.a();
                        this.b = new File(go3Var.a.getFilesDir(), "PersistedInstallation." + ((go3) this.c).d() + ".json");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return (File) this.b;
    }

    public ArrayList y(String str) {
        e09 e09VarA = e09.a(1, "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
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

    public Long z(String str) {
        e09 e09VarA = e09.a(1, "SELECT long_value FROM Preference where `key`=?");
        e09VarA.t(1, str);
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.b;
        workDatabase_Impl.assertNotSuspendingTransaction();
        Long lValueOf = null;
        Cursor cursorQuery = workDatabase_Impl.query(e09VarA, (CancellationSignal) null);
        try {
            if (cursorQuery.moveToFirst() && !cursorQuery.isNull(0)) {
                lValueOf = Long.valueOf(cursorQuery.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorQuery.close();
            e09VarA.release();
        }
    }

    public /* synthetic */ py5(int i2, boolean z) {
        this.a = i2;
    }

    public py5(xz1 xz1Var, xzb xzbVar, a4a a4aVar) {
        this.a = 24;
        this.b = xz1Var;
        this.c = xzbVar;
    }

    public /* synthetic */ py5(Context context, int i2) {
        this.a = i2;
        this.b = context;
        this.c = null;
    }

    public py5(IBinder iBinder) throws RemoteException {
        this.a = 25;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if (Objects.equals(interfaceDescriptor, "android.os.IMessenger")) {
            this.b = new Messenger(iBinder);
            this.c = null;
        } else if (Objects.equals(interfaceDescriptor, "com.google.android.gms.iid.IMessengerCompat")) {
            this.c = new zzd(iBinder);
            this.b = null;
        } else {
            "Invalid interface descriptor: ".concat(String.valueOf(interfaceDescriptor));
            x7c.u();
            throw null;
        }
    }

    public /* synthetic */ py5(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    public py5(w wVar) {
        this.a = 9;
        this.b = wVar;
        this.c = new CopyOnWriteArrayList();
    }

    public py5(WorkDatabase_Impl workDatabase_Impl, int i2) {
        this.a = i2;
        int i3 = 0;
        switch (i2) {
            case 15:
                this.b = workDatabase_Impl;
                this.c = new r48(workDatabase_Impl, i3);
                break;
            case 23:
                this.b = workDatabase_Impl;
                this.c = new df2(workDatabase_Impl, 1);
                break;
            default:
                this.b = workDatabase_Impl;
                this.c = new df2(workDatabase_Impl, i3);
                break;
        }
    }

    public py5(String str, Object[] objArr) {
        this.a = 18;
        str.getClass();
        this.b = str;
        this.c = objArr;
    }

    public py5(ut9[] ut9VarArr) {
        this.a = 12;
        this.b = ut9VarArr;
        this.c = new fi4(24);
    }

    public py5(em3 em3Var) {
        this.a = 0;
        this.b = em3Var;
        this.c = d;
    }

    public py5(String str, em3 em3Var) {
        this.a = 4;
        this.c = str;
        this.b = em3Var;
    }

    public py5(ExecutorService executorService) {
        this.a = 16;
        this.c = new uy(0);
        this.b = executorService;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public py5(em3 em3Var, String str) {
        this(em3Var);
        this.a = 0;
        fi4 fi4Var = d;
        fi4Var.l();
        this.c = fi4Var;
        if (str == null) {
            return;
        }
        this.c = new ce8(em3Var.f(str, "userlog"));
    }

    public py5(w78 w78Var, e8a e8aVar) {
        this.a = 22;
        w78Var.getClass();
        e8aVar.getClass();
        this.b = w78Var;
        this.c = e8aVar;
    }

    public py5(go3 go3Var) {
        this.a = 14;
        this.c = go3Var;
    }

    public py5(vz8 vz8Var) {
        this.a = 20;
        this.b = vz8Var;
        this.c = new Object();
    }

    public py5(py5 py5Var) {
        this.a = 7;
        Context context = (Context) py5Var.b;
        int iU = ki1.u(context, "com.google.firebase.crashlytics.unity_version", "string");
        if (iU != 0) {
            this.b = "Unity";
            this.c = context.getResources().getString(iU);
            return;
        }
        if (context.getAssets() != null) {
            try {
                InputStream inputStreamOpen = context.getAssets().open("flutter_assets/NOTICES.Z");
                if (inputStreamOpen != null) {
                    inputStreamOpen.close();
                }
                this.b = "Flutter";
                this.c = null;
                return;
            } catch (IOException unused) {
            }
        }
        this.b = null;
        this.c = null;
    }
}
