package defpackage;

import com.newleaf.app.android.victor.ad.i;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class pc7 implements Runnable {
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ i b;

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        i iVar = this.b;
        switch (i2) {
            case 0:
                iVar.e = null;
                iVar.a = true;
                iVar.c();
                break;
            default:
                iVar.c();
                break;
        }
    }
}
