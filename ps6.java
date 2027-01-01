package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.base.mvvm.BaseVMFragment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ps6 implements fl9 {
    public int a = 0;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public volatile Activity c;

    @Override // defpackage.fl9
    public final void a(Activity activity) {
        if ("TedImagePickerActivity".equals(activity.getClass().getSimpleName())) {
            String strS = r32.s();
            Locale locale = (strS.contains("tw") || strS.contains("TW")) ? new Locale("zh", "TW") : new Locale(r32.s());
            Locale.setDefault(locale);
            Resources resources = activity.getResources();
            Configuration configuration = resources.getConfiguration();
            configuration.setLocale(locale);
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        }
    }

    public final void b(String str) {
        synchronized (this.b) {
            try {
                if (!ji1.s(this.b)) {
                    for (Activity activity : this.b) {
                        if (str.equals(activity.getClass().getSimpleName())) {
                            activity.finish();
                            break;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Activity c(String str) {
        synchronized (this.b) {
            try {
                if (!ji1.s(this.b)) {
                    Iterator it = this.b.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Activity activity = (Activity) it.next();
                        if (str.equals(activity.getClass().getSimpleName()) && !activity.isFinishing() && !activity.isDestroyed()) {
                            return activity;
                        }
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Activity d() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.b;
        if (copyOnWriteArrayList.size() > 0) {
            return (Activity) copyOnWriteArrayList.get(copyOnWriteArrayList.size() - 1);
        }
        return null;
    }

    public final Activity e() {
        synchronized (this.b) {
            try {
                if (!ji1.s(this.b)) {
                    Iterator it = this.b.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Activity activity = (Activity) it.next();
                        if ("MainActivity".equals(activity.getClass().getSimpleName()) && !activity.isFinishing() && !activity.isDestroyed()) {
                            return activity;
                        }
                    }
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean f(String str) {
        int i2 = 0;
        while (true) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.b;
            if (i2 >= copyOnWriteArrayList.size()) {
                return false;
            }
            Activity activity = (Activity) copyOnWriteArrayList.get(i2);
            if (activity != null && str.equals(activity.getClass().getSimpleName())) {
                return true;
            }
            i2++;
        }
    }

    public final boolean g() {
        return this.a == 0;
    }

    public final boolean h() {
        return !g();
    }

    public final boolean i() {
        synchronized (this.b) {
            try {
                if (!ji1.s(this.b)) {
                    Iterator it = this.b.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Activity activity = (Activity) it.next();
                        if ("MainActivity".equals(activity.getClass().getSimpleName())) {
                            Fragment fragmentD = ((FragmentActivity) activity).getSupportFragmentManager().D(AppConfig.TAG);
                            if ((fragmentD instanceof BaseVMFragment) && ((BaseVMFragment) fragmentD).getA()) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j() {
        int i2 = 0;
        while (true) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.b;
            if (i2 >= copyOnWriteArrayList.size()) {
                copyOnWriteArrayList.clear();
                return;
            }
            Activity activity = (Activity) copyOnWriteArrayList.get(i2);
            if (activity != null) {
                activity.finish();
            }
            i2++;
        }
    }

    @Override // defpackage.fl9
    public final void onActivityCreated(Activity activity) {
        if (activity instanceof FragmentActivity) {
            WeakHashMap weakHashMap = ro9.a;
            if (!weakHashMap.containsKey(activity)) {
                weakHashMap.put(activity, Boolean.TRUE);
                ((FragmentActivity) activity).getSupportFragmentManager().U(new qo9(), true);
            }
        } else {
            WeakHashMap weakHashMap2 = ro9.a;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.b;
        if (!copyOnWriteArrayList.contains(activity) && !"SplashActivity".equals(activity.getClass().getSimpleName()) && (activity.getClass().getName().startsWith("com.newleaf.app.android.victor") || activity.getClass().getName().startsWith("com.crazymaple.reelshort"))) {
            copyOnWriteArrayList.add(activity);
        }
        rv.r("LifecycleHandler", activity.getClass().getSimpleName().concat(": onActivityCreated "));
    }

    @Override // defpackage.fl9
    public final void onActivityDestroyed(Activity activity) {
        ro9.a.remove(activity);
        ArrayList arrayList = ro9.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Dialog dialog = (Dialog) ((WeakReference) arrayList.get(size)).get();
            if (dialog == null || ro9.a(dialog) == activity) {
                arrayList.remove(size);
            }
        }
        rv.r("LifecycleHandler", activity.getClass().getSimpleName().concat(": onActivityDestroyed "));
        this.b.remove(activity);
    }

    @Override // defpackage.fl9
    public final void onActivityPaused(Activity activity) {
        rv.r("LifecycleHandler", activity.getClass().getSimpleName().concat(": onActivityPaused "));
    }

    @Override // defpackage.fl9
    public final void onActivityResumed(Activity activity) {
        rv.r("LifecycleHandler", activity.getClass().getSimpleName().concat(": onActivityResumed "));
        this.c = activity;
    }

    @Override // defpackage.fl9
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        rv.r("LifecycleHandler", activity.getClass().getSimpleName().concat(": onActivitySaveInstanceState "));
    }

    @Override // defpackage.fl9
    public final void onActivityStarted(Activity activity) {
        this.a++;
        rv.r("LifecycleHandler", activity.getClass().getSimpleName().concat(": onActivityStarted "));
    }

    @Override // defpackage.fl9
    public final void onActivityStopped(Activity activity) {
        rv.r("LifecycleHandler", activity.getClass().getSimpleName().concat(": onActivityStopped "));
        this.a--;
    }
}
