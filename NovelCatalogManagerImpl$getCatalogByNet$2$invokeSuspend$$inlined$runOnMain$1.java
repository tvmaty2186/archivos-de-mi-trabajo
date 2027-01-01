package com.crazymaple.reelshort.common.catalogmanager;

import android.util.SparseArray;
import com.crazymaple.reelshort.common.bean.BookCatalog;
import com.crazymaple.reelshort.common.bean.BookCatalogsEntity;
import com.crazymaple.reelshort.common.bean.BookInfoEntity;
import com.newleaf.app.android.victor.base.BaseResp;
import defpackage.dv9;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rv;
import defpackage.ws1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.crazymaple.reelshort.common.catalogmanager.NovelCatalogManagerImpl$getCatalogByNet$2$invokeSuspend$$inlined$runOnMain$1", f = "NovelCatalogManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class NovelCatalogManagerImpl$getCatalogByNet$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId$inlined;
    final /* synthetic */ String $chapterId$inlined;
    final /* synthetic */ Integer $pageIndex$inlined;
    final /* synthetic */ BaseResp $resp$inlined;
    final /* synthetic */ Function2 $successCallback$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NovelCatalogManagerImpl$getCatalogByNet$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, b bVar, String str, String str2, Integer num, BaseResp baseResp, Function2 function2) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$bookId$inlined = str;
        this.$chapterId$inlined = str2;
        this.$pageIndex$inlined = num;
        this.$resp$inlined = baseResp;
        this.$successCallback$inlined = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NovelCatalogManagerImpl$getCatalogByNet$2$invokeSuspend$$inlined$runOnMain$1 novelCatalogManagerImpl$getCatalogByNet$2$invokeSuspend$$inlined$runOnMain$1 = new NovelCatalogManagerImpl$getCatalogByNet$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$bookId$inlined, this.$chapterId$inlined, this.$pageIndex$inlined, this.$resp$inlined, this.$successCallback$inlined);
        novelCatalogManagerImpl$getCatalogByNet$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return novelCatalogManagerImpl$getCatalogByNet$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NovelCatalogManagerImpl$getCatalogByNet$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iIntValue;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        b bVar = this.this$0;
        String str = this.$bookId$inlined;
        String str2 = this.$chapterId$inlined;
        Integer num = this.$pageIndex$inlined;
        BookCatalogsEntity bookCatalogsEntity = (BookCatalogsEntity) this.$resp$inlined.data;
        String str3 = bVar.c;
        SparseArray sparseArray = bVar.d;
        BookInfoEntity bookInfo = bookCatalogsEntity != null ? bookCatalogsEntity.getBookInfo() : null;
        if (bookInfo != null) {
            BookInfoEntity bookInfoEntity = (BookInfoEntity) bVar.b;
            if (bookInfoEntity != null && bookInfoEntity.getMenuVersion() != bookInfo.getMenuVersion()) {
                sparseArray.clear();
                BookInfoEntity bookInfoEntity2 = (BookInfoEntity) bVar.b;
                Integer numValueOf = bookInfoEntity2 != null ? Integer.valueOf(bookInfoEntity2.getMenuVersion()) : null;
                rv.S(str3, "NovelCatalogManagerImpl  Catalog change clear cacheoldVersion=" + numValueOf + "  newVersion=" + bookInfo.getMenuVersion());
            }
            bVar.b = bookInfo;
        }
        List<BookCatalog> chaptersInfo = bookCatalogsEntity != null ? bookCatalogsEntity.getChaptersInfo() : null;
        if (chaptersInfo != null && (!chaptersInfo.isEmpty())) {
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                Integer numValueOf2 = bookInfo != null ? Integer.valueOf(bookInfo.getCurrentPage()) : null;
                iIntValue = numValueOf2 != null ? numValueOf2.intValue() : 0;
            }
            StringBuilder sbO = dv9.o("NovelCatalogManagerImpl requestCatalog bookId=", str, "   chapterId=", str2, "   pageIndex=");
            sbO.append(num);
            sbO.append("   realPage=");
            sbO.append(iIntValue);
            sbO.append(" ");
            rv.S(str3, sbO.toString());
            if (sparseArray.indexOfKey(iIntValue) < 0) {
                sparseArray.put(iIntValue, chaptersInfo);
            }
        }
        Function2 function2 = this.$successCallback$inlined;
        if (function2 != null) {
            BookCatalogsEntity bookCatalogsEntity2 = (BookCatalogsEntity) this.$resp$inlined.data;
            BookInfoEntity bookInfo2 = bookCatalogsEntity2 != null ? bookCatalogsEntity2.getBookInfo() : null;
            BookCatalogsEntity bookCatalogsEntity3 = (BookCatalogsEntity) this.$resp$inlined.data;
            function2.invoke(bookInfo2, bookCatalogsEntity3 != null ? bookCatalogsEntity3.getChaptersInfo() : null);
        }
        return Unit.a;
    }
}
