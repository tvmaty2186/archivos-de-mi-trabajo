package com.crazymaple.apm;

import androidx.annotation.Keep;
import defpackage.qr;
import defpackage.zg0;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.a;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Keep
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\n\u001a\u00020\u0005H\u0007J\t\u0010\u000b\u001a\u00020\u0005H\u0082 R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\f"}, d2 = {"Lcom/crazymaple/apm/ApmNativeCredentials;", "", "<init>", "()V", "cachedSecret", "", "getCachedSecret", "()Ljava/lang/String;", "cachedSecret$delegate", "Lkotlin/Lazy;", "secret", "decodeSecret", "observability-runtime"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class ApmNativeCredentials {

    @NotNull
    public static final ApmNativeCredentials INSTANCE = new ApmNativeCredentials();

    /* JADX INFO: renamed from: cachedSecret$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy cachedSecret = a.a(LazyThreadSafetyMode.SYNCHRONIZED, new qr(1));

    private ApmNativeCredentials() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String cachedSecret_delegate$lambda$2() {
        System.loadLibrary("apm-credentials");
        String strDecodeSecret = INSTANCE.decodeSecret();
        if (!StringsKt.V(strDecodeSecret)) {
            return strDecodeSecret;
        }
        zg0.p("APM native secret is not configured");
        return null;
    }

    private final native String decodeSecret();

    private final String getCachedSecret() {
        return (String) cachedSecret.getValue();
    }

    @NotNull
    public static final String secret() {
        return INSTANCE.getCachedSecret();
    }
}
