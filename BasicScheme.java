package org.apache.http.impl.auth;

import defpackage.fla;
import defpackage.ij6;
import defpackage.im4;
import defpackage.js1;
import defpackage.lb0;
import defpackage.oz6;
import defpackage.qw1;
import defpackage.sh4;
import defpackage.vl4;
import defpackage.vo1;
import defpackage.yk7;
import defpackage.zg0;
import java.nio.charset.Charset;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.ChallengeState;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.message.BufferedHeader;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class BasicScheme extends RFC2617Scheme {
    private static final long serialVersionUID = -1931571557597830536L;
    private boolean complete;

    public BasicScheme(Charset charset) {
        super(charset);
        this.complete = false;
    }

    @Deprecated
    public static sh4 authenticate(qw1 qw1Var, String str, boolean z) {
        yk7.G(qw1Var, "Credentials");
        yk7.G(str, "charset");
        StringBuilder sb = new StringBuilder();
        sb.append(qw1Var.getUserPrincipal().getName());
        sb.append(":");
        sb.append(qw1Var.getPassword() == null ? "null" : qw1Var.getPassword());
        byte[] bArrX = lb0.x(sb.toString(), str);
        if (bArrX != null && bArrX.length != 0) {
            fla flaVar = new fla(0, fla.g);
            long length = ((long) ((bArrX.length + 2) / 3)) * 4;
            int i2 = flaVar.c;
            if (i2 > 0) {
                long j = i2;
                length += (((length + j) - 1) / j) * ((long) flaVar.d);
            }
            if (length > 2147483647L) {
                zg0.p(ij6.l(length, "Input array too big, the output array would be bigger (", ") than the specified maximum size of 2147483647"));
                return null;
            }
            bArrX = flaVar.b(bArrX);
        }
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(32);
        if (z) {
            charArrayBuffer.append("Proxy-Authorization");
        } else {
            charArrayBuffer.append("Authorization");
        }
        charArrayBuffer.append(": Basic ");
        charArrayBuffer.append(bArrX, 0, bArrX.length);
        return new BufferedHeader(charArrayBuffer);
    }

    @Override // org.apache.http.impl.auth.RFC2617Scheme, defpackage.w30
    public String getSchemeName() {
        return "basic";
    }

    @Override // org.apache.http.impl.auth.RFC2617Scheme
    public boolean isComplete() {
        return this.complete;
    }

    @Override // org.apache.http.impl.auth.RFC2617Scheme
    public boolean isConnectionBased() {
        return false;
    }

    @Override // defpackage.w30
    public void processChallenge(sh4 sh4Var) throws MalformedChallengeException {
        super.processChallenge(sh4Var);
        this.complete = true;
    }

    @Override // defpackage.w30
    public String toString() {
        return js1.l(new StringBuilder("BASIC [complete="), this.complete, "]");
    }

    @Deprecated
    public BasicScheme(ChallengeState challengeState) {
        super(challengeState);
    }

    public BasicScheme() {
        this(vo1.b);
    }

    @Override // defpackage.w30
    public sh4 authenticate(qw1 qw1Var, im4 im4Var, vl4 vl4Var) throws AuthenticationException {
        yk7.G(qw1Var, "Credentials");
        yk7.G(im4Var, "HTTP request");
        StringBuilder sb = new StringBuilder();
        sb.append(qw1Var.getUserPrincipal().getName());
        sb.append(":");
        sb.append(qw1Var.getPassword() == null ? "null" : qw1Var.getPassword());
        byte[] bArrB = new fla(0, fla.g).b(lb0.x(sb.toString(), getCredentialsCharset(im4Var)));
        CharArrayBuffer charArrayBuffer = new CharArrayBuffer(32);
        if (isProxy()) {
            charArrayBuffer.append("Proxy-Authorization");
        } else {
            charArrayBuffer.append("Authorization");
        }
        charArrayBuffer.append(": Basic ");
        charArrayBuffer.append(bArrB, 0, bArrB.length);
        return new BufferedHeader(charArrayBuffer);
    }

    @Override // org.apache.http.impl.auth.RFC2617Scheme, defpackage.w30
    @Deprecated
    public sh4 authenticate(qw1 qw1Var, im4 im4Var) throws AuthenticationException {
        return authenticate(qw1Var, im4Var, new oz6(10));
    }
}
