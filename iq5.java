package defpackage;

import com.explorestack.protobuf.ByteString;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public interface iq5 extends ob8 {
    void a(ByteString byteString);

    ByteString getByteString(int i2);

    Object getRaw(int i2);

    List getUnderlyingElements();

    iq5 getUnmodifiableView();
}
