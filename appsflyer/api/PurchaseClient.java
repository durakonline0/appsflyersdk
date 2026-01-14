package com.appsflyer.api;

import android.content.Context;
import android.util.Log;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.BuildConfig;
import com.appsflyer.common.ExtentionsKt;
import com.appsflyer.exceptions.SDKMissingException;
import com.appsflyer.internal.connectors.BillingClientConnector;
import com.appsflyer.internal.connectors.GoogleConnector;
import com.appsflyer.internal.db.PurchaseDatabaseHelper;
import com.appsflyer.internal.models.InAppPurchaseValidationResult;
import com.appsflyer.internal.models.SubscriptionValidationResult;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import eBEzg2.ftgaN8.rysX50;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\f\bf\u0018\u0000 \u00062\u00020\u0001:\b\u0007\u0006\b\t\n\u000b\f\rJ\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u000e"}, d2 = {"Lcom/appsflyer/api/PurchaseClient;", "", "", "startObservingTransactions", "()V", "stopObservingTransactions", "Companion", "Builder", "InAppPurchaseEventDataSource", "InAppPurchaseValidationResultListener", "PurchaseEventDataSource", "SubscriptionPurchaseEventDataSource", "SubscriptionPurchaseValidationResultListener", "ValidationResultListener", "purchase_prodRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public interface PurchaseClient {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u000bJ\u0019\u0010\u0012\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\u00002\f\u0010\u0015\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\b¢\u0006\u0004\b%\u0010\u000bJ\u0017\u0010'\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010&¢\u0006\u0004\b'\u0010(J\u0017\u0010*\u001a\u00020\u00002\b\u0010!\u001a\u0004\u0018\u00010)¢\u0006\u0004\b*\u0010+R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010,R\u001c\u0010-\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010/R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00100R\u0018\u00101\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00103\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00106\u001a\u0002058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u001a\u0010:\u001a\b\u0012\u0004\u0012\u000209088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010<\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010>R\u0018\u0010?\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010A\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006C"}, d2 = {"Lcom/appsflyer/api/PurchaseClient$Builder;", "", "Landroid/content/Context;", "context", "Lcom/appsflyer/api/Store;", "store", "<init>", "(Landroid/content/Context;Lcom/appsflyer/api/Store;)V", "", rysX50.lVntN8.ENABLED, "autoLogInApps", "(Z)Lcom/appsflyer/api/PurchaseClient$Builder;", "Lcom/appsflyer/api/PurchaseClient;", "build", "()Lcom/appsflyer/api/PurchaseClient;", "logSubscriptions", "Lcom/appsflyer/AppsFlyerLib;", "afClient", "setAfClient", "(Lcom/appsflyer/AppsFlyerLib;)Lcom/appsflyer/api/PurchaseClient$Builder;", "Lcom/appsflyer/internal/connectors/BillingClientConnector$BillingClientFactory;", "factory", "setBillingClientFactory", "(Lcom/appsflyer/internal/connectors/BillingClientConnector$BillingClientFactory;)Lcom/appsflyer/api/PurchaseClient$Builder;", "Lcom/appsflyer/internal/connectors/BillingClientConnector;", "connector", "setConnector", "(Lcom/appsflyer/internal/connectors/BillingClientConnector;)Lcom/appsflyer/api/PurchaseClient$Builder;", "Lcom/appsflyer/api/PurchaseClient$InAppPurchaseEventDataSource;", "dataSource", "setInAppPurchaseEventDataSource", "(Lcom/appsflyer/api/PurchaseClient$InAppPurchaseEventDataSource;)Lcom/appsflyer/api/PurchaseClient$Builder;", "Lcom/appsflyer/api/PurchaseClient$InAppPurchaseValidationResultListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setInAppValidationResultListener", "(Lcom/appsflyer/api/PurchaseClient$InAppPurchaseValidationResultListener;)Lcom/appsflyer/api/PurchaseClient$Builder;", "isSandbox", "setSandbox", "Lcom/appsflyer/api/PurchaseClient$SubscriptionPurchaseEventDataSource;", "setSubscriptionPurchaseEventDataSource", "(Lcom/appsflyer/api/PurchaseClient$SubscriptionPurchaseEventDataSource;)Lcom/appsflyer/api/PurchaseClient$Builder;", "Lcom/appsflyer/api/PurchaseClient$SubscriptionPurchaseValidationResultListener;", "setSubscriptionValidationResultListener", "(Lcom/appsflyer/api/PurchaseClient$SubscriptionPurchaseValidationResultListener;)Lcom/appsflyer/api/PurchaseClient$Builder;", "Lcom/appsflyer/AppsFlyerLib;", "billingClientFactory", "Lcom/appsflyer/internal/connectors/BillingClientConnector$BillingClientFactory;", "Lcom/appsflyer/internal/connectors/BillingClientConnector;", "Landroid/content/Context;", "inAppPurchaseEventDataSource", "Lcom/appsflyer/api/PurchaseClient$InAppPurchaseEventDataSource;", "inAppValidationResultListener", "Lcom/appsflyer/api/PurchaseClient$InAppPurchaseValidationResultListener;", "Lcom/appsflyer/internal/db/PurchaseDatabaseHelper;", "purchaseDatabaseHelper", "Lcom/appsflyer/internal/db/PurchaseDatabaseHelper;", "", "", "purchaseTypes", "Ljava/util/Set;", "sandbox", "Z", "Lcom/appsflyer/api/Store;", "subscriptionPurchaseEventDataSource", "Lcom/appsflyer/api/PurchaseClient$SubscriptionPurchaseEventDataSource;", "subscriptionValidationResultListener", "Lcom/appsflyer/api/PurchaseClient$SubscriptionPurchaseValidationResultListener;", "purchase_prodRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Builder {
        private AppsFlyerLib afClient;
        private BillingClientConnector.BillingClientFactory<?> billingClientFactory;
        private BillingClientConnector connector;

        @NotNull
        private final Context context;
        private InAppPurchaseEventDataSource inAppPurchaseEventDataSource;
        private InAppPurchaseValidationResultListener inAppValidationResultListener;

        @NotNull
        private final PurchaseDatabaseHelper purchaseDatabaseHelper;

        @NotNull
        private final Set<String> purchaseTypes;
        private boolean sandbox;

        @NotNull
        private final Store store;
        private SubscriptionPurchaseEventDataSource subscriptionPurchaseEventDataSource;
        private SubscriptionPurchaseValidationResultListener subscriptionValidationResultListener;

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[Store.values().length];
                try {
                    iArr[Store.GOOGLE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public Builder(@NotNull Context context, @NotNull Store store) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(store, "store");
            this.store = store;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
            this.context = applicationContext;
            this.purchaseDatabaseHelper = new PurchaseDatabaseHelper(context);
            this.purchaseTypes = new HashSet();
        }

        @NotNull
        public final Builder autoLogInApps(boolean enabled) {
            if (enabled) {
                this.purchaseTypes.add("inapp");
            } else {
                this.purchaseTypes.remove("inapp");
            }
            return this;
        }

        @NotNull
        public final PurchaseClient build() {
            try {
                if (this.afClient == null) {
                    this.afClient = AppsFlyerLib.getInstance();
                }
                if (WhenMappings.$EnumSwitchMapping$0[this.store.ordinal()] == 1 && this.connector == null) {
                    Context context = this.context;
                    this.connector = new GoogleConnector(context, (GoogleConnector.GoogleClientFactory) this.billingClientFactory, ExtentionsKt.getSharedPreferences(context), this.purchaseDatabaseHelper);
                }
                Context context2 = this.context;
                boolean z = this.sandbox;
                BillingClientConnector billingClientConnector = this.connector;
                Intrinsics.checkNotNull(billingClientConnector);
                Set<String> set = this.purchaseTypes;
                SubscriptionPurchaseValidationResultListener subscriptionPurchaseValidationResultListener = this.subscriptionValidationResultListener;
                InAppPurchaseValidationResultListener inAppPurchaseValidationResultListener = this.inAppValidationResultListener;
                SubscriptionPurchaseEventDataSource subscriptionPurchaseEventDataSource = this.subscriptionPurchaseEventDataSource;
                InAppPurchaseEventDataSource inAppPurchaseEventDataSource = this.inAppPurchaseEventDataSource;
                AppsFlyerLib appsFlyerLib = this.afClient;
                Intrinsics.checkNotNull(appsFlyerLib);
                return new PurchaseClientImpl(context2, z, billingClientConnector, set, subscriptionPurchaseValidationResultListener, inAppPurchaseValidationResultListener, subscriptionPurchaseEventDataSource, inAppPurchaseEventDataSource, appsFlyerLib, this.purchaseDatabaseHelper);
            } catch (NoClassDefFoundError e) {
                Log.w("AppsFlyer_Connector", "[PurchaseConnector]: AppsFlyer SDK required!");
                e.printStackTrace();
                throw new SDKMissingException();
            }
        }

        @NotNull
        public final Builder logSubscriptions(boolean enabled) {
            if (enabled) {
                this.purchaseTypes.add("subs");
            } else {
                this.purchaseTypes.remove("subs");
            }
            return this;
        }

        @NotNull
        public final Builder setAfClient(AppsFlyerLib afClient) {
            this.afClient = afClient;
            return this;
        }

        @NotNull
        public final Builder setBillingClientFactory(BillingClientConnector.BillingClientFactory<?> factory) {
            this.billingClientFactory = factory;
            return this;
        }

        @NotNull
        public final Builder setConnector(BillingClientConnector connector) {
            this.connector = connector;
            return this;
        }

        @NotNull
        public final Builder setInAppPurchaseEventDataSource(InAppPurchaseEventDataSource dataSource) {
            this.inAppPurchaseEventDataSource = dataSource;
            return this;
        }

        @NotNull
        public final Builder setInAppValidationResultListener(InAppPurchaseValidationResultListener listener) {
            this.inAppValidationResultListener = listener;
            return this;
        }

        @NotNull
        public final Builder setSandbox(boolean isSandbox) {
            this.sandbox = isSandbox;
            return this;
        }

        @NotNull
        public final Builder setSubscriptionPurchaseEventDataSource(SubscriptionPurchaseEventDataSource dataSource) {
            this.subscriptionPurchaseEventDataSource = dataSource;
            return this;
        }

        @NotNull
        public final Builder setSubscriptionValidationResultListener(SubscriptionPurchaseValidationResultListener listener) {
            this.subscriptionValidationResultListener = listener;
            return this;
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087D¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, d2 = {"Lcom/appsflyer/api/PurchaseClient$Companion;", "", "<init>", "()V", "", "VERSION_NAME", "Ljava/lang/String;", "getVERSION_NAME", "()Ljava/lang/String;", "getVERSION_NAME$annotations", "purchase_prodRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static final String VERSION_NAME = BuildConfig.VERSION_NAME;

        private Companion() {
        }

        public static /* synthetic */ void getVERSION_NAME$annotations() {
        }

        @NotNull
        public final String getVERSION_NAME() {
            return VERSION_NAME;
        }
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/appsflyer/api/PurchaseClient$InAppPurchaseEventDataSource;", "Lcom/appsflyer/api/PurchaseClient$PurchaseEventDataSource;", "Lcom/appsflyer/api/InAppPurchaseEvent;", "purchase_prodRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface InAppPurchaseEventDataSource extends PurchaseEventDataSource<InAppPurchaseEvent> {
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001¨\u0006\u0005"}, d2 = {"Lcom/appsflyer/api/PurchaseClient$InAppPurchaseValidationResultListener;", "Lcom/appsflyer/api/PurchaseClient$ValidationResultListener;", "", "", "Lcom/appsflyer/internal/models/InAppPurchaseValidationResult;", "purchase_prodRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface InAppPurchaseValidationResultListener extends ValidationResultListener<Map<String, ? extends InAppPurchaseValidationResult>> {
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003J)\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00030\u00062\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/appsflyer/api/PurchaseClient$PurchaseEventDataSource;", "Lcom/appsflyer/api/PurchaseEvent;", "PurchaseType", "", "", "purchaseEvents", "", "", "onNewPurchases", "(Ljava/util/List;)Ljava/util/Map;", "purchase_prodRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface PurchaseEventDataSource<PurchaseType extends PurchaseEvent> {
        @NotNull
        Map<String, Object> onNewPurchases(@NotNull List<? extends PurchaseType> purchaseEvents);
    }

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bæ\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/appsflyer/api/PurchaseClient$SubscriptionPurchaseEventDataSource;", "Lcom/appsflyer/api/PurchaseClient$PurchaseEventDataSource;", "Lcom/appsflyer/api/SubscriptionPurchaseEvent;", "purchase_prodRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface SubscriptionPurchaseEventDataSource extends PurchaseEventDataSource<SubscriptionPurchaseEvent> {
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00020\u0001¨\u0006\u0005"}, d2 = {"Lcom/appsflyer/api/PurchaseClient$SubscriptionPurchaseValidationResultListener;", "Lcom/appsflyer/api/PurchaseClient$ValidationResultListener;", "", "", "Lcom/appsflyer/internal/models/SubscriptionValidationResult;", "purchase_prodRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface SubscriptionPurchaseValidationResultListener extends ValidationResultListener<Map<String, ? extends SubscriptionValidationResult>> {
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J!\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H&¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\n\u001a\u00020\u00072\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/appsflyer/api/PurchaseClient$ValidationResultListener;", "Result", "", "", "result", "", "error", "", "onFailure", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "onResponse", "(Ljava/lang/Object;)V", "purchase_prodRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public interface ValidationResultListener<Result> {
        void onFailure(@NotNull String result, Throwable error);

        void onResponse(Result result);
    }

    @NotNull
    static String getVERSION_NAME() {
        return INSTANCE.getVERSION_NAME();
    }

    void startObservingTransactions();

    void stopObservingTransactions();
}