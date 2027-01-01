package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class jzb extends y6c {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ jzb(Object obj, int i2) {
        this.b = i2;
        this.c = obj;
    }

    @Override // defpackage.y6c
    public final void c() {
        switch (this.b) {
            case 0:
                mzb mzbVar = (mzb) ((zp6) this.c).b;
                mzbVar.b.b("unlinkToDeath", new Object[0]);
                mzbVar.n.asBinder().unlinkToDeath(mzbVar.k, 0);
                mzbVar.n = null;
                mzbVar.g = false;
                return;
            default:
                synchronized (((mzb) this.c).f) {
                    try {
                        if (((mzb) this.c).l.get() > 0 && ((mzb) this.c).l.decrementAndGet() > 0) {
                            ((mzb) this.c).b.b("Leaving the connection open for other ongoing calls.", new Object[0]);
                            return;
                        }
                        mzb mzbVar2 = (mzb) this.c;
                        if (mzbVar2.n != null) {
                            mzbVar2.b.b("Unbind from service.", new Object[0]);
                            mzb mzbVar3 = (mzb) this.c;
                            mzbVar3.a.unbindService(mzbVar3.m);
                            mzb mzbVar4 = (mzb) this.c;
                            mzbVar4.g = false;
                            mzbVar4.n = null;
                            mzbVar4.m = null;
                        }
                        ((mzb) this.c).d();
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }
}
