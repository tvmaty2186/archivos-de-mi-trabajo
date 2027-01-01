package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a43 implements r53, s53 {
    public final /* synthetic */ int a;
    public final Object b;
    public boolean c;
    public int d;
    public int e;
    public long f;
    public Object g;

    public a43(int i2) {
        this.a = i2;
        switch (i2) {
            case 3:
                this.b = new hl7(10);
                this.f = C.TIME_UNSET;
                break;
            default:
                this.b = new gl7(10);
                this.f = C.TIME_UNSET;
                break;
        }
    }

    @Override // defpackage.s53
    public void a(hl7 hl7Var) {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 1:
                if (this.c) {
                    if (this.d == 2) {
                        if (hl7Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (hl7Var.q() != 32) {
                                this.c = false;
                            }
                            this.d--;
                            z2 = this.c;
                        }
                        if (!z2) {
                        }
                    }
                    if (this.d == 1) {
                        if (hl7Var.a() == 0) {
                            z = false;
                        } else {
                            if (hl7Var.q() != 0) {
                                this.c = false;
                            }
                            this.d--;
                            z = this.c;
                        }
                        if (!z) {
                        }
                    }
                    int i2 = hl7Var.b;
                    int iA = hl7Var.a();
                    for (dha dhaVar : (dha[]) this.g) {
                        hl7Var.A(i2);
                        dhaVar.d(iA, hl7Var);
                    }
                    this.e += iA;
                }
                break;
            default:
                hl7 hl7Var2 = (hl7) this.b;
                jna.i((dha) this.g);
                if (this.c) {
                    int iA2 = hl7Var.a();
                    int i3 = this.e;
                    if (i3 < 10) {
                        int iMin = Math.min(iA2, 10 - i3);
                        System.arraycopy(hl7Var.a, hl7Var.b, hl7Var2.a, this.e, iMin);
                        if (this.e + iMin == 10) {
                            hl7Var2.A(0);
                            if (73 == hl7Var2.q() && 68 == hl7Var2.q() && 51 == hl7Var2.q()) {
                                hl7Var2.B(3);
                                this.d = hl7Var2.p() + 10;
                            } else {
                                hw6.u0();
                                this.c = false;
                            }
                        }
                    }
                    int iMin2 = Math.min(iA2, this.d - this.e);
                    ((dha) this.g).d(iMin2, hl7Var);
                    this.e += iMin2;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.r53, defpackage.s53
    public final void b(int i2, long j) {
        switch (this.a) {
            case 0:
                if ((i2 & 4) != 0) {
                    this.c = true;
                    this.f = j;
                    this.e = 0;
                    this.d = 2;
                    break;
                }
                break;
            case 1:
                if ((i2 & 4) != 0) {
                    this.c = true;
                    if (j != C.TIME_UNSET) {
                        this.f = j;
                    }
                    this.e = 0;
                    this.d = 2;
                    break;
                }
                break;
            case 2:
                if ((i2 & 4) != 0) {
                    this.c = true;
                    this.f = j;
                    this.d = 0;
                    this.e = 0;
                    break;
                }
                break;
            default:
                if ((i2 & 4) != 0) {
                    this.c = true;
                    if (j != C.TIME_UNSET) {
                        this.f = j;
                    }
                    this.d = 0;
                    this.e = 0;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.s53
    public void c(gi3 gi3Var, fla flaVar) {
        switch (this.a) {
            case 1:
                dha[] dhaVarArr = (dha[]) this.g;
                for (int i2 = 0; i2 < dhaVarArr.length; i2++) {
                    ela elaVar = (ela) ((List) this.b).get(i2);
                    flaVar.d();
                    flaVar.e();
                    dha dhaVarMo564track = gi3Var.mo564track(flaVar.e, 3);
                    nx3 nx3Var = new nx3();
                    flaVar.e();
                    nx3Var.a = (String) flaVar.f;
                    nx3Var.k = MimeTypes.APPLICATION_DVBSUBS;
                    nx3Var.m = Collections.singletonList(elaVar.b);
                    nx3Var.c = elaVar.a;
                    dhaVarMo564track.b(new ox3(nx3Var));
                    dhaVarArr[i2] = dhaVarMo564track;
                }
                break;
            default:
                flaVar.d();
                flaVar.e();
                dha dhaVarMo564track2 = gi3Var.mo564track(flaVar.e, 5);
                this.g = dhaVarMo564track2;
                nx3 nx3Var2 = new nx3();
                flaVar.e();
                nx3Var2.a = (String) flaVar.f;
                nx3Var2.k = MimeTypes.APPLICATION_ID3;
                dhaVarMo564track2.b(new ox3(nx3Var2));
                break;
        }
    }

    @Override // defpackage.r53
    public void i(gl7 gl7Var) {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.c) {
                    if (this.d == 2) {
                        if (gl7Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (gl7Var.t() != 32) {
                                this.c = false;
                            }
                            this.d--;
                            z2 = this.c;
                        }
                        if (!z2) {
                        }
                    }
                    if (this.d == 1) {
                        if (gl7Var.a() == 0) {
                            z = false;
                        } else {
                            if (gl7Var.t() != 0) {
                                this.c = false;
                            }
                            this.d--;
                            z = this.c;
                        }
                        if (!z) {
                        }
                    }
                    int i2 = gl7Var.b;
                    int iA = gl7Var.a();
                    for (cha chaVar : (cha[]) this.g) {
                        gl7Var.F(i2);
                        chaVar.a(gl7Var, iA, 0);
                    }
                    this.e += iA;
                }
                break;
            default:
                gl7 gl7Var2 = (gl7) this.b;
                bxb.n((cha) this.g);
                if (this.c) {
                    int iA2 = gl7Var.a();
                    int i3 = this.e;
                    if (i3 < 10) {
                        int iMin = Math.min(iA2, 10 - i3);
                        System.arraycopy(gl7Var.a, gl7Var.b, gl7Var2.a, this.e, iMin);
                        if (this.e + iMin == 10) {
                            gl7Var2.F(0);
                            if (73 == gl7Var2.t() && 68 == gl7Var2.t() && 51 == gl7Var2.t()) {
                                gl7Var2.G(3);
                                this.d = gl7Var2.s() + 10;
                            } else {
                                te6.J0("Discarding invalid ID3 tag");
                                this.c = false;
                            }
                        }
                    }
                    int iMin2 = Math.min(iA2, this.d - this.e);
                    ((cha) this.g).a(gl7Var, iMin2, 0);
                    this.e += iMin2;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.r53
    public void j(fi3 fi3Var, fla flaVar) {
        switch (this.a) {
            case 0:
                cha[] chaVarArr = (cha[]) this.g;
                for (int i2 = 0; i2 < chaVarArr.length; i2++) {
                    dla dlaVar = (dla) ((List) this.b).get(i2);
                    flaVar.d();
                    flaVar.e();
                    cha chaVarTrack = fi3Var.track(flaVar.e, 3);
                    mx3 mx3Var = new mx3();
                    flaVar.e();
                    mx3Var.a = (String) flaVar.f;
                    mx3Var.l = rk6.p("video/mp2t");
                    mx3Var.m = rk6.p(MimeTypes.APPLICATION_DVBSUBS);
                    mx3Var.p = Collections.singletonList(dlaVar.b);
                    mx3Var.d = dlaVar.a;
                    dv9.t(mx3Var, chaVarTrack);
                    chaVarArr[i2] = chaVarTrack;
                }
                break;
            default:
                flaVar.d();
                flaVar.e();
                cha chaVarTrack2 = fi3Var.track(flaVar.e, 5);
                this.g = chaVarTrack2;
                mx3 mx3Var2 = new mx3();
                flaVar.e();
                mx3Var2.a = (String) flaVar.f;
                mx3Var2.l = rk6.p("video/mp2t");
                mx3Var2.m = rk6.p(MimeTypes.APPLICATION_ID3);
                dv9.t(mx3Var2, chaVarTrack2);
                break;
        }
    }

    @Override // defpackage.r53
    public void k(boolean z) {
        int i2;
        switch (this.a) {
            case 0:
                if (this.c) {
                    bxb.m(this.f != C.TIME_UNSET);
                    for (cha chaVar : (cha[]) this.g) {
                        chaVar.c(this.f, 1, this.e, 0, null);
                    }
                    this.c = false;
                }
                break;
            default:
                bxb.n((cha) this.g);
                if (this.c && (i2 = this.d) != 0 && this.e == i2) {
                    bxb.m(this.f != C.TIME_UNSET);
                    ((cha) this.g).c(this.f, 1, this.d, 0, null);
                    this.c = false;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.s53
    public void packetFinished() {
        int i2;
        switch (this.a) {
            case 1:
                if (this.c) {
                    if (this.f != C.TIME_UNSET) {
                        for (dha dhaVar : (dha[]) this.g) {
                            dhaVar.c(this.f, 1, this.e, 0, null);
                        }
                    }
                    this.c = false;
                }
                break;
            default:
                jna.i((dha) this.g);
                if (this.c && (i2 = this.d) != 0 && this.e == i2) {
                    long j = this.f;
                    if (j != C.TIME_UNSET) {
                        ((dha) this.g).c(j, 1, i2, 0, null);
                    }
                    this.c = false;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.r53, defpackage.s53
    public final void seek() {
        switch (this.a) {
            case 0:
                this.c = false;
                this.f = C.TIME_UNSET;
                break;
            case 1:
                this.c = false;
                this.f = C.TIME_UNSET;
                break;
            case 2:
                this.c = false;
                this.f = C.TIME_UNSET;
                break;
            default:
                this.c = false;
                this.f = C.TIME_UNSET;
                break;
        }
    }

    public a43(List list, int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.b = list;
                this.g = new dha[list.size()];
                this.f = C.TIME_UNSET;
                break;
            default:
                this.b = list;
                this.g = new cha[list.size()];
                this.f = C.TIME_UNSET;
                break;
        }
    }
}
