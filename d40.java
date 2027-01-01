package defpackage;

import com.tiktok.open.sdk.auth.constants.Keys;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class d40 extends f40 {

    @ml5(Keys.WebAuth.QUERY_CODE_CHALLENGE)
    String codeChallenge;

    @ml5("code_challenge_method")
    String codeChallengeMethod;

    @Override // defpackage.f40, defpackage.k74, defpackage.c74, java.util.AbstractMap
    public d40 clone() {
        return (d40) super.clone();
    }

    public String getCodeChallenge() {
        return this.codeChallenge;
    }

    public String getCodeChallengeMethod() {
        return this.codeChallengeMethod;
    }

    @Override // defpackage.f40, defpackage.k74, defpackage.c74
    public d40 set(String str, Object obj) {
        super.set(str, obj);
        return this;
    }

    @Override // defpackage.f40
    public d40 setClientId(String str) {
        super.setClientId(str);
        return this;
    }

    public void setCodeChallenge(String str) {
        this.codeChallenge = str;
    }

    public void setCodeChallengeMethod(String str) {
        this.codeChallengeMethod = str;
    }

    @Override // defpackage.f40
    public d40 setRedirectUri(String str) {
        super.setRedirectUri(str);
        return this;
    }

    @Override // defpackage.f40
    public d40 setResponseTypes(Collection collection) {
        super.setResponseTypes(collection);
        return this;
    }

    @Override // defpackage.f40
    public d40 setScopes(Collection collection) {
        super.setScopes(collection);
        return this;
    }

    @Override // defpackage.f40
    public d40 setState(String str) {
        super.setState(str);
        return this;
    }
}
