package defpackage;

import android.net.Uri;
import android.os.SystemClock;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.datasource.HttpDataSource$InvalidResponseCodeException;
import io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistParser$DeltaUpdateException;
import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class l82 implements kw5 {
    public final Uri a;
    public final mna b = new mna("DefaultHlsPlaylistTracker:MediaPlaylist", 3);
    public final b22 c;
    public ak4 d;
    public long e;
    public long f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f3544h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3545i;
    public IOException j;
    public boolean k;
    public final /* synthetic */ m82 l;

    public l82(m82 m82Var, Uri uri) {
        this.l = m82Var;
        this.a = uri;
        this.c = ((z12) m82Var.a.b).createDataSource();
    }

    public static boolean a(l82 l82Var, long j) {
        l82Var.f3544h = SystemClock.elapsedRealtime() + j;
        Uri uri = l82Var.a;
        m82 m82Var = l82Var.l;
        if (!uri.equals(m82Var.k)) {
            return false;
        }
        List list = m82Var.j.e;
        int size = list.size();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        for (int i2 = 0; i2 < size; i2++) {
            l82 l82Var2 = (l82) m82Var.d.get(((dk4) list.get(i2)).a);
            l82Var2.getClass();
            if (jElapsedRealtime > l82Var2.f3544h) {
                Uri uri2 = l82Var2.a;
                m82Var.k = uri2;
                l82Var2.e(m82Var.b(uri2));
                return false;
            }
        }
        return true;
    }

    public final Uri b() {
        ak4 ak4Var = this.d;
        Uri uri = this.a;
        if (ak4Var != null) {
            zj4 zj4Var = ak4Var.v;
            if (zj4Var.a != C.TIME_UNSET || zj4Var.e) {
                Uri.Builder builderBuildUpon = uri.buildUpon();
                ak4 ak4Var2 = this.d;
                if (ak4Var2.v.e) {
                    builderBuildUpon.appendQueryParameter("_HLS_msn", String.valueOf(ak4Var2.k + ((long) ak4Var2.r.size())));
                    ak4 ak4Var3 = this.d;
                    if (ak4Var3.n != C.TIME_UNSET) {
                        ImmutableList immutableList = ak4Var3.s;
                        int size = immutableList.size();
                        if (!immutableList.isEmpty() && ((vj4) l55.E(immutableList)).m) {
                            size--;
                        }
                        builderBuildUpon.appendQueryParameter("_HLS_part", String.valueOf(size));
                    }
                }
                zj4 zj4Var2 = this.d.v;
                if (zj4Var2.a != C.TIME_UNSET) {
                    builderBuildUpon.appendQueryParameter("_HLS_skip", zj4Var2.b ? "v2" : "YES");
                }
                return builderBuildUpon.build();
            }
        }
        return uri;
    }

    public final void c(boolean z) {
        e(z ? b() : this.a);
    }

    public final void d(Uri uri) {
        m82 m82Var = this.l;
        kl7 kl7VarH = m82Var.b.h(m82Var.j, this.d);
        Map map = Collections.EMPTY_MAP;
        bxb.o(uri, "The uri must be set.");
        ll7 ll7Var = new ll7(this.c, new e22(uri, 1, null, map, 0L, -1L, null, 1), 4, kl7VarH);
        this.b.Q(ll7Var, this, m82Var.c.f(ll7Var.c));
    }

    public final void e(Uri uri) {
        this.f3544h = 0L;
        if (this.f3545i) {
            return;
        }
        mna mnaVar = this.b;
        if (mnaVar.A() || mnaVar.w()) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j = this.g;
        if (jElapsedRealtime >= j) {
            d(uri);
        } else {
            this.f3545i = true;
            this.l.f3622h.postDelayed(new im0(26, this, uri), j - jElapsedRealtime);
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0246  */
    /* JADX WARN: Code duplicated, block: B:105:0x025c  */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x0057  */
    /* JADX WARN: Code duplicated, block: B:26:0x005b  */
    /* JADX WARN: Code duplicated, block: B:28:0x005f  */
    /* JADX WARN: Code duplicated, block: B:29:0x0067  */
    /* JADX WARN: Code duplicated, block: B:31:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:32:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:34:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:36:0x00da  */
    /* JADX WARN: Code duplicated, block: B:38:0x00de  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:45:0x0106  */
    /* JADX WARN: Code duplicated, block: B:47:0x0109  */
    /* JADX WARN: Code duplicated, block: B:49:0x010e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0115  */
    /* JADX WARN: Code duplicated, block: B:55:0x011e  */
    /* JADX WARN: Code duplicated, block: B:56:0x0126  */
    /* JADX WARN: Code duplicated, block: B:58:0x012a  */
    /* JADX WARN: Code duplicated, block: B:59:0x012d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0130  */
    /* JADX WARN: Code duplicated, block: B:62:0x0132  */
    /* JADX WARN: Code duplicated, block: B:64:0x013e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0145  */
    /* JADX WARN: Code duplicated, block: B:67:0x0148  */
    /* JADX WARN: Code duplicated, block: B:72:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:74:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:81:0x01d2 A[LOOP:0: B:79:0x01cc->B:81:0x01d2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:82:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:84:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:86:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:87:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:89:0x020d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0214  */
    /* JADX WARN: Code duplicated, block: B:93:0x0218  */
    /* JADX WARN: Code duplicated, block: B:96:0x022d A[LOOP:1: B:94:0x0227->B:96:0x022d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:99:0x023f  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void f(ak4 ak4Var, ew5 ew5Var) {
        boolean z;
        long j;
        ImmutableList immutableList;
        long j2;
        boolean z2;
        ak4 ak4Var2;
        long j3;
        long j4;
        ImmutableList immutableList2;
        int size;
        int i2;
        xj4 xj4Var;
        long j5;
        long j6;
        long j7;
        ak4 ak4Var3;
        int i3;
        int i4;
        ImmutableList immutableList3;
        xj4 xj4Var2;
        int i5;
        ak4 ak4Var4;
        IOException iOException;
        final Uri uri;
        long size2;
        ak4 ak4Var5;
        IOException iOException2;
        boolean z3;
        m10 m10Var;
        Iterator it;
        ak4 ak4Var6;
        long j8;
        Iterator it2;
        int size3;
        int size4;
        int size5;
        ak4 ak4Var7 = this.d;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.e = jElapsedRealtime;
        m82 m82Var = this.l;
        CopyOnWriteArrayList copyOnWriteArrayList = m82Var.e;
        if (ak4Var7 != null) {
            long j9 = ak4Var.k;
            long j10 = ak4Var7.k;
            z = j9 > j10 || (j9 >= j10 && ((size3 = ak4Var.r.size() - ak4Var7.r.size()) == 0 ? (size4 = ak4Var.s.size()) > (size5 = ak4Var7.s.size()) || (size4 == size5 && ak4Var.o && !ak4Var7.o) : size3 > 0));
            j = ak4Var.k;
            immutableList = ak4Var.r;
            j2 = 0;
            if (z) {
                copyOnWriteArrayList = copyOnWriteArrayList;
                z2 = true;
                if (ak4Var.p) {
                    j6 = ak4Var.f74h;
                } else {
                    ak4Var2 = m82Var.l;
                    if (ak4Var2 != null) {
                        j3 = ak4Var2.f74h;
                    } else {
                        j3 = 0;
                    }
                    if (ak4Var7 == null) {
                        long j11 = ak4Var7.f74h;
                        j4 = ak4Var7.k;
                        immutableList2 = ak4Var7.r;
                        size = immutableList2.size();
                        i2 = (int) (j - j4);
                        if (i2 < immutableList2.size()) {
                            xj4Var = (xj4) immutableList2.get(i2);
                        } else {
                            xj4Var = null;
                        }
                        if (xj4Var != null) {
                            j5 = xj4Var.e;
                        } else {
                            if (size == j - j4) {
                                j5 = ak4Var7.u;
                            }
                            if (ak4Var.f75i) {
                                i5 = ak4Var.j;
                            } else {
                                ak4Var3 = m82Var.l;
                                if (ak4Var3 != null) {
                                    i3 = ak4Var3.j;
                                } else {
                                    i3 = 0;
                                }
                                if (ak4Var7 == null) {
                                    i4 = (int) (j - ak4Var7.k);
                                    immutableList3 = ak4Var7.r;
                                    if (i4 < immutableList3.size()) {
                                        xj4Var2 = (xj4) immutableList3.get(i4);
                                    } else {
                                        xj4Var2 = null;
                                    }
                                    if (xj4Var2 != null) {
                                        i3 = (ak4Var7.j + xj4Var2.d) - ((xj4) immutableList.get(0)).d;
                                    }
                                }
                                i5 = i3;
                            }
                            iOException = null;
                            ak4Var4 = new ak4(ak4Var.d, ak4Var.a, ak4Var.b, ak4Var.e, ak4Var.g, j7, true, i5, ak4Var.k, ak4Var.l, ak4Var.m, ak4Var.n, ak4Var.c, ak4Var.o, ak4Var.p, ak4Var.q, immutableList, ak4Var.s, ak4Var.v, ak4Var.t, ak4Var.w);
                        }
                        j6 = j11 + j5;
                    }
                    j7 = j3;
                    if (ak4Var.f75i) {
                        i5 = ak4Var.j;
                    } else {
                        ak4Var3 = m82Var.l;
                        if (ak4Var3 != null) {
                            i3 = ak4Var3.j;
                        } else {
                            i3 = 0;
                        }
                        if (ak4Var7 == null) {
                            i4 = (int) (j - ak4Var7.k);
                            immutableList3 = ak4Var7.r;
                            if (i4 < immutableList3.size()) {
                                xj4Var2 = (xj4) immutableList3.get(i4);
                            } else {
                                xj4Var2 = null;
                            }
                            if (xj4Var2 != null) {
                                i3 = (ak4Var7.j + xj4Var2.d) - ((xj4) immutableList.get(0)).d;
                            }
                        }
                        i5 = i3;
                    }
                    iOException = null;
                    ak4Var4 = new ak4(ak4Var.d, ak4Var.a, ak4Var.b, ak4Var.e, ak4Var.g, j7, true, i5, ak4Var.k, ak4Var.l, ak4Var.m, ak4Var.n, ak4Var.c, ak4Var.o, ak4Var.p, ak4Var.q, immutableList, ak4Var.s, ak4Var.v, ak4Var.t, ak4Var.w);
                }
                j7 = j6;
                if (ak4Var.f75i) {
                    i5 = ak4Var.j;
                } else {
                    ak4Var3 = m82Var.l;
                    if (ak4Var3 != null) {
                        i3 = ak4Var3.j;
                    } else {
                        i3 = 0;
                    }
                    if (ak4Var7 == null) {
                        i4 = (int) (j - ak4Var7.k);
                        immutableList3 = ak4Var7.r;
                        if (i4 < immutableList3.size()) {
                            xj4Var2 = (xj4) immutableList3.get(i4);
                        } else {
                            xj4Var2 = null;
                        }
                        if (xj4Var2 != null) {
                            i3 = (ak4Var7.j + xj4Var2.d) - ((xj4) immutableList.get(0)).d;
                        }
                    }
                    i5 = i3;
                }
                iOException = null;
                ak4Var4 = new ak4(ak4Var.d, ak4Var.a, ak4Var.b, ak4Var.e, ak4Var.g, j7, true, i5, ak4Var.k, ak4Var.l, ak4Var.m, ak4Var.n, ak4Var.c, ak4Var.o, ak4Var.p, ak4Var.q, immutableList, ak4Var.s, ak4Var.v, ak4Var.t, ak4Var.w);
            } else {
                if (ak4Var.o) {
                    z2 = true;
                    ak4Var4 = ak4Var7;
                } else if (ak4Var7.o) {
                    ak4Var4 = ak4Var7;
                    copyOnWriteArrayList = copyOnWriteArrayList;
                    iOException = null;
                    z2 = true;
                } else {
                    z2 = true;
                    ak4Var4 = new ak4(ak4Var7.d, ak4Var7.a, ak4Var7.b, ak4Var7.e, ak4Var7.g, ak4Var7.f74h, ak4Var7.f75i, ak4Var7.j, ak4Var7.k, ak4Var7.l, ak4Var7.m, ak4Var7.n, ak4Var7.c, true, ak4Var7.p, ak4Var7.q, ak4Var7.r, ak4Var7.s, ak4Var7.v, ak4Var7.t, ak4Var7.w);
                }
                iOException = null;
            }
            this.d = ak4Var4;
            uri = this.a;
            if (ak4Var4 != ak4Var7) {
                this.j = iOException;
                this.f = jElapsedRealtime;
                if (uri.equals(m82Var.k)) {
                    if (m82Var.l == null) {
                        m82Var.m = !ak4Var4.o;
                        m82Var.n = ak4Var4.f74h;
                    }
                    m82Var.l = ak4Var4;
                    m82Var.f3623i.u(ak4Var4);
                }
                it2 = copyOnWriteArrayList.iterator();
                while (it2.hasNext()) {
                    ((ik4) it2.next()).a();
                }
            } else if (!ak4Var4.o) {
                size2 = ak4Var.k + ((long) ak4Var.r.size());
                ak4Var5 = this.d;
                if (size2 < ak4Var5.k) {
                    iOException2 = new IOException(uri) { // from class: io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistTracker$PlaylistResetException
                        public final Uri url;

                        {
                            this.url = uri;
                        }
                    };
                    z3 = z2;
                } else {
                    if (jElapsedRealtime - this.f > jya.b0(ak4Var5.m) * 3.5d) {
                        iOException2 = new IOException(uri) { // from class: io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistTracker$PlaylistStuckException
                            public final Uri url;

                            {
                                this.url = uri;
                            }
                        };
                    } else {
                        iOException2 = iOException;
                    }
                    z3 = false;
                }
                if (iOException2 != null) {
                    this.j = iOException2;
                    m10Var = new m10(iOException2, z2 ? 1 : 0, 10);
                    it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        ((ik4) it.next()).e(uri, m10Var, z3);
                    }
                }
            }
            ak4Var6 = this.d;
            if (!ak4Var6.v.e) {
                j8 = ak4Var6.m;
                if (ak4Var6 == ak4Var7) {
                    j8 /= 2;
                }
                j2 = j8;
            }
            this.g = (jya.b0(j2) + jElapsedRealtime) - ew5Var.b;
            if (this.d.o) {
            }
            if (!uri.equals(m82Var.k) || this.k) {
                e(b());
            }
            return;
        }
        ak4Var.getClass();
        j = ak4Var.k;
        immutableList = ak4Var.r;
        j2 = 0;
        if (z) {
            if (ak4Var.o) {
                z2 = true;
                ak4Var4 = ak4Var7;
            } else if (ak4Var7.o) {
                ak4Var4 = ak4Var7;
                copyOnWriteArrayList = copyOnWriteArrayList;
                iOException = null;
                z2 = true;
            } else {
                z2 = true;
                ak4Var4 = new ak4(ak4Var7.d, ak4Var7.a, ak4Var7.b, ak4Var7.e, ak4Var7.g, ak4Var7.f74h, ak4Var7.f75i, ak4Var7.j, ak4Var7.k, ak4Var7.l, ak4Var7.m, ak4Var7.n, ak4Var7.c, true, ak4Var7.p, ak4Var7.q, ak4Var7.r, ak4Var7.s, ak4Var7.v, ak4Var7.t, ak4Var7.w);
            }
            iOException = null;
        } else {
            copyOnWriteArrayList = copyOnWriteArrayList;
            z2 = true;
            if (ak4Var.p) {
                j6 = ak4Var.f74h;
            } else {
                ak4Var2 = m82Var.l;
                if (ak4Var2 != null) {
                    j3 = ak4Var2.f74h;
                } else {
                    j3 = 0;
                }
                if (ak4Var7 == null) {
                    long j12 = ak4Var7.f74h;
                    j4 = ak4Var7.k;
                    immutableList2 = ak4Var7.r;
                    size = immutableList2.size();
                    i2 = (int) (j - j4);
                    if (i2 < immutableList2.size()) {
                        xj4Var = (xj4) immutableList2.get(i2);
                    } else {
                        xj4Var = null;
                    }
                    if (xj4Var != null) {
                        j5 = xj4Var.e;
                    } else {
                        if (size == j - j4) {
                            j5 = ak4Var7.u;
                        }
                        if (ak4Var.f75i) {
                            i5 = ak4Var.j;
                        } else {
                            ak4Var3 = m82Var.l;
                            if (ak4Var3 != null) {
                                i3 = ak4Var3.j;
                            } else {
                                i3 = 0;
                            }
                            if (ak4Var7 == null) {
                                i4 = (int) (j - ak4Var7.k);
                                immutableList3 = ak4Var7.r;
                                if (i4 < immutableList3.size()) {
                                    xj4Var2 = (xj4) immutableList3.get(i4);
                                } else {
                                    xj4Var2 = null;
                                }
                                if (xj4Var2 != null) {
                                    i3 = (ak4Var7.j + xj4Var2.d) - ((xj4) immutableList.get(0)).d;
                                }
                            }
                            i5 = i3;
                        }
                        iOException = null;
                        ak4Var4 = new ak4(ak4Var.d, ak4Var.a, ak4Var.b, ak4Var.e, ak4Var.g, j7, true, i5, ak4Var.k, ak4Var.l, ak4Var.m, ak4Var.n, ak4Var.c, ak4Var.o, ak4Var.p, ak4Var.q, immutableList, ak4Var.s, ak4Var.v, ak4Var.t, ak4Var.w);
                    }
                    j6 = j12 + j5;
                }
                j7 = j3;
                if (ak4Var.f75i) {
                    i5 = ak4Var.j;
                } else {
                    ak4Var3 = m82Var.l;
                    if (ak4Var3 != null) {
                        i3 = ak4Var3.j;
                    } else {
                        i3 = 0;
                    }
                    if (ak4Var7 == null) {
                        i4 = (int) (j - ak4Var7.k);
                        immutableList3 = ak4Var7.r;
                        if (i4 < immutableList3.size()) {
                            xj4Var2 = (xj4) immutableList3.get(i4);
                        } else {
                            xj4Var2 = null;
                        }
                        if (xj4Var2 != null) {
                            i3 = (ak4Var7.j + xj4Var2.d) - ((xj4) immutableList.get(0)).d;
                        }
                    }
                    i5 = i3;
                }
                iOException = null;
                ak4Var4 = new ak4(ak4Var.d, ak4Var.a, ak4Var.b, ak4Var.e, ak4Var.g, j7, true, i5, ak4Var.k, ak4Var.l, ak4Var.m, ak4Var.n, ak4Var.c, ak4Var.o, ak4Var.p, ak4Var.q, immutableList, ak4Var.s, ak4Var.v, ak4Var.t, ak4Var.w);
            }
            j7 = j6;
            if (ak4Var.f75i) {
                i5 = ak4Var.j;
            } else {
                ak4Var3 = m82Var.l;
                if (ak4Var3 != null) {
                    i3 = ak4Var3.j;
                } else {
                    i3 = 0;
                }
                if (ak4Var7 == null) {
                    i4 = (int) (j - ak4Var7.k);
                    immutableList3 = ak4Var7.r;
                    if (i4 < immutableList3.size()) {
                        xj4Var2 = (xj4) immutableList3.get(i4);
                    } else {
                        xj4Var2 = null;
                    }
                    if (xj4Var2 != null) {
                        i3 = (ak4Var7.j + xj4Var2.d) - ((xj4) immutableList.get(0)).d;
                    }
                }
                i5 = i3;
            }
            iOException = null;
            ak4Var4 = new ak4(ak4Var.d, ak4Var.a, ak4Var.b, ak4Var.e, ak4Var.g, j7, true, i5, ak4Var.k, ak4Var.l, ak4Var.m, ak4Var.n, ak4Var.c, ak4Var.o, ak4Var.p, ak4Var.q, immutableList, ak4Var.s, ak4Var.v, ak4Var.t, ak4Var.w);
        }
        this.d = ak4Var4;
        uri = this.a;
        if (ak4Var4 != ak4Var7) {
            this.j = iOException;
            this.f = jElapsedRealtime;
            if (uri.equals(m82Var.k)) {
                if (m82Var.l == null) {
                    m82Var.m = !ak4Var4.o;
                    m82Var.n = ak4Var4.f74h;
                }
                m82Var.l = ak4Var4;
                m82Var.f3623i.u(ak4Var4);
            }
            it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                ((ik4) it2.next()).a();
            }
        } else if (!ak4Var4.o) {
            size2 = ak4Var.k + ((long) ak4Var.r.size());
            ak4Var5 = this.d;
            if (size2 < ak4Var5.k) {
                iOException2 = new IOException(uri) { // from class: io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistTracker$PlaylistResetException
                    public final Uri url;

                    {
                        this.url = uri;
                    }
                };
                z3 = z2;
            } else {
                if (jElapsedRealtime - this.f > jya.b0(ak4Var5.m) * 3.5d) {
                    iOException2 = new IOException(uri) { // from class: io.bidmachine.media3.exoplayer.hls.playlist.HlsPlaylistTracker$PlaylistStuckException
                        public final Uri url;

                        {
                            this.url = uri;
                        }
                    };
                } else {
                    iOException2 = iOException;
                }
                z3 = false;
            }
            if (iOException2 != null) {
                this.j = iOException2;
                m10Var = new m10(iOException2, z2 ? 1 : 0, 10);
                it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    ((ik4) it.next()).e(uri, m10Var, z3);
                }
            }
        }
        ak4Var6 = this.d;
        if (!ak4Var6.v.e) {
            j8 = ak4Var6.m;
            if (ak4Var6 == ak4Var7) {
                j8 /= 2;
            }
            j2 = j8;
        }
        this.g = (jya.b0(j2) + jElapsedRealtime) - ew5Var.b;
        if (this.d.o) {
            if (uri.equals(m82Var.k)) {
            }
            e(b());
        }
    }

    @Override // defpackage.kw5
    public final void h(nw5 nw5Var, long j, long j2, boolean z) {
        ll7 ll7Var = (ll7) nw5Var;
        long j3 = ll7Var.a;
        fw9 fw9Var = ll7Var.d;
        Uri uri = fw9Var.c;
        ew5 ew5Var = new ew5(j2, fw9Var.d);
        m82 m82Var = this.l;
        m82Var.c.getClass();
        m82Var.f.c(ew5Var, 4, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET);
    }

    @Override // defpackage.kw5
    public final void l(nw5 nw5Var, long j, long j2, int i2) {
        ew5 ew5Var;
        ll7 ll7Var = (ll7) nw5Var;
        if (i2 == 0) {
            long j3 = ll7Var.a;
            ew5Var = new ew5(ll7Var.b);
        } else {
            long j4 = ll7Var.a;
            fw9 fw9Var = ll7Var.d;
            Uri uri = fw9Var.c;
            ew5Var = new ew5(j2, fw9Var.d);
        }
        this.l.f.g(ew5Var, ll7Var.c, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET, i2);
    }

    @Override // defpackage.kw5
    public final dw5 m(nw5 nw5Var, long j, long j2, IOException iOException, int i2) {
        dw5 dw5Var = mna.f3660i;
        ll7 ll7Var = (ll7) nw5Var;
        long j3 = ll7Var.a;
        int i3 = ll7Var.c;
        fw9 fw9Var = ll7Var.d;
        Uri uri = fw9Var.c;
        ew5 ew5Var = new ew5(j2, fw9Var.d);
        boolean z = uri.getQueryParameter("_HLS_msn") != null;
        boolean z2 = iOException instanceof HlsPlaylistParser$DeltaUpdateException;
        m82 m82Var = this.l;
        if (z || z2) {
            int i4 = iOException instanceof HttpDataSource$InvalidResponseCodeException ? ((HttpDataSource$InvalidResponseCodeException) iOException).responseCode : Integer.MAX_VALUE;
            if (z2 || i4 == 400 || i4 == 503) {
                this.g = SystemClock.elapsedRealtime();
                c(false);
                u13 u13Var = m82Var.f;
                int i5 = jya.a;
                u13Var.f(ew5Var, i3, iOException, true);
                return dw5Var;
            }
        }
        m10 m10Var = new m10(iOException, i2, 10);
        Iterator it = m82Var.e.iterator();
        boolean z3 = false;
        while (it.hasNext()) {
            z3 |= !((ik4) it.next()).e(this.a, m10Var, false);
        }
        mf9 mf9Var = m82Var.c;
        if (z3) {
            mf9Var.getClass();
            long j4 = mf9.j(m10Var);
            dw5Var = j4 != C.TIME_UNSET ? new dw5(0, j4, false) : mna.j;
        }
        boolean zA = dw5Var.a();
        m82Var.f.f(ew5Var, i3, iOException, !zA);
        if (!zA) {
            mf9Var.getClass();
        }
        return dw5Var;
    }

    @Override // defpackage.kw5
    public final void u(nw5 nw5Var, long j, long j2) {
        ll7 ll7Var = (ll7) nw5Var;
        fk4 fk4Var = (fk4) ll7Var.f;
        fw9 fw9Var = ll7Var.d;
        Uri uri = fw9Var.c;
        ew5 ew5Var = new ew5(j2, fw9Var.d);
        if (fk4Var instanceof ak4) {
            f((ak4) fk4Var, ew5Var);
            this.l.f.d(ew5Var, 4, -1, null, 0, null, C.TIME_UNSET, C.TIME_UNSET);
        } else {
            ParserException parserExceptionCreateForMalformedManifest = ParserException.createForMalformedManifest("Loaded playlist has unexpected type.", null);
            this.j = parserExceptionCreateForMalformedManifest;
            this.l.f.f(ew5Var, 4, parserExceptionCreateForMalformedManifest, true);
        }
        this.l.c.getClass();
    }
}
