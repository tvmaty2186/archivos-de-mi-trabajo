package com.bytedance.sdk.component.lud.zb.sya.ycx.ycx;

import com.bytedance.sdk.component.lud.sya;
import com.bytedance.sdk.component.utils.jc;
import com.vungle.ads.internal.protos.Sdk;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb implements sya {
    private int ycx;
    private ycx zb;

    public zb(File file, long j) {
        int i2 = (int) j;
        this.ycx = i2;
        this.zb = ycx.ycx(i2, file);
    }

    @Override // com.bytedance.sdk.component.lud.ycx
    /* JADX INFO: renamed from: sya, reason: merged with bridge method [inline-methods] */
    public boolean zb(String str) {
        try {
            InputStream inputStreamYcx = this.zb.ycx(str);
            boolean z = inputStreamYcx != null;
            jc.ycx(inputStreamYcx);
            return z;
        } catch (Throwable th) {
            try {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImEQ8RW", "a+8quRGpSsiVRMN5hQKrC1rtJZA=", "WOEjgQK1Z9Q=", Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE);
                th.getMessage();
                return false;
            } finally {
                jc.ycx(null);
            }
        }
    }

    @Override // com.bytedance.sdk.component.lud.ycx
    public boolean ycx(String str, byte[] bArr) {
        ycx ycxVar = this.zb;
        if (ycxVar == null || bArr == null || str == null) {
            return false;
        }
        return ycxVar.ycx(str, bArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.bytedance.sdk.component.lud.ycx
    /* JADX INFO: renamed from: zb, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public byte[] ycx(String str) throws Throwable {
        ?? r8;
        ?? r7;
        InputStream inputStreamYcx;
        ByteArrayOutputStream byteArrayOutputStream;
        ycx ycxVar = this.zb;
        if (ycxVar != null) {
            try {
                if (str != null) {
                    try {
                        inputStreamYcx = ycxVar.ycx(str);
                        if (inputStreamYcx != null) {
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    byte[] bArr = new byte[1024];
                                    while (true) {
                                        int i2 = inputStreamYcx.read(bArr);
                                        if (i2 == -1) {
                                            break;
                                        }
                                        byteArrayOutputStream.write(bArr, 0, i2);
                                    }
                                } catch (IOException e) {
                                    e = e;
                                    inputStreamYcx = inputStreamYcx;
                                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImEQ8RW", "a+8quRGpSsiVRMN5hQKrC1rtJZA=", "XOs5", 103);
                                }
                            } catch (IOException e2) {
                                e = e2;
                                byteArrayOutputStream = null;
                                inputStreamYcx = inputStreamYcx;
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pV6AulAC0bImEQ8RW", "a+8quRGpSsiVRMN5hQKrC1rtJZA=", "XOs5", 103);
                            } catch (Throwable th) {
                                th = th;
                                r8 = 0;
                                r7 = inputStreamYcx;
                                jc.ycx(r7);
                                jc.ycx(r8);
                                throw th;
                            }
                        } else {
                            byteArrayOutputStream = null;
                        }
                        if (byteArrayOutputStream != null) {
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            jc.ycx(inputStreamYcx);
                            jc.ycx(byteArrayOutputStream);
                            return byteArray;
                        }
                    } catch (IOException e3) {
                        e = e3;
                        inputStreamYcx = null;
                        byteArrayOutputStream = null;
                    } catch (Throwable th2) {
                        r8 = 0;
                        th = th2;
                        r7 = 0;
                    }
                    jc.ycx(inputStreamYcx);
                    jc.ycx(byteArrayOutputStream);
                    return null;
                }
            } catch (Throwable th3) {
                th = th3;
                r7 = ycxVar;
                r8 = str;
            }
        }
        return null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.sdk.component.lud.sya
    public InputStream ycx(String str) {
        ycx ycxVar = this.zb;
        if (ycxVar == null) {
            return null;
        }
        return ycxVar.ycx(str);
    }
}
