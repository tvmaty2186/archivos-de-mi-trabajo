package com.facebook.imageutils;

import defpackage.ho3;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/facebook/imageutils/StreamProcessor;", "", "Ljava/io/InputStream;", "stream", "", "numBytes", "", "isLittleEndian", "readPackedInt", "(Ljava/io/InputStream;IZ)I", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class StreamProcessor {

    @NotNull
    public static final StreamProcessor INSTANCE = new StreamProcessor();

    public static final int readPackedInt(@NotNull InputStream stream, int numBytes, boolean isLittleEndian) throws IOException {
        int i2;
        stream.getClass();
        int i3 = 0;
        for (int i4 = 0; i4 < numBytes; i4++) {
            int i5 = stream.read();
            if (i5 == -1) {
                ho3.h("no more bytes");
                return 0;
            }
            if (isLittleEndian) {
                i2 = (i5 & 255) << (i4 * 8);
            } else {
                i3 <<= 8;
                i2 = i5 & 255;
            }
            i3 |= i2;
        }
        return i3;
    }
}
