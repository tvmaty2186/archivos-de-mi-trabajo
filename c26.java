package defpackage;

import com.airbnb.lottie.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class c26 implements k26 {
    public final /* synthetic */ int a;
    public final /* synthetic */ b b;
    public final /* synthetic */ String c;

    public /* synthetic */ c26(b bVar, String str, int i2) {
        this.a = i2;
        this.b = bVar;
        this.c = str;
    }

    @Override // defpackage.k26
    public final void run() {
        int i2 = this.a;
        String str = this.c;
        b bVar = this.b;
        switch (i2) {
            case 0:
                bVar.s(str);
                break;
            case 1:
                bVar.q(str);
                break;
            default:
                bVar.v(str);
                break;
        }
    }
}
