package defpackage;

import android.util.Log;
import com.bumptech.glide.Registry$MissingComponentException;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.engine.a;
import com.bumptech.glide.load.engine.b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class w32 {
    public final Class a;
    public final List b;
    public final ww8 c;
    public final l38 d;
    public final String e;

    public w32(Class cls, Class cls2, Class cls3, List list, ww8 ww8Var, l38 l38Var) {
        this.a = cls;
        this.b = list;
        this.c = ww8Var;
        this.d = l38Var;
        this.e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c9  */
    public final fw8 a(int i2, int i3, u12 u12Var, ih7 ih7Var, j8c j8cVar) {
        fw8 fw8VarTransform;
        via viaVar;
        EncodeStrategy encodeStrategyG;
        mw8 mw8VarA;
        fw8 fw8Var;
        boolean z;
        boolean z2;
        Object b12Var;
        l38 l38Var = this.d;
        Object objE = l38Var.e();
        in7.q(objE, "Argument must not be null");
        List list = (List) objE;
        try {
            fw8 fw8VarB = b(u12Var, i2, i3, ih7Var, list);
            l38Var.d(list);
            b bVar = (b) j8cVar.b;
            DataSource dataSource = (DataSource) j8cVar.a;
            v32 v32Var = bVar.a;
            Class<?> cls = fw8VarB.get().getClass();
            if (dataSource != DataSource.RESOURCE_DISK_CACHE) {
                via viaVarE = v32Var.e(cls);
                viaVar = viaVarE;
                fw8VarTransform = viaVarE.transform(bVar.f719h, fw8VarB, bVar.l, bVar.m);
            } else {
                fw8VarTransform = fw8VarB;
                viaVar = null;
            }
            if (!fw8VarB.equals(fw8VarTransform)) {
                fw8VarB.recycle();
            }
            if (v32Var.c.a().d.a(fw8VarTransform.a()) != null) {
                mw8VarA = v32Var.c.a().d.a(fw8VarTransform.a());
                if (mw8VarA == null) {
                    final Class clsA = fw8VarTransform.a();
                    throw new Registry$MissingComponentException(clsA) { // from class: com.bumptech.glide.Registry$NoResultEncoderAvailableException
                        {
                            super("Failed to find result encoder for resource class: " + clsA + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
                        }
                    };
                }
                encodeStrategyG = mw8VarA.g(bVar.o);
            } else {
                encodeStrategyG = EncodeStrategy.NONE;
                mw8VarA = null;
            }
            ll5 ll5Var = bVar.v;
            ArrayList arrayListB = v32Var.b();
            int size = arrayListB.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    fw8Var = null;
                    z = false;
                    break;
                }
                fw8Var = null;
                if (((pl6) arrayListB.get(i4)).a.equals(ll5Var)) {
                    z = true;
                    break;
                }
                i4++;
            }
            switch (bVar.n.a) {
                case 0:
                case 1:
                    z2 = false;
                    break;
                case 2:
                    if (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    break;
                default:
                    if (((!z && dataSource == DataSource.DATA_DISK_CACHE) || dataSource == DataSource.LOCAL) && encodeStrategyG == EncodeStrategy.TRANSFORMED) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    break;
            }
            if (z2) {
                if (mw8VarA == null) {
                    final Class<?> cls2 = fw8VarTransform.get().getClass();
                    throw new Registry$MissingComponentException(cls2) { // from class: com.bumptech.glide.Registry$NoResultEncoderAvailableException
                        {
                            super("Failed to find result encoder for resource class: " + cls2 + ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.");
                        }
                    };
                }
                int i5 = a.c[encodeStrategyG.ordinal()];
                if (i5 == 1) {
                    b12Var = new b12(bVar.v, bVar.f720i);
                } else {
                    if (i5 != 2) {
                        ho3.g(encodeStrategyG, "Unknown strategy: ");
                        return fw8Var;
                    }
                    b12Var = new hw8(v32Var.c.a, bVar.v, bVar.f720i, bVar.l, bVar.m, viaVar, cls, bVar.o);
                }
                gy5 gy5Var = (gy5) gy5.e.e();
                gy5Var.d = false;
                gy5Var.c = 1;
                gy5Var.b = fw8VarTransform;
                mna mnaVar = bVar.f;
                mnaVar.c = b12Var;
                mnaVar.b = mw8VarA;
                mnaVar.d = gy5Var;
                fw8VarTransform = gy5Var;
            }
            return this.c.m(fw8VarTransform, ih7Var);
        } catch (Throwable th) {
            l38Var.d(list);
            throw th;
        }
    }

    public final fw8 b(u12 u12Var, int i2, int i3, ih7 ih7Var, List list) throws GlideException {
        List list2 = this.b;
        int size = list2.size();
        fw8 fw8VarA = null;
        for (int i4 = 0; i4 < size; i4++) {
            iw8 iw8Var = (iw8) list2.get(i4);
            try {
                if (iw8Var.b(u12Var.d(), ih7Var)) {
                    fw8VarA = iw8Var.a(u12Var.d(), i2, i3, ih7Var);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Objects.toString(iw8Var);
                }
                list.add(e);
            }
            if (fw8VarA != null) {
                break;
            }
        }
        if (fw8VarA != null) {
            return fw8VarA;
        }
        throw new GlideException(this.e, new ArrayList(list));
    }

    public final String toString() {
        return "DecodePath{ dataClass=" + this.a + ", decoders=" + this.b + ", transcoder=" + this.c + '}';
    }
}
