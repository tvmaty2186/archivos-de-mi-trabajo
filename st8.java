package defpackage;

import com.google.gson.GsonBuilder;
import com.newleaf.app.android.victor.util.GsonUtil$DefaultDoubleDeserializer;
import com.newleaf.app.android.victor.util.GsonUtil$DefaultIntegerDeserializer;
import com.newleaf.app.android.victor.util.GsonUtil$DefaultLongDeserializer;
import java.net.Proxy;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import okhttp3.internal.Util;
import retrofit2.ExceptionCallAdapterFactory;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class st8 {
    public static final st8 b;
    public Retrofit a;

    static {
        st8 st8Var = new st8();
        st8Var.b();
        b = st8Var;
    }

    public final Retrofit a() {
        if (this.a == null) {
            b();
        }
        return this.a;
    }

    public final void b() {
        id7 id7Var = new id7();
        id7Var.f = false;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeUnit.getClass();
        id7Var.x = Util.checkDuration("timeout", 15000L, timeUnit);
        id7Var.e = new p57(15);
        pt8 pt8Var = new pt8(this, 0);
        pt8 pt8Var2 = new pt8(this, 1);
        pt8 pt8Var3 = new pt8();
        ArrayList arrayList = id7Var.c;
        arrayList.add(pt8Var);
        arrayList.add(pt8Var3);
        arrayList.add(pt8Var2);
        arrayList.add(qs0.b);
        id7Var.c(Proxy.NO_PROXY);
        jd7 jd7Var = new jd7(id7Var);
        Retrofit.Builder builder = new Retrofit.Builder();
        builder.baseUrl("https://rs-perf-dta.reelshort.com/");
        builder.callFactory(new rt8(jd7Var));
        builder.addCallAdapterFactory(ExceptionCallAdapterFactory.INSTANCE.create());
        GsonBuilder gsonBuilder = new GsonBuilder();
        GsonUtil$DefaultIntegerDeserializer gsonUtil$DefaultIntegerDeserializer = new GsonUtil$DefaultIntegerDeserializer();
        Class<?> cls = Integer.TYPE;
        GsonBuilder gsonBuilderRegisterTypeHierarchyAdapter = gsonBuilder.registerTypeHierarchyAdapter(cls, gsonUtil$DefaultIntegerDeserializer).registerTypeHierarchyAdapter(cls, new GsonUtil$DefaultIntegerDeserializer());
        GsonUtil$DefaultDoubleDeserializer gsonUtil$DefaultDoubleDeserializer = new GsonUtil$DefaultDoubleDeserializer();
        Class<?> cls2 = Double.TYPE;
        GsonBuilder gsonBuilderRegisterTypeHierarchyAdapter2 = gsonBuilderRegisterTypeHierarchyAdapter.registerTypeHierarchyAdapter(cls2, gsonUtil$DefaultDoubleDeserializer).registerTypeHierarchyAdapter(cls2, new GsonUtil$DefaultDoubleDeserializer());
        GsonUtil$DefaultLongDeserializer gsonUtil$DefaultLongDeserializer = new GsonUtil$DefaultLongDeserializer();
        Class<?> cls3 = Long.TYPE;
        builder.addConverterFactory(GsonConverterFactory.create(gsonBuilderRegisterTypeHierarchyAdapter2.registerTypeHierarchyAdapter(cls3, gsonUtil$DefaultLongDeserializer).registerTypeHierarchyAdapter(cls3, new GsonUtil$DefaultLongDeserializer()).create()));
        this.a = builder.build();
    }
}
