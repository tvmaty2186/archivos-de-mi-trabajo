package defpackage;

import android.graphics.Matrix;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class yr implements jc4 {
    public final ArrayList a;

    public yr(int i2) {
        switch (i2) {
            case 2:
                this.a = new ArrayList();
                break;
            case 3:
                this.a = new ArrayList();
                break;
            default:
                this.a = new ArrayList();
                break;
        }
    }

    @Override // defpackage.jc4
    public String a(Object obj) {
        return (String) obj;
    }

    @Override // defpackage.jc4
    public Iterator b() {
        return this.a.iterator();
    }

    public void c(Path path) {
        ArrayList arrayList = this.a;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            vka vkaVar = (vka) arrayList.get(size);
            Matrix matrix = tya.a;
            if (vkaVar != null && !vkaVar.a) {
                tya.a(path, vkaVar.d.m() / 100.0f, vkaVar.e.m() / 100.0f, vkaVar.f.m() / 360.0f);
            }
        }
    }

    public yr(ArrayList arrayList) {
        this.a = arrayList;
    }
}
