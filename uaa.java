package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.facebook.g0;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class uaa extends ug0 implements Handler.Callback {
    public long A;
    public long B;
    public long C;
    public final Handler m;
    public final mf3 n;
    public final bs8 o;
    public final b72 p;
    public boolean q;
    public boolean r;
    public boolean s;
    public int t;
    public ox3 u;
    public o1a v;
    public t1a w;
    public h31 x;
    public h31 y;
    public int z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uaa(mf3 mf3Var, Looper looper) {
        Handler handler;
        super(3);
        bs8 bs8Var = bs8.e;
        this.n = mf3Var;
        if (looper == null) {
            handler = null;
        } else {
            int i2 = iya.a;
            handler = new Handler(looper, this);
        }
        this.m = handler;
        this.o = bs8Var;
        this.p = new b72(16, false);
        this.A = C.TIME_UNSET;
        this.B = C.TIME_UNSET;
        this.C = C.TIME_UNSET;
    }

    public final void A() {
        this.w = null;
        this.z = -1;
        h31 h31Var = this.x;
        if (h31Var != null) {
            h31Var.g();
            this.x = null;
        }
        h31 h31Var2 = this.y;
        if (h31Var2 != null) {
            h31Var2.g();
            this.y = null;
        }
    }

    @Override // defpackage.ug0
    public final String e() {
        return "TextRenderer";
    }

    @Override // defpackage.ug0
    public final boolean g() {
        return this.r;
    }

    @Override // defpackage.ug0
    public final boolean h() {
        return true;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 0) {
            z((cx1) message.obj);
            return true;
        }
        g0.e();
        return false;
    }

    @Override // defpackage.ug0
    public final void i() {
        this.u = null;
        this.A = C.TIME_UNSET;
        w();
        this.B = C.TIME_UNSET;
        this.C = C.TIME_UNSET;
        A();
        o1a o1aVar = this.v;
        o1aVar.getClass();
        o1aVar.release();
        this.v = null;
        this.t = 0;
    }

    @Override // defpackage.ug0
    public final void k(long j, boolean z) {
        o1a m33Var;
        this.C = j;
        w();
        byte b = 0;
        this.q = false;
        this.r = false;
        this.A = C.TIME_UNSET;
        if (this.t == 0) {
            A();
            o1a o1aVar = this.v;
            o1aVar.getClass();
            o1aVar.flush();
            return;
        }
        A();
        o1a o1aVar2 = this.v;
        o1aVar2.getClass();
        o1aVar2.release();
        this.v = null;
        this.t = 0;
        this.s = true;
        ox3 ox3Var = this.u;
        ox3Var.getClass();
        this.o.getClass();
        String str = ox3Var.l;
        int i2 = ox3Var.D;
        List list = ox3Var.n;
        if (str != null) {
            switch (str.hashCode()) {
                case -1351681404:
                    if (!str.equals(MimeTypes.APPLICATION_DVBSUBS)) {
                        b = -1;
                    }
                    break;
                case -1248334819:
                    b = !str.equals(MimeTypes.APPLICATION_PGS) ? (byte) -1 : (byte) 1;
                    break;
                case -1026075066:
                    b = !str.equals(MimeTypes.APPLICATION_MP4VTT) ? (byte) -1 : (byte) 2;
                    break;
                case -1004728940:
                    b = !str.equals(MimeTypes.TEXT_VTT) ? (byte) -1 : (byte) 3;
                    break;
                case 691401887:
                    b = !str.equals(MimeTypes.APPLICATION_TX3G) ? (byte) -1 : (byte) 4;
                    break;
                case 822864842:
                    b = !str.equals(MimeTypes.TEXT_SSA) ? (byte) -1 : (byte) 5;
                    break;
                case 930165504:
                    b = !str.equals(MimeTypes.APPLICATION_MP4CEA608) ? (byte) -1 : (byte) 6;
                    break;
                case 1201784583:
                    b = !str.equals("text/x-exoplayer-cues") ? (byte) -1 : (byte) 7;
                    break;
                case 1566015601:
                    b = !str.equals(MimeTypes.APPLICATION_CEA608) ? (byte) -1 : (byte) 8;
                    break;
                case 1566016562:
                    b = !str.equals(MimeTypes.APPLICATION_CEA708) ? (byte) -1 : (byte) 9;
                    break;
                case 1668750253:
                    b = !str.equals(MimeTypes.APPLICATION_SUBRIP) ? (byte) -1 : (byte) 10;
                    break;
                case 1693976202:
                    b = !str.equals(MimeTypes.APPLICATION_TTML) ? (byte) -1 : (byte) 11;
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                    m33Var = new m33(list);
                    break;
                case 1:
                    m33Var = new wp7();
                    break;
                case 2:
                    m33Var = new m33();
                    break;
                case 3:
                    m33Var = new rrb();
                    break;
                case 4:
                    m33Var = new sla(list);
                    break;
                case 5:
                    m33Var = new ct9(list);
                    break;
                case 6:
                case 8:
                    m33Var = new w21(str, i2);
                    break;
                case 7:
                    m33Var = new fr0();
                    break;
                case 9:
                    m33Var = new d31(i2, list);
                    break;
                case 10:
                    m33Var = new m0a();
                    break;
                case 11:
                    m33Var = new ila();
                    break;
            }
            this.v = m33Var;
            return;
        }
        zg0.p(jl5.h("Attempted to create decoder for unsupported MIME type: ", str));
    }

    @Override // defpackage.ug0
    public final void o(ox3[] ox3VarArr, long j, long j2) {
        o1a m33Var;
        o1a wp7Var;
        this.B = j2;
        byte b = 0;
        ox3 ox3Var = ox3VarArr[0];
        this.u = ox3Var;
        if (this.v != null) {
            this.t = 1;
            return;
        }
        this.s = true;
        ox3Var.getClass();
        this.o.getClass();
        String str = ox3Var.l;
        int i2 = ox3Var.D;
        List list = ox3Var.n;
        if (str != null) {
            switch (str.hashCode()) {
                case -1351681404:
                    if (!str.equals(MimeTypes.APPLICATION_DVBSUBS)) {
                        b = -1;
                    }
                    break;
                case -1248334819:
                    b = !str.equals(MimeTypes.APPLICATION_PGS) ? (byte) -1 : (byte) 1;
                    break;
                case -1026075066:
                    b = !str.equals(MimeTypes.APPLICATION_MP4VTT) ? (byte) -1 : (byte) 2;
                    break;
                case -1004728940:
                    b = !str.equals(MimeTypes.TEXT_VTT) ? (byte) -1 : (byte) 3;
                    break;
                case 691401887:
                    b = !str.equals(MimeTypes.APPLICATION_TX3G) ? (byte) -1 : (byte) 4;
                    break;
                case 822864842:
                    b = !str.equals(MimeTypes.TEXT_SSA) ? (byte) -1 : (byte) 5;
                    break;
                case 930165504:
                    b = !str.equals(MimeTypes.APPLICATION_MP4CEA608) ? (byte) -1 : (byte) 6;
                    break;
                case 1201784583:
                    b = !str.equals("text/x-exoplayer-cues") ? (byte) -1 : (byte) 7;
                    break;
                case 1566015601:
                    b = !str.equals(MimeTypes.APPLICATION_CEA608) ? (byte) -1 : (byte) 8;
                    break;
                case 1566016562:
                    b = !str.equals(MimeTypes.APPLICATION_CEA708) ? (byte) -1 : (byte) 9;
                    break;
                case 1668750253:
                    b = !str.equals(MimeTypes.APPLICATION_SUBRIP) ? (byte) -1 : (byte) 10;
                    break;
                case 1693976202:
                    b = !str.equals(MimeTypes.APPLICATION_TTML) ? (byte) -1 : (byte) 11;
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                    m33Var = new m33(list);
                    wp7Var = m33Var;
                    this.v = wp7Var;
                    break;
                case 1:
                    wp7Var = new wp7();
                    this.v = wp7Var;
                    break;
                case 2:
                    wp7Var = new m33();
                    this.v = wp7Var;
                    break;
                case 3:
                    wp7Var = new rrb();
                    this.v = wp7Var;
                    break;
                case 4:
                    m33Var = new sla(list);
                    wp7Var = m33Var;
                    this.v = wp7Var;
                    break;
                case 5:
                    m33Var = new ct9(list);
                    wp7Var = m33Var;
                    this.v = wp7Var;
                    break;
                case 6:
                case 8:
                    wp7Var = new w21(str, i2);
                    this.v = wp7Var;
                    break;
                case 7:
                    wp7Var = new fr0();
                    this.v = wp7Var;
                    break;
                case 9:
                    m33Var = new d31(i2, list);
                    wp7Var = m33Var;
                    this.v = wp7Var;
                    break;
                case 10:
                    wp7Var = new m0a();
                    this.v = wp7Var;
                    break;
                case 11:
                    wp7Var = new ila();
                    this.v = wp7Var;
                    break;
            }
            return;
        }
        zg0.p(jl5.h("Attempted to create decoder for unsupported MIME type: ", str));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:113:0x01fa A[PHI: r24
      0x01fa: PHI (r24v18 java.lang.String) = 
      (r24v5 java.lang.String)
      (r24v6 java.lang.String)
      (r24v7 java.lang.String)
      (r24v8 java.lang.String)
      (r24v9 java.lang.String)
      (r24v10 java.lang.String)
      (r24v11 java.lang.String)
      (r24v12 java.lang.String)
      (r24v13 java.lang.String)
      (r24v14 java.lang.String)
      (r24v15 java.lang.String)
      (r24v16 java.lang.String)
      (r24v19 java.lang.String)
     binds: [B:159:0x028b, B:155:0x0280, B:151:0x0275, B:147:0x0269, B:143:0x025e, B:139:0x0253, B:135:0x0248, B:131:0x023d, B:127:0x022f, B:123:0x0221, B:119:0x0213, B:115:0x0205, B:112:0x01f8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:181:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:22:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:249:0x043e  */
    @Override // defpackage.ug0
    public final void q(long j, long j2) {
        boolean z;
        String str;
        long j3;
        char c;
        byte b;
        o1a m33Var;
        o1a wp7Var;
        byte b2;
        o1a m33Var2;
        o1a m33Var3;
        o1a wp7Var2;
        b72 b72Var = this.p;
        this.C = j;
        if (this.k) {
            long j4 = this.A;
            if (j4 != C.TIME_UNSET && j >= j4) {
                A();
                this.r = true;
            }
        }
        if (this.r) {
            return;
        }
        h31 h31Var = this.y;
        String str2 = MimeTypes.APPLICATION_MP4CEA608;
        String str3 = MimeTypes.APPLICATION_MP4VTT;
        bs8 bs8Var = this.o;
        if (h31Var == null) {
            o1a o1aVar = this.v;
            o1aVar.getClass();
            o1aVar.setPositionUs(j);
            try {
                o1a o1aVar2 = this.v;
                o1aVar2.getClass();
                this.y = (h31) o1aVar2.dequeueOutputBuffer();
            } catch (SubtitleDecoderException e) {
                hw6.X("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.u, e);
                w();
                A();
                o1a o1aVar3 = this.v;
                o1aVar3.getClass();
                o1aVar3.release();
                this.v = null;
                this.t = 0;
                this.s = true;
                ox3 ox3Var = this.u;
                ox3Var.getClass();
                bs8Var.getClass();
                String str4 = ox3Var.l;
                int i2 = ox3Var.D;
                List list = ox3Var.n;
                if (str4 != null) {
                    switch (str4) {
                        case "application/dvbsubs":
                            m33Var3 = new m33(list);
                            break;
                        case "application/pgs":
                            wp7Var2 = new wp7();
                            this.v = wp7Var2;
                            return;
                        case "application/x-mp4-vtt":
                            wp7Var2 = new m33();
                            this.v = wp7Var2;
                            return;
                        case "text/vtt":
                            wp7Var2 = new rrb();
                            this.v = wp7Var2;
                            return;
                        case "application/x-quicktime-tx3g":
                            m33Var3 = new sla(list);
                            break;
                        case "text/x-ssa":
                            m33Var3 = new ct9(list);
                            break;
                        case "application/x-mp4-cea-608":
                        case "application/cea-608":
                            wp7Var2 = new w21(str4, i2);
                            this.v = wp7Var2;
                            return;
                        case "text/x-exoplayer-cues":
                            wp7Var2 = new fr0();
                            this.v = wp7Var2;
                            return;
                        case "application/cea-708":
                            m33Var3 = new d31(i2, list);
                            break;
                        case "application/x-subrip":
                            wp7Var2 = new m0a();
                            this.v = wp7Var2;
                            return;
                        case "application/ttml+xml":
                            wp7Var2 = new ila();
                            this.v = wp7Var2;
                            return;
                    }
                    wp7Var2 = m33Var3;
                    this.v = wp7Var2;
                    return;
                }
                zg0.p(jl5.h("Attempted to create decoder for unsupported MIME type: ", str4));
                return;
            }
        }
        String str5 = "Attempted to create decoder for unsupported MIME type: ";
        b72 b72Var2 = b72Var;
        if (this.f != 2) {
            return;
        }
        if (this.x != null) {
            long jX = x();
            z = false;
            while (jX <= j) {
                this.z++;
                jX = x();
                z = true;
            }
        } else {
            z = false;
        }
        h31 h31Var2 = this.y;
        if (h31Var2 == null) {
            str = str5;
            j3 = j;
        } else {
            if (h31Var2.e(4)) {
                if (!z && x() == Long.MAX_VALUE) {
                    if (this.t == 2) {
                        A();
                        o1a o1aVar4 = this.v;
                        o1aVar4.getClass();
                        o1aVar4.release();
                        this.v = null;
                        this.t = 0;
                        this.s = true;
                        ox3 ox3Var2 = this.u;
                        ox3Var2.getClass();
                        bs8Var.getClass();
                        String str6 = ox3Var2.l;
                        z = z;
                        int i3 = ox3Var2.D;
                        List list2 = ox3Var2.n;
                        if (str6 != null) {
                            switch (str6.hashCode()) {
                                case -1351681404:
                                    str = str5;
                                    if (!str6.equals(MimeTypes.APPLICATION_DVBSUBS)) {
                                        b2 = -1;
                                    } else {
                                        b2 = 0;
                                    }
                                    break;
                                case -1248334819:
                                    str = str5;
                                    if (!str6.equals(MimeTypes.APPLICATION_PGS)) {
                                        b2 = -1;
                                    } else {
                                        b2 = 1;
                                    }
                                    break;
                                case -1026075066:
                                    str = str5;
                                    if (!str6.equals(MimeTypes.APPLICATION_MP4VTT)) {
                                        b2 = -1;
                                    } else {
                                        b2 = 2;
                                    }
                                    break;
                                case -1004728940:
                                    str = str5;
                                    if (!str6.equals(MimeTypes.TEXT_VTT)) {
                                        b2 = -1;
                                    } else {
                                        b2 = 3;
                                    }
                                    break;
                                case 691401887:
                                    str = str5;
                                    if (!str6.equals(MimeTypes.APPLICATION_TX3G)) {
                                        b2 = -1;
                                    } else {
                                        b2 = 4;
                                    }
                                    break;
                                case 822864842:
                                    str = str5;
                                    if (!str6.equals(MimeTypes.TEXT_SSA)) {
                                        b2 = -1;
                                    } else {
                                        b2 = 5;
                                    }
                                    break;
                                case 930165504:
                                    str = str5;
                                    if (!str6.equals(MimeTypes.APPLICATION_MP4CEA608)) {
                                        b2 = -1;
                                    } else {
                                        b2 = 6;
                                    }
                                    break;
                                case 1201784583:
                                    str = str5;
                                    if (!str6.equals("text/x-exoplayer-cues")) {
                                        b2 = -1;
                                    } else {
                                        b2 = 7;
                                    }
                                    break;
                                case 1566015601:
                                    str = str5;
                                    if (!str6.equals(MimeTypes.APPLICATION_CEA608)) {
                                        b2 = -1;
                                    } else {
                                        b2 = 8;
                                    }
                                    break;
                                case 1566016562:
                                    str = str5;
                                    if (!str6.equals(MimeTypes.APPLICATION_CEA708)) {
                                        b2 = -1;
                                    } else {
                                        b2 = 9;
                                    }
                                    break;
                                case 1668750253:
                                    str = str5;
                                    if (!str6.equals(MimeTypes.APPLICATION_SUBRIP)) {
                                        b2 = -1;
                                    } else {
                                        b2 = 10;
                                    }
                                    break;
                                case 1693976202:
                                    str = str5;
                                    if (!str6.equals(MimeTypes.APPLICATION_TTML)) {
                                        b2 = -1;
                                    } else {
                                        b2 = 11;
                                    }
                                    break;
                                default:
                                    str = str5;
                                    b2 = -1;
                                    break;
                            }
                            switch (b2) {
                                case 0:
                                    m33Var2 = new m33(list2);
                                    this.v = m33Var2;
                                    break;
                                case 1:
                                    m33Var2 = new wp7();
                                    this.v = m33Var2;
                                    break;
                                case 2:
                                    m33Var2 = new m33();
                                    this.v = m33Var2;
                                    break;
                                case 3:
                                    m33Var2 = new rrb();
                                    this.v = m33Var2;
                                    break;
                                case 4:
                                    m33Var2 = new sla(list2);
                                    this.v = m33Var2;
                                    break;
                                case 5:
                                    m33Var2 = new ct9(list2);
                                    this.v = m33Var2;
                                    break;
                                case 6:
                                case 8:
                                    m33Var2 = new w21(str6, i3);
                                    this.v = m33Var2;
                                    break;
                                case 7:
                                    m33Var2 = new fr0();
                                    this.v = m33Var2;
                                    break;
                                case 9:
                                    m33Var2 = new d31(i3, list2);
                                    this.v = m33Var2;
                                    break;
                                case 10:
                                    m33Var2 = new m0a();
                                    this.v = m33Var2;
                                    break;
                                case 11:
                                    m33Var2 = new ila();
                                    this.v = m33Var2;
                                    break;
                                default:
                                    str5 = str;
                                    break;
                            }
                            return;
                        }
                        zg0.p(jl5.h(str5, str6));
                        return;
                    }
                    A();
                    this.r = true;
                }
                str = str5;
            } else {
                z = z;
                str = str5;
                if (h31Var2.c <= j) {
                    h31 h31Var3 = this.x;
                    if (h31Var3 != null) {
                        h31Var3.g();
                    }
                    j3 = j;
                    this.z = h31Var2.getNextEventTimeIndex(j3);
                    this.x = h31Var2;
                    this.y = null;
                    z = true;
                }
            }
            j3 = j;
        }
        if (z) {
            this.x.getClass();
            int nextEventTimeIndex = this.x.getNextEventTimeIndex(j3);
            h31 h31Var4 = this.x;
            cx1 cx1Var = new cx1(this.x.getCues(j3), y(nextEventTimeIndex == 0 ? h31Var4.c : nextEventTimeIndex == -1 ? h31Var4.getEventTime(h31Var4.getEventTimeCount() - 1) : h31Var4.getEventTime(nextEventTimeIndex - 1)));
            Handler handler = this.m;
            if (handler != null) {
                handler.obtainMessage(0, cx1Var).sendToTarget();
            } else {
                z(cx1Var);
            }
        } else {
            str3 = MimeTypes.APPLICATION_MP4VTT;
            str2 = MimeTypes.APPLICATION_MP4CEA608;
        }
        if (this.t == 2) {
            return;
        }
        while (!this.q) {
            try {
                t1a t1aVar = this.w;
                if (t1aVar == null) {
                    o1a o1aVar5 = this.v;
                    o1aVar5.getClass();
                    t1aVar = (t1a) o1aVar5.dequeueInputBuffer();
                    if (t1aVar == null) {
                        return;
                    } else {
                        this.w = t1aVar;
                    }
                }
                if (this.t == 1) {
                    try {
                        t1aVar.b = 4;
                        o1a o1aVar6 = this.v;
                        o1aVar6.getClass();
                        o1aVar6.a(t1aVar);
                        this.w = null;
                        this.t = 2;
                        return;
                    } catch (SubtitleDecoderException e2) {
                        e = e2;
                    }
                } else {
                    b72Var2 = b72Var2;
                    int iP = p(b72Var2, t1aVar, 0);
                    if (iP == -4) {
                        c = 4;
                        try {
                            if (t1aVar.e(4)) {
                                this.q = true;
                                this.s = false;
                            } else {
                                ox3 ox3Var3 = (ox3) b72Var2.c;
                                if (ox3Var3 == null) {
                                    return;
                                }
                                t1aVar.f4162i = ox3Var3.p;
                                t1aVar.j();
                                this.s &= !t1aVar.e(1);
                            }
                            if (!this.s) {
                                o1a o1aVar7 = this.v;
                                o1aVar7.getClass();
                                o1aVar7.a(t1aVar);
                                this.w = null;
                            }
                        } catch (SubtitleDecoderException e3) {
                            e = e3;
                        }
                    } else {
                        b72Var2 = b72Var2;
                        if (iP == -3) {
                            return;
                        }
                    }
                }
            } catch (SubtitleDecoderException e4) {
                e = e4;
            }
            c = 4;
            hw6.X("TextRenderer", "Subtitle decoding failed. streamFormat=" + this.u, e);
            w();
            A();
            o1a o1aVar8 = this.v;
            o1aVar8.getClass();
            o1aVar8.release();
            this.v = null;
            this.t = 0;
            this.s = true;
            ox3 ox3Var4 = this.u;
            ox3Var4.getClass();
            bs8Var.getClass();
            String str7 = ox3Var4.l;
            int i4 = ox3Var4.D;
            List list3 = ox3Var4.n;
            if (str7 != null) {
                switch (str7.hashCode()) {
                    case -1351681404:
                        if (!str7.equals(MimeTypes.APPLICATION_DVBSUBS)) {
                            b = -1;
                        } else {
                            b = 0;
                        }
                        break;
                    case -1248334819:
                        if (!str7.equals(MimeTypes.APPLICATION_PGS)) {
                            b = -1;
                        } else {
                            b = 1;
                        }
                        break;
                    case -1026075066:
                        if (!str7.equals(str3)) {
                            b = -1;
                        } else {
                            b = 2;
                        }
                        break;
                    case -1004728940:
                        if (!str7.equals(MimeTypes.TEXT_VTT)) {
                            b = -1;
                        } else {
                            b = 3;
                        }
                        break;
                    case 691401887:
                        if (!str7.equals(MimeTypes.APPLICATION_TX3G)) {
                            b = -1;
                        } else {
                            b = c;
                        }
                        break;
                    case 822864842:
                        if (!str7.equals(MimeTypes.TEXT_SSA)) {
                            b = -1;
                        } else {
                            b = 5;
                        }
                        break;
                    case 930165504:
                        if (!str7.equals(str2)) {
                            b = -1;
                        } else {
                            b = 6;
                        }
                        break;
                    case 1201784583:
                        if (!str7.equals("text/x-exoplayer-cues")) {
                            b = -1;
                        } else {
                            b = 7;
                        }
                        break;
                    case 1566015601:
                        if (!str7.equals(MimeTypes.APPLICATION_CEA608)) {
                            b = -1;
                        } else {
                            b = 8;
                        }
                        break;
                    case 1566016562:
                        if (!str7.equals(MimeTypes.APPLICATION_CEA708)) {
                            b = -1;
                        } else {
                            b = 9;
                        }
                        break;
                    case 1668750253:
                        if (!str7.equals(MimeTypes.APPLICATION_SUBRIP)) {
                            b = -1;
                        } else {
                            b = 10;
                        }
                        break;
                    case 1693976202:
                        if (!str7.equals(MimeTypes.APPLICATION_TTML)) {
                            b = -1;
                        } else {
                            b = 11;
                        }
                        break;
                    default:
                        b = -1;
                        break;
                }
                switch (b) {
                    case 0:
                        m33Var = new m33(list3);
                        wp7Var = m33Var;
                        this.v = wp7Var;
                        break;
                    case 1:
                        wp7Var = new wp7();
                        this.v = wp7Var;
                        break;
                    case 2:
                        wp7Var = new m33();
                        this.v = wp7Var;
                        break;
                    case 3:
                        wp7Var = new rrb();
                        this.v = wp7Var;
                        break;
                    case 4:
                        m33Var = new sla(list3);
                        wp7Var = m33Var;
                        this.v = wp7Var;
                        break;
                    case 5:
                        m33Var = new ct9(list3);
                        wp7Var = m33Var;
                        this.v = wp7Var;
                        break;
                    case 6:
                    case 8:
                        wp7Var = new w21(str7, i4);
                        this.v = wp7Var;
                        break;
                    case 7:
                        wp7Var = new fr0();
                        this.v = wp7Var;
                        break;
                    case 9:
                        m33Var = new d31(i4, list3);
                        wp7Var = m33Var;
                        this.v = wp7Var;
                        break;
                    case 10:
                        wp7Var = new m0a();
                        this.v = wp7Var;
                        break;
                    case 11:
                        wp7Var = new ila();
                        this.v = wp7Var;
                        break;
                }
                return;
            }
            zg0.p(jl5.h(str, str7));
            return;
        }
    }

    @Override // defpackage.ug0
    public final int u(ox3 ox3Var) {
        this.o.getClass();
        String str = ox3Var.l;
        if (MimeTypes.TEXT_VTT.equals(str) || MimeTypes.TEXT_SSA.equals(str) || MimeTypes.APPLICATION_TTML.equals(str) || MimeTypes.APPLICATION_MP4VTT.equals(str) || MimeTypes.APPLICATION_SUBRIP.equals(str) || MimeTypes.APPLICATION_TX3G.equals(str) || MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_MP4CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str) || MimeTypes.APPLICATION_DVBSUBS.equals(str) || MimeTypes.APPLICATION_PGS.equals(str) || "text/x-exoplayer-cues".equals(str)) {
            return ug0.b(ox3Var.E == 0 ? 4 : 2, 0, 0);
        }
        return qk6.h(ox3Var.l) ? ug0.b(1, 0, 0) : ug0.b(0, 0, 0);
    }

    public final void w() {
        cx1 cx1Var = new cx1(ImmutableList.of(), y(this.C));
        Handler handler = this.m;
        if (handler != null) {
            handler.obtainMessage(0, cx1Var).sendToTarget();
        } else {
            z(cx1Var);
        }
    }

    public final long x() {
        if (this.z == -1) {
            return Long.MAX_VALUE;
        }
        this.x.getClass();
        if (this.z >= this.x.getEventTimeCount()) {
            return Long.MAX_VALUE;
        }
        return this.x.getEventTime(this.z);
    }

    public final long y(long j) {
        jna.h(j != C.TIME_UNSET);
        jna.h(this.B != C.TIME_UNSET);
        return j - this.B;
    }

    public final void z(cx1 cx1Var) {
        ImmutableList immutableList = cx1Var.a;
        mf3 mf3Var = this.n;
        mf3Var.a.l.d(27, new i52(immutableList, 2));
        sf3 sf3Var = mf3Var.a;
        sf3Var.d0 = cx1Var;
        sf3Var.l.d(27, new l52(cx1Var, 19));
    }
}
