package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a extends t {
    public static final a e = new a("net::ERR_CERT_AUTHORITY_INVALID", false, true);

    @Override // com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.templates.renderer.errors.t
    public final String a() {
        return "net::ERR_CERT_AUTHORITY_INVALID";
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof a);
    }

    public final int hashCode() {
        return -932810174;
    }

    public final String toString() {
        return "ERR_CERT_AUTHORITY_INVALID";
    }
}
