package defpackage;

import com.facebook.g0;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class aa2 implements dd7, ed7 {
    public final /* synthetic */ int a = 0;
    public final long b;
    public final long c;
    public int d;
    public long e;
    public long f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f42h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f43i;
    public long j;
    public long k;
    public final Object l;
    public final Object m;

    public aa2(gy9 gy9Var, long j, long j2, long j3, long j4, boolean z, byte b) {
        jna.d(j >= 0 && j2 > j);
        this.m = gy9Var;
        this.b = j;
        this.c = j2;
        if (j3 == j2 - j || z) {
            this.e = j4;
            this.d = 4;
        } else {
            this.d = 0;
        }
        this.l = new cd7(1);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c4  */
    @Override // defpackage.ed7
    public long b(ei3 ei3Var) throws IOException {
        long j;
        long jI;
        cd7 cd7Var = (cd7) this.l;
        int i2 = this.d;
        long j2 = this.c;
        if (i2 == 0) {
            long position = ei3Var.getPosition();
            this.f = position;
            this.d = 1;
            long j3 = j2 - 65307;
            if (j3 > position) {
                return j3;
            }
        } else if (i2 != 1) {
            if (i2 == 2) {
                if (this.f42h == this.f43i) {
                    jI = -1;
                } else {
                    long position2 = ei3Var.getPosition();
                    if (cd7Var.d(ei3Var, this.f43i)) {
                        cd7Var.b(ei3Var, false);
                        ei3Var.resetPeekPosition();
                        long j4 = this.g;
                        long j5 = cd7Var.b;
                        long j6 = j4 - j5;
                        j = 2;
                        int i3 = cd7Var.d + cd7Var.e;
                        if (0 > j6 || j6 >= 72000) {
                            if (j6 < 0) {
                                this.f43i = position2;
                                this.k = j5;
                            } else {
                                this.f42h = ei3Var.getPosition() + ((long) i3);
                                this.j = cd7Var.b;
                            }
                            long j7 = this.f43i;
                            long j8 = this.f42h;
                            if (j7 - j8 < 100000) {
                                this.f43i = j8;
                                jI = j8;
                            } else {
                                long position3 = ei3Var.getPosition() - (((long) i3) * (j6 <= 0 ? 2L : 1L));
                                long j9 = this.f43i;
                                long j10 = this.f42h;
                                jI = iya.i((((j9 - j10) * j6) / (this.k - this.j)) + position3, j10, j9 - 1);
                            }
                        } else {
                            jI = -1;
                        }
                    } else {
                        jI = this.f42h;
                        if (jI == position2) {
                            ho3.h("No ogg page can be found.");
                            return 0L;
                        }
                    }
                    if (jI != -1) {
                        return jI;
                    }
                    this.d = 3;
                }
                j = 2;
                if (jI != -1) {
                    return jI;
                }
                this.d = 3;
            } else {
                if (i2 != 3) {
                    if (i2 == 4) {
                        return -1L;
                    }
                    g0.e();
                    return 0L;
                }
                j = 2;
            }
            while (true) {
                cd7Var.d(ei3Var, -1L);
                cd7Var.b(ei3Var, false);
                if (cd7Var.b > this.g) {
                    ei3Var.resetPeekPosition();
                    this.d = 4;
                    return -(this.j + j);
                }
                ei3Var.skipFully(cd7Var.d + cd7Var.e);
                this.f42h = ei3Var.getPosition();
                this.j = cd7Var.b;
            }
        }
        cd7Var.a = 0;
        cd7Var.b = 0L;
        cd7Var.c = 0;
        cd7Var.d = 0;
        cd7Var.e = 0;
        if (!cd7Var.d(ei3Var, -1L)) {
            zg0.g();
            return 0L;
        }
        cd7Var.b(ei3Var, false);
        ei3Var.skipFully(cd7Var.d + cd7Var.e);
        long j11 = cd7Var.b;
        while ((cd7Var.a & 4) != 4 && cd7Var.d(ei3Var, -1L) && ei3Var.getPosition() < j2 && cd7Var.b(ei3Var, true)) {
            try {
                ei3Var.skipFully(cd7Var.d + cd7Var.e);
                j11 = cd7Var.b;
            } catch (EOFException unused) {
            }
        }
        this.e = j11;
        this.d = 4;
        return this.f;
    }

    @Override // defpackage.ed7
    /* JADX INFO: renamed from: createSeekMap, reason: collision with other method in class */
    public n99 mo0createSeekMap() {
        if (this.e != 0) {
            return new z92(this);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00c3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c4  */
    @Override // defpackage.dd7
    public long d(di3 di3Var) throws IOException {
        long j;
        long jI;
        cd7 cd7Var = (cd7) this.l;
        int i2 = this.d;
        long j2 = this.c;
        if (i2 == 0) {
            long position = di3Var.getPosition();
            this.f = position;
            this.d = 1;
            long j3 = j2 - 65307;
            if (j3 > position) {
                return j3;
            }
        } else if (i2 != 1) {
            if (i2 == 2) {
                if (this.f42h == this.f43i) {
                    jI = -1;
                } else {
                    long position2 = di3Var.getPosition();
                    if (cd7Var.c(di3Var, this.f43i)) {
                        cd7Var.a(di3Var, false);
                        di3Var.resetPeekPosition();
                        long j4 = this.g;
                        long j5 = cd7Var.b;
                        long j6 = j4 - j5;
                        j = 2;
                        int i3 = cd7Var.d + cd7Var.e;
                        if (0 > j6 || j6 >= 72000) {
                            if (j6 < 0) {
                                this.f43i = position2;
                                this.k = j5;
                            } else {
                                this.f42h = di3Var.getPosition() + ((long) i3);
                                this.j = cd7Var.b;
                            }
                            long j7 = this.f43i;
                            long j8 = this.f42h;
                            if (j7 - j8 < 100000) {
                                this.f43i = j8;
                                jI = j8;
                            } else {
                                long position3 = di3Var.getPosition() - (((long) i3) * (j6 <= 0 ? 2L : 1L));
                                long j9 = this.f43i;
                                long j10 = this.f42h;
                                jI = jya.i((((j9 - j10) * j6) / (this.k - this.j)) + position3, j10, j9 - 1);
                            }
                        } else {
                            jI = -1;
                        }
                    } else {
                        jI = this.f42h;
                        if (jI == position2) {
                            ho3.h("No ogg page can be found.");
                            return 0L;
                        }
                    }
                    if (jI != -1) {
                        return jI;
                    }
                    this.d = 3;
                }
                j = 2;
                if (jI != -1) {
                    return jI;
                }
                this.d = 3;
            } else {
                if (i2 != 3) {
                    if (i2 == 4) {
                        return -1L;
                    }
                    g0.e();
                    return 0L;
                }
                j = 2;
            }
            while (true) {
                cd7Var.c(di3Var, -1L);
                cd7Var.a(di3Var, false);
                if (cd7Var.b > this.g) {
                    di3Var.resetPeekPosition();
                    this.d = 4;
                    return -(this.j + j);
                }
                di3Var.skipFully(cd7Var.d + cd7Var.e);
                this.f42h = di3Var.getPosition();
                this.j = cd7Var.b;
            }
        }
        cd7Var.a = 0;
        cd7Var.b = 0L;
        cd7Var.c = 0;
        cd7Var.d = 0;
        cd7Var.e = 0;
        if (!cd7Var.c(di3Var, -1L)) {
            zg0.g();
            return 0L;
        }
        cd7Var.a(di3Var, false);
        di3Var.skipFully(cd7Var.d + cd7Var.e);
        long j11 = cd7Var.b;
        while ((cd7Var.a & 4) != 4 && cd7Var.c(di3Var, -1L) && di3Var.getPosition() < j2 && cd7Var.a(di3Var, true)) {
            try {
                di3Var.skipFully(cd7Var.d + cd7Var.e);
                j11 = cd7Var.b;
            } catch (EOFException unused) {
            }
        }
        this.e = j11;
        this.d = 4;
        return this.f;
    }

    @Override // defpackage.dd7, defpackage.ed7
    public final void startSeek(long j) {
        switch (this.a) {
            case 0:
                this.g = jya.i(j, 0L, this.e - 1);
                this.d = 2;
                this.f42h = this.b;
                this.f43i = this.c;
                this.j = 0L;
                this.k = this.e;
                break;
            default:
                this.g = iya.i(j, 0L, this.e - 1);
                this.d = 2;
                this.f42h = this.b;
                this.f43i = this.c;
                this.j = 0L;
                this.k = this.e;
                break;
        }
    }

    @Override // defpackage.dd7
    public m99 createSeekMap() {
        if (this.e != 0) {
            return new y92(this);
        }
        return null;
    }

    public aa2(gy9 gy9Var, long j, long j2, long j3, long j4, boolean z) {
        bxb.h(j >= 0 && j2 > j);
        this.m = gy9Var;
        this.b = j;
        this.c = j2;
        if (j3 != j2 - j && !z) {
            this.d = 0;
        } else {
            this.e = j4;
            this.d = 4;
        }
        this.l = new cd7(0);
    }
}
