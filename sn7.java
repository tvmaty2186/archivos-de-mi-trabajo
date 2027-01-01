package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class sn7 implements fq9 {
    public final lt0 a;
    public final bt0 b;
    public ba9 c;
    public int d;
    public boolean e;
    public long f;

    public sn7(lt0 lt0Var) {
        this.a = lt0Var;
        bt0 buffer = lt0Var.getBuffer();
        this.b = buffer;
        ba9 ba9Var = buffer.a;
        this.c = ba9Var;
        this.d = ba9Var != null ? ba9Var.b : -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.e = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001e, code lost:
    
        if (r3 == r5.b) goto L15;
     */
    @Override // defpackage.fq9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long read(defpackage.bt0 r9, long r10) {
        /*
            r8 = this;
            r9.getClass()
            r0 = 0
            int r2 = (r10 > r0 ? 1 : (r10 == r0 ? 0 : -1))
            if (r2 < 0) goto L65
            boolean r3 = r8.e
            if (r3 != 0) goto L5f
            ba9 r3 = r8.c
            bt0 r4 = r8.b
            if (r3 == 0) goto L27
            ba9 r5 = r4.a
            if (r3 != r5) goto L21
            int r3 = r8.d
            r5.getClass()
            int r5 = r5.b
            if (r3 != r5) goto L21
            goto L27
        L21:
            java.lang.String r8 = "Peek source is invalid because upstream source was used"
            defpackage.j2b.h(r8)
            return r0
        L27:
            if (r2 != 0) goto L2a
            return r0
        L2a:
            long r0 = r8.f
            r2 = 1
            long r0 = r0 + r2
            lt0 r2 = r8.a
            boolean r0 = r2.request(r0)
            if (r0 != 0) goto L3a
            r8 = -1
            return r8
        L3a:
            ba9 r0 = r8.c
            if (r0 != 0) goto L48
            ba9 r0 = r4.a
            if (r0 == 0) goto L48
            r8.c = r0
            int r0 = r0.b
            r8.d = r0
        L48:
            long r0 = r4.b
            long r2 = r8.f
            long r0 = r0 - r2
            long r6 = java.lang.Math.min(r10, r0)
            bt0 r2 = r8.b
            long r3 = r8.f
            r5 = r9
            r2.p(r3, r5, r6)
            long r9 = r8.f
            long r9 = r9 + r6
            r8.f = r9
            return r6
        L5f:
            java.lang.String r8 = "closed"
            defpackage.j2b.h(r8)
            return r0
        L65:
            java.lang.String r8 = "byteCount < 0: "
            java.lang.String r8 = defpackage.y02.i(r10, r8)
            defpackage.gha.i(r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sn7.read(bt0, long):long");
    }

    @Override // defpackage.fq9, defpackage.im9
    public final pda timeout() {
        return this.a.timeout();
    }
}
