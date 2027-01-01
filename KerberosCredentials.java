package org.apache.http.auth;

import defpackage.qw1;
import java.io.Serializable;
import java.security.Principal;
import org.ietf.jgss.GSSCredential;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class KerberosCredentials implements qw1, Serializable {
    private static final long serialVersionUID = 487421613855550713L;
    private final GSSCredential gssCredential;

    public KerberosCredentials(GSSCredential gSSCredential) {
        this.gssCredential = gSSCredential;
    }

    public GSSCredential getGSSCredential() {
        return this.gssCredential;
    }

    @Override // defpackage.qw1
    public String getPassword() {
        return null;
    }

    @Override // defpackage.qw1
    public Principal getUserPrincipal() {
        return null;
    }
}
