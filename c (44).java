package io.bidmachine.analytics.internal.p009h;

import io.bidmachine.analytics.ReaderConfig;
import io.bidmachine.analytics.internal.p008g.h;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public interface c {
    void a(List list);

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a {
        private final ReaderConfig.Rule a;
        private final String b;
        private final h c;

        public /* synthetic */ a(ReaderConfig.Rule rule, String str, h hVar, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(rule, (i2 & 2) != 0 ? null : str, (i2 & 4) != 0 ? null : hVar);
        }

        public final String a() {
            return this.b;
        }

        public final h b() {
            return this.c;
        }

        public final ReaderConfig.Rule c() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.b(this.a, aVar.a) && Intrinsics.b(this.b, aVar.b) && Intrinsics.b(this.c, aVar.c);
        }

        public int hashCode() {
            int iHashCode = this.a.hashCode() * 31;
            String str = this.b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            h hVar = this.c;
            return iHashCode2 + (hVar != null ? hVar.hashCode() : 0);
        }

        public String toString() {
            return "Data(rule=" + this.a + ", dataHash=" + this.b + ", error=" + this.c + ')';
        }

        public a(ReaderConfig.Rule rule, String str, h hVar) {
            this.a = rule;
            this.b = str;
            this.c = hVar;
        }
    }
}
