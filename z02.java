package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import com.newleaf.app.android.victor.R;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class z02 {
    public static final DataBinderMapperImpl a = new DataBinderMapperImpl();

    public static w7b a(View view) {
        boolean z = w7b.m;
        w7b w7bVar = view != null ? (w7b) view.getTag(R.id.dataBinding) : null;
        if (w7bVar != null) {
            return w7bVar;
        }
        Object tag = view.getTag();
        if (!(tag instanceof String)) {
            zg0.p("View is not a binding layout");
            return null;
        }
        DataBinderMapperImpl dataBinderMapperImpl = a;
        int iD = dataBinderMapperImpl.d((String) tag);
        if (iD != 0) {
            return dataBinderMapperImpl.b(iD, view);
        }
        zg0.p(y02.m(tag, "View is not a binding layout. Tag: "));
        return null;
    }

    public static w7b b(ViewGroup viewGroup, int i2, int i3) {
        int childCount = viewGroup.getChildCount();
        int i4 = childCount - i2;
        DataBinderMapperImpl dataBinderMapperImpl = a;
        if (i4 == 1) {
            return dataBinderMapperImpl.b(i3, viewGroup.getChildAt(childCount - 1));
        }
        View[] viewArr = new View[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            viewArr[i5] = viewGroup.getChildAt(i5 + i2);
        }
        return dataBinderMapperImpl.c(viewArr, i3);
    }

    public static w7b c(LayoutInflater layoutInflater, int i2, ViewGroup viewGroup, boolean z) {
        boolean z2 = viewGroup != null && z;
        return z2 ? b(viewGroup, z2 ? viewGroup.getChildCount() : 0, i2) : a.b(i2, layoutInflater.inflate(i2, viewGroup, z));
    }
}
