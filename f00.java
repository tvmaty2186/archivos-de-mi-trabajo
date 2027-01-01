package defpackage;

import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class f00 implements ql6 {
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;

    public f00(Resources resources, ql6 ql6Var) {
        this.a = 2;
        this.c = resources;
        this.b = ql6Var;
    }

    @Override // defpackage.ql6
    public final pl6 a(Object obj, int i2, int i3, ih7 ih7Var) {
        hl3 hl3Var;
        pl6 pl6VarA;
        Uri uri;
        int i4 = this.a;
        Object obj2 = this.b;
        Object obj3 = this.c;
        switch (i4) {
            case 0:
                Uri uri2 = (Uri) obj;
                String strSubstring = uri2.toString().substring(22);
                tb7 tb7Var = new tb7(uri2);
                AssetManager assetManager = (AssetManager) obj2;
                switch (((e00) obj3).a) {
                    case 0:
                        hl3Var = new hl3(assetManager, strSubstring, 0);
                        break;
                    default:
                        hl3Var = new hl3(assetManager, strSubstring, 1);
                        break;
                }
                return new pl6(tb7Var, hl3Var);
            case 1:
                ArrayList arrayList = (ArrayList) obj2;
                int size = arrayList.size();
                ArrayList arrayList2 = new ArrayList(size);
                ll5 ll5Var = null;
                for (int i5 = 0; i5 < size; i5++) {
                    ql6 ql6Var = (ql6) arrayList.get(i5);
                    if (ql6Var.b(obj) && (pl6VarA = ql6Var.a(obj, i2, i3, ih7Var)) != null) {
                        ll5Var = pl6VarA.a;
                        arrayList2.add(pl6VarA.c);
                    }
                }
                if (arrayList2.isEmpty() || ll5Var == null) {
                    return null;
                }
                return new pl6(ll5Var, new cq6(arrayList2, (l38) obj3));
            default:
                Integer num = (Integer) obj;
                Resources resources = (Resources) obj3;
                try {
                    uri = Uri.parse("android.resource://" + resources.getResourcePackageName(num.intValue()) + '/' + resources.getResourceTypeName(num.intValue()) + '/' + resources.getResourceEntryName(num.intValue()));
                    break;
                } catch (Resources.NotFoundException unused) {
                    uri = null;
                }
                if (uri == null) {
                    return null;
                }
                return ((ql6) obj2).a(uri, i2, i3, ih7Var);
        }
    }

    @Override // defpackage.ql6
    public final boolean b(Object obj) {
        switch (this.a) {
            case 0:
                Uri uri = (Uri) obj;
                return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
            case 1:
                ArrayList arrayList = (ArrayList) this.b;
                int size = arrayList.size();
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        return false;
                    }
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    if (((ql6) obj2).b(obj)) {
                        return true;
                    }
                }
                break;
            default:
                return true;
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return "MultiModelLoader{modelLoaders=" + Arrays.toString(((ArrayList) this.b).toArray()) + '}';
            default:
                return super.toString();
        }
    }

    public /* synthetic */ f00(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }
}
