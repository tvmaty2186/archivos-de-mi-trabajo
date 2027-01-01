package com.bytedance.sdk.component.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import com.mbridge.msdk.foundation.tools.SameMD5;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class sya {
    private static HashMap<String, ArrayList<String>> ycx = new HashMap<>();

    public static ArrayList<String> ycx(Context context, String str) {
        ArrayList<String> arrayList = null;
        if (context != null && str != null) {
            String packageName = context.getPackageName();
            if (packageName == null) {
                return null;
            }
            if (ycx.get(str) != null) {
                return ycx.get(str);
            }
            arrayList = new ArrayList<>();
            try {
                Signature[] signatureArrZb = zb(context, packageName);
                if (signatureArrZb != null) {
                    for (Signature signature : signatureArrZb) {
                        String strYcx = "error!";
                        if (SameMD5.TAG.equals(str)) {
                            strYcx = ycx(signature, SameMD5.TAG);
                        } else if ("SHA1".equals(str)) {
                            strYcx = ycx(signature, "SHA1");
                        } else if ("SHA256".equals(str)) {
                            strYcx = ycx(signature, "SHA256");
                        }
                        arrayList.add(strYcx);
                    }
                }
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "ev49pgq7Z86OTQ==", "XOs5pgq7Z+6OTNg=", 57);
            }
            ycx.put(str, arrayList);
        }
        return arrayList;
    }

    private static Signature[] zb(Context context, String str) {
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                SigningInfo signingInfo = context.getPackageManager().getPackageInfo(str, PackageManager.PackageInfoFlags.of(134217728L)).signingInfo;
                if (signingInfo != null) {
                    return signingInfo.getApkContentsSigners();
                }
                return null;
            }
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 64);
            if (packageInfo != null) {
                return packageInfo.signatures;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static String ycx(Context context) {
        StringBuilder sb = new StringBuilder();
        ArrayList<String> arrayListYcx = ycx(context, "SHA1");
        if (arrayListYcx != null && arrayListYcx.size() != 0) {
            for (int i2 = 0; i2 < arrayListYcx.size(); i2++) {
                sb.append(arrayListYcx.get(i2));
                if (i2 < arrayListYcx.size() - 1) {
                    sb.append(",");
                }
            }
        }
        return sb.toString();
    }

    private static String ycx(Signature signature, String str) {
        byte[] byteArray = signature.toByteArray();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            if (messageDigest == null) {
                return "error!";
            }
            byte[] bArrDigest = messageDigest.digest(byteArray);
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3).toUpperCase());
                sb.append(":");
            }
            return sb.substring(0, sb.length() - 1).toString();
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "ev49pgq7Z86OTQ==", "XOs5pgq7Z8aUX8VYrgi0LWj6P5wNuw==", 159);
            return "error!";
        }
    }
}
