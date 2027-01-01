package com.mbridge.msdk.thrid.okhttp.internal.http2;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.mbsignalcommon.commonwebview.ToolBar;
import com.mbridge.msdk.thrid.okio.s;
import defpackage.ed6;
import defpackage.ho3;
import defpackage.kd4;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
final class d {
    static final c[] a;
    static final Map<com.mbridge.msdk.thrid.okio.f, Integer> b;

    static {
        c cVar = new c(c.f1512i, "");
        com.mbridge.msdk.thrid.okio.f fVar = c.f;
        c cVar2 = new c(fVar, "GET");
        c cVar3 = new c(fVar, "POST");
        com.mbridge.msdk.thrid.okio.f fVar2 = c.g;
        c cVar4 = new c(fVar2, "/");
        c cVar5 = new c(fVar2, "/index.html");
        com.mbridge.msdk.thrid.okio.f fVar3 = c.f1511h;
        c cVar6 = new c(fVar3, HttpHost.DEFAULT_SCHEME_NAME);
        c cVar7 = new c(fVar3, "https");
        com.mbridge.msdk.thrid.okio.f fVar4 = c.e;
        a = new c[]{cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, new c(fVar4, "200"), new c(fVar4, "204"), new c(fVar4, "206"), new c(fVar4, "304"), new c(fVar4, "400"), new c(fVar4, "404"), new c(fVar4, "500"), new c("accept-charset", ""), new c("accept-encoding", "gzip, deflate"), new c("accept-language", ""), new c("accept-ranges", ""), new c("accept", ""), new c("access-control-allow-origin", ""), new c("age", ""), new c("allow", ""), new c("authorization", ""), new c("cache-control", ""), new c("content-disposition", ""), new c("content-encoding", ""), new c("content-language", ""), new c("content-length", ""), new c("content-location", ""), new c("content-range", ""), new c("content-type", ""), new c("cookie", ""), new c("date", ""), new c(DownloadModel.ETAG, ""), new c("expect", ""), new c("expires", ""), new c("from", ""), new c("host", ""), new c("if-match", ""), new c("if-modified-since", ""), new c("if-none-match", ""), new c("if-range", ""), new c("if-unmodified-since", ""), new c("last-modified", ""), new c("link", ""), new c(RequestParameters.SUBRESOURCE_LOCATION, ""), new c("max-forwards", ""), new c("proxy-authenticate", ""), new c("proxy-authorization", ""), new c("range", ""), new c(RequestParameters.SUBRESOURCE_REFERER, ""), new c(ToolBar.REFRESH, ""), new c("retry-after", ""), new c("server", ""), new c("set-cookie", ""), new c("strict-transport-security", ""), new c("transfer-encoding", ""), new c("user-agent", ""), new c("vary", ""), new c("via", ""), new c("www-authenticate", "")};
        b = a();
    }

