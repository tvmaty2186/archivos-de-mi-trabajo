package okhttp3.internal.ws;

import defpackage.b;
import defpackage.bt0;
import defpackage.hn8;
import defpackage.l8c;
import defpackage.rc2;
import defpackage.rv;
import defpackage.xs0;
import defpackage.zg0;
import java.io.Closeable;
import java.io.IOException;
import java.util.zip.Deflater;
import kotlin.Metadata;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\u0002*\u00020\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lokhttp3/internal/ws/MessageDeflater;", "Ljava/io/Closeable;", "", "noContextTakeover", "<init>", "(Z)V", "Lbt0;", "Lokio/ByteString;", "suffix", "endsWith", "(Lbt0;Lokio/ByteString;)Z", "buffer", "", "deflate", "(Lbt0;)V", "close", "()V", "Z", "deflatedBytes", "Lbt0;", "Ljava/util/zip/Deflater;", "deflater", "Ljava/util/zip/Deflater;", "Lrc2;", "deflaterSink", "Lrc2;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class MessageDeflater implements Closeable {

    @NotNull
    private final bt0 deflatedBytes;

    @NotNull
    private final Deflater deflater;

    @NotNull
    private final rc2 deflaterSink;
    private final boolean noContextTakeover;

    public MessageDeflater(boolean z) {
        this.noContextTakeover = z;
        bt0 bt0Var = new bt0();
        this.deflatedBytes = bt0Var;
        Deflater deflater = new Deflater(-1, true);
        this.deflater = deflater;
        this.deflaterSink = new rc2(new hn8(bt0Var), deflater);
    }

    private final boolean endsWith(bt0 bt0Var, ByteString byteString) {
        return bt0Var.Y(bt0Var.b - ((long) byteString.size()), byteString);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.deflaterSink.close();
    }

    public final void deflate(@NotNull bt0 buffer) throws IOException {
        buffer.getClass();
        if (this.deflatedBytes.b != 0) {
            zg0.p("Failed requirement.");
            return;
        }
        if (this.noContextTakeover) {
            this.deflater.reset();
        }
        this.deflaterSink.write(buffer, buffer.b);
        this.deflaterSink.flush();
        boolean zEndsWith = endsWith(this.deflatedBytes, MessageDeflaterKt.EMPTY_DEFLATE_BLOCK);
        bt0 bt0Var = this.deflatedBytes;
        if (zEndsWith) {
            long j = bt0Var.b - 4;
            xs0 xs0VarA = b.a(bt0Var, rv.a);
            try {
                xs0VarA.h(j);
                xs0VarA.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    l8c.b(xs0VarA, th);
                    throw th2;
                }
            }
        } else {
            bt0Var.m0(0);
        }
        bt0 bt0Var2 = this.deflatedBytes;
        buffer.write(bt0Var2, bt0Var2.b);
    }
}
