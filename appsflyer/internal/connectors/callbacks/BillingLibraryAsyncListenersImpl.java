package com.appsflyer.internal.connectors.callbacks;

import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.ProductDetailsResponseListener;
import com.android.billingclient.api.Purchase;
import com.android.billingclient.api.QueryProductDetailsResult;
import com.appsflyer.AFLogger;
import com.appsflyer.api.InAppPurchaseEvent;
import com.appsflyer.api.Store;
import com.appsflyer.api.SubscriptionPurchaseEvent;
import com.appsflyer.api.models.OneTimePurchaseOfferDetails;
import com.appsflyer.api.models.PricingPhases;
import com.appsflyer.api.models.SubscriptionOfferDetails;
import com.appsflyer.common.ExtentionsKt;
import com.appsflyer.exceptions.WrongProductTypeException;
import com.appsflyer.internal.connectors.BillingClientConnector;
import com.appsflyer.internal.db.PurchaseDatabaseHelper;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import defpackage.GwHwB5T50IfgSza8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\b\u0002\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ5\u0010\u0011\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0\u00100\u00102\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00062\u001e\u0010\u0013\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0\u00100\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J5\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00062\u001e\u0010\u0017\u001a\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0\u00100\u0010H\u0002¢\u0006\u0004\b\u0019\u0010\u0016J\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001f\u0010 J%\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0\u0010*\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b!\u0010\u0012R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#R\u001e\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010%R\u0018\u0010*\u001a\u00020'*\u00020&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)R\u0018\u0010*\u001a\u00020,*\u00020+8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010-R\u0018\u0010*\u001a\u00020/*\u00020.8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u00100¨\u00061"}, d2 = {"Lcom/appsflyer/internal/connectors/callbacks/BillingLibraryAsyncListenersImpl;", "Lcom/android/billingclient/api/ProductDetailsResponseListener;", "", "type", "Lcom/appsflyer/internal/connectors/BillingClientConnector$BillingUpdatesListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "Lcom/android/billingclient/api/Purchase;", "newPurchases", "", "isHistory", "<init>", "(Ljava/lang/String;Lcom/appsflyer/internal/connectors/BillingClientConnector$BillingUpdatesListener;Ljava/util/List;Z)V", "", "Lcom/android/billingclient/api/ProductDetails;", "productDetails", "", "filterProductDetails", "(Ljava/util/List;)Ljava/util/Map;", PurchaseDatabaseHelper.TABLE_NAME, "Lcom/appsflyer/api/InAppPurchaseEvent;", "getInAppPurchaseWrappers", "(Ljava/util/Map;)Ljava/util/List;", "subs", "Lcom/appsflyer/api/SubscriptionPurchaseEvent;", "getSubscriptionPurchaseWrappers", "Lcom/android/billingclient/api/BillingResult;", "billingResult", "Lcom/android/billingclient/api/QueryProductDetailsResult;", "productDetailsResult", "", "onProductDetailsResponse", "(Lcom/android/billingclient/api/BillingResult;Lcom/android/billingclient/api/QueryProductDetailsResult;)V", "mapProductDetailsToProductId", "Z", "Lcom/appsflyer/internal/connectors/BillingClientConnector$BillingUpdatesListener;", "Ljava/util/List;", "Ljava/lang/String;", "Lcom/android/billingclient/api/ProductDetails$OneTimePurchaseOfferDetails;", "Lcom/appsflyer/api/models/OneTimePurchaseOfferDetails;", "getWrapper", "(Lcom/android/billingclient/api/ProductDetails$OneTimePurchaseOfferDetails;)Lcom/appsflyer/api/models/OneTimePurchaseOfferDetails;", "wrapper", "Lcom/android/billingclient/api/ProductDetails$PricingPhase;", "Lcom/appsflyer/api/models/PricingPhases;", "(Lcom/android/billingclient/api/ProductDetails$PricingPhase;)Lcom/appsflyer/api/models/PricingPhases;", "Lcom/android/billingclient/api/ProductDetails$SubscriptionOfferDetails;", "Lcom/appsflyer/api/models/SubscriptionOfferDetails;", "(Lcom/android/billingclient/api/ProductDetails$SubscriptionOfferDetails;)Lcom/appsflyer/api/models/SubscriptionOfferDetails;", "purchase_prodRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBillingLibraryAsyncListenersImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BillingLibraryAsyncListenersImpl.kt\ncom/appsflyer/internal/connectors/callbacks/BillingLibraryAsyncListenersImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,163:1\n1855#2,2:164\n1855#2:166\n1855#2,2:167\n1856#2:169\n1179#2,2:173\n1253#2,2:175\n1549#2:177\n1620#2,3:178\n1256#2:181\n1179#2,2:186\n1253#2,4:188\n1549#2:193\n1620#2,3:194\n125#3:170\n152#3,2:171\n154#3:182\n125#3:183\n152#3,2:184\n154#3:192\n*S KotlinDebug\n*F\n+ 1 BillingLibraryAsyncListenersImpl.kt\ncom/appsflyer/internal/connectors/callbacks/BillingLibraryAsyncListenersImpl\n*L\n64#1:164,2\n87#1:166\n88#1:167,2\n87#1:169\n110#1:173,2\n110#1:175,2\n111#1:177\n111#1:178,3\n110#1:181\n129#1:186,2\n129#1:188,4\n145#1:193\n145#1:194,3\n108#1:170\n108#1:171,2\n108#1:182\n126#1:183\n126#1:184,2\n126#1:192\n*E\n"})
/* loaded from: classes.dex */
public final class BillingLibraryAsyncListenersImpl implements ProductDetailsResponseListener {
    private final boolean isHistory;

