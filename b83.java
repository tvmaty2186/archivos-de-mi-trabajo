package defpackage;

import android.widget.EditText;
import androidx.appcompat.widget.SwitchCompat;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b83 extends k73 {
    public final /* synthetic */ int a = 0;
    public final WeakReference b;

    public b83(EditText editText) {
        this.b = new WeakReference(editText);
    }

    @Override // defpackage.k73
    public void a() {
        switch (this.a) {
            case 1:
                SwitchCompat switchCompat = (SwitchCompat) this.b.get();
                if (switchCompat != null) {
                    switchCompat.c();
                }
                break;
        }
    }

    @Override // defpackage.k73
    public final void b() {
        int i2 = this.a;
        WeakReference weakReference = this.b;
        switch (i2) {
            case 0:
                c83.a((EditText) weakReference.get(), 1);
                break;
            default:
                SwitchCompat switchCompat = (SwitchCompat) weakReference.get();
                if (switchCompat != null) {
                    switchCompat.c();
                }
                break;
        }
    }

    public b83(SwitchCompat switchCompat) {
        this.b = new WeakReference(switchCompat);
    }
}
