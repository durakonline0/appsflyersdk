package com.appsflyer.internal.models;

import com.appsflyer.internal.cFChqirlTnQ;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import defpackage.vDhWNMzuUqKh7SHNyHZeV72XsIuW;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b!\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u0000 <2\u00020\u0001:\u0001<By\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0015J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0015J\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0015J\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0015J\u0010\u0010\u001d\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0018J\u0010\u0010\u001e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0018J\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0015J\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0015J\u0010\u0010!\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b!\u0010\u0018J\u0010\u0010\"\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\"\u0010\u0018J\u0010\u0010#\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b#\u0010\u0015J\u009c\u0001\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00022\b\b\u0002\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b*\u0010\u0018J\u0010\u0010+\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b+\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010,\u001a\u0004\b-\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010,\u001a\u0004\b.\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010/\u001a\u0004\b0\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010/\u001a\u0004\b1\u0010\u0015R\u0017\u0010\u000f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010/\u001a\u0004\b2\u0010\u0015R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010/\u001a\u0004\b3\u0010\u0015R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010/\u001a\u0004\b4\u0010\u0015R\u0017\u0010\r\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010/\u001a\u0004\b5\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010,\u001a\u0004\b6\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010/\u001a\u0004\b7\u0010\u0015R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010/\u001a\u0004\b8\u0010\u0015R\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\n\u0010,\u001a\u0004\b9\u0010\u0018R\u0017\u0010\u000e\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010,\u001a\u0004\b:\u0010\u0018R\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010/\u001a\u0004\b;\u0010\u0015¨\u0006="}, d2 = {"Lcom/appsflyer/internal/models/ProductPurchase;", "", "", "kind", "purchaseTimeMillis", "", "purchaseState", "consumptionState", SDKConstants.PARAM_DEVELOPER_PAYLOAD, "orderId", "purchaseType", "acknowledgementState", SDKConstants.PARAM_PURCHASE_TOKEN, "productId", "quantity", "obfuscatedExternalAccountId", "obfuscatedExternalProfileId", "regionCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component10", "component11", "()I", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/appsflyer/internal/models/ProductPurchase;", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "toString", "I", "getAcknowledgementState", "getConsumptionState", "Ljava/lang/String;", "getDeveloperPayload", "getKind", "getObfuscatedExternalAccountId", "getObfuscatedExternalProfileId", "getOrderId", "getProductId", "getPurchaseState", "getPurchaseTimeMillis", "getPurchaseToken", "getPurchaseType", "getQuantity", "getRegionCode", "Companion", "purchase_prodRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final /* data */ class ProductPurchase {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private final int acknowledgementState;
    private final int consumptionState;

    @NotNull
    private final String developerPayload;

    @NotNull
    private final String kind;

    @NotNull
    private final String obfuscatedExternalAccountId;

    @NotNull
    private final String obfuscatedExternalProfileId;

    @NotNull
    private final String orderId;

    @NotNull
    private final String productId;
    private final int purchaseState;

    @NotNull
    private final String purchaseTimeMillis;

    @NotNull
    private final String purchaseToken;
    private final int purchaseType;
    private final int quantity;

    @NotNull
    private final String regionCode;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0017¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/appsflyer/internal/models/ProductPurchase$Companion;", "Lcom/appsflyer/internal/models/Deserialize;", "Lcom/appsflyer/internal/models/ProductPurchase;", "<init>", "()V", "Lorg/json/JSONObject;", "json", "fromJson", "(Lorg/json/JSONObject;)Lcom/appsflyer/internal/models/ProductPurchase;", "purchase_prodRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion implements Deserialize<ProductPurchase> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.appsflyer.internal.models.Deserialize
        @NotNull
        public ProductPurchase fromJson(@NotNull JSONObject json) {
            Intrinsics.checkNotNullParameter(json, "json");
            String kind = json.optString("kind");
            String purchaseTimeMillis = json.optString("purchaseTimeMillis");
            int iOptInt = json.optInt("purchaseState", -1);
            int iOptInt2 = json.optInt("consumptionState", -1);
            String developerPayload = json.optString(SDKConstants.PARAM_DEVELOPER_PAYLOAD);
            String orderId = json.optString("orderId");
            int iOptInt3 = json.optInt("purchaseType", -1);
            int iOptInt4 = json.optInt("acknowledgementState", -1);
            String purchaseToken = json.optString(SDKConstants.PARAM_PURCHASE_TOKEN);
            String productId = json.optString("productId");
            int iOptInt5 = json.optInt("quantity", -1);
            String obfuscatedExternalAccountId = json.optString("obfuscatedExternalAccountId");
            String obfuscatedExternalProfileId = json.optString("obfuscatedExternalProfileId");
            String regionCode = json.optString("regionCode");
            Intrinsics.checkNotNullExpressionValue(kind, "kind");
            Intrinsics.checkNotNullExpressionValue(purchaseTimeMillis, "purchaseTimeMillis");
            Intrinsics.checkNotNullExpressionValue(developerPayload, "developerPayload");
            Intrinsics.checkNotNullExpressionValue(orderId, "orderId");
            Intrinsics.checkNotNullExpressionValue(purchaseToken, "purchaseToken");
            Intrinsics.checkNotNullExpressionValue(productId, "productId");
            Intrinsics.checkNotNullExpressionValue(obfuscatedExternalAccountId, "obfuscatedExternalAccountId");
            Intrinsics.checkNotNullExpressionValue(obfuscatedExternalProfileId, "obfuscatedExternalProfileId");
            Intrinsics.checkNotNullExpressionValue(regionCode, "regionCode");
            return new ProductPurchase(kind, purchaseTimeMillis, iOptInt, iOptInt2, developerPayload, orderId, iOptInt3, iOptInt4, purchaseToken, productId, iOptInt5, obfuscatedExternalAccountId, obfuscatedExternalProfileId, regionCode);
        }
    }

    public ProductPurchase(@NotNull String kind, @NotNull String purchaseTimeMillis, int i, int i2, @NotNull String developerPayload, @NotNull String orderId, int i3, int i4, @NotNull String purchaseToken, @NotNull String productId, int i5, @NotNull String obfuscatedExternalAccountId, @NotNull String obfuscatedExternalProfileId, @NotNull String regionCode) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(purchaseTimeMillis, "purchaseTimeMillis");
        Intrinsics.checkNotNullParameter(developerPayload, "developerPayload");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(purchaseToken, "purchaseToken");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(obfuscatedExternalAccountId, "obfuscatedExternalAccountId");
        Intrinsics.checkNotNullParameter(obfuscatedExternalProfileId, "obfuscatedExternalProfileId");
        Intrinsics.checkNotNullParameter(regionCode, "regionCode");
        this.kind = kind;
        this.purchaseTimeMillis = purchaseTimeMillis;
        this.purchaseState = i;
        this.consumptionState = i2;
        this.developerPayload = developerPayload;
        this.orderId = orderId;
        this.purchaseType = i3;
        this.acknowledgementState = i4;
        this.purchaseToken = purchaseToken;
        this.productId = productId;
        this.quantity = i5;
        this.obfuscatedExternalAccountId = obfuscatedExternalAccountId;
        this.obfuscatedExternalProfileId = obfuscatedExternalProfileId;
        this.regionCode = regionCode;
    }

    @NotNull
    public static ProductPurchase fromJson(@NotNull JSONObject jSONObject) {
        return INSTANCE.fromJson(jSONObject);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getKind() {
        return this.kind;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final String getProductId() {
        return this.productId;
    }

    /* renamed from: component11, reason: from getter */
    public final int getQuantity() {
        return this.quantity;
    }

    @NotNull
    /* renamed from: component12, reason: from getter */
    public final String getObfuscatedExternalAccountId() {
        return this.obfuscatedExternalAccountId;
    }

    @NotNull
    /* renamed from: component13, reason: from getter */
    public final String getObfuscatedExternalProfileId() {
        return this.obfuscatedExternalProfileId;
    }

    @NotNull
    /* renamed from: component14, reason: from getter */
    public final String getRegionCode() {
        return this.regionCode;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getPurchaseTimeMillis() {
        return this.purchaseTimeMillis;
    }

    /* renamed from: component3, reason: from getter */
    public final int getPurchaseState() {
        return this.purchaseState;
    }

    /* renamed from: component4, reason: from getter */
    public final int getConsumptionState() {
        return this.consumptionState;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getDeveloperPayload() {
        return this.developerPayload;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    /* renamed from: component7, reason: from getter */
    public final int getPurchaseType() {
        return this.purchaseType;
    }

    /* renamed from: component8, reason: from getter */
    public final int getAcknowledgementState() {
        return this.acknowledgementState;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final String getPurchaseToken() {
        return this.purchaseToken;
    }

    @NotNull
    public final ProductPurchase copy(@NotNull String kind, @NotNull String purchaseTimeMillis, int purchaseState, int consumptionState, @NotNull String developerPayload, @NotNull String orderId, int purchaseType, int acknowledgementState, @NotNull String purchaseToken, @NotNull String productId, int quantity, @NotNull String obfuscatedExternalAccountId, @NotNull String obfuscatedExternalProfileId, @NotNull String regionCode) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(purchaseTimeMillis, "purchaseTimeMillis");
        Intrinsics.checkNotNullParameter(developerPayload, "developerPayload");
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        Intrinsics.checkNotNullParameter(purchaseToken, "purchaseToken");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(obfuscatedExternalAccountId, "obfuscatedExternalAccountId");
        Intrinsics.checkNotNullParameter(obfuscatedExternalProfileId, "obfuscatedExternalProfileId");
        Intrinsics.checkNotNullParameter(regionCode, "regionCode");
        return new ProductPurchase(kind, purchaseTimeMillis, purchaseState, consumptionState, developerPayload, orderId, purchaseType, acknowledgementState, purchaseToken, productId, quantity, obfuscatedExternalAccountId, obfuscatedExternalProfileId, regionCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductPurchase)) {
            return false;
        }
        ProductPurchase productPurchase = (ProductPurchase) other;
        return Intrinsics.areEqual(this.kind, productPurchase.kind) && Intrinsics.areEqual(this.purchaseTimeMillis, productPurchase.purchaseTimeMillis) && this.purchaseState == productPurchase.purchaseState && this.consumptionState == productPurchase.consumptionState && Intrinsics.areEqual(this.developerPayload, productPurchase.developerPayload) && Intrinsics.areEqual(this.orderId, productPurchase.orderId) && this.purchaseType == productPurchase.purchaseType && this.acknowledgementState == productPurchase.acknowledgementState && Intrinsics.areEqual(this.purchaseToken, productPurchase.purchaseToken) && Intrinsics.areEqual(this.productId, productPurchase.productId) && this.quantity == productPurchase.quantity && Intrinsics.areEqual(this.obfuscatedExternalAccountId, productPurchase.obfuscatedExternalAccountId) && Intrinsics.areEqual(this.obfuscatedExternalProfileId, productPurchase.obfuscatedExternalProfileId) && Intrinsics.areEqual(this.regionCode, productPurchase.regionCode);
    }

    public final int getAcknowledgementState() {
        return this.acknowledgementState;
    }

    public final int getConsumptionState() {
        return this.consumptionState;
    }

    @NotNull
    public final String getDeveloperPayload() {
        return this.developerPayload;
    }

    @NotNull
    public final String getKind() {
        return this.kind;
    }

    @NotNull
    public final String getObfuscatedExternalAccountId() {
        return this.obfuscatedExternalAccountId;
    }

    @NotNull
    public final String getObfuscatedExternalProfileId() {
        return this.obfuscatedExternalProfileId;
    }

    @NotNull
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    public final int getPurchaseState() {
        return this.purchaseState;
    }

    @NotNull
    public final String getPurchaseTimeMillis() {
        return this.purchaseTimeMillis;
    }

    @NotNull
    public final String getPurchaseToken() {
        return this.purchaseToken;
    }

    public final int getPurchaseType() {
        return this.purchaseType;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    @NotNull
    public final String getRegionCode() {
        return this.regionCode;
    }

    public int hashCode() {
        return this.regionCode.hashCode() + vDhWNMzuUqKh7SHNyHZeV72XsIuW.cI6eXgojI3ZT6ZT0K2Zvm(vDhWNMzuUqKh7SHNyHZeV72XsIuW.cI6eXgojI3ZT6ZT0K2Zvm(cFChqirlTnQ.bOsh5AT0NCg9W7(this.quantity, vDhWNMzuUqKh7SHNyHZeV72XsIuW.cI6eXgojI3ZT6ZT0K2Zvm(vDhWNMzuUqKh7SHNyHZeV72XsIuW.cI6eXgojI3ZT6ZT0K2Zvm(cFChqirlTnQ.bOsh5AT0NCg9W7(this.acknowledgementState, cFChqirlTnQ.bOsh5AT0NCg9W7(this.purchaseType, vDhWNMzuUqKh7SHNyHZeV72XsIuW.cI6eXgojI3ZT6ZT0K2Zvm(vDhWNMzuUqKh7SHNyHZeV72XsIuW.cI6eXgojI3ZT6ZT0K2Zvm(cFChqirlTnQ.bOsh5AT0NCg9W7(this.consumptionState, cFChqirlTnQ.bOsh5AT0NCg9W7(this.purchaseState, vDhWNMzuUqKh7SHNyHZeV72XsIuW.cI6eXgojI3ZT6ZT0K2Zvm(this.kind.hashCode() * 31, 31, this.purchaseTimeMillis), 31), 31), 31, this.developerPayload), 31, this.orderId), 31), 31), 31, this.purchaseToken), 31, this.productId), 31), 31, this.obfuscatedExternalAccountId), 31, this.obfuscatedExternalProfileId);
    }

    @NotNull
    public String toString() {
        String str = this.kind;
        String str2 = this.purchaseTimeMillis;
        int i = this.purchaseState;
        int i2 = this.consumptionState;
        String str3 = this.developerPayload;
        String str4 = this.orderId;
        int i3 = this.purchaseType;
        int i4 = this.acknowledgementState;
        String str5 = this.purchaseToken;
        String str6 = this.productId;
        int i5 = this.quantity;
        String str7 = this.obfuscatedExternalAccountId;
        String str8 = this.obfuscatedExternalProfileId;
        String str9 = this.regionCode;
        StringBuilder sbNvKEmNvvoxd5feWOBJrd = vDhWNMzuUqKh7SHNyHZeV72XsIuW.NvKEmNvvoxd5feWOBJrd("ProductPurchase(kind=", str, ", purchaseTimeMillis=", str2, ", purchaseState=");
        sbNvKEmNvvoxd5feWOBJrd.append(i);
        sbNvKEmNvvoxd5feWOBJrd.append(", consumptionState=");
        sbNvKEmNvvoxd5feWOBJrd.append(i2);
        sbNvKEmNvvoxd5feWOBJrd.append(", developerPayload=");
        vDhWNMzuUqKh7SHNyHZeV72XsIuW.zse4etWmWnb5EiORN(sbNvKEmNvvoxd5feWOBJrd, str3, ", orderId=", str4, ", purchaseType=");
        sbNvKEmNvvoxd5feWOBJrd.append(i3);
        sbNvKEmNvvoxd5feWOBJrd.append(", acknowledgementState=");
        sbNvKEmNvvoxd5feWOBJrd.append(i4);
        sbNvKEmNvvoxd5feWOBJrd.append(", purchaseToken=");
        vDhWNMzuUqKh7SHNyHZeV72XsIuW.zse4etWmWnb5EiORN(sbNvKEmNvvoxd5feWOBJrd, str5, ", productId=", str6, ", quantity=");
        sbNvKEmNvvoxd5feWOBJrd.append(i5);
        sbNvKEmNvvoxd5feWOBJrd.append(", obfuscatedExternalAccountId=");
        sbNvKEmNvvoxd5feWOBJrd.append(str7);
        sbNvKEmNvvoxd5feWOBJrd.append(", obfuscatedExternalProfileId=");
        return vDhWNMzuUqKh7SHNyHZeV72XsIuW.C8mqkPfNxWUCluZSD9ZwOnxw2rX(sbNvKEmNvvoxd5feWOBJrd, str8, ", regionCode=", str9, ")");
    }
}