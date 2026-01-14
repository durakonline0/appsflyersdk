package com.appsflyer.api;

import android.content.Context;
import com.android.billingclient.api.BillingClient;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.BuildConfig;
import com.appsflyer.PurchaseHandler;
import com.appsflyer.api.PurchaseClient;
import com.appsflyer.common.ExtentionsKt;
import com.appsflyer.internal.HashUtils;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import com.appsflyer.internal.connectors.BillingClientConnector;
import com.appsflyer.internal.db.PurchaseDatabaseHelper;
import com.facebook.appevents.UserDataStore;
import com.fyber.fairbid.sdk.session.UserSessionStorage;
import defpackage.enk7100YkbhC0TN2YBExdbWdJS;
import defpackage.j5w1xHSFOBi2qWRgT8e12l5;
import defpackage.jmXNLOQrjt9YIjqLV7qIjFKvbNuIy;
import defpackage.rpEbY1O6Mci;
import defpackage.u8YLAEbZmgCIlM;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 E2\u00020\u0001:\u0001EBg\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J)\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001d0\u001c2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ)\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001d0\u001c2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020 0\u0019H\u0002¢\u0006\u0004\b!\u0010\u001fJ\u000f\u0010\"\u001a\u00020\tH\u0002¢\u0006\u0004\b\"\u0010#J9\u0010'\u001a\u00020&2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b'\u0010(JA\u0010+\u001a\u00020&2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u00042\f\u0010*\u001a\b\u0012\u0004\u0012\u00020 0\u00192\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020&H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020&H\u0016¢\u0006\u0004\b/\u0010.J\u000f\u00100\u001a\u00020&H\u0002¢\u0006\u0004\b0\u0010.J\u000f\u00101\u001a\u00020&H\u0016¢\u0006\u0004\b1\u0010.JG\u00103\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001d02*\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001d022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001d0\u001cH\u0002¢\u0006\u0004\b3\u00104J\u0019\u00106\u001a\u00020&*\b\u0012\u0004\u0012\u0002050\u0019H\u0002¢\u0006\u0004\b6\u00107R\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u00108R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u00109R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010:R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010;R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010<R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010=R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010>R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010?R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010@R\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010AR&\u0010D\u001a\u0004\u0018\u00010\t*\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001d0\u001c8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010C¨\u0006F"}, d2 = {"Lcom/appsflyer/api/PurchaseClientImpl;", "Lcom/appsflyer/api/PurchaseClient;", "Landroid/content/Context;", "context", "", "sandbox", "Lcom/appsflyer/internal/connectors/BillingClientConnector;", "connector", "", "", "purchaseTypes", "Lcom/appsflyer/api/PurchaseClient$SubscriptionPurchaseValidationResultListener;", "validationResultListener", "Lcom/appsflyer/api/PurchaseClient$InAppPurchaseValidationResultListener;", "inAppValidationResultListener", "Lcom/appsflyer/api/PurchaseClient$SubscriptionPurchaseEventDataSource;", "additionalParamsSourceForSubscriptions", "Lcom/appsflyer/api/PurchaseClient$InAppPurchaseEventDataSource;", "additionalParamsSourceForInApps", "Lcom/appsflyer/AppsFlyerLib;", "afClient", "Lcom/appsflyer/internal/db/PurchaseDatabaseHelper;", UserDataStore.DATE_OF_BIRTH, "<init>", "(Landroid/content/Context;ZLcom/appsflyer/internal/connectors/BillingClientConnector;Ljava/util/Set;Lcom/appsflyer/api/PurchaseClient$SubscriptionPurchaseValidationResultListener;Lcom/appsflyer/api/PurchaseClient$InAppPurchaseValidationResultListener;Lcom/appsflyer/api/PurchaseClient$SubscriptionPurchaseEventDataSource;Lcom/appsflyer/api/PurchaseClient$InAppPurchaseEventDataSource;Lcom/appsflyer/AppsFlyerLib;Lcom/appsflyer/internal/db/PurchaseDatabaseHelper;)V", "", "Lcom/appsflyer/api/InAppPurchaseEvent;", "purchaseEvents", "", "", "getAdditionalParamsForInApp", "(Ljava/util/List;)Ljava/util/Map;", "Lcom/appsflyer/api/SubscriptionPurchaseEvent;", "getAdditionalParamsForSubscriptions", "getBillingLibraryVersion", "()Ljava/lang/String;", PurchaseDatabaseHelper.TABLE_NAME, "additionalParams", "", "sendInAppToServerAndReportResult", "(ZLjava/util/List;Ljava/util/Map;)V", "history", "subs", "sendSubscriptionToServerAndReportResult", "(ZZLjava/util/List;Ljava/util/Map;)V", UserSessionStorage.START, "()V", "startObservingTransactions", "stop", "stopObservingTransactions", "", "createSignedRequestData", "(Ljava/util/Map;ZLjava/util/Map;)Ljava/util/Map;", "Lcom/appsflyer/api/PurchaseEvent;", "saveTokens", "(Ljava/util/List;)V", "Lcom/appsflyer/api/PurchaseClient$InAppPurchaseEventDataSource;", "Lcom/appsflyer/api/PurchaseClient$SubscriptionPurchaseEventDataSource;", "Lcom/appsflyer/AppsFlyerLib;", "Lcom/appsflyer/internal/connectors/BillingClientConnector;", "Landroid/content/Context;", "Lcom/appsflyer/internal/db/PurchaseDatabaseHelper;", "Lcom/appsflyer/api/PurchaseClient$InAppPurchaseValidationResultListener;", "Ljava/util/Set;", "Z", "Lcom/appsflyer/api/PurchaseClient$SubscriptionPurchaseValidationResultListener;", "getSignature", "(Ljava/util/Map;)Ljava/lang/String;", "signature", "Companion", "purchase_prodRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPurchaseClientImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PurchaseClientImpl.kt\ncom/appsflyer/api/PurchaseClientImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,243:1\n1549#2:244\n1620#2,3:245\n1549#2:248\n1620#2,3:249\n1549#2:252\n1620#2,3:253\n*S KotlinDebug\n*F\n+ 1 PurchaseClientImpl.kt\ncom/appsflyer/api/PurchaseClientImpl\n*L\n135#1:244\n135#1:245,3\n176#1:248\n176#1:249,3\n237#1:252\n237#1:253,3\n*E\n"})
/* loaded from: classes.dex */
public final class PurchaseClientImpl implements PurchaseClient {

