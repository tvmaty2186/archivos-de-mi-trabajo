package com.moloco.sdk.internal.ortb.model;

import defpackage.gc9;
import kotlinx.serialization.KSerializer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@gc9
public final class i {

    @NotNull
    public static final D$b Companion = new D$b();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f1637h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f1638i;
    public final String j;
    public final m0 k;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public final class b {
        @NotNull
        public final KSerializer serializer() {
            return e0.a;
        }
    }

    public /* synthetic */ i(int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, m0 m0Var) {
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
            this.e = str5;
        }
        if ((i2 & 32) == 0) {
            this.f = null;
        } else {
            this.f = str6;
        }
        if ((i2 & 64) == 0) {
            this.g = null;
        } else {
            this.g = str7;
        }
        if ((i2 & 128) == 0) {
            this.f1637h = null;
        } else {
            this.f1637h = str8;
        }
        if ((i2 & 256) == 0) {
            this.f1638i = null;
        } else {
            this.f1638i = str9;
        }
        if ((i2 & 512) == 0) {
            this.j = null;
        } else {
            this.j = str10;
        }
        if ((i2 & 1024) == 0) {
            this.k = null;
        } else {
            this.k = m0Var;
        }
    }
}
