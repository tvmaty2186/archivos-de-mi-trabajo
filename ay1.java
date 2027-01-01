package defpackage;

import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ay1 extends e93 {
    public final /* synthetic */ int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ay1(d93 d93Var, int i2) {
        super(d93Var);
        this.e = i2;
    }

    @Override // defpackage.e93
    public void q() {
        switch (this.e) {
            case 0:
                d93 d93Var = this.b;
                d93Var.o = null;
                CheckableImageButton checkableImageButton = d93Var.g;
                checkableImageButton.setOnLongClickListener(null);
                bh7.M(checkableImageButton, null);
                break;
        }
    }
}
