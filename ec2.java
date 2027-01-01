package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.b;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ec2 {
    public List a;
    public int b;

    public ec2(int i2, List list) {
        this.b = i2;
        this.a = list;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x0061  */
    public gla a(int i2, b17 b17Var) {
        String str = (String) b17Var.c;
        if (i2 != 2) {
            if (i2 == 3 || i2 == 4) {
                return new tp7(new qo6(str, b17Var.d(), "video/mp2t"));
            }
            if (i2 == 21) {
                return new tp7(new a43(2));
            }
            if (i2 == 27) {
                if (c(4)) {
                    return null;
                }
                return new tp7(new hd4(new rl7(b(b17Var)), c(1), c(8)));
            }
            if (i2 == 36) {
                return new tp7(new jd4(new rl7(b(b17Var))));
            }
            if (i2 == 45) {
                return new tp7(new to6());
            }
            if (i2 == 89) {
                return new tp7(new a43((List) b17Var.d, 0));
            }
            if (i2 == 172) {
                return new tp7(new i3(str, b17Var.d(), "video/mp2t", 1));
            }
            if (i2 == 257) {
                return new a99(new rl7("application/vnd.dvb.ait", 0));
            }
            if (i2 != 138) {
                if (i2 == 139) {
                    return new tp7(new w23(str, b17Var.d(), 5408));
                }
                switch (i2) {
                    case 15:
                        if (c(2)) {
                            return null;
                        }
                        return new tp7(new ch(false, str, b17Var.d(), "video/mp2t"));
                    case 16:
                        return new tp7(new dd4(new ee6(b(b17Var))));
                    case 17:
                        if (c(2)) {
                            return null;
                        }
                        return new tp7(new ao5(str, b17Var.d()));
                    default:
                        switch (i2) {
                            case 128:
                                break;
                            case 129:
                                return new tp7(new i3(str, b17Var.d(), "video/mp2t", 0));
                            case 130:
                                if (!c(64)) {
                                    return null;
                                }
                                break;
                            default:
                                switch (i2) {
                                    case 134:
                                        if (c(16)) {
                                            return null;
                                        }
                                        return new a99(new rl7(MimeTypes.APPLICATION_SCTE35, 0));
                                    case 135:
                                        return new tp7(new i3(str, b17Var.d(), "video/mp2t", 0));
                                    case 136:
                                        break;
                                    default:
                                        return null;
                                }
                                break;
                        }
                        break;
                }
            }
            return new tp7(new w23(str, b17Var.d(), 4096));
        }
        return new tp7(new zc4(new ee6(b(b17Var)), "video/mp2t"));
    }

    public List b(b17 b17Var) {
        String str;
        int i2;
        List listSingletonList;
        List list = this.a;
        if (c(32)) {
            return list;
        }
        gl7 gl7Var = new gl7((byte[]) b17Var.e);
        while (gl7Var.a() > 0) {
            int iT = gl7Var.t();
            int iT2 = gl7Var.b + gl7Var.t();
            if (iT == 134) {
                ArrayList arrayList = new ArrayList();
                int iT3 = gl7Var.t() & 31;
                for (int i3 = 0; i3 < iT3; i3++) {
                    String strR = gl7Var.r(3, StandardCharsets.UTF_8);
                    int iT4 = gl7Var.t();
                    boolean z = (iT4 & 128) != 0;
                    if (z) {
                        i2 = iT4 & 63;
                        str = MimeTypes.APPLICATION_CEA708;
                    } else {
                        str = MimeTypes.APPLICATION_CEA608;
                        i2 = 1;
                    }
                    byte bT = (byte) gl7Var.t();
                    gl7Var.G(1);
                    if (z) {
                        boolean z2 = (bT & 64) != 0;
                        byte[] bArr = wb1.a;
                        listSingletonList = Collections.singletonList(z2 ? new byte[]{1} : new byte[]{0});
                    } else {
                        listSingletonList = null;
                    }
                    mx3 mx3Var = new mx3();
                    mx3Var.m = rk6.p(str);
                    mx3Var.d = strR;
                    mx3Var.H = i2;
                    mx3Var.p = listSingletonList;
                    arrayList.add(new b(mx3Var));
                }
                list = arrayList;
            }
            gl7Var.F(iT2);
        }
        return list;
    }

    public boolean c(int i2) {
        return (this.b & i2) != 0;
    }
}