    @NotNull
    private final BillingClientConnector.BillingUpdatesListener listener;
    private final List<Purchase> newPurchases;

    @NotNull
    private final String type;

    /* JADX WARN: Multi-variable type inference failed */
    public BillingLibraryAsyncListenersImpl(@NotNull String type, @NotNull BillingClientConnector.BillingUpdatesListener listener, List<? extends Purchase> list, boolean z) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.type = type;
        this.listener = listener;
        this.newPurchases = list;
        this.isHistory = z;
    }

    private final Map<Purchase, Map<String, ProductDetails>> filterProductDetails(List<ProductDetails> productDetails) {
        List<String> products;
        Map<String, ProductDetails> mapMapProductDetailsToProductId = mapProductDetailsToProductId(productDetails);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<Purchase> list = this.newPurchases;
        if (list != null) {
            for (Purchase purchase : list) {
                if (purchase != null && (products = purchase.getProducts()) != null) {
                    Intrinsics.checkNotNullExpressionValue(products, "products");
                    for (String newPurchaseProductId : products) {
                        if (!mapMapProductDetailsToProductId.containsKey(newPurchaseProductId)) {
                            break;
                        }
                        if (linkedHashMap.containsKey(purchase)) {
                            Object obj = linkedHashMap.get(purchase);
                            Intrinsics.checkNotNull(obj);
                            Intrinsics.checkNotNullExpressionValue(newPurchaseProductId, "newPurchaseProductId");
                            ProductDetails productDetails2 = mapMapProductDetailsToProductId.get(newPurchaseProductId);
                            Intrinsics.checkNotNull(productDetails2);
                            ((Map) obj).put(newPurchaseProductId, productDetails2);
                        } else {
                            ProductDetails productDetails3 = mapMapProductDetailsToProductId.get(newPurchaseProductId);
                            Intrinsics.checkNotNull(productDetails3);
                            linkedHashMap.put(purchase, MapsKt.mutableMapOf(TuplesKt.to(newPurchaseProductId, productDetails3)));
                        }
                    }
                }
            }
        }
        return linkedHashMap;
    }

    private final List<InAppPurchaseEvent> getInAppPurchaseWrappers(Map<Purchase, ? extends Map<String, ProductDetails>> purchases) {
        OneTimePurchaseOfferDetails wrapper;
        ArrayList arrayList = new ArrayList(purchases.size());
        for (Map.Entry<Purchase, ? extends Map<String, ProductDetails>> entry : purchases.entrySet()) {
            Purchase key = entry.getKey();
            key.getPurchaseTime();
            Set<Map.Entry<String, ProductDetails>> setEntrySet = entry.getValue().entrySet();
            int iMapCapacity = MapsKt.mapCapacity(CollectionsKt.cI6eXgojI3ZT6ZT0K2Zvm(setEntrySet));
            if (iMapCapacity < 16) {
                iMapCapacity = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it.next();
                Object key2 = entry2.getKey();
                ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails = ((ProductDetails) entry2.getValue()).getOneTimePurchaseOfferDetails();
                if (oneTimePurchaseOfferDetails != null) {
                    Intrinsics.checkNotNullExpressionValue(oneTimePurchaseOfferDetails, "oneTimePurchaseOfferDetails");
                    wrapper = getWrapper(oneTimePurchaseOfferDetails);
                } else {
                    wrapper = null;
                }
                Pair pair = TuplesKt.to(key2, wrapper);
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            List<String> products = key.getProducts();
            Intrinsics.checkNotNullExpressionValue(products, "purchase.products");
            String purchaseToken = key.getPurchaseToken();
            Intrinsics.checkNotNullExpressionValue(purchaseToken, "purchase.purchaseToken");
            Store store = Store.GOOGLE;
            long purchaseTime = key.getPurchaseTime();
            String packageName = key.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "purchase.packageName");
            arrayList.add(new InAppPurchaseEvent(products, purchaseToken, store, purchaseTime, packageName, key.getQuantity(), linkedHashMap));
        }
        return arrayList;
    }

    private final List<SubscriptionPurchaseEvent> getSubscriptionPurchaseWrappers(Map<Purchase, ? extends Map<String, ProductDetails>> subs) {
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList(subs.size());
        for (Map.Entry<Purchase, ? extends Map<String, ProductDetails>> entry : subs.entrySet()) {
            Purchase key = entry.getKey();
            Set<Map.Entry<String, ProductDetails>> setEntrySet = entry.getValue().entrySet();
            int iMapCapacity = MapsKt.mapCapacity(CollectionsKt.cI6eXgojI3ZT6ZT0K2Zvm(setEntrySet));
            if (iMapCapacity < 16) {
                iMapCapacity = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iMapCapacity);
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it.next();
                Object key2 = entry2.getKey();
                List<ProductDetails.SubscriptionOfferDetails> subscriptionOfferDetails = ((ProductDetails) entry2.getValue()).getSubscriptionOfferDetails();
                if (subscriptionOfferDetails != null) {
                    Intrinsics.checkNotNullExpressionValue(subscriptionOfferDetails, "subscriptionOfferDetails");
                    arrayList = new ArrayList(CollectionsKt.cI6eXgojI3ZT6ZT0K2Zvm(subscriptionOfferDetails));
                    for (ProductDetails.SubscriptionOfferDetails offer : subscriptionOfferDetails) {
                        Intrinsics.checkNotNullExpressionValue(offer, "offer");
                        arrayList.add(getWrapper(offer));
                    }
                } else {
                    arrayList = null;
                }
                Pair pair = TuplesKt.to(key2, arrayList);
                linkedHashMap.put(pair.getFirst(), pair.getSecond());
            }
            List<String> products = key.getProducts();
            Intrinsics.checkNotNullExpressionValue(products, "purchase.products");
            String purchaseToken = key.getPurchaseToken();
            Intrinsics.checkNotNullExpressionValue(purchaseToken, "purchase.purchaseToken");
            arrayList2.add(new SubscriptionPurchaseEvent(products, purchaseToken, Store.GOOGLE, key.getPurchaseTime(), linkedHashMap));
        }
        return arrayList2;
    }

    private final SubscriptionOfferDetails getWrapper(ProductDetails.SubscriptionOfferDetails subscriptionOfferDetails) {
        String basePlanId = subscriptionOfferDetails.getBasePlanId();
        Intrinsics.checkNotNullExpressionValue(basePlanId, "basePlanId");
        String offerId = subscriptionOfferDetails.getOfferId();
        List<String> offerTags = subscriptionOfferDetails.getOfferTags();
        Intrinsics.checkNotNullExpressionValue(offerTags, "offerTags");
        String offerToken = subscriptionOfferDetails.getOfferToken();
        Intrinsics.checkNotNullExpressionValue(offerToken, "offerToken");
        List<ProductDetails.PricingPhase> pricingPhaseList = subscriptionOfferDetails.getPricingPhases().getPricingPhaseList();
        Intrinsics.checkNotNullExpressionValue(pricingPhaseList, "pricingPhases.pricingPhaseList");
        ArrayList arrayList = new ArrayList(CollectionsKt.cI6eXgojI3ZT6ZT0K2Zvm(pricingPhaseList));
        for (ProductDetails.PricingPhase it : pricingPhaseList) {
            Intrinsics.checkNotNullExpressionValue(it, "it");
            arrayList.add(getWrapper(it));
        }
        return new SubscriptionOfferDetails(basePlanId, offerId, offerTags, offerToken, arrayList);
    }

    private final Map<String, ProductDetails> mapProductDetailsToProductId(List<ProductDetails> list) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (ProductDetails productDetails : list) {
            if (Intrinsics.areEqual(productDetails.getProductType(), this.type)) {
                String productId = productDetails.getProductId();
                Intrinsics.checkNotNullExpressionValue(productId, "it.productId");
                linkedHashMap.put(productId, productDetails);
            } else {
                String strW1X7gbTWDJiGtMAuev = GwHwB5T50IfgSza8.w1X7gbTWDJiGtMAuev("[PurchaseConnector]: expected Product type of ", this.type, ", but received ", productDetails.getProductType());
                AFLogger.afErrorLog(strW1X7gbTWDJiGtMAuev, new WrongProductTypeException(strW1X7gbTWDJiGtMAuev));
            }
        }
        return linkedHashMap;
    }

    public void onProductDetailsResponse(@NotNull BillingResult billingResult, @NotNull QueryProductDetailsResult productDetailsResult) {
        Intrinsics.checkNotNullParameter(billingResult, "billingResult");
        Intrinsics.checkNotNullParameter(productDetailsResult, "productDetailsResult");
        List<ProductDetails> productDetailsList = productDetailsResult.getProductDetailsList();
        Intrinsics.checkNotNullExpressionValue(productDetailsList, "productDetailsResult.productDetailsList");
        try {
            if (billingResult.getResponseCode() == 0 && !productDetailsList.isEmpty()) {
                AFLogger.afDebugLog("[PurchaseConnector]: Received the following Product details:\n\ttype: " + this.type + "\n\tProduct Ids: " + CollectionsKt___CollectionsKt.joinToString$default(productDetailsList, ", ", null, null, 0, null, new Function1<ProductDetails, CharSequence>() { // from class: com.appsflyer.internal.connectors.callbacks.BillingLibraryAsyncListenersImpl.onProductDetailsResponse.1
                    @Override // kotlin.jvm.functions.Function1
                    @NotNull
                    public final CharSequence invoke(ProductDetails productDetails) {
                        String productId = productDetails.getProductId();
                        Intrinsics.checkNotNullExpressionValue(productId, "it.productId");
                        return productId;
                    }
                }, 30, null));
                Map<Purchase, Map<String, ProductDetails>> mapFilterProductDetails = filterProductDetails(productDetailsList);
                if (mapFilterProductDetails.isEmpty()) {
                    return;
                }
                if (Intrinsics.areEqual("subs", this.type)) {
                    List<SubscriptionPurchaseEvent> subscriptionPurchaseWrappers = getSubscriptionPurchaseWrappers(mapFilterProductDetails);
                    if (this.isHistory) {
                        this.listener.onSubscriptionPurchaseHistoryRetrieved(subscriptionPurchaseWrappers);
                    } else {
                        this.listener.onNewSubscriptionPurchases(subscriptionPurchaseWrappers);
                    }
                } else {
                    this.listener.onNewInAppPurchases(getInAppPurchaseWrappers(mapFilterProductDetails));
                }
            }
        } catch (Throwable th) {
            ExtentionsKt.warnIfBillingLibraryWrongVersion(th);
            ExtentionsKt.printCause(th);
            AFLogger.afErrorLog("[PurchaseConnector]: Failed to log new purchase", th, true);
        }
    }

    public /* synthetic */ BillingLibraryAsyncListenersImpl(String str, BillingClientConnector.BillingUpdatesListener billingUpdatesListener, List list, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, billingUpdatesListener, (i & 4) != 0 ? null : list, (i & 8) != 0 ? false : z);
    }

    private final OneTimePurchaseOfferDetails getWrapper(ProductDetails.OneTimePurchaseOfferDetails oneTimePurchaseOfferDetails) {
        String formattedPrice = oneTimePurchaseOfferDetails.getFormattedPrice();
        Intrinsics.checkNotNullExpressionValue(formattedPrice, "formattedPrice");
        long priceAmountMicros = oneTimePurchaseOfferDetails.getPriceAmountMicros();
        String priceCurrencyCode = oneTimePurchaseOfferDetails.getPriceCurrencyCode();
        Intrinsics.checkNotNullExpressionValue(priceCurrencyCode, "priceCurrencyCode");
        return new OneTimePurchaseOfferDetails(formattedPrice, priceAmountMicros, priceCurrencyCode);
    }

    private final PricingPhases getWrapper(ProductDetails.PricingPhase pricingPhase) {
        int billingCycleCount = pricingPhase.getBillingCycleCount();
        String billingPeriod = pricingPhase.getBillingPeriod();
        Intrinsics.checkNotNullExpressionValue(billingPeriod, "billingPeriod");
        String formattedPrice = pricingPhase.getFormattedPrice();
        Intrinsics.checkNotNullExpressionValue(formattedPrice, "formattedPrice");
        long priceAmountMicros = pricingPhase.getPriceAmountMicros();
        String priceCurrencyCode = pricingPhase.getPriceCurrencyCode();
        Intrinsics.checkNotNullExpressionValue(priceCurrencyCode, "priceCurrencyCode");
        return new PricingPhases(billingCycleCount, billingPeriod, formattedPrice, priceAmountMicros, priceCurrencyCode, pricingPhase.getRecurrenceMode());
    }
}