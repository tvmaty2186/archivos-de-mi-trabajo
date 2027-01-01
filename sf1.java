package defpackage;

import com.newleaf.app.android.victor.database.ComicBookCacheEntity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class sf1 {
    public final ComicBookCacheEntity a;
    public final Integer b;
    public final Integer c;

    public /* synthetic */ sf1(ComicBookCacheEntity comicBookCacheEntity, Integer num, Integer num2, int i2) {
        this((i2 & 1) != 0 ? null : comicBookCacheEntity, (i2 & 2) != 0 ? null : num, (i2 & 4) != 0 ? null : num2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sf1)) {
            return false;
        }
        sf1 sf1Var = (sf1) obj;
        return Intrinsics.b(this.a, sf1Var.a) && Intrinsics.b(this.b, sf1Var.b) && Intrinsics.b(this.c, sf1Var.c);
    }

    public final int hashCode() {
        ComicBookCacheEntity comicBookCacheEntity = this.a;
        int iHashCode = (comicBookCacheEntity == null ? 0 : comicBookCacheEntity.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        ComicBookCacheEntity comicBookCacheEntity = this.a;
        return "ComicDisplayData(cacheData=" + (comicBookCacheEntity != null ? comicBookCacheEntity.curChapterId : null) + ", needScrollerIndex=" + this.b + ", needScrollerOffset=" + this.c + ")";
    }

    public sf1(ComicBookCacheEntity comicBookCacheEntity, Integer num, Integer num2) {
        this.a = comicBookCacheEntity;
        this.b = num;
        this.c = num2;
    }
}
