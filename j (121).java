package com.mbridge.msdk.config.component.common.express.operator;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.q0;
import defpackage.js1;
import defpackage.qub;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class j {
    private final com.mbridge.msdk.config.component.common.express.operator.parts.c a;

    public j(com.mbridge.msdk.config.component.common.express.operator.parts.c cVar) {
        this.a = cVar;
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a a(Object obj) {
        int i2;
        int i3 = 0;
        if (obj instanceof List) {
            List list = (List) obj;
            String strValueOf = String.valueOf(list.get(0));
            String strValueOf2 = list.size() > 1 ? String.valueOf(list.get(1)) : "1";
            if (TextUtils.isEmpty(strValueOf) || strValueOf.equalsIgnoreCase("null")) {
                return com.mbridge.msdk.config.component.common.express.operator.parts.a.a("");
            }
            if (TextUtils.isEmpty(strValueOf2) || strValueOf2.equalsIgnoreCase("null")) {
                i2 = 1;
            } else {
                try {
                    i2 = Integer.parseInt(strValueOf2);
                } catch (Throwable unused) {
                    i2 = 1;
                }
            }
            i3 = !TextUtils.isEmpty(i2 == 1 ? com.mbridge.msdk.config.component.common.file.a.c(strValueOf) : com.mbridge.msdk.config.component.common.file.a.g(strValueOf)) ? 1 : 0;
        }
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(Integer.valueOf(i3));
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a b(String str, Object obj, Object obj2) {
        try {
            if (com.mbridge.msdk.config.component.common.util.c.c("870").equals(str)) {
                return a(obj2);
            }
            if (com.mbridge.msdk.config.component.common.util.c.c("901").equals(str)) {
                return b(obj2);
            }
            File file = new File(String.valueOf(obj));
            if (!file.exists()) {
                return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
            }
            if (!com.mbridge.msdk.config.component.common.util.c.c("871").equals(str) && !com.mbridge.msdk.config.component.common.util.c.c("872").equals(str)) {
                if (com.mbridge.msdk.config.component.common.util.c.c("873").equals(str)) {
                    return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(Long.valueOf(file.length()));
                }
                if (com.mbridge.msdk.config.component.common.util.c.c("874").equals(str)) {
                    return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(a(file));
                }
                q0.b("OperatorFile", "Unknown file operation: " + str);
                return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
            }
            return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(Long.valueOf(file.lastModified()));
        } catch (Exception e) {
            StringBuilder sbO = js1.o("Error handling file operation: ", str, ", ");
            sbO.append(e.getMessage());
            q0.b("OperatorFile", sbO.toString(), e);
            return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
        }
    }

    public com.mbridge.msdk.config.component.common.express.operator.parts.a a(String str, Object obj, Object obj2) {
        if (TextUtils.isEmpty(str)) {
            return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
        }
        if (a(str)) {
            return b(str, obj, obj2);
        }
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    }

    private String a(File file) {
        int i2;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            byte[] bArr = new byte[8192];
            FileInputStream fileInputStream = new FileInputStream(file);
            while (true) {
                int i3 = fileInputStream.read(bArr);
                if (i3 == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i3);
            }
            fileInputStream.close();
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(Integer.toString((b & 255) + 256, 16).substring(1));
            }
            return sb.toString();
        } catch (Exception e) {
            qub.s(e, new StringBuilder("Calculate MD5 error: "), "OperatorFile");
            return null;
        }
    }

    private boolean a(String str) {
        return str.equals(com.mbridge.msdk.config.component.common.util.c.c("870")) || str.equals(com.mbridge.msdk.config.component.common.util.c.c("871")) || str.equals(com.mbridge.msdk.config.component.common.util.c.c("872")) || str.equals(com.mbridge.msdk.config.component.common.util.c.c("873")) || str.equals(com.mbridge.msdk.config.component.common.util.c.c("874")) || str.equals(com.mbridge.msdk.config.component.common.util.c.c("901"));
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0060  */
    private com.mbridge.msdk.config.component.common.express.operator.parts.a b(Object obj) {
        String strG;
        String strValueOf;
        int i2;
        if (obj instanceof List) {
            List list = (List) obj;
            String strValueOf2 = String.valueOf(list.get(0));
            if (list.size() > 1) {
                strValueOf = String.valueOf(list.get(1));
            } else {
                strValueOf = "1";
            }
            if (!TextUtils.isEmpty(strValueOf2) && !strValueOf2.equalsIgnoreCase("null")) {
                if (TextUtils.isEmpty(strValueOf) || strValueOf.equalsIgnoreCase("null")) {
                    i2 = 1;
                } else {
                    try {
                        i2 = Integer.parseInt(strValueOf);
                    } catch (Throwable unused) {
                        i2 = 1;
                    }
                }
                if (i2 == 1) {
                    String strConcat = "template".concat("/").concat(strValueOf2);
                    if (com.mbridge.msdk.config.component.common.file.a.j(strConcat)) {
                        strG = "assets://".concat(strConcat);
                    } else {
                        strG = "";
                    }
                } else {
                    strG = com.mbridge.msdk.config.component.common.file.a.g(strValueOf2);
                }
            } else {
                return com.mbridge.msdk.config.component.common.express.operator.parts.a.a("");
            }
        } else {
            strG = "";
        }
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(TextUtils.isEmpty(strG) ? "" : strG);
    }
}
