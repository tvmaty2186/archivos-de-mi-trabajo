package defpackage;

import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.ParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class r96 {
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public float F;
    public float G;
    public float H;
    public float I;
    public float J;
    public float K;
    public float L;
    public float M;
    public float N;
    public float O;
    public byte[] P;
    public int Q;
    public int R;
    public int S;
    public long T;
    public long U;
    public zka V;
    public boolean W;
    public boolean X;
    public String Y;
    public cha Z;
    public boolean a;
    public int a0;
    public String b;
    public String c;
    public int d;
    public int e;
    public int f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4022h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f4023i;
    public byte[] j;
    public aha k;
    public byte[] l;
    public DrmInitData m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public float u;
    public float v;
    public float w;
    public byte[] x;
    public int y;
    public boolean z;

    public final byte[] a(String str) throws ParserException {
        byte[] bArr = this.l;
        if (bArr != null) {
            return bArr;
        }
        throw ParserException.createForMalformedContainer("Missing CodecPrivate for codec " + str, null);
    }
}
