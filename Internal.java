package okhttp3.internal;

import defpackage.fx8;
import defpackage.jn1;
import defpackage.kx0;
import defpackage.ou8;
import defpackage.tr1;
import defpackage.vm4;
import defpackage.vr1;
import defpackage.yh4;
import java.util.regex.Pattern;
import javax.net.ssl.SSLSocket;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a'\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a\u001d\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r\u001a\u001d\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012\u001a%\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0015\u001a\u001f\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001c\u001a%\u0010#\u001a\u00020\"2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\n¢\u0006\u0004\b#\u0010$¨\u0006%"}, d2 = {"", "currentTimeMillis", "Lvm4;", "url", "", "setCookie", "Lvr1;", "parseCookie", "(JLvm4;Ljava/lang/String;)Lvr1;", "cookie", "", "forObsoleteRfc2965", "cookieToString", "(Lvr1;Z)Ljava/lang/String;", "Lyh4;", "builder", "line", "addHeaderLenient", "(Lyh4;Ljava/lang/String;)Lyh4;", "name", "value", "(Lyh4;Ljava/lang/String;Ljava/lang/String;)Lyh4;", "Lkx0;", "cache", "Lou8;", "request", "Lfx8;", "cacheGet", "(Lkx0;Lou8;)Lfx8;", "Ljn1;", "connectionSpec", "Ljavax/net/ssl/SSLSocket;", "sslSocket", "isFallback", "", "applyConnectionSpec", "(Ljn1;Ljavax/net/ssl/SSLSocket;Z)V", "okhttp"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class Internal {
    @NotNull
    public static final yh4 addHeaderLenient(@NotNull yh4 yh4Var, @NotNull String str, @NotNull String str2) {
        yh4Var.getClass();
        str.getClass();
        str2.getClass();
        yh4Var.c(str, str2);
        return yh4Var;
    }

    public static final void applyConnectionSpec(@NotNull jn1 jn1Var, @NotNull SSLSocket sSLSocket, boolean z) {
        jn1Var.getClass();
        sSLSocket.getClass();
        jn1Var.a(sSLSocket, z);
    }

    @Nullable
    public static final fx8 cacheGet(@NotNull kx0 kx0Var, @NotNull ou8 ou8Var) {
        kx0Var.getClass();
        ou8Var.getClass();
        return kx0Var.a(ou8Var);
    }

    @NotNull
    public static final String cookieToString(@NotNull vr1 vr1Var, boolean z) {
        vr1Var.getClass();
        return vr1Var.b(z);
    }

    @Nullable
    public static final vr1 parseCookie(long j, @NotNull vm4 vm4Var, @NotNull String str) {
        vm4Var.getClass();
        str.getClass();
        Pattern pattern = vr1.j;
        return tr1.b(j, vm4Var, str);
    }

    @NotNull
    public static final yh4 addHeaderLenient(@NotNull yh4 yh4Var, @NotNull String str) {
        yh4Var.getClass();
        str.getClass();
        yh4Var.b(str);
        return yh4Var;
    }
}
