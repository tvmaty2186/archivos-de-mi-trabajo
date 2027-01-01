package defpackage;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import com.google.android.gms.common.api.internal.BackgroundDetector;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Base64Utils;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.common.util.ProcessUtils;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.InvalidRegistrarException;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.concurrent.UiExecutor;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class go3 {
    public static final Object k = new Object();
    public static final uy l = new uy(0);
    public final Context a;
    public final String b;
    public final vo3 c;
    public final wk1 d;
    public final pp5 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final tb8 f2875h;
    public final AtomicBoolean e = new AtomicBoolean(false);
    public final AtomicBoolean f = new AtomicBoolean();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArrayList f2876i = new CopyOnWriteArrayList();
    public final CopyOnWriteArrayList j = new CopyOnWriteArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v32, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.util.ArrayList] */
    public go3(Context context, String str, vo3 vo3Var) {
        ?? arrayList;
        int i2 = 0;
        this.a = (Context) Preconditions.checkNotNull(context);
        this.b = Preconditions.checkNotEmpty(str);
        this.c = (vo3) Preconditions.checkNotNull(vo3Var);
        r90 r90Var = FirebaseInitProvider.a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList arrayList2 = new ArrayList();
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) ComponentDiscoveryService.class), 128);
                if (serviceInfo == null) {
                    Objects.toString(ComponentDiscoveryService.class);
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (bundle == null) {
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            for (String str2 : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str2)) && str2.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str2.substring(31));
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new qk1((String) it.next(), i2));
        }
        Trace.endSection();
        Trace.beginSection("Runtime");
        UiExecutor uiExecutor = UiExecutor.INSTANCE;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        arrayList3.addAll(arrayList2);
        int i3 = 1;
        arrayList3.add(new qk1(new FirebaseCommonRegistrar(), i3));
        arrayList3.add(new qk1(new ExecutorsRegistrar(), i3));
        arrayList4.add(bk1.c(context, Context.class, new Class[0]));
        arrayList4.add(bk1.c(this, go3.class, new Class[0]));
        arrayList4.add(bk1.c(vo3Var, vo3.class, new Class[0]));
        fi4 fi4Var = new fi4(16);
        if (yxa.a(context) && FirebaseInitProvider.b.get()) {
            arrayList4.add(bk1.c(r90Var, r90.class, new Class[0]));
        }
        wk1 wk1Var = new wk1();
        wk1Var.a = new HashMap();
        wk1Var.b = new HashMap();
        wk1Var.c = new HashMap();
        wk1Var.d = new HashSet();
        wk1Var.f = new AtomicReference();
        yb3 yb3Var = new yb3(uiExecutor);
        wk1Var.e = yb3Var;
        wk1Var.g = fi4Var;
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(bk1.c(yb3Var, yb3.class, a1a.class, gc8.class));
        arrayList5.add(bk1.c(wk1Var, wk1.class, new Class[0]));
        int size = arrayList4.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList4.get(i4);
            i4++;
            bk1 bk1Var = (bk1) obj;
            if (bk1Var != null) {
                arrayList5.add(bk1Var);
            }
        }
        ArrayList arrayList6 = new ArrayList();
        int size2 = arrayList3.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList3.get(i5);
            i5++;
            arrayList6.add(obj2);
        }
        ArrayList arrayList7 = new ArrayList();
        synchronized (wk1Var) {
            Iterator it2 = arrayList6.iterator();
            while (it2.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((tb8) it2.next()).get();
                    if (componentRegistrar != null) {
                        arrayList5.addAll(((fi4) wk1Var.g).w(componentRegistrar));
                        it2.remove();
                    }
                } catch (InvalidRegistrarException unused2) {
                    it2.remove();
                }
            }
            Iterator it3 = arrayList5.iterator();
            while (it3.hasNext()) {
                for (Object obj3 : ((bk1) it3.next()).b.toArray()) {
                    if (obj3.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                        if (((HashSet) wk1Var.d).contains(obj3.toString())) {
                            it3.remove();
                            break;
                        }
                        ((HashSet) wk1Var.d).add(obj3.toString());
                    }
                }
            }
            if (((HashMap) wk1Var.a).isEmpty()) {
                r32.h(arrayList5);
            } else {
                ArrayList arrayList8 = new ArrayList(((HashMap) wk1Var.a).keySet());
                arrayList8.addAll(arrayList5);
                r32.h(arrayList8);
            }
            int size3 = arrayList5.size();
            int i6 = 0;
            while (i6 < size3) {
                Object obj4 = arrayList5.get(i6);
                i6++;
                bk1 bk1Var2 = (bk1) obj4;
                ((HashMap) wk1Var.a).put(bk1Var2, new pp5(new vk1(0, wk1Var, bk1Var2)));
            }
            arrayList7.addAll(wk1Var.k(arrayList5));
            arrayList7.addAll(wk1Var.l());
            wk1Var.j();
        }
        int size4 = arrayList7.size();
        while (i2 < size4) {
            Object obj5 = arrayList7.get(i2);
            i2++;
            ((Runnable) obj5).run();
        }
        Boolean bool = (Boolean) ((AtomicReference) wk1Var.f).get();
        if (bool != null) {
            wk1Var.i((HashMap) wk1Var.a, bool.booleanValue());
        }
        this.d = wk1Var;
        Trace.endSection();
        this.g = new pp5(new vk1(2, this, context));
        this.f2875h = wk1Var.d(i82.class);
        co3 co3Var = new co3(this);
        a();
        if (this.e.get() && BackgroundDetector.getInstance().isInBackground()) {
            co3Var.a(true);
        }
        this.f2876i.add(co3Var);
        Trace.endSection();
    }

    public static go3 c() {
        go3 go3Var;
        synchronized (k) {
            try {
                go3Var = (go3) l.get("[DEFAULT]");
                if (go3Var == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + ProcessUtils.getMyProcessName() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                ((i82) go3Var.f2875h.get()).b();
            } catch (Throwable th) {
                throw th;
            }
        }
        return go3Var;
    }

    public static go3 f(Context context, vo3 vo3Var) {
        go3 go3Var;
        AtomicReference atomicReference = eo3.a;
        if (PlatformVersion.isAtLeastIceCreamSandwich() && (context.getApplicationContext() instanceof Application)) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = eo3.a;
            if (atomicReference2.get() == null) {
                eo3 eo3Var = new eo3();
                if (do3.w(atomicReference2, eo3Var)) {
                    BackgroundDetector.initialize(application);
                    BackgroundDetector.getInstance().addListener(eo3Var);
                }
            }
        }
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (k) {
            uy uyVar = l;
            Preconditions.checkState(!uyVar.containsKey("[DEFAULT]"), "FirebaseApp name [DEFAULT] already exists!");
            Preconditions.checkNotNull(context, "Application context cannot be null.");
            go3Var = new go3(context, "[DEFAULT]", vo3Var);
            uyVar.put("[DEFAULT]", go3Var);
        }
        go3Var.e();
        return go3Var;
    }

    public final void a() {
        Preconditions.checkState(!this.f.get(), "FirebaseApp was deleted");
    }

    public final Object b(Class cls) {
        a();
        return this.d.a(cls);
    }

    public final String d() {
        StringBuilder sb = new StringBuilder();
        a();
        sb.append(Base64Utils.encodeUrlSafeNoPadding(this.b.getBytes(Charset.defaultCharset())));
        sb.append(Marker.ANY_NON_NULL_MARKER);
        a();
        sb.append(Base64Utils.encodeUrlSafeNoPadding(this.c.b.getBytes(Charset.defaultCharset())));
        return sb.toString();
    }

    public final void e() {
        HashMap map;
        if (!yxa.a(this.a)) {
            StringBuilder sb = new StringBuilder("Device in Direct Boot Mode: postponing initialization of Firebase APIs for app ");
            a();
            sb.append(this.b);
            Log.i("FirebaseApp", sb.toString());
            fo3.a(this.a);
            return;
        }
        StringBuilder sb2 = new StringBuilder("Device unlocked: initializing all Firebase APIs for app ");
        a();
        sb2.append(this.b);
        Log.i("FirebaseApp", sb2.toString());
        wk1 wk1Var = this.d;
        a();
        boolean zEquals = "[DEFAULT]".equals(this.b);
        if (yz0.u((AtomicReference) wk1Var.f, Boolean.valueOf(zEquals))) {
            synchronized (wk1Var) {
                map = new HashMap((HashMap) wk1Var.a);
            }
            wk1Var.i(map, zEquals);
        }
        ((i82) this.f2875h.get()).b();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof go3)) {
            return false;
        }
        go3 go3Var = (go3) obj;
        go3Var.a();
        return this.b.equals(go3Var.b);
    }

    public final boolean g() {
        boolean z;
        a();
        c12 c12Var = (c12) this.g.get();
        synchronized (c12Var) {
            z = c12Var.b;
        }
        return z;
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return com.google.android.gms.common.internal.Objects.toStringHelper(this).add("name", this.b).add("options", this.c).toString();
    }
}
