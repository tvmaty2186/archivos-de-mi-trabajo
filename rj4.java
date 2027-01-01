package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.b;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class rj4 extends kb6 {
    public static final AtomicInteger L = new AtomicInteger();
    public final boolean A;
    public final boolean B;
    public ou0 C;
    public nk4 D;
    public int E;
    public boolean F;
    public volatile boolean G;
    public boolean H;
    public ImmutableList I;
    public boolean J;
    public boolean K;
    public final int k;
    public final int l;
    public final Uri m;
    public final boolean n;
    public final int o;
    public final b22 p;
    public final e22 q;
    public final ou0 r;
    public final boolean s;
    public final boolean t;
    public final sda u;
    public final j82 v;
    public final List w;
    public final DrmInitData x;
    public final pr4 y;
    public final gl7 z;

    public rj4(j82 j82Var, b22 b22Var, e22 e22Var, b bVar, boolean z, b22 b22Var2, e22 e22Var2, boolean z2, Uri uri, List list, int i2, Object obj, long j, long j2, long j3, int i3, boolean z3, int i4, boolean z4, boolean z5, sda sdaVar, DrmInitData drmInitData, ou0 ou0Var, pr4 pr4Var, gl7 gl7Var, boolean z6, zx7 zx7Var) {
        super(b22Var, e22Var, bVar, i2, obj, j, j2, j3);
        this.A = z;
        this.o = i3;
        this.K = z3;
        this.l = i4;
        this.q = e22Var2;
        this.p = b22Var2;
        this.F = e22Var2 != null;
        this.B = z2;
        this.m = uri;
        this.s = z5;
        this.u = sdaVar;
        this.t = z4;
        this.v = j82Var;
        this.w = list;
        this.x = drmInitData;
        this.r = ou0Var;
        this.y = pr4Var;
        this.z = gl7Var;
        this.n = z6;
        this.I = ImmutableList.of();
        this.k = L.getAndIncrement();
    }

    public static byte[] d(String str) {
        if (ofa.d0(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // defpackage.kb6
    public final boolean b() {
        throw null;
    }

    public final void c(b22 b22Var, e22 e22Var, boolean z, boolean z2) {
        e22 e22VarA;
        long j;
        int i2 = this.E;
        boolean z3 = false;
        if (z) {
            z3 = i2 != 0;
            e22VarA = e22Var;
        } else {
            e22VarA = e22Var.a(i2);
        }
        try {
            y72 y72VarF = f(b22Var, e22VarA, z2);
            if (z3) {
                y72VarF.skipFully(this.E);
            }
            do {
                try {
                    try {
                        if (this.G) {
                            break;
                        }
                    } catch (EOFException e) {
                        if ((this.d.f & 16384) == 0) {
                            throw e;
                        }
                        ((bi3) this.C.b).seek(0L, 0L);
                        j = y72VarF.d;
                    }
                } catch (Throwable th) {
                    this.E = (int) (y72VarF.d - e22Var.e);
                    throw th;
                }
            } while (((bi3) this.C.b).d(y72VarF, ou0.f) == 0);
            j = y72VarF.d;
            this.E = (int) (j - e22Var.e);
            n39.e(b22Var);
        } catch (Throwable th2) {
            n39.e(b22Var);
            throw th2;
        }
    }

    @Override // defpackage.nw5
    public final void cancelLoad() {
        this.G = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int e(int i2) {
        bxb.m(!this.n);
        if (i2 >= this.I.size()) {
            return 0;
        }
        return ((Integer) this.I.get(i2)).intValue();
    }

    /* JADX WARN: Code duplicated, block: B:123:0x0292  */
    /* JADX WARN: Code duplicated, block: B:124:0x0294  */
    /* JADX WARN: Code duplicated, block: B:126:0x0297  */
    /* JADX WARN: Code duplicated, block: B:128:0x029e  */
    /* JADX WARN: Code duplicated, block: B:131:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:132:0x02a8  */
    public final y72 f(b22 b22Var, e22 e22Var, boolean z) throws IOException {
        int i2;
        long j;
        long jN;
        ou0 ou0Var;
        sda sdaVar;
        bi3 g3Var;
        boolean zE;
        nl4 nl4Var;
        boolean z2;
        int i3;
        x1a x1aVar;
        bi3 y24Var;
        List listOf;
        List listSingletonList;
        int i4;
        bi3 fo6Var;
        long j2 = b22Var.j(e22Var);
        long j3 = this.g;
        sda sdaVar2 = this.u;
        if (z) {
            try {
                sdaVar2.g(j3, this.s);
            } catch (InterruptedException unused) {
                throw new InterruptedIOException();
            } catch (TimeoutException e) {
                throw new IOException(e);
            }
        }
        y72 y72Var = new y72(b22Var, e22Var.e, j2);
        if (this.C == null) {
            gl7 gl7Var = this.z;
            y72Var.f = 0;
            try {
                gl7Var.C(10);
                y72Var.peekFully(gl7Var.a, 0, 10, false);
                if (gl7Var.w() == 4801587) {
                    gl7Var.G(3);
                    int iS = gl7Var.s();
                    int i5 = iS + 10;
                    byte[] bArr = gl7Var.a;
                    j = C.TIME_UNSET;
                    if (i5 > bArr.length) {
                        gl7Var.C(i5);
                        System.arraycopy(bArr, 0, gl7Var.a, 0, 10);
                    }
                    y72Var.peekFully(gl7Var.a, 10, iS, false);
                    uj6 uj6VarK0 = this.y.k0(iS, gl7Var.a);
                    if (uj6VarK0 == null) {
                        jN = j;
                        break;
                    }
                    tj6[] tj6VarArr = uj6VarK0.a;
                    int length = tj6VarArr.length;
                    int i6 = 0;
                    while (true) {
                        if (i6 >= length) {
                            jN = j;
                            break;
                        }
                        tj6 tj6Var = tj6VarArr[i6];
                        if (tj6Var instanceof b78) {
                            b78 b78Var = (b78) tj6Var;
                            if ("com.apple.streaming.transportStreamTimestamp".equals(b78Var.b)) {
                                System.arraycopy(b78Var.c, 0, gl7Var.a, 0, 8);
                                gl7Var.F(0);
                                gl7Var.E(8);
                                jN = gl7Var.n() & 8589934591L;
                                break;
                            }
                        }
                        i6++;
                    }
                } else {
                    jN = C.TIME_UNSET;
                    j = C.TIME_UNSET;
                }
            } catch (EOFException unused2) {
                j = C.TIME_UNSET;
            }
            y72Var.f = 0;
            ou0 ou0Var2 = this.r;
            if (ou0Var2 == null) {
                Uri uri = e22Var.a;
                Map responseHeaders = b22Var.getResponseHeaders();
                j82 j82Var = this.v;
                j82Var.getClass();
                b bVar = this.d;
                int iA = gf8.A(bVar.n);
                List list = (List) responseHeaders.get("Content-Type");
                int iA2 = gf8.A((list == null || list.isEmpty()) ? null : (String) list.get(0));
                int iB = gf8.B(uri);
                ArrayList arrayList = new ArrayList(7);
                j82.a(iA, arrayList);
                j82.a(iA2, arrayList);
                j82.a(iB, arrayList);
                int i7 = 0;
                for (int i8 = 7; i7 < i8; i8 = 7) {
                    j82.a(j82.c[i7], arrayList);
                    i7++;
                }
                y72Var.f = 0;
                int i9 = 0;
                bi3 bi3Var = null;
                while (true) {
                    int size = arrayList.size();
                    sda sdaVar3 = this.u;
                    if (i9 >= size) {
                        j3 = j3;
                        i2 = 0;
                        bi3Var.getClass();
                        ou0Var = new ou0(bi3Var, bVar, sdaVar3, j82Var.a, j82Var.b);
                        break;
                    }
                    int iIntValue = ((Integer) arrayList.get(i9)).intValue();
                    int i10 = i9;
                    if (iIntValue == 0) {
                        sdaVar = sdaVar3;
                        j3 = j3;
                        arrayList = arrayList;
                        g3Var = new g3();
                    } else if (iIntValue == 1) {
                        sdaVar = sdaVar3;
                        j3 = j3;
                        arrayList = arrayList;
                        g3Var = new k3();
                    } else if (iIntValue == 2) {
                        sdaVar = sdaVar3;
                        j3 = j3;
                        arrayList = arrayList;
                        g3Var = new ah(0);
                    } else if (iIntValue != 7) {
                        List list2 = this.w;
                        v57 v57Var = x1a.n9;
                        if (iIntValue == 8) {
                            nl4 nl4Var2 = j82Var.a;
                            boolean z3 = j82Var.b;
                            uj6 uj6Var = bVar.l;
                            if (uj6Var == null) {
                                nl4Var = nl4Var2;
                            } else {
                                int i11 = 0;
                                while (true) {
                                    tj6[] tj6VarArr2 = uj6Var.a;
                                    nl4Var = nl4Var2;
                                    if (i11 < tj6VarArr2.length) {
                                        tj6 tj6Var2 = tj6VarArr2[i11];
                                        if (tj6Var2 instanceof pk4) {
                                            z2 = !((pk4) tj6Var2).c.isEmpty();
                                            break;
                                        }
                                        i11++;
                                        nl4Var2 = nl4Var;
                                    }
                                }
                                if (z2) {
                                    i3 = 4;
                                } else {
                                    i3 = 0;
                                }
                                if (z3) {
                                    x1aVar = nl4Var;
                                } else {
                                    i3 |= 32;
                                    x1aVar = v57Var;
                                }
                                int i12 = i3;
                                if (list2 != null) {
                                    listOf = list2;
                                } else {
                                    listOf = ImmutableList.of();
                                }
                                y24Var = new y24(x1aVar, i12, sdaVar3, listOf, null);
                                sdaVar = sdaVar3;
                            }
                            z2 = false;
                            if (z2) {
                                i3 = 4;
                            } else {
                                i3 = 0;
                            }
                            if (z3) {
                                i3 |= 32;
                                x1aVar = v57Var;
                            } else {
                                x1aVar = nl4Var;
                            }
                            int i13 = i3;
                            if (list2 != null) {
                                listOf = list2;
                            } else {
                                listOf = ImmutableList.of();
                            }
                            y24Var = new y24(x1aVar, i13, sdaVar3, listOf, null);
                            sdaVar = sdaVar3;
                        } else if (iIntValue == 11) {
                            nl4 nl4Var3 = j82Var.a;
                            boolean z4 = j82Var.b;
                            if (list2 != null) {
                                i4 = 48;
                                listSingletonList = list2;
                            } else {
                                mx3 mx3Var = new mx3();
                                mx3Var.m = rk6.p(MimeTypes.APPLICATION_CEA608);
                                listSingletonList = Collections.singletonList(new b(mx3Var));
                                i4 = 16;
                            }
                            String str = bVar.k;
                            sdaVar = sdaVar3;
                            if (!TextUtils.isEmpty(str)) {
                                if (rk6.c(str, MimeTypes.AUDIO_AAC) == null) {
                                    i4 |= 2;
                                }
                                if (rk6.c(str, "video/avc") == null) {
                                    i4 |= 4;
                                }
                            }
                            y24Var = new bla(2, !z4 ? 1 : 0, !z4 ? v57Var : nl4Var3, sdaVar, new ec2(i4, listSingletonList));
                        } else if (iIntValue != 13) {
                            sdaVar = sdaVar3;
                            j3 = j3;
                            arrayList = arrayList;
                            g3Var = null;
                        } else {
                            j3 = j3;
                            arrayList = arrayList;
                            g3Var = new srb(bVar.d, sdaVar3, j82Var.a, j82Var.b);
                            sdaVar = sdaVar3;
                        }
                        g3Var = y24Var;
                    } else {
                        sdaVar = sdaVar3;
                        j3 = j3;
                        arrayList = arrayList;
                        g3Var = new fo6(0L);
                    }
                    g3Var.getClass();
                    try {
                        zE = g3Var.e(y72Var);
                        i2 = 0;
                        y72Var.f = 0;
                    } catch (EOFException unused3) {
                        i2 = 0;
                        y72Var.f = 0;
                        zE = false;
                    } catch (Throwable th) {
                        y72Var.f = 0;
                        throw th;
                    }
                    if (zE) {
                        ou0Var = new ou0(g3Var, bVar, sdaVar, j82Var.a, j82Var.b);
                        break;
                    }
                    b bVar2 = bVar;
                    if (bi3Var == null && (iIntValue == iA || iIntValue == iA2 || iIntValue == iB || iIntValue == 11)) {
                        bi3Var = g3Var;
                    }
                    i9 = i10 + 1;
                    bVar = bVar2;
                    arrayList = arrayList;
                    j3 = j3;
                }
            } else {
                bi3 bi3Var2 = (bi3) ou0Var2.b;
                bxb.m(!((bi3Var2 instanceof bla) || (bi3Var2 instanceof y24)));
                bi3Var2.getClass().toString();
                if (bi3Var2 instanceof srb) {
                    fo6Var = new srb(((b) ou0Var2.c).d, (sda) ou0Var2.d, (x1a) ou0Var2.e, ou0Var2.a);
                } else if (bi3Var2 instanceof ah) {
                    fo6Var = new ah(0);
                } else if (bi3Var2 instanceof g3) {
                    fo6Var = new g3();
                } else if (bi3Var2 instanceof k3) {
                    fo6Var = new k3();
                } else {
                    if (!(bi3Var2 instanceof fo6)) {
                        j2b.h("Unexpected extractor type for recreation: ".concat(bi3Var2.getClass().getSimpleName()));
                        return null;
                    }
                    fo6Var = new fo6(0);
                }
                ou0Var = new ou0(fo6Var, (b) ou0Var2.c, (sda) ou0Var2.d, (x1a) ou0Var2.e, ou0Var2.a);
                j3 = j3;
                i2 = 0;
            }
            ou0 ou0Var3 = ou0Var;
            this.C = ou0Var3;
            bi3 bi3Var3 = (bi3) ou0Var3.b;
            if ((bi3Var3 instanceof ah) || (bi3Var3 instanceof g3) || (bi3Var3 instanceof k3) || (bi3Var3 instanceof fo6)) {
                nk4 nk4Var = this.D;
                long jB = jN != j ? sdaVar2.b(jN) : j3;
                if (nk4Var.V != jB) {
                    nk4Var.V = jB;
                    mk4[] mk4VarArr = nk4Var.v;
                    int length2 = mk4VarArr.length;
                    for (int i14 = i2; i14 < length2; i14++) {
                        mk4 mk4Var = mk4VarArr[i14];
                        if (mk4Var.F != jB) {
                            mk4Var.F = jB;
                            mk4Var.z = true;
                        }
                    }
                }
            } else {
                nk4 nk4Var2 = this.D;
                if (nk4Var2.V != 0) {
                    nk4Var2.V = 0L;
                    mk4[] mk4VarArr2 = nk4Var2.v;
                    int length3 = mk4VarArr2.length;
                    for (int i15 = i2; i15 < length3; i15++) {
                        mk4 mk4Var2 = mk4VarArr2[i15];
                        if (mk4Var2.F != 0) {
                            mk4Var2.F = 0L;
                            mk4Var2.z = true;
                        }
                    }
                }
            }
            this.D.x.clear();
            ((bi3) this.C.b).b(this.D);
        } else {
            i2 = 0;
        }
        nk4 nk4Var3 = this.D;
        DrmInitData drmInitData = nk4Var3.W;
        DrmInitData drmInitData2 = this.x;
        if (!Objects.equals(drmInitData, drmInitData2)) {
            nk4Var3.W = drmInitData2;
            int i16 = i2;
            while (true) {
                mk4[] mk4VarArr3 = nk4Var3.v;
                if (i16 >= mk4VarArr3.length) {
                    break;
                }
                if (nk4Var3.O[i16]) {
                    mk4 mk4Var3 = mk4VarArr3[i16];
                    mk4Var3.I = drmInitData2;
                    mk4Var3.z = true;
                }
                i16++;
            }
        }
        return y72Var;
    }

    @Override // defpackage.nw5
    public final void load() {
        ou0 ou0Var;
        this.D.getClass();
        if (this.C == null && (ou0Var = this.r) != null) {
            bi3 bi3Var = (bi3) ou0Var.b;
            if ((bi3Var instanceof bla) || (bi3Var instanceof y24)) {
                this.C = ou0Var;
                this.F = false;
            }
        }
        e22 e22Var = this.q;
        b22 b22Var = this.p;
        if (this.F) {
            b22Var.getClass();
            e22Var.getClass();
            c(b22Var, e22Var, this.B, false);
            this.E = 0;
            this.F = false;
        }
        if (this.G) {
            return;
        }
        if (!this.t) {
            c(this.f4097i, this.b, this.A, true);
        }
        this.H = !this.G;
    }
}
