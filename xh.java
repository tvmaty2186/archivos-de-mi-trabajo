package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class xh implements AdapterView.OnItemClickListener {
    public final /* synthetic */ ci a;
    public final /* synthetic */ zh b;

    public xh(zh zhVar, ci ciVar) {
        this.b = zhVar;
        this.a = ciVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
        zh zhVar = this.b;
        DialogInterface.OnClickListener onClickListener = zhVar.p;
        ci ciVar = this.a;
        onClickListener.onClick(ciVar.b, i2);
        if (zhVar.t) {
            return;
        }
        ciVar.b.dismiss();
    }
}
