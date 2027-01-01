package com.crazymaple.eventtracking.internal.db;

import defpackage.c3a;
import defpackage.cd1;
import defpackage.l8c;
import defpackage.s2a;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Ls2a;", "database", "", "invoke", "(Ls2a;)Ljava/lang/Integer;", "<anonymous>"}, k = 3, mv = {1, 9, 0})
final class DynamicRoomEventStore$executeForChangedRows$1 extends Lambda implements Function1<s2a, Integer> {
    final /* synthetic */ List<Long> $ids;
    final /* synthetic */ String $sql;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicRoomEventStore$executeForChangedRows$1(String str, List<Long> list) {
        super(1);
        this.$sql = str;
        this.$ids = list;
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final Integer invoke(@NotNull s2a s2aVar) throws IOException {
        s2aVar.getClass();
        c3a c3aVarK0 = s2aVar.k0(this.$sql);
        try {
            int i2 = 0;
            for (Object obj : this.$ids) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    cd1.n();
                    throw null;
                }
                c3aVarK0.e(i3, ((Number) obj).longValue());
                i2 = i3;
            }
            Integer numValueOf = Integer.valueOf(c3aVarK0.x());
            c3aVarK0.close();
            return numValueOf;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                l8c.b(c3aVarK0, th);
                throw th2;
            }
        }
    }
}
