package defpackage;

import androidx.appcompat.widget.l;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ffa extends r34 {
    public final /* synthetic */ int m;
    public boolean n;
    public int o;
    public final /* synthetic */ Object p;

    public ffa(idb idbVar) {
        this.m = 1;
        this.p = idbVar;
        this.n = false;
        this.o = 0;
    }

    @Override // defpackage.r34, defpackage.jdb
    public final void a() {
        int i2 = this.m;
        Object obj = this.p;
        switch (i2) {
            case 0:
                ((l) obj).a.setVisibility(0);
                break;
            default:
                if (!this.n) {
                    this.n = true;
                    jdb jdbVar = ((idb) obj).d;
                    if (jdbVar != null) {
                        jdbVar.a();
                    }
                    break;
                }
                break;
        }
    }

    @Override // defpackage.r34, defpackage.jdb
    public void b() {
        switch (this.m) {
            case 0:
                this.n = true;
                break;
        }
    }

    @Override // defpackage.jdb
    public final void c() {
        int i2 = this.m;
        Object obj = this.p;
        switch (i2) {
            case 0:
                if (!this.n) {
                    ((l) obj).a.setVisibility(this.o);
                }
                break;
            default:
                int i3 = this.o + 1;
                this.o = i3;
                idb idbVar = (idb) obj;
                if (i3 == idbVar.a.size()) {
                    jdb jdbVar = idbVar.d;
                    if (jdbVar != null) {
                        jdbVar.c();
                    }
                    this.o = 0;
                    this.n = false;
                    idbVar.e = false;
                }
                break;
        }
    }

    public ffa(l lVar, int i2) {
        this.m = 0;
        this.p = lVar;
        this.o = i2;
        this.n = false;
    }
}
