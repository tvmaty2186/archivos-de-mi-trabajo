package defpackage;

import defpackage.ij6;
import io.bidmachine.media3.common.b;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class j42 extends p10 {
    public b c;
    public final vw1 d;
    public ByteBuffer e;
    public boolean f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ByteBuffer f3362h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3363i;

    static {
        wd6.a("media3.decoder");
    }

    public j42(int i2) {
        super(1);
        this.d = new vw1(0);
        this.f3363i = i2;
    }

    public void g() {
        this.b = 0;
        ByteBuffer byteBuffer = this.e;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.f3362h;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f = false;
    }

    public final ByteBuffer h(final int i2) {
        int i3 = this.f3363i;
        if (i3 == 1) {
            return ByteBuffer.allocate(i2);
        }
        if (i3 == 2) {
            return ByteBuffer.allocateDirect(i2);
        }
        ByteBuffer byteBuffer = this.e;
        final int iCapacity = byteBuffer == null ? 0 : byteBuffer.capacity();
        throw new IllegalStateException(iCapacity, i2) { // from class: io.bidmachine.media3.decoder.DecoderInputBuffer$InsufficientCapacityException
            public final int currentCapacity;
            public final int requiredCapacity;

            {
                super(ij6.j(iCapacity, i2, "Buffer too small (", " < ", ")"));
                this.currentCapacity = iCapacity;
                this.requiredCapacity = i2;
            }
        };
    }

    public final void i(int i2) {
        ByteBuffer byteBuffer = this.e;
        if (byteBuffer == null) {
            this.e = h(i2);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i3 = i2 + iPosition;
        if (iCapacity >= i3) {
            this.e = byteBuffer;
            return;
        }
        ByteBuffer byteBufferH = h(i3);
        byteBufferH.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferH.put(byteBuffer);
        }
        this.e = byteBufferH;
    }

    public final void j() {
        ByteBuffer byteBuffer = this.e;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.f3362h;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }
}
