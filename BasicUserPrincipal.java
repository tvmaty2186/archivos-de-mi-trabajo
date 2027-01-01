package org.apache.http.auth;

import defpackage.dv9;
import defpackage.jr0;
import defpackage.yk7;
import java.io.Serializable;
import java.security.Principal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class BasicUserPrincipal implements Principal, Serializable {
    private static final long serialVersionUID = -2266305184969850467L;
    private final String username;

    public BasicUserPrincipal(String str) {
        yk7.G(str, "User name");
        this.username = str;
    }

    @Override // java.security.Principal
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BasicUserPrincipal) && jr0.i(this.username, ((BasicUserPrincipal) obj).username);
    }

    @Override // java.security.Principal
    public String getName() {
        return this.username;
    }

    @Override // java.security.Principal
    public int hashCode() {
        return jr0.B(17, this.username);
    }

    @Override // java.security.Principal
    public String toString() {
        return dv9.l(new StringBuilder("[principal: "), this.username, "]");
    }
}
