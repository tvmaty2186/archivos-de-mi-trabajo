package org.apache.http.impl.auth;

import com.applovin.sdk.AppLovinEventParameters;
import com.facebook.AuthenticationTokenClaims;
import com.mbridge.msdk.foundation.download.download.ResourceManager;
import com.mbridge.msdk.foundation.tools.SameMD5;
import defpackage.c94;
import defpackage.im4;
import defpackage.jl5;
import defpackage.lb0;
import defpackage.oz6;
import defpackage.qw1;
import defpackage.sh4;
import defpackage.vl4;
import defpackage.vo1;
import defpackage.yk7;
import defpackage.yz0;
import defpackage.zl4;
import java.io.IOException;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Formatter;
import java.util.HashSet;
import java.util.Locale;
import java.util.StringTokenizer;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.ChallengeState;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.message.BufferedHeader;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class DigestScheme extends RFC2617Scheme {
    private static final char[] HEXADECIMAL = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private static final int QOP_AUTH = 2;
    private static final int QOP_AUTH_INT = 1;
    private static final int QOP_MISSING = 0;
    private static final int QOP_UNKNOWN = -1;
    private static final long serialVersionUID = 3883908186234566916L;
    private String a1;
    private String a2;
    private String cnonce;
    private boolean complete;
    private String lastNonce;
    private long nounceCount;

    public DigestScheme(Charset charset) {
        super(charset);
        this.complete = false;
    }

    public static String createCnonce() {
        byte[] bArr = new byte[8];
        new SecureRandom().nextBytes(bArr);
        return encode(bArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private sh4 createDigestHeader(qw1 qw1Var, im4 im4Var) throws AuthenticationException {
        String str;
        byte b;
        String str2;
        String str3;
        int i2;
        String string;
        String str4;
        String parameter = getParameter("uri");
        String parameter2 = getParameter("realm");
        String parameter3 = getParameter(AuthenticationTokenClaims.JSON_KEY_NONCE);
        String parameter4 = getParameter("opaque");
        String parameter5 = getParameter("methodname");
        String parameter6 = getParameter("algorithm");
        if (parameter6 == null) {
            parameter6 = SameMD5.TAG;
        }
        HashSet hashSet = new HashSet(8);
        String parameter7 = getParameter("qop");
        if (parameter7 != null) {
            str = parameter4;
            for (StringTokenizer stringTokenizer = new StringTokenizer(parameter7, ","); stringTokenizer.hasMoreTokens(); stringTokenizer = stringTokenizer) {
                hashSet.add(stringTokenizer.nextToken().trim().toLowerCase(Locale.ROOT));
            }
            b = hashSet.contains("auth") ? (byte) 2 : (byte) -1;
        } else {
            str = parameter4;
            b = 0;
        }
        if (b == -1) {
            throw new AuthenticationException(jl5.h("None of the qop methods is supported: ", parameter7));
        }
        String parameter8 = getParameter("charset");
        if (parameter8 == null) {
            parameter8 = "ISO-8859-1";
        }
        String str5 = parameter6.equalsIgnoreCase("MD5-sess") ? SameMD5.TAG : parameter6;
        try {
            MessageDigest messageDigestCreateMessageDigest = createMessageDigest(str5);
            String name = qw1Var.getUserPrincipal().getName();
            String password = qw1Var.getPassword();
            if (parameter3.equals(this.lastNonce)) {
                this.nounceCount++;
            } else {
                this.nounceCount = 1L;
                this.cnonce = null;
                this.lastNonce = parameter3;
            }
            StringBuilder sb = new StringBuilder(256);
            Formatter formatter = new Formatter(sb, Locale.US);
            formatter.format("%08x", Long.valueOf(this.nounceCount));
            formatter.close();
            String string2 = sb.toString();
            if (this.cnonce == null) {
                this.cnonce = createCnonce();
            }
            this.a1 = null;
            this.a2 = null;
            if (parameter6.equalsIgnoreCase("MD5-sess")) {
                sb.setLength(0);
                sb.append(name);
                sb.append(':');
                sb.append(parameter2);
                sb.append(':');
                sb.append(password);
                String strEncode = encode(messageDigestCreateMessageDigest.digest(lb0.x(sb.toString(), parameter8)));
                sb.setLength(0);
                sb.append(strEncode);
                sb.append(':');
                str2 = parameter3;
                sb.append(str2);
                sb.append(':');
                sb.append(this.cnonce);
                this.a1 = sb.toString();
            } else {
                str2 = parameter3;
                sb.setLength(0);
                sb.append(name);
                sb.append(':');
                sb.append(parameter2);
                sb.append(':');
                sb.append(password);
                this.a1 = sb.toString();
            }
            String strEncode2 = encode(messageDigestCreateMessageDigest.digest(lb0.x(this.a1, parameter8)));
            if (b == 2) {
                str3 = parameter;
                this.a2 = yz0.f(':', parameter5, str3);
            } else {
                str3 = parameter;
                if (b == 1) {
                    zl4 zl4Var = new zl4(messageDigestCreateMessageDigest);
                    try {
                        zl4Var.close();
                        this.a2 = parameter5 + ':' + str3 + ':' + encode(zl4Var.c);
                    } catch (IOException e) {
                        throw new AuthenticationException("I/O error reading entity content", e);
                    }
                } else {
                    this.a2 = yz0.f(':', parameter5, str3);
                }
            }
            String strEncode3 = encode(messageDigestCreateMessageDigest.digest(lb0.x(this.a2, parameter8)));
            if (b == 0) {
                i2 = 0;
                sb.setLength(0);
                sb.append(strEncode2);
                sb.append(':');
                sb.append(str2);
                sb.append(':');
                sb.append(strEncode3);
                string = sb.toString();
            } else {
                i2 = 0;
                sb.setLength(0);
                sb.append(strEncode2);
                sb.append(':');
                sb.append(str2);
                sb.append(':');
                sb.append(string2);
                sb.append(':');
                sb.append(this.cnonce);
                sb.append(':');
                sb.append(b == 1 ? "auth-int" : "auth");
                sb.append(':');
                sb.append(strEncode3);
                string = sb.toString();
            }
            String strEncode4 = encode(messageDigestCreateMessageDigest.digest(string.getBytes(vo1.b)));
            CharArrayBuffer charArrayBuffer = new CharArrayBuffer(128);
            if (isProxy()) {
                charArrayBuffer.append("Proxy-Authorization");
            } else {
                charArrayBuffer.append("Authorization");
            }
            charArrayBuffer.append(": Digest ");
            ArrayList arrayList = new ArrayList(20);
            arrayList.add(new BasicNameValuePair(AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER, name));
            arrayList.add(new BasicNameValuePair("realm", parameter2));
            arrayList.add(new BasicNameValuePair(AuthenticationTokenClaims.JSON_KEY_NONCE, str2));
            arrayList.add(new BasicNameValuePair("uri", str3));
            arrayList.add(new BasicNameValuePair("response", strEncode4));
            if (b != 0) {
                str4 = "qop";
                arrayList.add(new BasicNameValuePair(str4, b == 1 ? "auth-int" : "auth"));
                arrayList.add(new BasicNameValuePair(ResourceManager.KEY_MD5CHECK, string2));
                arrayList.add(new BasicNameValuePair("cnonce", this.cnonce));
            } else {
                str4 = "qop";
            }
            arrayList.add(new BasicNameValuePair("algorithm", parameter6));
            if (str != null) {
                arrayList.add(new BasicNameValuePair("opaque", str));
            }
            for (int i3 = i2; i3 < arrayList.size(); i3++) {
                BasicNameValuePair basicNameValuePair = (BasicNameValuePair) arrayList.get(i3);
                if (i3 > 0) {
                    charArrayBuffer.append(", ");
                }
                String name2 = basicNameValuePair.getName();
                c94.o(charArrayBuffer, basicNameValuePair, ((ResourceManager.KEY_MD5CHECK.equals(name2) || str4.equals(name2) || "algorithm".equals(name2)) ? 1 : i2) ^ 1);
            }
            return new BufferedHeader(charArrayBuffer);
        } catch (UnsupportedDigestAlgorithmException unused) {
            throw new AuthenticationException("Unsuppported digest algorithm: ".concat(str5));
        }
    }

    private static MessageDigest createMessageDigest(String str) throws UnsupportedDigestAlgorithmException {
        try {
            return MessageDigest.getInstance(str);
        } catch (Exception unused) {
            throw new UnsupportedDigestAlgorithmException(jl5.h("Unsupported algorithm in HTTP Digest authentication: ", str));
        }
    }

    public static String encode(byte[] bArr) {
        int length = bArr.length;
        char[] cArr = new char[length * 2];
        for (int i2 = 0; i2 < length; i2++) {
            byte b = bArr[i2];
            int i3 = i2 * 2;
            char[] cArr2 = HEXADECIMAL;
            cArr[i3] = cArr2[(b & 240) >> 4];
            cArr[i3 + 1] = cArr2[b & 15];
        }
        return new String(cArr);
    }

    @Override // defpackage.w30
    public sh4 authenticate(qw1 qw1Var, im4 im4Var, vl4 vl4Var) throws AuthenticationException {
        yk7.G(qw1Var, "Credentials");
        yk7.G(im4Var, "HTTP request");
        if (getParameter("realm") == null) {
            throw new AuthenticationException("missing realm in challenge");
        }
        if (getParameter(AuthenticationTokenClaims.JSON_KEY_NONCE) == null) {
            throw new AuthenticationException("missing nonce in challenge");
        }
        getParameters().put("methodname", im4Var.a().getMethod());
        getParameters().put("uri", im4Var.a().getUri());
        if (getParameter("charset") == null) {
            getParameters().put("charset", getCredentialsCharset(im4Var));
        }
        return createDigestHeader(qw1Var, im4Var);
    }

    public String getA1() {
        return this.a1;
    }

    public String getA2() {
        return this.a2;
    }

    public String getCnonce() {
        return this.cnonce;
    }

    @Override // org.apache.http.impl.auth.RFC2617Scheme, defpackage.w30
    public String getSchemeName() {
        return "digest";
    }

    @Override // org.apache.http.impl.auth.RFC2617Scheme
    public boolean isComplete() {
        if ("true".equalsIgnoreCase(getParameter("stale"))) {
            return false;
        }
        return this.complete;
    }

    @Override // org.apache.http.impl.auth.RFC2617Scheme
    public boolean isConnectionBased() {
        return false;
    }

    public void overrideParamter(String str, String str2) {
        getParameters().put(str, str2);
    }

    @Override // defpackage.w30
    public void processChallenge(sh4 sh4Var) throws MalformedChallengeException {
        super.processChallenge(sh4Var);
        this.complete = true;
        if (getParameters().isEmpty()) {
            throw new MalformedChallengeException("Authentication challenge is empty");
        }
    }

    @Override // defpackage.w30
    public String toString() {
        StringBuilder sb = new StringBuilder("DIGEST [complete=");
        sb.append(this.complete);
        sb.append(", nonce=");
        sb.append(this.lastNonce);
        sb.append(", nc=");
        return jl5.g(this.nounceCount, "]", sb);
    }

    @Deprecated
    public DigestScheme(ChallengeState challengeState) {
        super(challengeState);
    }

    public DigestScheme() {
        this(vo1.b);
    }

    @Override // org.apache.http.impl.auth.RFC2617Scheme, defpackage.w30
    @Deprecated
    public sh4 authenticate(qw1 qw1Var, im4 im4Var) throws AuthenticationException {
        return authenticate(qw1Var, im4Var, new oz6(10));
    }
}
