package defpackage;

import android.app.Person;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.crazymaple.reelshort.novel.read.activity.NovelActivity;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.uimanager.UIConstantsProviderBinding;
import com.google.android.exoplayer2.PlaybackException;
import com.newleaf.app.android.victor.R;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.lang.invoke.MethodHandles;
import java.net.ProtocolException;
import java.util.Map;
import kotlin.KotlinNothingValueException;
import kotlin.Pair;
import kotlin.collections.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class l57 implements ud7, hi3, lc2, ju0, qea, UIConstantsProviderBinding.DefaultEventTypesProvider {
    public final /* synthetic */ int a;

    public /* synthetic */ l57(int i2) {
        this.a = i2;
    }

    public static /* bridge */ /* synthetic */ Person e(Object obj) {
        return (Person) obj;
    }

    public static /* bridge */ /* synthetic */ Class f() {
        return MethodHandles.Lookup.class;
    }

    public static /* bridge */ /* synthetic */ MethodHandles.Lookup h(Object obj) {
        return (MethodHandles.Lookup) obj;
    }

    public static /* synthetic */ void j() {
        throw new KotlinNothingValueException();
    }

    public static /* synthetic */ void k(int i2, String str) {
        throw new IllegalStateException((str + i2).toString());
    }

    public static /* synthetic */ void l(int i2, StringBuilder sb) {
        sb.append(i2);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public static /* synthetic */ void m(long j, long j2, Object obj, String str) throws IOException {
        throw new IOException(str + j + obj + j2);
    }

    public static /* synthetic */ void n(Object obj) {
        throw new IllegalArgumentException(String.valueOf(obj));
    }

    public static /* synthetic */ void o(Object obj, int i2, Object obj2, Object obj3) {
        throw new IllegalStateException(("Expected " + obj + ((Object) " for key: ") + i2 + obj2 + obj3 + ((Object) " instead.")).toString());
    }

    public static /* synthetic */ void p(Object obj, Object obj2, Object obj3, Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append(obj);
        sb.append(obj2);
        sb.append(obj3);
        throw new IllegalStateException(sb.toString(), th);
    }

    public static /* synthetic */ void q(Object obj, String str) {
        throw new IllegalStateException((str + obj).toString());
    }

    public static /* synthetic */ void r(String str) throws FileNotFoundException {
        throw new FileNotFoundException(str);
    }

    public static /* synthetic */ void s(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException(str + obj + obj2 + obj3);
    }

    public static /* synthetic */ void t(String str, Object obj, Object obj2, Throwable th) {
        throw new IllegalArgumentException(str + obj + obj2, th);
    }

    public static /* synthetic */ void u(Object obj, String str) {
        throw new IllegalArgumentException(str + obj + '.');
    }

    public static /* synthetic */ void v(String str) throws ProtocolException {
        throw new ProtocolException(str);
    }

    public static /* synthetic */ void x(String str, Object obj, Object obj2, Object obj3) {
        throw new IllegalArgumentException((str + obj + obj2 + obj3).toString());
    }

    public static /* synthetic */ void y(String str) {
        throw new JSApplicationIllegalArgumentException(str);
    }

    @Override // defpackage.ju0
    public ku0 b(Bundle bundle) {
        ku0 xn7Var;
        switch (this.a) {
            case 10:
                jna.d(bundle.getInt(Integer.toString(0, 36), -1) == 1);
                float f = bundle.getFloat(Integer.toString(1, 36), -1.0f);
                return f == -1.0f ? new xn7() : new xn7(f);
            case 13:
                return new PlaybackException(bundle);
            default:
                int i2 = bundle.getInt(Integer.toString(0, 36), -1);
                if (i2 == 0) {
                    jna.d(bundle.getInt(Integer.toString(0, 36), -1) == 0);
                    return bundle.getBoolean(Integer.toString(1, 36), false) ? new ki4(bundle.getBoolean(Integer.toString(2, 36), false)) : new ki4();
                }
                if (i2 == 1) {
                    jna.d(bundle.getInt(Integer.toString(0, 36), -1) == 1);
                    float f2 = bundle.getFloat(Integer.toString(1, 36), -1.0f);
                    if (f2 == -1.0f) {
                        return new xn7();
                    }
                    xn7Var = new xn7(f2);
                } else {
                    if (i2 != 2) {
                        if (i2 == 3) {
                            jna.d(bundle.getInt(Integer.toString(0, 36), -1) == 3);
                            return bundle.getBoolean(Integer.toString(1, 36), false) ? new ica(bundle.getBoolean(Integer.toString(2, 36), false)) : new ica();
                        }
                        zg0.p(dv9.h("Unknown RatingType: ", i2));
                        return null;
                    }
                    jna.d(bundle.getInt(Integer.toString(0, 36), -1) == 2);
                    int i3 = bundle.getInt(Integer.toString(1, 36), 5);
                    float f3 = bundle.getFloat(Integer.toString(2, 36), -1.0f);
                    if (f3 != -1.0f) {
                        return new gu9(i3, f3);
                    }
                    xn7Var = new gu9(i3);
                }
                return xn7Var;
        }
    }

    @Override // defpackage.qea
    public void c(View view) {
        TextView textView = (TextView) view.findViewById(R.id.tv_content);
        if (textView != null) {
            w34.J(textView, new String[]{"#F0BB86", "#FFF5DA"}, 0);
        }
    }

    @Override // defpackage.hi3
    public bi3[] createExtractors() {
        switch (this.a) {
            case 5:
                return new bi3[]{new yc7()};
            default:
                return new bi3[]{new ac8()};
        }
    }

    @Override // defpackage.lc2
    public void g(tb8 tb8Var) {
        switch (this.a) {
            case 7:
                return;
            default:
                tb8Var.get().getClass();
                throw new ClassCastException();
        }
    }

    @Override // com.facebook.react.uimanager.UIConstantsProviderBinding.DefaultEventTypesProvider
    public NativeMap getDefaultEventTypes() {
        int i2 = ReactInstance.f938h;
        return Arguments.makeNativeMap((Map<String, ? extends Object>) b.h(new Pair("bubblingEventTypes", eoa.a), new Pair("directEventTypes", eoa.b)));
    }

    @Override // defpackage.ud7
    public ktb w(View view, ktb ktbVar) {
        int i2 = NovelActivity.E;
        view.getClass();
        wy4 wy4VarF = ktbVar.a.f(7);
        wy4VarF.getClass();
        z69.q(wy4VarF);
        view.setPadding(wy4VarF.a, 0, wy4VarF.c, 0);
        return ktbVar;
    }

    private final void d(tb8 tb8Var) {
    }
}
