package defpackage;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class eu6 {
    public final /* synthetic */ int a;
    public int b;
    public boolean c;
    public boolean d;
    public Object e;
    public int f;

    public eu6(int i2, int i3) {
        this.a = i3;
        switch (i3) {
            case 1:
                this.b = i2;
                byte[] bArr = new byte[Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE];
                this.e = bArr;
                bArr[2] = 1;
                break;
            default:
                this.b = i2;
                byte[] bArr2 = new byte[Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE];
                this.e = bArr2;
                bArr2[2] = 1;
                break;
        }
    }

    public void a(byte[] bArr, int i2, int i3) {
        switch (this.a) {
            case 0:
                if (this.c) {
                    int i4 = i3 - i2;
                    byte[] bArr2 = (byte[]) this.e;
                    int length = bArr2.length;
                    int i5 = this.f + i4;
                    if (length < i5) {
                        this.e = Arrays.copyOf(bArr2, i5 * 2);
                    }
                    System.arraycopy(bArr, i2, (byte[]) this.e, this.f, i4);
                    this.f += i4;
                    break;
                }
                break;
            default:
                if (this.c) {
                    int i6 = i3 - i2;
                    byte[] bArr3 = (byte[]) this.e;
                    int length2 = bArr3.length;
                    int i7 = this.f + i6;
                    if (length2 < i7) {
                        this.e = Arrays.copyOf(bArr3, i7 * 2);
                    }
                    System.arraycopy(bArr, i2, (byte[]) this.e, this.f, i6);
                    this.f += i6;
                    break;
                }
                break;
        }
    }

    public boolean b(int i2) {
        switch (this.a) {
            case 0:
                if (!this.c) {
                    return false;
                }
                this.f -= i2;
                this.c = false;
                this.d = true;
                return true;
            default:
                if (!this.c) {
                    return false;
                }
                this.f -= i2;
                this.c = false;
                this.d = true;
                return true;
        }
    }

    public void c(int i2) {
        this.c |= i2 > 0;
        this.b += i2;
    }

    public void d() {
        switch (this.a) {
            case 0:
                this.c = false;
                this.d = false;
                break;
            default:
                this.c = false;
                this.d = false;
                break;
        }
    }

    public void e(int i2) {
        switch (this.a) {
            case 0:
                bxb.m(!this.c);
                boolean z = i2 == this.b;
                this.c = z;
                if (z) {
                    this.f = 3;
                    this.d = false;
                }
                break;
            default:
                jna.h(!this.c);
                boolean z2 = i2 == this.b;
                this.c = z2;
                if (z2) {
                    this.f = 3;
                    this.d = false;
                }
                break;
        }
    }

    public eu6(xt7 xt7Var) {
        this.a = 2;
        this.e = xt7Var;
    }
}
