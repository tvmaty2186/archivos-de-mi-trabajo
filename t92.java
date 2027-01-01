package defpackage;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class t92 implements we6 {
    public final oc2 a;
    public final a22 b;
    public final long c;
    public final long d;
    public final long e;
    public final float f;
    public final float g;

    public t92(a22 a22Var, b82 b82Var) {
        this.b = a22Var;
        oc2 oc2Var = new oc2(b82Var);
        this.a = oc2Var;
        if (a22Var != ((a22) oc2Var.f)) {
            oc2Var.f = a22Var;
            ((HashMap) oc2Var.c).clear();
            ((HashMap) oc2Var.e).clear();
        }
        this.c = C.TIME_UNSET;
        this.d = C.TIME_UNSET;
        this.e = C.TIME_UNSET;
        this.f = -3.4028235E38f;
        this.g = -3.4028235E38f;
    }

    public static we6 b(Class cls, a22 a22Var) {
        try {
            return (we6) cls.getConstructor(a22.class).newInstance(a22Var);
        } catch (Exception e) {
            gha.q(e);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00c0  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.we6
    public final bf0 a(td6 td6Var) throws Throwable {
        k2a q92Var;
        k2a k2aVar;
        we6 we6Var;
        we6 we6Var2;
        Throwable th;
        be6 be6Var;
        od6 od6Var;
        td6 td6Var2 = td6Var;
        od6 od6Var2 = td6Var2.b;
        md6 md6Var = td6Var2.c;
        od6Var2.getClass();
        od6 od6Var3 = td6Var2.b;
        Uri uri = od6Var3.a;
        Uri uri2 = od6Var3.a;
        String scheme = uri.getScheme();
        if (scheme != null && scheme.equals("ssai")) {
            throw null;
        }
        int iU = iya.u(uri2, od6Var3.b);
        oc2 oc2Var = this.a;
        HashMap map = (HashMap) oc2Var.e;
        we6 we6Var3 = (we6) map.get(Integer.valueOf(iU));
        final int i2 = 0;
        final int i3 = 1;
        if (we6Var3 != null) {
            we6Var = we6Var3;
        } else {
            HashMap map2 = (HashMap) oc2Var.c;
            if (map2.containsKey(Integer.valueOf(iU))) {
                k2aVar = (k2a) map2.get(Integer.valueOf(iU));
            } else {
                final a22 a22Var = (a22) oc2Var.f;
                a22Var.getClass();
                try {
                    if (iU == 0) {
                        final Class<? extends U> clsAsSubclass = Class.forName("com.google.android.exoplayer2.source.dash.DashMediaSource$Factory").asSubclass(we6.class);
                        q92Var = new k2a() { // from class: p92
                            @Override // defpackage.k2a
                            public final Object get() {
                                switch (i2) {
                                    case 0:
                                        break;
                                    case 1:
                                        break;
                                }
                                return t92.b(clsAsSubclass, a22Var);
                            }
                        };
                    } else if (iU != 1) {
                        final int i4 = 2;
                        if (iU == 2) {
                            final Class<? extends U> clsAsSubclass2 = Class.forName("com.google.android.exoplayer2.source.hls.HlsMediaSource$Factory").asSubclass(we6.class);
                            q92Var = new k2a() { // from class: p92
                                @Override // defpackage.k2a
                                public final Object get() {
                                    switch (i4) {
                                        case 0:
                                            break;
                                        case 1:
                                            break;
                                    }
                                    return t92.b(clsAsSubclass2, a22Var);
                                }
                            };
                        } else if (iU != 3) {
                            if (iU != 4) {
                                q92Var = null;
                            } else {
                                q92Var = new r92(i3, oc2Var, a22Var);
                            }
                            map2.put(Integer.valueOf(iU), q92Var);
                            if (q92Var != null) {
                                ((HashSet) oc2Var.d).add(Integer.valueOf(iU));
                            }
                            k2aVar = q92Var;
                        } else {
                            q92Var = new q92(1, Class.forName("com.google.android.exoplayer2.source.rtsp.RtspMediaSource$Factory").asSubclass(we6.class));
                        }
                    } else {
                        final Class<? extends U> clsAsSubclass3 = Class.forName("com.google.android.exoplayer2.source.smoothstreaming.SsMediaSource$Factory").asSubclass(we6.class);
                        q92Var = new k2a() { // from class: p92
                            @Override // defpackage.k2a
                            public final Object get() {
                                switch (i3) {
                                    case 0:
                                        break;
                                    case 1:
                                        break;
                                }
                                return t92.b(clsAsSubclass3, a22Var);
                            }
                        };
                    }
                } catch (ClassNotFoundException unused) {
                }
                map2.put(Integer.valueOf(iU), q92Var);
                if (q92Var != null) {
                    ((HashSet) oc2Var.d).add(Integer.valueOf(iU));
                }
                k2aVar = q92Var;
            }
            if (k2aVar == null) {
                we6Var = null;
            } else {
                we6Var3 = (we6) k2aVar.get();
                map.put(Integer.valueOf(iU), we6Var3);
                we6Var = we6Var3;
            }
        }
        jna.j(we6Var, "No suitable media source factory found for content type: " + iU);
        kd6 kd6VarA = md6Var.a();
        if (md6Var.a == C.TIME_UNSET) {
            kd6VarA.a = this.c;
        }
        if (md6Var.d == -3.4028235E38f) {
            kd6VarA.d = this.f;
        }
        if (md6Var.e == -3.4028235E38f) {
            kd6VarA.e = this.g;
        }
        if (md6Var.b == C.TIME_UNSET) {
            kd6VarA.b = this.d;
        }
        if (md6Var.c == C.TIME_UNSET) {
            kd6VarA.c = this.e;
        }
        md6 md6VarB = kd6VarA.b();
        if (md6VarB.equals(md6Var)) {
            we6Var2 = we6Var;
            i3 = 1;
            th = null;
        } else {
            ImmutableMap.of();
            ImmutableList.of();
            List list = Collections.EMPTY_LIST;
            ImmutableList.of();
            qd6 qd6Var = qd6.c;
            jd6 jd6Var = td6Var2.e;
            fd6 fd6Var = new fd6();
            fd6Var.a = jd6Var.a;
            fd6Var.b = jd6Var.b;
            fd6Var.c = jd6Var.c;
            fd6Var.d = jd6Var.d;
            fd6Var.e = jd6Var.e;
            String str = td6Var2.a;
            be6 be6Var2 = td6Var2.d;
            md6Var.a();
            qd6 qd6Var2 = td6Var2.f;
            String str2 = od6Var3.d;
            String str3 = od6Var3.b;
            List list2 = od6Var3.c;
            ImmutableList immutableList = od6Var3.e;
            Object obj = od6Var3.f;
            ImmutableMap.of();
            ImmutableList.of();
            kd6 kd6VarA2 = md6VarB.a();
            if (uri2 != null) {
                be6Var = be6Var2;
                we6Var2 = we6Var;
                th = null;
                od6Var = new od6(uri2, str3, null, list2, str2, immutableList, obj);
            } else {
                we6Var2 = we6Var;
                be6Var = be6Var2;
                th = null;
                od6Var = null;
            }
            td6Var2 = new td6(str != null ? str : "", new jd6(fd6Var), od6Var, kd6VarA2.b(), be6Var != null ? be6Var : be6.G, qd6Var2);
        }
        od6 od6Var4 = td6Var2.b;
        bf0 bf0VarA = we6Var2.a(td6Var2);
        ImmutableList immutableList2 = od6Var4.e;
        if (!immutableList2.isEmpty()) {
            bf0[] bf0VarArr = new bf0[immutableList2.size() + 1];
            bf0VarArr[0] = bf0VarA;
            if (immutableList2.size() > 0) {
                this.b.getClass();
                sd6 sd6Var = (sd6) immutableList2.get(0);
                int i5 = i3;
                new ArrayList(i5);
                new HashSet(i5);
                new v13(i5);
                new v13(0);
                ImmutableMap.of();
                ImmutableList.of();
                List list3 = Collections.EMPTY_LIST;
                ImmutableList.of();
                qd6 qd6Var3 = qd6.c;
                Uri uri3 = Uri.EMPTY;
                sd6Var.getClass();
                throw th;
            }
            bf0VarA = new wi6(bf0VarArr);
        }
        jd6 jd6Var2 = td6Var2.e;
        long j = jd6Var2.a;
        long j2 = jd6Var2.b;
        return (j == 0 && j2 == Long.MIN_VALUE && !jd6Var2.d) ? bf0VarA : new qa1(bf0VarA, iya.y(j), iya.y(j2), !jd6Var2.e, jd6Var2.c, jd6Var2.d);
    }

    public t92(a22 a22Var) {
        this(a22Var, new b82());
    }
}
