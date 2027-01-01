package defpackage;

import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.DrmInitData;
import io.bidmachine.media3.common.b;
import io.bidmachine.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import io.bidmachine.media3.exoplayer.hls.a;
import io.bidmachine.media3.exoplayer.source.BehindLiveWindowException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class nk4 implements kw5, ow5, pb9, fi3, t49 {
    public static final Set Y = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public int A;
    public int B;
    public boolean C;
    public boolean D;
    public int E;
    public b F;
    public b G;
    public boolean H;
    public wga I;
    public Set J;
    public int[] K;
    public int L;
    public boolean M;
    public boolean[] N;
    public boolean[] O;
    public long P;
    public long Q;
    public boolean R;
    public boolean S;
    public boolean T;
    public boolean U;
    public long V;
    public DrmInitData W;
    public rj4 X;
    public final String a;
    public final int b;
    public final gz6 c;
    public final qj4 d;
    public final e52 e;
    public final b f;
    public final b23 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final u13 f3729h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mf9 f3730i;
    public final mna j = new mna("Loader:HlsSampleStreamWrapper", 3);
    public final u13 k;
    public final int l;
    public final hm9 m;
    public final ArrayList n;
    public final List o;
    public final kk4 p;
    public final kk4 q;
    public final Handler r;
    public final ArrayList s;
    public final Map t;
    public s61 u;
    public mk4[] v;
    public int[] w;
    public final HashSet x;
    public final SparseIntArray y;
    public lk4 z;

    /* JADX WARN: Type inference failed for: r1v12, types: [kk4] */
    /* JADX WARN: Type inference failed for: r1v13, types: [kk4] */
    public nk4(String str, int i2, gz6 gz6Var, qj4 qj4Var, Map map, e52 e52Var, long j, b bVar, b23 b23Var, u13 u13Var, mf9 mf9Var, u13 u13Var2, int i3) {
        this.a = str;
        this.b = i2;
        this.c = gz6Var;
        this.d = qj4Var;
        this.t = map;
        this.e = e52Var;
        this.f = bVar;
        this.g = b23Var;
        this.f3729h = u13Var;
        this.f3730i = mf9Var;
        this.k = u13Var2;
        this.l = i3;
        hm9 hm9Var = new hm9(3);
        hm9Var.c = null;
        final int i4 = 0;
        hm9Var.b = false;
        hm9Var.d = null;
        this.m = hm9Var;
        this.w = new int[0];
        Set set = Y;
        this.x = new HashSet(set.size());
        this.y = new SparseIntArray(set.size());
        this.v = new mk4[0];
        this.O = new boolean[0];
        this.N = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.n = arrayList;
        this.o = Collections.unmodifiableList(arrayList);
        this.s = new ArrayList();
        this.p = new Runnable(this) { // from class: kk4
            public final /* synthetic */ nk4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i5 = i4;
                nk4 nk4Var = this.b;
                switch (i5) {
                    case 0:
                        nk4Var.s();
                        break;
                    default:
                        nk4Var.C = true;
                        nk4Var.s();
                        break;
                }
            }
        };
        final int i5 = 1;
        this.q = new Runnable(this) { // from class: kk4
            public final /* synthetic */ nk4 b;

            {
                this.b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                int i6 = i5;
                nk4 nk4Var = this.b;
                switch (i6) {
                    case 0:
                        nk4Var.s();
                        break;
                    default:
                        nk4Var.C = true;
                        nk4Var.s();
                        break;
                }
            }
        };
        this.r = jya.o(null);
        this.P = j;
        this.Q = j;
    }

    public static yn2 j(int i2, int i3) {
        te6.J0("Unmapped track with id " + i2 + " of type " + i3);
        return new yn2();
    }

    public static b n(b bVar, b bVar2, boolean z) {
        String strC;
        if (bVar == null) {
            return bVar2;
        }
        String str = bVar.k;
        String strE = bVar2.n;
        int i2 = rk6.i(strE);
        if (jya.u(i2, str) == 1) {
            strC = jya.v(str, i2);
            strE = rk6.e(strC);
        } else {
            strC = rk6.c(str, strE);
        }
        mx3 mx3VarA = bVar2.a();
        mx3VarA.a = bVar.a;
        mx3VarA.b = bVar.b;
        mx3VarA.c = ImmutableList.copyOf((Collection) bVar.c);
        mx3VarA.d = bVar.d;
        mx3VarA.e = bVar.e;
        mx3VarA.f = bVar.f;
        mx3VarA.f3678h = z ? bVar.f3204h : -1;
        mx3VarA.f3679i = z ? bVar.f3205i : -1;
        mx3VarA.j = strC;
        if (i2 == 2) {
            mx3VarA.t = bVar.u;
            mx3VarA.u = bVar.v;
            mx3VarA.v = bVar.w;
        }
        if (strE != null) {
            mx3VarA.m = rk6.p(strE);
        }
        int i3 = bVar.D;
        if (i3 != -1 && i2 == 1) {
            mx3VarA.C = i3;
        }
        uj6 uj6VarB = bVar.l;
        if (uj6VarB != null) {
            uj6 uj6Var = bVar2.l;
            if (uj6Var != null) {
                uj6VarB = uj6Var.b(uj6VarB);
            }
            mx3VarA.k = uj6VarB;
        }
        return new b(mx3VarA);
    }

    public static int q(int i2) {
        if (i2 == 1) {
            return 2;
        }
        if (i2 != 2) {
            return i2 != 3 ? 0 : 1;
        }
        return 3;
    }

    @Override // defpackage.t49
    public final void a() {
        this.r.post(this.p);
    }

    public final void e() {
        bxb.m(this.D);
        this.I.getClass();
        this.J.getClass();
    }

    @Override // defpackage.fi3
    public final void endTracks() {
        this.U = true;
        this.r.post(this.q);
    }

    @Override // defpackage.pb9
    public final long getBufferedPositionUs() {
        if (this.T) {
            return Long.MIN_VALUE;
        }
        if (r()) {
            return this.Q;
        }
        long jMax = this.P;
        rj4 rj4VarP = p();
        if (!rj4VarP.H) {
            ArrayList arrayList = this.n;
            rj4VarP = arrayList.size() > 1 ? (rj4) yz0.e(2, arrayList) : null;
        }
        if (rj4VarP != null) {
            jMax = Math.max(jMax, rj4VarP.f4096h);
        }
        if (this.C) {
            for (mk4 mk4Var : this.v) {
                jMax = Math.max(jMax, mk4Var.n());
            }
        }
        return jMax;
    }

    @Override // defpackage.pb9
    public final long getNextLoadPositionUs() {
        if (r()) {
            return this.Q;
        }
        if (this.T) {
            return Long.MIN_VALUE;
        }
        return p().f4096h;
    }

    @Override // defpackage.kw5
    public final void h(nw5 nw5Var, long j, long j2, boolean z) {
        s61 s61Var = (s61) nw5Var;
        this.u = null;
        long j3 = s61Var.a;
        fw9 fw9Var = s61Var.f4097i;
        Uri uri = fw9Var.c;
        ew5 ew5Var = new ew5(j2, fw9Var.d);
        this.f3730i.getClass();
        this.k.c(ew5Var, s61Var.c, this.b, s61Var.d, s61Var.e, s61Var.f, s61Var.g, s61Var.f4096h);
        if (z) {
            return;
        }
        if (r() || this.E == 0) {
            w();
        }
        if (this.E > 0) {
            this.c.h(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:121:0x02af  */
    /* JADX WARN: Code duplicated, block: B:123:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:125:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:129:0x02c6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:132:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:137:0x02da  */
    /* JADX WARN: Code duplicated, block: B:139:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:141:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:146:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:148:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:152:0x0301 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:156:0x0323  */
    /* JADX WARN: Code duplicated, block: B:157:0x032e  */
    /* JADX WARN: Code duplicated, block: B:159:0x033e  */
    /* JADX WARN: Code duplicated, block: B:160:0x0340  */
    /* JADX WARN: Code duplicated, block: B:163:0x035d  */
    /* JADX WARN: Code duplicated, block: B:165:0x0364  */
    /* JADX WARN: Code duplicated, block: B:168:0x037d  */
    /* JADX WARN: Code duplicated, block: B:169:0x0380  */
    /* JADX WARN: Code duplicated, block: B:171:0x0384  */
    /* JADX WARN: Code duplicated, block: B:172:0x038e  */
    /* JADX WARN: Code duplicated, block: B:174:0x0391  */
    /* JADX WARN: Code duplicated, block: B:175:0x039c  */
    /* JADX WARN: Code duplicated, block: B:178:0x03a2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:179:0x03a4  */
    /* JADX WARN: Code duplicated, block: B:180:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:182:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:184:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:187:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:188:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:190:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:193:0x0405  */
    /* JADX WARN: Code duplicated, block: B:195:0x0409 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:203:0x0422  */
    /* JADX WARN: Code duplicated, block: B:206:0x042d  */
    /* JADX WARN: Code duplicated, block: B:209:0x0433  */
    /* JADX WARN: Code duplicated, block: B:212:0x043a A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:218:0x0447  */
    /* JADX WARN: Code duplicated, block: B:221:0x044f  */
    /* JADX WARN: Code duplicated, block: B:224:0x047b  */
    /* JADX WARN: Code duplicated, block: B:228:0x04b1  */
    /* JADX WARN: Code duplicated, block: B:230:0x04be  */
    /* JADX WARN: Code duplicated, block: B:232:0x04c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:233:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:235:0x04db A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x04de  */
    /* JADX WARN: Code duplicated, block: B:238:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:240:0x0501 A[LOOP:1: B:239:0x04ff->B:240:0x0501, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:243:0x0520  */
    /* JADX WARN: Code duplicated, block: B:245:0x052e  */
    /* JADX WARN: Code duplicated, block: B:254:0x0531 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x01f2  */
    /* JADX WARN: Instruction removed from duplicated block: B:238:0x04e2, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.pb9
    public final boolean i(zw5 zw5Var) {
        long jMax;
        List list;
        a aVar;
        long j;
        m82 m82Var;
        hm9 hm9Var;
        hm9 hm9Var2;
        Uri uri;
        int i2;
        pj4 pj4Var;
        boolean z;
        yj4 yj4Var;
        xj4 xj4Var;
        long j2;
        Uri uriK;
        mj4 mj4VarD;
        String str;
        Uri uriK2;
        mj4 mj4VarD2;
        boolean z2;
        b22 b22Var;
        a aVar2;
        byte[] bArr;
        byte[] bArr2;
        Map map;
        int i3;
        boolean z3;
        byte[] bArrD;
        b22 jhVar;
        xj4 xj4Var2;
        e22 e22Var;
        b22 b22Var2;
        boolean z4;
        int i4;
        Uri uri2;
        pr4 pr4Var;
        gl7 gl7Var;
        ou0 ou0Var;
        SparseArray sparseArray;
        sda sdaVar;
        e22 e22Var2;
        boolean z5;
        boolean z6;
        ou0 ou0Var2;
        boolean z7;
        byte[] bArrD2;
        b22 jhVar2;
        String str2;
        boolean z8;
        s61 s61Var;
        Uri uri3;
        rj4 rj4Var;
        ev4 ev4VarBuilder;
        int i5;
        int i6;
        if (!this.T) {
            mna mnaVar = this.j;
            if (!mnaVar.A() && !mnaVar.w()) {
                if (r()) {
                    list = Collections.EMPTY_LIST;
                    jMax = this.Q;
                    for (mk4 mk4Var : this.v) {
                        mk4Var.t = this.Q;
                    }
                } else {
                    rj4 rj4VarP = p();
                    jMax = rj4VarP.H ? rj4VarP.f4096h : Math.max(this.P, rj4VarP.g);
                    list = this.o;
                }
                List list2 = list;
                hm9 hm9Var3 = this.m;
                hm9Var3.c = null;
                hm9Var3.b = false;
                hm9Var3.d = null;
                boolean z9 = this.D || !list2.isEmpty();
                qj4 qj4Var = this.d;
                a aVar3 = qj4Var.j;
                Uri[] uriArr = qj4Var.e;
                m82 m82Var2 = qj4Var.g;
                rj4 rj4Var2 = list2.isEmpty() ? null : (rj4) l55.E(list2);
                int iA = rj4Var2 == null ? -1 : qj4Var.f3974h.a(rj4Var2.d);
                long j3 = zw5Var.a;
                long jMax2 = jMax - j3;
                int i7 = iA;
                long j4 = qj4Var.r;
                long jMax3 = j4 != C.TIME_UNSET ? j4 - j3 : -9223372036854775807L;
                if (rj4Var2 == null || qj4Var.p) {
                    aVar = aVar3;
                    j = j3;
                    m82Var = m82Var2;
                    hm9Var = hm9Var3;
                } else {
                    hm9Var = hm9Var3;
                    aVar = aVar3;
                    j = j3;
                    long j5 = rj4Var2.f4096h - rj4Var2.g;
                    m82Var = m82Var2;
                    jMax2 = Math.max(0L, jMax2 - j5);
                    if (jMax3 != C.TIME_UNSET) {
                        jMax3 = Math.max(0L, jMax3 - j5);
                    }
                }
                lb6[] lb6VarArrA = qj4Var.a(rj4Var2, jMax);
                long j6 = jMax;
                rj4 rj4Var3 = rj4Var2;
                a aVar4 = aVar;
                m82 m82Var3 = m82Var;
                qj4Var.q.h(j, jMax2, jMax3, list2, lb6VarArrA);
                int selectedIndexInTrackGroup = qj4Var.q.getSelectedIndexInTrackGroup();
                boolean z10 = i7 != selectedIndexInTrackGroup;
                Uri uri4 = uriArr[selectedIndexInTrackGroup];
                if (m82Var3.c(uri4)) {
                    hm9Var2 = hm9Var;
                    ak4 ak4VarA = m82Var3.a(true, uri4);
                    ak4VarA.getClass();
                    long j7 = ak4VarA.f74h;
                    qj4Var.p = ak4VarA.c;
                    qj4Var.r = ak4VarA.o ? -9223372036854775807L : (ak4VarA.u + j7) - m82Var3.n;
                    boolean z11 = z10;
                    ak4 ak4Var = ak4VarA;
                    long j8 = j7 - m82Var3.n;
                    Pair pairC = qj4Var.c(rj4Var3, z11, ak4Var, j8, j6);
                    long jLongValue = ((Long) pairC.first).longValue();
                    int iIntValue = ((Integer) pairC.second).intValue();
                    if (jLongValue >= ak4Var.k || rj4Var3 == null || !z11) {
                        uri = uri4;
                        i2 = selectedIndexInTrackGroup;
                    } else {
                        uri = uriArr[i7];
                        ak4 ak4VarA2 = m82Var3.a(true, uri);
                        ak4VarA2.getClass();
                        j8 = ak4VarA2.f74h - m82Var3.n;
                        ak4Var = ak4VarA2;
                        Pair pairC2 = qj4Var.c(rj4Var3, false, ak4Var, j8, j6);
                        jLongValue = ((Long) pairC2.first).longValue();
                        iIntValue = ((Integer) pairC2.second).intValue();
                        i2 = i7;
                    }
                    long j9 = j8;
                    ak4 ak4Var2 = ak4Var;
                    long j10 = jLongValue;
                    String str3 = ak4Var2.a;
                    boolean z12 = ak4Var2.c;
                    long j11 = ak4Var2.k;
                    ImmutableList immutableList = ak4Var2.r;
                    if (i2 != i7 && i7 != -1) {
                        l82 l82Var = (l82) m82Var3.d.get(uriArr[i7]);
                        if (l82Var != null) {
                            l82Var.k = false;
                        }
                    }
                    if (j10 >= j11) {
                        ImmutableList immutableList2 = ak4Var2.s;
                        int i8 = (int) (j10 - j11);
                        if (i8 == immutableList.size()) {
                            if (iIntValue == -1) {
                                iIntValue = 0;
                            }
                            if (iIntValue < immutableList2.size()) {
                                pj4Var = new pj4((yj4) immutableList2.get(iIntValue), j10, iIntValue);
                            } else {
                                pj4Var = null;
                            }
                        } else {
                            xj4 xj4Var3 = (xj4) immutableList.get(i8);
                            if (iIntValue == -1) {
                                pj4Var = new pj4(xj4Var3, j10, -1);
                            } else if (iIntValue < xj4Var3.m.size()) {
                                pj4Var = new pj4((yj4) xj4Var3.m.get(iIntValue), j10, iIntValue);
                            } else {
                                int i9 = i8 + 1;
                                if (i9 < immutableList.size()) {
                                    pj4Var = new pj4((yj4) immutableList.get(i9), j10 + 1, -1);
                                } else if (immutableList2.isEmpty()) {
                                    pj4Var = null;
                                } else {
                                    pj4Var = new pj4((yj4) immutableList2.get(0), j10 + 1, 0);
                                }
                            }
                        }
                        if (pj4Var != null) {
                            z = pj4Var.d;
                            yj4Var = pj4Var.a;
                            qj4Var.s = false;
                            qj4Var.o = null;
                            SystemClock.elapsedRealtime();
                            xj4Var = yj4Var.b;
                            j2 = yj4Var.e;
                            if (xj4Var != null || (str2 = xj4Var.g) == null) {
                                uriK = null;
                            } else {
                                uriK = e94.K(str3, str2);
                            }
                            mj4VarD = qj4Var.d(uriK, i2, true);
                            hm9Var2.c = mj4VarD;
                            if (mj4VarD == null) {
                                str = yj4Var.g;
                                if (str == null) {
                                    uriK2 = null;
                                } else {
                                    uriK2 = e94.K(str3, str);
                                }
                                mj4VarD2 = qj4Var.d(uriK2, i2, false);
                                hm9Var2.c = mj4VarD2;
                                if (mj4VarD2 == null) {
                                    if (rj4Var3 == null) {
                                        AtomicInteger atomicInteger = rj4.L;
                                    } else {
                                        if (uri.equals(rj4Var3.m) || !rj4Var3.H) {
                                            long j12 = j9 + j2;
                                            if (yj4Var instanceof vj4) {
                                                if (!((vj4) yj4Var).l || (pj4Var.c == 0 && z12)) {
                                                    z12 = true;
                                                } else {
                                                    z12 = false;
                                                }
                                            }
                                            z2 = z12 || j12 < rj4Var3.f4096h;
                                        }
                                        if (z2 || !z) {
                                            j82 j82Var = qj4Var.a;
                                            b22Var = qj4Var.b;
                                            b bVar = qj4Var.f[i2];
                                            List list3 = qj4Var.f3975i;
                                            int selectionReason = qj4Var.q.getSelectionReason();
                                            Object selectionData = qj4Var.q.getSelectionData();
                                            boolean z13 = qj4Var.l;
                                            si5 si5Var = qj4Var.d;
                                            if (uriK2 == null) {
                                                aVar4.getClass();
                                                bArr = null;
                                                aVar2 = aVar4;
                                            } else {
                                                aVar2 = aVar4;
                                                bArr = (byte[]) aVar2.a.get(uriK2);
                                            }
                                            if (uriK == null) {
                                                bArr2 = null;
                                            } else {
                                                bArr2 = (byte[]) aVar2.a.get(uriK);
                                            }
                                            zx7 zx7Var = qj4Var.k;
                                            AtomicInteger atomicInteger2 = rj4.L;
                                            map = Collections.EMPTY_MAP;
                                            Uri uriK3 = e94.K(str3, yj4Var.a);
                                            long j13 = yj4Var.f4638i;
                                            long j14 = yj4Var.j;
                                            if (z) {
                                                i3 = 8;
                                            } else {
                                                i3 = 0;
                                            }
                                            bxb.o(uriK3, "The uri must be set.");
                                            e22 e22Var3 = new e22(uriK3, 1, null, map, j13, j14, null, i3);
                                            if (bArr != null) {
                                                z3 = true;
                                            } else {
                                                z3 = false;
                                            }
                                            if (z3) {
                                                String str4 = yj4Var.f4637h;
                                                str4.getClass();
                                                bArrD = rj4.d(str4);
                                            } else {
                                                bArrD = null;
                                            }
                                            if (bArr != null) {
                                                bArrD.getClass();
                                                jhVar = new jh(b22Var, bArr, bArrD);
                                            } else {
                                                jhVar = b22Var;
                                            }
                                            xj4Var2 = yj4Var.b;
                                            if (xj4Var2 != null) {
                                                if (bArr2 != null) {
                                                    z7 = true;
                                                } else {
                                                    z7 = false;
                                                }
                                                if (z7) {
                                                    String str5 = xj4Var2.f4637h;
                                                    str5.getClass();
                                                    bArrD2 = rj4.d(str5);
                                                } else {
                                                    bArrD2 = null;
                                                }
                                                Uri uriK4 = e94.K(str3, xj4Var2.a);
                                                long j15 = xj4Var2.f4638i;
                                                long j16 = xj4Var2.j;
                                                bxb.o(uriK4, "The uri must be set.");
                                                e22 e22Var4 = new e22(uriK4, 1, null, map, j15, j16, null, 0);
                                                if (bArr2 != null) {
                                                    bArrD2.getClass();
                                                    jhVar2 = new jh(b22Var, bArr2, bArrD2);
                                                } else {
                                                    jhVar2 = b22Var;
                                                }
                                                b22Var2 = jhVar2;
                                                z4 = z7;
                                                e22Var = e22Var4;
                                            } else {
                                                e22Var = null;
                                                b22Var2 = null;
                                                z4 = false;
                                            }
                                            long j17 = j9 + j2;
                                            long j18 = j17 + yj4Var.c;
                                            i4 = ak4Var2.j + yj4Var.d;
                                            if (rj4Var3 != null) {
                                                e22Var2 = rj4Var3.q;
                                                if (e22Var != e22Var2 || (e22Var != null && e22Var2 != null && e22Var.a.equals(e22Var2.a) && e22Var.e == e22Var2.e)) {
                                                    z5 = true;
                                                } else {
                                                    z5 = false;
                                                }
                                                uri2 = uri;
                                                if (uri2.equals(rj4Var3.m) || !rj4Var3.H) {
                                                    z6 = false;
                                                } else {
                                                    z6 = true;
                                                }
                                                pr4Var = rj4Var3.y;
                                                gl7 gl7Var2 = rj4Var3.z;
                                                if (z5 || !z6 || rj4Var3.J || rj4Var3.l != i4) {
                                                    ou0Var2 = null;
                                                } else {
                                                    ou0Var2 = rj4Var3.C;
                                                }
                                                ou0Var = ou0Var2;
                                                gl7Var = gl7Var2;
                                            } else {
                                                uri2 = uri;
                                                pr4Var = new pr4(null);
                                                gl7Var = new gl7(10);
                                                ou0Var = null;
                                            }
                                            pr4 pr4Var2 = pr4Var;
                                            long j19 = pj4Var.b;
                                            int i10 = pj4Var.c;
                                            boolean z14 = !z;
                                            boolean z15 = yj4Var.k;
                                            sparseArray = (SparseArray) si5Var.b;
                                            sdaVar = (sda) sparseArray.get(i4);
                                            if (sdaVar == null) {
                                                sdaVar = new sda(9223372036854775806L);
                                                sparseArray.put(i4, sdaVar);
                                            }
                                            hm9Var2.c = new rj4(j82Var, jhVar, e22Var3, bVar, z3, b22Var2, e22Var, z4, uri2, list3, selectionReason, selectionData, j17, j18, j19, i10, z14, i4, z15, z13, sdaVar, yj4Var.f, ou0Var, pr4Var2, gl7Var, z2, zx7Var);
                                        }
                                    }
                                    if (z2) {
                                    }
                                    j82 j82Var2 = qj4Var.a;
                                    b22Var = qj4Var.b;
                                    b bVar2 = qj4Var.f[i2];
                                    List list4 = qj4Var.f3975i;
                                    int selectionReason2 = qj4Var.q.getSelectionReason();
                                    Object selectionData2 = qj4Var.q.getSelectionData();
                                    boolean z16 = qj4Var.l;
                                    si5 si5Var2 = qj4Var.d;
                                    if (uriK2 == null) {
                                        aVar4.getClass();
                                        bArr = null;
                                        aVar2 = aVar4;
                                    } else {
                                        aVar2 = aVar4;
                                        bArr = (byte[]) aVar2.a.get(uriK2);
                                    }
                                    if (uriK == null) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = (byte[]) aVar2.a.get(uriK);
                                    }
                                    zx7 zx7Var2 = qj4Var.k;
                                    AtomicInteger atomicInteger3 = rj4.L;
                                    map = Collections.EMPTY_MAP;
                                    Uri uriK5 = e94.K(str3, yj4Var.a);
                                    long j110 = yj4Var.f4638i;
                                    long j111 = yj4Var.j;
                                    if (z) {
                                        i3 = 8;
                                    } else {
                                        i3 = 0;
                                    }
                                    bxb.o(uriK5, "The uri must be set.");
                                    e22 e22Var5 = new e22(uriK5, 1, null, map, j110, j111, null, i3);
                                    if (bArr != null) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        String str6 = yj4Var.f4637h;
                                        str6.getClass();
                                        bArrD = rj4.d(str6);
                                    } else {
                                        bArrD = null;
                                    }
                                    if (bArr != null) {
                                        bArrD.getClass();
                                        jhVar = new jh(b22Var, bArr, bArrD);
                                    } else {
                                        jhVar = b22Var;
                                    }
                                    xj4Var2 = yj4Var.b;
                                    if (xj4Var2 != null) {
                                        if (bArr2 != null) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        if (z7) {
                                            String str7 = xj4Var2.f4637h;
                                            str7.getClass();
                                            bArrD2 = rj4.d(str7);
                                        } else {
                                            bArrD2 = null;
                                        }
                                        Uri uriK6 = e94.K(str3, xj4Var2.a);
                                        long j112 = xj4Var2.f4638i;
                                        long j113 = xj4Var2.j;
                                        bxb.o(uriK6, "The uri must be set.");
                                        e22 e22Var6 = new e22(uriK6, 1, null, map, j112, j113, null, 0);
                                        if (bArr2 != null) {
                                            bArrD2.getClass();
                                            jhVar2 = new jh(b22Var, bArr2, bArrD2);
                                        } else {
                                            jhVar2 = b22Var;
                                        }
                                        b22Var2 = jhVar2;
                                        z4 = z7;
                                        e22Var = e22Var6;
                                    } else {
                                        e22Var = null;
                                        b22Var2 = null;
                                        z4 = false;
                                    }
                                    long j114 = j9 + j2;
                                    long j115 = j114 + yj4Var.c;
                                    i4 = ak4Var2.j + yj4Var.d;
                                    if (rj4Var3 != null) {
                                        e22Var2 = rj4Var3.q;
                                        if (e22Var != e22Var2) {
                                            z5 = true;
                                        } else {
                                            z5 = true;
                                        }
                                        uri2 = uri;
                                        if (uri2.equals(rj4Var3.m)) {
                                            z6 = false;
                                        } else {
                                            z6 = false;
                                        }
                                        pr4Var = rj4Var3.y;
                                        gl7 gl7Var3 = rj4Var3.z;
                                        if (z5) {
                                            ou0Var2 = null;
                                        } else {
                                            ou0Var2 = null;
                                        }
                                        ou0Var = ou0Var2;
                                        gl7Var = gl7Var3;
                                    } else {
                                        uri2 = uri;
                                        pr4Var = new pr4(null);
                                        gl7Var = new gl7(10);
                                        ou0Var = null;
                                    }
                                    pr4 pr4Var3 = pr4Var;
                                    long j116 = pj4Var.b;
                                    int i11 = pj4Var.c;
                                    boolean z17 = !z;
                                    boolean z18 = yj4Var.k;
                                    sparseArray = (SparseArray) si5Var2.b;
                                    sdaVar = (sda) sparseArray.get(i4);
                                    if (sdaVar == null) {
                                        sdaVar = new sda(9223372036854775806L);
                                        sparseArray.put(i4, sdaVar);
                                    }
                                    hm9Var2.c = new rj4(j82Var2, jhVar, e22Var5, bVar2, z3, b22Var2, e22Var, z4, uri2, list4, selectionReason2, selectionData2, j114, j115, j116, i11, z17, i4, z18, z16, sdaVar, yj4Var.f, ou0Var, pr4Var3, gl7Var, z2, zx7Var2);
                                }
                            }
                        } else if (!ak4Var2.o) {
                            hm9Var2.d = uri;
                            qj4Var.s &= uri.equals(qj4Var.o);
                            qj4Var.o = uri;
                        } else if (z9 || immutableList.isEmpty()) {
                            hm9Var2.b = true;
                        } else {
                            pj4Var = new pj4((yj4) l55.E(immutableList), (j11 + ((long) immutableList.size())) - 1, -1);
                            z = pj4Var.d;
                            yj4Var = pj4Var.a;
                            qj4Var.s = false;
                            qj4Var.o = null;
                            SystemClock.elapsedRealtime();
                            xj4Var = yj4Var.b;
                            j2 = yj4Var.e;
                            if (xj4Var != null) {
                                uriK = null;
                            } else {
                                uriK = null;
                            }
                            mj4VarD = qj4Var.d(uriK, i2, true);
                            hm9Var2.c = mj4VarD;
                            if (mj4VarD == null) {
                                str = yj4Var.g;
                                if (str == null) {
                                    uriK2 = null;
                                } else {
                                    uriK2 = e94.K(str3, str);
                                }
                                mj4VarD2 = qj4Var.d(uriK2, i2, false);
                                hm9Var2.c = mj4VarD2;
                                if (mj4VarD2 == null) {
                                    if (rj4Var3 == null) {
                                        AtomicInteger atomicInteger4 = rj4.L;
                                    } else {
                                        if (uri.equals(rj4Var3.m)) {
                                            long j117 = j9 + j2;
                                            if (yj4Var instanceof vj4) {
                                                if (((vj4) yj4Var).l) {
                                                    z12 = true;
                                                } else {
                                                    z12 = true;
                                                }
                                            }
                                            if (z12) {
                                            }
                                        } else {
                                            long j118 = j9 + j2;
                                            if (yj4Var instanceof vj4) {
                                                if (((vj4) yj4Var).l) {
                                                    z12 = true;
                                                } else {
                                                    z12 = true;
                                                }
                                            }
                                            if (z12) {
                                            }
                                        }
                                        if (z2) {
                                        }
                                        j82 j82Var3 = qj4Var.a;
                                        b22Var = qj4Var.b;
                                        b bVar3 = qj4Var.f[i2];
                                        List list5 = qj4Var.f3975i;
                                        int selectionReason3 = qj4Var.q.getSelectionReason();
                                        Object selectionData3 = qj4Var.q.getSelectionData();
                                        boolean z19 = qj4Var.l;
                                        si5 si5Var3 = qj4Var.d;
                                        if (uriK2 == null) {
                                            aVar4.getClass();
                                            bArr = null;
                                            aVar2 = aVar4;
                                        } else {
                                            aVar2 = aVar4;
                                            bArr = (byte[]) aVar2.a.get(uriK2);
                                        }
                                        if (uriK == null) {
                                            bArr2 = null;
                                        } else {
                                            bArr2 = (byte[]) aVar2.a.get(uriK);
                                        }
                                        zx7 zx7Var3 = qj4Var.k;
                                        AtomicInteger atomicInteger5 = rj4.L;
                                        map = Collections.EMPTY_MAP;
                                        Uri uriK7 = e94.K(str3, yj4Var.a);
                                        long j119 = yj4Var.f4638i;
                                        long j1110 = yj4Var.j;
                                        if (z) {
                                            i3 = 8;
                                        } else {
                                            i3 = 0;
                                        }
                                        bxb.o(uriK7, "The uri must be set.");
                                        e22 e22Var7 = new e22(uriK7, 1, null, map, j119, j1110, null, i3);
                                        if (bArr != null) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (z3) {
                                            String str8 = yj4Var.f4637h;
                                            str8.getClass();
                                            bArrD = rj4.d(str8);
                                        } else {
                                            bArrD = null;
                                        }
                                        if (bArr != null) {
                                            bArrD.getClass();
                                            jhVar = new jh(b22Var, bArr, bArrD);
                                        } else {
                                            jhVar = b22Var;
                                        }
                                        xj4Var2 = yj4Var.b;
                                        if (xj4Var2 != null) {
                                            if (bArr2 != null) {
                                                z7 = true;
                                            } else {
                                                z7 = false;
                                            }
                                            if (z7) {
                                                String str9 = xj4Var2.f4637h;
                                                str9.getClass();
                                                bArrD2 = rj4.d(str9);
                                            } else {
                                                bArrD2 = null;
                                            }
                                            Uri uriK8 = e94.K(str3, xj4Var2.a);
                                            long j1111 = xj4Var2.f4638i;
                                            long j1112 = xj4Var2.j;
                                            bxb.o(uriK8, "The uri must be set.");
                                            e22 e22Var8 = new e22(uriK8, 1, null, map, j1111, j1112, null, 0);
                                            if (bArr2 != null) {
                                                bArrD2.getClass();
                                                jhVar2 = new jh(b22Var, bArr2, bArrD2);
                                            } else {
                                                jhVar2 = b22Var;
                                            }
                                            b22Var2 = jhVar2;
                                            z4 = z7;
                                            e22Var = e22Var8;
                                        } else {
                                            e22Var = null;
                                            b22Var2 = null;
                                            z4 = false;
                                        }
                                        long j1113 = j9 + j2;
                                        long j1114 = j1113 + yj4Var.c;
                                        i4 = ak4Var2.j + yj4Var.d;
                                        if (rj4Var3 != null) {
                                            e22Var2 = rj4Var3.q;
                                            if (e22Var != e22Var2) {
                                                z5 = true;
                                            } else {
                                                z5 = true;
                                            }
                                            uri2 = uri;
                                            if (uri2.equals(rj4Var3.m)) {
                                                z6 = false;
                                            } else {
                                                z6 = false;
                                            }
                                            pr4Var = rj4Var3.y;
                                            gl7 gl7Var4 = rj4Var3.z;
                                            if (z5) {
                                                ou0Var2 = null;
                                            } else {
                                                ou0Var2 = null;
                                            }
                                            ou0Var = ou0Var2;
                                            gl7Var = gl7Var4;
                                        } else {
                                            uri2 = uri;
                                            pr4Var = new pr4(null);
                                            gl7Var = new gl7(10);
                                            ou0Var = null;
                                        }
                                        pr4 pr4Var4 = pr4Var;
                                        long j1115 = pj4Var.b;
                                        int i12 = pj4Var.c;
                                        boolean z110 = !z;
                                        boolean z111 = yj4Var.k;
                                        sparseArray = (SparseArray) si5Var3.b;
                                        sdaVar = (sda) sparseArray.get(i4);
                                        if (sdaVar == null) {
                                            sdaVar = new sda(9223372036854775806L);
                                            sparseArray.put(i4, sdaVar);
                                        }
                                        hm9Var2.c = new rj4(j82Var3, jhVar, e22Var7, bVar3, z3, b22Var2, e22Var, z4, uri2, list5, selectionReason3, selectionData3, j1113, j1114, j1115, i12, z110, i4, z111, z19, sdaVar, yj4Var.f, ou0Var, pr4Var4, gl7Var, z2, zx7Var3);
                                    }
                                    if (z2) {
                                    }
                                    j82 j82Var4 = qj4Var.a;
                                    b22Var = qj4Var.b;
                                    b bVar4 = qj4Var.f[i2];
                                    List list6 = qj4Var.f3975i;
                                    int selectionReason4 = qj4Var.q.getSelectionReason();
                                    Object selectionData4 = qj4Var.q.getSelectionData();
                                    boolean z112 = qj4Var.l;
                                    si5 si5Var4 = qj4Var.d;
                                    if (uriK2 == null) {
                                        aVar4.getClass();
                                        bArr = null;
                                        aVar2 = aVar4;
                                    } else {
                                        aVar2 = aVar4;
                                        bArr = (byte[]) aVar2.a.get(uriK2);
                                    }
                                    if (uriK == null) {
                                        bArr2 = null;
                                    } else {
                                        bArr2 = (byte[]) aVar2.a.get(uriK);
                                    }
                                    zx7 zx7Var4 = qj4Var.k;
                                    AtomicInteger atomicInteger6 = rj4.L;
                                    map = Collections.EMPTY_MAP;
                                    Uri uriK9 = e94.K(str3, yj4Var.a);
                                    long j1116 = yj4Var.f4638i;
                                    long j1117 = yj4Var.j;
                                    if (z) {
                                        i3 = 8;
                                    } else {
                                        i3 = 0;
                                    }
                                    bxb.o(uriK9, "The uri must be set.");
                                    e22 e22Var9 = new e22(uriK9, 1, null, map, j1116, j1117, null, i3);
                                    if (bArr != null) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z3) {
                                        String str10 = yj4Var.f4637h;
                                        str10.getClass();
                                        bArrD = rj4.d(str10);
                                    } else {
                                        bArrD = null;
                                    }
                                    if (bArr != null) {
                                        bArrD.getClass();
                                        jhVar = new jh(b22Var, bArr, bArrD);
                                    } else {
                                        jhVar = b22Var;
                                    }
                                    xj4Var2 = yj4Var.b;
                                    if (xj4Var2 != null) {
                                        if (bArr2 != null) {
                                            z7 = true;
                                        } else {
                                            z7 = false;
                                        }
                                        if (z7) {
                                            String str11 = xj4Var2.f4637h;
                                            str11.getClass();
                                            bArrD2 = rj4.d(str11);
                                        } else {
                                            bArrD2 = null;
                                        }
                                        Uri uriK10 = e94.K(str3, xj4Var2.a);
                                        long j1118 = xj4Var2.f4638i;
                                        long j1119 = xj4Var2.j;
                                        bxb.o(uriK10, "The uri must be set.");
                                        e22 e22Var10 = new e22(uriK10, 1, null, map, j1118, j1119, null, 0);
                                        if (bArr2 != null) {
                                            bArrD2.getClass();
                                            jhVar2 = new jh(b22Var, bArr2, bArrD2);
                                        } else {
                                            jhVar2 = b22Var;
                                        }
                                        b22Var2 = jhVar2;
                                        z4 = z7;
                                        e22Var = e22Var10;
                                    } else {
                                        e22Var = null;
                                        b22Var2 = null;
                                        z4 = false;
                                    }
                                    long j11110 = j9 + j2;
                                    long j11111 = j11110 + yj4Var.c;
                                    i4 = ak4Var2.j + yj4Var.d;
                                    if (rj4Var3 != null) {
                                        e22Var2 = rj4Var3.q;
                                        if (e22Var != e22Var2) {
                                            z5 = true;
                                        } else {
                                            z5 = true;
                                        }
                                        uri2 = uri;
                                        if (uri2.equals(rj4Var3.m)) {
                                            z6 = false;
                                        } else {
                                            z6 = false;
                                        }
                                        pr4Var = rj4Var3.y;
                                        gl7 gl7Var5 = rj4Var3.z;
                                        if (z5) {
                                            ou0Var2 = null;
                                        } else {
                                            ou0Var2 = null;
                                        }
                                        ou0Var = ou0Var2;
                                        gl7Var = gl7Var5;
                                    } else {
                                        uri2 = uri;
                                        pr4Var = new pr4(null);
                                        gl7Var = new gl7(10);
                                        ou0Var = null;
                                    }
                                    pr4 pr4Var5 = pr4Var;
                                    long j11112 = pj4Var.b;
                                    int i13 = pj4Var.c;
                                    boolean z113 = !z;
                                    boolean z114 = yj4Var.k;
                                    sparseArray = (SparseArray) si5Var4.b;
                                    sdaVar = (sda) sparseArray.get(i4);
                                    if (sdaVar == null) {
                                        sdaVar = new sda(9223372036854775806L);
                                        sparseArray.put(i4, sdaVar);
                                    }
                                    hm9Var2.c = new rj4(j82Var4, jhVar, e22Var9, bVar4, z3, b22Var2, e22Var, z4, uri2, list6, selectionReason4, selectionData4, j11110, j11111, j11112, i13, z113, i4, z114, z112, sdaVar, yj4Var.f, ou0Var, pr4Var5, gl7Var, z2, zx7Var4);
                                }
                            }
                        }
                        z8 = hm9Var2.b;
                        s61Var = (s61) hm9Var2.c;
                        uri3 = (Uri) hm9Var2.d;
                        if (z8) {
                            this.Q = C.TIME_UNSET;
                            this.T = true;
                            return true;
                        }
                        if (s61Var == null) {
                            if (uri3 != null) {
                                return false;
                            }
                            ((l82) ((sj4) this.c.b).b.d.get(uri3)).c(true);
                            return false;
                        }
                        if (s61Var instanceof rj4) {
                            rj4Var = (rj4) s61Var;
                            this.X = rj4Var;
                            this.F = rj4Var.d;
                            this.Q = C.TIME_UNSET;
                            this.n.add(rj4Var);
                            ev4VarBuilder = ImmutableList.builder();
                            for (mk4 mk4Var2 : this.v) {
                                ev4VarBuilder.d(Integer.valueOf(mk4Var2.q + mk4Var2.p));
                            }
                            ImmutableList immutableListB = ev4VarBuilder.b();
                            rj4Var.D = this;
                            rj4Var.I = immutableListB;
                            for (mk4 mk4Var3 : this.v) {
                                mk4Var3.getClass();
                                mk4Var3.C = rj4Var.k;
                                if (rj4Var.n) {
                                    mk4Var3.G = true;
                                }
                            }
                        }
                        this.u = s61Var;
                        mnaVar.Q(s61Var, this, this.f3730i.f(s61Var.c));
                        return true;
                    }
                    qj4Var.n = new BehindLiveWindowException();
                } else {
                    hm9Var2 = hm9Var;
                    hm9Var2.d = uri4;
                    qj4Var.s &= uri4.equals(qj4Var.o);
                    qj4Var.o = uri4;
                }
                z8 = hm9Var2.b;
                s61Var = (s61) hm9Var2.c;
                uri3 = (Uri) hm9Var2.d;
                if (z8) {
                    this.Q = C.TIME_UNSET;
                    this.T = true;
                    return true;
                }
                if (s61Var == null) {
                    if (uri3 != null) {
                        return false;
                    }
                    ((l82) ((sj4) this.c.b).b.d.get(uri3)).c(true);
                    return false;
                }
                if (s61Var instanceof rj4) {
                    rj4Var = (rj4) s61Var;
                    this.X = rj4Var;
                    this.F = rj4Var.d;
                    this.Q = C.TIME_UNSET;
                    this.n.add(rj4Var);
                    ev4VarBuilder = ImmutableList.builder();
                    while (i5 < r5) {
                        ev4VarBuilder.d(Integer.valueOf(mk4Var2.q + mk4Var2.p));
                    }
                    ImmutableList immutableListB2 = ev4VarBuilder.b();
                    rj4Var.D = this;
                    rj4Var.I = immutableListB2;
                    while (i6 < r4) {
                        mk4Var3.getClass();
                        mk4Var3.C = rj4Var.k;
                        if (rj4Var.n) {
                            mk4Var3.G = true;
                        }
                    }
                }
                this.u = s61Var;
                mnaVar.Q(s61Var, this, this.f3730i.f(s61Var.c));
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.pb9
    public final boolean isLoading() {
        return this.j.A();
    }

    public final wga k(uga[] ugaVarArr) {
        for (int i2 = 0; i2 < ugaVarArr.length; i2++) {
            uga ugaVar = ugaVarArr[i2];
            b[] bVarArr = new b[ugaVar.a];
            for (int i3 = 0; i3 < ugaVar.a; i3++) {
                b bVar = ugaVar.d[i3];
                int iC = this.g.c(bVar);
                mx3 mx3VarA = bVar.a();
                mx3VarA.L = iC;
                bVarArr[i3] = new b(mx3VarA);
            }
            ugaVarArr[i2] = new uga(ugaVar.b, bVarArr);
        }
        return new wga(ugaVarArr);
    }

    @Override // defpackage.kw5
    public final void l(nw5 nw5Var, long j, long j2, int i2) {
        ew5 ew5Var;
        s61 s61Var = (s61) nw5Var;
        if (i2 == 0) {
            long j3 = s61Var.a;
            ew5Var = new ew5(s61Var.b);
        } else {
            long j4 = s61Var.a;
            fw9 fw9Var = s61Var.f4097i;
            Uri uri = fw9Var.c;
            ew5Var = new ew5(j2, fw9Var.d);
        }
        ew5 ew5Var2 = ew5Var;
        this.k.g(ew5Var2, s61Var.c, this.b, s61Var.d, s61Var.e, s61Var.f, s61Var.g, s61Var.f4096h, i2);
    }

    @Override // defpackage.kw5
    public final dw5 m(nw5 nw5Var, long j, long j2, IOException iOException, int i2) {
        boolean zG;
        dw5 dw5Var;
        int i3;
        s61 s61Var = (s61) nw5Var;
        boolean z = s61Var instanceof rj4;
        if (z && !((rj4) s61Var).K && (iOException instanceof HttpDataSource$InvalidResponseCodeException) && ((i3 = ((HttpDataSource$InvalidResponseCodeException) iOException).responseCode) == 410 || i3 == 404)) {
            return mna.f3659h;
        }
        long j3 = s61Var.f4097i.b;
        fw9 fw9Var = s61Var.f4097i;
        Uri uri = fw9Var.c;
        ew5 ew5Var = new ew5(j2, fw9Var.d);
        jya.b0(s61Var.g);
        jya.b0(s61Var.f4096h);
        m10 m10Var = new m10(iOException, i2, 10);
        qj4 qj4Var = this.d;
        cw5 cw5VarK = jx6.k(qj4Var.q);
        this.f3730i.getClass();
        dw5 dw5VarD = mf9.d(cw5VarK, m10Var);
        if (dw5VarD == null || dw5VarD.a != 2) {
            zG = false;
        } else {
            long j4 = dw5VarD.b;
            fg3 fg3Var = qj4Var.q;
            zG = fg3Var.g(fg3Var.indexOf(qj4Var.f3974h.a(s61Var.d)), j4);
        }
        if (zG) {
            if (z && j3 == 0) {
                ArrayList arrayList = this.n;
                bxb.m(((rj4) arrayList.remove(arrayList.size() - 1)) == s61Var);
                if (arrayList.isEmpty()) {
                    this.Q = this.P;
                } else {
                    ((rj4) l55.E(arrayList)).J = true;
                }
            }
            dw5Var = mna.f3660i;
        } else {
            long j5 = mf9.j(m10Var);
            dw5Var = j5 != C.TIME_UNSET ? new dw5(0, j5, false) : mna.j;
        }
        dw5 dw5Var2 = dw5Var;
        boolean zA = dw5Var2.a();
        this.k.e(ew5Var, s61Var.c, this.b, s61Var.d, s61Var.e, s61Var.f, s61Var.g, s61Var.f4096h, iOException, !zA);
        if (!zA) {
            this.u = null;
        }
        if (zG) {
            if (!this.D) {
                yw5 yw5Var = new yw5();
                yw5Var.a = this.P;
                i(new zw5(yw5Var));
                return dw5Var2;
            }
            this.c.h(this);
        }
        return dw5Var2;
    }

    public final void o(int i2) {
        ArrayList arrayList;
        bxb.m(!this.j.A());
        loop0: while (true) {
            arrayList = this.n;
            if (i2 >= arrayList.size()) {
                i2 = -1;
                break;
            }
            int i3 = i2;
            while (true) {
                if (i3 >= arrayList.size()) {
                    rj4 rj4Var = (rj4) arrayList.get(i2);
                    int i4 = 0;
                    while (true) {
                        if (i4 >= this.v.length) {
                            break loop0;
                        }
                        if (this.v[i4].p() > rj4Var.e(i4)) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                } else if (((rj4) arrayList.get(i3)).n) {
                    break;
                } else {
                    i3++;
                }
            }
            i2++;
        }
        if (i2 == -1) {
            return;
        }
        long j = p().f4096h;
        rj4 rj4Var2 = (rj4) arrayList.get(i2);
        jya.T(arrayList, i2, arrayList.size());
        for (int i5 = 0; i5 < this.v.length; i5++) {
            this.v[i5].k(rj4Var2.e(i5));
        }
        if (arrayList.isEmpty()) {
            this.Q = this.P;
        } else {
            ((rj4) l55.E(arrayList)).J = true;
        }
        this.T = false;
        this.k.h(this.A, rj4Var2.g, j);
    }

    @Override // defpackage.ow5
    public final void onLoaderReleased() {
        for (mk4 mk4Var : this.v) {
            mk4Var.z(true);
            ab6 ab6Var = mk4Var.f4260h;
            if (ab6Var != null) {
                ab6Var.O(mk4Var.e);
                mk4Var.f4260h = null;
                mk4Var.g = null;
            }
        }
    }

    public final rj4 p() {
        return (rj4) yz0.e(1, this.n);
    }

    public final boolean r() {
        return this.Q != C.TIME_UNSET;
    }

    @Override // defpackage.pb9
    public final void reevaluateBuffer(long j) {
        mna mnaVar = this.j;
        if (mnaVar.w() || r()) {
            return;
        }
        boolean zA = mnaVar.A();
        qj4 qj4Var = this.d;
        List list = this.o;
        if (zA) {
            this.u.getClass();
            if (qj4Var.n != null ? false : qj4Var.q.f(j, this.u, list)) {
                mnaVar.n();
                return;
            }
            return;
        }
        int size = list.size();
        while (size > 0 && qj4Var.b((rj4) list.get(size - 1)) == 2) {
            size--;
        }
        if (size < list.size()) {
            o(size);
        }
        int size2 = (qj4Var.n != null || qj4Var.q.length() < 2) ? list.size() : qj4Var.q.evaluateQueueSize(j, list);
        if (size2 < this.n.size()) {
            o(size2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s() {
        int i2;
        if (!this.H && this.K == null && this.C) {
            int i3 = 0;
            for (mk4 mk4Var : this.v) {
                if (mk4Var.s() == null) {
                    return;
                }
            }
            wga wgaVar = this.I;
            if (wgaVar != null) {
                int i4 = wgaVar.a;
                int[] iArr = new int[i4];
                this.K = iArr;
                Arrays.fill(iArr, -1);
                for (int i5 = 0; i5 < i4; i5++) {
                    int i6 = 0;
                    while (true) {
                        mk4[] mk4VarArr = this.v;
                        if (i6 >= mk4VarArr.length) {
                            break;
                        }
                        b bVarS = mk4VarArr[i6].s();
                        bxb.n(bVarS);
                        b bVar = this.I.a(i5).d[0];
                        String str = bVarS.n;
                        String str2 = bVar.n;
                        int i7 = rk6.i(str);
                        if (i7 != 3) {
                            if (i7 == rk6.i(str2)) {
                                this.K[i5] = i6;
                                break;
                            }
                            i6++;
                        } else {
                            if (Objects.equals(str, str2) && (!(MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str)) || bVarS.I == bVar.I)) {
                                this.K[i5] = i6;
                                break;
                                break;
                            }
                            i6++;
                        }
                    }
                }
                ArrayList arrayList = this.s;
                int size = arrayList.size();
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    ((jk4) obj).b();
                }
                return;
            }
            int length = this.v.length;
            int i8 = 0;
            int i9 = -1;
            int i10 = -2;
            while (true) {
                int i11 = 1;
                if (i8 >= length) {
                    break;
                }
                b bVarS2 = this.v[i8].s();
                bxb.n(bVarS2);
                String str3 = bVarS2.n;
                if (rk6.o(str3)) {
                    i11 = 2;
                } else if (!rk6.k(str3)) {
                    i11 = rk6.n(str3) ? 3 : -2;
                }
                if (q(i11) > q(i10)) {
                    i9 = i8;
                    i10 = i11;
                } else if (i11 == i10 && i9 != -1) {
                    i9 = -1;
                }
                i8++;
            }
            uga ugaVar = this.d.f3974h;
            int i12 = ugaVar.a;
            this.L = -1;
            this.K = new int[length];
            for (int i13 = 0; i13 < length; i13++) {
                this.K[i13] = i13;
            }
            uga[] ugaVarArr = new uga[length];
            int i14 = 0;
            while (i14 < length) {
                b bVarS3 = this.v[i14].s();
                bxb.n(bVarS3);
                String str4 = this.a;
                b bVar2 = this.f;
                if (i14 == i9) {
                    b[] bVarArr = new b[i12];
                    for (int i15 = i3; i15 < i12; i15++) {
                        b bVarD = ugaVar.d[i15];
                        if (i10 == 1 && bVar2 != null) {
                            bVarD = bVarD.d(bVar2);
                        }
                        bVarArr[i15] = i12 == 1 ? bVarS3.d(bVarD) : n(bVarD, bVarS3, true);
                    }
                    ugaVarArr[i14] = new uga(str4, bVarArr);
                    this.L = i14;
                    i2 = 0;
                } else {
                    if (i10 != 2 || !rk6.k(bVarS3.n)) {
                        bVar2 = null;
                    }
                    StringBuilder sbS = ij6.s(str4, ":muxed:");
                    sbS.append(i14 < i9 ? i14 : i14 - 1);
                    i2 = 0;
                    ugaVarArr[i14] = new uga(sbS.toString(), n(bVar2, bVarS3, false));
                }
                i14++;
                i3 = i2;
            }
            int i16 = i3;
            this.I = k(ugaVarArr);
            bxb.m(this.J == null ? 1 : i16);
            this.J = Collections.EMPTY_SET;
            this.D = true;
            this.c.K();
        }
    }

    public final void t() throws IOException {
        this.j.maybeThrowError();
        qj4 qj4Var = this.d;
        BehindLiveWindowException behindLiveWindowException = qj4Var.n;
        if (behindLiveWindowException != null) {
            throw behindLiveWindowException;
        }
        Uri uri = qj4Var.o;
        if (uri == null || !qj4Var.s) {
            return;
        }
        l82 l82Var = (l82) qj4Var.g.d.get(uri);
        l82Var.b.maybeThrowError();
        IOException iOException = l82Var.j;
        if (iOException != null) {
            throw iOException;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [mk4[]] */
    /* JADX WARN: Type inference failed for: r1v1, types: [mk4[]] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [cha] */
    /* JADX WARN: Type inference failed for: r5v4, types: [mk4, u49] */
    /* JADX WARN: Type inference failed for: r5v6, types: [yn2] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // defpackage.fi3
    public final cha track(int i2, int i3) {
        Integer numValueOf = Integer.valueOf(i3);
        Set set = Y;
        boolean zContains = set.contains(numValueOf);
        HashSet hashSet = this.x;
        SparseIntArray sparseIntArray = this.y;
        ?? mk4Var = 0;
        mk4Var = 0;
        if (zContains) {
            bxb.h(set.contains(Integer.valueOf(i3)));
            int i4 = sparseIntArray.get(i3, -1);
            if (i4 != -1) {
                if (hashSet.add(Integer.valueOf(i3))) {
                    this.w[i4] = i2;
                }
                mk4Var = this.w[i4] == i2 ? this.v[i4] : j(i2, i3);
            }
        } else {
            int i5 = 0;
            while (true) {
                ?? r1 = this.v;
                if (i5 >= r1.length) {
                    break;
                }
                if (this.w[i5] == i2) {
                    mk4Var = r1[i5];
                    break;
                }
                i5++;
            }
        }
        if (mk4Var == 0) {
            if (this.U) {
                return j(i2, i3);
            }
            int length = this.v.length;
            boolean z = i3 == 1 || i3 == 2;
            mk4Var = new mk4(this.e, this.g, this.f3729h, this.t);
            mk4Var.t = this.P;
            if (z) {
                mk4Var.I = this.W;
                mk4Var.z = true;
            }
            long j = this.V;
            if (mk4Var.F != j) {
                mk4Var.F = j;
                mk4Var.z = true;
            }
            rj4 rj4Var = this.X;
            if (rj4Var != null) {
                mk4Var.C = rj4Var.k;
            }
            mk4Var.f = this;
            int i6 = length + 1;
            int[] iArrCopyOf = Arrays.copyOf(this.w, i6);
            this.w = iArrCopyOf;
            iArrCopyOf[length] = i2;
            mk4[] mk4VarArr = this.v;
            int i7 = jya.a;
            ?? CopyOf = Arrays.copyOf(mk4VarArr, mk4VarArr.length + 1);
            CopyOf[mk4VarArr.length] = mk4Var;
            this.v = (mk4[]) CopyOf;
            boolean[] zArrCopyOf = Arrays.copyOf(this.O, i6);
            this.O = zArrCopyOf;
            zArrCopyOf[length] = z;
            this.M |= z;
            hashSet.add(Integer.valueOf(i3));
            sparseIntArray.append(i3, length);
            if (q(i3) > q(this.A)) {
                this.B = length;
                this.A = i3;
            }
            this.N = Arrays.copyOf(this.N, i6);
        }
        if (i3 != 5) {
            return mk4Var;
        }
        if (this.z == null) {
            this.z = new lk4(mk4Var, this.l);
        }
        return this.z;
    }

    @Override // defpackage.kw5
    public final void u(nw5 nw5Var, long j, long j2) {
        s61 s61Var = (s61) nw5Var;
        this.u = null;
        if (s61Var instanceof mj4) {
            mj4 mj4Var = (mj4) s61Var;
            byte[] bArr = mj4Var.j;
            qj4 qj4Var = this.d;
            qj4Var.m = bArr;
            a aVar = qj4Var.j;
            Uri uri = mj4Var.b.a;
            byte[] bArr2 = mj4Var.l;
            bArr2.getClass();
            LinkedHashMap linkedHashMap = aVar.a;
            uri.getClass();
        }
        long j3 = s61Var.a;
        fw9 fw9Var = s61Var.f4097i;
        Uri uri2 = fw9Var.c;
        ew5 ew5Var = new ew5(j2, fw9Var.d);
        this.f3730i.getClass();
        this.k.d(ew5Var, s61Var.c, this.b, s61Var.d, s61Var.e, s61Var.f, s61Var.g, s61Var.f4096h);
        if (this.D) {
            this.c.h(this);
            return;
        }
        yw5 yw5Var = new yw5();
        yw5Var.a = this.P;
        i(new zw5(yw5Var));
    }

    public final void v(uga[] ugaVarArr, int... iArr) {
        this.I = k(ugaVarArr);
        this.J = new HashSet();
        for (int i2 : iArr) {
            this.J.add(this.I.a(i2));
        }
        this.L = 0;
        this.r.post(new lw3(this.c, 8));
        this.D = true;
    }

    public final void w() {
        for (mk4 mk4Var : this.v) {
            mk4Var.z(this.R);
        }
        this.R = false;
    }

    public final boolean x(long j, boolean z) {
        rj4 rj4Var;
        this.P = j;
        if (r()) {
            this.Q = j;
            return true;
        }
        boolean z2 = this.d.p;
        ArrayList arrayList = this.n;
        if (!z2) {
            rj4Var = null;
            break;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= arrayList.size()) {
                rj4Var = null;
                break;
            }
            rj4Var = (rj4) arrayList.get(i2);
            if (rj4Var.g == j) {
                break;
            }
            i2++;
        }
        if (this.C && !z) {
            int length = this.v.length;
            for (int i3 = 0; i3 < length; i3++) {
                mk4 mk4Var = this.v[i3];
                if ((rj4Var != null ? mk4Var.A(rj4Var.e(i3)) : mk4Var.B(j, false)) || (!this.O[i3] && this.M)) {
                }
            }
            return false;
        }
        this.Q = j;
        this.T = false;
        arrayList.clear();
        mna mnaVar = this.j;
        if (!mnaVar.A()) {
            mnaVar.d = null;
            w();
            return true;
        }
        if (this.C) {
            for (mk4 mk4Var2 : this.v) {
                mk4Var2.h();
            }
        }
        mnaVar.n();
        return true;
    }

    @Override // defpackage.fi3
    public final void f(m99 m99Var) {
    }
}
