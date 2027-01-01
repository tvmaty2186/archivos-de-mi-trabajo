package defpackage;

import com.crazymaple.im.client.WebSocketTransport;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class zpb implements y30, kq5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public /* synthetic */ zpb(String str, String str2, int i2) {
        this.a = i2;
        this.b = str;
        this.c = str2;
    }

    @Override // defpackage.y30
    public ou8 authenticate(h19 h19Var, fx8 fx8Var) {
        int i2 = WebSocketTransport.g;
        Charset charset = StandardCharsets.ISO_8859_1;
        charset.getClass();
        String strH = iw6.h(this.b, this.c, charset);
        mu8 mu8VarB = fx8Var.a.b();
        mu8VarB.e("Proxy-Authorization", strH);
        return mu8VarB.b();
    }

    @Override // defpackage.kq5
    public Object get() {
        int i2 = this.a;
        String str = this.c;
        String str2 = this.b;
        switch (i2) {
            case 1:
                str.getClass();
                return "Not enough parameters - " + str2 + " (" + str + ')';
            case 2:
                str2.getClass();
                str.getClass();
                StringBuilder sb = new StringBuilder("Unsupported animation direction - ");
                sb.append(str2);
                sb.append(" (");
                return ij6.i(')', str, sb);
            case 3:
                str2.getClass();
                str.getClass();
                StringBuilder sb2 = new StringBuilder("Unsupported animation base - ");
                sb2.append(str2);
                sb2.append(" (");
                return ij6.i(')', str, sb2);
            default:
                return "Unsupported animation easing - " + str2 + " (" + str + ')';
        }
    }
}
