package com.appsflyer.internal;

import java.util.Observable;
import java.util.Observer;

/* loaded from: classes.dex */
public final /* synthetic */ class WSuLnCUar7YTG implements Observer {
    public final /* synthetic */ AFf1wSDK XDzZMkav9OH2o7CE4T5FW;

    public /* synthetic */ WSuLnCUar7YTG(AFf1wSDK aFf1wSDK) {
        this = aFf1wSDK;
    }

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        AFf1wSDK.getRevenue(aFj1qSDK2, this, observable, obj);
    }
}