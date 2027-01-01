package com.vungle.ads.internal.network.converters;

import com.vungle.ads.internal.network.j;
import defpackage.a51;
import defpackage.dn8;
import defpackage.f94;
import defpackage.fj5;
import defpackage.iy4;
import defpackage.ky9;
import defpackage.l8c;
import defpackage.mq5;
import defpackage.u51;
import java.io.IOException;
import java.io.InputStream;
import kotlin.reflect.KType;
import kotlin.text.Charsets;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.json.internal.WriteMode;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class d implements a {
    public static final fj5 b = mq5.a(c.a);
    public final KType a;

    public d(KType kType) {
        kType.getClass();
        this.a = kType;
    }

    @Override // com.vungle.ads.internal.network.converters.a
    public final Object a(j jVar) throws IOException {
        try {
            InputStream inputStreamByteStream = jVar.byteStream();
            if (inputStreamByteStream == null) {
                jVar.close();
                return null;
            }
            fj5 fj5Var = b;
            KSerializer kSerializerH = f94.H(fj5.d.b, this.a);
            fj5Var.getClass();
            iy4 iy4Var = new iy4();
            iy4Var.a = new u51(inputStreamByteStream, Charsets.UTF_8);
            try {
                dn8 dn8Var = new dn8(iy4Var, a51.c.g(16384));
                try {
                    Object objZ = new ky9(fj5Var, WriteMode.OBJ, dn8Var, kSerializerH.getDescriptor(), null).z(kSerializerH);
                    dn8Var.o();
                    dn8Var.I();
                    iy4Var.f0();
                    jVar.close();
                    return objZ;
                } catch (Throwable th) {
                    dn8Var.I();
                    throw th;
                }
            } catch (Throwable th2) {
                iy4Var.f0();
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                l8c.b(jVar, th3);
                throw th4;
            }
        }
    }
}
