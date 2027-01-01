package defpackage;

import com.facebook.g0;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.EOFException;
import java.io.InterruptedIOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ui5 implements ci3 {
    public gi3 b;
    public int c;
    public int d;
    public int e;
    public MotionPhotoMetadata g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ei3 f4293h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e61 f4294i;
    public no6 j;
    public final hl7 a = new hl7(6);
    public long f = -1;

    public final void a() {
        e(new Metadata.Entry[0]);
        gi3 gi3Var = this.b;
        gi3Var.getClass();
        gi3Var.endTracks();
        this.b.h(new oa0(C.TIME_UNSET));
        this.c = 6;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00e5  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ci3
    public final int b(ei3 ei3Var, sp3 sp3Var) throws ParserException, EOFException, InterruptedIOException {
        String strL;
        hg3 hg3VarQ;
        MotionPhotoMetadata motionPhotoMetadata;
        long j;
        int i2 = this.c;
        long j2 = -1;
        hl7 hl7Var = this.a;
        if (i2 == 0) {
            hl7Var.x(2);
            ((z72) ei3Var).readFully(hl7Var.a, 0, 2, false);
            int iV = hl7Var.v();
            this.d = iV;
            if (iV == 65498) {
                if (this.f != -1) {
                    this.c = 4;
                    return 0;
                }
                a();
                return 0;
            }
            if ((iV < 65488 || iV > 65497) && iV != 65281) {
                this.c = 1;
            }
            return 0;
        }
        if (i2 == 1) {
            hl7Var.x(2);
            ((z72) ei3Var).readFully(hl7Var.a, 0, 2, false);
            this.e = hl7Var.v() - 2;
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
                if (this.f4294i == null || ei3Var != this.f4293h) {
                    this.f4293h = ei3Var;
                    this.f4294i = new e61(ei3Var, this.f);
                }
                no6 no6Var = this.j;
                no6Var.getClass();
                int iB = no6Var.b(this.f4294i, sp3Var);
                if (iB == 1) {
                    sp3Var.b += this.f;
                }
                return iB;
            }
            long j3 = ((z72) ei3Var).d;
            long j4 = this.f;
            if (j3 != j4) {
                sp3Var.b = j4;
                return 1;
            }
            z72 z72Var = (z72) ei3Var;
            if (!z72Var.peekFully(hl7Var.a, 0, 1, true)) {
                a();
                return 0;
            }
            z72Var.f = 0;
            if (this.j == null) {
                this.j = new no6(0);
            }
            e61 e61Var = new e61(ei3Var, this.f);
            this.f4294i = e61Var;
            this.j.getClass();
            if (!iw6.X(e61Var, false, false)) {
                a();
                return 0;
            }
            no6 no6Var2 = this.j;
            long j5 = this.f;
            gi3 gi3Var = this.b;
            gi3Var.getClass();
            no6Var2.q = new e61(8, j5, gi3Var);
            MotionPhotoMetadata motionPhotoMetadata2 = this.g;
            motionPhotoMetadata2.getClass();
            e(motionPhotoMetadata2);
            this.c = 5;
            return 0;
        }
        int i3 = this.d;
        int i4 = this.e;
        if (i3 == 65505) {
            hl7 hl7Var2 = new hl7(i4);
            ((z72) ei3Var).readFully(hl7Var2.a, 0, this.e, false);
            if (this.g == null && "http://ns.adobe.com/xap/1.0/".equals(hl7Var2.l()) && (strL = hl7Var2.l()) != null) {
                long j6 = ((z72) ei3Var).c;
                if (j6 == -1) {
                    motionPhotoMetadata = null;
                } else {
                    try {
                        hg3VarQ = ju1.Q(strL);
                    } catch (ParserException | NumberFormatException | XmlPullParserException unused) {
                        hw6.u0();
                        hg3VarQ = null;
                    }
                    if (hg3VarQ == null) {
                        motionPhotoMetadata = null;
                    } else {
                        ImmutableList immutableList = hg3VarQ.b;
                        if (immutableList.size() < 2) {
                            motionPhotoMetadata = null;
                        } else {
                            int size = immutableList.size() - 1;
                            long j7 = -1;
                            long j8 = -1;
                            long j9 = -1;
                            long j10 = -1;
                            boolean z = false;
                            while (size >= 0) {
                                sn6 sn6Var = (sn6) immutableList.get(size);
                                long j11 = j2;
                                boolean zEquals = MimeTypes.VIDEO_MP4.equals(sn6Var.a) | z;
                                if (size == 0) {
                                    j6 -= sn6Var.c;
                                    j = 0;
                                } else {
                                    j = j6 - sn6Var.b;
                                }
                                long j12 = j6;
                                j6 = j;
                                if (!zEquals || j6 == j12) {
                                    z = zEquals;
                                } else {
                                    j10 = j12 - j6;
                                    j9 = j6;
                                    z = false;
                                }
                                if (size == 0) {
                                    j8 = j12;
                                    j7 = j6;
                                }
                                size--;
                                j2 = j11;
                            }
                            long j13 = j2;
                            if (j9 == j13 || j10 == j13 || j7 == j13 || j8 == j13) {
                                motionPhotoMetadata = null;
                            } else {
                                motionPhotoMetadata = new MotionPhotoMetadata(j7, j8, hg3VarQ.a, j9, j10);
                            }
                        }
                    }
                }
                this.g = motionPhotoMetadata;
                if (motionPhotoMetadata != null) {
                    this.f = motionPhotoMetadata.videoStartPosition;
                }
            }
        } else {
            ((z72) ei3Var).skipFully(i4);
        }
        this.c = 0;
        return 0;
    }

    @Override // defpackage.ci3
    public final void c(gi3 gi3Var) {
        this.b = gi3Var;
    }

    @Override // defpackage.ci3
    public final boolean d(ei3 ei3Var) {
        z72 z72Var = (z72) ei3Var;
        hl7 hl7Var = this.a;
        hl7Var.x(2);
        z72Var.peekFully(hl7Var.a, 0, 2, false);
        if (hl7Var.v() == 65496) {
            hl7Var.x(2);
            z72Var.peekFully(hl7Var.a, 0, 2, false);
            int iV = hl7Var.v();
            this.d = iV;
            if (iV == 65504) {
                hl7Var.x(2);
                z72Var.peekFully(hl7Var.a, 0, 2, false);
                z72Var.c(hl7Var.v() - 2, false);
                hl7Var.x(2);
                z72Var.peekFully(hl7Var.a, 0, 2, false);
                this.d = hl7Var.v();
            }
            if (this.d == 65505) {
                z72Var.c(2, false);
                hl7Var.x(6);
                z72Var.peekFully(hl7Var.a, 0, 6, false);
                if (hl7Var.r() == 1165519206 && hl7Var.v() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void e(Metadata.Entry... entryArr) {
        gi3 gi3Var = this.b;
        gi3Var.getClass();
        dha dhaVarMo564track = gi3Var.mo564track(1024, 4);
        nx3 nx3Var = new nx3();
        nx3Var.j = "image/jpeg";
        nx3Var.f3763i = new Metadata(entryArr);
        dhaVarMo564track.b(new ox3(nx3Var));
    }

    @Override // defpackage.ci3
    public final void release() {
        no6 no6Var = this.j;
        if (no6Var != null) {
            no6Var.getClass();
        }
    }

    @Override // defpackage.ci3
    public final void seek(long j, long j2) {
        if (j == 0) {
            this.c = 0;
            this.j = null;
        } else if (this.c == 5) {
            no6 no6Var = this.j;
            no6Var.getClass();
            no6Var.seek(j, j2);
        }
    }
}
