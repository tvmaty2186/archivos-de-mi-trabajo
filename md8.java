package defpackage;

import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.a;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class md8 {
    public final PvPage a;
    public final int b;
    public final String c;
    public final jd8 d;
    public final ArrayList e;
    public final Lazy f;

    public md8(PvPage pvPage, int i2, String str, jd8 jd8Var) {
        pvPage.getClass();
        this.a = pvPage;
        this.b = i2;
        this.c = str;
        this.d = jd8Var;
        this.e = new ArrayList();
        this.f = a.b(new u58(this, 7));
    }

    public final void a(boolean z) {
        jd8 jd8Var = this.d;
        jd8Var.b = null;
        HashMap map = jd8Var.a;
        if (map.isEmpty()) {
            return;
        }
        map.getClass();
        List listN = kotlin.sequences.a.n(kotlin.sequences.a.j(new qn3(new qn3(CollectionsKt.F(map.entrySet()), true, new gd7(26)), true, new yr1(z, 3)), new gd7(27)));
        if (listN.isEmpty()) {
            return;
        }
        c cVar = lt8.a;
        PvPage pvPage = this.a;
        String sceneName = pvPage.getSceneName();
        String pageName = pvPage.getPageName();
        cVar.getClass();
        sceneName.getClass();
        pageName.getClass();
        LinkedHashMap linkedHashMapN = v10.n("_scene_name", sceneName, "_page_name", pageName);
        linkedHashMapN.put("_item_type", "cover");
        linkedHashMapN.put("item_list", listN);
        cVar.I("m_item_pv", "", linkedHashMapN);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof md8)) {
            return false;
        }
        md8 md8Var = (md8) obj;
        return this.a == md8Var.a && this.b == md8Var.b && this.c.equals(md8Var.c) && this.d.equals(md8Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + y02.d(ij6.d(this.b, this.a.hashCode() * 31, 31), 31, this.c);
    }

    public final String toString() {
        return "PvData(page=" + this.a + ", channelId=" + this.b + ", sonChannelId=" + this.c + ", cache=" + this.d + ")";
    }
}
