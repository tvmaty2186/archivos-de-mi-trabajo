package defpackage;

import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public interface upb {
    void cancel();

    boolean close(int i2, String str);

    boolean send(String str);

    boolean send(ByteString byteString);
}
