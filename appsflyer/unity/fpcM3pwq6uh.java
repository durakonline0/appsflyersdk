package com.appsflyer.unity;

import com.appsflyer.internal.models.InAppPurchaseValidationResult;
import com.appsflyer.internal.models.SubscriptionValidationResult;
import com.appsflyer.unity.AppsFlyerAndroidWrapper;
import java.io.UnsupportedEncodingException;
import java.util.function.BiConsumer;

/* loaded from: classes.dex */
public final /* synthetic */ class fpcM3pwq6uh implements BiConsumer {
    public final /* synthetic */ int bOsh5AT0NCg9W7;

    public /* synthetic */ fpcM3pwq6uh(int i) {
        this.bOsh5AT0NCg9W7 = i;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) throws UnsupportedEncodingException {
        String str = (String) obj;
        switch (this.bOsh5AT0NCg9W7) {
            case 0:
                AppsFlyerAndroidWrapper.AnonymousClass10.lambda$onResponse$0(str, (InAppPurchaseValidationResult) obj2);
                break;
            default:
                AppsFlyerAndroidWrapper.AnonymousClass9.lambda$onResponse$0(str, (SubscriptionValidationResult) obj2);
                break;
        }
    }
}