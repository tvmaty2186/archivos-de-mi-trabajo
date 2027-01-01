package defpackage;

import com.facebook.appevents.codeless.internal.EventBinding$ActionType;
import com.facebook.appevents.codeless.internal.EventBinding$MappingMethod;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class xb3 {
    public final String a;
    public final ArrayList b;
    public final ArrayList c;
    public final String d;

    public xb3(String str, EventBinding$MappingMethod eventBinding$MappingMethod, EventBinding$ActionType eventBinding$ActionType, String str2, ArrayList arrayList, ArrayList arrayList2, String str3, String str4, String str5) {
        str.getClass();
        eventBinding$MappingMethod.getClass();
        eventBinding$ActionType.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        this.a = str;
        this.b = arrayList;
        this.c = arrayList2;
        this.d = str5;
    }

    public final String a() {
        return this.d;
    }

    public final List b() {
        List listUnmodifiableList = Collections.unmodifiableList(this.c);
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    public final List c() {
        List listUnmodifiableList = Collections.unmodifiableList(this.b);
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }
}
