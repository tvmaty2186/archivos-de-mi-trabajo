package com.newleaf.app.android.victor.notice;

import com.newleaf.app.android.victor.database.NoticeSubscribeEntity;
import defpackage.xt6;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public static final Lazy d = kotlin.a.a(LazyThreadSafetyMode.SYNCHRONIZED, new xt6(24));
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();

    public final synchronized void a(NoticeSubscribeEntity noticeSubscribeEntity) {
        String bookId = noticeSubscribeEntity.getBookId();
        if (bookId == null) {
            return;
        }
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.a(new NoticeDataCacheHelper$syncSubscribeStatus$1(noticeSubscribeEntity, null));
        this.a.put(bookId, noticeSubscribeEntity);
    }

    public final synchronized void b() {
        this.a.clear();
        this.b.clear();
        this.c.clear();
    }

    public final synchronized NoticeSubscribeEntity c(String str) {
        str.getClass();
        return (NoticeSubscribeEntity) this.a.get(str);
    }
}
