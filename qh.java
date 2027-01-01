package defpackage;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.SearchView;
import com.crazymaple.reelshort.comic.catalog.ComicCatalogDialog;
import com.crazymaple.reelshort.common.dialog.BookIntroductionDialog;
import com.crazymaple.reelshort.novel.catalog.NovelCatalogDialog;
import com.facebook.react.views.view.ReactViewGroup;
import com.google.android.material.navigation.NavigationBarItemView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment;
import com.newleaf.app.android.victor.interackPlayer.dialog.InteractCatalogDialog;
import com.newleaf.app.android.victor.login.phone.dialog.AisVipActivateDialog;
import com.newleaf.app.android.victor.login.phone.dialog.CountryRegionDialog;
import com.newleaf.app.android.victor.player.dialog.CatalogDialog2;
import com.newleaf.app.android.victor.player.newunlock.VipListViewV2;
import com.newleaf.app.android.victor.player.newunlock.VipListViewV3;
import com.newleaf.app.android.victor.profile.redeemcode.RedeemCodeActivity;
import com.newleaf.app.android.victor.profile.setting.deleteaccount.v2.DeleteAccountConfirmDialog;
import com.newleaf.app.android.victor.profile.wallet.bill.dialog.BillRecordFilterDialog;
import com.newleaf.app.android.victor.view.XSlidingTabLayout3;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qh implements View.OnLayoutChangeListener {
    public final /* synthetic */ int a;
    public Object b;

    public /* synthetic */ qh() {
        this.a = 12;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        xb0 xb0Var;
        ReactViewGroup reactViewGroup;
        switch (this.a) {
            case 0:
                view.removeOnLayoutChangeListener(this);
                ((AisVipActivateDialog) this.b).u();
                break;
            case 1:
                view.removeOnLayoutChangeListener(this);
                ((BillRecordFilterDialog) this.b).u();
                break;
            case 2:
                view.removeOnLayoutChangeListener(this);
                ((BookIntroductionDialog) this.b).u();
                break;
            case 3:
                view.removeOnLayoutChangeListener(this);
                ((qp0) this.b).invoke();
                break;
            case 4:
                view.removeOnLayoutChangeListener(this);
                ((CatalogDialog2) this.b).u();
                break;
            case 5:
                view.removeOnLayoutChangeListener(this);
                ((ComicCatalogDialog) this.b).u();
                break;
            case 6:
                view.removeOnLayoutChangeListener(this);
                ((CountryRegionDialog) this.b).u();
                break;
            case 7:
                view.removeOnLayoutChangeListener(this);
                ((DeleteAccountConfirmDialog) this.b).u();
                break;
            case 8:
                view.removeOnLayoutChangeListener(this);
                EpisodeVoteChannelFragment episodeVoteChannelFragment = (EpisodeVoteChannelFragment) this.b;
                AppCompatTextView appCompatTextView = ((oz3) episodeVoteChannelFragment.k()).G;
                appCompatTextView.getClass();
                w34.J(appCompatTextView, new String[]{"#FFF1D9", "#FF9350"}, 1);
                AppCompatTextView appCompatTextView2 = ((oz3) episodeVoteChannelFragment.k()).H;
                appCompatTextView2.getClass();
                w34.J(appCompatTextView2, new String[]{"#FFF1D9", "#FF9350"}, 1);
                break;
            case 9:
                view.removeOnLayoutChangeListener(this);
                ((InteractCatalogDialog) this.b).u();
                break;
            case 10:
                NavigationBarItemView navigationBarItemView = (NavigationBarItemView) this.b;
                ImageView imageView = navigationBarItemView.n;
                if (imageView.getVisibility() == 0 && (xb0Var = navigationBarItemView.F) != null) {
                    Rect rect = new Rect();
                    imageView.getDrawingRect(rect);
                    xb0Var.setBounds(rect);
                    xb0Var.i(imageView, null);
                    break;
                }
                break;
            case 11:
                view.removeOnLayoutChangeListener(this);
                ((NovelCatalogDialog) this.b).u();
                break;
            case 12:
                view.getClass();
                ReactViewGroup reactViewGroup2 = (ReactViewGroup) this.b;
                if (reactViewGroup2 != null && reactViewGroup2.get_removeClippedSubviews() && (reactViewGroup = (ReactViewGroup) this.b) != null && reactViewGroup._removeClippedSubviews && reactViewGroup.getParent() != null) {
                    Rect rect2 = reactViewGroup.clippingRect;
                    if (rect2 != null) {
                        View[] viewArr = reactViewGroup.e;
                        if (viewArr == null) {
                            j2b.h("Required value was null.");
                        } else if (rect2.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()) != (!reactViewGroup.k(view, null))) {
                            reactViewGroup.d = true;
                            int i10 = reactViewGroup.allChildrenCount;
                            int i11 = 0;
                            for (int i12 = 0; i12 < i10; i12++) {
                                View view2 = viewArr[i12];
                                if (view2 == view) {
                                    reactViewGroup.q(rect2, i12, i11, null);
                                    break;
                                } else {
                                    if (reactViewGroup.k(view2, Integer.valueOf(i12))) {
                                        i11++;
                                    }
                                }
                            }
                            reactViewGroup.d = false;
                        }
                    } else {
                        j2b.h("Required value was null.");
                    }
                    break;
                }
                break;
            case 13:
                view.removeOnLayoutChangeListener(this);
                RedeemCodeActivity redeemCodeActivity = (RedeemCodeActivity) this.b;
                int i13 = RedeemCodeActivity.H;
                int[] iArr = new int[2];
                ((u9) redeemCodeActivity.C()).u.getLocationInWindow(iArr);
                int height = ((u9) redeemCodeActivity.C()).u.getHeight() + iArr[1];
                ((u9) redeemCodeActivity.C()).s.getLocationInWindow(iArr);
                int iE = (goa.e(8.0f) + height) - ((((u9) redeemCodeActivity.C()).s.getHeight() + iArr[1]) - ((u9) redeemCodeActivity.C()).s.getPaddingBottom());
                if (iE > 0) {
                    ((u9) redeemCodeActivity.C()).s.scrollBy(0, iE);
                }
                break;
            case 14:
                SearchView searchView = (SearchView) this.b;
                SearchView.SearchAutoComplete searchAutoComplete = searchView.p;
                View view3 = searchView.x;
                if (view3.getWidth() > 1) {
                    Resources resources = searchView.getContext().getResources();
                    int paddingLeft = searchView.r.getPaddingLeft();
                    Rect rect3 = new Rect();
                    boolean z = cfb.a;
                    boolean z2 = searchView.getLayoutDirection() == 1;
                    int dimensionPixelSize = searchView.M ? resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_text_padding_left) + resources.getDimensionPixelSize(R.dimen.abc_dropdownitem_icon_width) : 0;
                    searchAutoComplete.getDropDownBackground().getPadding(rect3);
                    int i14 = rect3.left;
                    searchAutoComplete.setDropDownHorizontalOffset(z2 ? -i14 : paddingLeft - (i14 + dimensionPixelSize));
                    searchAutoComplete.setDropDownWidth((((view3.getWidth() + rect3.left) + rect3.right) + dimensionPixelSize) - paddingLeft);
                }
                break;
            case 15:
                jfa jfaVar = (jfa) this.b;
                int[] iArr2 = new int[2];
                view.getLocationOnScreen(iArr2);
                jfaVar.K = iArr2[0];
                view.getWindowVisibleDisplayFrame(jfaVar.D);
                break;
            case 16:
                view.removeOnLayoutChangeListener(this);
                VipListViewV2 vipListViewV2 = (VipListViewV2) this.b;
                Function0 function0 = vipListViewV2.d;
                if (function0 != null) {
                    function0.invoke();
                }
                if (vipListViewV2.n) {
                    VipListViewV2.e(vipListViewV2);
                }
                break;
            case 17:
                view.removeOnLayoutChangeListener(this);
                VipListViewV3 vipListViewV3 = (VipListViewV3) this.b;
                Function0 function1 = vipListViewV3.e;
                if (function1 != null) {
                    function1.invoke();
                }
                if (vipListViewV3.o) {
                    VipListViewV3.g(vipListViewV3);
                }
                break;
            default:
                view.removeOnLayoutChangeListener(this);
                ((XSlidingTabLayout3) this.b).e();
                break;
        }
    }

    public /* synthetic */ qh(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }
}
