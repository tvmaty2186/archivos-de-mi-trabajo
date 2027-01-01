package defpackage;

import android.util.Patterns;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.mvvm.a;
import java.util.LinkedHashMap;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class fu8 extends a {
    public final cp3 g = new cp3(1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final mr6 f2800h = new mr6();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final mr6 f2801i;
    public final mr6 j;
    public final mr6 k;
    public final cp3 l;
    public final ObservableArrayList m;
    public boolean n;
    public int o;
    public String p;
    public String q;
    public String r;
    public String s;
    public String t;

    public fu8() {
        Boolean bool = Boolean.FALSE;
        this.f2801i = new mr6(bool);
        this.j = new mr6(bool);
        this.k = new mr6();
        this.l = new cp3(1);
        this.m = new ObservableArrayList();
        this.p = "";
        this.q = "";
        this.r = "";
        this.s = "";
        this.t = "";
    }

    public static void k(Integer num, String str, String str2) {
        String string = StringsKt.x0(str2).toString();
        LinkedHashMap linkedHashMapN = v10.n("_action", str, "_scene_name", "main_scene");
        linkedHashMapN.put("_page_name", "general_report");
        linkedHashMapN.put("report_type", "watch_list");
        Object obj = num;
        if (num == null) {
            obj = "";
        }
        linkedHashMapN.put("report_reasons", obj);
        linkedHashMapN.put("watch_list_id", string);
        lt8.a.I("m_custom_event", "general_report_click", linkedHashMapN);
    }

    public final boolean j() {
        String string = StringsKt.x0(this.s).toString();
        if (string.length() > 0) {
            if (!((string == null || string.length() == 0) ? false : Patterns.EMAIL_ADDRESS.matcher(string).matches())) {
                return true;
            }
        }
        return false;
    }

    public final void l(yt8 yt8Var) {
        yt8Var.getClass();
        if (yt8Var.b()) {
            return;
        }
        ObservableArrayList observableArrayList = this.m;
        int size = observableArrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i2 = -1;
                break;
            }
            T t = observableArrayList.get(i3);
            i3++;
            if (((yt8) t).b()) {
                break;
            } else {
                i2++;
            }
        }
        int size2 = observableArrayList.size();
        int i4 = 0;
        while (i4 < size2) {
            T t2 = observableArrayList.get(i4);
            i4++;
            yt8 yt8Var2 = (yt8) t2;
            yt8Var2.a(yt8Var2 == yt8Var);
        }
        this.g.setValue(new au8(i2, observableArrayList.indexOf(yt8Var), yt8Var instanceof ot8));
        m();
    }

    public final void m() {
        Object obj;
        ObservableArrayList observableArrayList = this.m;
        int size = observableArrayList.size();
        boolean z = false;
        int i2 = 0;
        do {
            if (i2 >= size) {
                obj = null;
                break;
            } else {
                obj = observableArrayList.get(i2);
                i2++;
            }
        } while (!((yt8) obj).b());
        yt8 yt8Var = (yt8) obj;
        boolean z2 = ((yt8Var instanceof ot8) && StringsKt.V(this.t)) ? false : true;
        if (!this.n && yt8Var != null && z2 && !j()) {
            z = true;
        }
        this.f2801i.setValue(Boolean.valueOf(z));
    }
}
