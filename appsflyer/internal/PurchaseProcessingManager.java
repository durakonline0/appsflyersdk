package com.appsflyer.internal;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010#\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\u0003J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\fR8\u0010\u0010\u001a&\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\u00040\u0004 \u000e*\u0012\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u000f0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/appsflyer/internal/PurchaseProcessingManager;", "", "<init>", "()V", "", "token", "", "addToken", "(Ljava/lang/String;)V", "clearAll", "", "isTokenInProcessing", "(Ljava/lang/String;)Z", "", "kotlin.jvm.PlatformType", "", "tokensUnderProcess", "Ljava/util/Set;", "purchase_prodRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class PurchaseProcessingManager {

    @NotNull
    public static final PurchaseProcessingManager INSTANCE = new PurchaseProcessingManager();
    private static final Set<String> tokensUnderProcess = Collections.synchronizedSet(new HashSet());

    private PurchaseProcessingManager() {
    }

    public static final synchronized void addToken(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        tokensUnderProcess.add(token);
    }

    public static final synchronized void clearAll() {
        tokensUnderProcess.clear();
    }

    public static final synchronized boolean isTokenInProcessing(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        return tokensUnderProcess.contains(token);
    }
}