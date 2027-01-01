package defpackage;

import com.google.android.gms.measurement.internal.b;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class sec implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ pec e;

    public /* synthetic */ sec(pec pecVar, String str, String str2, String str3, int i2) {
        this.a = i2;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = pecVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.a;
        String str = this.d;
        String str2 = this.c;
        String str3 = this.b;
        pec pecVar = this.e;
        switch (i2) {
            case 0:
                b bVar = pecVar.a;
                bVar.e0();
                kac kacVar = bVar.c;
                b.w(kacVar);
                return kacVar.A0(str3, str2, str);
            case 1:
                b bVar2 = pecVar.a;
                bVar2.e0();
                kac kacVar2 = bVar2.c;
                b.w(kacVar2);
                return kacVar2.A0(str3, str2, str);
            case 2:
                b bVar3 = pecVar.a;
                bVar3.e0();
                kac kacVar3 = bVar3.c;
                b.w(kacVar3);
                return kacVar3.Y(str3, str2, str);
            default:
                b bVar4 = pecVar.a;
                bVar4.e0();
                kac kacVar4 = bVar4.c;
                b.w(kacVar4);
                return kacVar4.Y(str3, str2, str);
        }
    }
}
