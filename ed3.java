package defpackage;

import io.bidmachine.rendering.model.ExecutionMode;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ed3 {
    public final ExecutionMode a;
    public final List b;
    public final List c;
    public final List d;
    public final List e;
    public final String f;

    public ed3(ExecutionMode executionMode, List list, List list2, List list3, List list4, String str) {
        executionMode.getClass();
        list.getClass();
        list2.getClass();
        list3.getClass();
        list4.getClass();
        str.getClass();
        this.a = executionMode;
        this.b = list;
        this.c = list2;
        this.d = list3;
        this.e = list4;
        this.f = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ed3(List list) {
        ExecutionMode executionMode = ExecutionMode.Parallel;
        EmptyList emptyList = EmptyList.INSTANCE;
        this(executionMode, emptyList, emptyList, list, emptyList, "");
    }
}
