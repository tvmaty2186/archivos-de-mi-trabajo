package defpackage;

import com.google.api.client.auth.oauth2.TokenResponseException;
import java.io.IOException;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class hw1 implements bm4, km4 {
    static final Logger LOGGER = Logger.getLogger(hw1.class.getName());
    private String accessToken;
    private final bm4 clientAuthentication;
    private final sa1 clock;
    private Long expirationTimeMilliseconds;
    private final vj5 jsonFactory;
    private final Lock lock = new ReentrantLock();
    private final fw1 method;
    private final Collection<nw1> refreshListeners;
    private String refreshToken;
    private final km4 requestInitializer;
    private final String tokenServerEncodedUrl;
    private final sm4 transport;

    public hw1(gw1 gw1Var) {
        fw1 fw1Var = gw1Var.method;
        fw1Var.getClass();
        this.method = fw1Var;
        this.transport = gw1Var.transport;
        this.jsonFactory = gw1Var.jsonFactory;
        k74 k74Var = gw1Var.tokenServerUrl;
        this.tokenServerEncodedUrl = k74Var == null ? null : k74Var.build();
        this.clientAuthentication = gw1Var.clientAuthentication;
        this.requestInitializer = gw1Var.requestInitializer;
        this.refreshListeners = Collections.unmodifiableCollection(gw1Var.refreshListeners);
        sa1 sa1Var = gw1Var.clock;
        sa1Var.getClass();
        this.clock = sa1Var;
    }

    public vea executeRefreshToken() {
        if (this.refreshToken == null) {
            return null;
        }
        gr8 gr8Var = new gr8(this.transport, this.jsonFactory, new k74(this.tokenServerEncodedUrl), this.refreshToken);
        gr8Var.clientAuthentication = this.clientAuthentication;
        gr8Var.requestInitializer = this.requestInitializer;
        return gr8Var.execute();
    }

    public final String getAccessToken() {
        this.lock.lock();
        try {
            return this.accessToken;
        } finally {
            this.lock.unlock();
        }
    }

    public final bm4 getClientAuthentication() {
        return this.clientAuthentication;
    }

    public final sa1 getClock() {
        return this.clock;
    }

    public final Long getExpirationTimeMilliseconds() {
        this.lock.lock();
        try {
            return this.expirationTimeMilliseconds;
        } finally {
            this.lock.unlock();
        }
    }

    public final Long getExpiresInSeconds() {
        this.lock.lock();
        try {
            Long l = this.expirationTimeMilliseconds;
            if (l == null) {
                return null;
            }
            long jLongValue = l.longValue();
            ((mk3) this.clock).getClass();
            return Long.valueOf((jLongValue - System.currentTimeMillis()) / 1000);
        } finally {
            this.lock.unlock();
        }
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

    public final String getRefreshToken() {
        this.lock.lock();
        try {
            return this.refreshToken;
        } finally {
            this.lock.unlock();
        }
    }

    public final km4 getRequestInitializer() {
        return this.requestInitializer;
    }

    public final String getTokenServerEncodedUrl() {
        return this.tokenServerEncodedUrl;
    }

    public final sm4 getTransport() {
        return this.transport;
    }

    public boolean handleResponse(jm4 jm4Var, om4 om4Var, boolean z) {
        boolean zFind;
        boolean z2;
        String strSubstring;
        List listE = om4Var.f3821h.c.e();
        boolean z3 = true;
        if (listE == null) {
            zFind = false;
            z2 = false;
            break;
        }
        Iterator it = listE.iterator();
        while (true) {
            if (!it.hasNext()) {
                zFind = false;
                z2 = false;
                break;
            }
            String str = (String) it.next();
            if (str.startsWith("Bearer ")) {
                zFind = ui0.a.matcher(str).find();
                z2 = true;
                break;
            }
        }
        if (!z2) {
            zFind = om4Var.f == 401;
        }
        if (zFind) {
            try {
                this.lock.lock();
                try {
                    String str2 = this.accessToken;
                    ((k05) this.method).getClass();
                    List listF = jm4Var.b.f();
                    if (listF == null) {
                        strSubstring = null;
                        break;
                    }
                    Iterator it2 = listF.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            strSubstring = null;
                            break;
                        }
                        String str3 = (String) it2.next();
                        if (str3.startsWith("Bearer ")) {
                            strSubstring = str3.substring(7);
                            break;
                        }
                    }
                    if (hya.y(str2, strSubstring) && !refreshToken()) {
                        z3 = false;
                    }
                    return z3;
                } finally {
                    this.lock.unlock();
                }
            } catch (IOException e) {
                LOGGER.log(Level.SEVERE, "unable to refresh token", (Throwable) e);
            }
        }
        return false;
    }

    @Override // defpackage.km4
    public void initialize(jm4 jm4Var) throws IOException {
        jm4Var.a = this;
        jm4Var.n = this;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0029 A[Catch: all -> 0x001a, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x001a, blocks: (B:3:0x0005, B:6:0x000f, B:15:0x0029, B:11:0x001c), top: B:19:0x0005 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:15:0x0029, please report this as an issue */
    @Override // defpackage.bm4
    public void intercept(jm4 jm4Var) throws IOException {
        this.lock.lock();
        try {
            Long expiresInSeconds = getExpiresInSeconds();
            if (this.accessToken == null || (expiresInSeconds != null && expiresInSeconds.longValue() <= 60)) {
                refreshToken();
                if (this.accessToken != null) {
                    fw1 fw1Var = this.method;
                    String str = this.accessToken;
                    ((k05) fw1Var).getClass();
                    jm4Var.b.m("Bearer " + str);
                }
            } else {
                fw1 fw1Var2 = this.method;
                String str2 = this.accessToken;
                ((k05) fw1Var2).getClass();
                jm4Var.b.m("Bearer " + str2);
            }
        } finally {
            this.lock.unlock();
        }
    }

    public final boolean refreshToken() throws IOException {
        this.lock.lock();
        boolean z = true;
        try {
            try {
                vea veaVarExecuteRefreshToken = executeRefreshToken();
                if (veaVarExecuteRefreshToken != null) {
                    setFromTokenResponse(veaVarExecuteRefreshToken);
                    Iterator<nw1> it = this.refreshListeners.iterator();
                    if (!it.hasNext()) {
                        this.lock.unlock();
                        return true;
                    }
                    if (it.next() == null) {
                        throw null;
                    }
                    throw new ClassCastException();
                }
            } catch (TokenResponseException e) {
                if (400 > e.getStatusCode() || e.getStatusCode() >= 500) {
                    z = false;
                }
                e.getDetails();
                Iterator<nw1> it2 = this.refreshListeners.iterator();
                if (it2.hasNext()) {
                    if (it2.next() != null) {
                        throw new ClassCastException();
                    }
                    e.getDetails();
                    throw null;
                }
                if (z) {
                    throw e;
                }
            }
            this.lock.unlock();
            return false;
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    public hw1 setAccessToken(String str) {
        this.lock.lock();
        try {
            this.accessToken = str;
            return this;
        } finally {
            this.lock.unlock();
        }
    }

    public hw1 setExpirationTimeMilliseconds(Long l) {
        this.lock.lock();
        try {
            this.expirationTimeMilliseconds = l;
            return this;
        } finally {
            this.lock.unlock();
        }
    }

    public hw1 setExpiresInSeconds(Long l) {
        Long lValueOf;
        if (l == null) {
            lValueOf = null;
        } else {
            ((mk3) this.clock).getClass();
            lValueOf = Long.valueOf((l.longValue() * 1000) + System.currentTimeMillis());
        }
        return setExpirationTimeMilliseconds(lValueOf);
    }

    public hw1 setFromTokenResponse(vea veaVar) {
        setAccessToken(veaVar.getAccessToken());
        if (veaVar.getRefreshToken() != null) {
            setRefreshToken(veaVar.getRefreshToken());
        }
        setExpiresInSeconds(veaVar.getExpiresInSeconds());
        return this;
    }

    public hw1 setRefreshToken(String str) {
        this.lock.lock();
        if (str != null) {
            try {
                xz8.j((this.jsonFactory == null || this.transport == null || this.clientAuthentication == null || this.tokenServerEncodedUrl == null) ? false : true, "Please use the Builder and call setJsonFactory, setTransport, setClientAuthentication and setTokenServerUrl/setTokenServerEncodedUrl");
            } finally {
                this.lock.unlock();
            }
        }
        this.refreshToken = str;
        return this;
    }
}
