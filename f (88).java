package com.moloco.sdk.internal.publisher.nativead;

import android.util.Base64;
import com.moloco.sdk.internal.ortb.model.z;
import com.moloco.sdk.internal.publisher.nativead.model.g;
import com.moloco.sdk.internal.services.p;
import com.moloco.sdk.publisher.AdFormatType;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.p0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.q;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.s;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.t;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.i;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f {
    public final Object a;
    public Object b;
    public Object c;
    public Object d;
    public final Object e;
    public final Object f;

    public f() throws NoSuchAlgorithmException {
        this.a = kotlin.a.b(new com.facebook.imageformat.d(21));
        this.b = kotlin.a.b(new com.facebook.imageformat.d(22));
        Lazy lazyB = kotlin.a.b(new com.facebook.imageformat.d(23));
        this.c = lazyB;
        this.d = kotlin.a.b(new com.facebook.imageformat.d(24));
        KeyGenerator keyGenerator = KeyGenerator.getInstance((String) lazyB.getValue());
        keyGenerator.init(256);
        this.e = new SecretKeySpec(keyGenerator.generateKey().getEncoded(), (String) lazyB.getValue());
        this.f = kotlin.a.b(new com.facebook.imageformat.d(25));
    }

    public byte[] a(String str) throws BadPaddingException, NoSuchPaddingException, InvalidKeySpecException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException {
        str.getClass();
        SecretKeySpec secretKeySpec = (SecretKeySpec) this.e;
        byte[] encoded = secretKeySpec.getEncoded();
        encoded.getClass();
        encoded.getClass();
        str.getClass();
        Cipher cipher = Cipher.getInstance((String) ((Lazy) this.b).getValue());
        PublicKey publicKeyGeneratePublic = KeyFactory.getInstance((String) ((Lazy) this.a).getValue()).generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
        publicKeyGeneratePublic.getClass();
        cipher.init(1, publicKeyGeneratePublic);
        byte[] bArrDoFinal = cipher.doFinal(secretKeySpec.getEncoded());
        bArrDoFinal.getClass();
        return bArrDoFinal;
    }

    public f(i iVar, List list, List list2, List list3) {
        q qVar = new q();
        s sVarA = t.a();
        iVar.getClass();
        sVarA.getClass();
        this.a = iVar;
        this.b = list;
        this.c = list2;
        this.d = list3;
        this.e = qVar;
        this.f = sVarA;
    }

    public f(String str, z zVar, g gVar, p pVar, com.moloco.sdk.internal.services.events.a aVar, AdFormatType adFormatType, com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.f fVar, p0 p0Var, com.moloco.sdk.acm.recorder.b bVar) {
        str.getClass();
        zVar.getClass();
        gVar.getClass();
        adFormatType.getClass();
        bVar.getClass();
        this.a = str;
        this.b = zVar;
        this.c = gVar;
        this.d = p0Var;
        this.e = c0.d(null, pVar, aVar, new com.moloco.sdk.acm.services.d(zVar, 4), new com.moloco.sdk.acm.services.d(this, 5), adFormatType, bVar, null, 1632);
        this.f = new e(gVar.c, gVar.d, fVar);
    }
}
