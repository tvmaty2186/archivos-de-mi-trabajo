package defpackage;

import java.util.Collection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class xr4 {
    Collection<String> audience;
    Collection<String> issuers;
    sa1 clock = sa1.X8;
    long acceptableTimeSkewSeconds = 300;

    public final long getAcceptableTimeSkewSeconds() {
        return this.acceptableTimeSkewSeconds;
    }

    public final Collection<String> getAudience() {
        return this.audience;
    }

    public final sa1 getClock() {
        return this.clock;
    }

    public final String getIssuer() {
        Collection<String> collection = this.issuers;
        if (collection == null) {
            return null;
        }
        return collection.iterator().next();
    }

    public final Collection<String> getIssuers() {
        return this.issuers;
    }

    public xr4 setAcceptableTimeSkewSeconds(long j) {
        xz8.i(j >= 0);
        this.acceptableTimeSkewSeconds = j;
        return this;
    }

    public xr4 setAudience(Collection collection) {
        this.audience = collection;
        return this;
    }

    public xr4 setClock(sa1 sa1Var) {
        sa1Var.getClass();
        this.clock = sa1Var;
        return this;
    }

    public xr4 setIssuers(Collection collection) {
        xz8.j(collection == null || !collection.isEmpty(), "Issuers must not be empty");
        this.issuers = collection;
        return this;
    }
}
