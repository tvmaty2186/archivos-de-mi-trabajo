package com.bumptech.glide;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.FragmentManager;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.bumptech.glide.integration.okhttp3.OkHttpGlideModule;
import com.bumptech.glide.load.engine.c;
import com.bumptech.glide.manager.SupportRequestManagerFragment;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.tapjoy.TJAdUnitConstants;
import defpackage.a36;
import defpackage.ab6;
import defpackage.b36;
import defpackage.b94;
import defpackage.ch6;
import defpackage.ds8;
import defpackage.e61;
import defpackage.e94;
import defpackage.g34;
import defpackage.g36;
import defpackage.g94;
import defpackage.h20;
import defpackage.h36;
import defpackage.h94;
import defpackage.hya;
import defpackage.in7;
import defpackage.j2b;
import defpackage.k94;
import defpackage.kd7;
import defpackage.l2c;
import defpackage.l94;
import defpackage.m94;
import defpackage.mn0;
import defpackage.mv8;
import defpackage.nv8;
import defpackage.ov8;
import defpackage.pc0;
import defpackage.pv8;
import defpackage.uy;
import defpackage.v29;
import defpackage.v57;
import defpackage.x7c;
import defpackage.yzb;
import defpackage.zg0;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile a f717h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile boolean f718i;
    public final mn0 a;
    public final g36 b;
    public final h94 c;
    public final a36 d;
    public final pv8 e;
    public final h36 f;
    public final ArrayList g = new ArrayList();

    public a(Context context, c cVar, g36 g36Var, mn0 mn0Var, a36 a36Var, pv8 pv8Var, h36 h36Var, int i2, b94 b94Var, uy uyVar, List list, List list2, kd7 kd7Var, ab6 ab6Var) {
        MemoryCategory memoryCategory = MemoryCategory.LOW;
        this.a = mn0Var;
        this.d = a36Var;
        this.b = g36Var;
        this.e = pv8Var;
        this.f = h36Var;
        this.c = new h94(context, a36Var, new h20(this, list2, kd7Var), new v57(11), b94Var, uyVar, list, cVar, ab6Var, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r26v0, types: [com.bumptech.glide.GeneratedAppGlideModule, kd7] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public static void a(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        if (f718i) {
            j2b.h("You cannot call Glide.get() in registerComponents(), use the provided Glide instance instead");
            return;
        }
        f718i = true;
        g94 g94Var = new g94();
        Context applicationContext = context.getApplicationContext();
        ?? arrayList = Collections.EMPTY_LIST;
        if (generatedAppGlideModule == 0 || generatedAppGlideModule.N()) {
            arrayList = new ArrayList();
            try {
                ApplicationInfo applicationInfo = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128);
                if (applicationInfo.metaData != null) {
                    if (Log.isLoggable("ManifestParser", 2)) {
                        Objects.toString(applicationInfo.metaData);
                    }
                    for (String str : applicationInfo.metaData.keySet()) {
                        if ("GlideModule".equals(applicationInfo.metaData.get(str))) {
                            arrayList.add(yzb.B(str));
                        }
                    }
                }
            } catch (PackageManager.NameNotFoundException e) {
                x7c.o("Unable to find metadata to parse GlideModules", e);
                return;
            }
        }
        ?? r12 = arrayList;
        if (generatedAppGlideModule != 0 && !generatedAppGlideModule.O().isEmpty()) {
            HashSet hashSetO = generatedAppGlideModule.O();
            Iterator it = r12.iterator();
            while (it.hasNext()) {
                OkHttpGlideModule okHttpGlideModule = (OkHttpGlideModule) it.next();
                if (hashSetO.contains(okHttpGlideModule.getClass())) {
                    if (Log.isLoggable("Glide", 3)) {
                        okHttpGlideModule.toString();
                    }
                    it.remove();
                }
            }
        }
        if (Log.isLoggable("Glide", 3)) {
            Iterator it2 = r12.iterator();
            while (it2.hasNext()) {
                ((OkHttpGlideModule) it2.next()).getClass().toString();
            }
        }
        g94Var.n = generatedAppGlideModule != 0 ? generatedAppGlideModule.P() : null;
        Iterator it3 = r12.iterator();
        while (it3.hasNext()) {
            ((OkHttpGlideModule) it3.next()).getClass();
        }
        if (generatedAppGlideModule != 0) {
            generatedAppGlideModule.M(applicationContext, g94Var);
        }
        if (g94Var.g == null) {
            v29 v29Var = new v29(3);
            if (l94.b == 0) {
                l94.b = Math.min(4, Runtime.getRuntime().availableProcessors());
            }
            int i2 = l94.b;
            if (TextUtils.isEmpty("source")) {
                zg0.p("Name must be non-null and non-empty, but given: source");
                return;
            }
            g94Var.g = new l94(new ThreadPoolExecutor(i2, i2, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new k94(v29Var, "source", false)));
        }
        if (g94Var.f2842h == null) {
            v29 v29Var2 = new v29(3);
            if (TextUtils.isEmpty("disk-cache")) {
                zg0.p("Name must be non-null and non-empty, but given: disk-cache");
                return;
            }
            g94Var.f2842h = new l94(new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new k94(v29Var2, "disk-cache", true)));
        }
        if (g94Var.o == null) {
            if (l94.b == 0) {
                l94.b = Math.min(4, Runtime.getRuntime().availableProcessors());
            }
            int i3 = l94.b >= 4 ? 2 : 1;
            v29 v29Var3 = new v29(3);
            if (TextUtils.isEmpty(TJAdUnitConstants.String.SPLIT_VIEW_ANIMATION)) {
                zg0.p("Name must be non-null and non-empty, but given: animation");
                return;
            }
            g94Var.o = new l94(new ThreadPoolExecutor(i3, i3, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(), new k94(v29Var3, TJAdUnitConstants.String.SPLIT_VIEW_ANIMATION, true)));
        }
        if (g94Var.j == null) {
            ch6 ch6Var = new ch6(applicationContext);
            pc0 pc0Var = new pc0();
            Context context2 = ch6Var.a;
            float f = ch6Var.d;
            pc0Var.d = context2;
            ActivityManager activityManager = ch6Var.b;
            int i4 = activityManager.isLowRamDevice() ? 2097152 : 4194304;
            pc0Var.c = i4;
            int iRound = Math.round(activityManager.getMemoryClass() * ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES * (activityManager.isLowRamDevice() ? 0.33f : 0.4f));
            DisplayMetrics displayMetrics = (DisplayMetrics) ch6Var.c.a;
            float f2 = displayMetrics.widthPixels * displayMetrics.heightPixels * 4;
            int iRound2 = Math.round(f2 * f);
            int iRound3 = Math.round(f2 * 2.0f);
            int i5 = iRound - i4;
            if (iRound3 + iRound2 <= i5) {
                pc0Var.b = iRound3;
                pc0Var.a = iRound2;
            } else {
                float f3 = i5 / (f + 2.0f);
                pc0Var.b = Math.round(f3 * 2.0f);
                pc0Var.a = Math.round(f3 * f);
            }
            if (Log.isLoggable("MemorySizeCalculator", 3)) {
                Formatter.formatFileSize(context2, pc0Var.b);
                Formatter.formatFileSize(context2, pc0Var.a);
                Formatter.formatFileSize(context2, i4);
                Formatter.formatFileSize(context2, iRound);
                activityManager.getMemoryClass();
                activityManager.isLowRamDevice();
            }
            g94Var.j = pc0Var;
        }
        if (g94Var.k == null) {
            g94Var.k = new h36(7);
        }
        if (g94Var.d == null) {
            int i6 = g94Var.j.a;
            if (i6 > 0) {
                g94Var.d = new b36(i6);
            } else {
                g94Var.d = new ds8(5);
            }
        }
        if (g94Var.e == null) {
            g94Var.e = new a36(g94Var.j.c, 0);
        }
        if (g94Var.f == null) {
            g94Var.f = new g36(g94Var.j.b);
        }
        if (g94Var.f2843i == null) {
            g94Var.f2843i = new e61(applicationContext, "image_manager_disk_cache", 262144000L);
        }
        if (g94Var.c == null) {
            g94Var.c = new c(g94Var.f, g94Var.f2843i, g94Var.f2842h, g94Var.g, new l94(new ThreadPoolExecutor(0, Integer.MAX_VALUE, 10000L, TimeUnit.MILLISECONDS, new SynchronousQueue(), new k94(new v29(3), "source-unlimited", false))), g94Var.o);
        }
        List list = g94Var.p;
        if (list == null) {
            g94Var.p = Collections.EMPTY_LIST;
        } else {
            g94Var.p = Collections.unmodifiableList(list);
        }
        m94 m94Var = g94Var.b;
        m94Var.getClass();
        ab6 ab6Var = new ab6(m94Var);
        a aVar = new a(applicationContext, g94Var.c, g94Var.f, g94Var.d, g94Var.e, new pv8(g94Var.n, ab6Var), g94Var.k, g94Var.l, g94Var.m, g94Var.a, g94Var.p, r12, generatedAppGlideModule, ab6Var);
        applicationContext.registerComponentCallbacks(aVar);
        f717h = aVar;
        f718i = false;
    }

    public static a b(Context context) {
        if (f717h == null) {
            GeneratedAppGlideModule generatedAppGlideModule = null;
            try {
                generatedAppGlideModule = (GeneratedAppGlideModule) GeneratedAppGlideModuleImpl.class.getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext().getApplicationContext());
            } catch (ClassNotFoundException unused) {
            } catch (IllegalAccessException e) {
                l2c.q("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e);
                return null;
            } catch (InstantiationException e2) {
                l2c.q("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e2);
                return null;
            } catch (NoSuchMethodException e3) {
                l2c.q("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e3);
                return null;
            } catch (InvocationTargetException e4) {
                l2c.q("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e4);
                return null;
            }
            synchronized (a.class) {
                try {
                    if (f717h == null) {
                        a(context, generatedAppGlideModule);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f717h;
    }

    public static pv8 c(Context context) {
        in7.q(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return b(context).e;
    }

    public static mv8 d(Context context) {
        return c(context).e(context);
    }

    public static mv8 e(View view) {
        pv8 pv8VarC = c(view.getContext());
        g34 g34Var = pv8VarC.j;
        ov8 ov8Var = pv8VarC.e;
        if (hya.T()) {
            return pv8VarC.e(view.getContext().getApplicationContext());
        }
        in7.q(view.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity activityA = pv8.a(view.getContext());
        if (activityA == null) {
            return pv8VarC.e(view.getContext().getApplicationContext());
        }
        Fragment fragment = null;
        if (activityA instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) activityA;
            uy uyVar = pv8VarC.g;
            uyVar.clear();
            pv8.c(fragmentActivity.getSupportFragmentManager().c.f(), uyVar);
            View viewFindViewById = fragmentActivity.findViewById(R.id.content);
            while (!view.equals(viewFindViewById) && (fragment = (Fragment) uyVar.get(view)) == null && (view.getParent() instanceof View)) {
                view = (View) view.getParent();
            }
            uyVar.clear();
            if (fragment == null) {
                return pv8VarC.f(fragmentActivity);
            }
            in7.q(fragment.getContext(), "You cannot start a load on a fragment before it is attached or after it is destroyed");
            if (hya.T()) {
                return pv8VarC.e(fragment.getContext().getApplicationContext());
            }
            if (fragment.getActivity() != null) {
                fragment.getActivity();
                g34Var.getClass();
            }
            w childFragmentManager = fragment.getChildFragmentManager();
            Context context = fragment.getContext();
            if (((Map) pv8VarC.f.b).containsKey(e94.class)) {
                return pv8VarC.k.p(context, b(context.getApplicationContext()), fragment.getLifecycle(), childFragmentManager, fragment.isVisible());
            }
            boolean zIsVisible = fragment.isVisible();
            SupportRequestManagerFragment supportRequestManagerFragmentH = pv8VarC.h(childFragmentManager, fragment);
            mv8 mv8VarI = supportRequestManagerFragmentH.e;
            if (mv8VarI == null) {
                mv8VarI = ov8Var.i(b(context), supportRequestManagerFragmentH.a, supportRequestManagerFragmentH.b, context);
                if (zIsVisible) {
                    mv8VarI.onStart();
                }
                supportRequestManagerFragmentH.e = mv8VarI;
            }
            return mv8VarI;
        }
        uy uyVar2 = pv8VarC.f3916h;
        uyVar2.clear();
        pv8VarC.b(activityA.getFragmentManager(), uyVar2);
        View viewFindViewById2 = activityA.findViewById(R.id.content);
        android.app.Fragment fragment2 = null;
        while (!view.equals(viewFindViewById2) && (fragment2 = (android.app.Fragment) uyVar2.get(view)) == null && (view.getParent() instanceof View)) {
            view = (View) view.getParent();
        }
        uyVar2.clear();
        if (fragment2 == null) {
            return pv8VarC.d(activityA);
        }
        if (fragment2.getActivity() == null) {
            zg0.p("You cannot start a load on a fragment before it is attached");
            return null;
        }
        if (hya.T()) {
            return pv8VarC.e(fragment2.getActivity().getApplicationContext());
        }
        if (fragment2.getActivity() != null) {
            fragment2.getActivity();
            g34Var.getClass();
        }
        FragmentManager childFragmentManager2 = fragment2.getChildFragmentManager();
        Activity activity = fragment2.getActivity();
        boolean zIsVisible2 = fragment2.isVisible();
        nv8 nv8VarG = pv8VarC.g(childFragmentManager2, fragment2);
        mv8 mv8VarI2 = nv8VarG.d;
        if (mv8VarI2 == null) {
            mv8VarI2 = ov8Var.i(b(activity), nv8VarG.a, nv8VarG.b, activity);
            if (zIsVisible2) {
                mv8VarI2.onStart();
            }
            nv8VarG.d = mv8VarI2;
        }
        return mv8VarI2;
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        hya.k();
        this.b.g(0L);
        this.a.e();
        a36 a36Var = this.d;
        synchronized (a36Var) {
            a36Var.b(0);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i2) {
        long j;
        hya.k();
        synchronized (this.g) {
            try {
                ArrayList arrayList = this.g;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    ((mv8) obj).getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        g36 g36Var = this.b;
        g36Var.getClass();
        if (i2 >= 40) {
            g36Var.g(0L);
        } else if (i2 >= 20 || i2 == 15) {
            synchronized (g36Var) {
                j = g36Var.a;
            }
            g36Var.g(j / 2);
        }
        this.a.b(i2);
        a36 a36Var = this.d;
        synchronized (a36Var) {
            try {
                if (i2 >= 40) {
                    synchronized (a36Var) {
                        a36Var.b(0);
                    }
                } else if (i2 >= 20 || i2 == 15) {
                    a36Var.b(a36Var.a / 2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }
}
