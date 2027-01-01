package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class cp3 extends mr6 {
    public final /* synthetic */ int a;
    public Serializable b;

    public cp3(int i2) {
        this.a = i2;
        switch (i2) {
            case 1:
                this.b = new AtomicBoolean(false);
                break;
        }
    }

    public void b() {
        ArrayList arrayList = (ArrayList) this.b;
        if (arrayList != null) {
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                removeObserver((jc7) obj);
            }
            ((ArrayList) this.b).clear();
        }
        this.b = null;
    }

    @Override // defpackage.vv5
    public void observe(ds5 ds5Var, jc7 jc7Var) {
        switch (this.a) {
            case 1:
                if (hasActiveObservers()) {
                    rv.S("SingleLiveEvent", "Multiple observers registered but only one will be notified of changes.");
                }
                super.observe(ds5Var, new ec(this, 2, jc7Var, false));
                break;
            default:
                super.observe(ds5Var, jc7Var);
                break;
        }
    }

    @Override // defpackage.vv5
    public void observeForever(jc7 jc7Var) {
        switch (this.a) {
            case 0:
                super.observeForever(jc7Var);
                if (((ArrayList) this.b) == null) {
                    this.b = new ArrayList();
                }
                ((ArrayList) this.b).add(jc7Var);
                break;
            default:
                super.observeForever(jc7Var);
                break;
        }
    }

    @Override // defpackage.mr6, defpackage.vv5
    public void setValue(Object obj) {
        switch (this.a) {
            case 1:
                ((AtomicBoolean) this.b).set(true);
                super.setValue(obj);
                break;
            default:
                super.setValue(obj);
                break;
        }
    }
}
