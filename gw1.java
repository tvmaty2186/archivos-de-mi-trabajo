package defpackage;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class gw1 {
    bm4 clientAuthentication;
    vj5 jsonFactory;
    final fw1 method;
    km4 requestInitializer;
    k74 tokenServerUrl;
    sm4 transport;
    sa1 clock = sa1.X8;
    Collection<nw1> refreshListeners = new ArrayList();

    public gw1(fw1 fw1Var) {
        fw1Var.getClass();
        this.method = fw1Var;
    }

    public final bm4 getClientAuthentication() {
        return this.clientAuthentication;
    }

    public final sa1 getClock() {
        return this.clock;
    }

    public final vj5 getJsonFactory() {
        return this.jsonFactory;
    }

    public final fw1 getMethod() {
        return this.method;
    }

    public final Collection<nw1> getRefreshListeners() {
        return this.refreshListeners;
    }

    public final km4 getRequestInitializer() {
        return this.requestInitializer;
    }

    public final k74 getTokenServerUrl() {
        return this.tokenServerUrl;
    }

    public final sm4 getTransport() {
        return this.transport;
    }

    public gw1 setClientAuthentication(bm4 bm4Var) {
        this.clientAuthentication = bm4Var;
        return this;
    }

    public gw1 setClock(sa1 sa1Var) {
        sa1Var.getClass();
        this.clock = sa1Var;
        return this;
    }

    public gw1 setJsonFactory(vj5 vj5Var) {
        this.jsonFactory = vj5Var;
        return this;
    }

    public gw1 setRefreshListeners(Collection collection) {
        collection.getClass();
        this.refreshListeners = collection;
        return this;
    }

    public gw1 setRequestInitializer(km4 km4Var) {
        this.requestInitializer = km4Var;
        return this;
    }

    public gw1 setTokenServerEncodedUrl(String str) {
        this.tokenServerUrl = str == null ? null : new k74(str);
        return this;
    }

    public gw1 setTokenServerUrl(k74 k74Var) {
        this.tokenServerUrl = k74Var;
        return this;
    }

    public gw1 setTransport(sm4 sm4Var) {
        this.transport = sm4Var;
        return this;
    }
}
