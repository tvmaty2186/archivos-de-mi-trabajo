package com.vungle.ads.internal.util;

import android.content.Context;
import android.os.Build;
import android.webkit.URLUtil;
import defpackage.mm3;
import defpackage.um3;
import defpackage.vm3;
import java.io.File;
import kotlin.io.FileWalkDirection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class z {
    public static long a(Context context) {
        long length;
        context.getClass();
        long length2 = 0;
        try {
            File file = new File(context.getApplicationInfo().dataDir, "app_webview");
            if (file.exists() && file.exists()) {
                mm3 mm3Var = new mm3(um3.j(file, FileWalkDirection.TOP_DOWN));
                length = 0;
                while (mm3Var.hasNext()) {
                    File file2 = (File) mm3Var.next();
                    if (file2.isFile()) {
                        length += file2.length();
                    }
                }
            } else {
                length = 0;
            }
            try {
                File cacheDir = context.getCacheDir();
                if (!cacheDir.exists()) {
                    return length;
                }
                File fileP = vm3.p(cacheDir, "webviewCache");
                if (fileP.exists()) {
                    mm3 mm3Var2 = new mm3(um3.j(fileP, FileWalkDirection.TOP_DOWN));
                    while (mm3Var2.hasNext()) {
                        File file3 = (File) mm3Var2.next();
                        if (file3.isFile()) {
                            length2 += file3.length();
                        }
                    }
                }
                return length + length2;
            } catch (Exception e) {
                e = e;
                length2 = length;
                boolean z = u.a;
                StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Error reading WebView data size: ");
                sbA.append(e.getMessage());
                t.b("WebViewSize", sbA.toString());
                return length2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    public static boolean a() {
        return Build.VERSION.SDK_INT < 25;
    }

    public static boolean a(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return URLUtil.isHttpsUrl(str) || URLUtil.isHttpUrl(str);
    }
}
