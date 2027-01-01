package defpackage;

import android.app.Activity;
import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.tiktok.util.UrlConst;
import io.bidmachine.Executable;
import io.bidmachine.SimpleContextProvider;
import io.bidmachine.util.e;
import java.io.Closeable;
import java.io.OutputStream;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class rya {
    public static final Handler b;
    public static final qp5 c;
    public static String e;
    public static String f;
    public static final Handler a = new Handler(Looper.getMainLooper());
    public static final char[] d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    static {
        HandlerThread handlerThread = new HandlerThread("BackgroundHandlerThread");
        handlerThread.start();
        b = new Handler(handlerThread.getLooper());
        c = new qp5(new gha(29));
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception e2) {
                az5.i(e2);
            }
        }
    }

    public static Float b(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Float.valueOf(((Number) obj).floatValue());
        }
        String string = obj.toString();
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            return Float.valueOf(Float.parseFloat(string));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Context c(Context context, FrameLayout frameLayout) {
        Activity activity = new SimpleContextProvider(context).getActivity();
        if (activity != null) {
            return activity;
        }
        if (frameLayout == null) {
            return context;
        }
        View viewE = e.e(frameLayout);
        return viewE != null ? viewE.getContext() : frameLayout.getContext();
    }

    public static void d(OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.flush();
            } catch (Exception e2) {
                az5.i(e2);
            }
        }
    }

    public static String e(String str) {
        byte[] bArrDigest;
        byte[] bytes = str.getBytes();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            messageDigest.update(bytes);
            bArrDigest = messageDigest.digest();
        } catch (NoSuchAlgorithmException e2) {
            az5.i(e2);
            bArrDigest = null;
        }
        return new BigInteger(bArrDigest).abs().toString(36);
    }

    public static String f(Context context) {
        if (f == null) {
            try {
                String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
                if (str != null) {
                    f = str;
                }
            } catch (Exception e2) {
                az5.i(e2);
            }
        }
        return f;
    }

    public static ConnectivityManager g(Context context) {
        if (!j(context, "android.permission.ACCESS_NETWORK_STATE")) {
            az5.e(new gha(28));
            return null;
        }
        try {
            return (ConnectivityManager) context.getSystemService("connectivity");
        } catch (Throwable th) {
            az5.i(th);
            return null;
        }
    }

    public static void h(Object obj, Executable executable) {
        if (obj != null) {
            executable.execute(obj);
        }
    }

    public static boolean i(String str) {
        return str.startsWith("http://") || str.startsWith(UrlConst.HTTPS);
    }

    public static boolean j(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return context.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void k(Runnable runnable) {
        Looper looperMyLooper = Looper.myLooper();
        Handler handler = b;
        if (looperMyLooper == handler.getLooper()) {
            runnable.run();
        } else {
            handler.post(runnable);
        }
    }

    public static void l(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            a.post(runnable);
        }
    }

    public static HashMap m(JSONObject jSONObject) {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if (objOpt != null) {
                map.put(next, objOpt.toString());
            }
        }
        return map;
    }

    public static String n(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        if (bArr.length == 0) {
            return "";
        }
        char[] cArr = new char[(bArr.length * 3) - 1];
        int i2 = 0;
        for (int i3 = 0; i3 < bArr.length; i3++) {
            byte b2 = bArr[i3];
            char[] cArr2 = d;
            cArr[i2] = cArr2[(b2 & 255) >>> 4];
            int i4 = i2 + 2;
            cArr[i2 + 1] = cArr2[b2 & 15];
            if (i3 < bArr.length - 1) {
                i2 += 3;
                cArr[i4] = ':';
            } else {
                i2 = i4;
            }
        }
        return new String(cArr);
    }
}
