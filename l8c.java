package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.database.SQLException;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.concurrent.futures.b;
import com.google.android.datatransport.Priority;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.reporting.MessagingClientEvent$Event;
import com.google.firebase.messaging.reporting.MessagingClientEvent$MessageType;
import com.google.firebase.messaging.reporting.MessagingClientEvent$SDKPlatform;
import com.newleaf.app.android.victor.MainActivity;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.io.Closeable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.LinkedHashMap;
import java.util.WeakHashMap;
import java.util.concurrent.ExecutionException;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.text.Charsets;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class l8c {
    public static kzb a;
    public static final ra2 b = new ra2("CLOSED");
    public static final ra2 c = new ra2("REMOVED_TASK");
    public static final ra2 d = new ra2("CLOSED_EMPTY");
    public static final Object e = new Object();
    public static boolean f;
    public static boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static boolean f3546h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static MainActivity f3547i;

    public static void a(Object obj, String str) {
        if (obj != null) {
            return;
        }
        j2b.o(str);
    }

    public static final void b(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                nd3.a(th, th2);
            }
        }
    }

    public static int c(int i2, double d2) {
        int iMax = Math.max(i2, 2);
        int iHighestOneBit = Integer.highestOneBit(iMax);
        if (iMax <= ((int) (d2 * ((double) iHighestOneBit)))) {
            return iHighestOneBit;
        }
        int i3 = iHighestOneBit << 1;
        if (i3 > 0) {
            return i3;
        }
        return 1073741824;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0032  */
    public static final b17 d(gr3 gr3Var, int i2) {
        m41.W8.getClass();
        int iA = k41.a();
        if (i2 >= iA) {
            iA = i2;
        }
        int i3 = iA - i2;
        if (gr3Var instanceof a) {
            a aVar = (a) gr3Var;
            BufferOverflow bufferOverflow = aVar.c;
            gr3 gr3VarF = aVar.f();
            if (gr3VarF != null) {
                int i4 = aVar.b;
                if (i4 != -3 && i4 != -2 && i4 != 0) {
                    i3 = i4;
                } else if (bufferOverflow == BufferOverflow.SUSPEND) {
                    if (i4 == 0) {
                        i3 = 0;
                    }
                } else if (i2 == 0) {
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                return new b17(i3, gr3VarF, aVar.a, bufferOverflow);
            }
        }
        return new b17(i3, gr3Var, EmptyCoroutineContext.INSTANCE, BufferOverflow.SUSPEND);
    }

    public static final Object e(long j, Continuation continuation) {
        if (j <= 0) {
            return Unit.a;
        }
        zz0 zz0Var = new zz0(1, IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        zz0Var.v();
        if (j < Long.MAX_VALUE) {
            k(zz0Var.e).a(j, zz0Var);
        }
        Object objS = zz0Var.s();
        if (objS == m55.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objS == m55.getCOROUTINE_SUSPENDED() ? objS : Unit.a;
    }

    public static final Object f(long j, Continuation continuation) {
        Object objE = e(y(j), continuation);
        return objE == m55.getCOROUTINE_SUSPENDED() ? objE : Unit.a;
    }

    public static boolean g() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        try {
            go3.c();
            go3 go3VarC = go3.c();
            go3VarC.a();
            Context context = go3VarC.a;
            SharedPreferences sharedPreferences = context.getSharedPreferences("com.google.firebase.messaging", 0);
            if (sharedPreferences.contains("export_to_big_query")) {
                return sharedPreferences.getBoolean("export_to_big_query", false);
            }
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) != null && (bundle = applicationInfo.metaData) != null && bundle.containsKey("delivery_metrics_exported_to_big_query_enabled")) {
                    return applicationInfo.metaData.getBoolean("delivery_metrics_exported_to_big_query_enabled", false);
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            return false;
        } catch (IllegalStateException unused2) {
            Log.i("FirebaseMessaging", "FirebaseApp has not being initialized. Device might be in direct boot mode. Skip exporting delivery metrics to Big Query");
            return false;
        }
    }

    public static final void h(String str, g29 g29Var) {
        g29Var.getClass();
        str.getClass();
        n29 n29VarO = g29Var.O(str);
        try {
            n29VarO.N();
            abc.t(n29VarO, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                abc.t(n29VarO, th);
                throw th2;
            }
        }
    }

    public static final Object i(ca9 ca9Var, long j, Function2 function2) {
        while (true) {
            if (ca9Var.e >= j && !ca9Var.g()) {
                return ca9Var;
            }
            Object objE = ca9Var.e();
            ra2 ra2Var = b;
            if (objE == ra2Var) {
                return ra2Var;
            }
            ca9 ca9Var2 = (ca9) ((nm1) objE);
            if (ca9Var2 == null) {
                ca9Var2 = (ca9) function2.invoke(Long.valueOf(ca9Var.e + 1), ca9Var);
                if (yz0.C(nm1.a, ca9Var, ca9Var2)) {
                    if (ca9Var.g()) {
                        ca9Var.h();
                    }
                }
            }
            ca9Var = ca9Var2;
        }
    }

    public static final q59 j(View view) {
        while (view != null) {
            Object tag = view.getTag(R.id.view_tree_saved_state_registry_owner);
            q59 q59Var = tag instanceof q59 ? (q59) tag : null;
            if (q59Var != null) {
                return q59Var;
            }
            Object objQ = c94.q(view);
            view = objQ instanceof View ? (View) objQ : null;
        }
        return null;
    }

    public static final sc2 k(CoroutineContext coroutineContext) {
        CoroutineContext.Element element = coroutineContext.get(d.o9);
        sc2 sc2Var = element instanceof sc2 ? (sc2) element : null;
        return sc2Var == null ? w72.a : sc2Var;
    }

    public static ry0 l(py0 py0Var) {
        b bVar = new b();
        bVar.c = new ew8();
        ry0 ry0Var = new ry0(bVar);
        bVar.b = ry0Var;
        bVar.a = py0Var.getClass();
        try {
            Object objAttachCompleter = py0Var.attachCompleter(bVar);
            if (objAttachCompleter == null) {
                return ry0Var;
            }
            bVar.a = objAttachCompleter;
            return ry0Var;
        } catch (Exception e2) {
            ry0Var.b.k(e2);
            return ry0Var;
        }
    }

    public static l m() {
        return xxa.a;
    }

    public static final ca9 n(Object obj) {
        if (obj != b) {
            return (ca9) obj;
        }
        j2b.h("Does not contain segment");
        return null;
    }

    public static final boolean o(Object obj) {
        return obj == b;
    }

    public static String p(String str) throws NoSuchAlgorithmException {
        str.getClass();
        Lazy lazy = rs.a;
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        bytes.getClass();
        byte[] bArrDigest = messageDigest.digest(bytes);
        bArrDigest.getClass();
        return rs.b(bArrDigest);
    }

    /* JADX WARN: Code duplicated, block: B:125:0x0168 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:87:0x016d  */
    /* JADX WARN: Code duplicated, block: B:89:0x017a A[Catch: NumberFormatException -> 0x0188, TRY_ENTER, TRY_LEAVE, TryCatch #2 {NumberFormatException -> 0x0188, blocks: (B:89:0x017a, B:97:0x0193), top: B:121:0x0178 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x017f  */
    /* JADX WARN: Code duplicated, block: B:94:0x018a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0193 A[Catch: NumberFormatException -> 0x0188, TRY_ENTER, TRY_LEAVE, TryCatch #2 {NumberFormatException -> 0x0188, blocks: (B:89:0x017a, B:97:0x0193), top: B:121:0x0178 }] */
    /* JADX WARN: Multi-variable type inference failed */
    public static void q(Intent intent) {
        int iIntValue;
        Object[] objArr;
        long j;
        go3 go3VarC;
        vo3 vo3Var;
        String str;
        String str2;
        String[] strArrSplit;
        String str3;
        if (u(intent)) {
            r(intent.getExtras(), "_nr");
        }
        int i2 = 0;
        if ((intent == null || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction())) ? false : g()) {
            MessagingClientEvent$Event messagingClientEvent$Event = MessagingClientEvent$Event.MESSAGE_DELIVERED;
            cka ckaVar = (cka) FirebaseMessaging.k.get();
            if (ckaVar == null) {
                Log.e("FirebaseMessaging", "TransportFactory is null. Skip exporting message delivery metrics to Big Query");
                return;
            }
            oj6 oj6VarA = null;
            str = null;
            String str4 = null;
            if (intent != null) {
                Bundle extras = intent.getExtras();
                if (extras == null) {
                    extras = Bundle.EMPTY;
                }
                nj6 nj6VarA = oj6.a();
                Object obj = extras.get("google.ttl");
                if (obj instanceof Integer) {
                    iIntValue = ((Integer) obj).intValue();
                } else if (obj instanceof String) {
                    try {
                        iIntValue = Integer.parseInt((String) obj);
                    } catch (NumberFormatException unused) {
                        iIntValue = 0;
                    }
                } else {
                    iIntValue = 0;
                }
                nj6VarA.n(iIntValue);
                nj6VarA.e(messagingClientEvent$Event);
                String string = extras.getString("google.to");
                if (TextUtils.isEmpty(string)) {
                    try {
                        go3 go3VarC2 = go3.c();
                        try {
                            Object obj2 = com.google.firebase.installations.a.m;
                            Preconditions.checkArgument(true, "Null is not a valid value of FirebaseApp.");
                            string = (String) Tasks.await(((com.google.firebase.installations.a) go3VarC2.b(po3.class)).c());
                        } catch (InterruptedException e2) {
                            e = e2;
                            kd4.k(e);
                            return;
                        }
                    } catch (InterruptedException | ExecutionException e3) {
                        e = e3;
                    }
                }
                nj6VarA.f(string);
                go3 go3VarC3 = go3.c();
                go3VarC3.a();
                nj6VarA.i(go3VarC3.a.getPackageName());
                nj6VarA.l(MessagingClientEvent$SDKPlatform.ANDROID);
                nj6VarA.h(iy4.b0(extras) ? MessagingClientEvent$MessageType.DISPLAY_NOTIFICATION : MessagingClientEvent$MessageType.DATA_MESSAGE);
                String string2 = extras.getString("google.delivered_priority");
                if (string2 != null) {
                    if ("high".equals(string2)) {
                        objArr = 1;
                    } else if ("normal".equals(string2)) {
                        objArr = 2;
                    } else {
                        objArr = 0;
                    }
                } else if ("1".equals(extras.getString("google.priority_reduced"))) {
                    objArr = 2;
                } else {
                    string2 = extras.getString("google.priority");
                    if ("high".equals(string2)) {
                        objArr = 1;
                    } else if ("normal".equals(string2)) {
                        objArr = 2;
                    } else {
                        objArr = 0;
                    }
                }
                if (objArr == 2) {
                    i2 = 5;
                } else if (objArr == 1) {
                    i2 = 10;
                }
                nj6VarA.j(i2);
                String string3 = extras.getString("google.message_id");
                if (string3 == null) {
                    string3 = extras.getString("message_id");
                }
                if (string3 != null) {
                    nj6VarA.g(string3);
                }
                String string4 = extras.getString("from");
                if (string4 != null && string4.startsWith("/topics/")) {
                    str4 = string4;
                }
                if (str4 != null) {
                    nj6VarA.m(str4);
                }
                String string5 = extras.getString("collapse_key");
                if (string5 != null) {
                    nj6VarA.c(string5);
                }
                String string6 = extras.getString("google.c.a.m_l");
                if (string6 != null) {
                    nj6VarA.b(string6);
                }
                String string7 = extras.getString("google.c.a.c_l");
                if (string7 != null) {
                    nj6VarA.d(string7);
                }
                if (extras.containsKey("google.c.sender.id")) {
                    try {
                        j = Long.parseLong(extras.getString("google.c.sender.id"));
                    } catch (NumberFormatException unused2) {
                        go3VarC = go3.c();
                        vo3Var = go3VarC.c;
                        go3VarC.a();
                        str = vo3Var.e;
                        if (str != null) {
                            try {
                                j = Long.parseLong(str);
                            } catch (NumberFormatException unused3) {
                                go3VarC.a();
                                str2 = vo3Var.b;
                                try {
                                    if (str2.startsWith("1:")) {
                                        strArrSplit = str2.split(":");
                                        if (strArrSplit.length >= 2) {
                                            str3 = strArrSplit[1];
                                            if (!str3.isEmpty()) {
                                                j = Long.parseLong(str3);
                                            }
                                        }
                                        j = 0;
                                    } else {
                                        j = Long.parseLong(str2);
                                    }
                                } catch (NumberFormatException unused4) {
                                }
                            }
                        } else {
                            go3VarC.a();
                            str2 = vo3Var.b;
                            if (str2.startsWith("1:")) {
                                j = Long.parseLong(str2);
                            } else {
                                strArrSplit = str2.split(":");
                                if (strArrSplit.length >= 2) {
                                    str3 = strArrSplit[1];
                                    if (!str3.isEmpty()) {
                                        j = Long.parseLong(str3);
                                    }
                                }
                                j = 0;
                            }
                        }
                    }
                } else {
                    go3VarC = go3.c();
                    vo3Var = go3VarC.c;
                    go3VarC.a();
                    str = vo3Var.e;
                    if (str != null) {
                        j = Long.parseLong(str);
                    } else {
                        go3VarC.a();
                        str2 = vo3Var.b;
                        if (str2.startsWith("1:")) {
                            j = Long.parseLong(str2);
                        } else {
                            strArrSplit = str2.split(":");
                            if (strArrSplit.length >= 2) {
                                str3 = strArrSplit[1];
                                if (!str3.isEmpty()) {
                                    j = Long.parseLong(str3);
                                }
                            }
                            j = 0;
                        }
                    }
                }
                if (j > 0) {
                    nj6VarA.k(j);
                }
                oj6VarA = nj6VarA.a();
            }
            if (oj6VarA == null) {
                return;
            }
            try {
                n90 n90VarB = n90.b(Integer.valueOf(intent.getIntExtra("google.product_id", 111881503)));
                kc1 kc1VarA = ((dka) ckaVar).a("FCM_CLIENT_EVENT_LOGGING", new y83("proto"), new ed6(8));
                iy4 iy4VarA = pj6.a();
                iy4VarA.i0(oj6VarA);
                kc1VarA.g(new u80(iy4VarA.Q(), Priority.DEFAULT, n90VarB), new gha(7));
            } catch (RuntimeException unused5) {
            }
        }
    }

    public static void r(Bundle bundle, String str) {
        try {
            go3.c();
            if (bundle == null) {
                bundle = new Bundle();
            }
            Bundle bundle2 = new Bundle();
            String string = bundle.getString("google.c.a.c_id");
            if (string != null) {
                bundle2.putString("_nmid", string);
            }
            String string2 = bundle.getString("google.c.a.c_l");
            if (string2 != null) {
                bundle2.putString("_nmn", string2);
            }
            String string3 = bundle.getString("google.c.a.m_l");
            if (!TextUtils.isEmpty(string3)) {
                bundle2.putString("label", string3);
            }
            String string4 = bundle.getString("google.c.a.m_c");
            if (!TextUtils.isEmpty(string4)) {
                bundle2.putString("message_channel", string4);
            }
            String string5 = bundle.getString("from");
            if (string5 == null || !string5.startsWith("/topics/")) {
                string5 = null;
            }
            if (string5 != null) {
                bundle2.putString("_nt", string5);
            }
            String string6 = bundle.getString("google.c.a.ts");
            if (string6 != null) {
                try {
                    bundle2.putInt("_nmt", Integer.parseInt(string6));
                } catch (NumberFormatException unused) {
                }
            }
            String string7 = bundle.containsKey("google.c.a.udt") ? bundle.getString("google.c.a.udt") : null;
            if (string7 != null) {
                try {
                    bundle2.putInt("_ndt", Integer.parseInt(string7));
                } catch (NumberFormatException unused2) {
                }
            }
            String str2 = iy4.b0(bundle) ? "display" : "data";
            if ("_nr".equals(str) || "_nf".equals(str)) {
                bundle2.putString("_nmc", str2);
            }
            if (Log.isLoggable("FirebaseMessaging", 3)) {
                bundle2.toString();
            }
            uj ujVar = (uj) go3.c().b(uj.class);
            if (ujVar != null) {
                ((vj) ujVar).a(bundle2, "fcm", str);
            }
        } catch (IllegalStateException unused3) {
            Log.e("FirebaseMessaging", "Default FirebaseApp has not been initialized. Skip logging event to GA.");
        }
    }

    public static void s(int i2, int i3, String str, String str2, String str3) {
        LinkedHashMap linkedHashMapN = v10.n("_action", str, "_scene_name", "main_scene");
        c cVar = lt8.a;
        linkedHashMapN.put("_page_name", cVar.a);
        linkedHashMapN.put("_story_id", str2);
        yz0.t(linkedHashMapN, "_chap_id", str3, i3, "_chap_order_id");
        linkedHashMapN.put("times", Integer.valueOf(i2));
        cVar.I("m_custom_event", "continue_watching_guide_click", linkedHashMapN);
    }

    public static cs5 t(Application application) {
        cs5 cs5Var;
        cs5 cs5Var2;
        application.getClass();
        WeakHashMap weakHashMap = cs5.f2568i;
        synchronized (weakHashMap) {
            cs5Var = (cs5) weakHashMap.get(application);
        }
        if (cs5Var != null) {
            return cs5Var;
        }
        Object cs5Var3 = new cs5(application);
        synchronized (weakHashMap) {
            try {
                Object obj = weakHashMap.get(application);
                if (obj == null) {
                    weakHashMap.put(application, cs5Var3);
                } else {
                    cs5Var3 = obj;
                }
                cs5Var2 = (cs5) cs5Var3;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cs5Var2;
    }

    public static boolean u(Intent intent) {
        Bundle extras;
        if (intent == null || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(intent.getAction()) || (extras = intent.getExtras()) == null) {
            return false;
        }
        return "1".equals(extras.getString("google.c.a.e"));
    }

    public static int v(int i2) {
        return (int) (((long) Integer.rotateLeft((int) (((long) i2) * (-862048943)), 15)) * 461845907);
    }

    public static int w(Object obj) {
        return v(obj == null ? 0 : obj.hashCode());
    }

    public static final void x(int i2, String str) {
        StringBuilder sb = new StringBuilder();
        sb.append("Error code: " + i2);
        sb.append(", message: ".concat(str));
        throw new SQLException(sb.toString());
    }

    public static final long y(long j) {
        c33 c33Var = d33.b;
        boolean z = j > 0;
        if (z) {
            return d33.f(d33.i(j, rv.q0(999999L, DurationUnit.NANOSECONDS)));
        }
        if (!z) {
            return 0L;
        }
        l2c.g();
        return 0L;
    }
}
