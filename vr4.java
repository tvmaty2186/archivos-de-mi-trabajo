package defpackage;

import com.google.api.client.json.webtoken.JsonWebToken;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class vr4 extends JsonWebToken.Payload {

    @ml5("at_hash")
    private String accessTokenHash;

    @ml5("auth_time")
    private Long authorizationTimeSeconds;

    @ml5("azp")
    private String authorizedParty;

    @ml5("acr")
    private String classReference;

    @ml5("amr")
    private List<String> methodsReferences;

    @ml5
    private String nonce;

    @Override // com.google.api.client.json.webtoken.JsonWebToken.Payload, defpackage.i74, defpackage.c74, java.util.AbstractMap
    public vr4 clone() {
        return (vr4) super.clone();
    }

    public final String getAccessTokenHash() {
        return this.accessTokenHash;
    }

    public final Long getAuthorizationTimeSeconds() {
        return this.authorizationTimeSeconds;
    }

    public final String getAuthorizedParty() {
        return this.authorizedParty;
    }

    public final String getClassReference() {
        return this.classReference;
    }

    public final List<String> getMethodsReferences() {
        return this.methodsReferences;
    }

    public final String getNonce() {
        return this.nonce;
    }

    @Override // com.google.api.client.json.webtoken.JsonWebToken.Payload, defpackage.i74, defpackage.c74
    public vr4 set(String str, Object obj) {
        return (vr4) super.set(str, obj);
    }

    public vr4 setAccessTokenHash(String str) {
        this.accessTokenHash = str;
        return this;
    }

    @Override // com.google.api.client.json.webtoken.JsonWebToken.Payload
    public vr4 setAudience(Object obj) {
        return (vr4) super.setAudience(obj);
    }

    public vr4 setAuthorizationTimeSeconds(Long l) {
        this.authorizationTimeSeconds = l;
        return this;
    }

    public vr4 setAuthorizedParty(String str) {
        this.authorizedParty = str;
        return this;
    }

    public vr4 setClassReference(String str) {
        this.classReference = str;
        return this;
    }

    @Override // com.google.api.client.json.webtoken.JsonWebToken.Payload
    public vr4 setExpirationTimeSeconds(Long l) {
        return (vr4) super.setExpirationTimeSeconds(l);
    }

    @Override // com.google.api.client.json.webtoken.JsonWebToken.Payload
    public vr4 setIssuedAtTimeSeconds(Long l) {
        return (vr4) super.setIssuedAtTimeSeconds(l);
    }

    @Override // com.google.api.client.json.webtoken.JsonWebToken.Payload
    public vr4 setIssuer(String str) {
        return (vr4) super.setIssuer(str);
    }

    @Override // com.google.api.client.json.webtoken.JsonWebToken.Payload
    public vr4 setJwtId(String str) {
        return (vr4) super.setJwtId(str);
    }

    public vr4 setMethodsReferences(List list) {
        this.methodsReferences = list;
        return this;
    }

    public vr4 setNonce(String str) {
        this.nonce = str;
        return this;
    }

    @Override // com.google.api.client.json.webtoken.JsonWebToken.Payload
    public vr4 setNotBeforeTimeSeconds(Long l) {
        return (vr4) super.setNotBeforeTimeSeconds(l);
    }

    @Override // com.google.api.client.json.webtoken.JsonWebToken.Payload
    public vr4 setSubject(String str) {
        return (vr4) super.setSubject(str);
    }

    @Override // com.google.api.client.json.webtoken.JsonWebToken.Payload
    public vr4 setType(String str) {
        return (vr4) super.setType(str);
    }
}
