package defpackage;

import com.newleaf.app.android.victor.library.fragment.NewMyListSavedFragment;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class p14 extends ip8 {
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;

    public /* synthetic */ p14(Object obj, int i2) {
        this.b = i2;
        this.c = obj;
    }

    @Override // defpackage.ip8
    public final void onChanged() {
        int i2 = this.b;
        Object obj = this.c;
        switch (i2) {
            case 0:
                ((e36) obj).k(true);
                break;
            default:
                NewMyListSavedFragment.v((NewMyListSavedFragment) obj);
                break;
        }
    }

    @Override // defpackage.ip8
    public void onItemRangeChanged(int i2, int i3, Object obj) {
        switch (this.b) {
            case 0:
                onChanged();
                break;
            default:
                super.onItemRangeChanged(i2, i3, obj);
                break;
        }
    }

    @Override // defpackage.ip8
    public final void onItemRangeInserted(int i2, int i3) {
        switch (this.b) {
            case 0:
                onChanged();
                break;
            default:
                NewMyListSavedFragment.v((NewMyListSavedFragment) this.c);
                break;
        }
    }

    @Override // defpackage.ip8
    public final void onItemRangeMoved(int i2, int i3, int i4) {
        switch (this.b) {
            case 0:
                onChanged();
                break;
            default:
                NewMyListSavedFragment.v((NewMyListSavedFragment) this.c);
                break;
        }
    }

    @Override // defpackage.ip8
    public final void onItemRangeRemoved(int i2, int i3) {
        switch (this.b) {
            case 0:
                onChanged();
                break;
            default:
                NewMyListSavedFragment.v((NewMyListSavedFragment) this.c);
                break;
        }
    }

    @Override // defpackage.ip8
    public void onItemRangeChanged(int i2, int i3) {
        switch (this.b) {
            case 0:
                onChanged();
                break;
        }
    }
}
