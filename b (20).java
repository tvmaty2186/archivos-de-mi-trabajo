package razerdp.util.log;

import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import defpackage.ij6;
import defpackage.in7;
import defpackage.yz0;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class b {
    public static final AtomicBoolean a = new AtomicBoolean(false);

    public static void a(String str, Object... objArr) {
        f(PopupLog$LogMethod.d, str, objArr);
    }

    public static void b(String str, Object... objArr) {
        f(PopupLog$LogMethod.e, str, objArr);
    }

    public static String c(Object... objArr) {
        String fileName;
        String str;
        String strValueOf;
        StringBuilder sb = new StringBuilder();
        if (objArr.length > 1) {
            sb.append(" {  ");
        }
        int i2 = 0;
        for (Object obj : objArr) {
            sb.append("params【");
            sb.append(i2);
            sb.append("】 = ");
            if (obj instanceof String) {
                strValueOf = (String) obj;
            } else if (obj instanceof Throwable) {
                Throwable th = (Throwable) obj;
                StringWriter stringWriter = new StringWriter();
                PrintWriter printWriter = new PrintWriter(stringWriter);
                th.printStackTrace(printWriter);
                for (Throwable cause = th.getCause(); cause != null; cause = cause.getCause()) {
                    cause.printStackTrace(printWriter);
                }
                strValueOf = stringWriter.toString();
                printWriter.close();
            } else if (obj instanceof List) {
                strValueOf = in7.m0((List) obj);
            } else if (obj instanceof Map) {
                Map map = (Map) obj;
                if (map.isEmpty()) {
                    strValueOf = "map is empty";
                } else {
                    StringBuilder sb2 = new StringBuilder("\n{\n\t");
                    for (Map.Entry entry : map.entrySet()) {
                        sb2.append(String.format("\t%1$s : %2$s", String.valueOf(entry.getKey()), String.valueOf(entry.getValue())));
                        sb2.append("\n");
                    }
                    sb2.append("}");
                    strValueOf = sb2.toString();
                }
            } else if (obj instanceof MotionEvent) {
                int action = ((MotionEvent) obj).getAction();
                switch (action) {
                    case 0:
                        strValueOf = "ACTION_DOWN";
                        break;
                    case 1:
                        strValueOf = "ACTION_UP";
                        break;
                    case 2:
                        strValueOf = "ACTION_MOVE";
                        break;
                    case 3:
                        strValueOf = "ACTION_CANCEL";
                        break;
                    case 4:
                        strValueOf = "ACTION_OUTSIDE";
                        break;
                    case 5:
                    case 6:
                    default:
                        int i3 = (65280 & action) >> 8;
                        int i4 = action & 255;
                        if (i4 == 5) {
                            strValueOf = ij6.k(i3, "ACTION_POINTER_DOWN(", ")");
                        } else if (i4 != 6) {
                            strValueOf = Integer.toString(action);
                        } else {
                            strValueOf = ij6.k(i3, "ACTION_POINTER_UP(", ")");
                        }
                        break;
                    case 7:
                        strValueOf = "ACTION_HOVER_MOVE";
                        break;
                    case 8:
                        strValueOf = "ACTION_SCROLL";
                        break;
                    case 9:
                        strValueOf = "ACTION_HOVER_ENTER";
                        break;
                    case 10:
                        strValueOf = "ACTION_HOVER_EXIT";
                        break;
                    case 11:
                        strValueOf = "ACTION_BUTTON_PRESS";
                        break;
                    case 12:
                        strValueOf = "ACTION_BUTTON_RELEASE";
                        break;
                }
            } else {
                strValueOf = String.valueOf(obj);
            }
            sb.append(strValueOf);
            if (i2 < objArr.length - 1) {
                sb.append(" , ");
            }
            i2++;
        }
        if (objArr.length > 1) {
            sb.append("  }");
        }
        String string = sb.toString();
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        int iD = d(stackTrace, b.class);
        int lineNumber = -1;
        StackTraceElement stackTraceElement = (iD == -1 && (iD = d(stackTrace, Logger.class)) == -1 && (iD = d(stackTrace, Log.class)) == -1) ? null : stackTrace[iD];
        if (stackTraceElement != null) {
            fileName = stackTraceElement.getFileName();
            String methodName = stackTraceElement.getMethodName();
            lineNumber = stackTraceElement.getLineNumber();
            str = methodName;
        } else {
            fileName = "unknown";
            str = "unknown";
        }
        StringBuilder sb3 = new StringBuilder("  (");
        if (TextUtils.isEmpty(string)) {
            string = "json为空";
        } else {
            try {
                if (string.startsWith("{")) {
                    string = "\n================JSON================\n" + new JSONObject(string).toString(2) + "\n================JSON================\n";
                } else if (string.startsWith("[")) {
                    string = "\n================JSONARRAY================\n" + new JSONArray(string).toString(4) + "\n================JSONARRAY================\n";
                }
            } catch (JSONException unused) {
            }
        }
        yz0.l(lineNumber, fileName, ":", ") #", sb3);
        return ij6.q(sb3, str, "：\n", string);
    }

    public static int d(StackTraceElement[] stackTraceElementArr, Class cls) {
        int i2 = -1;
        for (int i3 = 0; i3 < stackTraceElementArr.length; i3++) {
            if (!TextUtils.equals(stackTraceElementArr[i3].getClassName(), cls.getName())) {
                if (i2 > -1) {
                    break;
                }
            } else {
                i2 = i3;
            }
        }
        return (i2 == -1 || (i2 = i2 + 1) < stackTraceElementArr.length) ? i2 : stackTraceElementArr.length - 1;
    }

    public static void e(String str, Object... objArr) {
        f(PopupLog$LogMethod.f4034i, str, objArr);
    }

    public static void f(PopupLog$LogMethod popupLog$LogMethod, String str, Object... objArr) {
        if (a.get()) {
            try {
                String strC = c(objArr);
                if (strC.length() <= 4000) {
                    g(popupLog$LogMethod, str, strC);
                    return;
                }
                while (strC.length() > 4000) {
                    strC = strC.replace(strC.substring(0, 4000), "");
                    g(popupLog$LogMethod, str, strC);
                }
                g(popupLog$LogMethod, str, strC);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public static void g(PopupLog$LogMethod popupLog$LogMethod, String str, String str2) {
        int i2;
        if (a.get() && (i2 = a.a[popupLog$LogMethod.ordinal()]) != 1) {
            if (i2 == 2) {
                Log.e(str, str2);
                return;
            }
            if (i2 == 3) {
                Log.i(str, str2);
            } else {
                if (i2 == 4 || i2 == 5) {
                    return;
                }
                Log.i(str, str2);
            }
        }
    }
}
