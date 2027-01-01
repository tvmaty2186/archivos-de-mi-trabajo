package com.vungle.ads.internal.network;

import defpackage.cg6;
import defpackage.in8;
import defpackage.kx8;
import defpackage.lt0;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class j extends kx8 {
    public final kx8 a;
    public final lt0 b;
    public IOException c;

    public j(kx8 kx8Var) {
        kx8Var.getClass();
        this.a = kx8Var;
        this.b = new in8(new i(this, kx8Var.source()));
    }

    public final void a() throws IOException {
        IOException iOException = this.c;
        if (iOException != null) {
            throw iOException;
        }
    }

    @Override // defpackage.kx8, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    @Override // defpackage.kx8
    public final long contentLength() {
        return this.a.contentLength();
    }

    @Override // defpackage.kx8
    public final cg6 contentType() {
        return this.a.contentType();
    }

    @Override // defpackage.kx8
    public final lt0 source() {
        return this.b;
    }

    public final void a(IOException iOException) {
        this.c = iOException;
    }
}
