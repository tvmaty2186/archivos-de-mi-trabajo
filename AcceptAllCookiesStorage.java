package io.ktor.client.plugins.cookies;

import defpackage.dd1;
import defpackage.hd1;
import defpackage.j2b;
import defpackage.js1;
import defpackage.m55;
import defpackage.q;
import defpackage.rv;
import io.ktor.http.Cookie;
import io.ktor.http.Url;
import io.ktor.util.date.GMTDate;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.d;
import kotlinx.coroutines.sync.Mutex;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/client/plugins/cookies/AcceptAllCookiesStorage;", "Lio/ktor/client/plugins/cookies/CookiesStorage;", "CookieWithTimestamp", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AcceptAllCookiesStorage implements CookiesStorage {
    public final Function0 a;
    public final ArrayList b;
    public final kotlinx.coroutines.sync.a c;

    @NotNull
    private volatile /* synthetic */ long oldestCookie;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/client/plugins/cookies/AcceptAllCookiesStorage$CookieWithTimestamp;", "", "ktor-client-core"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CookieWithTimestamp {
        public final Cookie a;
        public final long b;

        public CookieWithTimestamp(Cookie cookie, long j) {
            cookie.getClass();
            this.a = cookie;
            this.b = j;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CookieWithTimestamp)) {
                return false;
            }
            CookieWithTimestamp cookieWithTimestamp = (CookieWithTimestamp) obj;
            return Intrinsics.b(this.a, cookieWithTimestamp.a) && this.b == cookieWithTimestamp.b;
        }

        public final int hashCode() {
            return Long.hashCode(this.b) + (this.a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("CookieWithTimestamp(cookie=");
            sb.append(this.a);
            sb.append(", createdAt=");
            return js1.j(sb, this.b, ')');
        }
    }

    public AcceptAllCookiesStorage(int i2) {
        this.a = new q(3);
        this.b = new ArrayList();
        this.oldestCookie = 0L;
        this.c = rv.a();
    }

    public static Long a(Cookie cookie, long j) {
        Integer maxAgeInt = cookie.getMaxAgeInt();
        if (maxAgeInt != null) {
            return Long.valueOf((((long) maxAgeInt.intValue()) * 1000) + j);
        }
        GMTDate expires = cookie.getExpires();
        if (expires != null) {
            return Long.valueOf(expires.f3307i);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // io.ktor.client.plugins.cookies.CookiesStorage
    public final Object D(Url url, Cookie cookie, ContinuationImpl continuationImpl) throws Throwable {
        AcceptAllCookiesStorage$addCookie$1 acceptAllCookiesStorage$addCookie$1;
        final Cookie cookie2;
        Mutex mutex;
        final Url url2;
        Mutex mutex2;
        long j;
        Cookie cookieCopy$default;
        if (continuationImpl instanceof AcceptAllCookiesStorage$addCookie$1) {
            acceptAllCookiesStorage$addCookie$1 = (AcceptAllCookiesStorage$addCookie$1) continuationImpl;
            int i2 = acceptAllCookiesStorage$addCookie$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                acceptAllCookiesStorage$addCookie$1.label = i2 - Integer.MIN_VALUE;
            } else {
                acceptAllCookiesStorage$addCookie$1 = new AcceptAllCookiesStorage$addCookie$1(this, continuationImpl);
            }
        } else {
            acceptAllCookiesStorage$addCookie$1 = new AcceptAllCookiesStorage$addCookie$1(this, continuationImpl);
        }
        Object obj = acceptAllCookiesStorage$addCookie$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = acceptAllCookiesStorage$addCookie$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            if (StringsKt.V(cookie.getName())) {
                return Unit.a;
            }
            kotlinx.coroutines.sync.a aVar = this.c;
            acceptAllCookiesStorage$addCookie$1.L$0 = url;
            cookie2 = cookie;
            acceptAllCookiesStorage$addCookie$1.L$1 = cookie2;
            acceptAllCookiesStorage$addCookie$1.L$2 = aVar;
            acceptAllCookiesStorage$addCookie$1.label = 1;
            if (aVar.a(acceptAllCookiesStorage$addCookie$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = aVar;
            url2 = url;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mutex = (Mutex) acceptAllCookiesStorage$addCookie$1.L$2;
            Cookie cookie3 = (Cookie) acceptAllCookiesStorage$addCookie$1.L$1;
            url2 = (Url) acceptAllCookiesStorage$addCookie$1.L$0;
            kotlin.b.b(obj);
            cookie2 = cookie3;
        }
        try {
            hd1.w(new Function1() { // from class: io.ktor.client.plugins.cookies.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    AcceptAllCookiesStorage.CookieWithTimestamp cookieWithTimestamp = (AcceptAllCookiesStorage.CookieWithTimestamp) obj2;
                    cookieWithTimestamp.getClass();
                    Cookie cookie4 = cookieWithTimestamp.a;
                    return Boolean.valueOf(Intrinsics.b(cookie4.getName(), cookie2.getName()) && CookiesStorageKt.a(cookie4, url2));
                }
            }, this.b);
            long jLongValue = ((Number) this.a.invoke()).longValue();
            ArrayList arrayList = this.b;
            cookie2.getClass();
            url2.getClass();
            String path = cookie2.getPath();
            if (path == null || !d.y(path, "/", false)) {
                String encodedPath = url2.getEncodedPath();
                mutex2 = mutex;
                j = jLongValue;
                try {
                    cookieCopy$default = Cookie.copy$default(cookie2, null, null, null, null, null, null, encodedPath, false, false, null, 959, null);
                } catch (Throwable th) {
                    th = th;
                    mutex2.b(null);
                    throw th;
                }
            } else {
                mutex2 = mutex;
                j = jLongValue;
                cookieCopy$default = cookie2;
            }
            String domain = cookieCopy$default.getDomain();
            if (domain == null || StringsKt.V(domain)) {
                cookieCopy$default = Cookie.copy$default(cookieCopy$default, null, null, null, null, null, url2.getHost(), null, false, false, null, 991, null);
            }
            arrayList.add(new CookieWithTimestamp(cookieCopy$default, j));
            Long lA = a(cookie2, j);
            if (lA != null) {
                long jLongValue2 = lA.longValue();
                if (this.oldestCookie > jLongValue2) {
                    this.oldestCookie = jLongValue2;
                }
                Unit unit = Unit.a;
            }
            mutex2.b(null);
            return Unit.a;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.ktor.client.plugins.cookies.CookiesStorage
    public final Object R(Url url, Continuation continuation) {
        AcceptAllCookiesStorage$get$1 acceptAllCookiesStorage$get$1;
        Mutex mutex;
        if (continuation instanceof AcceptAllCookiesStorage$get$1) {
            acceptAllCookiesStorage$get$1 = (AcceptAllCookiesStorage$get$1) continuation;
            int i2 = acceptAllCookiesStorage$get$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                acceptAllCookiesStorage$get$1.label = i2 - Integer.MIN_VALUE;
            } else {
                acceptAllCookiesStorage$get$1 = new AcceptAllCookiesStorage$get$1(this, continuation);
            }
        } else {
            acceptAllCookiesStorage$get$1 = new AcceptAllCookiesStorage$get$1(this, continuation);
        }
        Object obj = acceptAllCookiesStorage$get$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = acceptAllCookiesStorage$get$1.label;
        if (i3 == 0) {
            kotlin.b.b(obj);
            mutex = this.c;
            acceptAllCookiesStorage$get$1.L$0 = url;
            acceptAllCookiesStorage$get$1.L$1 = mutex;
            acceptAllCookiesStorage$get$1.label = 1;
            if (mutex.a(acceptAllCookiesStorage$get$1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Mutex mutex2 = (Mutex) acceptAllCookiesStorage$get$1.L$1;
            Url url2 = (Url) acceptAllCookiesStorage$get$1.L$0;
            kotlin.b.b(obj);
            mutex = mutex2;
            url = url2;
        }
        try {
            final long jLongValue = ((Number) this.a.invoke()).longValue();
            int i4 = 0;
            if (jLongValue >= this.oldestCookie) {
                hd1.w(new Function1(this) { // from class: io.ktor.client.plugins.cookies.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        AcceptAllCookiesStorage.CookieWithTimestamp cookieWithTimestamp = (AcceptAllCookiesStorage.CookieWithTimestamp) obj2;
                        cookieWithTimestamp.getClass();
                        Long lA = AcceptAllCookiesStorage.a(cookieWithTimestamp.a, cookieWithTimestamp.b);
                        return Boolean.valueOf(lA != null && lA.longValue() < jLongValue);
                    }
                }, this.b);
                ArrayList arrayList = this.b;
                int size = arrayList.size();
                long jMin = Long.MAX_VALUE;
                int i5 = 0;
                while (i5 < size) {
                    Object obj2 = arrayList.get(i5);
                    i5++;
                    CookieWithTimestamp cookieWithTimestamp = (CookieWithTimestamp) obj2;
                    Long lA = a(cookieWithTimestamp.a, cookieWithTimestamp.b);
                    if (lA != null) {
                        jMin = Math.min(jMin, lA.longValue());
                    }
                }
                this.oldestCookie = jMin;
            }
            ArrayList arrayList2 = this.b;
            ArrayList arrayList3 = new ArrayList();
            int size2 = arrayList2.size();
            int i6 = 0;
            while (i6 < size2) {
                Object obj3 = arrayList2.get(i6);
                i6++;
                if (CookiesStorageKt.a(((CookieWithTimestamp) obj3).a, url)) {
                    arrayList3.add(obj3);
                }
            }
            ArrayList arrayList4 = new ArrayList(dd1.o(arrayList3, 10));
            int size3 = arrayList3.size();
            while (i4 < size3) {
                Object obj4 = arrayList3.get(i4);
                i4++;
                arrayList4.add(((CookieWithTimestamp) obj4).a);
            }
            return arrayList4;
        } finally {
            mutex.b(null);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    public AcceptAllCookiesStorage() {
        this(0);
    }
}
