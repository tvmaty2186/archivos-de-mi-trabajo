package defpackage;

import android.graphics.Color;
import com.crazymaple.reelshort.novel.manager.ThemeColor;
import com.newleaf.app.android.victor.util.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class nba {
    public static List b;
    public static final List a = cd1.i(new ThemeColor(0, "#1A1A1A", "#E0E0E0", false, 0), new ThemeColor(1, "#E0E0E0", "#141414", false, 1), new ThemeColor(2, "#FBF4EC", "#3F2C26", false, 1), new ThemeColor(3, "#EEFFEE", "#1B371B", false, 1), new ThemeColor(4, "#F0F7FF", "#112F4D", false, 1));
    public static final List c = cd1.i(14, 16, 18, 20, 22, 24, 26);

    public static List a() {
        List list = b;
        if (list != null) {
            return list;
        }
        Intrinsics.h("boardThemeList");
        throw null;
    }

    public static int b() {
        Object next;
        Iterator it = a().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((ThemeColor) next).getId() != e());
        ThemeColor themeColor = (ThemeColor) next;
        if (themeColor == null) {
            themeColor = (ThemeColor) CollectionsKt.P(a());
        }
        return Color.parseColor(themeColor.getText_color());
    }

    public static int c() {
        g58 g58Var = g.b;
        if (g58Var != null) {
            return g58Var.b(20, "novel_text_size").intValue();
        }
        Intrinsics.h("preferences");
        throw null;
    }

    public static ThemeColor d() {
        Object next;
        Iterator it = a().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((ThemeColor) next).getId() != e());
        ThemeColor themeColor = (ThemeColor) next;
        return themeColor == null ? (ThemeColor) CollectionsKt.P(a()) : themeColor;
    }

    public static int e() {
        g58 g58Var = g.b;
        if (g58Var != null) {
            return g58Var.b(0, "novel_theme_id").intValue();
        }
        Intrinsics.h("preferences");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void f() {
        g58 g58Var = g.b;
        if (g58Var == null) {
            Intrinsics.h("preferences");
            throw null;
        }
        String strF = g58Var.f("novel_config_theme_id", "");
        int length = strF.length();
        List list = a;
        if (length != 0) {
            try {
                ArrayList arrayListK = cd1.k(list.get(0));
                Object objFromJson = qc4.a.fromJson(strF, (Class<Object>) ThemeColor[].class);
                objFromJson.getClass();
                arrayListK.addAll(oz.N((Object[]) objFromJson));
                list = arrayListK;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        list.getClass();
        b = list;
    }

    public static void g(int i2) {
        g58 g58Var = g.b;
        if (g58Var != null) {
            g58Var.h(i2, "novel_light_value");
        } else {
            Intrinsics.h("preferences");
            throw null;
        }
    }
}
