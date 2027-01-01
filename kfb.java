package defpackage;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class kfb implements h49 {
    public final /* synthetic */ int a;
    public final /* synthetic */ View b;

    public /* synthetic */ kfb(int i2, View view) {
        this.a = i2;
        this.b = view;
    }

    @Override // defpackage.h49
    public final void p() {
        int i2 = this.a;
        View view = this.b;
        switch (i2) {
            case 0:
                view.setVisibility(8);
                break;
            case 1:
                view.setVisibility(4);
                break;
            default:
                view.setVisibility(0);
                break;
        }
    }
}
