package defpackage;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class dbc implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ n9c d;

    public /* synthetic */ dbc(n9c n9cVar, String str, long j, int i2) {
        this.a = i2;
        this.b = str;
        this.c = j;
        this.d = n9cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        long j = this.c;
        String str = this.b;
        n9c n9cVar = this.d;
        switch (i2) {
            case 0:
                n9cVar.I();
                uy uyVar = n9cVar.c;
                Preconditions.checkNotEmpty(str);
                uy uyVar2 = n9cVar.d;
                Integer num = (Integer) uyVar2.get(str);
                if (num == null) {
                    n9cVar.zzj().g.b("Call to endAdUnitExposure for unknown ad unit id", str);
                } else {
                    sfc sfcVarP = n9cVar.K().P(false);
                    int iIntValue = num.intValue() - 1;
                    if (iIntValue != 0) {
                        uyVar2.put(str, Integer.valueOf(iIntValue));
                    } else {
                        uyVar2.remove(str);
                        Long l = (Long) uyVar.get(str);
                        if (l == null) {
                            n9cVar.zzj().g.a("First ad unit exposure time was never set");
                        } else {
                            long jLongValue = j - l.longValue();
                            uyVar.remove(str);
                            n9cVar.P(str, jLongValue, sfcVarP);
                        }
                        if (uyVar2.isEmpty()) {
                            long j2 = n9cVar.e;
                            if (j2 != 0) {
                                n9cVar.N(j - j2, sfcVarP);
                                n9cVar.e = 0L;
                            } else {
                                n9cVar.zzj().g.a("First ad exposure time was never set");
                            }
                        }
                    }
                }
                break;
            default:
                n9cVar.I();
                Preconditions.checkNotEmpty(str);
                uy uyVar3 = n9cVar.d;
                if (uyVar3.isEmpty()) {
                    n9cVar.e = j;
                }
                Integer num2 = (Integer) uyVar3.get(str);
                if (num2 != null) {
                    uyVar3.put(str, Integer.valueOf(num2.intValue() + 1));
                } else if (uyVar3.c < 100) {
                    uyVar3.put(str, 1);
                    n9cVar.c.put(str, Long.valueOf(j));
                } else {
                    n9cVar.zzj().j.a("Too many ads visible");
                }
                break;
        }
    }
}
