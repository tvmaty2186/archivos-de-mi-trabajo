package defpackage;

import android.database.DataSetObserver;
import androidx.appcompat.widget.ListPopupWindow;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class mx1 extends DataSetObserver {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mx1(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                h2a h2aVar = (h2a) obj;
                h2aVar.a = true;
                h2aVar.notifyDataSetChanged();
                break;
            case 1:
                ListPopupWindow listPopupWindow = (ListPopupWindow) obj;
                if (listPopupWindow.z.isShowing()) {
                    listPopupWindow.show();
                }
                break;
            default:
                ((TabLayout) obj).j();
                break;
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                h2a h2aVar = (h2a) obj;
                h2aVar.a = false;
                h2aVar.notifyDataSetInvalidated();
                break;
            case 1:
                ((ListPopupWindow) obj).dismiss();
                break;
            default:
                ((TabLayout) obj).j();
                break;
        }
    }
}
