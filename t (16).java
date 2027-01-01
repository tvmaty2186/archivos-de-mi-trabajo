package androidx.fragment.app;

import androidx.activity.result.ActivityResult;
import defpackage.d54;
import defpackage.ha;
import defpackage.y9;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class t implements y9, d54 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.d54
    public Object apply(Object obj) {
        Fragment fragment = (Fragment) this.b;
        Object obj2 = fragment.mHost;
        return obj2 instanceof ha ? ((ha) obj2).getActivityResultRegistry() : fragment.requireActivity().getActivityResultRegistry();
    }

    @Override // defpackage.y9
    public void onActivityResult(Object obj) {
        int i2 = this.a;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                Map map = (Map) obj;
                w wVar = (w) obj2;
                String[] strArr = (String[]) map.keySet().toArray(new String[0]);
                ArrayList arrayList = new ArrayList(map.values());
                int[] iArr = new int[arrayList.size()];
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    iArr[i3] = ((Boolean) arrayList.get(i3)).booleanValue() ? 0 : -1;
                }
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo = (FragmentManager$LaunchedFragmentInfo) wVar.F.pollFirst();
                if (fragmentManager$LaunchedFragmentInfo != null) {
                    String str = fragmentManager$LaunchedFragmentInfo.a;
                    int i4 = fragmentManager$LaunchedFragmentInfo.b;
                    Fragment fragmentC = wVar.c.c(str);
                    if (fragmentC != null) {
                        fragmentC.onRequestPermissionsResult(i4, strArr, iArr);
                        break;
                    }
                }
                break;
            case 1:
                ActivityResult activityResult = (ActivityResult) obj;
                w wVar2 = (w) obj2;
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo2 = (FragmentManager$LaunchedFragmentInfo) wVar2.F.pollLast();
                if (fragmentManager$LaunchedFragmentInfo2 != null) {
                    String str2 = fragmentManager$LaunchedFragmentInfo2.a;
                    int i5 = fragmentManager$LaunchedFragmentInfo2.b;
                    Fragment fragmentC2 = wVar2.c.c(str2);
                    if (fragmentC2 != null) {
                        fragmentC2.onActivityResult(i5, activityResult.getResultCode(), activityResult.getData());
                        break;
                    }
                }
                break;
            default:
                ActivityResult activityResult2 = (ActivityResult) obj;
                w wVar3 = (w) obj2;
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo3 = (FragmentManager$LaunchedFragmentInfo) wVar3.F.pollFirst();
                if (fragmentManager$LaunchedFragmentInfo3 != null) {
                    String str3 = fragmentManager$LaunchedFragmentInfo3.a;
                    int i6 = fragmentManager$LaunchedFragmentInfo3.b;
                    Fragment fragmentC3 = wVar3.c.c(str3);
                    if (fragmentC3 != null) {
                        fragmentC3.onActivityResult(i6, activityResult2.getResultCode(), activityResult2.getData());
                        break;
                    }
                }
                break;
        }
    }
}
