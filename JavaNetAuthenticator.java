package okhttp3.internal.authenticator;

import defpackage.fx8;
import defpackage.gg;
import defpackage.h19;
import defpackage.iw6;
import defpackage.mu8;
import defpackage.mx2;
import defpackage.ou8;
import defpackage.r31;
import defpackage.vm4;
import defpackage.y30;
import java.io.IOException;
import java.net.Authenticator;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.PasswordAuthentication;
import java.net.Proxy;
import java.net.SocketAddress;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014¨\u0006\u0015"}, d2 = {"Lokhttp3/internal/authenticator/JavaNetAuthenticator;", "Ly30;", "Lmx2;", "defaultDns", "<init>", "(Lmx2;)V", "Ljava/net/Proxy;", "Lvm4;", "url", "dns", "Ljava/net/InetAddress;", "connectToInetAddress", "(Ljava/net/Proxy;Lvm4;Lmx2;)Ljava/net/InetAddress;", "Lh19;", "route", "Lfx8;", "response", "Lou8;", "authenticate", "(Lh19;Lfx8;)Lou8;", "Lmx2;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class JavaNetAuthenticator implements y30 {

    @NotNull
    private final mx2 defaultDns;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Proxy.Type.values().length];
            try {
                iArr[Proxy.Type.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public /* synthetic */ JavaNetAuthenticator(mx2 mx2Var, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? mx2.a9 : mx2Var);
    }

    private final InetAddress connectToInetAddress(Proxy proxy, vm4 vm4Var, mx2 mx2Var) throws IOException {
        Proxy.Type type = proxy.type();
        if ((type == null ? -1 : WhenMappings.$EnumSwitchMapping$0[type.ordinal()]) == 1) {
            return (InetAddress) CollectionsKt.P(mx2Var.lookup(vm4Var.d));
        }
        SocketAddress socketAddressAddress = proxy.address();
        socketAddressAddress.getClass();
        InetAddress address = ((InetSocketAddress) socketAddressAddress).getAddress();
        address.getClass();
        return address;
    }

    @Override // defpackage.y30
    @Nullable
    public ou8 authenticate(@Nullable h19 route, @NotNull fx8 response) throws IOException {
        Proxy proxy;
        mx2 mx2Var;
        PasswordAuthentication passwordAuthenticationRequestPasswordAuthentication;
        gg ggVar;
        response.getClass();
        List<r31> listK = response.k();
        ou8 ou8VarG0 = response.g0();
        vm4 vm4Var = ou8VarG0.a;
        boolean z = response.m() == 407;
        if (route == null || (proxy = route.b) == null) {
            proxy = Proxy.NO_PROXY;
        }
        for (r31 r31Var : listK) {
            if ("Basic".equalsIgnoreCase(r31Var.c())) {
                if (route == null || (ggVar = route.a) == null || (mx2Var = ggVar.a) == null) {
                    mx2Var = this.defaultDns;
                }
                if (z) {
                    SocketAddress socketAddressAddress = proxy.address();
                    socketAddressAddress.getClass();
                    InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(inetSocketAddress.getHostName(), connectToInetAddress(proxy, vm4Var, mx2Var), inetSocketAddress.getPort(), vm4Var.a, r31Var.b(), r31Var.c(), vm4Var.m(), Authenticator.RequestorType.PROXY);
                } else {
                    String str = vm4Var.d;
                    proxy.getClass();
                    passwordAuthenticationRequestPasswordAuthentication = Authenticator.requestPasswordAuthentication(str, connectToInetAddress(proxy, vm4Var, mx2Var), vm4Var.e, vm4Var.a, r31Var.b(), r31Var.c(), vm4Var.m(), Authenticator.RequestorType.SERVER);
                }
                if (passwordAuthenticationRequestPasswordAuthentication != null) {
                    String str2 = z ? "Proxy-Authorization" : "Authorization";
                    String userName = passwordAuthenticationRequestPasswordAuthentication.getUserName();
                    userName.getClass();
                    char[] password = passwordAuthenticationRequestPasswordAuthentication.getPassword();
                    password.getClass();
                    String strH = iw6.h(userName, new String(password), r31Var.a());
                    mu8 mu8VarB = ou8VarG0.b();
                    mu8VarB.e(str2, strH);
                    return mu8VarB.b();
                }
            }
        }
        return null;
    }

    public JavaNetAuthenticator(@NotNull mx2 mx2Var) {
        mx2Var.getClass();
        this.defaultDns = mx2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JavaNetAuthenticator() {
        this(null, 1, 0 == true ? 1 : 0);
    }
}
