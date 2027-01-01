package org.brotli.dec;

import defpackage.j72;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class a {
    public InputStream d;
    public boolean e;
    public long f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3839h;
    public final byte[] a = new byte[4160];
    public final int[] b = new int[1040];
    public final j72 c = new j72(23, false);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3840i = 0;

    public static void a(a aVar, boolean z) {
        if (aVar.e) {
            int i2 = ((aVar.f3839h << 2) + ((aVar.g + 7) >> 3)) - 8;
            int i3 = aVar.f3840i;
            if (i2 > i3) {
                d.a("Read after end");
            } else {
                if (!z || i2 == i3) {
                    return;
                }
                d.a("Unused bytes after end");
            }
        }
    }

    public static void b(a aVar) {
        int i2 = aVar.g;
        if (i2 >= 32) {
            int[] iArr = aVar.b;
            int i3 = aVar.f3839h;
            aVar.f3839h = i3 + 1;
            aVar.f = (((long) iArr[i3]) << 32) | (aVar.f >>> 32);
            aVar.g = i2 - 32;
        }
    }

    public static int c(a aVar) {
        return (aVar.e ? (aVar.f3840i + 3) >> 2 : 1024) - aVar.f3839h;
    }

    public static int d(a aVar, int i2) {
        b(aVar);
        long j = aVar.f;
        int i3 = aVar.g;
        int i4 = ((int) (j >>> i3)) & ((1 << i2) - 1);
        aVar.g = i3 + i2;
        return i4;
    }

    public static void e(a aVar) {
        int i2 = aVar.f3839h;
        byte[] bArr = aVar.a;
        if (i2 <= 1015) {
            return;
        }
        if (aVar.e) {
            if (c(aVar) >= -2) {
                return;
            }
            d.a("No more input");
            return;
        }
        int i3 = i2 << 2;
        int i4 = 4096 - i3;
        System.arraycopy(bArr, i3, bArr, 0, i4);
        aVar.f3839h = 0;
        while (i4 < 4096) {
            try {
                int i5 = aVar.d.read(bArr, i4, 4096 - i4);
                if (i5 <= 0) {
                    aVar.e = true;
                    aVar.f3840i = i4;
                    i4 += 3;
                    break;
                }
                i4 += i5;
            } catch (IOException e) {
                throw new BrotliRuntimeException("Failed to read input", e);
            }
        }
        j72 j72Var = aVar.c;
        int i6 = i4 >> 2;
        for (int i7 = 0; i7 < i6; i7++) {
            int[] iArr = (int[]) j72Var.c;
            byte[] bArr2 = (byte[]) j72Var.b;
            int i8 = i7 * 4;
            iArr[i7] = ((bArr2[i8 + 3] & 255) << 24) | (bArr2[i8] & 255) | ((bArr2[i8 + 1] & 255) << 8) | ((bArr2[i8 + 2] & 255) << 16);
        }
    }
}
