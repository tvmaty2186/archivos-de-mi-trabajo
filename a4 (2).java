package io.adjoe.core.net;

import defpackage.cd1;
import j$.util.DesugarTimeZone;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class a4 {
    public static final List a = cd1.i("0001-01", "0000-00", "0000-01");

    public static final String a(Date date) {
        if (date != null) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
            String str = simpleDateFormat.format(date);
            Iterator it = a.iterator();
            while (it.hasNext()) {
                if (StringsKt.M(str, (String) it.next(), false)) {
                }
            }
            return str;
        }
        return null;
    }
}
