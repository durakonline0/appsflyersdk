package com.appsflyer.internal;

import android.app.Activity;
import android.content.Context;
import android.hardware.SensorEvent;
import java.io.UnsupportedEncodingException;

/* loaded from: classes.dex */
public final /* synthetic */ class jXlo6iooTYc9 implements Runnable {
    public final /* synthetic */ Object SGNXB7iorkdua;
    public final /* synthetic */ Object cI6eXgojI3ZT6ZT0K2Zvm;
    public final /* synthetic */ int sWlaWq0EE2Mw2;

    public /* synthetic */ jXlo6iooTYc9(int i, Object obj, Object obj2) {
        this.sWlaWq0EE2Mw2 = i;
        this.cI6eXgojI3ZT6ZT0K2Zvm = obj;
        this.SGNXB7iorkdua = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() throws UnsupportedEncodingException {
        switch (this.sWlaWq0EE2Mw2) {
            case 0:
                AFb1lSDK.getMediationNetwork((AFb1lSDK) this.cI6eXgojI3ZT6ZT0K2Zvm, (Activity) this.SGNXB7iorkdua);
                break;
            case 1:
                ((AFa1uSDK) this.cI6eXgojI3ZT6ZT0K2Zvm).getMediationNetwork((AFh1jSDK) this.SGNXB7iorkdua);
                break;
            case 2:
                ((AFj1nSDK) this.cI6eXgojI3ZT6ZT0K2Zvm).G_((SensorEvent) this.SGNXB7iorkdua);
                break;
            case 3:
                AFj1uSDK.getMonetizationNetwork((AFj1uSDK) this.cI6eXgojI3ZT6ZT0K2Zvm, (Context) this.SGNXB7iorkdua);
                break;
            case 4:
                AFj1wSDK.getCurrencyIso4217Code((AFj1wSDK) this.cI6eXgojI3ZT6ZT0K2Zvm, (Context) this.SGNXB7iorkdua);
                break;
            default:
                ((AFj1zSDK) this.cI6eXgojI3ZT6ZT0K2Zvm).AFAdRevenueData((Context) this.SGNXB7iorkdua);
                break;
        }
    }
}