    private static Map<com.mbridge.msdk.thrid.okio.f, Integer> a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap(a.length);
        int i2 = 0;
        while (true) {
            c[] cVarArr = a;
            if (i2 >= cVarArr.length) {
                return Collections.unmodifiableMap(linkedHashMap);
            }
            if (!linkedHashMap.containsKey(cVarArr[i2].a)) {
                linkedHashMap.put(cVarArr[i2].a, Integer.valueOf(i2));
            }
            i2++;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class a {
        private final List<c> a;
        private final com.mbridge.msdk.thrid.okio.e b;
        private final int c;
        private int d;
        c[] e;
        int f;
        int g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f1513h;

        public a(int i2, int i3, s sVar) {
            this.a = new ArrayList();
            this.e = new c[8];
            this.f = 7;
            this.g = 0;
            this.f1513h = 0;
            this.c = i2;
            this.d = i3;
            this.b = com.mbridge.msdk.thrid.okio.l.a(sVar);
        }

        private void a(int i2, c cVar) {
            this.a.add(cVar);
            int i3 = cVar.c;
            if (i2 != -1) {
                i3 -= this.e[a(i2)].c;
            }
            int i4 = this.d;
            if (i3 > i4) {
                b();
                return;
            }
            int iB = b((this.f1513h + i3) - i4);
            if (i2 == -1) {
                int i5 = this.g + 1;
                c[] cVarArr = this.e;
                if (i5 > cVarArr.length) {
                    c[] cVarArr2 = new c[cVarArr.length * 2];
                    System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                    this.f = this.e.length - 1;
                    this.e = cVarArr2;
                }
                int i6 = this.f;
                this.f = i6 - 1;
                this.e[i6] = cVar;
                this.g++;
            } else {
                this.e[a(i2) + iB + i2] = cVar;
            }
            this.f1513h += i3;
        }

        private int b(int i2) {
            int i3;
            int i4 = 0;
            if (i2 > 0) {
                int length = this.e.length;
                while (true) {
                    length--;
                    i3 = this.f;
                    if (length < i3 || i2 <= 0) {
                        break;
                    }
                    int i5 = this.e[length].c;
                    i2 -= i5;
                    this.f1513h -= i5;
                    this.g--;
                    i4++;
                }
                c[] cVarArr = this.e;
                int i6 = i3 + 1;
                System.arraycopy(cVarArr, i6, cVarArr, i6 + i4, this.g);
                this.f += i4;
            }
            return i4;
        }

        private com.mbridge.msdk.thrid.okio.f c(int i2) throws IOException {
            if (d(i2)) {
                return d.a[i2].a;
            }
            int iA = a(i2 - d.a.length);
            if (iA >= 0) {
                c[] cVarArr = this.e;
                if (iA < cVarArr.length) {
                    return cVarArr[iA].a;
                }
            }
            kd4.e(i2 + 1, "Header index too large ");
            return null;
        }

        private boolean d(int i2) {
            return i2 >= 0 && i2 <= d.a.length - 1;
        }

        private void g() throws IOException {
            a(-1, new c(d.a(e()), e()));
        }

        private void h() throws IOException {
            this.a.add(new c(d.a(e()), e()));
        }

        public com.mbridge.msdk.thrid.okio.f e() throws IOException {
            int iD = d();
            boolean z = (iD & 128) == 128;
            int iA = a(iD, 127);
            return z ? com.mbridge.msdk.thrid.okio.f.a(k.b().a(this.b.c(iA))) : this.b.b(iA);
        }

        public void f() throws IOException {
            while (!this.b.f()) {
                byte b = this.b.readByte();
                int i2 = b & 255;
                if (i2 == 128) {
                    ho3.h("index == 0");
                    return;
                }
                if ((b & 128) == 128) {
                    e(a(i2, 127) - 1);
                } else if (i2 == 64) {
                    g();
                } else if ((b & 64) == 64) {
                    f(a(i2, 63) - 1);
                } else if ((b & 32) == 32) {
                    int iA = a(i2, 31);
                    this.d = iA;
                    if (iA < 0 || iA > this.c) {
                        kd4.e(this.d, "Invalid dynamic table size update ");
                        return;
                    }
                    a();
                } else if (i2 == 16 || i2 == 0) {
                    h();
                } else {
                    g(a(i2, 15) - 1);
                }
            }
        }

        private int d() throws IOException {
            return this.b.readByte() & 255;
        }

        private void g(int i2) throws IOException {
            this.a.add(new c(c(i2), e()));
        }

        public a(int i2, s sVar) {
            this(i2, i2, sVar);
        }

        public List<c> c() {
            ArrayList arrayList = new ArrayList(this.a);
            this.a.clear();
            return arrayList;
        }

        private void e(int i2) throws IOException {
            if (d(i2)) {
                this.a.add(d.a[i2]);
                return;
            }
            int iA = a(i2 - d.a.length);
            if (iA >= 0) {
                c[] cVarArr = this.e;
                if (iA < cVarArr.length) {
                    this.a.add(cVarArr[iA]);
                    return;
                }
            }
            kd4.e(i2 + 1, "Header index too large ");
        }

        private void b() {
            Arrays.fill(this.e, (Object) null);
            this.f = this.e.length - 1;
            this.g = 0;
            this.f1513h = 0;
        }

        private int a(int i2) {
            return this.f + 1 + i2;
        }

        private void a() {
            int i2 = this.d;
            int i3 = this.f1513h;
            if (i2 < i3) {
                if (i2 == 0) {
                    b();
                } else {
                    b(i3 - i2);
                }
            }
        }

        public int a(int i2, int i3) throws IOException {
            int i4 = i2 & i3;
            if (i4 < i3) {
                return i4;
            }
            int i5 = 0;
            while (true) {
                int iD = d();
                if ((iD & 128) == 0) {
                    return i3 + (iD << i5);
                }
                i3 += (iD & 127) << i5;
                i5 += 7;
            }
        }

        private void f(int i2) throws IOException {
            a(-1, new c(c(i2), e()));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class b {
        private final com.mbridge.msdk.thrid.okio.c a;
        private final boolean b;
        private int c;
        private boolean d;
        int e;
        int f;
        c[] g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        int f1514h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        int f1515i;
        int j;

        public b(int i2, boolean z, com.mbridge.msdk.thrid.okio.c cVar) {
            this.c = Integer.MAX_VALUE;
            this.g = new c[8];
            this.f1514h = 7;
            this.f1515i = 0;
            this.j = 0;
            this.e = i2;
            this.f = i2;
            this.b = z;
            this.a = cVar;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0069  */
        public void a(List<c> list) throws IOException {
            int length;
            int length2;
            if (this.d) {
                int i2 = this.c;
                if (i2 < this.f) {
                    a(i2, 31, 32);
                }
                this.d = false;
                this.c = Integer.MAX_VALUE;
                a(this.f, 31, 32);
            }
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                c cVar = list.get(i3);
                com.mbridge.msdk.thrid.okio.f fVarK = cVar.a.k();
                com.mbridge.msdk.thrid.okio.f fVar = cVar.b;
                Integer num = d.b.get(fVarK);
                if (num != null) {
                    int iIntValue = num.intValue();
                    length2 = iIntValue + 1;
                    if (length2 <= 1 || length2 >= 8) {
                        length = length2;
                        length2 = -1;
                    } else {
                        c[] cVarArr = d.a;
                        if (com.mbridge.msdk.thrid.okhttp.internal.c.a(cVarArr[iIntValue].b, fVar)) {
                            length = length2;
                        } else if (com.mbridge.msdk.thrid.okhttp.internal.c.a(cVarArr[length2].b, fVar)) {
                            length2 = iIntValue + 2;
                            length = length2;
                        } else {
                            length = length2;
                            length2 = -1;
                        }
                    }
                } else {
                    length = -1;
                    length2 = -1;
                }
                if (length2 == -1) {
                    int length3 = this.g.length;
                    for (int i4 = this.f1514h + 1; i4 < length3; i4++) {
                        if (com.mbridge.msdk.thrid.okhttp.internal.c.a(this.g[i4].a, fVarK)) {
                            if (com.mbridge.msdk.thrid.okhttp.internal.c.a(this.g[i4].b, fVar)) {
                                length2 = (i4 - this.f1514h) + d.a.length;
                                break;
                            } else if (length == -1) {
                                length = (i4 - this.f1514h) + d.a.length;
                            }
                        }
                    }
                }
                if (length2 != -1) {
                    a(length2, 127, 128);
                } else if (length == -1) {
                    this.a.writeByte(64);
                    a(fVarK);
                    a(fVar);
                    a(cVar);
                } else if (!fVarK.b(c.d) || c.f1512i.equals(fVarK)) {
                    a(length, 63, 64);
                    a(fVar);
                    a(cVar);
                } else {
                    a(length, 15, 0);
                    a(fVar);
                }
            }
        }

        public void b(int i2) {
            this.e = i2;
            int iMin = Math.min(i2, 16384);
            int i3 = this.f;
            if (i3 == iMin) {
                return;
            }
            if (iMin < i3) {
                this.c = Math.min(this.c, iMin);
            }
            this.d = true;
            this.f = iMin;
            a();
        }

        public b(com.mbridge.msdk.thrid.okio.c cVar) {
            this(4096, true, cVar);
        }

        private void b() {
            Arrays.fill(this.g, (Object) null);
            this.f1514h = this.g.length - 1;
            this.f1515i = 0;
            this.j = 0;
        }

        private void a(c cVar) {
            int i2 = cVar.c;
            int i3 = this.f;
            if (i2 > i3) {
                b();
                return;
            }
            a((this.j + i2) - i3);
            int i4 = this.f1515i + 1;
            c[] cVarArr = this.g;
            if (i4 > cVarArr.length) {
                c[] cVarArr2 = new c[cVarArr.length * 2];
                System.arraycopy(cVarArr, 0, cVarArr2, cVarArr.length, cVarArr.length);
                this.f1514h = this.g.length - 1;
                this.g = cVarArr2;
            }
            int i5 = this.f1514h;
            this.f1514h = i5 - 1;
            this.g[i5] = cVar;
            this.f1515i++;
            this.j += i2;
        }

        private int a(int i2) {
            int i3;
            int i4 = 0;
            if (i2 > 0) {
                int length = this.g.length;
                while (true) {
                    length--;
                    i3 = this.f1514h;
                    if (length < i3 || i2 <= 0) {
                        break;
                    }
                    int i5 = this.g[length].c;
                    i2 -= i5;
                    this.j -= i5;
                    this.f1515i--;
                    i4++;
                }
                c[] cVarArr = this.g;
                int i6 = i3 + 1;
                System.arraycopy(cVarArr, i6, cVarArr, i6 + i4, this.f1515i);
                c[] cVarArr2 = this.g;
                int i7 = this.f1514h + 1;
                Arrays.fill(cVarArr2, i7, i7 + i4, (Object) null);
                this.f1514h += i4;
            }
            return i4;
        }

        public void a(int i2, int i3, int i4) {
            com.mbridge.msdk.thrid.okio.c cVar = this.a;
            if (i2 < i3) {
                cVar.writeByte(i4 | i2);
                return;
            }
            cVar.writeByte(i4 | i3);
            int i5 = i2 - i3;
            while (true) {
                com.mbridge.msdk.thrid.okio.c cVar2 = this.a;
                if (i5 >= 128) {
                    cVar2.writeByte(128 | (i5 & 127));
                    i5 >>>= 7;
                } else {
                    cVar2.writeByte(i5);
                    return;
                }
            }
        }

        public void a(com.mbridge.msdk.thrid.okio.f fVar) throws IOException {
            if (this.b && k.b().a(fVar) < fVar.j()) {
                com.mbridge.msdk.thrid.okio.c cVar = new com.mbridge.msdk.thrid.okio.c();
                k.b().a(fVar, cVar);
                com.mbridge.msdk.thrid.okio.f fVarO = cVar.o();
                a(fVarO.j(), 127, 128);
                this.a.a(fVarO);
                return;
            }
            a(fVar.j(), 127, 0);
            this.a.a(fVar);
        }

        private void a() {
            int i2 = this.f;
            int i3 = this.j;
            if (i2 < i3) {
                if (i2 == 0) {
                    b();
                } else {
                    a(i3 - i2);
                }
            }
        }
    }

    public static com.mbridge.msdk.thrid.okio.f a(com.mbridge.msdk.thrid.okio.f fVar) throws IOException {
        int iJ = fVar.j();
        for (int i2 = 0; i2 < iJ; i2++) {
            byte bA = fVar.a(i2);
            if (bA >= 65 && bA <= 90) {
                ed6.e(fVar.m(), "PROTOCOL_ERROR response malformed: mixed case name: ");
                return null;
            }
        }
        return fVar;
    }
}
