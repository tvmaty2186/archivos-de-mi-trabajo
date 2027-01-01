package defpackage;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.FacebookException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import javax.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class kc1 implements tj3 {
    public static kc1 g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static kc1 f3475i;
    public final Object a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public static final xj6 f = new xj6(16);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f3474h = new Object();

    public kc1() {
        this.b = new Handler(Looper.getMainLooper());
        Set setNewSetFromMap = Collections.newSetFromMap(new WeakHashMap());
        setNewSetFromMap.getClass();
        this.c = setNewSetFromMap;
        this.d = new LinkedHashSet();
        this.e = new HashSet();
        this.a = new HashMap();
    }

    public static kc1 b(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        kc1 kc1Var = new kc1(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) kc1Var.e)) {
            try {
                ((ArrayDeque) kc1Var.e).clear();
                String string = ((SharedPreferences) kc1Var.b).getString((String) kc1Var.c, "");
                if (!TextUtils.isEmpty(string) && string.contains((String) kc1Var.d)) {
                    String[] strArrSplit = string.split((String) kc1Var.d, -1);
                    if (strArrSplit.length == 0) {
                        Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                    }
                    for (String str : strArrSplit) {
                        if (!TextUtils.isEmpty(str)) {
                            ((ArrayDeque) kc1Var.e).add(str);
                        }
                    }
                    return kc1Var;
                }
                return kc1Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static kc1 c(Context context) {
        kc1 kc1Var;
        synchronized (f3474h) {
            try {
                if (f3475i == null) {
                    f3475i = new kc1(context.getApplicationContext());
                }
                kc1Var = f3475i;
            } catch (Throwable th) {
                throw th;
            }
        }
        return kc1Var;
    }

    public void a(Activity activity) {
        Set set = st1.a;
        if (set.contains(this)) {
            return;
        }
        try {
            if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                throw new FacebookException("Can't add activity to CodelessMatcher on non-UI thread");
            }
            ((Set) this.c).add(activity);
            ((HashSet) this.e).clear();
            HashSet hashSet = (HashSet) ((HashMap) this.a).get(Integer.valueOf(activity.hashCode()));
            if (hashSet != null) {
                this.e = hashSet;
            }
            if (set.contains(this)) {
                return;
            }
            try {
                if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                    d();
                } else {
                    ((Handler) this.b).post(new u81(this, 1));
                }
            } catch (Throwable th) {
                st1.a(this, th);
            }
        } catch (Throwable th2) {
            st1.a(this, th2);
        }
    }

    public void d() {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            for (Activity activity : (Set) this.c) {
                if (activity != null) {
                    ((LinkedHashSet) this.d).add(new jc1(rv.P(activity), (Handler) this.b, (HashSet) this.e, activity.getClass().getSimpleName()));
                }
            }
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    public void e(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (((HashMap) this.a)) {
            try {
                cx5 cx5Var = new cx5(broadcastReceiver, intentFilter);
                ArrayList arrayList = (ArrayList) ((HashMap) this.a).get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList(1);
                    ((HashMap) this.a).put(broadcastReceiver, arrayList);
                }
                arrayList.add(cx5Var);
                for (int i2 = 0; i2 < intentFilter.countActions(); i2++) {
                    String action = intentFilter.getAction(i2);
                    ArrayList arrayList2 = (ArrayList) ((HashMap) this.c).get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(1);
                        ((HashMap) this.c).put(action, arrayList2);
                    }
                    arrayList2.add(cx5Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f(Activity activity) {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
                throw new FacebookException("Can't remove activity from CodelessMatcher on non-UI thread");
            }
            ((Set) this.c).remove(activity);
            ((LinkedHashSet) this.d).clear();
            HashMap map = (HashMap) this.a;
            Integer numValueOf = Integer.valueOf(activity.hashCode());
            Object objClone = ((HashSet) this.e).clone();
            objClone.getClass();
            map.put(numValueOf, (HashSet) objClone);
            ((HashSet) this.e).clear();
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    public void g(u80 u80Var, fka fkaVar) {
        eka ekaVar = (eka) this.a;
        y90 y90Var = (y90) this.b;
        String str = (String) this.c;
        aja ajaVar = (aja) this.e;
        if (ajaVar == null) {
            j2b.o("Null transformer");
            return;
        }
        y83 y83Var = (y83) this.d;
        qa2 qa2Var = ekaVar.c;
        y90 y90VarB = y90Var.b(u80Var.b);
        v80 v80Var = new v80();
        v80Var.f = new HashMap();
        v80Var.d = Long.valueOf(ekaVar.a.getTime());
        v80Var.e = Long.valueOf(ekaVar.b.getTime());
        v80Var.a = str;
        v80Var.c = new q83(y83Var, (byte[]) ajaVar.apply(u80Var.a));
        v80Var.b = null;
        n90 n90Var = u80Var.c;
        if (n90Var != null) {
            v80Var.g = n90Var.a();
        }
        qa2Var.b.execute(new m91(qa2Var, y90VarB, fkaVar, v80Var.b(), 3));
    }

    @Override // javax.inject.Provider
    public Object get() {
        return new qa2((Executor) ((Provider) this.b).get(), (wj6) ((Provider) this.c).get(), (jw) ((jw) this.d).get(), (m29) ((Provider) this.e).get(), (m29) ((Provider) this.a).get());
    }

    public void h(Intent intent) {
        int iMatch;
        synchronized (((HashMap) this.a)) {
            try {
                String action = intent.getAction();
                String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(((Context) this.b).getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z = (intent.getFlags() & 8) != 0;
                if (z) {
                    intent.toString();
                }
                ArrayList arrayList = (ArrayList) ((HashMap) this.c).get(intent.getAction());
                if (arrayList != null) {
                    if (z) {
                        arrayList.toString();
                    }
                    ArrayList arrayList2 = null;
                    for (int i2 = 0; i2 < arrayList.size(); i2++) {
                        cx5 cx5Var = (cx5) arrayList.get(i2);
                        if (z) {
                            Objects.toString(cx5Var.a);
                        }
                        if (!cx5Var.c && (iMatch = cx5Var.a.match(action, strResolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager")) >= 0) {
                            if (z) {
                                Integer.toHexString(iMatch);
                            }
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(cx5Var);
                            cx5Var.c = true;
                        }
                    }
                    if (arrayList2 != null) {
                        for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                            ((cx5) arrayList2.get(i3)).c = false;
                        }
                        ((ArrayList) this.d).add(new b72(26, intent, arrayList2));
                        if (!((bx5) this.e).hasMessages(1)) {
                            ((bx5) this.e).sendEmptyMessage(1);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void i(BroadcastReceiver broadcastReceiver) {
        synchronized (((HashMap) this.a)) {
            try {
                ArrayList arrayList = (ArrayList) ((HashMap) this.a).remove(broadcastReceiver);
                if (arrayList == null) {
                    return;
                }
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    cx5 cx5Var = (cx5) arrayList.get(size);
                    cx5Var.d = true;
                    for (int i2 = 0; i2 < cx5Var.a.countActions(); i2++) {
                        String action = cx5Var.a.getAction(i2);
                        ArrayList arrayList2 = (ArrayList) ((HashMap) this.c).get(action);
                        if (arrayList2 != null) {
                            for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                                cx5 cx5Var2 = (cx5) arrayList2.get(size2);
                                if (cx5Var2.b == broadcastReceiver) {
                                    cx5Var2.d = true;
                                    arrayList2.remove(size2);
                                }
                            }
                            if (arrayList2.size() <= 0) {
                                ((HashMap) this.c).remove(action);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public /* synthetic */ kc1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.a = obj5;
    }

    public kc1(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.e = new ArrayDeque();
        this.b = sharedPreferences;
        this.c = "topic_operation_queue";
        this.d = ",";
        this.a = scheduledThreadPoolExecutor;
    }

    public kc1(Context context) {
        this.a = new HashMap();
        this.c = new HashMap();
        this.d = new ArrayList();
        this.b = context;
        this.e = new bx5(this, context.getMainLooper());
    }
}
