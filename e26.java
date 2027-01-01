package defpackage;

import com.airbnb.lottie.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class e26 implements k26 {
    public final /* synthetic */ int a;
    public final /* synthetic */ b b;
    public final /* synthetic */ int c;

    public /* synthetic */ e26(b bVar, int i2, int i3) {
        this.a = i3;
        this.b = bVar;
        this.c = i2;
    }

    @Override // defpackage.k26
    public final void run() {
        int i2 = this.a;
        int i3 = this.c;
        b bVar = this.b;
        switch (i2) {
            case 0:
                bVar.p(i3);
                break;
            case 1:
                bVar.u(i3);
                break;
            default:
                bVar.o(i3);
                break;
        }
    }
}
