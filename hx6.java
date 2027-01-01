package defpackage;

import android.content.Context;
import android.os.Handler;
import android.util.Base64;
import android.util.Pair;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.iab.mraid.MraidWebView;
import io.bidmachine.iab.mraid.e;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.net.URLDecoder;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class hx6 {
    public final gx6 a = new gx6();
    public String b;

    public static void a(MraidWebView mraidWebView, String str, Map map) {
        byte b;
        FileInputStream fileInputStreamOpenFileInput;
        switch (str) {
            case "writeFile":
                b = 0;
                break;
            case "writeDefaults":
                b = 1;
                break;
            case "readFile":
                b = 2;
                break;
            case "readDefaults":
                b = 3;
                break;
            default:
                b = -1;
                break;
        }
        FileOutputStream fileOutputStream = null;
        byteArrayOutputStream = null;
        ByteArrayOutputStream byteArrayOutputStream = null;
        fileOutputStream = null;
        switch (b) {
            case 0:
                String str2 = (String) map.get(MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
                String str3 = (String) map.get("data");
                if (e94.g(mraidWebView, str2, str3)) {
                    return;
                }
                try {
                    String strN = d94.n(URLDecoder.decode(str2, C.UTF8_NAME));
                    byte[] bArrDecode = Base64.decode(URLDecoder.decode(str3, C.UTF8_NAME), 2);
                    if (!e94.g(mraidWebView, strN, new String(bArrDecode))) {
                        fileOutputStream = strN.contains("/") ? new FileOutputStream(strN) : mraidWebView.getContext().getApplicationContext().openFileOutput(strN, 0);
                        fileOutputStream.write(bArrDecode);
                        break;
                    }
                    sya.e(fileOutputStream);
                    sya.b(fileOutputStream);
                    return;
                } catch (Throwable th) {
                    try {
                        e94.e(mraidWebView);
                        e.d("NativeStorage", th);
                        return;
                    } finally {
                        sya.e(fileOutputStream);
                        sya.b(fileOutputStream);
                    }
                }
            case 1:
                String str4 = (String) map.get(MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
                String str5 = (String) map.get("data");
                if (e94.g(mraidWebView, str4, str5)) {
                    return;
                }
                try {
                    String strN2 = d94.n(URLDecoder.decode(str4, C.UTF8_NAME));
                    byte[] bArrDecode2 = Base64.decode(URLDecoder.decode(str5, C.UTF8_NAME), 2);
                    String[] strArrSplit = strN2.split("/");
                    Pair pair = new Pair(strArrSplit[0], strArrSplit[1]);
                    if (e94.g(mraidWebView, (String) pair.first, (String) pair.second)) {
                        return;
                    }
                    mraidWebView.getContext().getApplicationContext().getSharedPreferences((String) pair.first, 0).edit().putString((String) pair.second, new String(bArrDecode2)).apply();
                    return;
                } catch (Throwable th2) {
                    e94.e(mraidWebView);
                    e.d("NativeStorage", th2);
                    return;
                }
            case 2:
                String str6 = (String) map.get(MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
                if (e94.g(mraidWebView, str6)) {
                    return;
                }
                try {
                    String strN3 = d94.n(URLDecoder.decode(str6, C.UTF8_NAME));
                    Context applicationContext = mraidWebView.getContext().getApplicationContext();
                    File file = strN3.contains("/") ? new File(strN3) : applicationContext.getFileStreamPath(strN3);
                    if (file != null && file.exists()) {
                        fileInputStreamOpenFileInput = applicationContext.openFileInput(strN3);
                        try {
                            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                            try {
                                byte[] bArr = new byte[8192];
                                if (fileInputStreamOpenFileInput != null) {
                                    while (true) {
                                        int i2 = fileInputStreamOpenFileInput.read(bArr);
                                        if (-1 == i2) {
                                            break;
                                        } else {
                                            byteArrayOutputStream2.write(bArr, 0, i2);
                                        }
                                    }
                                }
                                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                                if (byteArray.length > 0) {
                                    e94.f(mraidWebView, "fireReadFileSuccessEvent", str6, Base64.encodeToString(byteArray, 2));
                                } else {
                                    e94.e(mraidWebView);
                                }
                                sya.b(fileInputStreamOpenFileInput);
                                sya.b(byteArrayOutputStream2);
                                return;
                            } catch (Throwable th3) {
                                th = th3;
                                byteArrayOutputStream = byteArrayOutputStream2;
                                try {
                                    e94.e(mraidWebView);
                                    e.d("NativeStorage", th);
                                    return;
                                } finally {
                                    sya.b(fileInputStreamOpenFileInput);
                                    sya.b(byteArrayOutputStream);
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    }
                    e94.e(mraidWebView);
                    Handler handler = sya.a;
                    return;
                } catch (Throwable th5) {
                    th = th5;
                    fileInputStreamOpenFileInput = null;
                }
                break;
            case 3:
                String str7 = (String) map.get(MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
                if (e94.g(mraidWebView, str7)) {
                    return;
                }
                try {
                    String[] strArrSplit2 = d94.n(URLDecoder.decode(str7, C.UTF8_NAME)).split("/");
                    Pair pair2 = new Pair(strArrSplit2[0], strArrSplit2[1]);
                    if (!e94.g(mraidWebView, (String) pair2.first, (String) pair2.second)) {
                        Object obj = mraidWebView.getContext().getApplicationContext().getSharedPreferences((String) pair2.first, 0).getAll().get(pair2.second);
                        if (obj == null) {
                            e94.e(mraidWebView);
                        } else {
                            String strValueOf = String.valueOf(obj);
                            if (!e94.g(mraidWebView, strValueOf)) {
                                e94.f(mraidWebView, "fireReadDefaultsSuccessEvent", str7, Base64.encodeToString(strValueOf.getBytes(), 2));
                            }
                        }
                    }
                    return;
                } catch (Throwable th6) {
                    e94.e(mraidWebView);
                    e.d("NativeStorage", th6);
                    return;
                }
            default:
                return;
        }
    }
}
