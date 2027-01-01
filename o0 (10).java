package com.moloco.sdk.internal.ortb.model;

import defpackage.gc9;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@gc9
public final class o0 {

    @NotNull
    public static final n.b Companion = new n.b();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final a1 e;
    public final w0 f;
    public final q0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final y0 f1642h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final s0 f1643i;

    public /* synthetic */ o0(int i2, String str, String str2, String str3, String str4, a1 a1Var, w0 w0Var, q0 q0Var, y0 y0Var, s0 s0Var) {
        if ((i2 & 1) == 0) {
            this.a = null;
        } else {
            this.a = str;
        }
        if ((i2 & 2) == 0) {
            this.b = null;
        } else {
            this.b = str2;
        }
        if ((i2 & 4) == 0) {
            this.c = null;
        } else {
            this.c = str3;
        }
        if ((i2 & 8) == 0) {
            this.d = null;
        } else {
            this.d = str4;
        }
        if ((i2 & 16) == 0) {
            this.e = null;
        } else {
            this.e = a1Var;
        }
        if ((i2 & 32) == 0) {
            this.f = null;
        } else {
            this.f = w0Var;
        }
        if ((i2 & 64) == 0) {
            this.g = null;
        } else {
            this.g = q0Var;
        }
        if ((i2 & 128) == 0) {
            this.f1642h = null;
        } else {
            this.f1642h = y0Var;
        }
        if ((i2 & 256) == 0) {
            this.f1643i = null;
        } else {
            this.f1643i = s0Var;
        }
    }
}
