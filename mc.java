package defpackage;

import io.bidmachine.rendering.model.AdElementType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class mc {
    public final AdElementType a;
    public final gb6 b;
    public final String c;
    public final String d;
    public final p53 e;
    public final jx f;
    public final Map g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f3631h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final os0 f3632i;
    public final f93 j;
    public final List k;
    public final boolean l;
    public final String m;

    public mc(AdElementType adElementType, String str, gb6 gb6Var, String str2, String str3, p53 p53Var, jx jxVar, Map map, ArrayList arrayList, os0 os0Var, f93 f93Var, ArrayList arrayList2, boolean z) {
        adElementType.getClass();
        str.getClass();
        map.getClass();
        this.a = adElementType;
        this.b = gb6Var;
        this.c = str2;
        this.d = str3;
        this.e = p53Var;
        this.f = jxVar;
        this.g = map;
        this.f3631h = arrayList;
        this.f3632i = os0Var;
        this.j = f93Var;
        this.k = arrayList2;
        this.l = z;
        Locale locale = Locale.ENGLISH;
        this.m = yz0.j(locale, str, locale);
    }

    public /* synthetic */ mc(AdElementType adElementType, String str, gb6 gb6Var, p53 p53Var, jx jxVar, int i2) {
        this(adElementType, str, (i2 & 4) != 0 ? null : gb6Var, (i2 & 8) == 0 ? "close" : null, null, p53Var, jxVar, new HashMap(), null, null, null, null, true);
    }
}
