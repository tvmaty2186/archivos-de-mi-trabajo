package com.facebook.imageutils;

import defpackage.e05;
import defpackage.rpa;
import defpackage.spa;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collection;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001J%\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\b\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/facebook/imageutils/WebpUtil;", "", "Ljava/io/InputStream;", "stream", "Lkotlin/Pair;", "", "getSize", "(Ljava/io/InputStream;)Lkotlin/Pair;", "get2BytesAsInt", "(Ljava/io/InputStream;)I", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class WebpUtil {

    @NotNull
    public static final WebpUtil INSTANCE = new WebpUtil();

    public static boolean a(String str, byte[] bArr) {
        if (bArr.length == str.length()) {
            Iterable intRange = new IntRange(0, bArr.length - 1, 1);
            if (!(intRange instanceof Collection) || !((Collection) intRange).isEmpty()) {
                e05 it = intRange.iterator();
                while (it.c) {
                    int iNextInt = it.nextInt();
                    if (((byte) str.charAt(iNextInt)) != bArr[iNextInt]) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static void b(InputStream inputStream) throws IOException {
        inputStream.read();
        inputStream.read();
        inputStream.read();
        inputStream.read();
    }

    public static Pair c(InputStream inputStream) throws IOException {
        inputStream.skip(7L);
        int i2 = inputStream.read() & 255;
        int i3 = inputStream.read() & 255;
        int i4 = inputStream.read() & 255;
        if (i2 == 157 && i3 == 1 && i4 == 42) {
            return new Pair(Integer.valueOf(get2BytesAsInt(inputStream)), Integer.valueOf(get2BytesAsInt(inputStream)));
        }
        return null;
    }

    public static Pair d(InputStream inputStream) throws IOException {
        b(inputStream);
        if ((inputStream.read() & 255) != 47) {
            return null;
        }
        int i2 = inputStream.read() & 255;
        int i3 = inputStream.read();
        return new Pair(Integer.valueOf((i2 | ((i3 & 63) << 8)) + 1), Integer.valueOf((((inputStream.read() & 15) << 10) | ((inputStream.read() & 255) << 2) | ((i3 & 192) >> 6)) + 1));
    }

    public static Pair e(InputStream inputStream) throws IOException {
        inputStream.skip(8L);
        return new Pair(Integer.valueOf(((inputStream.read() & 255) | ((inputStream.read() & 255) << 8) | ((inputStream.read() & 255) << 16)) + 1), Integer.valueOf((((inputStream.read() & 255) << 16) | ((inputStream.read() & 255) << 8) | (inputStream.read() & 255)) + 1));
    }

    public static final int get2BytesAsInt(@NotNull InputStream stream) throws IOException {
        stream.getClass();
        INSTANCE.getClass();
        return ((stream.read() & 255) << 8) | (stream.read() & 255);
    }

    @Nullable
    public static final Pair<Integer, Integer> getSize(@NotNull InputStream stream) {
        Pair<Integer, Integer> pairC;
        stream.getClass();
        byte[] bArr = new byte[4];
        try {
            try {
                stream.read(bArr);
                INSTANCE.getClass();
                if (a("RIFF", bArr)) {
                    b(stream);
                    stream.read(bArr);
                    if (a("WEBP", bArr)) {
                        stream.read(bArr);
                        StringBuilder sb = new StringBuilder();
                        for (int i2 = 0; i2 < 4; i2++) {
                            short s = bArr[i2];
                            rpa rpaVar = spa.b;
                            sb.append((char) (s & 65535));
                        }
                        String string = sb.toString();
                        int iHashCode = string.hashCode();
                        if (iHashCode == 2640674) {
                            if (string.equals("VP8 ")) {
                                pairC = c(stream);
                                return pairC;
                            }
                            return null;
                        }
                        if (iHashCode == 2640718) {
                            if (!string.equals("VP8L")) {
                                return null;
                            }
                            pairC = d(stream);
                            return pairC;
                        }
                        if (iHashCode != 2640730 || !string.equals("VP8X")) {
                            return null;
                        }
                        pairC = e(stream);
                        try {
                            return pairC;
                        } catch (IOException e) {
                            return pairC;
                        }
                    }
                }
                try {
                    return null;
                } catch (IOException e2) {
                    return null;
                }
            } catch (IOException e3) {
                e3.printStackTrace();
            }
        } finally {
            try {
                stream.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
        }
    }
}
