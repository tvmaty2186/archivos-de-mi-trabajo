package org.chromium.net;

import android.os.ParcelFileDescriptor;
import defpackage.gwa;
import defpackage.iwa;
import defpackage.iy4;
import defpackage.ph6;
import java.io.File;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class UploadDataProviders {
    private UploadDataProviders() {
    }

    public static UploadDataProvider create(byte[] bArr, int i2, int i3) {
        return new gwa(ByteBuffer.wrap(bArr, i2, i3).slice());
    }

    public static UploadDataProvider create(ParcelFileDescriptor parcelFileDescriptor) {
        return new iwa(new iy4(parcelFileDescriptor));
    }

    public static UploadDataProvider create(ByteBuffer byteBuffer) {
        return new gwa(byteBuffer.slice());
    }

    public static UploadDataProvider create(File file) {
        return new iwa(new ph6(file, 25));
    }

    public static UploadDataProvider create(byte[] bArr) {
        return create(bArr, 0, bArr.length);
    }
}
