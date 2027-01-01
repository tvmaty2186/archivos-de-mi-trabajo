package org.apache.http.impl.client;

import defpackage.qm4;
import org.apache.http.HttpException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public class TunnelRefusedException extends HttpException {
    private static final long serialVersionUID = -8646722842745617323L;
    private final qm4 response;

    public TunnelRefusedException(String str, qm4 qm4Var) {
        super(str);
    }

    public qm4 getResponse() {
        return null;
    }
}
