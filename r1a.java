package defpackage;

import com.google.common.primitives.a;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.b;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class r1a implements bi3 {
    public final z1a a;
    public final b b;
    public final ArrayList c;
    public cha f;
    public int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4000h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long[] f4001i;
    public long j;
    public byte[] e = jya.c;
    public final gl7 d = new gl7();

    public r1a(z1a z1aVar, b bVar) {
        b bVar2;
        this.a = z1aVar;
        if (bVar != null) {
            mx3 mx3VarA = bVar.a();
            mx3VarA.m = rk6.p("application/x-media3-cues");
            mx3VarA.j = bVar.n;
            mx3VarA.I = z1aVar.q();
            bVar2 = new b(mx3VarA);
        } else {
            bVar2 = null;
        }
        this.b = bVar2;
        this.c = new ArrayList();
        this.f4000h = 0;
        this.f4001i = jya.d;
        this.j = C.TIME_UNSET;
    }

    public final void a(q1a q1aVar) {
        bxb.n(this.f);
        byte[] bArr = q1aVar.b;
        int length = bArr.length;
        gl7 gl7Var = this.d;
        gl7Var.getClass();
        gl7Var.D(bArr, bArr.length);
        this.f.a(gl7Var, length, 0);
        this.f.c(q1aVar.a, 1, length, 0, null);
    }

    @Override // defpackage.bi3
    public final void b(fi3 fi3Var) {
        bxb.m(this.f4000h == 0);
        cha chaVarTrack = fi3Var.track(0, 3);
        this.f = chaVarTrack;
        b bVar = this.b;
        if (bVar != null) {
            chaVarTrack.d(bVar);
            fi3Var.endTracks();
            fi3Var.f(new cx4(new long[]{0}, new long[]{0}, C.TIME_UNSET));
        }
        this.f4000h = 1;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0084 A[Catch: RuntimeException -> 0x00ce, TryCatch #0 {RuntimeException -> 0x00ce, blocks: (B:33:0x007e, B:35:0x0084, B:38:0x008f, B:39:0x00b2, B:41:0x00b8, B:42:0x00c7, B:37:0x008c), top: B:67:0x007e }] */
    /* JADX WARN: Code duplicated, block: B:37:0x008c A[Catch: RuntimeException -> 0x00ce, TryCatch #0 {RuntimeException -> 0x00ce, blocks: (B:33:0x007e, B:35:0x0084, B:38:0x008f, B:39:0x00b2, B:41:0x00b8, B:42:0x00c7, B:37:0x008c), top: B:67:0x007e }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b8 A[Catch: RuntimeException -> 0x00ce, LOOP:1: B:39:0x00b2->B:41:0x00b8, LOOP_END, TryCatch #0 {RuntimeException -> 0x00ce, blocks: (B:33:0x007e, B:35:0x0084, B:38:0x008f, B:39:0x00b2, B:41:0x00b8, B:42:0x00c7, B:37:0x008c), top: B:67:0x007e }] */
    /* JADX WARN: Code duplicated, block: B:67:0x007e A[EXC_TOP_SPLITTER, PHI: r22
      0x007e: PHI (r22v4 int) = (r22v5 int), (r22v6 int) binds: [B:32:0x007c, B:29:0x0077] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @Override // defpackage.bi3
    public final int d(di3 di3Var, sp3 sp3Var) throws ParserException {
        int i2;
        long j;
        y1a y1aVar;
        int i3;
        int i4 = this.f4000h;
        bxb.m((i4 == 0 || i4 == 5) ? false : true);
        if (this.f4000h == 1) {
            int iB = di3Var.getLength() != -1 ? a.b(di3Var.getLength()) : 1024;
            if (iB > this.e.length) {
                this.e = new byte[iB];
            }
            this.g = 0;
            this.f4000h = 2;
        }
        int i5 = this.f4000h;
        ArrayList arrayList = this.c;
        if (i5 == 2) {
            byte[] bArr = this.e;
            if (bArr.length == this.g) {
                this.e = Arrays.copyOf(bArr, bArr.length + 1024);
            }
            byte[] bArr2 = this.e;
            int i6 = this.g;
            int i7 = di3Var.read(bArr2, i6, bArr2.length - i6);
            if (i7 != -1) {
                this.g += i7;
            }
            long length = di3Var.getLength();
            if (length != -1) {
                i2 = 0;
                if (this.g == length) {
                    try {
                        j = this.j;
                        if (j != C.TIME_UNSET) {
                            y1aVar = new y1a(j, true);
                        } else {
                            y1aVar = y1a.c;
                        }
                        this.a.j(this.e, 0, this.g, y1aVar, new da8(this, 24));
                        Collections.sort(arrayList);
                        this.f4001i = new long[arrayList.size()];
                        for (i3 = i2; i3 < arrayList.size(); i3++) {
                            this.f4001i[i3] = ((q1a) arrayList.get(i3)).a;
                        }
                        this.e = jya.c;
                        this.f4000h = 4;
                    } catch (RuntimeException e) {
                        throw ParserException.createForMalformedContainer("SubtitleParser failed.", e);
                    }
                }
            } else {
                i2 = 0;
            }
            if (i7 == -1) {
                j = this.j;
                if (j != C.TIME_UNSET) {
                    y1aVar = new y1a(j, true);
                } else {
                    y1aVar = y1a.c;
                }
                this.a.j(this.e, 0, this.g, y1aVar, new da8(this, 24));
                Collections.sort(arrayList);
                this.f4001i = new long[arrayList.size()];
                while (i3 < arrayList.size()) {
                    this.f4001i[i3] = ((q1a) arrayList.get(i3)).a;
                }
                this.e = jya.c;
                this.f4000h = 4;
            }
        } else {
            i2 = 0;
        }
        if (this.f4000h == 3) {
            if (di3Var.skip(di3Var.getLength() != -1 ? a.b(di3Var.getLength()) : 1024) == -1) {
                long j2 = this.j;
                for (int iE = j2 == C.TIME_UNSET ? i2 : jya.e(this.f4001i, j2, true); iE < arrayList.size(); iE++) {
                    a((q1a) arrayList.get(iE));
                }
                this.f4000h = 4;
            }
        }
        if (this.f4000h == 4) {
            return -1;
        }
        return i2;
    }

    @Override // defpackage.bi3
    public final boolean e(di3 di3Var) {
        return true;
    }

    @Override // defpackage.bi3
    public final void release() {
        if (this.f4000h == 5) {
            return;
        }
        this.a.reset();
        this.f4000h = 5;
    }

    @Override // defpackage.bi3
    public final void seek(long j, long j2) {
        int i2 = this.f4000h;
        bxb.m((i2 == 0 || i2 == 5) ? false : true);
        this.j = j2;
        if (this.f4000h == 2) {
            this.f4000h = 1;
        }
        if (this.f4000h == 4) {
            this.f4000h = 3;
        }
    }
}
