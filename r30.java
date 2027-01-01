package defpackage;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import android.os.Handler;
import android.os.SystemClock;
import com.facebook.g0;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.lang.reflect.Method;
import java.math.RoundingMode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class r30 {
    public long A;
    public long B;
    public long C;
    public boolean D;
    public long E;
    public long F;
    public boolean G;
    public long H;
    public h5a I;
    public final ab6 a;
    public final long[] b;
    public AudioTrack c;
    public int d;
    public q30 e;
    public int f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f4004h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f4005i;
    public boolean j;
    public long k;
    public long l;
    public Method m;
    public long n;
    public boolean o;
    public boolean p;
    public long q;
    public long r;
    public long s;
    public long t;
    public long u;
    public int v;
    public int w;
    public long x;
    public long y;
    public long z;

    public r30(ab6 ab6Var) {
        this.a = ab6Var;
        try {
            this.m = AudioTrack.class.getMethod("getLatency", null);
        } catch (NoSuchMethodException unused) {
        }
        this.b = new long[10];
        this.I = h5a.a;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0141  */
    /* JADX WARN: Code duplicated, block: B:69:0x0146 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x0148  */
    /* JADX WARN: Code duplicated, block: B:71:0x014f  */
    /* JADX WARN: Code duplicated, block: B:73:0x0153  */
    /* JADX WARN: Code duplicated, block: B:75:0x0159  */
    /* JADX WARN: Code duplicated, block: B:78:0x0172  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:81:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:82:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:94:0x021e A[Catch: Exception -> 0x0234, TRY_LEAVE, TryCatch #0 {Exception -> 0x0234, blocks: (B:92:0x01f9, B:94:0x021e), top: B:139:0x01f9 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:94:0x021e, please report this as an issue */
    public final long a() {
        long j;
        long jY;
        long jMax;
        j30 j30Var;
        Handler handler;
        long j2;
        long j3;
        boolean timestamp;
        long j4;
        long j5;
        long j6;
        long jU;
        Method method;
        long jMax2;
        i62 i62Var = (i62) this.a.b;
        AudioTrack audioTrack = this.c;
        audioTrack.getClass();
        long j7 = 0;
        long j8 = 1000;
        if (audioTrack.getPlayState() == 3) {
            this.I.getClass();
            long jNanoTime = System.nanoTime() / 1000;
            j = C.TIME_UNSET;
            if (jNanoTime - this.l >= 30000) {
                long jU2 = jya.U(this.f, b());
                if (jU2 != 0) {
                    int i2 = this.v;
                    long jB = jya.B(jU2, this.f4005i) - jNanoTime;
                    long[] jArr = this.b;
                    jArr[i2] = jB;
                    this.v = (this.v + 1) % 10;
                    int i3 = this.w;
                    if (i3 < 10) {
                        this.w = i3 + 1;
                    }
                    this.l = jNanoTime;
                    this.k = 0L;
                    int i4 = 0;
                    while (true) {
                        int i5 = this.w;
                        j2 = j7;
                        if (i4 >= i5) {
                            break;
                        }
                        this.k = (jArr[i4] / ((long) i5)) + this.k;
                        i4++;
                        j7 = j2;
                    }
                } else {
                    j8 = 1000;
                }
            } else {
                j2 = 0;
            }
            if (!this.g) {
                q30 q30Var = this.e;
                q30Var.getClass();
                p30 p30Var = (p30) q30Var.g;
                if (p30Var != null) {
                    AudioTimestamp audioTimestamp = p30Var.b;
                    j3 = 500000;
                    if (jNanoTime - q30Var.e >= q30Var.d) {
                        q30Var.e = jNanoTime;
                        timestamp = p30Var.a.getTimestamp(audioTimestamp);
                        if (timestamp) {
                            long j9 = audioTimestamp.framePosition;
                            long j10 = p30Var.d;
                            if (j10 > j9) {
                                if (p30Var.f) {
                                    p30Var.g += j10;
                                    p30Var.f = false;
                                } else {
                                    p30Var.c++;
                                }
                            }
                            p30Var.d = j9;
                            p30Var.e = j9 + p30Var.g + (p30Var.c << 32);
                        } else {
                            audioTimestamp = audioTimestamp;
                        }
                        int i6 = q30Var.b;
                        if (i6 != 0) {
                            if (i6 != 1) {
                                if (i6 != 2) {
                                    if (i6 != 3) {
                                        if (i6 != 4) {
                                            g0.e();
                                            return j2;
                                        }
                                    } else if (timestamp) {
                                        q30Var.a();
                                    }
                                } else if (!timestamp) {
                                    q30Var.a();
                                }
                            } else if (!timestamp) {
                                q30Var.a();
                            } else if (p30Var.e > q30Var.f) {
                                q30Var.b(2);
                            }
                        } else if (timestamp) {
                            if (audioTimestamp.nanoTime / 1000 >= q30Var.c) {
                                q30Var.f = p30Var.e;
                                q30Var.b(1);
                            }
                        } else if (jNanoTime - q30Var.c > 500000) {
                            q30Var.b(3);
                        }
                    }
                    if (timestamp) {
                        if (p30Var != null) {
                            j4 = p30Var.b.nanoTime / 1000;
                        } else {
                            j4 = -9223372036854775807L;
                        }
                        if (p30Var != null) {
                            j5 = p30Var.e;
                        } else {
                            j5 = -1;
                        }
                        j6 = 5000000;
                        jU = jya.U(this.f, b());
                        if (Math.abs(j4 - jNanoTime) > 5000000) {
                            StringBuilder sbR = ij6.r(j5, "Spurious audio timestamp (system clock mismatch): ", ", ");
                            sbR.append(j4);
                            ij6.y(sbR, jNanoTime, ", ", ", ");
                            sbR.append(jU);
                            sbR.append(", ");
                            sbR.append(i62Var.j());
                            sbR.append(", ");
                            sbR.append(i62Var.k());
                            te6.J0(sbR.toString());
                            q30Var.b(4);
                        } else if (Math.abs(jya.U(this.f, j5) - jU) > 5000000) {
                            StringBuilder sbR2 = ij6.r(j5, "Spurious audio timestamp (frame position mismatch): ", ", ");
                            sbR2.append(j4);
                            ij6.y(sbR2, jNanoTime, ", ", ", ");
                            sbR2.append(jU);
                            sbR2.append(", ");
                            sbR2.append(i62Var.j());
                            sbR2.append(", ");
                            sbR2.append(i62Var.k());
                            te6.J0(sbR2.toString());
                            q30Var.b(4);
                        } else if (q30Var.b == 4) {
                            q30Var.a();
                        }
                    } else {
                        j6 = 5000000;
                    }
                    if (this.p && (method = this.m) != null && jNanoTime - this.q >= j3) {
                        try {
                            AudioTrack audioTrack2 = this.c;
                            audioTrack2.getClass();
                            Integer num = (Integer) method.invoke(audioTrack2, null);
                            int i7 = jya.a;
                            long jIntValue = (((long) num.intValue()) * 1000) - this.f4004h;
                            this.n = jIntValue;
                            jMax2 = Math.max(jIntValue, j2);
                            this.n = jMax2;
                            if (jMax2 > j6) {
                                te6.J0("Ignoring impossibly large audio latency: " + jMax2);
                                this.n = 0L;
                            }
                        } catch (Exception unused) {
                            this.m = null;
                        }
                        this.q = jNanoTime;
                    }
                } else {
                    j3 = 500000;
                }
                timestamp = false;
                if (timestamp) {
                    j6 = 5000000;
                } else {
                    if (p30Var != null) {
                        j4 = p30Var.b.nanoTime / 1000;
                    } else {
                        j4 = -9223372036854775807L;
                    }
                    if (p30Var != null) {
                        j5 = p30Var.e;
                    } else {
                        j5 = -1;
                    }
                    j6 = 5000000;
                    jU = jya.U(this.f, b());
                    if (Math.abs(j4 - jNanoTime) > 5000000) {
                        StringBuilder sbR3 = ij6.r(j5, "Spurious audio timestamp (system clock mismatch): ", ", ");
                        sbR3.append(j4);
                        ij6.y(sbR3, jNanoTime, ", ", ", ");
                        sbR3.append(jU);
                        sbR3.append(", ");
                        sbR3.append(i62Var.j());
                        sbR3.append(", ");
                        sbR3.append(i62Var.k());
                        te6.J0(sbR3.toString());
                        q30Var.b(4);
                    } else if (Math.abs(jya.U(this.f, j5) - jU) > 5000000) {
                        StringBuilder sbR4 = ij6.r(j5, "Spurious audio timestamp (frame position mismatch): ", ", ");
                        sbR4.append(j4);
                        ij6.y(sbR4, jNanoTime, ", ", ", ");
                        sbR4.append(jU);
                        sbR4.append(", ");
                        sbR4.append(i62Var.j());
                        sbR4.append(", ");
                        sbR4.append(i62Var.k());
                        te6.J0(sbR4.toString());
                        q30Var.b(4);
                    } else if (q30Var.b == 4) {
                        q30Var.a();
                    }
                }
                if (this.p) {
                    AudioTrack audioTrack3 = this.c;
                    audioTrack3.getClass();
                    Integer num2 = (Integer) method.invoke(audioTrack3, null);
                    int i8 = jya.a;
                    long jIntValue2 = (((long) num2.intValue()) * 1000) - this.f4004h;
                    this.n = jIntValue2;
                    jMax2 = Math.max(jIntValue2, j2);
                    this.n = jMax2;
                    if (jMax2 > j6) {
                        te6.J0("Ignoring impossibly large audio latency: " + jMax2);
                        this.n = 0L;
                    }
                    this.q = jNanoTime;
                }
            }
        } else {
            j8 = 1000;
            j = C.TIME_UNSET;
        }
        this.I.getClass();
        long jNanoTime2 = System.nanoTime() / j8;
        q30 q30Var2 = this.e;
        q30Var2.getClass();
        p30 p30Var2 = (p30) q30Var2.g;
        boolean z = q30Var2.b == 2;
        if (z) {
            long jU3 = jya.U(this.f, p30Var2 != null ? p30Var2.e : -1L);
            if (p30Var2 != null) {
                j = p30Var2.b.nanoTime / j8;
            }
            jMax = jya.y(jNanoTime2 - j, this.f4005i) + jU3;
        } else {
            if (this.w == 0) {
                jY = this.x != j ? jya.U(this.f, c()) : jya.U(this.f, b());
            } else {
                jY = jya.y(this.k + jNanoTime2, this.f4005i);
            }
            jMax = Math.max(0L, jY - this.n);
            if (this.x != j) {
                jMax = Math.min(jya.U(this.f, this.A), jMax);
            }
        }
        if (this.D != z) {
            this.F = this.C;
            this.E = this.B;
        }
        long j11 = jNanoTime2 - this.F;
        if (j11 < 1000000) {
            long jY2 = jya.y(j11, this.f4005i) + this.E;
            long j12 = (j11 * j8) / 1000000;
            jMax = (((j8 - j12) * jY2) + (jMax * j12)) / j8;
        }
        if (!this.j && jMax > this.B && audioTrack.getPlayState() == 3) {
            this.j = true;
            long jB2 = jya.B(jya.b0(jMax - this.B), this.f4005i);
            this.I.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis() - jya.b0(jB2);
            du4 du4Var = i62Var.r;
            if (du4Var != null && (handler = (j30Var = ((ub6) du4Var.a).D0).a) != null) {
                handler.post(new g30(j30Var, jCurrentTimeMillis));
            }
        }
        this.C = jNanoTime2;
        this.B = jMax;
        this.D = z;
        return jMax;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0079  */
    /* JADX WARN: Code duplicated, block: B:35:0x007d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0086  */
    public final long b() {
        long j;
        if (this.x != C.TIME_UNSET) {
            return Math.min(this.A, c());
        }
        this.I.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - this.r >= 5) {
            AudioTrack audioTrack = this.c;
            audioTrack.getClass();
            int playState = audioTrack.getPlayState();
            if (playState != 1) {
                long playbackHeadPosition = ((long) audioTrack.getPlaybackHeadPosition()) & 4294967295L;
                if (this.g) {
                    if (playState == 2 && playbackHeadPosition == 0) {
                        this.u = this.s;
                    }
                    playbackHeadPosition += this.u;
                }
                if (jya.a > 29) {
                    j = this.s;
                    if (j > playbackHeadPosition) {
                        if (this.G) {
                            this.H += j;
                            this.G = false;
                        } else {
                            this.t++;
                        }
                    }
                    this.s = playbackHeadPosition;
                } else if (playbackHeadPosition != 0 || this.s <= 0 || playState != 3) {
                    this.y = C.TIME_UNSET;
                    j = this.s;
                    if (j > playbackHeadPosition) {
                        if (this.G) {
                            this.H += j;
                            this.G = false;
                        } else {
                            this.t++;
                        }
                    }
                    this.s = playbackHeadPosition;
                } else if (this.y == C.TIME_UNSET) {
                    this.y = jElapsedRealtime;
                }
            }
            this.r = jElapsedRealtime;
        }
        return this.s + this.H + (this.t << 32);
    }

    public final long c() {
        AudioTrack audioTrack = this.c;
        audioTrack.getClass();
        if (audioTrack.getPlayState() == 2) {
            return this.z;
        }
        this.I.getClass();
        return this.z + jya.W(jya.y(jya.O(SystemClock.elapsedRealtime()) - this.x, this.f4005i), this.f, 1000000L, RoundingMode.UP);
    }

    public final boolean d(long j) {
        long jA = a();
        int i2 = this.f;
        int i3 = jya.a;
        if (j > jya.W(jA, i2, 1000000L, RoundingMode.UP)) {
            return true;
        }
        if (!this.g) {
            return false;
        }
        AudioTrack audioTrack = this.c;
        audioTrack.getClass();
        return audioTrack.getPlayState() == 2 && b() == 0;
    }

    public final void e() {
        this.k = 0L;
        this.w = 0;
        this.v = 0;
        this.l = 0L;
        this.C = 0L;
        this.F = 0L;
        this.j = false;
    }
}
