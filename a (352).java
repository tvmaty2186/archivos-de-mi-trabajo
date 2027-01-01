package com.google.android.exoplayer2.metadata;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.facebook.g0;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.ae6;
import defpackage.b72;
import defpackage.be6;
import defpackage.bs8;
import defpackage.iya;
import defpackage.jna;
import defpackage.l52;
import defpackage.mf3;
import defpackage.ox3;
import defpackage.sf3;
import defpackage.ug0;
import defpackage.y52;
import defpackage.zj6;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends ug0 implements Handler.Callback {
    public final bs8 m;
    public final mf3 n;
    public final Handler o;
    public final zj6 p;
    public jna q;
    public boolean r;
    public boolean s;
    public long t;
    public Metadata u;
    public long v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(mf3 mf3Var, Looper looper) {
        Handler handler;
        super(5);
        bs8 bs8Var = bs8.d;
        this.n = mf3Var;
        if (looper == null) {
            handler = null;
        } else {
            int i2 = iya.a;
            handler = new Handler(looper, this);
        }
        this.o = handler;
        this.m = bs8Var;
        this.p = new zj6(1);
        this.v = C.TIME_UNSET;
    }

    @Override // defpackage.ug0
    public final String e() {
        return "MetadataRenderer";
    }

    @Override // defpackage.ug0
    public final boolean g() {
        return this.s;
    }

    @Override // defpackage.ug0
    public final boolean h() {
        return true;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what == 0) {
            y((Metadata) message.obj);
            return true;
        }
        g0.e();
        return false;
    }

    @Override // defpackage.ug0
    public final void i() {
        this.u = null;
        this.q = null;
        this.v = C.TIME_UNSET;
    }

    @Override // defpackage.ug0
    public final void k(long j, boolean z) {
        this.u = null;
        this.r = false;
        this.s = false;
    }

    @Override // defpackage.ug0
    public final void o(ox3[] ox3VarArr, long j, long j2) {
        this.q = this.m.j(ox3VarArr[0]);
        Metadata metadata = this.u;
        if (metadata != null) {
            this.u = metadata.copyWithPresentationTimeUs((metadata.presentationTimeUs + this.v) - j2);
        }
        this.v = j2;
    }

    @Override // defpackage.ug0
    public final void q(long j, long j2) {
        boolean z = true;
        while (z) {
            if (!this.r && this.u == null) {
                zj6 zj6Var = this.p;
                zj6Var.g();
                b72 b72Var = this.b;
                b72Var.o();
                int iP = p(b72Var, zj6Var, 0);
                if (iP == -4) {
                    if (zj6Var.e(4)) {
                        this.r = true;
                    } else {
                        zj6Var.f4743i = this.t;
                        zj6Var.j();
                        jna jnaVar = this.q;
                        int i2 = iya.a;
                        Metadata metadataO = jnaVar.o(zj6Var);
                        if (metadataO != null) {
                            ArrayList arrayList = new ArrayList(metadataO.length());
                            w(metadataO, arrayList);
                            if (!arrayList.isEmpty()) {
                                this.u = new Metadata(x(zj6Var.f), arrayList);
                            }
                        }
                    }
                } else if (iP == -5) {
                    ox3 ox3Var = (ox3) b72Var.c;
                    ox3Var.getClass();
                    this.t = ox3Var.p;
                }
            }
            Metadata metadata = this.u;
            if (metadata == null || metadata.presentationTimeUs > x(j)) {
                z = false;
            } else {
                Metadata metadata2 = this.u;
                Handler handler = this.o;
                if (handler != null) {
                    handler.obtainMessage(0, metadata2).sendToTarget();
                } else {
                    y(metadata2);
                }
                this.u = null;
                z = true;
            }
            if (this.r && this.u == null) {
                this.s = true;
            }
        }
    }

    @Override // defpackage.ug0
    public final int u(ox3 ox3Var) {
        if (this.m.m(ox3Var)) {
            return ug0.b(ox3Var.E == 0 ? 4 : 2, 0, 0);
        }
        return ug0.b(0, 0, 0);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0043  */
    public final void w(Metadata metadata, ArrayList arrayList) {
        for (int i2 = 0; i2 < metadata.length(); i2++) {
            ox3 wrappedMetadataFormat = metadata.get(i2).getWrappedMetadataFormat();
            if (wrappedMetadataFormat != null) {
                bs8 bs8Var = this.m;
                if (bs8Var.m(wrappedMetadataFormat)) {
                    jna jnaVarJ = bs8Var.j(wrappedMetadataFormat);
                    byte[] wrappedMetadataBytes = metadata.get(i2).getWrappedMetadataBytes();
                    wrappedMetadataBytes.getClass();
                    zj6 zj6Var = this.p;
                    zj6Var.g();
                    zj6Var.i(wrappedMetadataBytes.length);
                    zj6Var.d.put(wrappedMetadataBytes);
                    zj6Var.j();
                    Metadata metadataO = jnaVarJ.o(zj6Var);
                    if (metadataO != null) {
                        w(metadataO, arrayList);
                    }
                } else {
                    arrayList.add(metadata.get(i2));
                }
            } else {
                arrayList.add(metadata.get(i2));
            }
        }
    }

    public final long x(long j) {
        jna.h(j != C.TIME_UNSET);
        jna.h(this.v != C.TIME_UNSET);
        return j - this.v;
    }

    public final void y(Metadata metadata) {
        mf3 mf3Var = this.n;
        sf3 sf3Var = mf3Var.a;
        be6 be6Var = sf3Var.i0;
        y52 y52Var = sf3Var.l;
        ae6 ae6VarA = be6Var.a();
        for (int i2 = 0; i2 < metadata.length(); i2++) {
            metadata.get(i2).populateMediaMetadata(ae6VarA);
        }
        sf3Var.i0 = new be6(ae6VarA);
        be6 be6VarB = sf3Var.b();
        if (!be6VarB.equals(sf3Var.P)) {
            sf3Var.P = be6VarB;
            y52Var.c(14, new l52(mf3Var, 21));
        }
        y52Var.c(28, new l52(metadata, 22));
        y52Var.b();
    }
}
