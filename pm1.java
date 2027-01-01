package defpackage;

import android.content.Context;
import android.os.Looper;
import io.bidmachine.media3.container.ObuParser$NotYetImplementedException;
import io.bidmachine.media3.container.a;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class pm1 {
    public final /* synthetic */ int a;
    public boolean b;

    public pm1(jr0 jr0Var, nc7 nc7Var) throws ObuParser$NotYetImplementedException {
        this.a = 4;
        int i2 = nc7Var.a;
        ByteBuffer byteBuffer = nc7Var.b;
        bxb.h(i2 == 6 || i2 == 3);
        int iMin = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[iMin];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        b31 b31Var = new b31(bArr, iMin, 2, (byte) 0);
        jr0Var.getClass();
        a.a(false);
        if (b31Var.h()) {
            this.b = false;
            return;
        }
        int i3 = b31Var.i(2);
        boolean zH = b31Var.h();
        a.a(false);
        if (!zH) {
            this.b = true;
            return;
        }
        boolean zH2 = (i3 == 3 || i3 == 0) ? true : b31Var.h();
        b31Var.s();
        a.a(!false);
        if (b31Var.h()) {
            a.a(!false);
            b31Var.s();
        }
        a.a(false);
        if (i3 != 3) {
            b31Var.s();
        }
        b31Var.t(0);
        if (i3 != 2 && i3 != 0 && !zH2) {
            b31Var.t(3);
        }
        this.b = ((i3 == 3 || i3 == 0) ? 255 : b31Var.i(8)) != 0;
    }

    public synchronized void a() {
        boolean z = false;
        while (!this.b) {
            try {
                wait();
            } catch (InterruptedException unused) {
                z = true;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    public synchronized void b() {
        this.b = false;
    }

    public synchronized boolean c() {
        int i2 = this.a;
        synchronized (this) {
            switch (i2) {
                case 0:
                    if (this.b) {
                        return false;
                    }
                    this.b = true;
                    notifyAll();
                    return true;
                default:
                    if (this.b) {
                        return false;
                    }
                    this.b = true;
                    notifyAll();
                    return true;
            }
        }
    }

    public void d(boolean z) {
        switch (this.a) {
            case 7:
                if (this.b != z) {
                    this.b = z;
                    break;
                }
                break;
            default:
                if (this.b != z) {
                    this.b = z;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ pm1(boolean z, int i2) {
        this.a = i2;
        this.b = z;
    }

    public pm1(Context context, Looper looper, h5a h5aVar, int i2) {
        this.a = i2;
        switch (i2) {
            case 8:
                new ul(context.getApplicationContext(), false);
                h5aVar.a(looper, null);
                break;
            default:
                new rl(context.getApplicationContext(), 1);
                h5aVar.a(looper, null);
                break;
        }
    }

    public /* synthetic */ pm1(int i2) {
        this.a = i2;
    }
}
