package defpackage;

import android.app.Activity;
import android.app.Application;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.w;
import com.bumptech.glide.a;
import com.bumptech.glide.manager.SupportRequestManagerFragment;
import com.tapjoy.TJKeyValueStorageKt;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class pv8 implements Handler.Callback {
    public static final s57 l = new s57(15);
    public volatile mv8 a;
    public final Handler d;
    public final ov8 e;
    public final ab6 f;
    public final g34 j;
    public final j72 k;
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();
    public final uy g = new uy(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final uy f3916h = new uy(0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Bundle f3917i = new Bundle();

    public pv8(ov8 ov8Var, ab6 ab6Var) {
        ov8Var = ov8Var == null ? l : ov8Var;
        this.e = ov8Var;
        this.f = ab6Var;
        this.d = new Handler(Looper.getMainLooper(), this);
        this.k = new j72(ov8Var);
        this.j = (ch4.f443h && ch4.g) ? ((Map) ab6Var.b).containsKey(f94.class) ? new bp3() : new s57(10) : new mk3(9);
    }

    public static Activity a(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return a(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static void c(List list, Map map) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Fragment fragment = (Fragment) it.next();
            if (fragment != null && fragment.getView() != null) {
                map.put(fragment.getView(), fragment);
                c(fragment.getChildFragmentManager().c.f(), map);
            }
        }
    }

    public final void b(FragmentManager fragmentManager, uy uyVar) {
        android.app.Fragment fragment;
        if (Build.VERSION.SDK_INT >= 26) {
            for (android.app.Fragment fragment2 : fragmentManager.getFragments()) {
                if (fragment2.getView() != null) {
                    uyVar.put(fragment2.getView(), fragment2);
                    b(fragment2.getChildFragmentManager(), uyVar);
                }
            }
            return;
        }
        int i2 = 0;
        while (true) {
            int i3 = i2 + 1;
            Bundle bundle = this.f3917i;
            bundle.putInt(TJKeyValueStorageKt.KEY, i2);
            try {
                fragment = fragmentManager.getFragment(bundle, TJKeyValueStorageKt.KEY);
            } catch (Exception unused) {
                fragment = null;
            }
            if (fragment == null) {
                return;
            }
            if (fragment.getView() != null) {
                uyVar.put(fragment.getView(), fragment);
                b(fragment.getChildFragmentManager(), uyVar);
            }
            i2 = i3;
        }
    }

    public final mv8 d(Activity activity) {
        if (hya.T()) {
            return e(activity.getApplicationContext());
        }
        if (activity instanceof FragmentActivity) {
            return f((FragmentActivity) activity);
        }
        if (activity.isDestroyed()) {
            zg0.p("You cannot start a load for a destroyed activity");
            return null;
        }
        this.j.getClass();
        FragmentManager fragmentManager = activity.getFragmentManager();
        Activity activityA = a(activity);
        boolean z = activityA == null || !activityA.isFinishing();
        nv8 nv8VarG = g(fragmentManager, null);
        mv8 mv8Var = nv8VarG.d;
        if (mv8Var != null) {
            return mv8Var;
        }
        mv8 mv8VarI = this.e.i(a.b(activity), nv8VarG.a, nv8VarG.b, activity);
        if (z) {
            mv8VarI.onStart();
        }
        nv8VarG.d = mv8VarI;
        return mv8VarI;
    }

    public final mv8 e(Context context) {
        if (context == null) {
            zg0.p("You cannot start a load on a null Context");
            return null;
        }
        if (Looper.myLooper() == Looper.getMainLooper() && !(context instanceof Application)) {
            if (context instanceof FragmentActivity) {
                return f((FragmentActivity) context);
            }
            if (context instanceof Activity) {
                return d((Activity) context);
            }
            if (context instanceof ContextWrapper) {
                ContextWrapper contextWrapper = (ContextWrapper) context;
                if (contextWrapper.getBaseContext().getApplicationContext() != null) {
                    return e(contextWrapper.getBaseContext());
                }
            }
        }
        if (this.a == null) {
            synchronized (this) {
                try {
                    if (this.a == null) {
                        this.a = this.e.i(a.b(context.getApplicationContext()), new ol4(4), new u57(9), context.getApplicationContext());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.a;
    }

    public final mv8 f(FragmentActivity fragmentActivity) {
        if (hya.T()) {
            return e(fragmentActivity.getApplicationContext());
        }
        if (fragmentActivity.isDestroyed()) {
            zg0.p("You cannot start a load for a destroyed activity");
            return null;
        }
        this.j.getClass();
        w supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Activity activityA = a(fragmentActivity);
        boolean z = activityA == null || !activityA.isFinishing();
        if (((Map) this.f.b).containsKey(e94.class)) {
            Context applicationContext = fragmentActivity.getApplicationContext();
            return this.k.p(applicationContext, a.b(applicationContext), fragmentActivity.getLifecycle(), fragmentActivity.getSupportFragmentManager(), z);
        }
        SupportRequestManagerFragment supportRequestManagerFragmentH = h(supportFragmentManager, null);
        mv8 mv8Var = supportRequestManagerFragmentH.e;
        if (mv8Var != null) {
            return mv8Var;
        }
        mv8 mv8VarI = this.e.i(a.b(fragmentActivity), supportRequestManagerFragmentH.a, supportRequestManagerFragmentH.b, fragmentActivity);
        if (z) {
            mv8VarI.onStart();
        }
        supportRequestManagerFragmentH.e = mv8VarI;
        return mv8VarI;
    }

    public final nv8 g(FragmentManager fragmentManager, android.app.Fragment fragment) {
        HashMap map = this.b;
        nv8 nv8Var = (nv8) map.get(fragmentManager);
        if (nv8Var != null) {
            return nv8Var;
        }
        nv8 nv8Var2 = (nv8) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
        if (nv8Var2 == null) {
            nv8Var2 = new nv8();
            nv8Var2.f = fragment;
            if (fragment != null && fragment.getActivity() != null) {
                nv8Var2.a(fragment.getActivity());
            }
            map.put(fragmentManager, nv8Var2);
            fragmentManager.beginTransaction().add(nv8Var2, "com.bumptech.glide.manager").commitAllowingStateLoss();
            this.d.obtainMessage(1, fragmentManager).sendToTarget();
        }
        return nv8Var2;
    }

    public final SupportRequestManagerFragment h(w wVar, Fragment fragment) {
        HashMap map = this.c;
        SupportRequestManagerFragment supportRequestManagerFragment = (SupportRequestManagerFragment) map.get(wVar);
        if (supportRequestManagerFragment != null) {
            return supportRequestManagerFragment;
        }
        SupportRequestManagerFragment supportRequestManagerFragment2 = (SupportRequestManagerFragment) wVar.D("com.bumptech.glide.manager");
        if (supportRequestManagerFragment2 == null) {
            supportRequestManagerFragment2 = new SupportRequestManagerFragment();
            supportRequestManagerFragment2.f = fragment;
            if (fragment != null && fragment.getContext() != null) {
                Fragment parentFragment = fragment;
                while (parentFragment.getParentFragment() != null) {
                    parentFragment = parentFragment.getParentFragment();
                }
                w fragmentManager = parentFragment.getFragmentManager();
                if (fragmentManager != null) {
                    supportRequestManagerFragment2.h(fragment.getContext(), fragmentManager);
                }
            }
            map.put(wVar, supportRequestManagerFragment2);
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(wVar);
            aVar.c(0, supportRequestManagerFragment2, "com.bumptech.glide.manager", 1);
            aVar.f(true);
            this.d.obtainMessage(2, wVar).sendToTarget();
        }
        return supportRequestManagerFragment2;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        Object obj;
        Object obj2;
        boolean z = true;
        boolean z2 = false;
        boolean z3 = message.arg1 == 1;
        int i2 = message.what;
        Handler handler = this.d;
        Object objRemove = null;
        if (i2 != 1) {
            if (i2 != 2) {
                z = false;
            } else {
                w wVar = (w) message.obj;
                HashMap map = this.c;
                SupportRequestManagerFragment supportRequestManagerFragment = (SupportRequestManagerFragment) map.get(wVar);
                SupportRequestManagerFragment supportRequestManagerFragment2 = (SupportRequestManagerFragment) wVar.D("com.bumptech.glide.manager");
                if (supportRequestManagerFragment2 != supportRequestManagerFragment) {
                    if (supportRequestManagerFragment2 != null && supportRequestManagerFragment2.e != null) {
                        x7c.n("We've added two fragments with requests! Old: ", supportRequestManagerFragment2, " New: ", supportRequestManagerFragment);
                        return false;
                    }
                    if (z3 || wVar.J) {
                        if (!wVar.J && Log.isLoggable("RMRetriever", 6)) {
                            Log.e("RMRetriever", "ERROR: Tried adding Fragment twice and failed twice, giving up and cancelling all associated requests! This probably means you're starting loads in a unit test with an Activity that you haven't created and never create. If you're using Robolectric, create the Activity as part of your test setup");
                        }
                        supportRequestManagerFragment.a.a();
                    } else {
                        androidx.fragment.app.a aVar = new androidx.fragment.app.a(wVar);
                        aVar.c(0, supportRequestManagerFragment, "com.bumptech.glide.manager", 1);
                        if (supportRequestManagerFragment2 != null) {
                            aVar.k(supportRequestManagerFragment2);
                        }
                        aVar.h();
                        handler.obtainMessage(2, 1, 0, wVar).sendToTarget();
                        z2 = true;
                        z = false;
                    }
                }
                objRemove = map.remove(wVar);
                obj = wVar;
                z2 = true;
                obj2 = obj;
            }
            obj2 = null;
        } else {
            FragmentManager fragmentManager = (FragmentManager) message.obj;
            HashMap map2 = this.b;
            nv8 nv8Var = (nv8) map2.get(fragmentManager);
            nv8 nv8Var2 = (nv8) fragmentManager.findFragmentByTag("com.bumptech.glide.manager");
            if (nv8Var2 != nv8Var) {
                if (nv8Var2 != null && nv8Var2.d != null) {
                    x7c.n("We've added two fragments with requests! Old: ", nv8Var2, " New: ", nv8Var);
                    return false;
                }
                if (z3 || fragmentManager.isDestroyed()) {
                    if (Log.isLoggable("RMRetriever", 5)) {
                        fragmentManager.isDestroyed();
                    }
                    nv8Var.a.a();
                } else {
                    FragmentTransaction fragmentTransactionAdd = fragmentManager.beginTransaction().add(nv8Var, "com.bumptech.glide.manager");
                    if (nv8Var2 != null) {
                        fragmentTransactionAdd.remove(nv8Var2);
                    }
                    fragmentTransactionAdd.commitAllowingStateLoss();
                    handler.obtainMessage(1, 1, 0, fragmentManager).sendToTarget();
                    z2 = true;
                    z = false;
                    obj2 = null;
                }
            }
            objRemove = map2.remove(fragmentManager);
            obj = fragmentManager;
            z2 = true;
            obj2 = obj;
        }
        if (Log.isLoggable("RMRetriever", 5) && z && objRemove == null) {
            Objects.toString(obj2);
        }
        return z2;
    }
}
