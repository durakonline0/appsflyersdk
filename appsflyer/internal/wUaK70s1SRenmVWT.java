package com.appsflyer.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import com.android.installreferrer.api.InstallReferrerClient;

/* loaded from: classes.dex */
public final /* synthetic */ class wUaK70s1SRenmVWT implements Runnable {
    public final /* synthetic */ int NsUHGx5J9PZgs0YjHo9Nau6fx;
    public final /* synthetic */ Context SGNXB7iorkdua;
    public final /* synthetic */ InstallReferrerClient cI6eXgojI3ZT6ZT0K2Zvm;

    public /* synthetic */ wUaK70s1SRenmVWT(InstallReferrerClient installReferrerClient, Context context, int i) {
        installReferrerClient = installReferrerClient;
        context = context;
        i = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws PackageManager.NameNotFoundException {
        this.sWlaWq0EE2Mw2.lambda$onInstallReferrerSetupFinished$0(installReferrerClient, context, i);
    }
}