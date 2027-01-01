package defpackage;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.mvvm.a;
import com.newleaf.app.android.victor.bean.SkuDetail;
import com.newleaf.app.android.victor.bean.StoreSkuInfo;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.profile.store.EnterStoreBookData;
import java.util.ArrayList;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class zx9 extends a {
    public boolean D;
    public StoreSkuInfo j;
    public EnterStoreBookData m;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;
    public final ObservableArrayList g = new ObservableArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mr6 f4783h = new mr6();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mr6 f4784i = new mr6();
    public String k = "";
    public String l = "main_scene_shop";
    public int n = 1;
    public String o = "";
    public String p = "";
    public String q = "";
    public String r = "";
    public String s = "";
    public int t = -1;
    public int y = -1;
    public String z = "others";
    public final mr6 A = new mr6();
    public final mr6 B = new mr6();
    public final ArrayList C = new ArrayList();
    public final Lazy E = kotlin.a.b(new pr9(this, 1));

    /* JADX WARN: Multi-variable type inference failed */
    public final void j(SkuDetail skuDetail) {
        skuDetail.getClass();
        try {
            ObservableArrayList observableArrayList = this.g;
            int size = observableArrayList.size();
            int i2 = 0;
            while (i2 < size) {
                T t = observableArrayList.get(i2);
                i2++;
                if (t instanceof SkuDetail) {
                    ((SkuDetail) t).getItemSelectLiveData().setValue(Boolean.valueOf(t.equals(skuDetail)));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void k(boolean z) {
        if (z) {
            this.f4783h.setValue(UIStatus.STATE_SHOW_LOADING);
        }
        p pVar = p.a;
        gf8.f2860i.b(!p.r() ? 1 : 0, (yx9) this.E.getValue());
    }
}
