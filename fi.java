package defpackage;

import android.app.ActivityManager;
import android.app.Application;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.content.Context;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.R;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class fi {
    public static String a = "";

    public static View a(FragmentActivity fragmentActivity, String str) {
        View viewInflate = LayoutInflater.from(fragmentActivity).inflate(R.layout.alert_title_layout, (ViewGroup) null);
        viewInflate.getClass();
        View viewFindViewById = viewInflate.findViewById(R.id.alert_title);
        yzb.f(viewFindViewById);
        TextView textView = (TextView) viewFindViewById;
        textView.setText(str);
        int i2 = 1;
        textView.setFocusable(true);
        if (Build.VERSION.SDK_INT >= 28) {
            textView.setAccessibilityHeading(true);
            return viewInflate;
        }
        d7b.o(textView, new jk8(textView, i2));
        return viewInflate;
    }

    public static String b(Context context) {
        String str;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        if (!TextUtils.isEmpty(a)) {
            return a;
        }
        String str2 = "";
        String processName = Build.VERSION.SDK_INT >= 28 ? Application.getProcessName() : "";
        a = processName;
        if (!TextUtils.isEmpty(processName)) {
            return a;
        }
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread").getDeclaredMethod("currentProcessName", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            str = objInvoke instanceof String ? (String) objInvoke : "";
        } catch (Throwable th) {
            th.printStackTrace();
        }
        a = str;
        if (!TextUtils.isEmpty(str)) {
            return a;
        }
        int iMyPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    str2 = runningAppProcessInfo.processName;
                    break;
                }
            }
        }
        a = str2;
        return str2;
    }

    public static Network c(JobParameters jobParameters) {
        return jobParameters.getNetwork();
    }

    public static ClassLoader d() {
        return WebView.getWebViewClassLoader();
    }

    public static Looper e(WebView webView) {
        return webView.getWebViewLooper();
    }

    public static boolean f(NetworkRequest networkRequest, int i2) {
        networkRequest.getClass();
        return networkRequest.hasCapability(i2);
    }

    public static boolean g(NetworkRequest networkRequest, int i2) {
        networkRequest.getClass();
        return networkRequest.hasTransport(i2);
    }

    public static final void h(JobInfo.Builder builder, NetworkRequest networkRequest) {
        builder.getClass();
        builder.setRequiredNetwork(networkRequest);
    }
}
