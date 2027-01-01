package org.apache.http.impl.auth;

import defpackage.im4;
import defpackage.n3;
import defpackage.qw1;
import defpackage.sh4;
import defpackage.vo1;
import defpackage.w30;
import defpackage.wh4;
import defpackage.yh0;
import defpackage.zh0;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.nio.charset.UnsupportedCharsetException;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.apache.http.auth.AuthenticationException;
import org.apache.http.auth.ChallengeState;
import org.apache.http.auth.MalformedChallengeException;
import org.apache.http.util.CharArrayBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class RFC2617Scheme extends w30 implements Serializable {
    private static final long serialVersionUID = -2845454858205884623L;
    private transient Charset credentialsCharset;
    private final Map<String, String> params;

    public RFC2617Scheme(Charset charset) {
        this.params = new HashMap();
        this.credentialsCharset = charset == null ? vo1.b : charset;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        Charset charsetForName;
        objectInputStream.defaultReadObject();
        String utf = objectInputStream.readUTF();
        if (utf == null) {
            charsetForName = null;
        } else {
            try {
                charsetForName = Charset.forName(utf);
            } catch (UnsupportedCharsetException unused) {
                throw new UnsupportedEncodingException(utf);
            }
        }
        this.credentialsCharset = charsetForName;
        if (charsetForName == null) {
            this.credentialsCharset = vo1.b;
        }
        this.challengeState = (ChallengeState) objectInputStream.readObject();
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeUTF(this.credentialsCharset.name());
        objectOutputStream.writeObject(this.challengeState);
    }

    @Override // defpackage.w30
    @Deprecated
    public abstract /* synthetic */ sh4 authenticate(qw1 qw1Var, im4 im4Var) throws AuthenticationException;

    public String getCredentialsCharset(im4 im4Var) {
        String str = (String) im4Var.getParams().getParameter("http.auth.credential-charset");
        return str == null ? getCredentialsCharset().name() : str;
    }

    public String getParameter(String str) {
        if (str == null) {
            return null;
        }
        return this.params.get(str.toLowerCase(Locale.ROOT));
    }

    public Map<String, String> getParameters() {
        return this.params;
    }

    public String getRealm() {
        return getParameter("realm");
    }

    @Override // defpackage.w30
    public abstract /* synthetic */ String getSchemeName();

    public abstract /* synthetic */ boolean isComplete();

    public abstract /* synthetic */ boolean isConnectionBased();

    @Override // defpackage.w30
    public void parseChallenge(CharArrayBuffer charArrayBuffer, int i2, int i3) throws MalformedChallengeException {
        BitSet bitSet = zh0.a;
        wh4[] wh4VarArrA = zh0.a(charArrayBuffer, new n3(i2, charArrayBuffer.length()));
        this.params.clear();
        for (wh4 wh4Var : wh4VarArrA) {
            this.params.put(((yh0) wh4Var).a.toLowerCase(Locale.ROOT), ((yh0) wh4Var).b);
        }
    }

    @Deprecated
    public RFC2617Scheme(ChallengeState challengeState) {
        this.challengeState = challengeState;
        this.params = new HashMap();
        this.credentialsCharset = vo1.b;
    }

    private void readObjectNoData() throws ObjectStreamException {
    }

    public RFC2617Scheme() {
        this(vo1.b);
    }

    public Charset getCredentialsCharset() {
        Charset charset = this.credentialsCharset;
        return charset != null ? charset : vo1.b;
    }
}
