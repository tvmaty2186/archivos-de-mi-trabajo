package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.vungle.ads.internal.protos.Sdk;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dZ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1703dZ {
    public static byte[] A00;
    public static String[] A01 = {"4URjdcTGi", "po9yLUIJbjuRtvjPhj4uP8cF498HgQ7z", "A5AHd5fBub1PIS7BLeiOb31fcQ17YwU8", "7guNTFBtCQQPAQraYFx6g1j01ajqBsWs", "X9RV0REptiddGsEup40thUtqdeB8esnY", "0C3GUy", "3nXE0n0RsgZda9T4UBJMMBhHqECNX4hJ", "fMU9hpupPxlpGPmSXOlz6ZuRTfjSB1qP"};

    public static String A04(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 61);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A00 = new byte[]{46, 33, 36, 45, 114, 103, 103};
    }

    static {
        A06();
    }

    public static int A00(BitmapFactory.Options options, int halfWidth, int i2) {
        int width = options.outHeight;
        int height = options.outWidth;
        int halfHeight = 1;
        if (width > i2 || height > halfWidth) {
            int inSampleSize = width / 2;
            int width2 = height / 2;
            while (inSampleSize / halfHeight >= i2 && width2 / halfHeight >= halfWidth) {
                halfHeight *= 2;
            }
        }
        return halfHeight;
    }

    public static Bitmap A01(InputStream inputStream, int i2, int i3) throws IOException {
        C1704da c1704da = new C1704da(inputStream);
        c1704da.mark(8192);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeStream(c1704da, null, options);
        c1704da.reset();
        if (!c1704da.A00()) {
            options.inSampleSize = A00(options, i2, i3);
            options.inJustDecodeBounds = false;
            return BitmapFactory.decodeStream(c1704da, null, options);
        }
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(c1704da);
        String[] strArr = A01;
        if (strArr[1].charAt(6) == strArr[3].charAt(6)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A01;
        strArr2[1] = "xOKPhJohz1vwkifwSHBqQxwaG6oYsLRa";
        strArr2[3] = "yZ4TeTLFGP8GfQlVKCBWTEY5EmutY3CM";
        return bitmapDecodeStream;
    }

    public static Bitmap A02(String str, int i2, int i3) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        options.inSampleSize = A00(options, i2, i3);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeFile(str, options);
    }

    public static Bitmap A03(String str, int i2, int i3, boolean z) throws IOException {
        try {
            FileInputStream fileInputStream = new FileInputStream(new File(str));
            if (i2 > 0 && i3 > 0) {
                if (z) {
                    Bitmap bitmapA01 = A01(fileInputStream, i2, i3);
                    A07(fileInputStream);
                    return bitmapA01;
                }
                Bitmap bitmapA02 = A02(str, i2, i3);
                A07(fileInputStream);
                return bitmapA02;
            }
            Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(fileInputStream);
            A07(fileInputStream);
            return bitmapDecodeStream;
        } catch (Throwable th) {
            A07(null);
            throw th;
        }
    }

    public static String A05(File file) {
        if (file != null) {
            return A04(0, 7, Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE) + file.getPath();
        }
        return null;
    }

    public static void A07(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }
}
