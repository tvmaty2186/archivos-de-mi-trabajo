package com.facebook.imagepipeline.nativecode;

import android.graphics.ColorSpace;
import com.facebook.common.internal.ImmutableList;
import com.facebook.imageformat.b;
import com.facebook.imageformat.c;
import defpackage.a0b;
import defpackage.bh6;
import defpackage.bh7;
import defpackage.dw8;
import defpackage.eb1;
import defpackage.fu4;
import defpackage.gf8;
import defpackage.hw6;
import defpackage.l09;
import defpackage.o83;
import defpackage.qx2;
import defpackage.wi5;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@qx2
public class NativeJpegTranscoder implements fu4 {
    public boolean a;
    public int b;
    public boolean c;

    public static void d(InputStream inputStream, bh6 bh6Var, int i2, int i3, int i4) throws IOException {
        hw6.a0();
        gf8.h(Boolean.valueOf(i3 >= 1));
        gf8.h(Boolean.valueOf(i3 <= 16));
        gf8.h(Boolean.valueOf(i4 >= 0));
        gf8.h(Boolean.valueOf(i4 <= 100));
        ImmutableList immutableList = wi5.a;
        gf8.h(Boolean.valueOf(i2 >= 0 && i2 <= 270 && i2 % 90 == 0));
        gf8.i("no transformation requested", (i3 == 8 && i2 == 0) ? false : true);
        nativeTranscodeJpeg(inputStream, bh6Var, i2, i3, i4);
    }

    public static void e(InputStream inputStream, bh6 bh6Var, int i2, int i3, int i4) throws IOException {
        boolean z;
        hw6.a0();
        gf8.h(Boolean.valueOf(i3 >= 1));
        gf8.h(Boolean.valueOf(i3 <= 16));
        gf8.h(Boolean.valueOf(i4 >= 0));
        gf8.h(Boolean.valueOf(i4 <= 100));
        ImmutableList immutableList = wi5.a;
        switch (i2) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                z = true;
                break;
            default:
                z = false;
                break;
        }
        gf8.h(Boolean.valueOf(z));
        gf8.i("no transformation requested", (i3 == 8 && i2 == 1) ? false : true);
        nativeTranscodeJpegWithExifOrientation(inputStream, bh6Var, i2, i3, i4);
    }

    @qx2
    private static native void nativeTranscodeJpeg(InputStream inputStream, OutputStream outputStream, int i2, int i3, int i4) throws IOException;

    @qx2
    private static native void nativeTranscodeJpegWithExifOrientation(InputStream inputStream, OutputStream outputStream, int i2, int i3, int i4) throws IOException;

    @Override // defpackage.fu4
    public final boolean a(o83 o83Var, l09 l09Var, dw8 dw8Var) {
        if (l09Var == null) {
            l09Var = l09.c;
        }
        return wi5.c(l09Var, dw8Var, o83Var, this.a) < 8;
    }

    @Override // defpackage.fu4
    public final a0b b(o83 o83Var, bh6 bh6Var, l09 l09Var, dw8 dw8Var, ColorSpace colorSpace) {
        Integer num = 85;
        if (l09Var == null) {
            l09Var = l09.c;
        }
        int iO = bh7.o(l09Var, dw8Var, o83Var, this.b);
        try {
            int iC = wi5.c(l09Var, dw8Var, o83Var, this.a);
            int iMax = Math.max(1, 8 / iO);
            if (this.c) {
                iC = iMax;
            }
            InputStream inputStreamH = o83Var.h();
            ImmutableList immutableList = wi5.a;
            o83Var.s();
            if (immutableList.contains(Integer.valueOf(o83Var.d))) {
                int iA = wi5.a(l09Var, o83Var);
                gf8.l(inputStreamH, "Cannot transcode from null input stream!");
                e(inputStreamH, bh6Var, iA, iC, num.intValue());
            } else {
                int iB = wi5.b(l09Var, o83Var);
                gf8.l(inputStreamH, "Cannot transcode from null input stream!");
                d(inputStreamH, bh6Var, iB, iC, num.intValue());
            }
            eb1.b(inputStreamH);
            return new a0b(iO != 1 ? 0 : 1, 3);
        } catch (Throwable th) {
            eb1.b(null);
            throw th;
        }
    }

    @Override // defpackage.fu4
    public final boolean c(c cVar) {
        return cVar == b.a;
    }

    @Override // defpackage.fu4
    public final String getIdentifier() {
        return "NativeJpegTranscoder";
    }
}
