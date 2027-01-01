package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.profile.store.StoreVipOption;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class xua extends QuickMultiTypeViewHolder2 {
    public final /* synthetic */ Function0 a;
    public final /* synthetic */ Function0 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;
    public final /* synthetic */ String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f4592h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f4593i;
    public final /* synthetic */ String j;
    public final /* synthetic */ boolean k;
    public final /* synthetic */ int l;
    public final /* synthetic */ Function0 m;
    public final /* synthetic */ Function0 n;
    public final /* synthetic */ Function1 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xua(ds5 ds5Var, Function0 function0, Function0 function1, String str, String str2, String str3, String str4, String str5, String str6, int i2, String str7, boolean z, int i3, Function0 function2, Function0 function3, Function1 function4) {
        super(ds5Var, 0, R.layout.item_layout_vip_list_v3);
        this.a = function0;
        this.b = function1;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.f4592h = str6;
        this.f4593i = i2;
        this.j = str7;
        this.k = z;
        this.l = i3;
        this.m = function2;
        this.n = function3;
        this.o = function4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, StoreVipOption storeVipOption) {
        holder.getClass();
        storeVipOption.getClass();
        AppCompatTextView appCompatTextView = ((ra5) holder.getDataBinding()).r;
        String str = this.c;
        c6b.g(appCompatTextView, str);
        c6b.g(((ra5) holder.getDataBinding()).s, this.d);
        AppCompatTextView appCompatTextView2 = ((ra5) holder.getDataBinding()).t;
        String str2 = this.e;
        c6b.g(appCompatTextView2, str2);
        int i2 = 8;
        if (str2 != null && str2.length() != 0) {
            AppCompatTextView appCompatTextView3 = ((ra5) holder.getDataBinding()).s;
            appCompatTextView3.getClass();
            appCompatTextView3.setVisibility(8);
        }
        ImageView imageView = ((ra5) holder.getDataBinding()).q;
        imageView.getClass();
        if (str != null && str.length() != 0) {
            i2 = 0;
        }
        imageView.setVisibility(i2);
        ((ra5) holder.getDataBinding()).u.h(storeVipOption.getVipList(), this.f, this.g, this.f4592h, this.f4593i, this.j, this.k, this.l, this.m, this.n, this.o);
        super.onBindViewHolder(holder, storeVipOption);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        Function0 function0 = this.a;
        if (function0 != null) {
            goa.n(function0, ((ra5) holderOnCreateViewHolder.getDataBinding()).r);
            goa.n(function0, ((ra5) holderOnCreateViewHolder.getDataBinding()).q);
        }
        ((ra5) holderOnCreateViewHolder.getDataBinding()).u.addOnScrollListener(new wua(this.b));
        return holderOnCreateViewHolder;
    }
}
