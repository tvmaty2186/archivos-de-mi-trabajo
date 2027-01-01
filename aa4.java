package defpackage;

import android.R;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.l;
import com.crazymaple.eventtracking.TrackingParamKeys;
import com.crazymaple.im.core.MessageProvider;
import com.crazymaple.im.core.RSIMAppStateCallback;
import com.google.android.datatransport.Priority;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.settings.a;
import com.google.protobuf.Internal;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.report.entity.PerformanceParams;
import com.unity3d.services.core.fid.Constants;
import java.io.IOException;
import java.io.StringWriter;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.f0;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class aa4 implements zj, tr0, yj, tj3, et8, RSIMAppStateCallback, zs1 {
    public static volatile aa4 c;
    public static final q64 d;
    public static final r64 e;
    public static int f;
    public static boolean g;
    public final /* synthetic */ int a;
    public Object b;

    static {
        int i2 = 1;
        d = new q64(i2);
        e = new r64(i2);
    }

    public aa4(int i2) {
        ej6 ej6Var;
        fj6 fj6Var;
        this.a = i2;
        switch (i2) {
            case 1:
                try {
                    ej6Var = (ej6) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod(Constants.GET_INSTANCE, null).invoke(null, null);
                } catch (Exception unused) {
                    ej6Var = d;
                }
                ej6[] ej6VarArr = {q64.b, ej6Var};
                e56 e56Var = new e56();
                e56Var.a = ej6VarArr;
                this.b = (ej6) Internal.checkNotNull(e56Var, "messageInfoFactory");
                break;
            case 2:
                ib8 ib8Var = ib8.c;
                try {
                    fj6Var = (fj6) Class.forName("androidx.datastore.preferences.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod(Constants.GET_INSTANCE, null).invoke(null, null);
                } catch (Exception unused2) {
                    fj6Var = e;
                }
                fj6[] fj6VarArr = {r64.b, fj6Var};
                f56 f56Var = new f56();
                f56Var.a = fj6VarArr;
                Charset charset = h45.a;
                this.b = f56Var;
                break;
            case 4:
                this.b = new AtomicInteger(0);
                break;
            case 5:
                this.b = new AtomicReference(null);
                break;
            case 13:
                this.b = abc.d(hra.b);
                break;
            case 14:
                this.b = xz8.w(Looper.getMainLooper());
                break;
            case 16:
                this.b = null;
                break;
            case 17:
                this.b = new ConcurrentHashMap();
                break;
            case 27:
                this.b = new wt8(0);
                break;
            default:
                this.b = new HashSet();
                break;
        }
    }

    public static aa4 g() {
        return tt8.a;
    }

    public static String o(Bundle bundle, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : bundle.keySet()) {
            jSONObject2.put(str2, bundle.get(str2));
        }
        jSONObject.put("name", str);
        jSONObject.put("parameters", jSONObject2);
        return jSONObject.toString();
    }

    @Override // defpackage.zj
    public void a(Bundle bundle, String str) {
        zt1 zt1Var = (zt1) this.b;
        if (zt1Var != null) {
            try {
                zt1Var.a("$A$:" + o(bundle, str));
            } catch (JSONException unused) {
            }
        }
    }

    @Override // defpackage.tr0
    public void b(zt1 zt1Var) {
        this.b = zt1Var;
    }

    public String c(Object obj) {
        StringWriter stringWriter = new StringWriter();
        try {
            oj5 oj5Var = (oj5) this.b;
            vk5 vk5Var = new vk5(stringWriter, oj5Var.a, oj5Var.b, oj5Var.c, oj5Var.d);
            vk5Var.h(obj);
            vk5Var.j();
            vk5Var.b.flush();
        } catch (IOException unused) {
        }
        return stringWriter.toString();
    }

    @Override // defpackage.zs1
    public Object d(CorruptionException corruptionException) {
        return ((Function1) this.b).invoke(corruptionException);
    }

    @Override // defpackage.yj
    public void e(Bundle bundle) {
        ((vj) ((uj) this.b)).a(bundle, "clx", "_ae");
    }

    public wu9 f() {
        return (wu9) ((f0) this.b).getValue();
    }

    @Override // javax.inject.Provider
    public Object get() {
        switch (this.a) {
            case 12:
                return new jw((Context) ((aa4) this.b).b, new a4a(6), new b4a(), 4);
            default:
                return this.b;
        }
    }

    public Boolean h() {
        Bundle bundle = (Bundle) this.b;
        if (bundle.containsKey("firebase_sessions_enabled")) {
            return Boolean.valueOf(bundle.getBoolean("firebase_sessions_enabled"));
        }
        return null;
    }

    public void i() {
        View view = (View) this.b;
        if (view != null) {
            ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
        }
    }

    public void j(ef9 ef9Var) {
        ((dka) ((cka) ((tb8) this.b).get())).a("FIREBASE_APPQUALITY_SESSION", new y83("json"), new m53(this, 2)).g(new u80(ef9Var, Priority.DEFAULT, null), new gha(7));
    }

    public void k(a aVar, Thread thread, Throwable th) {
        Task taskContinueWithTask;
        com.google.firebase.crashlytics.internal.common.a aVar2 = (com.google.firebase.crashlytics.internal.common.a) this.b;
        synchronized (aVar2) {
            Objects.toString(th);
            thread.getName();
            long jCurrentTimeMillis = System.currentTimeMillis();
            jv1 jv1Var = aVar2.e.a;
            vt1 vt1Var = new vt1(aVar2, jCurrentTimeMillis, th, thread, aVar);
            synchronized (jv1Var.b) {
                taskContinueWithTask = jv1Var.c.continueWithTask(jv1Var.a, new zc(vt1Var, 25));
                jv1Var.c = taskContinueWithTask;
            }
            try {
                try {
                    pya.a(taskContinueWithTask);
                } catch (TimeoutException unused) {
                    Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                }
            } catch (Exception e2) {
                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e2);
            }
        }
    }

    public ng9 l(JSONObject jSONObject) throws JSONException {
        pg9 fi4Var;
        int i2 = jSONObject.getInt("settings_version");
        if (i2 != 3) {
            Log.e("FirebaseCrashlytics", "Could not determine SettingsJsonTransform for settings version " + i2 + ". Using default settings values.", null);
            fi4Var = new xj6(19);
        } else {
            fi4Var = new fi4(29);
        }
        return fi4Var.g((a4a) this.b, jSONObject);
    }

    public void m(String str, String str2, LinkedHashMap linkedHashMap) {
        n(str, str2, linkedHashMap, System.currentTimeMillis());
    }

    public void n(String str, String str2, LinkedHashMap linkedHashMap, long j) {
        LinkedHashMap<String, Object> linkedHashMap2 = new LinkedHashMap<>();
        linkedHashMap2.put(TrackingParamKeys.APP_ID, AppConstants.APPID);
        linkedHashMap2.put(TrackingParamKeys.APP_VERSION, gx.f());
        linkedHashMap2.put(TrackingParamKeys.APP_CHANNEL_ID, AppConstants.CHANNEL_ID);
        linkedHashMap2.put(TrackingParamKeys.APP_INSTALL_ID, bu8.a());
        linkedHashMap2.put(TrackingParamKeys.APP_ACTIVATE_ID, lt8.a.l);
        linkedHashMap2.put(TrackingParamKeys.DEVICE_ID, gx.g());
        linkedHashMap2.put(TrackingParamKeys.OS_TYPE, "android");
        linkedHashMap2.put(TrackingParamKeys.OS_VERSION, Build.VERSION.RELEASE);
        linkedHashMap2.put(TrackingParamKeys.OS_TIMESTAMP, Long.valueOf(System.currentTimeMillis()));
        linkedHashMap2.put(TrackingParamKeys.APP_USER_ID, xxa.a.A());
        linkedHashMap2.put(TrackingParamKeys.APP_LANG, r32.s());
        linkedHashMap2.put("_event_name", str);
        linkedHashMap2.put(TrackingParamKeys.SUB_EVENT_NAME, str2);
        linkedHashMap2.put(TrackingParamKeys.DEVICE_BRAND, Build.BRAND);
        linkedHashMap2.put(TrackingParamKeys.DEVICE_MODEL, Build.MODEL);
        linkedHashMap2.put(TrackingParamKeys.DEVICE_NETWORK_TYPE, Integer.valueOf(r32.v()));
        linkedHashMap2.put(TrackingParamKeys.UNIQUE_EVENT_ID, ji1.e());
        if ("launch_star".equals(str2)) {
            if (!linkedHashMap.containsKey(TrackingParamKeys.FRONT_BACK_TYPE)) {
                linkedHashMap.put(TrackingParamKeys.FRONT_BACK_TYPE, Integer.valueOf(os6.a.h() ? 1 : 2));
            }
            if (!linkedHashMap.containsKey(TrackingParamKeys.APP_PROCESS_ID)) {
                linkedHashMap.put(TrackingParamKeys.APP_PROCESS_ID, Integer.valueOf(Process.myPid()));
            }
        }
        linkedHashMap2.put(TrackingParamKeys.PROPERTIES, linkedHashMap);
        linkedHashMap2.put(TrackingParamKeys.OS_TIMESTAMP, Long.valueOf(j));
        PerformanceParams performanceParams = new PerformanceParams();
        performanceParams.properties = linkedHashMap2;
        wt8 wt8Var = (wt8) this.b;
        ((ExecutorService) wt8Var.d).execute(new fr7(17, wt8Var, performanceParams));
    }

    @Override // com.crazymaple.im.core.RSIMAppStateCallback
    public void onAppBackground() {
        Iterator it = ((rf8) this.b).f.iterator();
        while (it.hasNext()) {
            ((q36) it.next()).getClass();
        }
        MessageProvider.INSTANCE.get().onAppBackground();
    }

    @Override // com.crazymaple.im.core.RSIMAppStateCallback
    public void onAppForeground() {
        Iterator it = ((rf8) this.b).f.iterator();
        while (it.hasNext()) {
            ((q36) it.next()).getClass();
        }
        MessageProvider.INSTANCE.get().onAppForeground();
    }

    @Override // com.crazymaple.im.core.RSIMAppStateCallback
    public void onNetworkAvailable() {
        MessageProvider.INSTANCE.get().onNetworkAvailable();
    }

    @Override // com.crazymaple.im.core.RSIMAppStateCallback
    public void onScreenOn() {
        MessageProvider.INSTANCE.get().onScreenOn();
    }

    public void p() {
        View viewFindViewById;
        View view = (View) this.b;
        if (view == null) {
            return;
        }
        if (view.isInEditMode() || view.onCheckIsTextEditor()) {
            view.requestFocus();
            viewFindViewById = view;
        } else {
            viewFindViewById = view.getRootView().findFocus();
        }
        if (viewFindViewById == null) {
            viewFindViewById = view.getRootView().findViewById(R.id.content);
        }
        if (viewFindViewById == null || !viewFindViewById.hasWindowFocus()) {
            return;
        }
        viewFindViewById.post(new tq0(3, viewFindViewById));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    public void q(wu9 wu9Var) {
        Object value;
        wu9 wu9Var2;
        wu9Var.getClass();
        f0 f0Var = (f0) this.b;
        do {
            value = f0Var.getValue();
            wu9Var2 = (wu9) value;
            if (wu9Var2 instanceof jm8 ? true : Intrinsics.b(wu9Var2, hra.b)) {
                wu9Var2 = wu9Var;
            } else if (wu9Var2 instanceof n02) {
                if (wu9Var.a > wu9Var2.a) {
                    wu9Var2 = wu9Var;
                }
            } else if (!(wu9Var2 instanceof rn3)) {
                l2c.g();
                return;
            }
        } while (!f0Var.i(value, wu9Var2));
    }

    public void r(int i2, ByteString byteString) {
        ((l) this.b).n(i2, byteString);
    }

    public void s(int i2, Object obj, p69 p69Var) {
        l lVar = (l) this.b;
        lVar.z(i2, 3);
        p69Var.e((gj6) obj, lVar.a);
        lVar.z(i2, 4);
    }

    public /* synthetic */ aa4(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    public aa4(Context context) {
        this.a = 20;
        context.getClass();
        Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
        this.b = bundle == null ? Bundle.EMPTY : bundle;
    }

    public aa4(l lVar) {
        this.a = 7;
        Charset charset = h45.a;
        this.b = lVar;
        lVar.a = this;
    }

    public /* synthetic */ aa4(int i2, boolean z) {
        this.a = i2;
    }

    public aa4(Function1 function1) {
        this.a = 26;
        function1.getClass();
        this.b = function1;
    }

    public aa4(boolean z) {
        this.a = 3;
        this.b = new AtomicBoolean(z);
    }

    public aa4(tb8 tb8Var) {
        this.a = 15;
        tb8Var.getClass();
        this.b = tb8Var;
    }
}
