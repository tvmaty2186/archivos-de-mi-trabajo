package io.ktor.http;

import defpackage.dd1;
import io.ktor.util.StringValuesBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UrlDecodedParametersBuilderKt {
    public static final Parameters a(StringValuesBuilder stringValuesBuilder) {
        stringValuesBuilder.getClass();
        ParametersBuilderImpl parametersBuilderImplA = ParametersKt.a();
        for (String str : stringValuesBuilder.names()) {
            List listA = stringValuesBuilder.a(str);
            if (listA == null) {
                listA = EmptyList.INSTANCE;
            }
            String strD = CodecsKt.d(0, 0, 15, str);
            List list = listA;
            ArrayList arrayList = new ArrayList(dd1.o(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(CodecsKt.d(0, 0, 11, (String) it.next()));
            }
            parametersBuilderImplA.c(arrayList, strD);
        }
        return parametersBuilderImplA.k();
    }
}
