package defpackage;

import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.ParserException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class srb implements bi3 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Pattern f4141i = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern j = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final sda b;
    public final x1a d;
    public final boolean e;
    public fi3 f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4142h;
    public final gl7 c = new gl7();
    public byte[] g = new byte[1024];

    public srb(String str, sda sdaVar, x1a x1aVar, boolean z) {
        this.a = str;
        this.b = sdaVar;
        this.d = x1aVar;
        this.e = z;
    }

    public final cha a(long j2) {
        cha chaVarTrack = this.f.track(0, 3);
        mx3 mx3Var = new mx3();
        mx3Var.m = rk6.p(MimeTypes.TEXT_VTT);
        mx3Var.d = this.a;
        mx3Var.r = j2;
        dv9.t(mx3Var, chaVarTrack);
        this.f.endTracks();
        return chaVarTrack;
    }

    @Override // defpackage.bi3
    public final void b(fi3 fi3Var) {
        if (this.e) {
            fi3Var = new h20(fi3Var, this.d);
        }
        this.f = fi3Var;
        fi3Var.f(new na0(C.TIME_UNSET));
    }

    @Override // defpackage.bi3
    public final int d(di3 di3Var, sp3 sp3Var) throws ParserException {
        String strH;
        this.f.getClass();
        int length = (int) di3Var.getLength();
        int i2 = this.f4142h;
        byte[] bArr = this.g;
        if (i2 == bArr.length) {
            this.g = Arrays.copyOf(bArr, ((length != -1 ? length : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.g;
        int i3 = this.f4142h;
        int i4 = di3Var.read(bArr2, i3, bArr2.length - i3);
        if (i4 != -1) {
            int i5 = this.f4142h + i4;
            this.f4142h = i5;
            if (length == -1 || i5 != length) {
                return 0;
            }
        }
        gl7 gl7Var = new gl7(this.g);
        trb.d(gl7Var);
        String strH2 = gl7Var.h(StandardCharsets.UTF_8);
        long jW = 0;
        long jC = 0;
        while (true) {
            Matcher matcher = null;
            if (TextUtils.isEmpty(strH2)) {
                while (true) {
                    String strH3 = gl7Var.h(StandardCharsets.UTF_8);
                    if (strH3 == null) {
                        break;
                    }
                    if (trb.a.matcher(strH3).matches()) {
                        do {
                            strH = gl7Var.h(StandardCharsets.UTF_8);
                            if (strH == null) {
                                break;
                            }
                        } while (!strH.isEmpty());
                    } else {
                        Matcher matcher2 = prb.a.matcher(strH3);
                        if (matcher2.matches()) {
                            matcher = matcher2;
                            break;
                        }
                    }
                }
                if (matcher == null) {
                    a(0L);
                    return -1;
                }
                String strGroup = matcher.group(1);
                strGroup.getClass();
                long jC2 = trb.c(strGroup);
                int i6 = jya.a;
                long jB = this.b.b(jya.W((jW + jC2) - jC, 90000L, 1000000L, RoundingMode.DOWN) % 8589934592L);
                cha chaVarA = a(jB - jC2);
                byte[] bArr3 = this.g;
                int i7 = this.f4142h;
                gl7 gl7Var2 = this.c;
                gl7Var2.D(bArr3, i7);
                chaVarA.a(gl7Var2, this.f4142h, 0);
                chaVarA.c(jB, 1, this.f4142h, 0, null);
                return -1;
            }
            if (strH2.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher3 = f4141i.matcher(strH2);
                if (!matcher3.find()) {
                    throw ParserException.createForMalformedContainer("X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(strH2), null);
                }
                Matcher matcher4 = j.matcher(strH2);
                if (!matcher4.find()) {
                    throw ParserException.createForMalformedContainer("X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(strH2), null);
                }
                String strGroup2 = matcher3.group(1);
                strGroup2.getClass();
                jC = trb.c(strGroup2);
                String strGroup3 = matcher4.group(1);
                strGroup3.getClass();
                long j2 = Long.parseLong(strGroup3);
                int i8 = jya.a;
                jW = jya.W(j2, 1000000L, 90000L, RoundingMode.DOWN);
            }
            strH2 = gl7Var.h(StandardCharsets.UTF_8);
        }
    }

    @Override // defpackage.bi3
    public final boolean e(di3 di3Var) {
        y72 y72Var = (y72) di3Var;
        y72Var.peekFully(this.g, 0, 6, false);
        byte[] bArr = this.g;
        gl7 gl7Var = this.c;
        gl7Var.D(bArr, 6);
        if (trb.a(gl7Var)) {
            return true;
        }
        y72Var.peekFully(this.g, 6, 3, false);
        gl7Var.D(this.g, 9);
        return trb.a(gl7Var);
    }

    @Override // defpackage.bi3
    public final void seek(long j2, long j3) {
        throw new IllegalStateException();
    }

    @Override // defpackage.bi3
    public final void release() {
    }
}
