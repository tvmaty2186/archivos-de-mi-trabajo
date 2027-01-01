package defpackage;

import java.util.Locale;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.ChallengeState;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.message.BufferedHeader;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class w30 {
    protected ChallengeState challengeState;

    public abstract sh4 authenticate(qw1 qw1Var, im4 im4Var);

    public sh4 authenticate(qw1 qw1Var, im4 im4Var, vl4 vl4Var) throws AuthenticationException {
        return authenticate(qw1Var, im4Var);
    }

    public ChallengeState getChallengeState() {
        return this.challengeState;
    }

    public abstract String getSchemeName();

    public boolean isProxy() {
        ChallengeState challengeState = this.challengeState;
        return challengeState != null && challengeState == ChallengeState.PROXY;
    }

    public abstract void parseChallenge(CharArrayBuffer charArrayBuffer, int i2, int i3);

    public void processChallenge(sh4 sh4Var) throws MalformedChallengeException {
        CharArrayBuffer charArrayBuffer;
        int valuePos;
        yk7.G(sh4Var, "Header");
        String name = sh4Var.getName();
        if (name.equalsIgnoreCase("WWW-Authenticate")) {
            this.challengeState = ChallengeState.TARGET;
        } else {
            if (!name.equalsIgnoreCase("Proxy-Authenticate")) {
                throw new MalformedChallengeException("Unexpected header name: ".concat(name));
            }
            this.challengeState = ChallengeState.PROXY;
        }
        if (sh4Var instanceof BufferedHeader) {
            BufferedHeader bufferedHeader = (BufferedHeader) sh4Var;
            charArrayBuffer = bufferedHeader.getBuffer();
            valuePos = bufferedHeader.getValuePos();
        } else {
            String value = sh4Var.getValue();
            if (value == null) {
                throw new MalformedChallengeException("Header value is null");
            }
            charArrayBuffer = new CharArrayBuffer(value.length());
            charArrayBuffer.append(value);
            valuePos = 0;
        }
        while (valuePos < charArrayBuffer.length() && pd4.a(charArrayBuffer.charAt(valuePos))) {
            valuePos++;
        }
        int i2 = valuePos;
        while (i2 < charArrayBuffer.length() && !pd4.a(charArrayBuffer.charAt(i2))) {
            i2++;
        }
        String strSubstring = charArrayBuffer.substring(valuePos, i2);
        if (!strSubstring.equalsIgnoreCase(getSchemeName())) {
            throw new MalformedChallengeException("Invalid scheme identifier: ".concat(strSubstring));
        }
        parseChallenge(charArrayBuffer, i2, charArrayBuffer.length());
    }

    public String toString() {
        String schemeName = getSchemeName();
        return schemeName != null ? schemeName.toUpperCase(Locale.ROOT) : super.toString();
    }
}