    @NotNull
    public static final String ARS_HISTORY_SENT_KEY = "ars_google_history_sent";

    @NotNull
    public static final String INAPP_PURCHASES_HISTORY_PROCESSED_KEY = "inapp_purchases_history_processed";
    private final PurchaseClient.InAppPurchaseEventDataSource additionalParamsSourceForInApps;
    private final PurchaseClient.SubscriptionPurchaseEventDataSource additionalParamsSourceForSubscriptions;

    @NotNull
    private final AppsFlyerLib afClient;

    @NotNull
    private final BillingClientConnector connector;

    @NotNull
    private final Context context;

    @NotNull
    private final PurchaseDatabaseHelper db;
    private final PurchaseClient.InAppPurchaseValidationResultListener inAppValidationResultListener;

    @NotNull
    private final Set<String> purchaseTypes;
    private final boolean sandbox;
    private final PurchaseClient.SubscriptionPurchaseValidationResultListener validationResultListener;

    public PurchaseClientImpl(@NotNull Context context, boolean z, @NotNull BillingClientConnector connector, @NotNull Set<String> purchaseTypes, PurchaseClient.SubscriptionPurchaseValidationResultListener subscriptionPurchaseValidationResultListener, PurchaseClient.InAppPurchaseValidationResultListener inAppPurchaseValidationResultListener, PurchaseClient.SubscriptionPurchaseEventDataSource subscriptionPurchaseEventDataSource, PurchaseClient.InAppPurchaseEventDataSource inAppPurchaseEventDataSource, @NotNull AppsFlyerLib afClient, @NotNull PurchaseDatabaseHelper db) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(connector, "connector");
        Intrinsics.checkNotNullParameter(purchaseTypes, "purchaseTypes");
        Intrinsics.checkNotNullParameter(afClient, "afClient");
        Intrinsics.checkNotNullParameter(db, "db");
        this.context = context;
        this.sandbox = z;
        this.connector = connector;
        this.purchaseTypes = purchaseTypes;
        this.validationResultListener = subscriptionPurchaseValidationResultListener;
        this.inAppValidationResultListener = inAppPurchaseValidationResultListener;
        this.additionalParamsSourceForSubscriptions = subscriptionPurchaseEventDataSource;
        this.additionalParamsSourceForInApps = inAppPurchaseEventDataSource;
        this.afClient = afClient;
        this.db = db;
    }

    private final Map<String, Object> createSignedRequestData(Map<String, Object> map, boolean z, Map<String, ? extends Object> map2) {
        map.put("environment", z ? "SANDBOX" : "PRODUCTION");
        map.put("billing_library_version", getBillingLibraryVersion());
        map.put("connector_version", BuildConfig.VERSION_NAME);
        if (!map2.isEmpty()) {
            map.put("additional_parameters", map2);
        }
        String signature = getSignature(map);
        if (signature != null) {
            map.put("sig", signature);
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, Object> getAdditionalParamsForInApp(List<InAppPurchaseEvent> purchaseEvents) {
        PurchaseClient.InAppPurchaseEventDataSource inAppPurchaseEventDataSource = this.additionalParamsSourceForInApps;
        Map<String, Object> mapOnNewPurchases = inAppPurchaseEventDataSource != null ? inAppPurchaseEventDataSource.onNewPurchases(purchaseEvents) : null;
        return mapOnNewPurchases == null ? MapsKt.emptyMap() : mapOnNewPurchases;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, Object> getAdditionalParamsForSubscriptions(List<SubscriptionPurchaseEvent> purchaseEvents) {
        PurchaseClient.SubscriptionPurchaseEventDataSource subscriptionPurchaseEventDataSource = this.additionalParamsSourceForSubscriptions;
        Map<String, Object> mapOnNewPurchases = subscriptionPurchaseEventDataSource != null ? subscriptionPurchaseEventDataSource.onNewPurchases(purchaseEvents) : null;
        return mapOnNewPurchases == null ? MapsKt.emptyMap() : mapOnNewPurchases;
    }

    private final String getBillingLibraryVersion() {
        Object objGqAfB3RmclakAxSTU3u3yxtna5h6;
        try {
            u8YLAEbZmgCIlM u8ylaebzmgcilm = rpEbY1O6Mci.cI6eXgojI3ZT6ZT0K2Zvm;
            Field declaredField = j5w1xHSFOBi2qWRgT8e12l5.class.getDeclaredField("bOsh5AT0NCg9W7");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            objGqAfB3RmclakAxSTU3u3yxtna5h6 = (String) obj;
        } catch (Throwable th) {
            u8YLAEbZmgCIlM u8ylaebzmgcilm2 = rpEbY1O6Mci.cI6eXgojI3ZT6ZT0K2Zvm;
            objGqAfB3RmclakAxSTU3u3yxtna5h6 = jmXNLOQrjt9YIjqLV7qIjFKvbNuIy.GqAfB3RmclakAxSTU3u3yxtna5h6(th);
        }
        if (objGqAfB3RmclakAxSTU3u3yxtna5h6 instanceof enk7100YkbhC0TN2YBExdbWdJS) {
            objGqAfB3RmclakAxSTU3u3yxtna5h6 = "unknown";
        }
        return (String) objGqAfB3RmclakAxSTU3u3yxtna5h6;
    }

    private final String getSignature(Map<String, ? extends Object> map) {
        String appsFlyerUID = this.afClient.getAppsFlyerUID(this.context);
        String sdkVersion = this.afClient.getSdkVersion();
        return HashUtils.hmacSha256(new JSONObject(map).toString() + sdkVersion, appsFlyerUID);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void saveTokens(List<? extends PurchaseEvent> list) {
        ArrayList arrayList = new ArrayList(CollectionsKt.cI6eXgojI3ZT6ZT0K2Zvm(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(ExtentionsKt.sha256AsBase64(((PurchaseEvent) it.next()).getPurchaseToken()));
        }
        this.db.savePurchaseTokens(CollectionsKt.toSet(arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendInAppToServerAndReportResult(boolean sandbox, final List<InAppPurchaseEvent> purchases, Map<String, ? extends Object> additionalParams) {
        ArrayList arrayList = new ArrayList(CollectionsKt.cI6eXgojI3ZT6ZT0K2Zvm(purchases));
        Iterator<T> it = purchases.iterator();
        while (it.hasNext()) {
            arrayList.add(((InAppPurchaseEvent) it.next()).toJsonMap());
        }
        this.afClient.sendInAppPurchaseData(this.context, createSignedRequestData(MapsKt.mutableMapOf(TuplesKt.to(PurchaseDatabaseHelper.TABLE_NAME, arrayList)), sandbox, additionalParams), new PurchaseHandler.PurchaseValidationCallback() { // from class: com.appsflyer.api.PurchaseClientImpl.sendInAppToServerAndReportResult.1
            @Override // com.appsflyer.PurchaseHandler.PurchaseValidationCallback
            public void onFailure(@NotNull Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                PurchaseClient.SubscriptionPurchaseValidationResultListener subscriptionPurchaseValidationResultListener = PurchaseClientImpl.this.validationResultListener;
                if (subscriptionPurchaseValidationResultListener != null) {
                    subscriptionPurchaseValidationResultListener.onFailure("[PurchaseConnector]: Communication exception", throwable);
                }
            }

            @Override // com.appsflyer.PurchaseHandler.PurchaseValidationCallback
            public void onResponse(@NotNull ResponseNetwork<String> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                boolean zIsSuccessful = response.isSuccessful();
                if (zIsSuccessful) {
                    PurchaseClientImpl.this.saveTokens(purchases);
                }
                PurchaseClient.InAppPurchaseValidationResultListener inAppPurchaseValidationResultListener = PurchaseClientImpl.this.inAppValidationResultListener;
                if (inAppPurchaseValidationResultListener != null) {
                    if (zIsSuccessful) {
                        inAppPurchaseValidationResultListener.onResponse(ExtentionsKt.getInAppValidationResult(response));
                        return;
                    }
                    String body = response.getBody();
                    Intrinsics.checkNotNullExpressionValue(body, "response.body");
                    inAppPurchaseValidationResultListener.onFailure(body, null);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendSubscriptionToServerAndReportResult(boolean sandbox, final boolean history, final List<SubscriptionPurchaseEvent> subs, Map<String, ? extends Object> additionalParams) {
        ArrayList arrayList = new ArrayList(CollectionsKt.cI6eXgojI3ZT6ZT0K2Zvm(subs));
        Iterator<T> it = subs.iterator();
        while (it.hasNext()) {
            arrayList.add(((SubscriptionPurchaseEvent) it.next()).toJsonMap());
        }
        this.afClient.sendPurchaseData(this.context, createSignedRequestData(MapsKt.mutableMapOf(TuplesKt.to(BillingClient.FeatureType.SUBSCRIPTIONS, arrayList), TuplesKt.to("is_cached", Boolean.valueOf(history))), sandbox, additionalParams), new PurchaseHandler.PurchaseValidationCallback() { // from class: com.appsflyer.api.PurchaseClientImpl.sendSubscriptionToServerAndReportResult.1
            @Override // com.appsflyer.PurchaseHandler.PurchaseValidationCallback
            public void onFailure(@NotNull Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                PurchaseClient.SubscriptionPurchaseValidationResultListener subscriptionPurchaseValidationResultListener = PurchaseClientImpl.this.validationResultListener;
                if (subscriptionPurchaseValidationResultListener != null) {
                    subscriptionPurchaseValidationResultListener.onFailure("[PurchaseConnector]: Communication exception", throwable);
                }
            }

            @Override // com.appsflyer.PurchaseHandler.PurchaseValidationCallback
            public void onResponse(@NotNull ResponseNetwork<String> response) {
                Intrinsics.checkNotNullParameter(response, "response");
                boolean zIsSuccessful = response.isSuccessful();
                if (zIsSuccessful) {
                    PurchaseClientImpl.this.saveTokens(subs);
                    if (history) {
                        ExtentionsKt.getSharedPreferences(PurchaseClientImpl.this.context).edit().putBoolean(PurchaseClientImpl.ARS_HISTORY_SENT_KEY, true).apply();
                    }
                }
                PurchaseClient.SubscriptionPurchaseValidationResultListener subscriptionPurchaseValidationResultListener = PurchaseClientImpl.this.validationResultListener;
                if (subscriptionPurchaseValidationResultListener != null) {
                    if (zIsSuccessful) {
                        subscriptionPurchaseValidationResultListener.onResponse(ExtentionsKt.getSubscriptionValidationResult(response));
                        return;
                    }
                    String body = response.getBody();
                    Intrinsics.checkNotNullExpressionValue(body, "response.body");
                    subscriptionPurchaseValidationResultListener.onFailure(body, null);
                }
            }
        });
    }

    private final void start() {
        if (this.purchaseTypes.isEmpty()) {
            AFLogger.afDebugLog("[PurchaseConnector]: No purchase types specify. The connector will not start");
        } else {
            if (!this.connector.getStopped()) {
                AFLogger.afDebugLog("[PurchaseConnector]: Already Observing Transactions");
                return;
            }
            AFLogger.afDebugLog("[PurchaseConnector]: Start Observing Transactions");
            this.connector.setListener(new BillingClientConnector.BillingUpdatesListener() { // from class: com.appsflyer.api.PurchaseClientImpl.start.1
                @Override // com.appsflyer.internal.connectors.BillingClientConnector.BillingUpdatesListener
                public void onNewInAppPurchases(@NotNull List<InAppPurchaseEvent> newPurchases) {
                    Intrinsics.checkNotNullParameter(newPurchases, "newPurchases");
                    if (!PurchaseClientImpl.this.purchaseTypes.contains("inapp")) {
                        AFLogger.afDebugLog("Not configured for auto In-App purchase logging.");
                        return;
                    }
                    Map additionalParamsForInApp = PurchaseClientImpl.this.getAdditionalParamsForInApp(newPurchases);
                    PurchaseClientImpl purchaseClientImpl = PurchaseClientImpl.this;
                    purchaseClientImpl.sendInAppToServerAndReportResult(purchaseClientImpl.sandbox, newPurchases, additionalParamsForInApp);
                }

                @Override // com.appsflyer.internal.connectors.BillingClientConnector.BillingUpdatesListener
                public void onNewSubscriptionPurchases(@NotNull List<SubscriptionPurchaseEvent> newPurchases) {
                    Intrinsics.checkNotNullParameter(newPurchases, "newPurchases");
                    if (!PurchaseClientImpl.this.purchaseTypes.contains("subs")) {
                        AFLogger.afDebugLog("Not configured for auto Subscription logging");
                        return;
                    }
                    Map additionalParamsForSubscriptions = PurchaseClientImpl.this.getAdditionalParamsForSubscriptions(newPurchases);
                    PurchaseClientImpl purchaseClientImpl = PurchaseClientImpl.this;
                    purchaseClientImpl.sendSubscriptionToServerAndReportResult(purchaseClientImpl.sandbox, false, newPurchases, additionalParamsForSubscriptions);
                }

                @Override // com.appsflyer.internal.connectors.BillingClientConnector.BillingUpdatesListener
                public void onSubscriptionPurchaseHistoryRetrieved(@NotNull List<SubscriptionPurchaseEvent> purchaseHistory) {
                    Intrinsics.checkNotNullParameter(purchaseHistory, "purchaseHistory");
                    if (!PurchaseClientImpl.this.purchaseTypes.contains("subs")) {
                        AFLogger.afDebugLog("Not configured for auto Subscription logging");
                        return;
                    }
                    Map additionalParamsForSubscriptions = PurchaseClientImpl.this.getAdditionalParamsForSubscriptions(purchaseHistory);
                    PurchaseClientImpl purchaseClientImpl = PurchaseClientImpl.this;
                    purchaseClientImpl.sendSubscriptionToServerAndReportResult(purchaseClientImpl.sandbox, true, purchaseHistory, additionalParamsForSubscriptions);
                }
            });
            this.connector.start();
        }
    }

    private final void stop() {
        BillingClientConnector billingClientConnector = this.connector;
        if (billingClientConnector.getStopped()) {
            AFLogger.afDebugLog("[PurchaseConnector]: Not Observing Transactions");
            return;
        }
        AFLogger.afDebugLog("[PurchaseConnector]: Stop Observing Transactions");
        billingClientConnector.setListener(null);
        billingClientConnector.stop();
    }

    @Override // com.appsflyer.api.PurchaseClient
    public void startObservingTransactions() {
        start();
    }

    @Override // com.appsflyer.api.PurchaseClient
    public void stopObservingTransactions() {
        stop();
    }
}