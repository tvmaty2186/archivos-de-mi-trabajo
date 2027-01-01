package defpackage;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import com.facebook.g0;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.b;
import io.bidmachine.media3.extractor.text.SubtitleDecoderException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class taa extends tg0 implements Handler.Callback {
    public g31 A;
    public int B;
    public final Handler C;
    public final lf3 D;
    public final j72 E;
    public boolean F;
    public boolean G;
    public b H;
    public long I;
    public long J;
    public IOException K;
    public final ql4 r;
    public final j42 s;
    public fx1 t;
    public final p1a u;
    public boolean v;
    public int w;
    public n1a x;
    public s1a y;
    public g31 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public taa(lf3 lf3Var, Looper looper) {
        super(3);
        gb6 gb6Var = p1a.m9;
        this.D = lf3Var;
        this.C = looper == null ? null : new Handler(looper, this);
        this.u = gb6Var;
        this.r = new ql4(6);
        this.s = new j42(1);
        this.E = new j72(16, false);
        this.J = C.TIME_UNSET;
        this.I = C.TIME_UNSET;
    }

    public final void A() {
        ImmutableList immutableListOf = ImmutableList.of();
        C(this.I);
        dx1 dx1Var = new dx1(immutableListOf);
        Handler handler = this.C;
        if (handler != null) {
            handler.obtainMessage(1, dx1Var).sendToTarget();
        } else {
            E(dx1Var);
        }
    }

    public final long B() {
        if (this.B == -1) {
            return Long.MAX_VALUE;
        }
        this.z.getClass();
        if (this.B >= this.z.getEventTimeCount()) {
            return Long.MAX_VALUE;
        }
        return this.z.getEventTime(this.B);
    }

    public final long C(long j) {
        bxb.m(j != C.TIME_UNSET);
        return j - this.k;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0050  */
    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:27:0x0075  */
    public final void D() {
        n1a cn0Var;
        byte b = 1;
        this.v = true;
        b bVar = this.H;
        bVar.getClass();
        nl4 nl4Var = (nl4) ((gb6) this.u).a;
        String str = bVar.n;
        int i2 = bVar.I;
        if (str != null) {
            switch (str.hashCode()) {
                case 930165504:
                    b = !str.equals(MimeTypes.APPLICATION_MP4CEA608) ? (byte) -1 : (byte) 0;
                    break;
                case 1566015601:
                    if (!str.equals(MimeTypes.APPLICATION_CEA608)) {
                        b = -1;
                    }
                    break;
                case 1566016562:
                    b = !str.equals(MimeTypes.APPLICATION_CEA708) ? (byte) -1 : (byte) 2;
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                case 1:
                    cn0Var = new v21(str, i2);
                    break;
                case 2:
                    cn0Var = new c31(i2, bVar.q);
                    break;
                default:
                    if (nl4Var.c(bVar)) {
                        zg0.p(jl5.h("Attempted to create decoder for unsupported MIME type: ", str));
                        return;
                    }
                    z1a z1aVarM = nl4Var.m(bVar);
                    z1aVarM.getClass().getSimpleName().concat("Decoder");
                    cn0Var = new cn0(z1aVarM);
                    break;
                    break;
            }
        } else if (nl4Var.c(bVar)) {
            zg0.p(jl5.h("Attempted to create decoder for unsupported MIME type: ", str));
            return;
        } else {
            z1a z1aVarM2 = nl4Var.m(bVar);
            z1aVarM2.getClass().getSimpleName().concat("Decoder");
            cn0Var = new cn0(z1aVarM2);
        }
        this.x = cn0Var;
        cn0Var.a(this.l);
    }

    public final void E(dx1 dx1Var) {
        ImmutableList immutableList = dx1Var.a;
        lf3 lf3Var = this.D;
        lf3Var.a.m.e(27, new i52(immutableList, 3));
        rf3 rf3Var = lf3Var.a;
        rf3Var.b0 = dx1Var;
        rf3Var.m.e(27, new l52(dx1Var, 17));
    }

    public final void F() {
        this.y = null;
        this.B = -1;
        g31 g31Var = this.z;
        if (g31Var != null) {
            g31Var.h();
            this.z = null;
        }
        g31 g31Var2 = this.A;
        if (g31Var2 != null) {
            g31Var2.h();
            this.A = null;
        }
    }

    @Override // defpackage.tg0
    public final String g() {
        return "TextRenderer";
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            E((dx1) message.obj);
            return true;
        }
        g0.e();
        return false;
    }

    @Override // defpackage.tg0
    public final boolean i() {
        return this.G;
    }

    @Override // defpackage.tg0
    public final boolean k() {
        if (this.H != null) {
            if (this.K == null) {
                try {
                    w49 w49Var = this.f4198i;
                    w49Var.getClass();
                    w49Var.maybeThrowError();
                } catch (IOException e) {
                    this.K = e;
                }
            }
            if (this.K != null) {
                b bVar = this.H;
                bVar.getClass();
                if (Objects.equals(bVar.n, "application/x-media3-cues")) {
                    fx1 fx1Var = this.t;
                    fx1Var.getClass();
                    return fx1Var.c(this.I) != Long.MIN_VALUE;
                }
                if (!this.G) {
                    if (this.F) {
                        g31 g31Var = this.z;
                        long j = this.I;
                        if (g31Var == null || g31Var.getEventTime(g31Var.getEventTimeCount() - 1) <= j) {
                            g31 g31Var2 = this.A;
                            long j2 = this.I;
                            if ((g31Var2 == null || g31Var2.getEventTime(g31Var2.getEventTimeCount() - 1) <= j2) && this.y != null) {
                            }
                        }
                    }
                }
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.tg0
    public final void l() {
        this.H = null;
        this.J = C.TIME_UNSET;
        A();
        this.I = C.TIME_UNSET;
        if (this.x != null) {
            F();
            n1a n1aVar = this.x;
            n1aVar.getClass();
            n1aVar.release();
            this.x = null;
            this.w = 0;
        }
    }

    @Override // defpackage.tg0
    public final void n(long j, boolean z) {
        this.I = j;
        fx1 fx1Var = this.t;
        if (fx1Var != null) {
            fx1Var.clear();
        }
        A();
        this.F = false;
        this.G = false;
        this.J = C.TIME_UNSET;
        b bVar = this.H;
        if (bVar == null || Objects.equals(bVar.n, "application/x-media3-cues")) {
            return;
        }
        if (this.w == 0) {
            F();
            n1a n1aVar = this.x;
            n1aVar.getClass();
            n1aVar.flush();
            n1aVar.a(this.l);
            return;
        }
        F();
        n1a n1aVar2 = this.x;
        n1aVar2.getClass();
        n1aVar2.release();
        this.x = null;
        this.w = 0;
        D();
    }

    @Override // defpackage.tg0
    public final void s(b[] bVarArr, long j, long j2, xe6 xe6Var) {
        b bVar = bVarArr[0];
        this.H = bVar;
        if (Objects.equals(bVar.n, "application/x-media3-cues")) {
            this.t = this.H.J == 1 ? new ni6() : new x68(1);
            return;
        }
        z();
        if (this.x != null) {
            this.w = 1;
        } else {
            D();
        }
    }

    @Override // defpackage.tg0
    public final void u(long j, long j2) {
        boolean z;
        j72 j72Var;
        boolean z2;
        long eventTime;
        if (this.n) {
            long j3 = this.J;
            if (j3 != C.TIME_UNSET && j >= j3) {
                F();
                this.G = true;
            }
        }
        if (this.G) {
            return;
        }
        b bVar = this.H;
        bVar.getClass();
        boolean zEquals = Objects.equals(bVar.n, "application/x-media3-cues");
        Handler handler = this.C;
        j72 j72Var2 = this.E;
        boolean zA = false;
        zA = false;
        zA = false;
        if (zEquals) {
            this.t.getClass();
            if (!this.F) {
                j42 j42Var = this.s;
                if (t(j72Var2, j42Var, 0) == -4) {
                    if (j42Var.e(4)) {
                        this.F = true;
                    } else {
                        j42Var.j();
                        ByteBuffer byteBuffer = j42Var.e;
                        byteBuffer.getClass();
                        long j4 = j42Var.g;
                        byte[] bArrArray = byteBuffer.array();
                        int iArrayOffset = byteBuffer.arrayOffset();
                        int iLimit = byteBuffer.limit();
                        this.r.getClass();
                        Parcel parcelObtain = Parcel.obtain();
                        parcelObtain.unmarshall(bArrArray, iArrayOffset, iLimit);
                        parcelObtain.setDataPosition(0);
                        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
                        parcelObtain.recycle();
                        ArrayList parcelableArrayList = bundle.getParcelableArrayList("c");
                        parcelableArrayList.getClass();
                        qh1 qh1Var = new qh1(23);
                        ev4 ev4VarBuilder = ImmutableList.builder();
                        for (int i2 = 0; i2 < parcelableArrayList.size(); i2++) {
                            Bundle bundle2 = (Bundle) parcelableArrayList.get(i2);
                            bundle2.getClass();
                            ev4VarBuilder.d(qh1Var.apply(bundle2));
                        }
                        gx1 gx1Var = new gx1(ev4VarBuilder.b(), j4, bundle.getLong(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D));
                        j42Var.g();
                        zA = this.t.a(gx1Var, j);
                    }
                }
            }
            long jC = this.t.c(this.I);
            if (jC == Long.MIN_VALUE && this.F && !zA) {
                this.G = true;
            }
            if (jC != Long.MIN_VALUE && jC <= j) {
                zA = true;
            }
            if (zA) {
                ImmutableList immutableListB = this.t.b(j);
                long jE = this.t.e(j);
                C(jE);
                dx1 dx1Var = new dx1(immutableListB);
                if (handler != null) {
                    handler.obtainMessage(1, dx1Var).sendToTarget();
                } else {
                    E(dx1Var);
                }
                this.t.d(jE);
            }
            this.I = j;
            return;
        }
        z();
        this.I = j;
        if (this.A == null) {
            n1a n1aVar = this.x;
            n1aVar.getClass();
            n1aVar.setPositionUs(j);
            try {
                n1a n1aVar2 = this.x;
                n1aVar2.getClass();
                this.A = (g31) n1aVar2.dequeueOutputBuffer();
            } catch (SubtitleDecoderException e) {
                te6.c0("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.H, e);
                A();
                F();
                n1a n1aVar3 = this.x;
                n1aVar3.getClass();
                n1aVar3.release();
                this.x = null;
                this.w = 0;
                D();
                return;
            }
        }
        if (this.f4197h != 2) {
            return;
        }
        if (this.z != null) {
            long jB = B();
            z = false;
            while (jB <= j) {
                this.B++;
                jB = B();
                z = true;
            }
        } else {
            z = false;
        }
        g31 g31Var = this.A;
        if (g31Var == null) {
            j72Var = j72Var2;
            z2 = z;
        } else if (g31Var.e(4)) {
            if (!z && B() == Long.MAX_VALUE) {
                if (this.w == 2) {
                    F();
                    n1a n1aVar4 = this.x;
                    n1aVar4.getClass();
                    n1aVar4.release();
                    this.x = null;
                    this.w = 0;
                    D();
                } else {
                    F();
                    this.G = true;
                }
            }
            j72Var = j72Var2;
            z2 = z;
        } else {
            j72Var = j72Var2;
            if (g31Var.c <= j) {
                g31 g31Var2 = this.z;
                if (g31Var2 != null) {
                    z2 = z;
                    g31Var2.h();
                }
                z2 = z;
                this.B = g31Var.getNextEventTimeIndex(j);
                this.z = g31Var;
                this.A = null;
                z2 = true;
            }
        }
        if (z2) {
            this.z.getClass();
            int nextEventTimeIndex = this.z.getNextEventTimeIndex(j);
            if (nextEventTimeIndex == 0 || this.z.getEventTimeCount() == 0) {
                eventTime = this.z.c;
            } else {
                g31 g31Var3 = this.z;
                eventTime = nextEventTimeIndex == -1 ? g31Var3.getEventTime(g31Var3.getEventTimeCount() - 1) : g31Var3.getEventTime(nextEventTimeIndex - 1);
            }
            C(eventTime);
            dx1 dx1Var2 = new dx1(this.z.getCues(j));
            if (handler != null) {
                handler.obtainMessage(1, dx1Var2).sendToTarget();
            } else {
                E(dx1Var2);
            }
        }
        if (this.w == 2) {
            return;
        }
        while (!this.F) {
            try {
                s1a s1aVar = this.y;
                if (s1aVar == null) {
                    n1a n1aVar5 = this.x;
                    n1aVar5.getClass();
                    s1aVar = (s1a) n1aVar5.dequeueInputBuffer();
                    if (s1aVar == null) {
                        return;
                    } else {
                        this.y = s1aVar;
                    }
                }
                if (this.w == 1) {
                    s1aVar.b = 4;
                    n1a n1aVar6 = this.x;
                    n1aVar6.getClass();
                    n1aVar6.b(s1aVar);
                    this.y = null;
                    this.w = 2;
                    return;
                }
                int iT = t(j72Var, s1aVar, 0);
                if (iT == -4) {
                    if (s1aVar.e(4)) {
                        this.F = true;
                        this.v = false;
                    } else {
                        b bVar2 = (b) j72Var.c;
                        if (bVar2 == null) {
                            return;
                        }
                        s1aVar.j = bVar2.s;
                        s1aVar.j();
                        this.v &= !s1aVar.e(1);
                    }
                    if (!this.v) {
                        n1a n1aVar7 = this.x;
                        n1aVar7.getClass();
                        n1aVar7.b(s1aVar);
                        this.y = null;
                    }
                } else if (iT == -3) {
                    return;
                }
            } catch (SubtitleDecoderException e2) {
                te6.c0("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.H, e2);
                A();
                F();
                n1a n1aVar8 = this.x;
                n1aVar8.getClass();
                n1aVar8.release();
                this.x = null;
                this.w = 0;
                D();
                return;
            }
        }
    }

    @Override // defpackage.tg0
    public final int x(b bVar) {
        boolean zEquals = Objects.equals(bVar.n, "application/x-media3-cues");
        String str = bVar.n;
        if (!zEquals) {
            gb6 gb6Var = (gb6) this.u;
            gb6Var.getClass();
            if (!((nl4) gb6Var.a).c(bVar) && !Objects.equals(str, MimeTypes.APPLICATION_CEA608) && !Objects.equals(str, MimeTypes.APPLICATION_MP4CEA608) && !Objects.equals(str, MimeTypes.APPLICATION_CEA708)) {
                return rk6.n(str) ? tg0.a(1, 0, 0, 0) : tg0.a(0, 0, 0, 0);
            }
        }
        return tg0.a(bVar.M == 0 ? 4 : 2, 0, 0, 0);
    }

    public final void z() {
        bxb.l("Legacy decoding is disabled, can't handle " + this.H.n + " samples (expected application/x-media3-cues).", Objects.equals(this.H.n, MimeTypes.APPLICATION_CEA608) || Objects.equals(this.H.n, MimeTypes.APPLICATION_MP4CEA608) || Objects.equals(this.H.n, MimeTypes.APPLICATION_CEA708));
    }
}
