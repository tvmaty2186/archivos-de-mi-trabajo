package defpackage;

import io.bidmachine.rendering.model.EventType;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class yc3 {
    public final EventType a;
    public final String b;
    public final List c;
    public final String d;

    public yc3(EventType eventType, String str, String str2, List list) {
        eventType.getClass();
        str.getClass();
        list.getClass();
        this.a = eventType;
        this.b = str2;
        this.c = list;
        Locale locale = Locale.ENGLISH;
        this.d = yz0.j(locale, str, locale);
    }
}
