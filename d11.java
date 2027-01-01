package defpackage;

import android.util.LruCache;
import com.crazymaple.reelshort.common.catalogmanager.a;
import com.crazymaple.reelshort.common.catalogmanager.b;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class d11 {
    public static final LruCache a = new LruCache(2);
    public static final LruCache b = new LruCache(2);

    public static void a() {
        LruCache lruCache = b;
        LruCache lruCache2 = a;
        try {
            Map mapSnapshot = lruCache2.snapshot();
            mapSnapshot.getClass();
            Iterator it = mapSnapshot.entrySet().iterator();
            while (it.hasNext()) {
                ((b) ((Map.Entry) it.next()).getValue()).C();
            }
            Map mapSnapshot2 = lruCache.snapshot();
            mapSnapshot2.getClass();
            Iterator it2 = mapSnapshot2.entrySet().iterator();
            while (it2.hasNext()) {
                ((a) ((Map.Entry) it2.next()).getValue()).E();
            }
            lruCache2.evictAll();
            lruCache.evictAll();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void b(String str) {
        str.getClass();
        try {
            a aVar = (a) b.remove(str);
            if (aVar != null) {
                aVar.E();
            }
            rv.S("CatalogManager", "clearComicManager bookId=".concat(str));
        } catch (Exception e) {
            e.printStackTrace();
            rv.S("CatalogManager", "clearComicManager error=" + e);
        }
    }

    public static void c(String str) {
        str.getClass();
        try {
            b bVar = (b) a.remove(str);
            if (bVar != null) {
                bVar.C();
            }
            rv.S("CatalogManager", "clearNovelManager bookId=".concat(str));
        } catch (Exception e) {
            e.printStackTrace();
            rv.S("CatalogManager", "clearNovelManager error=" + e);
        }
    }

    public static a d(String str) {
        str.getClass();
        LruCache lruCache = b;
        if (((a) lruCache.get(str)) == null) {
            lruCache.put(str, new a(str));
        }
        Object obj = lruCache.get(str);
        obj.getClass();
        return (a) obj;
    }

    public static b e(String str) {
        str.getClass();
        LruCache lruCache = a;
        if (((b) lruCache.get(str)) == null) {
            lruCache.put(str, new b(str));
        }
        Object obj = lruCache.get(str);
        obj.getClass();
        return (b) obj;
    }
}
