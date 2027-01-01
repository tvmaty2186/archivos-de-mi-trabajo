package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class v51 {
    public static final Charset a;

    static {
        Charset.forName("ISO-8859-1");
        Charset.forName(C.ASCII_NAME);
        Charset.forName(C.UTF16_NAME);
        Charset.forName("UTF-16BE");
        Charset.forName("UTF-16LE");
        a = Charset.forName(C.UTF8_NAME);
    }
}
