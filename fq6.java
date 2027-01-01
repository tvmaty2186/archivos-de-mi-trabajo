package defpackage;

import com.liulishuo.okdownload.core.cause.EndCause;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class fq6 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ gq6 b;

    public /* synthetic */ fq6(gq6 gq6Var, int i2) {
        this.a = i2;
        this.b = gq6Var;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00c4 A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #1 {, blocks: (B:6:0x0008, B:10:0x000f, B:15:0x0017, B:20:0x002b, B:22:0x0033, B:23:0x003b, B:28:0x0047, B:29:0x004f, B:31:0x005e, B:52:0x00bc, B:54:0x00c4, B:55:0x00cc, B:58:0x00d5, B:59:0x00dd, B:61:0x00ec, B:64:0x00f1, B:66:0x00f9, B:67:0x0101, B:70:0x010a, B:71:0x0112, B:73:0x0121, B:74:0x0124, B:17:0x001f, B:34:0x0064, B:36:0x0068, B:38:0x0070, B:40:0x0076, B:42:0x007c, B:43:0x0086, B:46:0x0099, B:50:0x00ac, B:51:0x00bb), top: B:85:0x0008, inners: #0, #2, #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x00ec A[Catch: all -> 0x0043, TRY_LEAVE, TryCatch #1 {, blocks: (B:6:0x0008, B:10:0x000f, B:15:0x0017, B:20:0x002b, B:22:0x0033, B:23:0x003b, B:28:0x0047, B:29:0x004f, B:31:0x005e, B:52:0x00bc, B:54:0x00c4, B:55:0x00cc, B:58:0x00d5, B:59:0x00dd, B:61:0x00ec, B:64:0x00f1, B:66:0x00f9, B:67:0x0101, B:70:0x010a, B:71:0x0112, B:73:0x0121, B:74:0x0124, B:17:0x001f, B:34:0x0064, B:36:0x0068, B:38:0x0070, B:40:0x0076, B:42:0x007c, B:43:0x0086, B:46:0x0099, B:50:0x00ac, B:51:0x00bb), top: B:85:0x0008, inners: #0, #2, #3, #4 }] */
    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        int size;
        zr0 zr0Var;
        int i2;
        EndCause endCause;
        switch (this.a) {
            case 0:
                gq6 gq6Var = this.b;
                try {
                    gq6Var.g();
                    return;
                } catch (IOException e) {
                    gq6Var.s = e;
                    int i3 = gq6Var.j.b;
                    e.toString();
                    return;
                }
            default:
                gq6 gq6Var2 = this.b;
                synchronized (gq6Var2) {
                    ArrayList arrayList2 = gq6Var2.u;
                    if (arrayList2 == null) {
                        return;
                    }
                    if (gq6Var2.e) {
                        return;
                    }
                    gq6Var2.e = true;
                    gq6Var2.t.addAll(arrayList2);
                    int i4 = 0;
                    try {
                        if (gq6Var2.c.get() <= 0) {
                            ArrayList arrayList3 = gq6Var2.u;
                            int size2 = arrayList3.size();
                            while (i4 < size2) {
                                Object obj = arrayList3.get(i4);
                                i4++;
                                try {
                                    gq6Var2.a(((Integer) obj).intValue());
                                } catch (IOException e2) {
                                    int i5 = gq6Var2.j.b;
                                    e2.toString();
                                }
                            }
                            zr0 zr0Var2 = gq6Var2.k;
                            int i6 = gq6Var2.j.b;
                            EndCause endCause2 = EndCause.CANCELED;
                            zr0Var2.getClass();
                            if (endCause2 == EndCause.COMPLETED) {
                                zr0Var2.d(i6);
                            }
                            return;
                        }
                        if (gq6Var2.n == null || gq6Var2.n.isDone()) {
                            arrayList = gq6Var2.u;
                            size = arrayList.size();
                            while (i4 < size) {
                                Object obj2 = arrayList.get(i4);
                                i4++;
                                try {
                                    gq6Var2.a(((Integer) obj2).intValue());
                                } catch (IOException e3) {
                                    int i7 = gq6Var2.j.b;
                                    e3.toString();
                                }
                            }
                            zr0Var = gq6Var2.k;
                            i2 = gq6Var2.j.b;
                            endCause = EndCause.CANCELED;
                            zr0Var.getClass();
                            if (endCause == EndCause.COMPLETED) {
                                zr0Var.d(i2);
                            }
                            return;
                        }
                        pz2 pz2Var = gq6Var2.j;
                        if (gq6Var2.r == null && pz2Var.i() != null) {
                            gq6Var2.r = pz2Var.i().getAbsolutePath();
                        }
                        ((b72) fd7.c().e.a).E(gq6Var2.r);
                        try {
                            gq6Var2.c(-1, true);
                            ((b72) fd7.c().e.a).r(gq6Var2.r);
                            arrayList = gq6Var2.u;
                            size = arrayList.size();
                            while (i4 < size) {
                                Object obj3 = arrayList.get(i4);
                                i4++;
                                gq6Var2.a(((Integer) obj3).intValue());
                            }
                            zr0Var = gq6Var2.k;
                            i2 = gq6Var2.j.b;
                            endCause = EndCause.CANCELED;
                            zr0Var.getClass();
                            if (endCause == EndCause.COMPLETED) {
                                zr0Var.d(i2);
                            }
                            return;
                        } catch (Throwable th) {
                            ((b72) fd7.c().e.a).r(gq6Var2.r);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        ArrayList arrayList4 = gq6Var2.u;
                        int size3 = arrayList4.size();
                        while (i4 < size3) {
                            Object obj4 = arrayList4.get(i4);
                            i4++;
                            try {
                                gq6Var2.a(((Integer) obj4).intValue());
                            } catch (IOException e4) {
                                int i8 = gq6Var2.j.b;
                                e4.toString();
                            }
                        }
                        zr0 zr0Var3 = gq6Var2.k;
                        int i9 = gq6Var2.j.b;
                        EndCause endCause3 = EndCause.CANCELED;
                        zr0Var3.getClass();
                        if (endCause3 == EndCause.COMPLETED) {
                            zr0Var3.d(i9);
                        }
                        throw th2;
                    }
                    throw th;
                }
        }
    }
}
