package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media;

import java.io.IOException;
import java.net.SocketException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLHandshakeException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class k {
    public static final j a = new j(512000, false, 1.0d);

    public static final f a(Exception exc) {
        if (exc instanceof UnknownHostException) {
            return f.q;
        }
        if (exc instanceof SocketException) {
            return f.f1733i;
        }
        if (exc instanceof SSLHandshakeException) {
            return f.j;
        }
        if (exc instanceof IOException) {
            return f.f;
        }
        if (exc instanceof SecurityException) {
            return f.g;
        }
        if (exc instanceof p) {
            return f.m;
        }
        return exc instanceof NumberFormatException ? f.l : f.r;
    }
}
