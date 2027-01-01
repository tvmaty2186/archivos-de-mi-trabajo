package defpackage;

import android.app.Activity;
import android.app.ActivityOptions;
import android.os.Build;
import android.os.Bundle;
import android.service.credentials.BeginCreateCredentialRequest;
import android.service.credentials.BeginGetCredentialOption;
import android.service.credentials.BeginGetCredentialRequest;
import android.service.credentials.CallingAppInfo;
import android.service.credentials.ClearCredentialStateRequest;
import android.view.SurfaceView;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;
import android.window.BackEvent;
import androidx.credentials.internal.FrameworkClassParsingException;
import io.bidmachine.rendering.internal.AdActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class lp {
    public static final void a(AdActivity adActivity) {
        Window window = adActivity.getWindow();
        if (window != null) {
            if (Build.VERSION.SDK_INT >= 30) {
                WindowInsetsController windowInsetsController = window.getDecorView().getWindowInsetsController();
                if (windowInsetsController != null) {
                    windowInsetsController.setSystemBarsBehavior(2);
                    windowInsetsController.hide(WindowInsets.Type.statusBars());
                }
            } else {
                window.setFlags(1024, 1024);
                window.getDecorView().setSystemUiVisibility(4);
            }
        }
        InputMethodManager inputMethodManager = null;
        try {
            Object systemService = adActivity.getSystemService("input_method");
            if (!(systemService instanceof InputMethodManager)) {
                systemService = null;
            }
            inputMethodManager = (InputMethodManager) systemService;
        } catch (Throwable unused) {
        }
        if (inputMethodManager != null) {
            View currentFocus = adActivity.getCurrentFocus();
            if (currentFocus == null) {
                currentFocus = new View(adActivity);
            }
            inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
        }
    }

    public static e94 b(BeginCreateCredentialRequest beginCreateCredentialRequest) {
        beginCreateCredentialRequest.getClass();
        try {
            String type = beginCreateCredentialRequest.getType();
            int iHashCode = type.hashCode();
            if (iHashCode != -543568185) {
                if (iHashCode == -95037569 && type.equals("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL")) {
                    Bundle data = beginCreateCredentialRequest.getData();
                    data.getClass();
                    CallingAppInfo callingAppInfo = beginCreateCredentialRequest.getCallingAppInfo();
                    if (callingAppInfo != null) {
                        String packageName = callingAppInfo.getPackageName();
                        packageName.getClass();
                        callingAppInfo.getSigningInfo().getClass();
                        callingAppInfo.getOrigin();
                        if (packageName.length() <= 0) {
                            throw new IllegalArgumentException("packageName must not be empty");
                        }
                    }
                    try {
                        String string = data.getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON");
                        data.getByteArray("androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH");
                        string.getClass();
                        cj0 cj0Var = new cj0();
                        if (string.length() != 0) {
                            try {
                                new JSONObject(string);
                                data.putString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON", string);
                                return cj0Var;
                            } catch (Exception unused) {
                            }
                        }
                        throw new IllegalArgumentException("requestJson must not be empty, and must be a valid JSON");
                    } catch (Exception unused2) {
                        throw new FrameworkClassParsingException();
                    }
                }
            } else if (type.equals("android.credentials.TYPE_PASSWORD_CREDENTIAL")) {
                beginCreateCredentialRequest.getData().getClass();
                CallingAppInfo callingAppInfo2 = beginCreateCredentialRequest.getCallingAppInfo();
                if (callingAppInfo2 != null) {
                    String packageName2 = callingAppInfo2.getPackageName();
                    packageName2.getClass();
                    callingAppInfo2.getSigningInfo().getClass();
                    callingAppInfo2.getOrigin();
                    if (packageName2.length() <= 0) {
                        throw new IllegalArgumentException("packageName must not be empty");
                    }
                }
                try {
                    return new cj0();
                } catch (Exception unused3) {
                    throw new FrameworkClassParsingException();
                }
            }
            String type2 = beginCreateCredentialRequest.getType();
            type2.getClass();
            Bundle data2 = beginCreateCredentialRequest.getData();
            data2.getClass();
            CallingAppInfo callingAppInfo3 = beginCreateCredentialRequest.getCallingAppInfo();
            if (callingAppInfo3 != null) {
                String packageName3 = callingAppInfo3.getPackageName();
                packageName3.getClass();
                callingAppInfo3.getSigningInfo().getClass();
                callingAppInfo3.getOrigin();
                if (packageName3.length() <= 0) {
                    throw new IllegalArgumentException("packageName must not be empty");
                }
            }
            return new cj0(type2, data2);
        } catch (FrameworkClassParsingException unused4) {
            String type3 = beginCreateCredentialRequest.getType();
            type3.getClass();
            Bundle data3 = beginCreateCredentialRequest.getData();
            data3.getClass();
            CallingAppInfo callingAppInfo4 = beginCreateCredentialRequest.getCallingAppInfo();
            if (callingAppInfo4 != null) {
                String packageName4 = callingAppInfo4.getPackageName();
                packageName4.getClass();
                callingAppInfo4.getSigningInfo().getClass();
                callingAppInfo4.getOrigin();
                if (packageName4.length() <= 0) {
                    zg0.p("packageName must not be empty");
                    return null;
                }
            }
            return new cj0(type3, data3);
        }
    }

    public static yy5 c(BeginGetCredentialRequest beginGetCredentialRequest) throws FrameworkClassParsingException {
        dj0 dj0Var;
        dj0 dj0Var2;
        Object objT0;
        beginGetCredentialRequest.getClass();
        ArrayList arrayList = new ArrayList();
        List<BeginGetCredentialOption> beginGetCredentialOptions = beginGetCredentialRequest.getBeginGetCredentialOptions();
        beginGetCredentialOptions.getClass();
        Iterator<T> it = beginGetCredentialOptions.iterator();
        while (true) {
            if (!it.hasNext()) {
                CallingAppInfo callingAppInfo = beginGetCredentialRequest.getCallingAppInfo();
                if (callingAppInfo != null) {
                    String packageName = callingAppInfo.getPackageName();
                    packageName.getClass();
                    callingAppInfo.getSigningInfo().getClass();
                    callingAppInfo.getOrigin();
                    if (packageName.length() <= 0) {
                        zg0.p("packageName must not be empty");
                        return null;
                    }
                }
                return new yy5(5);
            }
            BeginGetCredentialOption beginGetCredentialOption = (BeginGetCredentialOption) it.next();
            String id = beginGetCredentialOption.getId();
            id.getClass();
            String type = beginGetCredentialOption.getType();
            type.getClass();
            Bundle candidateQueryData = beginGetCredentialOption.getCandidateQueryData();
            candidateQueryData.getClass();
            if (type.equals("android.credentials.TYPE_PASSWORD_CREDENTIAL")) {
                ArrayList<String> stringArrayList = candidateQueryData.getStringArrayList("androidx.credentials.BUNDLE_KEY_ALLOWED_USER_IDS");
                if (stringArrayList == null || (objT0 = CollectionsKt.t0(stringArrayList)) == null) {
                    objT0 = EmptySet.INSTANCE;
                }
                objT0.getClass();
                dj0Var2 = new dj0();
            } else {
                if (type.equals("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL")) {
                    try {
                        String string = candidateQueryData.getString("androidx.credentials.BUNDLE_KEY_REQUEST_JSON");
                        candidateQueryData.getByteArray("androidx.credentials.BUNDLE_KEY_CLIENT_DATA_HASH");
                        string.getClass();
                        dj0Var = new dj0();
                        if (string.length() == 0) {
                            break;
                        }
                        try {
                            new JSONObject(string);
                        } catch (Exception unused) {
                        }
                    } catch (Exception unused2) {
                        throw new FrameworkClassParsingException();
                    }
                } else {
                    dj0Var = new dj0();
                    if (id.length() <= 0) {
                        zg0.p("id should not be empty");
                        return null;
                    }
                    if (type.length() <= 0) {
                        zg0.p("type should not be empty");
                        return null;
                    }
                }
                dj0Var2 = dj0Var;
            }
            arrayList.add(dj0Var2);
        }
        throw new IllegalArgumentException("requestJson must not be empty, and must be a valid JSON");
    }

    public static ib9 d(ClearCredentialStateRequest clearCredentialStateRequest) {
        clearCredentialStateRequest.getClass();
        String packageName = clearCredentialStateRequest.getCallingAppInfo().getPackageName();
        packageName.getClass();
        clearCredentialStateRequest.getCallingAppInfo().getSigningInfo().getClass();
        clearCredentialStateRequest.getCallingAppInfo().getOrigin();
        if (packageName.length() > 0) {
            return new ib9(15);
        }
        zg0.p("packageName must not be empty");
        return null;
    }

    public static final void e(Activity activity) {
        activity.getClass();
        activity.finish();
        i(activity);
    }

    public static final void f(Activity activity) {
        if (activity == null) {
            return;
        }
        try {
            e(activity);
            Unit unit = Unit.a;
        } catch (Throwable unused) {
        }
    }

    public static final void g(AdActivity adActivity) {
        adActivity.requestWindowFeature(1);
        Window window = adActivity.getWindow();
        if (window != null) {
            window.addFlags(128);
        }
    }

    public static float h(BackEvent backEvent) {
        backEvent.getClass();
        return backEvent.getProgress();
    }

    public static final void i(Activity activity) {
        activity.getClass();
        if (Build.VERSION.SDK_INT >= 34) {
            try {
                activity.overrideActivityTransition(0, 0, 0, 0);
                activity.overrideActivityTransition(1, 0, 0, 0);
                return;
            } catch (Throwable unused) {
            }
        }
        try {
            activity.overridePendingTransition(0, 0);
            Unit unit = Unit.a;
        } catch (Throwable unused2) {
        }
    }

    public static void j(ActivityOptions activityOptions) {
        activityOptions.setShareIdentityEnabled(false);
    }

    public static void k(SurfaceView surfaceView) {
        surfaceView.setSurfaceLifecycle(2);
    }

    public static int l(BackEvent backEvent) {
        backEvent.getClass();
        return backEvent.getSwipeEdge();
    }

    public static float m(BackEvent backEvent) {
        backEvent.getClass();
        return backEvent.getTouchX();
    }

    public static float n(BackEvent backEvent) {
        backEvent.getClass();
        return backEvent.getTouchY();
    }
}
