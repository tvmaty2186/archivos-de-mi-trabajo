package io.adjoe.core.net;

import io.adjoe.sdk.PlaytimeException;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class e1 {
    /* JADX WARN: Code duplicated, block: B:30:0x0077  */
    public static final PlaytimeException a(d1 d1Var) {
        cb cbVarA;
        d1Var.getClass();
        d1Var.getClass();
        if (d1Var.a != 702) {
            cbVarA = null;
        } else if (((sg) z3.T.getValue()).a() && (p5.a(d1Var, UnknownHostException.class) || p5.a(d1Var, SSLHandshakeException.class))) {
            cbVarA = bb.p.a(d1Var);
        } else if (p5.a(d1Var, UnknownHostException.class)) {
            cbVarA = bb.d.a(d1Var);
        } else if (p5.a(d1Var, SocketTimeoutException.class)) {
            cbVarA = bb.q.a(d1Var);
        } else if (p5.a(d1Var, SSLHandshakeException.class) || p5.a(d1Var, SSLException.class)) {
            cbVarA = bb.r.a(d1Var);
        } else if (p5.a(d1Var, ConnectException.class) || p5.a(d1Var, NoRouteToHostException.class) || p5.a(d1Var, SocketException.class)) {
            cbVarA = bb.s.a(d1Var);
        } else {
            cbVarA = null;
        }
        if (cbVarA != null) {
            return cbVarA;
        }
        int i2 = d1Var.a;
        if (i2 <= 800 || i2 >= 900) {
            int i3 = cb.d;
            return ga.a(i2, d1Var);
        }
        int i4 = q8.d;
        switch (i2) {
            case EVENT_TYPE_EXTENDED_BURL_VALUE:
                return p8.a.a(d1Var);
            case EVENT_TYPE_EXTENDED_NURL_VALUE:
                return p8.b.a(d1Var);
            case EVENT_TYPE_EXTENDED_LURL_VALUE:
                return p8.c.a(d1Var);
            case EVENT_TYPE_EXTENDED_CUSTOM_VALUE:
                return p8.d.a(d1Var);
            case EVENT_TYPE_EXTENDED_CUSTOM_LOSS_VALUE:
                return p8.e.a(d1Var);
            case EVENT_TYPE_EXTENDED_CUSTOM_WIN_VALUE:
                return p8.f.a(d1Var);
            case 807:
                return p8.g.a(d1Var);
            case 808:
                return p8.f3057h.a(d1Var);
            case 809:
                return p8.f3058i.a(d1Var);
            case 810:
                return p8.j.a(d1Var);
            case 811:
                return p8.k.a(d1Var);
            case 812:
                return p8.l.a(d1Var);
            case 813:
                return p8.m.a(d1Var);
            case 814:
                return p8.n.a(d1Var);
            case 815:
                return p8.o.a(d1Var);
            case 816:
                return p8.p.a(d1Var);
            case 817:
                return p8.q.a(d1Var);
            case 818:
                return p8.r.a(d1Var);
            case 819:
                return p8.s.a(d1Var);
            case 820:
                return p8.t.a(d1Var);
            case 821:
                return p8.u.a(d1Var);
            case 822:
                return p8.v.a(d1Var);
            case 823:
                return p8.w.a(d1Var);
            case 824:
                return p8.x.a(d1Var);
            case 825:
                return p8.y.a(d1Var);
            case 826:
                return p8.z.a(d1Var);
            default:
                return new q8(d1Var, "A client error occurred: " + d1Var.getLocalizedMessage());
        }
    }
}
