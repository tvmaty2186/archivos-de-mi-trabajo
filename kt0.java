package defpackage;

import java.io.OutputStream;
import java.nio.channels.WritableByteChannel;
import okio.ByteString;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public interface kt0 extends im9, WritableByteChannel {
    kt0 J(ByteString byteString);

    bt0 buffer();

    kt0 emit();

    kt0 emitCompleteSegments();

    @Override // defpackage.im9, java.io.Flushable
    void flush();

    bt0 getBuffer();

    long j(fq9 fq9Var);

    OutputStream outputStream();

    kt0 write(byte[] bArr);

    kt0 writeByte(int i2);

    kt0 writeDecimalLong(long j);

    kt0 writeHexadecimalUnsignedLong(long j);

    kt0 writeInt(int i2);

    kt0 writeIntLe(int i2);

    kt0 writeLongLe(long j);

    kt0 writeShort(int i2);

    kt0 writeUtf8(String str);

    kt0 x0(int i2, int i3, byte[] bArr);
}
