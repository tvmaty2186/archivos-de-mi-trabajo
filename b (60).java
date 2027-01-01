package io.bidmachine.analytics.internal.v;

import defpackage.dd1;
import defpackage.e05;
import defpackage.jg8;
import defpackage.ti1;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b {
    public static final b a = new b();
    private static final Lazy b = kotlin.a.b(C0461b.a);
    private static final Lazy c = kotlin.a.b(c.a);
    private static final Lazy d = kotlin.a.b(d.a);
    private static final Lazy e = kotlin.a.b(a.a);

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a extends Lambda implements Function0 {
        public static final a a = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("YXV0b1JlbmV3aW5n");
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.v.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C0461b extends Lambda implements Function0 {
        public static final C0461b a = new C0461b();

        public C0461b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("cHJvZHVjdElk");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class c extends Lambda implements Function0 {
        public static final c a = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("cHVyY2hhc2VUaW1l");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class d extends Lambda implements Function0 {
        public static final d a = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return io.bidmachine.analytics.internal.I.g.a("cXVhbnRpdHk=");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class e implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return ti1.b(((io.bidmachine.analytics.internal.v.a) obj2).a(), ((io.bidmachine.analytics.internal.v.a) obj).a());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class f extends Lambda implements Function2 {
        public static final f a = new f();

        public f() {
            super(2);
        }

        public final List a(JSONObject jSONObject, boolean z) {
            return b.a.a(jSONObject, z);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((JSONObject) obj, ((Boolean) obj2).booleanValue());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class g extends Lambda implements Function2 {
        public static final g a = new g();

        public g() {
            super(2);
        }

        public final List a(JSONObject jSONObject, boolean z) {
            return b.a.b(jSONObject, z);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((JSONObject) obj, ((Boolean) obj2).booleanValue());
        }
    }

    private b() {
    }

    private final List a(io.bidmachine.analytics.internal.u.a.C0455a c0455a, Function2 function2) {
        List list;
        JSONObject jSONObject;
        List list2;
        List listA = c0455a.a();
        ArrayList arrayList = new ArrayList();
        Iterator it = listA.iterator();
        while (true) {
            JSONObject jSONObject2 = null;
            if (!it.hasNext()) {
                break;
            }
            try {
                jSONObject2 = new JSONObject((String) it.next());
            } catch (Throwable unused) {
            }
            if (jSONObject2 != null) {
                arrayList.add(jSONObject2);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            try {
                list2 = (List) function2.invoke((JSONObject) obj, Boolean.TRUE);
            } catch (Throwable unused2) {
                list2 = null;
            }
            if (list2 != null) {
                arrayList2.add(list2);
            }
        }
        List listC = c0455a.c();
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = listC.iterator();
        while (it2.hasNext()) {
            try {
                jSONObject = new JSONObject((String) it2.next());
            } catch (Throwable unused3) {
                jSONObject = null;
            }
            if (jSONObject != null) {
                arrayList3.add(jSONObject);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        while (i2 < size2) {
            Object obj2 = arrayList3.get(i2);
            i2++;
            try {
                list = (List) function2.invoke((JSONObject) obj2, Boolean.FALSE);
            } catch (Throwable unused4) {
                list = null;
            }
            if (list != null) {
                arrayList4.add(list);
            }
        }
        return CollectionsKt.b0(dd1.p(arrayList4), dd1.p(arrayList2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List b(JSONObject jSONObject, boolean z) throws JSONException {
        String string = jSONObject.getString(b());
        Date date = new Date(jSONObject.getLong(c()));
        int iOptInt = jSONObject.optInt(d(), 1);
        io.bidmachine.analytics.internal.v.a aVar = new io.bidmachine.analytics.internal.v.a(string, jSONObject.optBoolean(a(), false) ? io.bidmachine.analytics.internal.v.a.EnumC0460a.SUBS_AUTO_RENEWABLE : io.bidmachine.analytics.internal.v.a.EnumC0460a.SUBS_NON_AUTO_RENEWABLE, date, z);
        IntRange intRangeJ = jg8.j(0, iOptInt);
        ArrayList arrayList = new ArrayList(dd1.o(intRangeJ, 10));
        e05 it = intRangeJ.iterator();
        while (it.c) {
            it.nextInt();
            arrayList.add(io.bidmachine.analytics.internal.v.a.a(aVar, null, null, null, false, 15, null));
        }
        return arrayList;
    }

    public final String c() {
        return (String) c.getValue();
    }

    public final String d() {
        return (String) d.getValue();
    }

    public final String b() {
        return (String) b.getValue();
    }

    private final List b(io.bidmachine.analytics.internal.u.a.C0455a c0455a) {
        return a(c0455a, g.a);
    }

    public final String a() {
        return (String) e.getValue();
    }

    public final List a(io.bidmachine.analytics.internal.u.a aVar) {
        return CollectionsKt.i0(CollectionsKt.b0(a(aVar.c()), b(aVar.e())), new e());
    }

    private final List a(io.bidmachine.analytics.internal.u.a.C0455a c0455a) {
        return a(c0455a, f.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List a(JSONObject jSONObject, boolean z) throws JSONException {
        String string = jSONObject.getString(b());
        Date date = new Date(jSONObject.getLong(c()));
        int iOptInt = jSONObject.optInt(d(), 1);
        io.bidmachine.analytics.internal.v.a aVar = new io.bidmachine.analytics.internal.v.a(string, io.bidmachine.analytics.internal.v.a.EnumC0460a.INAPP_CONSUMABLE, date, z);
        IntRange intRangeJ = jg8.j(0, iOptInt);
        ArrayList arrayList = new ArrayList(dd1.o(intRangeJ, 10));
        e05 it = intRangeJ.iterator();
        while (it.c) {
            it.nextInt();
            arrayList.add(io.bidmachine.analytics.internal.v.a.a(aVar, null, null, null, false, 15, null));
        }
        return arrayList;
    }
}
