package com.tiktok.open.sdk.core.utils;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.Build;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004J\u001e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\t2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0002J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004J\f\u0010\r\u001a\u00020\u0004*\u00020\u000eH\u0002J\f\u0010\u000f\u001a\u00020\u0004*\u00020\u0010H\u0002¨\u0006\u0011"}, d2 = {"Lcom/tiktok/open/sdk/core/utils/SignatureUtils;", "", "()V", "getCallerSHA256Certificates", "", "context", "Landroid/content/Context;", "pkgName", "getSignatureList", "", "validateSign", "", "sign", "bytesToHex", "", "hashBy256", "Landroid/content/pm/Signature;", "tiktok-open-sdk-core_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class SignatureUtils {

    @NotNull
    public static final SignatureUtils INSTANCE = new SignatureUtils();

    private SignatureUtils() {
    }

    private final String bytesToHex(byte[] bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        char[] cArr2 = new char[bArr.length * 2];
        int length = bArr.length - 1;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                byte b = bArr[i2];
                int i4 = i2 * 2;
                cArr2[i4] = cArr[(b & 255) >>> 4];
                cArr2[i4 + 1] = cArr[b & 15];
                if (i3 > length) {
                    break;
                }
                i2 = i3;
            }
        }
        return new String(cArr2);
    }

    private final List<String> getSignatureList(Context context, String pkgName) {
        PackageManager packageManager = context.getPackageManager();
        int i2 = 0;
        if (Build.VERSION.SDK_INT < 28) {
            Signature[] signatureArr = packageManager.getPackageInfo(pkgName, 64).signatures;
            signatureArr.getClass();
            ArrayList arrayList = new ArrayList(signatureArr.length);
            int length = signatureArr.length;
            while (i2 < length) {
                arrayList.add(signatureArr[i2].toCharsString());
                i2++;
            }
            return arrayList;
        }
        SigningInfo signingInfo = packageManager.getPackageInfo(pkgName, 134217728).signingInfo;
        if (signingInfo.hasMultipleSigners()) {
            Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
            apkContentsSigners.getClass();
            ArrayList arrayList2 = new ArrayList(apkContentsSigners.length);
            int length2 = apkContentsSigners.length;
            while (i2 < length2) {
                arrayList2.add(apkContentsSigners[i2].toCharsString());
                i2++;
            }
            return arrayList2;
        }
        Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
        signingCertificateHistory.getClass();
        ArrayList arrayList3 = new ArrayList(signingCertificateHistory.length);
        int length3 = signingCertificateHistory.length;
        while (i2 < length3) {
            arrayList3.add(signingCertificateHistory[i2].toCharsString());
            i2++;
        }
        return arrayList3;
    }

    private final String hashBy256(Signature signature) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.update(signature.toByteArray());
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest.getClass();
        return bytesToHex(bArrDigest);
    }

    @NotNull
    public final String getCallerSHA256Certificates(@NotNull Context context, @NotNull String pkgName) {
        ArrayList arrayList;
        context.getClass();
        pkgName.getClass();
        PackageManager packageManager = context.getPackageManager();
        int i2 = 0;
        if (Build.VERSION.SDK_INT >= 28) {
            SigningInfo signingInfo = packageManager.getPackageInfo(pkgName, 134217728).signingInfo;
            if (signingInfo.hasMultipleSigners()) {
                Signature[] apkContentsSigners = signingInfo.getApkContentsSigners();
                apkContentsSigners.getClass();
                arrayList = new ArrayList(apkContentsSigners.length);
                int length = apkContentsSigners.length;
                while (i2 < length) {
                    Signature signature = apkContentsSigners[i2];
                    SignatureUtils signatureUtils = INSTANCE;
                    signature.getClass();
                    arrayList.add(signatureUtils.hashBy256(signature));
                    i2++;
                }
            } else {
                Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                signingCertificateHistory.getClass();
                arrayList = new ArrayList(signingCertificateHistory.length);
                int length2 = signingCertificateHistory.length;
                while (i2 < length2) {
                    Signature signature2 = signingCertificateHistory[i2];
                    SignatureUtils signatureUtils2 = INSTANCE;
                    signature2.getClass();
                    arrayList.add(signatureUtils2.hashBy256(signature2));
                    i2++;
                }
            }
        } else {
            Signature[] signatureArr = packageManager.getPackageInfo(pkgName, 64).signatures;
            signatureArr.getClass();
            arrayList = new ArrayList(signatureArr.length);
            int length3 = signatureArr.length;
            while (i2 < length3) {
                Signature signature3 = signatureArr[i2];
                SignatureUtils signatureUtils3 = INSTANCE;
                signature3.getClass();
                arrayList.add(signatureUtils3.hashBy256(signature3));
                i2++;
            }
        }
        return CollectionsKt.U(arrayList, ",", null, null, null, 62);
    }

    public final boolean validateSign(@NotNull Context context, @NotNull String pkgName, @NotNull String sign) {
        context.getClass();
        pkgName.getClass();
        sign.getClass();
        return CollectionsKt.t0(getSignatureList(context, pkgName)).contains(sign);
    }
}
