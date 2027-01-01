package defpackage;

import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class yr4 {
    public static final long DEFAULT_TIME_SKEW_SECONDS = 300;
    private final long acceptableTimeSkewSeconds;
    private final Collection<String> audience;
    private final sa1 clock;
    private final Collection<String> issuers;

    public yr4(GoogleIdTokenVerifier.Builder builder) {
        this.clock = builder.clock;
        this.acceptableTimeSkewSeconds = builder.acceptableTimeSkewSeconds;
        Collection<String> collection = builder.issuers;
        this.issuers = collection == null ? null : Collections.unmodifiableCollection(collection);
        Collection<String> collection2 = builder.audience;
        this.audience = collection2 != null ? Collections.unmodifiableCollection(collection2) : null;
    }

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

    public boolean verify(wr4 wr4Var) {
        Collection<String> collection = this.issuers;
        if (collection != null && !wr4Var.verifyIssuer(collection)) {
            return false;
        }
        Collection<String> collection2 = this.audience;
        if (collection2 != null && !wr4Var.verifyAudience(collection2)) {
            return false;
        }
        ((mk3) this.clock).getClass();
        return wr4Var.verifyTime(System.currentTimeMillis(), this.acceptableTimeSkewSeconds);
    }
}
