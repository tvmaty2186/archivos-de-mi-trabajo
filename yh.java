package defpackage;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.app.AlertController$RecycleListView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class yh implements AdapterView.OnItemClickListener {
    public final /* synthetic */ AlertController$RecycleListView a;
    public final /* synthetic */ ci b;
    public final /* synthetic */ zh c;

    public yh(zh zhVar, AlertController$RecycleListView alertController$RecycleListView, ci ciVar) {
        this.c = zhVar;
        this.a = alertController$RecycleListView;
        this.b = ciVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
        zh zhVar = this.c;
        boolean[] zArr = zhVar.r;
        AlertController$RecycleListView alertController$RecycleListView = this.a;
        if (zArr != null) {
            zArr[i2] = alertController$RecycleListView.isItemChecked(i2);
        }
        zhVar.v.onClick(this.b.b, i2, alertController$RecycleListView.isItemChecked(i2));
    }
}
