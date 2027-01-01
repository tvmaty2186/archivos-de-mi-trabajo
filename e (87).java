package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.stream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class e extends h {
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f a;

    public e(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.f fVar) {
        this.a = fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && this.a.equals(((e) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Failure(failure=" + this.a + ')';
    }
}
