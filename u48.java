package defpackage;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class u48 extends aq8 {
    public final RecyclerView f;
    public final zp8 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final jk8 f4259h;

    public u48(RecyclerView recyclerView) {
        super(recyclerView);
        this.g = this.e;
        this.f4259h = new jk8(this, 10);
        this.f = recyclerView;
    }

    @Override // defpackage.aq8
    public final r3 k() {
        return this.f4259h;
    }
}
