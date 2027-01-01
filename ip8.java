package defpackage;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ip8 {
    public abstract void onChanged();

    public void onItemRangeChanged(int i2, int i3, @Nullable Object obj) {
        onItemRangeChanged(i2, i3);
    }

    public abstract void onItemRangeInserted(int i2, int i3);

    public abstract void onItemRangeMoved(int i2, int i3, int i4);

    public abstract void onItemRangeRemoved(int i2, int i3);

    public void onItemRangeChanged(int i2, int i3) {
    }

    public void onStateRestorationPolicyChanged() {
    }
}
