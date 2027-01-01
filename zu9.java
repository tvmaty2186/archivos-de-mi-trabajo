package defpackage;

import java.io.InputStream;
import org.brotli.dec.a;
import org.brotli.dec.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class zu9 {
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public byte[] G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int T;
    public int U;
    public int V;
    public int W;
    public int X;
    public byte[] Y;
    public int b;
    public byte[] d;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f4772h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4773i;
    public boolean j;
    public int v;
    public int w;
    public int x;
    public byte[] y;
    public byte[] z;
    public int a = 0;
    public final a c = new a();
    public final int[] e = new int[3240];
    public final int[] f = new int[3240];
    public final wj1 k = new wj1(4);
    public final wj1 l = new wj1(4);
    public final wj1 m = new wj1(4);
    public final int[] n = new int[3];
    public final int[] o = new int[3];
    public final int[] p = new int[6];
    public final int[] q = {16, 15, 11, 4};
    public int r = 0;
    public int s = 0;
    public int t = 0;
    public boolean u = false;
    public int P = 0;
    public long Q = 0;
    public final byte[] R = new byte[0];
    public int S = 0;

    public static void a(zu9 zu9Var, InputStream inputStream) {
        int i2;
        int i3 = zu9Var.a;
        a aVar = zu9Var.c;
        if (i3 != 0) {
            j2b.h("State MUST be uninitialized");
            return;
        }
        if (aVar.d != null) {
            j2b.h("Bit reader already has associated input stream");
            return;
        }
        j72 j72Var = aVar.c;
        byte[] bArr = aVar.a;
        int[] iArr = aVar.b;
        j72Var.b = bArr;
        j72Var.c = iArr;
        aVar.d = inputStream;
        aVar.f = 0L;
        aVar.g = 64;
        aVar.f3839h = 1024;
        aVar.e = false;
        a.e(aVar);
        a.a(aVar, false);
        a.b(aVar);
        a.b(aVar);
        if (a.d(aVar, 1) == 0) {
            i2 = 16;
        } else {
            int iD = a.d(aVar, 3);
            i2 = 17;
            if (iD != 0) {
                i2 = 17 + iD;
            } else {
                int iD2 = a.d(aVar, 3);
                if (iD2 != 0) {
                    i2 = iD2 + 8;
                }
            }
        }
        if (i2 == 9) {
            d.a("Invalid 'windowBits' code");
            return;
        }
        int i4 = 1 << i2;
        zu9Var.O = i4;
        zu9Var.N = i4 - 16;
        zu9Var.a = 1;
    }
}
