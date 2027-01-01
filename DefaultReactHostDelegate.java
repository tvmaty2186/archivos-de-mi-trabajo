package com.facebook.react.defaults;

import com.facebook.jni.annotations.DoNotStrip;
import com.facebook.react.runtime.JSRuntimeFactory;
import com.facebook.react.runtime.hermes.HermesInstance;
import defpackage.b72;
import defpackage.zn5;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@DoNotStrip
@Metadata(d1 = {"\u0000\u0006\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000¨\u0006\u0001"}, d2 = {"Lcom/facebook/react/defaults/DefaultReactHostDelegate;", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DefaultReactHostDelegate {
    public final zn5 a;
    public final List b;
    public final JSRuntimeFactory c;
    public final Function1 d;
    public final b72 e;

    public DefaultReactHostDelegate(String str, zn5 zn5Var, ArrayList arrayList, HermesInstance hermesInstance, Function1 function1, b72 b72Var) {
        this.a = zn5Var;
        this.b = arrayList;
        this.c = hermesInstance;
        this.d = function1;
        this.e = b72Var;
    }
}
