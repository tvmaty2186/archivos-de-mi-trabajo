package com.moloco.sdk.internal.ortb.model;

import com.cicada.player.utils.webVtt.VttCssStyle;
import defpackage.d94;
import defpackage.gc9;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@gc9
public final class d {

    @NotNull
    public static final B$b Companion = new B$b();
    public final m a;
    public final m b;
    public final f c;
    public final com.moloco.sdk.internal.ortb.model.b d;
    public final f0 e;
    public final boolean f;
    public final u g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final o f1634h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final o0 f1635i;
    public final i0 j;
    public final q k;
    public final s l;
    public final g1 m;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class b {
        @NotNull
        public final KSerializer serializer() {
            return v.a;
        }
    }

    public d(int i2, m mVar, m mVar2, f fVar, com.moloco.sdk.internal.ortb.model.b bVar, f0 f0Var, boolean z, u uVar, o oVar, o0 o0Var, i0 i0Var, q qVar, s sVar, g1 g1Var) {
        if (42 != (i2 & 42)) {
            d94.R(i2, 42, c.b);
            throw null;
        }
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = mVar;
        }
        this.b = mVar2;
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = fVar;
        }
        this.d = bVar;
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = f0Var;
        }
        this.f = z;
        if ((i2 & 64) == 0) {
            this.g = null;
        } else {
            this.g = uVar;
        }
        if ((i2 & 128) == 0) {
            this.f1634h = null;
        } else {
            this.f1634h = oVar;
        }
        if ((i2 & 256) == 0) {
            this.f1635i = null;
        } else {
            this.f1635i = o0Var;
        }
        if ((i2 & 512) == 0) {
            this.j = null;
        } else {
            this.j = i0Var;
        }
        if ((i2 & 1024) == 0) {
            this.k = null;
        } else {
            this.k = qVar;
        }
        if ((i2 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) == 0) {
            this.l = null;
        } else {
            this.l = sVar;
        }
        if ((i2 & 4096) == 0) {
            this.m = null;
        } else {
            this.m = g1Var;
        }
    }

    public d(m mVar, m mVar2, f fVar, com.moloco.sdk.internal.ortb.model.b bVar, u uVar) {
        this.a = mVar;
        this.b = mVar2;
        this.c = fVar;
        this.d = bVar;
        this.e = null;
        this.f = true;
        this.g = uVar;
        this.f1634h = null;
        this.f1635i = null;
        this.j = null;
        this.k = null;
        this.l = null;
        this.m = null;
    }
}
