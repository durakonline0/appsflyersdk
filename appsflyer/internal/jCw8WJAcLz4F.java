package com.appsflyer.internal;

import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;

/* loaded from: classes.dex */
public final /* synthetic */ class jCw8WJAcLz4F implements OnSuccessListener {
    public /* synthetic */ jCw8WJAcLz4F() {
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public final void onSuccess(Object obj) {
        AFb1hSDK.getMediationNetwork(this.sWlaWq0EE2Mw2, (AppSetIdInfo) obj);
    }
}