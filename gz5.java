package defpackage;

import android.app.ActivityManager;
import android.app.Application;
import android.os.Process;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tencent.mars.xlog.Log;
import com.tencent.mars.xlog.Xlog;
import io.bidmachine.protobuf.EventTypeExtended;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class gz5 implements zn4 {
    public final Xlog a;

    public gz5(Application application, String str, String str2) {
        String str3;
        application.getClass();
        str.getClass();
        str2.getClass();
        try {
            System.loadLibrary("c++_shared");
            System.loadLibrary("marsxlog");
            Xlog xlog = new Xlog();
            Log.setLogImp(xlog);
            Log.appenderClose();
            Log.setConsoleLogOpen(false);
            int iMyPid = Process.myPid();
            Object systemService = application.getSystemService("activity");
            systemService.getClass();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) systemService).getRunningAppProcesses();
            if (runningAppProcesses == null) {
                str3 = "";
                break;
            }
            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
            while (true) {
                if (!it.hasNext()) {
                    str3 = "";
                    break;
                }
                ActivityManager.RunningAppProcessInfo next = it.next();
                if (next.pid == iMyPid) {
                    str3 = next.processName;
                    str3.getClass();
                    break;
                }
            }
            Log.appenderOpen(2, 0, str2, str, jl5.h("ReelShort", StringsKt.M(str3, ":", false) ? "_".concat(str3.substring(StringsKt.T(str3, ":", 0, false, 6) + 1)) : ""), 0);
            Log.getImpl().setMaxAliveTime(0L, 864000L);
            zy5 zy5Var = zy5.a;
            zy5.b = this;
            zy5.e = false;
            gz5 gz5Var = zy5.b;
            if (gz5Var != null) {
                synchronized (zy5.f) {
                    try {
                        gz5Var.f("reelshort", "********* Logger ing begin " + zy5.c.size() + "  *********");
                        while (true) {
                            iy iyVar = zy5.c;
                            if (iyVar.isEmpty()) {
                                break;
                            }
                            List listSplit$default = StringsKt__StringsKt.split$default((String) iyVar.removeFirst(), new String[]{"|"}, false, 4, 2, null);
                            if (listSplit$default.size() == 4) {
                                String str4 = (String) listSplit$default.get(0);
                                String str5 = (String) listSplit$default.get(1);
                                String str6 = (String) listSplit$default.get(2);
                                String str7 = str4 + " " + ((String) listSplit$default.get(3));
                                int iHashCode = str5.hashCode();
                                if (iHashCode != 68) {
                                    if (iHashCode != 69) {
                                        if (iHashCode == 73 && str5.equals("I")) {
                                            gz5Var.f(str6, str7);
                                        } else {
                                            gz5Var.f(str6, str7);
                                        }
                                    } else if (str5.equals("E")) {
                                        gz5Var.d(str6, str7);
                                    } else {
                                        gz5Var.f(str6, str7);
                                    }
                                } else if (str5.equals("D")) {
                                    str6.getClass();
                                    if (str7.length() > 2048) {
                                        i(str6, str7, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D);
                                    } else {
                                        Log.d(str6, str7);
                                    }
                                } else {
                                    gz5Var.f(str6, str7);
                                }
                            }
                        }
                        gz5Var.f("reelshort", "********* Logger ing end  " + Thread.currentThread().getId() + ", *********");
                        Unit unit = Unit.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            Log.i("LogManager", "LoggerImpl init su");
            this.a = xlog;
        } catch (Error e) {
            e.printStackTrace();
            zy5 zy5Var2 = zy5.a;
            zy5.e = false;
        } catch (Exception e2) {
            e2.printStackTrace();
            zy5 zy5Var3 = zy5.a;
            zy5.e = false;
        }
    }

    public static void i(String str, String str2, String str3) {
        String str4;
        int iHashCode = str3.hashCode();
        if (iHashCode != 100) {
            int i2 = 0;
            if (iHashCode == 101) {
                if (str3.equals("e")) {
                    int iMin = Math.min((str2.length() + EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE) / 512, 8);
                    while (i2 < iMin) {
                        int i3 = i2 * 512;
                        String strSubstring = str2.substring(i3, Math.min(i3 + 512, str2.length()));
                        i2++;
                        StringBuilder sbM = jl5.m(i2, iMin, "[", "/", "] ");
                        sbM.append(strSubstring);
                        Log.e(str, sbM.toString());
                    }
                    return;
                }
                return;
            }
            if (iHashCode == 105) {
                if (str3.equals("i")) {
                    int iMin2 = Math.min((str2.length() + EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE) / 512, 2);
                    while (i2 < iMin2) {
                        int i4 = i2 * 512;
                        String strSubstring2 = str2.substring(i4, Math.min(i4 + 512, str2.length()));
                        i2++;
                        StringBuilder sbM2 = jl5.m(i2, iMin2, "[", "/", "] ");
                        sbM2.append(strSubstring2);
                        Log.i(str, sbM2.toString());
                    }
                    return;
                }
                return;
            }
            if (iHashCode != 118) {
                if (iHashCode == 119 && str3.equals("w")) {
                    int iMin3 = Math.min((str2.length() + EventTypeExtended.EVENT_TYPE_EXTENDED_AD_EXPIRED_VALUE) / 512, 8);
                    while (i2 < iMin3) {
                        int i5 = i2 * 512;
                        String strSubstring3 = str2.substring(i5, Math.min(i5 + 512, str2.length()));
                        i2++;
                        StringBuilder sbM3 = jl5.m(i2, iMin3, "[", "/", "] ");
                        sbM3.append(strSubstring3);
                        Log.w(str, sbM3.toString());
                    }
                    return;
                }
                return;
            }
            str4 = "v";
        } else {
            str4 = DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D;
        }
        str3.equals(str4);
    }

    public final void d(String str, String str2) {
        str.getClass();
        if (str2 != null) {
            if (str2.length() > 512) {
                i(str, str2, "e");
            } else {
                Log.e(str, str2);
            }
        }
    }

    public final void e() {
        if (this.a != null) {
            Log.appenderFlush();
        }
    }

    public final void f(String str, String str2) {
        str.getClass();
        if (str2 != null) {
            if (str2.length() > 512) {
                i(str, str2, "i");
            } else {
                Log.i(str, str2);
            }
        }
    }

    public final void g(String str, Throwable th) {
        Log.e(str, android.util.Log.getStackTraceString(th));
    }

    public final void h(String str, String str2) {
        if (str2.length() > 512) {
            i(str, str2, "w");
        } else {
            Log.w(str, str2);
        }
    }
}
