package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import com.cms.ad.sdk.api.Const;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class bc8 implements ci3 {
    public boolean e;
    public boolean f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f331h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public pp3 f332i;
    public gi3 j;
    public boolean k;
    public final tda a = new tda(0);
    public final hl7 c = new hl7(4096);
    public final SparseArray b = new SparseArray();
    public final xb8 d = new xb8(0);

    /* JADX WARN: Code duplicated, block: B:110:0x021c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [boolean, byte, int] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.ci3
    public final int b(ei3 ei3Var, sp3 sp3Var) throws EOFException, InterruptedIOException {
        char c;
        ?? r3;
        s53 ad4Var;
        long j;
        jna.i(this.j);
        long j2 = ((z72) ei3Var).c;
        long j3 = C.TIME_UNSET;
        xb8 xb8Var = this.d;
        if (j2 != -1) {
            c = 3;
            if (!xb8Var.d) {
                tda tdaVar = xb8Var.b;
                hl7 hl7Var = xb8Var.c;
                if (!xb8Var.f) {
                    z72 z72Var = (z72) ei3Var;
                    long j4 = z72Var.c;
                    int iMin = (int) Math.min(Const.REPORT_TIME_INTERVAL, j4);
                    long j5 = j4 - ((long) iMin);
                    if (z72Var.d != j5) {
                        sp3Var.b = j5;
                        return 1;
                    }
                    hl7Var.x(iMin);
                    z72Var.f = 0;
                    z72Var.peekFully(hl7Var.a, 0, iMin, false);
                    int i2 = hl7Var.b;
                    for (int i3 = hl7Var.c - 4; i3 >= i2; i3--) {
                        if (xb8.b(i3, hl7Var.a) == 442) {
                            hl7Var.A(i3 + 4);
                            long jC = xb8.c(hl7Var);
                            if (jC != C.TIME_UNSET) {
                                j3 = jC;
                                break;
                            }
                        }
                    }
                    xb8Var.f4555h = j3;
                    xb8Var.f = true;
                    return 0;
                }
                if (xb8Var.f4555h == C.TIME_UNSET) {
                    xb8Var.a(ei3Var);
                    return 0;
                }
                if (xb8Var.e) {
                    long j6 = xb8Var.g;
                    if (j6 == C.TIME_UNSET) {
                        xb8Var.a(ei3Var);
                        return 0;
                    }
                    long jB = tdaVar.b(xb8Var.f4555h) - tdaVar.b(j6);
                    xb8Var.f4556i = jB;
                    if (jB < 0) {
                        hw6.u0();
                        xb8Var.f4556i = C.TIME_UNSET;
                    }
                    xb8Var.a(ei3Var);
                    return 0;
                }
                z72 z72Var2 = (z72) ei3Var;
                int iMin2 = (int) Math.min(Const.REPORT_TIME_INTERVAL, z72Var2.c);
                if (z72Var2.d != 0) {
                    sp3Var.b = 0L;
                    return 1;
                }
                hl7Var.x(iMin2);
                z72Var2.f = 0;
                z72Var2.peekFully(hl7Var.a, 0, iMin2, false);
                int i4 = hl7Var.c;
                for (int i5 = hl7Var.b; i5 < i4 - 3; i5++) {
                    if (xb8.b(i5, hl7Var.a) == 442) {
                        hl7Var.A(i5 + 4);
                        long jC2 = xb8.c(hl7Var);
                        if (jC2 != C.TIME_UNSET) {
                            j = jC2;
                            xb8Var.g = j;
                            xb8Var.e = true;
                            return 0;
                        }
                    }
                }
                j = -9223372036854775807L;
                xb8Var.g = j;
                xb8Var.e = true;
                return 0;
            }
        } else {
            c = 3;
        }
        if (this.k) {
            r3 = 0;
        } else {
            this.k = true;
            long j7 = xb8Var.f4556i;
            if (j7 != C.TIME_UNSET) {
                r3 = 0;
                pp3 pp3Var = new pp3(new ck6(5), new ee6(xb8Var.b), j7, j7 + 1, 0L, j2, 188L, 1000);
                this.f332i = pp3Var;
                this.j.h((il0) pp3Var.c);
            } else {
                r3 = 0;
                this.j.h(new oa0(j7));
            }
        }
        pp3 pp3Var2 = this.f332i;
        if (pp3Var2 != null && ((jl0) pp3Var2.e) != null) {
            return pp3Var2.u(ei3Var, sp3Var);
        }
        z72 z72Var3 = (z72) ei3Var;
        z72Var3.f = r3;
        long peekPosition = j2 != -1 ? j2 - z72Var3.getPeekPosition() : -1L;
        if (peekPosition != -1 && peekPosition < 4) {
            return -1;
        }
        hl7 hl7Var2 = this.c;
        if (!z72Var3.peekFully(hl7Var2.a, r3, 4, true)) {
            return -1;
        }
        hl7Var2.A(r3);
        int iD = hl7Var2.d();
        if (iD == 441) {
            return -1;
        }
        if (iD == 442) {
            z72Var3.peekFully(hl7Var2.a, r3, 10, r3);
            hl7Var2.A(9);
            z72Var3.skipFully((hl7Var2.q() & 7) + 14);
            return r3;
        }
        if (iD == 443) {
            z72Var3.peekFully(hl7Var2.a, r3, 2, r3);
            hl7Var2.A(r3);
            z72Var3.skipFully(hl7Var2.v() + 6);
            return r3;
        }
        if (((iD & (-256)) >> 8) != 1) {
            z72Var3.skipFully(1);
            return r3;
        }
        int i6 = iD & 255;
        SparseArray sparseArray = this.b;
        zb8 zb8Var = (zb8) sparseArray.get(i6);
        if (!this.e) {
            if (zb8Var == null) {
                s53 s53Var = null;
                if (i6 == 189) {
                    ad4Var = new j3(null, r3);
                    this.f = true;
                    this.f331h = z72Var3.d;
                } else if ((iD & 224) == 192) {
                    ad4Var = new ro6(null);
                    this.f = true;
                    this.f331h = z72Var3.d;
                } else if ((iD & PsExtractor.VIDEO_STREAM_MASK) == 224) {
                    ad4Var = new ad4(null);
                    this.g = true;
                    this.f331h = z72Var3.d;
                } else if (s53Var != null) {
                    s53Var.c(this.j, new fla(i6, 256, 1, (byte) r3));
                    zb8Var = new zb8(s53Var, this.a);
                    sparseArray.put(i6, zb8Var);
                }
                s53Var = ad4Var;
                if (s53Var != null) {
                    s53Var.c(this.j, new fla(i6, 256, 1, (byte) r3));
                    zb8Var = new zb8(s53Var, this.a);
                    sparseArray.put(i6, zb8Var);
                }
            }
            if (z72Var3.d > ((this.f && this.g) ? this.f331h + PlaybackStateCompat.ACTION_PLAY_FROM_URI : PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED)) {
                this.e = true;
                this.j.endTracks();
            }
        }
        z72Var3.peekFully(hl7Var2.a, r3, 2, r3);
        hl7Var2.A(r3);
        int iV = hl7Var2.v() + 6;
        if (zb8Var == null) {
            z72Var3.skipFully(iV);
            return r3;
        }
        hl7Var2.x(iV);
        z72Var3.readFully(hl7Var2.a, r3, iV, r3);
        hl7Var2.A(6);
        s53 s53Var2 = zb8Var.a;
        b31 b31Var = zb8Var.c;
        hl7Var2.c(b31Var.d, r3, 3);
        b31Var.q(r3);
        b31Var.t(8);
        zb8Var.d = b31Var.h();
        zb8Var.e = b31Var.h();
        b31Var.t(6);
        hl7Var2.c(b31Var.d, r3, b31Var.i(8));
        b31Var.q(r3);
        tda tdaVar2 = zb8Var.b;
        zb8Var.g = 0L;
        if (zb8Var.d) {
            b31Var.t(4);
            long jI = ((long) b31Var.i(3)) << 30;
            b31Var.t(1);
            long jI2 = jI | ((long) (b31Var.i(15) << 15));
            b31Var.t(1);
            long jI3 = jI2 | ((long) b31Var.i(15));
            b31Var.t(1);
            if (!zb8Var.f && zb8Var.e) {
                b31Var.t(4);
                long jI4 = ((long) b31Var.i(3)) << 30;
                b31Var.t(1);
                long jI5 = jI4 | ((long) (b31Var.i(15) << 15));
                b31Var.t(1);
                long jI6 = ((long) b31Var.i(15)) | jI5;
                b31Var.t(1);
                tdaVar2.b(jI6);
                zb8Var.f = true;
            }
            zb8Var.g = tdaVar2.b(jI3);
        }
        s53Var2.b(4, zb8Var.g);
        s53Var2.a(hl7Var2);
        s53Var2.packetFinished();
        hl7Var2.z(hl7Var2.a.length);
        return r3;
    }

    @Override // defpackage.ci3
    public final void c(gi3 gi3Var) {
        this.j = gi3Var;
    }

    @Override // defpackage.ci3
    public final boolean d(ei3 ei3Var) {
        byte[] bArr = new byte[14];
        z72 z72Var = (z72) ei3Var;
        z72Var.peekFully(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            z72Var.c(bArr[13] & 7, false);
            z72Var.peekFully(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ci3
    public final void seek(long j, long j2) {
        long j3;
        SparseArray sparseArray = this.b;
        tda tdaVar = this.a;
        synchronized (tdaVar) {
            j3 = tdaVar.b;
        }
        boolean z = j3 == C.TIME_UNSET;
        if (!z) {
            long jC = tdaVar.c();
            z = (jC == C.TIME_UNSET || jC == 0 || jC == j2) ? false : true;
        }
        if (z) {
            tdaVar.d(j2);
        }
        pp3 pp3Var = this.f332i;
        if (pp3Var != null) {
            pp3Var.C(j2);
        }
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            zb8 zb8Var = (zb8) sparseArray.valueAt(i2);
            zb8Var.f = false;
            zb8Var.a.seek();
        }
    }

    @Override // defpackage.ci3
    public final void release() {
    }
}
