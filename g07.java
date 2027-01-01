package defpackage;

import io.bidmachine.rendering.internal.repository.a;
import java.net.HttpURLConnection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class g07 extends tz0 {
    public final /* synthetic */ int c = 0;
    public final Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g07(h07 h07Var) {
        super(1);
        this.d = h07Var;
    }

    @Override // defpackage.tz0
    public final void c() {
        int i2 = this.c;
        Object obj = this.d;
        switch (i2) {
            case 0:
                h07 h07Var = (h07) obj;
                a aVar = h07Var.f;
                HttpURLConnection httpURLConnection = null;
                try {
                    HttpURLConnection httpURLConnectionA = h07Var.a(in7.i(h07Var.a, h07Var.d));
                    try {
                        int responseCode = httpURLConnectionA.getResponseCode();
                        if (responseCode == 200) {
                            k05 k05Var = h07Var.e;
                            if (k05Var == null) {
                                if (aVar != null) {
                                    aVar.b(null);
                                }
                                gf8.s(httpURLConnectionA);
                                return;
                            } else {
                                try {
                                    String strF = k05Var.f(httpURLConnectionA);
                                    if (aVar != null) {
                                        aVar.b(strF);
                                    }
                                } catch (Throwable th) {
                                    h07Var.b(new eb3(th));
                                }
                            }
                            break;
                        } else if (responseCode != 204) {
                            h07Var.b(new eb3("Server response code - " + responseCode + " " + httpURLConnectionA.getResponseMessage()));
                        } else if (aVar != null) {
                            aVar.b(null);
                        }
                        gf8.s(httpURLConnectionA);
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        httpURLConnection = httpURLConnectionA;
                        try {
                            h07Var.b(new eb3(th));
                            return;
                        } finally {
                            gf8.s(httpURLConnection);
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
                break;
            default:
                try {
                    ((io.bidmachine.rendering.internal.adform.a) obj).f();
                    return;
                } catch (Throwable th4) {
                    mq5.h(th4);
                    return;
                }
        }
    }

    public g07(io.bidmachine.rendering.internal.adform.a aVar) {
        super(1);
        this.d = aVar;
    }
}
