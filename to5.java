package defpackage;

import android.text.Layout;
import java.util.ArrayList;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class to5 {
    public final Layout a;
    public final ArrayList b;

    public to5(Layout layout) {
        layout.getClass();
        this.a = layout;
        ArrayList arrayList = new ArrayList();
        int length = 0;
        do {
            CharSequence text = this.a.getText();
            text.getClass();
            int iS = StringsKt.S(text, '\n', length, 4);
            length = iS < 0 ? this.a.getText().length() : iS + 1;
            arrayList.add(Integer.valueOf(length));
        } while (length < this.a.getText().length());
        this.b = arrayList;
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList2.add(null);
        }
        boolean[] zArr = new boolean[this.b.size()];
        this.b.size();
    }

    public final float a(int i2, boolean z) {
        Layout layout = this.a;
        return z ? layout.getPrimaryHorizontal(i2) : layout.getSecondaryHorizontal(i2);
    }
}
