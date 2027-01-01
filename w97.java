package defpackage;

import com.newleaf.app.android.victor.database.NovelBookCacheEntity;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class w97 {
    public final NovelBookCacheEntity a;
    public final Integer b;
    public final Integer c;

    public /* synthetic */ w97(NovelBookCacheEntity novelBookCacheEntity, Integer num, Integer num2, int i2) {
        this((i2 & 1) != 0 ? null : novelBookCacheEntity, (i2 & 2) != 0 ? null : num, (i2 & 4) != 0 ? null : num2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w97)) {
            return false;
        }
        w97 w97Var = (w97) obj;
        return Intrinsics.b(this.a, w97Var.a) && Intrinsics.b(this.b, w97Var.b) && Intrinsics.b(this.c, w97Var.c);
    }

    public final int hashCode() {
        NovelBookCacheEntity novelBookCacheEntity = this.a;
        int iHashCode = (novelBookCacheEntity == null ? 0 : novelBookCacheEntity.hashCode()) * 31;
        Integer num = this.b;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.c;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        NovelBookCacheEntity novelBookCacheEntity = this.a;
        return "ComicDisplayData(cacheData={" + (novelBookCacheEntity != null ? novelBookCacheEntity.chapterId : null) + ",curChapterIndex=" + (novelBookCacheEntity != null ? Integer.valueOf(novelBookCacheEntity.curChapterIndex) : null) + "} needScrollerIndex=" + this.b + ", needScrollerOffset=" + this.c + ")";
    }

    public w97(NovelBookCacheEntity novelBookCacheEntity, Integer num, Integer num2) {
        this.a = novelBookCacheEntity;
        this.b = num;
        this.c = num2;
    }
}
