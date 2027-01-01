package defpackage;

import android.R;
import android.content.res.TypedArray;
import android.os.Message;
import android.view.View;
import android.widget.CheckedTextView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.j;
import androidx.preference.Preference;
import androidx.viewpager.widget.ViewPager;
import com.facebook.share.widget.ShareButtonBase;
import com.flyco.tablayout.SegmentTabLayout;
import com.flyco.tablayout.SlidingTabLayout;
import com.google.android.material.internal.NavigationMenuItemView;
import com.google.android.material.navigation.NavigationBarItemView;
import com.google.android.material.navigation.NavigationBarMenuView;
import com.google.android.material.timepicker.l;
import com.google.common.collect.ImmutableList;
import io.bidmachine.iab.view.CloseableLayout;
import io.bidmachine.media3.ui.TrackSelectionView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class g5 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final Object b;

    public g5(sac sacVar) {
        this.a = 16;
        Objects.requireNonNull(sacVar);
        this.b = sacVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        Message message2;
        Message message3;
        int i2 = this.a;
        Message messageObtain = null;
        messageObtain = null;
        boolean z = true;
        Object obj = this.b;
        switch (i2) {
            case 0:
                ((x5) obj).a();
                break;
            case 1:
                ci ciVar = (ci) obj;
                if (view == ciVar.f446i && (message3 = ciVar.k) != null) {
                    messageObtain = Message.obtain(message3);
                } else if (view == ciVar.l && (message2 = ciVar.n) != null) {
                    messageObtain = Message.obtain(message2);
                } else if (view == ciVar.o && (message = ciVar.q) != null) {
                    messageObtain = Message.obtain(message);
                }
                if (messageObtain != null) {
                    messageObtain.sendToTarget();
                }
                ciVar.F.obtainMessage(1, ciVar.b).sendToTarget();
                break;
            case 2:
                hr0 hr0Var = (hr0) obj;
                if (hr0Var.k && hr0Var.isShowing()) {
                    if (!hr0Var.m) {
                        TypedArray typedArrayObtainStyledAttributes = hr0Var.getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
                        hr0Var.l = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                        hr0Var.m = true;
                    }
                    if (hr0Var.l) {
                        hr0Var.cancel();
                    }
                    break;
                }
                break;
            case 3:
                ab1 ab1Var = ((CloseableLayout) obj).e;
                if (ab1Var != null) {
                    ab1Var.c();
                }
                break;
            case 4:
                qh6 itemData = ((NavigationBarItemView) view).getItemData();
                NavigationBarMenuView navigationBarMenuView = (NavigationBarMenuView) obj;
                if (!navigationBarMenuView.E.r(itemData, navigationBarMenuView.D, 0)) {
                    itemData.setChecked(true);
                }
                break;
            case 5:
                NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) view;
                fy6 fy6Var = (fy6) obj;
                xx6 xx6Var = fy6Var.e;
                if (xx6Var != null) {
                    xx6Var.k = true;
                }
                qh6 itemData2 = navigationMenuItemView.getItemData();
                boolean zR = fy6Var.c.r(itemData2, fy6Var, 0);
                if (itemData2 != null && itemData2.isCheckable() && zR) {
                    fy6Var.e.b(itemData2);
                } else {
                    z = false;
                }
                xx6 xx6Var2 = fy6Var.e;
                if (xx6Var2 != null) {
                    xx6Var2.k = false;
                }
                if (z) {
                    fy6Var.e(false);
                }
                break;
            case 6:
                ((be7) obj).a(view);
                break;
            case 7:
                ((mk7) obj).f.showPrivacyActivity();
                break;
            case 8:
                ((Preference) obj).i(view);
                break;
            case 9:
                int iIntValue = ((Integer) view.getTag()).intValue();
                SegmentTabLayout segmentTabLayout = (SegmentTabLayout) obj;
                if (segmentTabLayout.d != iIntValue) {
                    segmentTabLayout.setCurrentTab(iIntValue);
                    af7 af7Var = segmentTabLayout.M;
                    if (af7Var != null) {
                        af7Var.q(iIntValue);
                    }
                }
                break;
            case 10:
                ShareButtonBase shareButtonBase = (ShareButtonBase) obj;
                Set set = st1.a;
                if (!set.contains(this)) {
                    try {
                        int i3 = ShareButtonBase.m;
                        if (!set.contains(shareButtonBase)) {
                            try {
                                View.OnClickListener onClickListener = shareButtonBase.c;
                                if (onClickListener != null) {
                                    onClickListener.onClick(view);
                                }
                            } catch (Throwable th) {
                                st1.a(shareButtonBase, th);
                            }
                        }
                        shareButtonBase.getDialog().d(shareButtonBase.getShareContent());
                    } catch (Throwable th2) {
                        st1.a(this, th2);
                        return;
                    }
                    break;
                }
                break;
            case 11:
                SlidingTabLayout slidingTabLayout = (SlidingTabLayout) obj;
                int iIndexOfChild = slidingTabLayout.c.indexOfChild(view);
                if (iIndexOfChild != -1 && slidingTabLayout.b.getCurrentItem() != iIndexOfChild) {
                    boolean z2 = slidingTabLayout.N;
                    ViewPager viewPager = slidingTabLayout.b;
                    if (z2) {
                        viewPager.setCurrentItem(iIndexOfChild, false);
                    } else {
                        viewPager.setCurrentItem(iIndexOfChild);
                    }
                    af7 af7Var2 = slidingTabLayout.Q;
                    if (af7Var2 != null) {
                        af7Var2.q(iIndexOfChild);
                    }
                    break;
                }
                break;
            case 12:
                ((l) obj).a(((Integer) view.getTag(com.newleaf.app.android.victor.R.id.selection_type)).intValue());
                break;
            case 13:
                j jVar = ((Toolbar) obj).M;
                qh6 qh6Var = jVar != null ? jVar.b : null;
                if (qh6Var != null) {
                    qh6Var.collapseActionView();
                }
                break;
            case 14:
                TrackSelectionView trackSelectionView = (TrackSelectionView) obj;
                HashMap map = trackSelectionView.g;
                if (view == trackSelectionView.c) {
                    trackSelectionView.l = true;
                    map.clear();
                } else if (view == trackSelectionView.d) {
                    trackSelectionView.l = false;
                    map.clear();
                } else {
                    trackSelectionView.l = false;
                    Object tag = view.getTag();
                    tag.getClass();
                    pha phaVar = (pha) tag;
                    wha whaVar = phaVar.a;
                    uga ugaVar = whaVar.b;
                    int i4 = phaVar.b;
                    hha hhaVar = (hha) map.get(ugaVar);
                    if (hhaVar == null) {
                        if (!trackSelectionView.f3223i && map.size() > 0) {
                            map.clear();
                        }
                        map.put(ugaVar, new hha(ugaVar, ImmutableList.of(Integer.valueOf(i4))));
                    } else {
                        ArrayList arrayList = new ArrayList(hhaVar.b);
                        boolean zIsChecked = ((CheckedTextView) view).isChecked();
                        Object[] objArr = trackSelectionView.f3222h && whaVar.c;
                        if (objArr == false && (!trackSelectionView.f3223i || trackSelectionView.f.size() <= 1)) {
                            z = false;
                        }
                        if (zIsChecked && z) {
                            arrayList.remove(Integer.valueOf(i4));
                            if (arrayList.isEmpty()) {
                                map.remove(ugaVar);
                            } else {
                                map.put(ugaVar, new hha(ugaVar, arrayList));
                            }
                        } else if (!zIsChecked) {
                            if (objArr == true) {
                                arrayList.add(Integer.valueOf(i4));
                                map.put(ugaVar, new hha(ugaVar, arrayList));
                            } else {
                                map.put(ugaVar, new hha(ugaVar, ImmutableList.of(Integer.valueOf(i4))));
                            }
                        }
                    }
                }
                trackSelectionView.a();
                break;
            case 15:
                com.google.android.exoplayer2.ui.TrackSelectionView trackSelectionView2 = (com.google.android.exoplayer2.ui.TrackSelectionView) obj;
                HashMap map2 = trackSelectionView2.g;
                if (view == trackSelectionView2.c) {
                    trackSelectionView2.l = true;
                    map2.clear();
                } else if (view == trackSelectionView2.d) {
                    trackSelectionView2.l = false;
                    map2.clear();
                } else {
                    trackSelectionView2.l = false;
                    Object tag2 = view.getTag();
                    tag2.getClass();
                    qha qhaVar = (qha) tag2;
                    xha xhaVar = qhaVar.a;
                    vga vgaVar = xhaVar.b;
                    int i5 = qhaVar.b;
                    iha ihaVar = (iha) map2.get(vgaVar);
                    if (ihaVar == null) {
                        if (!trackSelectionView2.f983i && map2.size() > 0) {
                            map2.clear();
                        }
                        map2.put(vgaVar, new iha(vgaVar, ImmutableList.of(Integer.valueOf(i5))));
                    } else {
                        ArrayList arrayList2 = new ArrayList(ihaVar.b);
                        boolean zIsChecked2 = ((CheckedTextView) view).isChecked();
                        Object[] objArr2 = trackSelectionView2.f982h && xhaVar.c;
                        if (objArr2 == false && (!trackSelectionView2.f983i || trackSelectionView2.f.size() <= 1)) {
                            z = false;
                        }
                        if (zIsChecked2 && z) {
                            arrayList2.remove(Integer.valueOf(i5));
                            if (arrayList2.isEmpty()) {
                                map2.remove(vgaVar);
                            } else {
                                map2.put(vgaVar, new iha(vgaVar, arrayList2));
                            }
                        } else if (!zIsChecked2) {
                            if (objArr2 == true) {
                                arrayList2.add(Integer.valueOf(i5));
                                map2.put(vgaVar, new iha(vgaVar, arrayList2));
                            } else {
                                map2.put(vgaVar, new iha(vgaVar, ImmutableList.of(Integer.valueOf(i5))));
                            }
                        }
                    }
                }
                trackSelectionView2.a();
                break;
            default:
                ((sac) obj).c();
                break;
        }
    }

    public /* synthetic */ g5(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }
}
