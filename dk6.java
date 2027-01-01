package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.facebook.g0;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.b;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class dk6 extends tg0 implements Handler.Callback {
    public long A;
    public final ck6 r;
    public final lf3 s;
    public final Handler t;
    public final yj6 u;
    public ofa v;
    public boolean w;
    public boolean x;
    public long y;
    public uj6 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dk6(lf3 lf3Var, Looper looper) {
        super(5);
        ck6 ck6Var = ck6.d;
        this.s = lf3Var;
        this.t = looper == null ? null : new Handler(looper, this);
        this.r = ck6Var;
        this.u = new yj6(1);
        this.A = C.TIME_UNSET;
    }

    public final long A(long j) {
        bxb.m(j != C.TIME_UNSET);
        bxb.m(this.A != C.TIME_UNSET);
        return j - this.A;
    }

    public final void B(uj6 uj6Var) {
        lf3 lf3Var = this.s;
        rf3 rf3Var = lf3Var.a;
        ce6 ce6Var = rf3Var.g0;
        pv5 pv5Var = rf3Var.m;
        zd6 zd6VarA = ce6Var.a();
        int i2 = 0;
        while (true) {
            tj6[] tj6VarArr = uj6Var.a;
            if (i2 >= tj6VarArr.length) {
                break;
            }
            tj6VarArr[i2].a(zd6VarA);
            i2++;
        }
        rf3Var.g0 = new ce6(zd6VarA);
        ce6 ce6VarA = rf3Var.a();
        if (!ce6VarA.equals(rf3Var.P)) {
            rf3Var.P = ce6VarA;
            pv5Var.c(14, new l52(lf3Var, 18));
        }
        pv5Var.c(28, new l52(uj6Var, 20));
        pv5Var.b();
    }

    @Override // defpackage.tg0
    public final String g() {
        return "MetadataRenderer";
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 1) {
            B((uj6) message.obj);
            return true;
        }
        g0.e();
        return false;
    }

    @Override // defpackage.tg0
    public final boolean i() {
        return this.x;
    }

    @Override // defpackage.tg0
    public final boolean k() {
        return true;
    }

    @Override // defpackage.tg0
    public final void l() {
        this.z = null;
        this.v = null;
        this.A = C.TIME_UNSET;
    }

    @Override // defpackage.tg0
    public final void n(long j, boolean z) {
        this.z = null;
        this.w = false;
        this.x = false;
    }

    @Override // defpackage.tg0
    public final void s(b[] bVarArr, long j, long j2, xe6 xe6Var) {
        this.v = this.r.k(bVarArr[0]);
        uj6 uj6Var = this.z;
        if (uj6Var != null) {
            long j3 = uj6Var.b;
            long j4 = (this.A + j3) - j2;
            if (j3 != j4) {
                uj6Var = new uj6(j4, uj6Var.a);
            }
            this.z = uj6Var;
        }
        this.A = j2;
    }

    @Override // defpackage.tg0
    public final void u(long j, long j2) {
        boolean z = true;
        while (z) {
            if (!this.w && this.z == null) {
                yj6 yj6Var = this.u;
                yj6Var.g();
                j72 j72Var = this.c;
                j72Var.j();
                int iT = t(j72Var, yj6Var, 0);
                if (iT == -4) {
                    if (yj6Var.e(4)) {
                        this.w = true;
                    } else if (yj6Var.g >= this.l) {
                        yj6Var.j = this.y;
                        yj6Var.j();
                        ofa ofaVar = this.v;
                        int i2 = jya.a;
                        uj6 uj6VarG = ofaVar.g(yj6Var);
                        if (uj6VarG != null) {
                            ArrayList arrayList = new ArrayList(uj6VarG.a.length);
                            z(uj6VarG, arrayList);
                            if (!arrayList.isEmpty()) {
                                this.z = new uj6(A(yj6Var.g), (tj6[]) arrayList.toArray(new tj6[0]));
                            }
                        }
                    }
                } else if (iT == -5) {
                    b bVar = (b) j72Var.c;
                    bVar.getClass();
                    this.y = bVar.s;
                }
            }
            uj6 uj6Var = this.z;
            if (uj6Var == null || uj6Var.b > A(j)) {
                z = false;
            } else {
                uj6 uj6Var2 = this.z;
                Handler handler = this.t;
                if (handler != null) {
                    handler.obtainMessage(1, uj6Var2).sendToTarget();
                } else {
                    B(uj6Var2);
                }
                this.z = null;
                z = true;
            }
            if (this.w && this.z == null) {
                this.x = true;
            }
        }
    }

    @Override // defpackage.tg0
    public final int x(b bVar) {
        if (this.r.q(bVar)) {
            return tg0.a(bVar.M == 0 ? 4 : 2, 0, 0, 0);
        }
        return tg0.a(0, 0, 0, 0);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003e  */
    public final void z(uj6 uj6Var, ArrayList arrayList) {
        int i2 = 0;
        while (true) {
            tj6[] tj6VarArr = uj6Var.a;
            if (i2 >= tj6VarArr.length) {
                return;
            }
            b wrappedMetadataFormat = tj6VarArr[i2].getWrappedMetadataFormat();
            if (wrappedMetadataFormat != null) {
                ck6 ck6Var = this.r;
                if (ck6Var.q(wrappedMetadataFormat)) {
                    ofa ofaVarK = ck6Var.k(wrappedMetadataFormat);
                    byte[] wrappedMetadataBytes = tj6VarArr[i2].getWrappedMetadataBytes();
                    wrappedMetadataBytes.getClass();
                    yj6 yj6Var = this.u;
                    yj6Var.g();
                    yj6Var.i(wrappedMetadataBytes.length);
                    yj6Var.e.put(wrappedMetadataBytes);
                    yj6Var.j();
                    uj6 uj6VarG = ofaVarK.g(yj6Var);
                    if (uj6VarG != null) {
                        z(uj6VarG, arrayList);
                    }
                } else {
                    arrayList.add(tj6VarArr[i2]);
                }
            } else {
                arrayList.add(tj6VarArr[i2]);
            }
            i2++;
        }
    }
}
