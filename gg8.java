package defpackage;

import com.google.common.collect.Range;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public interface gg8 {
    Set asRanges();

    gg8 complement();

    boolean encloses(Range range);

    boolean isEmpty();

    void removeAll(gg8 gg8Var);
}
