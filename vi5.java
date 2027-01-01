package defpackage;

import com.facebook.g0;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.ParserException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class vi5 implements bi3 {
    public fi3 b;
    public int c;
    public int d;
    public int e;
    public tn6 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public di3 f4386h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e61 f4387i;
    public mo6 j;
    public final gl7 a = new gl7(6);
    public long f = -1;

    public final void a() {
        fi3 fi3Var = this.b;
        fi3Var.getClass();
        fi3Var.endTracks();
        this.b.f(new na0(C.TIME_UNSET));
        this.c = 6;
    }

    @Override // defpackage.bi3
    public final void b(fi3 fi3Var) {
        this.b = fi3Var;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00ff  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bi3
    public final int d(di3 di3Var, sp3 sp3Var) throws ParserException {
        String strO;
        hg3 hg3VarJ0;
        tn6 tn6Var;
        long j;
        int i2 = this.c;
        long j2 = -1;
        gl7 gl7Var = this.a;
        if (i2 == 0) {
            gl7Var.C(2);
            di3Var.readFully(gl7Var.a, 0, 2);
            int iZ = gl7Var.z();
            this.d = iZ;
            if (iZ == 65498) {
                if (this.f != -1) {
                    this.c = 4;
                    return 0;
                }
                a();
                return 0;
            }
            if ((iZ < 65488 || iZ > 65497) && iZ != 65281) {
                this.c = 1;
            }
            return 0;
        }
        if (i2 == 1) {
            gl7Var.C(2);
            di3Var.readFully(gl7Var.a, 0, 2);
            this.e = gl7Var.z() - 2;
            this.c = 2;
            return 0;
        }
        if (i2 != 2) {
            if (i2 != 4) {
                if (i2 != 5) {
                    if (i2 == 6) {
                        return -1;
                    }
                    g0.e();
                    return 0;
                }
                if (this.f4387i == null || di3Var != this.f4386h) {
                    this.f4386h = di3Var;
                    this.f4387i = new e61(di3Var, this.f);
                }
                mo6 mo6Var = this.j;
                mo6Var.getClass();
                int iD = mo6Var.d(this.f4387i, sp3Var);
                if (iD == 1) {
                    sp3Var.b += this.f;
                }
                return iD;
            }
            long position = di3Var.getPosition();
            long j3 = this.f;
            if (position != j3) {
                sp3Var.b = j3;
                return 1;
            }
            if (!di3Var.peekFully(gl7Var.a, 0, 1, true)) {
                a();
                return 0;
            }
            di3Var.resetPeekPosition();
            if (this.j == null) {
                this.j = new mo6(x1a.n9, 8);
            }
            e61 e61Var = new e61(di3Var, this.f);
            this.f4387i = e61Var;
            if (!this.j.e(e61Var)) {
                a();
                return 0;
            }
            mo6 mo6Var2 = this.j;
            long j4 = this.f;
            fi3 fi3Var = this.b;
            fi3Var.getClass();
            mo6Var2.b(new e61(7, j4, fi3Var));
            tn6 tn6Var2 = this.g;
            tn6Var2.getClass();
            fi3 fi3Var2 = this.b;
            fi3Var2.getClass();
            cha chaVarTrack = fi3Var2.track(1024, 4);
            mx3 mx3Var = new mx3();
            mx3Var.l = rk6.p("image/jpeg");
            mx3Var.k = new uj6(tn6Var2);
            dv9.t(mx3Var, chaVarTrack);
            this.c = 5;
            return 0;
        }
        if (this.d == 65505) {
            gl7 gl7Var2 = new gl7(this.e);
            di3Var.readFully(gl7Var2.a, 0, this.e);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(gl7Var2.o()) && (strO = gl7Var2.o()) != null) {
                long length = di3Var.getLength();
                if (length == -1) {
                    tn6Var = null;
                } else {
                    try {
                        hg3VarJ0 = lu0.j0(strO);
                    } catch (ParserException | NumberFormatException | XmlPullParserException unused) {
                        te6.J0("Ignoring unexpected XMP metadata");
                        hg3VarJ0 = null;
                    }
                    if (hg3VarJ0 == null) {
                        tn6Var = null;
                    } else {
                        ImmutableList immutableList = hg3VarJ0.b;
                        if (immutableList.size() < 2) {
                            tn6Var = null;
                        } else {
                            int size = immutableList.size() - 1;
                            long j5 = -1;
                            long j6 = -1;
                            long j7 = -1;
                            long j8 = -1;
                            boolean z = false;
                            while (size >= 0) {
                                rn6 rn6Var = (rn6) immutableList.get(size);
                                long j9 = j2;
                                boolean zEquals = MimeTypes.VIDEO_MP4.equals(rn6Var.a) | z;
                                if (size == 0) {
                                    length -= rn6Var.c;
                                    j = 0;
                                } else {
                                    j = length - rn6Var.b;
                                }
                                long j10 = length;
                                length = j;
                                if (!zEquals || length == j10) {
                                    z = zEquals;
                                } else {
                                    j8 = j10 - length;
                                    j7 = length;
                                    z = false;
                                }
                                if (size == 0) {
                                    j6 = j10;
                                    j5 = length;
                                }
                                size--;
                                j2 = j9;
                            }
                            long j11 = j2;
                            if (j7 == j11 || j8 == j11 || j5 == j11 || j6 == j11) {
                                tn6Var = null;
                            } else {
                                tn6Var = new tn6(j5, j6, hg3VarJ0.a, j7, j8);
                            }
                        }
                    }
                }
                this.g = tn6Var;
                if (tn6Var != null) {
                    this.f = tn6Var.d;
                }
            }
        } else {
            di3Var.skipFully(this.e);
        }
        this.c = 0;
        return 0;
    }

    @Override // defpackage.bi3
    public final boolean e(di3 di3Var) {
        y72 y72Var = (y72) di3Var;
        gl7 gl7Var = this.a;
        gl7Var.C(2);
        y72Var.peekFully(gl7Var.a, 0, 2, false);
        if (gl7Var.z() == 65496) {
            gl7Var.C(2);
            y72Var.peekFully(gl7Var.a, 0, 2, false);
            int iZ = gl7Var.z();
            this.d = iZ;
            if (iZ == 65504) {
                gl7Var.C(2);
                y72Var.peekFully(gl7Var.a, 0, 2, false);
                y72Var.b(gl7Var.z() - 2, false);
                gl7Var.C(2);
                y72Var.peekFully(gl7Var.a, 0, 2, false);
                this.d = gl7Var.z();
            }
            if (this.d == 65505) {
                y72Var.b(2, false);
                gl7Var.C(6);
                y72Var.peekFully(gl7Var.a, 0, 6, false);
                if (gl7Var.v() == 1165519206 && gl7Var.z() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.bi3
    public final void release() {
        mo6 mo6Var = this.j;
        if (mo6Var != null) {
            mo6Var.getClass();
        }
    }

    @Override // defpackage.bi3
    public final void seek(long j, long j2) {
        if (j == 0) {
            this.c = 0;
            this.j = null;
        } else if (this.c == 5) {
            mo6 mo6Var = this.j;
            mo6Var.getClass();
            mo6Var.seek(j, j2);
        }
    }
}
