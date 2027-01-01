package io.bidmachine.analytics.internal.I;

import android.database.sqlite.SQLiteDatabase;
import defpackage.dd1;
import defpackage.ij6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class a {

    /* JADX INFO: renamed from: io.bidmachine.analytics.internal.I.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class C0421a extends Lambda implements Function1 {
        public static final C0421a a = new C0421a();

        public C0421a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(Object obj) {
            return "?";
        }
    }

    public static final void a(List list, SQLiteDatabase sQLiteDatabase, int i2, Function1 function1) {
        if (list == null) {
            function1.invoke(null);
            return;
        }
        sQLiteDatabase.beginTransaction();
        try {
            ArrayList arrayListG = CollectionsKt.G(list, i2);
            int size = arrayListG.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayListG.get(i3);
                i3++;
                function1.invoke((List) obj);
            }
            sQLiteDatabase.setTransactionSuccessful();
        } finally {
            sQLiteDatabase.endTransaction();
        }
    }

    public static /* synthetic */ void a(List list, SQLiteDatabase sQLiteDatabase, int i2, Function1 function1, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i2 = 100;
        }
        a(list, sQLiteDatabase, i2, function1);
    }

    public static final String a(List list, String str) {
        if (list == null) {
            return null;
        }
        return ij6.i(')', CollectionsKt.U(list, ",", null, null, C0421a.a, 30), ij6.s(str, " ("));
    }

    public static final String[] a(List list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        return (String[]) arrayList.toArray(new String[0]);
    }
}
