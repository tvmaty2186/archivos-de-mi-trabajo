package defpackage;

import com.explorestack.protobuf.ByteString;
import com.explorestack.protobuf.a2;
import com.explorestack.protobuf.j;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public interface il7 {
    Object parseDelimitedFrom(InputStream inputStream);

    Object parseDelimitedFrom(InputStream inputStream, a2 a2Var);

    Object parseFrom(ByteString byteString);

    Object parseFrom(ByteString byteString, a2 a2Var);

    Object parseFrom(j jVar);

    Object parseFrom(j jVar, a2 a2Var);

    Object parseFrom(InputStream inputStream);

    Object parseFrom(InputStream inputStream, a2 a2Var);

    Object parseFrom(ByteBuffer byteBuffer);

    Object parseFrom(ByteBuffer byteBuffer, a2 a2Var);

    Object parseFrom(byte[] bArr);

    Object parseFrom(byte[] bArr, a2 a2Var);

    Object parsePartialFrom(j jVar, a2 a2Var);
}
