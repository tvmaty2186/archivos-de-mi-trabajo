package io.adjoe.core.net;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class m7 extends Lambda implements Function1 {
    public final /* synthetic */ String a;
    public final /* synthetic */ n7 b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m7(String str, n7 n7Var, Function1 function1, String str2) {
        super(1);
        this.a = str;
        this.b = n7Var;
        this.c = function1;
        this.d = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Activity activity = (Activity) obj;
        activity.getClass();
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setPackage("com.android.vending");
        Uri uri = Uri.parse(this.a);
        uri.getClass();
        intent.setData(uri);
        try {
            if (intent.resolveActivity(this.b.a.getPackageManager()) != null) {
                activity.startActivityForResult(intent, 0);
                this.c.invoke(Boolean.TRUE);
            } else {
                n7 n7Var = this.b;
                this.c.invoke(Boolean.valueOf(yf.b(n7Var.a, this.d)));
            }
        } catch (ActivityNotFoundException unused) {
            n7 n7Var2 = this.b;
            this.c.invoke(Boolean.valueOf(yf.b(n7Var2.a, this.d)));
        }
        return Unit.a;
    }
}
