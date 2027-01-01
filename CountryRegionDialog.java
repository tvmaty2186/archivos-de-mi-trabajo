package com.newleaf.app.android.victor.login.phone.dialog;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import defpackage.dd1;
import defpackage.goa;
import defpackage.kt1;
import defpackage.ll2;
import defpackage.lt1;
import defpackage.op0;
import defpackage.qd0;
import defpackage.qh;
import defpackage.rv;
import defpackage.s8a;
import defpackage.z69;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/login/phone/dialog/CountryRegionDialog;", "Lcom/newleaf/app/android/victor/dialog/BaseBottomDialog;", "Lll2;", "<init>", "()V", "ll4", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CountryRegionDialog extends BaseBottomDialog<ll2> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public List f2132h = EmptyList.INSTANCE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public s8a f2133i;

    public CountryRegionDialog() {
        this.e = false;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void q() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("selected_code") : null;
        if (string == null) {
            string = "";
        }
        List<kt1> list = this.f2132h;
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        for (kt1 kt1Var : list) {
            boolean zB = Intrinsics.b(kt1Var.b, string);
            String str = kt1Var.a;
            String str2 = kt1Var.b;
            int i2 = kt1Var.c;
            str.getClass();
            str2.getClass();
            arrayList.add(new kt1(str, str2, i2, zB));
        }
        this.f2132h = arrayList;
        ll2 ll2Var = (ll2) this.c;
        if (ll2Var != null) {
            MaxHeightRecyclerView maxHeightRecyclerView = ll2Var.r;
            goa.n(new qd0(this, 27), ll2Var.q);
            maxHeightRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
            maxHeightRecyclerView.e(z69.a(56.0f));
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(this.f2132h);
            observableListMultiTypeAdapter.register(kt1.class, (ItemViewDelegate) new lt1(this, getViewLifecycleOwner()));
            maxHeightRecyclerView.setAdapter(observableListMultiTypeAdapter);
            View view = ll2Var.d;
            view.getClass();
            if (!view.isLaidOut() || view.isLayoutRequested()) {
                view.addOnLayoutChangeListener(new qh(this, 6));
            } else {
                u();
            }
        }
        m(false);
        rv.Y(this, new op0(this, 21));
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.dialog_phone_country_region;
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void p() {
    }
}
