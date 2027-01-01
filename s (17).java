package androidx.fragment.app;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import defpackage.af8;
import defpackage.f04;
import defpackage.j2b;
import defpackage.l04;
import defpackage.u14;
import defpackage.yz0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class s implements LayoutInflater.Factory2 {
    public final w a;

    public s(w wVar) {
        this.a = wVar;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        boolean zIsAssignableFrom;
        y yVarG;
        boolean zEquals = FragmentContainerView.class.getName().equals(str);
        w wVar = this.a;
        if (zEquals) {
            return new FragmentContainerView(context, attributeSet, wVar);
        }
        if ("fragment".equals(str)) {
            String attributeValue = attributeSet.getAttributeValue(null, "class");
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, af8.a);
            if (attributeValue == null) {
                attributeValue = typedArrayObtainStyledAttributes.getString(0);
            }
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(1, -1);
            String string = typedArrayObtainStyledAttributes.getString(2);
            typedArrayObtainStyledAttributes.recycle();
            if (attributeValue != null) {
                try {
                    zIsAssignableFrom = Fragment.class.isAssignableFrom(q.a(context.getClassLoader(), attributeValue));
                } catch (ClassNotFoundException unused) {
                    zIsAssignableFrom = false;
                }
                if (zIsAssignableFrom) {
                    int id = view != null ? view.getId() : 0;
                    if (id == -1 && resourceId == -1 && string == null) {
                        throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Must specify unique android:id, android:tag, or have a parent with an id for " + attributeValue);
                    }
                    Fragment fragmentC = resourceId != -1 ? wVar.C(resourceId) : null;
                    if (fragmentC == null && string != null) {
                        fragmentC = wVar.D(string);
                    }
                    if (fragmentC == null && id != -1) {
                        fragmentC = wVar.C(id);
                    }
                    if (fragmentC == null) {
                        q qVarH = wVar.H();
                        context.getClassLoader();
                        fragmentC = Fragment.instantiate(((l04) qVarH).b.w.b, attributeValue, null);
                        fragmentC.mFromLayout = true;
                        fragmentC.mFragmentId = resourceId != 0 ? resourceId : id;
                        fragmentC.mContainerId = id;
                        fragmentC.mTag = string;
                        fragmentC.mInLayout = true;
                        fragmentC.mFragmentManager = wVar;
                        f04 f04Var = wVar.w;
                        fragmentC.mHost = f04Var;
                        fragmentC.onInflate((Context) f04Var.b, attributeSet, fragmentC.mSavedFragmentState);
                        yVarG = wVar.a(fragmentC);
                        if (w.J(2)) {
                            fragmentC.toString();
                            Integer.toHexString(resourceId);
                        }
                    } else {
                        if (fragmentC.mInLayout) {
                            throw new IllegalArgumentException(attributeSet.getPositionDescription() + ": Duplicate id 0x" + Integer.toHexString(resourceId) + ", tag " + string + ", or parent id 0x" + Integer.toHexString(id) + " with another fragment for " + attributeValue);
                        }
                        fragmentC.mInLayout = true;
                        fragmentC.mFragmentManager = wVar;
                        f04 f04Var2 = wVar.w;
                        fragmentC.mHost = f04Var2;
                        fragmentC.onInflate((Context) f04Var2.b, attributeSet, fragmentC.mSavedFragmentState);
                        yVarG = wVar.g(fragmentC);
                        if (w.J(2)) {
                            fragmentC.toString();
                            Integer.toHexString(resourceId);
                        }
                    }
                    ViewGroup viewGroup = (ViewGroup) view;
                    u14.e(fragmentC, viewGroup);
                    fragmentC.mContainer = viewGroup;
                    yVarG.i();
                    yVarG.h();
                    View view2 = fragmentC.mView;
                    if (view2 == null) {
                        j2b.h(yz0.h("Fragment ", attributeValue, " did not create a view."));
                        return null;
                    }
                    if (resourceId != 0) {
                        view2.setId(resourceId);
                    }
                    if (fragmentC.mView.getTag() == null) {
                        fragmentC.mView.setTag(string);
                    }
                    fragmentC.mView.addOnAttachStateChangeListener(new r(this, yVarG));
                    return fragmentC.mView;
                }
            }
        }
        return null;
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
