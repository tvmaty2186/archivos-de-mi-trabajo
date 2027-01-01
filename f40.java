package defpackage;

import com.tiktok.open.sdk.auth.constants.Keys;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class f40 extends k74 {

    @ml5("client_id")
    private String clientId;

    @ml5(Keys.WebAuth.QUERY_REDIRECT_URI)
    private String redirectUri;

    @ml5(Keys.WebAuth.QUERY_RESPONSE_TYPE)
    private String responseTypes;

    @ml5(Keys.WebAuth.QUERY_SCOPE)
    private String scopes;

    @ml5
    private String state;

    public f40(String str, String str2, Set set) {
        super(str);
        xz8.i(getFragment() == null);
        setClientId(str2);
        setResponseTypes(set);
    }

    @Override // defpackage.k74, defpackage.c74, java.util.AbstractMap
    public f40 clone() {
        return (f40) super.clone();
    }

    public final String getClientId() {
        return this.clientId;
    }

    public final String getRedirectUri() {
        return this.redirectUri;
    }

    public final String getResponseTypes() {
        return this.responseTypes;
    }

    public final String getScopes() {
        return this.scopes;
    }

    public final String getState() {
        return this.state;
    }

    @Override // defpackage.k74, defpackage.c74
    public f40 set(String str, Object obj) {
        super.set(str, obj);
        return this;
    }

    public f40 setClientId(String str) {
        str.getClass();
        this.clientId = str;
        return this;
    }

    public f40 setRedirectUri(String str) {
        this.redirectUri = str;
        return this;
    }

    public f40 setResponseTypes(Collection collection) {
        this.responseTypes = ((a53) si5.A().b).g(collection);
        return this;
    }

    public f40 setScopes(Collection collection) {
        this.scopes = !collection.iterator().hasNext() ? null : ((a53) si5.A().b).g(collection);
        return this;
    }

    public f40 setState(String str) {
        this.state = str;
        return this;
    }
}
