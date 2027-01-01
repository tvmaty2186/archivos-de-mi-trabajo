package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class dd2 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ed2 b;
    public final /* synthetic */ Runnable c;
    public final /* synthetic */ oz6 d;

    public /* synthetic */ dd2(ed2 ed2Var, Runnable runnable, oz6 oz6Var, int i2) {
        this.a = i2;
        this.b = ed2Var;
        this.c = runnable;
        this.d = oz6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        final oz6 oz6Var = this.d;
        final Runnable runnable = this.c;
        ed2 ed2Var = this.b;
        switch (i2) {
            case 0:
                final int i3 = 0;
                ed2Var.a.execute(new Runnable() { // from class: bd2
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        int i4 = i3;
                        oz6 oz6Var2 = oz6Var;
                        Runnable runnable2 = runnable;
                        switch (i4) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    oz6Var2.H(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    oz6Var2.H(e2);
                                    return;
                                }
                            default:
                                try {
                                    runnable2.run();
                                    oz6Var2.F(null);
                                    return;
                                } catch (Exception e3) {
                                    oz6Var2.H(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            case 1:
                final int i4 = 2;
                ed2Var.a.execute(new Runnable() { // from class: bd2
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        int i5 = i4;
                        oz6 oz6Var2 = oz6Var;
                        Runnable runnable2 = runnable;
                        switch (i5) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    oz6Var2.H(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    oz6Var2.H(e2);
                                    return;
                                }
                            default:
                                try {
                                    runnable2.run();
                                    oz6Var2.F(null);
                                    return;
                                } catch (Exception e3) {
                                    oz6Var2.H(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
            default:
                final int i5 = 1;
                ed2Var.a.execute(new Runnable() { // from class: bd2
                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        int i6 = i5;
                        oz6 oz6Var2 = oz6Var;
                        Runnable runnable2 = runnable;
                        switch (i6) {
                            case 0:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e) {
                                    oz6Var2.H(e);
                                    throw e;
                                }
                            case 1:
                                try {
                                    runnable2.run();
                                    return;
                                } catch (Exception e2) {
                                    oz6Var2.H(e2);
                                    return;
                                }
                            default:
                                try {
                                    runnable2.run();
                                    oz6Var2.F(null);
                                    return;
                                } catch (Exception e3) {
                                    oz6Var2.H(e3);
                                    return;
                                }
                        }
                    }
                });
                break;
        }
    }
}
