package defpackage;

import android.view.View;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.b;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ad7 implements s10, nr0, z12, a22, ud7 {
    public static final byte[] e = {79, 103, 103, 83, 0, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28, -43, -59, -9, 1, 19, 79, 112, 117, 115, 72, 101, 97, 100, 1, 2, 56, 1, -128, -69, 0, 0, 0, 0, 0};
    public static final byte[] f = {79, 103, 103, 83, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 11, -103, 87, 83, 1, 16, 79, 112, 117, 115, 84, 97, 103, 115, 0, 0, 0, 0, 0, 0, 0, 0};
    public final /* synthetic */ int a;
    public int b;
    public int c;
    public Object d;

    public ad7(jo6 jo6Var, b bVar) {
        this.a = 2;
        gl7 gl7Var = jo6Var.c;
        this.d = gl7Var;
        gl7Var.F(12);
        int iX = gl7Var.x();
        if (MimeTypes.AUDIO_RAW.equals(bVar.n)) {
            int iT = jya.t(bVar.F) * bVar.D;
            if (iX == 0 || iX % iT != 0) {
                te6.J0("Audio sample size mismatch. stsd sample size: " + iT + ", stsz sample size: " + iX);
                iX = iT;
            }
        }
        this.b = iX == 0 ? -1 : iX;
        this.c = gl7Var.x();
    }

    public static void e(ByteBuffer byteBuffer, long j, int i2, int i3, boolean z) {
        byteBuffer.put((byte) 79);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 103);
        byteBuffer.put((byte) 83);
        byteBuffer.put((byte) 0);
        byteBuffer.put(z ? (byte) 2 : (byte) 0);
        byteBuffer.putLong(j);
        byteBuffer.putInt(0);
        byteBuffer.putInt(i2);
        byteBuffer.putInt(0);
        byteBuffer.put(r34.l(i3));
    }

    @Override // defpackage.s10, defpackage.nr0
    public int a() {
        switch (this.a) {
            case 1:
                break;
        }
        return this.b;
    }

    public byte b(int i2, int i3) {
        return ((byte[][]) this.d)[i3][i2];
    }

    public void c(int i2, int i3, int i4) {
        ((byte[][]) this.d)[i3][i2] = (byte) i4;
    }

    @Override // defpackage.a22
    /* JADX INFO: renamed from: createDataSource, reason: collision with other method in class */
    public c22 mo1createDataSource() {
        return new q82(this.b, this.c, (b72) this.d);
    }

    public void d(int i2, int i3, boolean z) {
        ((byte[][]) this.d)[i3][i2] = z ? (byte) 1 : (byte) 0;
    }

    @Override // defpackage.s10, defpackage.nr0
    public int getSampleCount() {
        switch (this.a) {
            case 1:
                break;
        }
        return this.c;
    }

    @Override // defpackage.s10, defpackage.nr0
    public int readNextSampleSize() {
        switch (this.a) {
            case 1:
                int i2 = this.b;
                return i2 == -1 ? ((hl7) this.d).t() : i2;
            default:
                int i3 = this.b;
                return i3 == -1 ? ((gl7) this.d).x() : i3;
        }
    }

    public String toString() {
        switch (this.a) {
            case 3:
                int i2 = this.b;
                int i3 = this.c;
                StringBuilder sb = new StringBuilder((i2 * 2 * i3) + 2);
                for (int i4 = 0; i4 < i3; i4++) {
                    byte[] bArr = ((byte[][]) this.d)[i4];
                    for (int i5 = 0; i5 < i2; i5++) {
                        byte b = bArr[i5];
                        if (b == 0) {
                            sb.append(" 0");
                        } else if (b != 1) {
                            sb.append("  ");
                        } else {
                            sb.append(" 1");
                        }
                    }
                    sb.append('\n');
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    @Override // defpackage.ud7
    public ktb w(View view, ktb ktbVar) {
        View view2 = (View) this.d;
        int i2 = ktbVar.a.f(7).b;
        int i3 = this.b;
        if (i3 >= 0) {
            view2.getLayoutParams().height = i3 + i2;
            view2.setLayoutParams(view2.getLayoutParams());
        }
        view2.setPadding(view2.getPaddingLeft(), this.c + i2, view2.getPaddingRight(), view2.getPaddingBottom());
        return ktbVar;
    }

    @Override // defpackage.z12
    public b22 createDataSource() {
        return new p82(this.b, this.c, (j72) this.d);
    }

    public ad7(int i2, int i3) {
        this.a = 3;
        this.d = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, i3, i2);
        this.b = i2;
        this.c = i3;
    }

    public ad7(int i2) {
        this.a = i2;
        switch (i2) {
            case 5:
                this.d = new b72(20);
                this.b = 8000;
                this.c = 8000;
                break;
            case 8:
                this.d = new HashMap();
                break;
            default:
                this.d = new j72(20);
                this.b = 8000;
                this.c = 8000;
                break;
        }
    }

    public ad7(View view, int i2, int i3) {
        this.a = 6;
        this.b = i2;
        this.d = view;
        this.c = i3;
    }

    public ad7(o10 o10Var, ox3 ox3Var) {
        this.a = 1;
        hl7 hl7Var = o10Var.c;
        this.d = hl7Var;
        hl7Var.A(12);
        int iT = hl7Var.t();
        if (MimeTypes.AUDIO_RAW.equals(ox3Var.l)) {
            int iP = iya.p(ox3Var.A, ox3Var.y);
            if (iT == 0 || iT % iP != 0) {
                hw6.u0();
                iT = iP;
            }
        }
        this.b = iT == 0 ? -1 : iT;
        this.c = hl7Var.t();
    }

    public /* synthetic */ ad7(int i2, boolean z) {
        this.a = i2;
    }
}
