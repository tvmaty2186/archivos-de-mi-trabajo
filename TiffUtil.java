package com.facebook.imageutils;

import com.tapjoy.TJAdUnitConstants;
import defpackage.xi3;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/facebook/imageutils/TiffUtil;", "", "", TJAdUnitConstants.String.ORIENTATION, "getAutoRotateAngleFromOrientation", "(I)I", "Ljava/io/InputStream;", "stream", "length", "readOrientationFromTIFF", "(Ljava/io/InputStream;I)I", "TIFF_BYTE_ORDER_BIG_END", "I", "TIFF_BYTE_ORDER_LITTLE_END", "TIFF_TAG_ORIENTATION", "TIFF_TYPE_SHORT", "imagepipeline-base_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class TiffUtil {

    @NotNull
    public static final TiffUtil INSTANCE = new TiffUtil();
    public static final int TIFF_BYTE_ORDER_BIG_END = 1296891946;
    public static final int TIFF_BYTE_ORDER_LITTLE_END = 1229531648;
    public static final int TIFF_TAG_ORIENTATION = 274;
    public static final int TIFF_TYPE_SHORT = 3;

    public static final int getAutoRotateAngleFromOrientation(int orientation) {
        if (orientation == 0 || orientation == 1) {
            return 0;
        }
        if (orientation == 3) {
            return 180;
        }
        if (orientation != 6) {
            return orientation != 8 ? 0 : 270;
        }
        return 90;
    }

    public static final int readOrientationFromTIFF(@NotNull InputStream stream, int length) throws IOException {
        boolean z;
        int packedInt;
        int i2;
        int i3;
        stream.getClass();
        TiffUtil tiffUtil = INSTANCE;
        tiffUtil.getClass();
        if (length > 8) {
            int packedInt2 = StreamProcessor.readPackedInt(stream, 4, false);
            if (packedInt2 == 1229531648 || packedInt2 == 1296891946) {
                z = packedInt2 == 1229531648;
                packedInt = StreamProcessor.readPackedInt(stream, 4, z);
                i2 = length - 8;
                if (packedInt < 8 || packedInt - 8 > i2) {
                    xi3.d(TiffUtil.class, "Invalid offset");
                    i2 = 0;
                }
            } else {
                xi3.d(TiffUtil.class, "Invalid TIFF header");
                i2 = 0;
                z = false;
                packedInt = 0;
            }
        } else {
            i2 = 0;
            z = false;
            packedInt = 0;
        }
        int i4 = packedInt - 8;
        if (i2 == 0 || i4 > i2) {
            return 0;
        }
        stream.skip(i4);
        int i5 = i2 - i4;
        tiffUtil.getClass();
        if (i5 < 14) {
            i3 = 0;
            break;
        }
        int packedInt3 = StreamProcessor.readPackedInt(stream, 2, z);
        int i6 = i5 - 2;
        while (true) {
            int i7 = packedInt3 - 1;
            if (packedInt3 <= 0 || i6 < 12) {
                i3 = 0;
                break;
            }
            i3 = i6 - 2;
            if (StreamProcessor.readPackedInt(stream, 2, z) == 274) {
                break;
            }
            stream.skip(10L);
            i6 -= 12;
            packedInt3 = i7;
        }
        INSTANCE.getClass();
        if (i3 >= 10 && StreamProcessor.readPackedInt(stream, 2, z) == 3 && StreamProcessor.readPackedInt(stream, 4, z) == 1) {
            return StreamProcessor.readPackedInt(stream, 2, z);
        }
        return 0;
    }
}
